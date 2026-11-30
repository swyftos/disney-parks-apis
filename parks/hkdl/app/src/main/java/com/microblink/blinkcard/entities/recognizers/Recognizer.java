package com.microblink.blinkcard.entities.recognizers;

import android.os.Parcel;
import com.microblink.blinkcard.entities.Entity;
import com.microblink.blinkcard.entities.recognizers.Recognizer.Result;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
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
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public abstract Result clone();

        public a i() {
            return a.values()[nativeGetState(b())];
        }
    }

    protected Recognizer(long j, Result result) {
        super(j, result);
    }

    private static native boolean nativeRequiresAutofocus(long j);

    @Override // 
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public abstract Recognizer clone();

    public boolean k() {
        return nativeRequiresAutofocus(c());
    }

    protected Recognizer(long j, Result result, Parcel parcel) {
        super(j, result, parcel);
    }
}
