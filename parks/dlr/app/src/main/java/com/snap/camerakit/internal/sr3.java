package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sr3 extends sm1 {
    private static final sr3 DEFAULT_INSTANCE;
    public static final int MEASUREMENTWEIGHTS_FIELD_NUMBER = 1;
    private static volatile cs0 PARSER = null;
    public static final int RECURSIVEWEIGHTS_FIELD_NUMBER = 2;
    private gf3 measurementWeights_;
    private gf3 recursiveWeights_;
    private int measurementWeightsMemoizedSerializedSize = -1;
    private int recursiveWeightsMemoizedSerializedSize = -1;

    static {
        sr3 sr3Var = new sr3();
        DEFAULT_INSTANCE = sr3Var;
        sm1.j(sr3.class, sr3Var);
    }

    public sr3() {
        xq1 xq1Var = xq1.d;
        this.measurementWeights_ = xq1Var;
        this.recursiveWeights_ = xq1Var;
    }

    @Override // com.snap.camerakit.internal.sm1
    public final Object h(lc1 lc1Var) {
        cs0 l21Var;
        switch (x63.a[lc1Var.ordinal()]) {
            case 1:
                return new sr3();
            case 2:
                return new ai3();
            case 3:
                return new xy5(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001#\u0002#", new Object[]{"measurementWeights_", "recursiveWeights_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                cs0 cs0Var = PARSER;
                if (cs0Var != null) {
                    return cs0Var;
                }
                synchronized (sr3.class) {
                    try {
                        l21Var = PARSER;
                        if (l21Var == null) {
                            l21Var = new l21(DEFAULT_INSTANCE);
                            PARSER = l21Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return l21Var;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
