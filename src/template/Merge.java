package template;

import br.com.davidbuzatto.jsge.core.engine.EngineFrame;
import br.com.davidbuzatto.jsge.core.utils.CoreUtils;
import br.com.davidbuzatto.jsge.core.utils.DrawingUtils;
import br.com.davidbuzatto.jsge.geom.Rectangle;
import br.com.davidbuzatto.jsge.image.Image;

import java.awt.Color;
import java.util.Random;

public class Merge extends EngineFrame {
    
    public Merge() {
        super(800, 450, "Merge Sort", 60, true);
    }
    
    public int TAMANHO;
    
    private int[] array;
    private int[] tempArray;
    private boolean sorting;
    
    private double timer;
    private double delay = 0.0005;

    private int currSize;
    private int leftStart;
    private int mid;
    private int rightEnd;
    private int mergeI;
    private int mergeJ;
    private int mergeK;
    private boolean isMerging;
    private boolean copyingBack;

    @Override
    public void create() {
        TAMANHO = 50;
        array = new int[TAMANHO];
        tempArray = new int[TAMANHO];
        Random rand = new Random();
        
        for (int k = 0; k < TAMANHO; k++) {
            array[k] = rand.nextInt(101);
        }
        
        sorting = true;
        timer = 0;
        currSize = 1;
        leftStart = 0;
        isMerging = false;
        copyingBack = false;
    }

    @Override
    public void update( double delta ) {
        if (sorting) {
            timer += delta;
            
            if (timer >= delay) {
                mergeSort();
                timer = 0;
            }
        }
    }
    
    private void mergeSort() {
        if (!isMerging && !copyingBack) {
            mid = Math.min(leftStart + currSize - 1, TAMANHO - 1);
            rightEnd = Math.min(leftStart + 2 * currSize - 1, TAMANHO - 1);
            mergeI = leftStart;
            mergeJ = mid + 1;
            mergeK = leftStart;
            isMerging = true;
        } else if (isMerging) {
            if (mergeI <= mid && mergeJ <= rightEnd) {
                if (array[mergeI] <= array[mergeJ]) {
                    tempArray[mergeK++] = array[mergeI++];
                } else {
                    tempArray[mergeK++] = array[mergeJ++];
                }
            } else if (mergeI <= mid) {
                tempArray[mergeK++] = array[mergeI++];
            } else if (mergeJ <= rightEnd) {
                tempArray[mergeK++] = array[mergeJ++];
            } else {
                isMerging = false;
                copyingBack = true;
                mergeK = leftStart;
            }
        } else if (copyingBack) {
            if (mergeK <= rightEnd) {
                array[mergeK] = tempArray[mergeK];
                mergeK++;
            } else {
                copyingBack = false;
                leftStart += 2 * currSize;
                
                if (leftStart >= TAMANHO - 1) {
                    currSize *= 2;
                    leftStart = 0;
                    
                    if (currSize >= TAMANHO) {
                        sorting = false;
                    }
                }
            }
        }
    }
    
    @Override
    public void draw() {
        clearBackground( WHITE );
        
        double windowWidth = 800.0;
        double windowHeight = 450.0;
        double margin = 20.0;
        
        double barWidth = windowWidth / TAMANHO;
        double maxBarHeight = windowHeight - margin;
        
        for (int k = 0; k < TAMANHO; k++) {
            double barHeight = (array[k] / 100.0) * maxBarHeight;
            
            double x = k * barWidth;
            double y = windowHeight - barHeight;
            
            Color barColor = BLUE;
            
            if (sorting) {
                if (isMerging) {
                    if (k == mergeI && mergeI <= mid) {
                        barColor = RED;
                    } else if (k == mergeJ && mergeJ <= rightEnd) {
                        barColor = GREEN;
                    } else if (k >= leftStart && k <= rightEnd) {
                        barColor = GRAY;
                    }
                } else if (copyingBack) {
                    if (k == mergeK && mergeK <= rightEnd) {
                        barColor = YELLOW;
                    } else if (k >= leftStart && k <= rightEnd) {
                        barColor = GRAY;
                    }
                }
            } else {
                barColor = DARKGREEN;
            }
            
            fillRectangle(x, y, barWidth - 1, barHeight, barColor);
        }
    }
    
    public static void main( String[] args ) {
        new Merge();
    }
}