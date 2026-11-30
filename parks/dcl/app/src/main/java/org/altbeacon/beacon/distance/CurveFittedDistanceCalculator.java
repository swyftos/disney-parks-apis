package org.altbeacon.beacon.distance;

import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import org.altbeacon.beacon.logging.LogManager;

/* JADX INFO: loaded from: classes7.dex */
public class CurveFittedDistanceCalculator implements DistanceCalculator {
    private double mCoefficient1;
    private double mCoefficient2;
    private double mCoefficient3;

    public CurveFittedDistanceCalculator(double d, double d2, double d3) {
        this.mCoefficient1 = d;
        this.mCoefficient2 = d2;
        this.mCoefficient3 = d3;
    }

    @Override // org.altbeacon.beacon.distance.DistanceCalculator
    public double calculateDistance(int i, double d) {
        double dPow;
        if (d == FolioConstants.AMOUNT_ZERO) {
            return -1.0d;
        }
        LogManager.d("CurveFittedDistanceCalculator", "calculating distance based on mRssi of %s and txPower of %s", Double.valueOf(d), Integer.valueOf(i));
        double d2 = (d * 1.0d) / ((double) i);
        if (d2 < 1.0d) {
            dPow = Math.pow(d2, 10.0d);
        } else {
            dPow = this.mCoefficient3 + (this.mCoefficient1 * Math.pow(d2, this.mCoefficient2));
        }
        LogManager.d("CurveFittedDistanceCalculator", "avg mRssi: %s distance: %s", Double.valueOf(d), Double.valueOf(dPow));
        return dPow;
    }
}
