package androidx.appcompat.app;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
class TwilightCalculator {
    private static final float ALTIDUTE_CORRECTION_CIVIL_TWILIGHT = -0.10471976f;
    private static final float C1 = 0.0334196f;
    private static final float C2 = 3.49066E-4f;
    private static final float C3 = 5.236E-6f;
    public static final int DAY = 0;
    private static final float DEGREES_TO_RADIANS = 0.017453292f;
    private static final float J0 = 9.0E-4f;
    public static final int NIGHT = 1;
    private static final float OBLIQUITY = 0.4092797f;
    private static final long UTC_2000 = 946728000000L;
    private static TwilightCalculator sInstance;
    public int state;
    public long sunrise;
    public long sunset;

    TwilightCalculator() {
    }

    static TwilightCalculator getInstance() {
        if (sInstance != null) goto L6;
        sInstance = new TwilightCalculator();
    L6:
        return sInstance;
    }

    public void calculateTwilight(long r15, double r17, double r19) {
        float r2 = (r15 - UTC_2000) / 8.64E7f;
        float r3 = (0.01720197f * r2) + 6.24006f;
        double r4 = r3;
        double r8 = (((((Math.sin(r4) * 0.03341960161924362d) + r4) + (Math.sin(2.0f * r3) * 3.4906598739326E-4d)) + (Math.sin(r3 * 3.0f) * 5.236000106378924E-6d)) + 1.796593063d) + 3.141592653589793d;
        double r6 = (-r19) / 360.0d;
        double r5 = ((((double) (Math.round(((double) (r2 - J0)) - r6) + J0)) + r6) + (Math.sin(r4) * 0.0053d)) + (Math.sin(2.0d * r8) * (-0.0069d));
        double r7 = Math.asin(Math.sin(r8) * Math.sin(0.4092797040939331d));
        double r9 = 0.01745329238474369d * r17;
        double r10 = (Math.sin(-0.10471975803375244d) - (Math.sin(r9) * Math.sin(r7))) / (Math.cos(r9) * Math.cos(r7));
        if (r10 < 1.0d) goto L7;
        this.state = 1;
        this.sunset = -1;
        this.sunrise = -1;
        return;
    L7:
        if (r10 > (-1.0d)) goto L10;
        this.state = 0;
        this.sunset = -1;
        this.sunrise = -1;
        return;
    L10:
        double r11 = (float) (Math.acos(r10) / 6.283185307179586d);
        this.sunset = Math.round((r5 + r11) * 8.64E7d) + UTC_2000;
        long r12 = Math.round((r5 - r11) * 8.64E7d) + UTC_2000;
        this.sunrise = r12;
        if (r12 < r15) goto L13;
    L16:
        this.state = 1;
        return;
    L13:
        if (this.sunset <= r15) goto L16;
        this.state = 0;
    }
}
