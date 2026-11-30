package com.microblink.blinkcard.results.ocr;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class CharWithVariants implements Parcelable {
    public static final Parcelable.Creator<CharWithVariants> CREATOR = new a();
    private OcrChar a;
    private OcrChar[] b;
    private long c;

    public class a implements Parcelable.Creator<CharWithVariants> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CharWithVariants createFromParcel(Parcel parcel) {
            return new CharWithVariants(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CharWithVariants[] newArray(int i) {
            return new CharWithVariants[i];
        }
    }

    public CharWithVariants(long j, OcrLine ocrLine) {
        this.a = null;
        this.b = null;
        this.c = j;
    }

    private static native long nativeGetChar(long j);

    private static native void nativeGetRecognitionVariants(long j, long[] jArr);

    private static native int nativeGetRecognitionVariantsCount(long j);

    public void a() {
        this.c = 0L;
        OcrChar ocrChar = this.a;
        if (ocrChar != null) {
            ocrChar.a();
        }
        OcrChar[] ocrCharArr = this.b;
        if (ocrCharArr != null) {
            for (OcrChar ocrChar2 : ocrCharArr) {
                ocrChar2.a();
            }
        }
    }

    public OcrChar b() {
        if (this.a == null) {
            this.a = new OcrChar(nativeGetChar(this.c), this);
        }
        return this.a;
    }

    public OcrChar[] c() {
        int iNativeGetRecognitionVariantsCount;
        if (this.b == null) {
            long j = this.c;
            if (j != 0 && (iNativeGetRecognitionVariantsCount = nativeGetRecognitionVariantsCount(j)) > 0) {
                long[] jArr = new long[iNativeGetRecognitionVariantsCount];
                this.b = new OcrChar[iNativeGetRecognitionVariantsCount];
                nativeGetRecognitionVariants(this.c, jArr);
                for (int i = 0; i < iNativeGetRecognitionVariantsCount; i++) {
                    this.b[i] = new OcrChar(jArr[i], this);
                }
            }
        }
        return this.b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(b(), i);
        OcrChar[] ocrCharArrC = c();
        if (ocrCharArrC == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(ocrCharArrC.length);
            parcel.writeTypedArray(ocrCharArrC, 0);
        }
    }

    CharWithVariants(Parcel parcel) {
        this.a = null;
        this.b = null;
        this.c = 0L;
        this.a = (OcrChar) parcel.readParcelable(OcrChar.class.getClassLoader());
        int i = parcel.readInt();
        if (i > 0) {
            OcrChar[] ocrCharArr = new OcrChar[i];
            this.b = ocrCharArr;
            parcel.readTypedArray(ocrCharArr, OcrChar.CREATOR);
        }
    }
}
