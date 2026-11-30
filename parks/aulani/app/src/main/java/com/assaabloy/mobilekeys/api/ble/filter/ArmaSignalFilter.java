package com.assaabloy.mobilekeys.api.ble.filter;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ArmaSignalFilter implements SignalFilter {
    private static double DEFAULT_ARMA_SPEED = 0.25d;
    private double armaMeasurement;
    private final double armaSpeed;
    private boolean isInitialized;

    public ArmaSignalFilter() {
        this(DEFAULT_ARMA_SPEED);
    }

    public ArmaSignalFilter(double d) {
        this.isInitialized = false;
        this.armaSpeed = Math.max(0.0d, Math.min(1.0d, d));
    }

    @Override // com.assaabloy.mobilekeys.api.ble.filter.SignalFilter
    public double filter(double d) {
        if (!this.isInitialized) {
            set(d);
        }
        double d2 = this.armaMeasurement;
        double dIntValue = Double.valueOf(d2 - ((d2 - d) * this.armaSpeed)).intValue();
        this.armaMeasurement = dIntValue;
        return dIntValue;
    }

    public void set(double d) {
        this.isInitialized = true;
        this.armaMeasurement = d;
    }
}
