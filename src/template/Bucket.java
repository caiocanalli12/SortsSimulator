package template;

import br.com.davidbuzatto.jsge.core.engine.EngineFrame;
import br.com.davidbuzatto.jsge.core.utils.CoreUtils;
import br.com.davidbuzatto.jsge.core.utils.DrawingUtils;
import br.com.davidbuzatto.jsge.geom.Rectangle;
import br.com.davidbuzatto.jsge.image.Image;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Bucket extends EngineFrame {
    
    public Bucket() {
        super(800, 450, "Bucket Sort", 60, true);
    }
    
    public int TAMANHO;
    
    private int[] array;
    private boolean sorting;
    
    private double timer;
    private double delay = 0.0005;

    private List<Integer>[] buckets;
    private int phase;
    private int distributeIndex;
    private int gatherIndex;
    private int currentBucket;
    private int bucketElementIndex;

    @Override
    @SuppressWarnings("unchecked")
    public void create() {
        TAMANHO = 50;
        array = new int[TAMANHO];
        Random rand = new Random();
        
        for (int k = 0; k < TAMANHO; k++) {
            array[k] = rand.nextInt(101);
        }
        
        buckets = new ArrayList[10];
        for (int i = 0; i < 10; i++) {
            buckets[i] = new ArrayList<>();
        }
        
        sorting = true;
        timer = 0;
        
        phase = 0;
        distributeIndex = 0;
        gatherIndex = 0;
        currentBucket = 0;
        bucketElementIndex = 0;
    }

    @Override
    public void update( double delta ) {
        if (sorting) {
            timer += delta;
            
            if (timer >= delay) {
                bucketSort();
                timer = 0;
            }
        }
    }
    
    private void bucketSort() {
        if (phase == 0) {
            if (distributeIndex < TAMANHO) {
                int val = array[distributeIndex];
                int bIndex = (val * 10) / 101;
                buckets[bIndex].add(val);
                distributeIndex++;
            } else {
                phase = 1;
            }
        } else if (phase == 1) {
            for (int i = 0; i < 10; i++) {
                Collections.sort(buckets[i]);
            }
            phase = 2;
        } else if (phase == 2) {
            if (currentBucket < 10) {
                if (bucketElementIndex < buckets[currentBucket].size()) {
                    array[gatherIndex] = buckets[currentBucket].get(bucketElementIndex);
                    gatherIndex++;
                    bucketElementIndex++;
                } else {
                    currentBucket++;
                    bucketElementIndex = 0;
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
        
        for (int k = 0; k < TAMANHO; k++) {
            double barHeight = (array[k] / 100.0) * maxBarHeight;
            
            double x = k * barWidth;
            double y = windowHeight - barHeight;
            
            Color barColor = BLUE;
            
            if (sorting) {
                if (phase == 0 && k == distributeIndex) {
                    barColor = RED;
                } else if (phase == 2 && k == gatherIndex) {
                    barColor = GREEN;
                }
            } else {
                barColor = DARKGREEN;
            }
            
            fillRectangle(x, y, barWidth - 1, barHeight, barColor);
        }
    }
    
    public static void main( String[] args ) {
        new Bucket();
    }
}