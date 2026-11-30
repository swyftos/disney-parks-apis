package com.microblink.blinkcard.entities.recognizers.framegrabber;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.microblink.blinkcard.entities.Entity;
import com.microblink.blinkcard.entities.recognizers.Recognizer;
import com.microblink.blinkcard.image.Image;
import com.microblink.blinkcard.image.ImageBuilder;
import dg0.l3;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class FrameGrabberRecognizer extends Recognizer<Result> {
    public static final Parcelable.Creator<FrameGrabberRecognizer> CREATOR;
    private final NativeCallback c;

    public static final class NativeCallback {
        private FrameCallback a;

        NativeCallback(FrameCallback frameCallback) {
            this.a = frameCallback;
        }

        @Keep
        public void onFrameAvailable(long j, boolean z, double d) {
            Image imageBuildImageFromNativeContext = ImageBuilder.buildImageFromNativeContext(j, false, null);
            this.a.o0(imageBuildImageFromNativeContext, z, d);
            imageBuildImageFromNativeContext.b();
        }
    }

    public static final class Result extends Recognizer.Result {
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

        /* JADX INFO: Access modifiers changed from: private */
        public static native long nativeConstruct();

        private static native long nativeCopy(long j);

        private static native void nativeDeserialize(long j, byte[] bArr);

        private static native void nativeDestruct(long j);

        private static native byte[] nativeSerialize(long j);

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
            return new Result(nativeCopy(b()));
        }
    }

    public class a implements Parcelable.Creator<FrameGrabberRecognizer> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FrameGrabberRecognizer createFromParcel(Parcel parcel) {
            NativeCallback nativeCallback = new NativeCallback((FrameCallback) parcel.readParcelable(FrameGrabberRecognizer.class.getClassLoader()));
            return new FrameGrabberRecognizer(parcel, FrameGrabberRecognizer.nativeConstruct(nativeCallback), nativeCallback, 0);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FrameGrabberRecognizer[] newArray(int i) {
            return new FrameGrabberRecognizer[i];
        }
    }

    static {
        l3.b();
        CREATOR = new a();
    }

    /* synthetic */ FrameGrabberRecognizer(Parcel parcel, long j, NativeCallback nativeCallback, int i) {
        this(parcel, j, nativeCallback);
    }

    private static native boolean grabFocusedFramesNativeGet(long j);

    private static native void grabFocusedFramesNativeSet(long j, boolean z);

    private static native boolean grabUnfocusedFramesNativeGet(long j);

    private static native void grabUnfocusedFramesNativeSet(long j, boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nativeConstruct(NativeCallback nativeCallback);

    private static native long nativeCopy(long j, NativeCallback nativeCallback);

    private static native void nativeDeserialize(long j, byte[] bArr);

    private static native void nativeDestruct(long j);

    private static native byte[] nativeSerialize(long j);

    @Override // com.microblink.blinkcard.entities.Entity
    public void c(Entity entity) {
    }

    @Override // com.microblink.blinkcard.entities.Entity
    protected final void f(long j) {
        nativeDestruct(j);
    }

    @Override // com.microblink.blinkcard.entities.Entity
    protected final void h(byte[] bArr) {
        nativeDeserialize(d(), bArr);
    }

    @Override // com.microblink.blinkcard.entities.Entity
    protected final byte[] i() {
        return nativeSerialize(d());
    }

    @Override // com.microblink.blinkcard.entities.recognizers.Recognizer
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public FrameGrabberRecognizer clone() {
        NativeCallback nativeCallback = new NativeCallback(this.c.a);
        return new FrameGrabberRecognizer(nativeCopy(d(), nativeCallback), nativeCallback);
    }

    @Override // com.microblink.blinkcard.entities.Entity, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.c.a, i);
        super.writeToParcel(parcel, i);
    }

    public FrameGrabberRecognizer(FrameCallback frameCallback) {
        NativeCallback nativeCallback = new NativeCallback(frameCallback);
        this(nativeConstruct(nativeCallback), nativeCallback);
    }

    private FrameGrabberRecognizer(long j, NativeCallback nativeCallback) {
        super(j, new Result(Entity.nativeGetNativeResultContext(j)));
        this.c = nativeCallback;
    }

    private FrameGrabberRecognizer(Parcel parcel, long j, NativeCallback nativeCallback) {
        super(j, new Result(Entity.nativeGetNativeResultContext(j)), parcel);
        this.c = nativeCallback;
    }
}
