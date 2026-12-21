package com.microblink.blinkcard.entities.recognizers;

import android.os.Parcel;
import com.microblink.blinkcard.entities.Entity;
import com.microblink.blinkcard.entities.recognizers.Recognizer.Result;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class Recognizer<T extends Result> extends Entity<T> {

    /* JADX INFO: compiled from: line */
    public static abstract class Result extends Entity.Result {

        /* JADX INFO: compiled from: line */
        public enum State {
            Empty,
            Uncertain,
            Valid,
            StageValid
        }

        protected Result(long j) {
            super(j);
        }

        private static native int nativeGetState(long j);

        @Override // com.microblink.blinkcard.entities.Entity.Result
        /* JADX INFO: renamed from: clone */
        public abstract Result mo1010clone();

        public State getResultState() {
            return State.values()[nativeGetState(getNativeContext())];
        }
    }

    protected Recognizer(long j, Result result) {
        super(j, result);
    }

    private static native String nativeGetType(long j);

    private static native boolean nativeIsExcludedFromPing(long j);

    private static native boolean nativeRequiresAutofocus(long j);

    private static native boolean nativeRequiresLandscapeMode(long j);

    @Override // com.microblink.blinkcard.entities.Entity
    /* JADX INFO: renamed from: clone */
    public abstract Recognizer mo1009clone();

    public String getName() {
        return nativeGetType(getNativeContext());
    }

    public boolean isExcludedFromPing() {
        return nativeIsExcludedFromPing(getNativeContext());
    }

    public boolean requiresAutofocus() {
        return nativeRequiresAutofocus(getNativeContext());
    }

    public boolean requiresLandscapeMode() {
        return nativeRequiresLandscapeMode(getNativeContext());
    }

    protected Recognizer(long j, Result result, Parcel parcel) {
        super(j, result, parcel);
    }
}
