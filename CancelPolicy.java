public class CancelPolicy {
    private int hoursBeforeDep;
    private int refundPercent;

    public CancelPolicy(int hoursBeforeDep, int refundPercent) {
        this.hoursBeforeDep = hoursBeforeDep;
        this.refundPercent = refundPercent;
    }

    public int getHoursBeforeDep() {
        return hoursBeforeDep;
    }

    public int getRefundPercent() {
        return refundPercent;
    }

    public int calculateRefund(int hrsRemaining) {
        if (hrsRemaining >= hoursBeforeDep) {
            return refundPercent;
        }
        return refundPercent / 2;
    }
} 
