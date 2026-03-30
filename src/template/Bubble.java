package template;

import br.com.davidbuzatto.jsge.core.engine.EngineFrame;
import br.com.davidbuzatto.jsge.core.utils.CoreUtils;
import br.com.davidbuzatto.jsge.core.utils.DrawingUtils;
import br.com.davidbuzatto.jsge.geom.Rectangle;
import br.com.davidbuzatto.jsge.image.Image;

import java.awt.Color;
import java.util.Random;

public class Bubble extends EngineFrame {
    
    public Bubble() {
        super(800, 450, "Bubble Sort", 60, true);
    }
    
    public int TAMANHO;
    
    private int[] array;
    private boolean sorting;
    
    private double timer;
    private double delay = 0.0005;

    private int i;
    private int j;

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
        j = 0;
    }

    @Override
    public void update( double delta ) {
        if (sorting) {
            timer += delta;
            
            if (timer >= delay) {
                bubbleSort();
                timer = 0;
            }
        }
    }
    
    private void bubbleSort() {
        if (i < TAMANHO - 1) {
            if (j < TAMANHO - i - 1) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
                j++;
            } else {
                j = 0;
                i++;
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
                if (k == j) {
                    barColor = RED;
                } else if (k == j + 1) {
                    barColor = GREEN;
                } else if (k >= TAMANHO - i) {
                    barColor = GRAY;
                }
            } else {
                barColor = DARKGREEN;
            }
            
            fillRectangle(x, y, barWidth - 1, barHeight, barColor);
        }
    }
    
    public static void main( String[] args ) {
        new Bubble();
    }
}