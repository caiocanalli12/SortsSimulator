package template;

import br.com.davidbuzatto.jsge.core.engine.EngineFrame;
import br.com.davidbuzatto.jsge.core.utils.CoreUtils;
import br.com.davidbuzatto.jsge.core.utils.DrawingUtils;
import br.com.davidbuzatto.jsge.geom.Rectangle;
import br.com.davidbuzatto.jsge.image.Image;

import java.awt.Color;
import java.util.Random;

public class Quick extends EngineFrame {
    
    public Quick() {
        super(800, 450, "Quick Sort", 60, true);
    }
    
    public int TAMANHO;
    
    private int[] array;
    private boolean sorting;
    
    private double timer;
    private double delay = 0.0005;

    private int[] stackLow;
    private int[] stackHigh;
    private int top;
    private int low;
    private int high;
    private int pivot;
    private int pIndex;
    private int i;
    private boolean isPartitioning;

    @Override
    public void create() {
        TAMANHO = 50;
        array = new int[TAMANHO];
        stackLow = new int[TAMANHO];
        stackHigh = new int[TAMANHO];
        Random rand = new Random();
        
        for (int k = 0; k < TAMANHO; k++) {
            array[k] = rand.nextInt(101);
        }
        
        sorting = true;
        timer = 0;
        
        top = -1;
        stackLow[++top] = 0;
        stackHigh[top] = TAMANHO - 1;
        isPartitioning = false;
    }

    @Override
    public void update( double delta ) {
        if (sorting) {
            timer += delta;
            
            if (timer >= delay) {
                quickSort();
                timer = 0;
            }
        }
    }
    
    private void quickSort() {
        if (!isPartitioning) {
            if (top >= 0) {
                high = stackHigh[top];
                low = stackLow[top];
                top--;
                
                pivot = array[high];
                pIndex = low;
                i = low;
                isPartitioning = true;
            } else {
                sorting = false;
            }
        } else {
            if (i < high) {
                if (array[i] < pivot) {
                    int temp = array[i];
                    array[i] = array[pIndex];
                    array[pIndex] = temp;
                    pIndex++;
                }
                i++;
            } else {
                int temp = array[pIndex];
                array[pIndex] = array[high];
                array[high] = temp;
                
                isPartitioning = false;
                
                if (pIndex - 1 > low) {
                    top++;
                    stackLow[top] = low;
                    stackHigh[top] = pIndex - 1;
                }
                
                if (pIndex + 1 < high) {
                    top++;
                    stackLow[top] = pIndex + 1;
                    stackHigh[top] = high;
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
                if (isPartitioning) {
                    if (k == i) {
                        barColor = RED;
                    } else if (k == pIndex) {
                        barColor = GREEN;
                    } else if (k == high) {
                        barColor = YELLOW;
                    } else if (k >= low && k < high) {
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
        new Quick();
    }
}