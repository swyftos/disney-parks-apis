package androidx.test.espresso.action;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public enum Press implements PrecisionDescriber {
    PINPOINT { // from class: androidx.test.espresso.action.Press.1
        @Override // androidx.test.espresso.action.PrecisionDescriber
        public float[] describePrecision() {
            return new float[]{1.0f, 1.0f};
        }
    },
    FINGER { // from class: androidx.test.espresso.action.Press.2
        @Override // androidx.test.espresso.action.PrecisionDescriber
        public float[] describePrecision() {
            return new float[]{16.0f, 16.0f};
        }
    },
    THUMB { // from class: androidx.test.espresso.action.Press.3
        @Override // androidx.test.espresso.action.PrecisionDescriber
        public float[] describePrecision() {
            return new float[]{25.0f, 25.0f};
        }
    }
}
