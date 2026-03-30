package template;

import br.com.davidbuzatto.jsge.core.engine.EngineFrame;
import br.com.davidbuzatto.jsge.core.utils.CoreUtils;
import br.com.davidbuzatto.jsge.core.utils.DrawingUtils;
import br.com.davidbuzatto.jsge.geom.Rectangle;
import br.com.davidbuzatto.jsge.image.Image;

import java.awt.Color;
import java.util.Random;

public class Counting extends EngineFrame {
    
    public Counting() {
        super(800, 450, "Counting Sort", 60, true);
    }
    
    public int TAMANHO;
    
    private int[] array;
    private boolean sorting;
    
    private double timer;
    private double delay = 0.0005;

    private int[] count;
    private int phase;
    private int i;
    private int j;
    private int k;

    @Override
    public void create() {
        TAMANHO = 50;
        array = new int[TAMANHO];
        count = new int[101];
        Random rand = new Random();
        
        for (int index = 0; index < TAMANHO; index++) {
            array[index] = rand.nextInt(101);
        }
        
        sorting = true;
        timer = 0;
        
        phase = 0;
        i = 0;
        j = 0;
        k = 0;
    }

    @Override
    public void update( double delta ) {
        if (sorting) {
            timer += delta;
            
            if (timer >= delay) {
                countingSort();
                timer = 0;
            }
        }
    }
    
    private void countingSort() {
        if (phase == 0) {
            if (i < TAMANHO) {
                count[array[i]]++;
                i++;
            } else {
                phase = 1;
            }
        } else if (phase == 1) {
            if (j <= 100) {
                if (count[j] > 0) {
                    array[k] = j;
                    count[j]--;
                    k++;
                } else {
                    j++;
                }
            } else {
                sorting = false;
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
        
        for (int index = 0; index < TAMANHO; index++) {
            double barHeight = (array[index] / 100.0) * maxBarHeight;
            
            double x = index * barWidth;
            double y = windowHeight - barHeight;
            
            Color barColor = BLUE;
            
            if (sorting) {
                if (phase == 0) {
                    if (index == i) {
                        barColor = RED;
                    }
                } else if (phase == 1) {
                    if (index == k) {
                        barColor = GREEN;
                    } else if (index > k) {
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
        new Counting();
    }
}