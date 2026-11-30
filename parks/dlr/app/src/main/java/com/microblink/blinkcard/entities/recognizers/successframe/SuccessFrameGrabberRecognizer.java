package com.microblink.blinkcard.entities.recognizers.successframe;

import android.os.Parcel;
import android.os.Parcelable;
import com.microblink.blinkcard.entities.Entity;
import com.microblink.blinkcard.entities.recognizers.Recognizer;
import dg0.l3;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class SuccessFrameGrabberRecognizer extends Recognizer<Result> {
    public static final Parcelable.Creator<SuccessFrameGrabberRecognizer> CREATOR;
    private final Recognizer c;

    public static final class Result extends Recognizer.Result {
        public static final Parcelable.Creator<Result> CREATOR = new a();
        private final Recognizer.Result c;

        public class a implements Parcelable.Creator<Result> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Result createFromParcel(Parcel parcel) {
                Result result = new Result(Result.nativeConstruct(), (Recognizer.Result) parcel.readParcelable(getClass().getClassLoader()));
                result.d(parcel);
                return result;
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Result[] newArray(int i) {
                return new Result[i];
            }
        }

        protected Result(long j, Recognizer.Result result) {
            super(j);
            this.c = result;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static native long nativeConstruct();

        private static native long nativeCopy(long j);

        private static native void nativeDeserialize(long j, byte[] bArr);

        private static native void nativeDestruct(long j);

        private static native byte[] nativeSerialize(long j);

        private static native long successFrameNativeGet(long j);

        @Override // com.microblink.blinkcard.entities.Entity.Result
        protected final void c(long j) {
            nativeDestruct(j);
        }

        @Override // com.microblink.blinkcard.entities.Entity.Result
        protected final void e(byte[] bArr) {
            nativeDeserialize(b(), bArr);
        }

        @Override // com.microblink.blinkcard.entities.Entity.Result
        protected final byte[] f() {
            return nativeSerialize(b());
        }

        @Override // com.microblink.blinkcard.entities.recognizers.Recognizer.Result
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Result clone() {
            return new Result(nativeCopy(b()), this.c.clone());
        }

        public String toString() {
            return this.c.toString();
        }

        @Override // com.microblink.blinkcard.entities.Entity.Result, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            if (this.b == null) {
                parcel.writeParcelable(this.c, i);
            }
            super.writeToParcel(parcel, i);
        }
    }

    public class a implements Parcelable.Creator<SuccessFrameGrabberRecognizer> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SuccessFrameGrabberRecognizer createFromParcel(Parcel parcel) {
            Recognizer recognizer = (Recognizer) parcel.readParcelable(SuccessFrameGrabberRecognizer.class.getClassLoader());
            return new SuccessFrameGrabberRecognizer(parcel, SuccessFrameGrabberRecognizer.nativeConstruct(recognizer.d()), recognizer, 0);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SuccessFrameGrabberRecognizer[] newArray(int i) {
            return new SuccessFrameGrabberRecognizer[i];
        }
    }

    static {
        l3.b();
        CREATOR = new a();
    }

    /* synthetic */ SuccessFrameGrabberRecognizer(Parcel parcel, long j, Recognizer recognizer, int i) {
        this(parcel, j, recognizer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nativeConstruct(long j);

    private static native void nativeConsumeResult(long j, long j2);

    private static native void nativeDestruct(long j);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.microblink.blinkcard.entities.Entity
    public void c(Entity entity) {
        if (this == entity) {
            return;
        }
        if (!(entity instanceof SuccessFrameGrabberRecognizer)) {
            throw new IllegalArgumentException("Parameter type has to be SuccessFrameGrabberRecognizer");
        }
        SuccessFrameGrabberRecognizer successFrameGrabberRecognizer = (SuccessFrameGrabberRecognizer) entity;
        nativeConsumeResult(d(), ((Result) successFrameGrabberRecognizer.e()).b());
        this.c.c(successFrameGrabberRecognizer.c);
    }

    @Override // com.microblink.blinkcard.entities.Entity
    protected final void f(long j) {
        nativeDestruct(j);
    }

    @Override // com.microblink.blinkcard.entities.Entity
    protected final void h(byte[] bArr) {
    }

    @Override // com.microblink.blinkcard.entities.Entity
    protected final byte[] i() {
        return null;
    }

    @Override // com.microblink.blinkcard.entities.recognizers.Recognizer
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public SuccessFrameGrabberRecognizer clone() {
        throw new IllegalStateException("SuccessFrameGrabber recognizer does not support cloning!");
    }

    public Recognizer<?> n() {
        return this.c;
    }

    @Override // com.microblink.blinkcard.entities.Entity, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.c, i);
        super.writeToParcel(parcel, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private SuccessFrameGrabberRecognizer(Parcel parcel, long j, Recognizer recognizer) {
        super(j, new Result(Entity.nativeGetNativeResultContext(j), (Recognizer.Result) recognizer.e()), parcel);
        this.c = recognizer;
    }
}
