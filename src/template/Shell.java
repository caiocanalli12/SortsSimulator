package template;

import br.com.davidbuzatto.jsge.core.engine.EngineFrame;
import br.com.davidbuzatto.jsge.core.utils.CoreUtils;
import br.com.davidbuzatto.jsge.core.utils.DrawingUtils;
import br.com.davidbuzatto.jsge.geom.Rectangle;
import br.com.davidbuzatto.jsge.image.Image;

import java.awt.Color;
import java.util.Random;

public class Shell extends EngineFrame {
    
    public Shell() {
        super(800, 450, "Shell Sort", 60, true);
    }
    
    public int TAMANHO;
    
    private int[] array;
    private boolean sorting;
    
    private double timer;
    private double delay = 0.0005;

    private int gap;
    private int i;
    private int j;
    private int temp;
    private boolean statePickKey;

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
        
        gap = TAMANHO / 2;
        i = gap;
        statePickKey = true;
    }

    @Override
    public void update( double delta ) {
        if (sorting) {
            timer += delta;
            
            if (timer >= delay) {
                shellSort();
                timer = 0;
            }
        }
    }
    
    private void shellSort() {
        if (gap > 0) {
            if (i < TAMANHO) {
                if (statePickKey) {
                    temp = array[i];
                    j = i;
                    statePickKey = false;
                } else {
                    if (j >= gap && array[j - gap] > temp) {
                        array[j] = array[j - gap];
                        j -= gap;
                    } else {
                        array[j] = temp;
                        i++;
                        statePickKey = true;
                    }
                }
            } else {
                gap /= 2;
                i = gap;
                statePickKey = true;
            }
        } else {
            sorting = false;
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
                } else if (!statePickKey && (k == j || k == j - gap)) {
                    barColor = GREEN;
                }
            } else {
                barColor = DARKGREEN;
            }
            
            fillRectangle(x, y, barWidth - 1, barHeight, barColor);
        }
    }
    
    public static void main( String[] args ) {
        new Shell();
    }
}