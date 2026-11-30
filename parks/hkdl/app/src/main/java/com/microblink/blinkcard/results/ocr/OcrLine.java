package com.microblink.blinkcard.results.ocr;

import android.os.Parcel;
import android.os.Parcelable;
import com.coroutines.MMEConstants;
import com.microblink.blinkcard.geometry.Rectangle;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class OcrLine implements Parcelable {
    public static final Parcelable.Creator<OcrLine> CREATOR = new a();
    private Rectangle a;
    private CharWithVariants[] b;
    private long c;

    public class a implements Parcelable.Creator<OcrLine> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public OcrLine createFromParcel(Parcel parcel) {
            return new OcrLine(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public OcrLine[] newArray(int i) {
            return new OcrLine[i];
        }
    }

    public OcrLine(long j, OcrBlock ocrBlock) {
        this.a = null;
        this.b = null;
        this.c = j;
    }

    private static native int nativeGetCharCount(long j);

    private static native void nativeGetChars(long j, long[] jArr);

    private static native void nativeGetRectangle(long j, short[] sArr);

    final void a() {
        this.c = 0L;
        CharWithVariants[] charWithVariantsArr = this.b;
        if (charWithVariantsArr != null) {
            for (CharWithVariants charWithVariants : charWithVariantsArr) {
                charWithVariants.a();
            }
        }
        this.b = null;
    }

    public CharWithVariants[] b() {
        if (this.b == null) {
            long j = this.c;
            if (j != 0) {
                int iNativeGetCharCount = nativeGetCharCount(j);
                this.b = new CharWithVariants[iNativeGetCharCount];
                long[] jArr = new long[iNativeGetCharCount];
                nativeGetChars(this.c, jArr);
                for (int i = 0; i < iNativeGetCharCount; i++) {
                    this.b[i] = new CharWithVariants(jArr[i], this);
                }
            }
        }
        return this.b;
    }

    public Rectangle c() {
        if (this.a == null) {
            long j = this.c;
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
        CharWithVariants[] charWithVariantsArrB = b();
        if (charWithVariantsArrB == null) {
            return MMEConstants.EMPTY;
        }
        StringBuilder sb = new StringBuilder(charWithVariantsArrB.length);
        for (CharWithVariants charWithVariants : charWithVariantsArrB) {
            sb.append(charWithVariants.b().e());
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(c(), i);
        CharWithVariants[] charWithVariantsArrB = b();
        if (charWithVariantsArrB == null || charWithVariantsArrB.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(charWithVariantsArrB.length);
            parcel.writeTypedArray(charWithVariantsArrB, i);
        }
    }

    OcrLine(Parcel parcel) {
        this.a = null;
        this.b = null;
        this.c = 0L;
        this.a = (Rectangle) parcel.readParcelable(Rectangle.class.getClassLoader());
        int i = parcel.readInt();
        if (i > 0) {
            CharWithVariants[] charWithVariantsArr = new CharWithVariants[i];
            this.b = charWithVariantsArr;
            parcel.readTypedArray(charWithVariantsArr, CharWithVariants.CREATOR);
        }
    }
}
