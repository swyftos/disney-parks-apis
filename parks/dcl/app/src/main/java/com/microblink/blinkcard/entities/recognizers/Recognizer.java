package com.microblink.blinkcard.entities.recognizers;

import android.os.Parcel;
import com.microblink.blinkcard.entities.Entity;
import com.microblink.blinkcard.entities.recognizers.Recognizer.Result;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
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
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public abstract Result mo5815clone();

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
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public abstract Recognizer mo5814clone();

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
