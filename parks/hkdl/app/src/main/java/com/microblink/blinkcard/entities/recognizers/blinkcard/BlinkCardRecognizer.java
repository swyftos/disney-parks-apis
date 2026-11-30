package com.microblink.blinkcard.entities.recognizers.blinkcard;

import android.os.Parcel;
import android.os.Parcelable;
import com.microblink.blinkcard.entities.Entity;
import com.microblink.blinkcard.entities.recognizers.Recognizer;
import com.microblink.blinkcard.results.date.Date;
import xg0.k3;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class BlinkCardRecognizer extends Recognizer<Result> implements qf0.a {
    public static final Parcelable.Creator<BlinkCardRecognizer> CREATOR;
    private NativeLivenessStatusCallback c;

    public static final class Result extends Recognizer.Result implements qf0.b {
        public static final Parcelable.Creator<Result> CREATOR = new a();

        public class a implements Parcelable.Creator<Result> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Result createFromParcel(Parcel parcel) {
                Result result = new Result(Result.nativeConstruct());
                result.d(parcel);
                return result;
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Result[] newArray(int i) {
                return new Result[i];
            }
        }

        protected Result(long j) {
            super(j);
        }

        private static native String cardNumberNativeGet(long j);

        private static native String cvvNativeGet(long j);

        private static native Date expiryDateNativeGet(long j);

        private static native String ibanNativeGet(long j);

        /* JADX INFO: Access modifiers changed from: private */
        public static native long nativeConstruct();

        private static native long nativeCopy(long j);

        private static native void nativeDeserialize(long j, byte[] bArr);

        private static native void nativeDestruct(long j);

        private static native byte[] nativeSerialize(long j);

        private static native String ownerNativeGet(long j);

        private static native int processingStatusNativeGet(long j);

        private static native boolean scanningFirstSideDoneNativeGet(long j);

        @Override // qf0.b
        public boolean a() {
            return scanningFirstSideDoneNativeGet(b());
        }

        @Override // com.microblink.blinkcard.entities.Entity.Result
        protected final void c(long j) {
            nativeDestruct(j);
        }

        @Override // com.microblink.blinkcard.entities.Entity.Result
        protected final void e(byte[] bArr) {
            nativeDeserialize(b(), bArr);
        }

        @Override // com.microblink.blinkcard.entities.Entity.Result
        protected final byte[] g() {
            return nativeSerialize(b());
        }

        @Override // com.microblink.blinkcard.entities.recognizers.Recognizer.Result
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Result clone() {
            return new Result(nativeCopy(b()));
        }

        public String l() {
            return cardNumberNativeGet(b());
        }

        public String m() {
            return cvvNativeGet(b());
        }

        public Date n() {
            return expiryDateNativeGet(b());
        }

        public String o() {
            return ibanNativeGet(b());
        }

        public String p() {
            return ownerNativeGet(b());
        }

        public com.microblink.blinkcard.entities.recognizers.blinkcard.a r() {
            return com.microblink.blinkcard.entities.recognizers.blinkcard.a.values()[processingStatusNativeGet(b())];
        }

        public String toString() {
            return "BlinkCard Recognizer";
        }
    }

    public class a implements Parcelable.Creator<BlinkCardRecognizer> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BlinkCardRecognizer createFromParcel(Parcel parcel) {
            return new BlinkCardRecognizer(parcel, BlinkCardRecognizer.nativeConstruct(), 0);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public BlinkCardRecognizer[] newArray(int i) {
            return new BlinkCardRecognizer[i];
        }
    }

    static {
        k3.b();
        CREATOR = new a();
    }

    /* synthetic */ BlinkCardRecognizer(Parcel parcel, long j, int i) {
        this(parcel, j);
    }

    private static native void livenessStatusCallbackNativeSet(long j, NativeLivenessStatusCallback nativeLivenessStatusCallback);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nativeConstruct();

    private static native void nativeConsumeResult(long j, long j2);

    private static native long nativeCopy(long j);

    private static native void nativeDeserialize(long j, byte[] bArr);

    private static native void nativeDestruct(long j);

    private static native byte[] nativeSerialize(long j);

    @Override // qf0.a
    public qf0.b a() {
        return (qf0.b) d();
    }

    @Override // com.microblink.blinkcard.entities.Entity
    public void b(Entity entity) {
        if (this != entity) {
            if (!(entity instanceof BlinkCardRecognizer)) {
                throw new IllegalArgumentException("Parameter type has to be BlinkCardRecognizer");
            }
            nativeConsumeResult(c(), entity.d().b());
        }
    }

    @Override // com.microblink.blinkcard.entities.Entity
    protected final void e(long j) {
        nativeDestruct(j);
    }

    @Override // com.microblink.blinkcard.entities.Entity
    protected final void g(Parcel parcel) {
        LivenessStatusCallback livenessStatusCallback = (LivenessStatusCallback) parcel.readParcelable(NativeLivenessStatusCallback.class.getClassLoader());
        this.c = null;
        if (livenessStatusCallback != null) {
            this.c = new NativeLivenessStatusCallback(livenessStatusCallback);
        }
        livenessStatusCallbackNativeSet(c(), this.c);
        super.g(parcel);
    }

    @Override // com.microblink.blinkcard.entities.Entity
    protected final void h(byte[] bArr) {
        nativeDeserialize(c(), bArr);
    }

    @Override // com.microblink.blinkcard.entities.Entity
    protected final byte[] i() {
        return nativeSerialize(c());
    }

    @Override // com.microblink.blinkcard.entities.recognizers.Recognizer
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public BlinkCardRecognizer clone() {
        return new BlinkCardRecognizer(nativeCopy(c()));
    }

    @Override // com.microblink.blinkcard.entities.Entity, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        NativeLivenessStatusCallback nativeLivenessStatusCallback = this.c;
        if (nativeLivenessStatusCallback != null) {
            parcel.writeParcelable(nativeLivenessStatusCallback.a, i);
        } else {
            parcel.writeParcelable(null, i);
        }
        super.writeToParcel(parcel, i);
    }

    public BlinkCardRecognizer() {
        this(nativeConstruct());
    }

    private BlinkCardRecognizer(long j) {
        super(j, new Result(Entity.nativeGetNativeResultContext(j)));
    }

    private BlinkCardRecognizer(Parcel parcel, long j) {
        super(j, new Result(Entity.nativeGetNativeResultContext(j)), parcel);
    }
}
