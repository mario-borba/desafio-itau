package br.com.itau.desafio.dto;

import java.util.DoubleSummaryStatistics;

public class EstatisticaDTO {
    private final long count;
    private final double sum;
    private final double avg;
    private final double min;
    private final double max;

    public EstatisticaDTO(DoubleSummaryStatistics summaryStatistics) {
        count = summaryStatistics.getCount();
        sum = summaryStatistics.getSum();
        avg = summaryStatistics.getAverage();
        min = summaryStatistics.getMin();
        max = summaryStatistics.getMax();
    }

    public long getCount() {
        return count;
    }

    public double getSum() {
        return sum;
    }

    public double getAvg() {
        return avg;
    }

    public double getMin() {
        return min;
    }

    public double getMax() {
        return max;
    }
}
