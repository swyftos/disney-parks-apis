package com.microblink.blinkcard.results.ocr;

import android.os.Parcel;
import android.os.Parcelable;
import com.coroutines.MMEConstants;
import com.microblink.blinkcard.geometry.Rectangle;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class OcrBlock implements Parcelable {
    public static final Parcelable.Creator<OcrBlock> CREATOR = new a();
    private Rectangle a;
    private OcrLine[] b;
    private final OcrResult c;
    private long d;

    public class a implements Parcelable.Creator<OcrBlock> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public OcrBlock createFromParcel(Parcel parcel) {
            return new OcrBlock(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public OcrBlock[] newArray(int i) {
            return new OcrBlock[i];
        }
    }

    public OcrBlock(long j, OcrResult ocrResult) {
        this.a = null;
        this.b = null;
        this.d = j;
        this.c = ocrResult;
    }

    private static native int nativeGetLineCount(long j);

    private static native void nativeGetLines(long j, long[] jArr);

    private static native void nativeGetRectangle(long j, short[] sArr);

    final void a() {
        this.d = 0L;
        OcrLine[] ocrLineArr = this.b;
        if (ocrLineArr != null) {
            for (OcrLine ocrLine : ocrLineArr) {
                ocrLine.a();
            }
        }
        this.b = null;
    }

    public OcrLine[] b() {
        if (this.b == null) {
            long j = this.d;
            if (j != 0) {
                int iNativeGetLineCount = nativeGetLineCount(j);
                this.b = new OcrLine[iNativeGetLineCount];
                long[] jArr = new long[iNativeGetLineCount];
                nativeGetLines(this.d, jArr);
                for (int i = 0; i < iNativeGetLineCount; i++) {
                    this.b[i] = new OcrLine(jArr[i], this);
                }
            }
        }
        return this.b;
    }

    public Rectangle c() {
        if (this.a == null) {
            long j = this.d;
            if (j != 0) {
                short[] sArr = new short[4];
                nativeGetRectangle(j, sArr);
                this.a = new Rectangle(sArr[0], sArr[1], sArr[2], sArr[3]);
            }
        }
        return this.a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        OcrLine[] ocrLineArrB = b();
        if (ocrLineArrB == null) {
            return MMEConstants.EMPTY;
        }
        StringBuilder sb = new StringBuilder();
        for (OcrLine ocrLine : ocrLineArrB) {
            sb.append(ocrLine.toString());
            sb.append('\n');
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(c(), i);
        OcrLine[] ocrLineArrB = b();
        if (ocrLineArrB == null || ocrLineArrB.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(ocrLineArrB.length);
            parcel.writeTypedArray(ocrLineArrB, i);
        }
    }

    OcrBlock(Parcel parcel) {
        this.a = null;
        this.b = null;
        this.d = 0L;
        this.a = (Rectangle) parcel.readParcelable(Rectangle.class.getClassLoader());
        int i = parcel.readInt();
        if (i > 0) {
            OcrLine[] ocrLineArr = new OcrLine[i];
            this.b = ocrLineArr;
            parcel.readTypedArray(ocrLineArr, OcrLine.CREATOR);
        }
    }
}
