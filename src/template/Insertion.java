package template;

import br.com.davidbuzatto.jsge.core.engine.EngineFrame;
import br.com.davidbuzatto.jsge.core.utils.CoreUtils;
import br.com.davidbuzatto.jsge.core.utils.DrawingUtils;
import br.com.davidbuzatto.jsge.geom.Rectangle;
import br.com.davidbuzatto.jsge.image.Image;

import java.awt.Color;
import java.util.Random;

public class Insertion extends EngineFrame {
    
    public Insertion() {
        super(800, 450, "Insertion Sort", 60, true);
    }
    
    public int TAMANHO;
    
    private int[] array;
    private int i;
    private int j;
    private int key;
    private boolean sorting;
    private boolean statePickKey;
    
    private double timer;
    private double delay = 0.0005;

    @Override
    public void create() {
        TAMANHO = 50;
        array = new int[TAMANHO];
        Random rand = new Random();
        
        for (int k = 0; k < TAMANHO; k++) {
            array[k] = rand.nextInt(101);
        }
        
        i = 1;
        j = 0;
        sorting = true;
        statePickKey = true;
        timer = 0;
    }

    @Override
    public void update( double delta ) {
        if (sorting) {
            timer += delta;
            
            if (timer >= delay) {
                insertionSort();
                timer = 0;
            }
        }
    }
    
    private void insertionSort() {
        if (statePickKey) {
            key = array[i];
            j = i - 1;
            statePickKey = false;
        } else {
            if (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j--;
            } else {
                array[j + 1] = key;
                i++;
                
                if (i >= TAMANHO) {
                    sorting = false;
                } else {
                    statePickKey = true;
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
                if (k == i) {
                    barColor = RED;
                } else if (k == j + 1 && !statePickKey) {
                    barColor = GREEN;
                }
            } else {
                barColor = DARKGREEN;
            }
            
            fillRectangle(x, y, barWidth - 1, barHeight, barColor);
        }
    }
    
    public static void main( String[] args ) {
        new Insertion();
    }
}