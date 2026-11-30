package com.microblink.blinkcard.entities.recognizers;

import android.os.Parcel;
import com.microblink.blinkcard.entities.Entity;
import com.microblink.blinkcard.entities.recognizers.Recognizer.Result;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public abstract class Recognizer<T extends Result> extends Entity<T> {

    public static abstract class Result extends Entity.Result {

        public enum a {
            Empty,
            Uncertain,
            Valid,
            StageValid
        }

        protected Result(long j) {
            super(j);
        }

        private static native int nativeGetState(long j);

        @Override // 
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public abstract Result clone();

        public a h() {
            return a.values()[nativeGetState(b())];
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
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public abstract Recognizer clone();

    public boolean k() {
        return nativeRequiresAutofocus(d());
    }

    protected Recognizer(long j, Result result, Parcel parcel) {
        super(j, result, parcel);
    }
}
