package com.microblink.blinkcard.results.ocr;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.coroutines.MMEConstants;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class OcrResult implements Parcelable {
    public static final Parcelable.Creator<OcrResult> CREATOR = new a();
    private OcrBlock[] a;
    private final long b;
    private final Object c;
    private boolean d;

    public class a implements Parcelable.Creator<OcrResult> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public OcrResult createFromParcel(Parcel parcel) {
            return new OcrResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public OcrResult[] newArray(int i) {
            return new OcrResult[i];
        }
    }

    @Keep
    public OcrResult(long j, Object obj) {
        this.a = null;
        this.d = false;
        this.b = j;
        this.c = obj;
    }

    private static native long nativeClone(long j);

    private static native void nativeDestruct(long j);

    private static native int nativeGetBlockCount(long j);

    private static native void nativeGetBlocks(long j, long[] jArr);

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public OcrResult clone() {
        if (this.d) {
            throw new IllegalStateException("Cannot clone OcrResult that has been disposed!");
        }
        return new OcrResult(nativeClone(this.b), null);
    }

    public void b() {
        long j = this.b;
        if (j != 0 && this.c == null) {
            nativeDestruct(j);
            OcrBlock[] ocrBlockArr = this.a;
            if (ocrBlockArr != null) {
                for (OcrBlock ocrBlock : ocrBlockArr) {
                    ocrBlock.a();
                }
            }
        }
        this.a = null;
        this.d = true;
    }

    public OcrBlock[] c() {
        if (this.d) {
            throw new IllegalStateException("Cannot use OcrResult that has been disposed!");
        }
        if (this.a == null) {
            long j = this.b;
            if (j != 0) {
                int iNativeGetBlockCount = nativeGetBlockCount(j);
                this.a = new OcrBlock[iNativeGetBlockCount];
                long[] jArr = new long[iNativeGetBlockCount];
                nativeGetBlocks(this.b, jArr);
                for (int i = 0; i < iNativeGetBlockCount; i++) {
                    this.a[i] = new OcrBlock(jArr[i], this);
                }
            }
        }
        return this.a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected final void finalize() throws Throwable {
        super.finalize();
        b();
    }

    public String toString() {
        OcrBlock[] ocrBlockArrC = c();
        if (ocrBlockArrC == null) {
            return MMEConstants.EMPTY;
        }
        StringBuilder sb = new StringBuilder();
        for (OcrBlock ocrBlock : ocrBlockArrC) {
            sb.append(ocrBlock.toString());
            sb.append('\n');
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        OcrBlock[] ocrBlockArrC = c();
        if (ocrBlockArrC == null || ocrBlockArrC.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(ocrBlockArrC.length);
            parcel.writeTypedArray(ocrBlockArrC, i);
        }
    }

    OcrResult(Parcel parcel) {
        this.a = null;
        this.c = null;
        this.d = false;
        this.b = 0L;
        int i = parcel.readInt();
        if (i > 0) {
            OcrBlock[] ocrBlockArr = new OcrBlock[i];
            this.a = ocrBlockArr;
            parcel.readTypedArray(ocrBlockArr, OcrBlock.CREATOR);
        }
    }
}
