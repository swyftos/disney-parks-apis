package com.assaabloy.mobilekeys.api.ble.filter;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class ArmaSignalFilter implements SignalFilter {
    private static double DEFAULT_ARMA_SPEED = 0.25d;
    private double armaMeasurement;
    private final double armaSpeed;
    private boolean isInitialized;

    public ArmaSignalFilter() {
        this(DEFAULT_ARMA_SPEED);
    }

    @Override // com.assaabloy.mobilekeys.api.ble.filter.SignalFilter
    public double filter(double d) {
        if (!this.isInitialized) {
            set(d);
        }
        double d2 = this.armaMeasurement;
        double dIntValue = Double.valueOf(d2 - (this.armaSpeed * (d2 - d))).intValue();
        this.armaMeasurement = dIntValue;
        return dIntValue;
    }

    public void set(double d) {
        this.isInitialized = true;
        this.armaMeasurement = d;
    }

    public ArmaSignalFilter(double d) {
        this.isInitialized = false;
        this.armaSpeed = Math.max(0.0d, Math.min(1.0d, d));
    }
}
