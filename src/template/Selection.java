package template;

import br.com.davidbuzatto.jsge.core.engine.EngineFrame;
import br.com.davidbuzatto.jsge.core.utils.CoreUtils;
import br.com.davidbuzatto.jsge.core.utils.DrawingUtils;
import br.com.davidbuzatto.jsge.geom.Rectangle;
import br.com.davidbuzatto.jsge.image.Image;

import java.awt.Color;
import java.util.Random;

public class Selection extends EngineFrame {
    
    public Selection() {
        super(800, 450, "Selection Sort", 60, true);
    }
    
    public int TAMANHO;
    
    private int[] array;
    private boolean sorting;
    
    private double timer;
    private double delay = 0.0005;

    private int i;
    private int j;
    private int minIndex;

    @Override
    public void create() {
        TAMANHO = 50;
        array = new int[TAMANHO];
        Random rand = new Random();
        
        for (int k = 0; k < TAMANHO; k++) {
            array[k] = rand.nextInt(101);
        }
        
        sorting = true;
        timer = 0;
        
        i = 0;
        j = 1;
        minIndex = 0;
    }

    @Override
    public void update( double delta ) {
        if (sorting) {
            timer += delta;
            
            if (timer >= delay) {
                selectionSort();
                timer = 0;
            }
        }
    }
    
    private void selectionSort() {
        if (j < TAMANHO) {
            if (array[j] < array[minIndex]) {
                minIndex = j;
            }
            j++;
        } else {
            int temp = array[minIndex];
            array[minIndex] = array[i];
            array[i] = temp;
            
            i++;
            
            if (i >= TAMANHO - 1) {
                sorting = false;
            } else {
                minIndex = i;
                j = i + 1;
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
                if (k == i) {
                    barColor = RED;
                } else if (k == minIndex) {
                    barColor = GREEN;
                } else if (k == j) {
                    barColor = YELLOW;
                }
            } else {
                barColor = DARKGREEN;
            }
            
            fillRectangle(x, y, barWidth - 1, barHeight, barColor);
        }
    }
    
    public static void main( String[] args ) {
        new Selection();
    }
}