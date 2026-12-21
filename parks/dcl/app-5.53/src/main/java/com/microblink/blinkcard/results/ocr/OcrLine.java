package com.microblink.blinkcard.results.ocr;

import android.os.Parcel;
import android.os.Parcelable;
import com.microblink.blinkcard.geometry.Rectangle;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class OcrLine implements Parcelable {
    public static final Parcelable.Creator<OcrLine> CREATOR = new Parcelable.Creator<OcrLine>() { // from class: com.microblink.blinkcard.results.ocr.OcrLine.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OcrLine createFromParcel(Parcel parcel) {
            return new OcrLine(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OcrLine[] newArray(int i) {
            return new OcrLine[i];
        }
    };
    private CharWithVariants[] IlIllIlIIl;
    private long IllIIIllII;
    private Rectangle llIIlIlIIl;

    public OcrLine(long j, OcrBlock ocrBlock) {
        this.llIIlIlIIl = null;
        this.IlIllIlIIl = null;
        this.IllIIIllII = j;
    }

    private static native int nativeGetCharCount(long j);

    private static native void nativeGetChars(long j, long[] jArr);

    private static native void nativeGetRectangle(long j, short[] sArr);

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    final void dispose() {
        this.IllIIIllII = 0L;
        CharWithVariants[] charWithVariantsArr = this.IlIllIlIIl;
        if (charWithVariantsArr != null) {
            for (CharWithVariants charWithVariants : charWithVariantsArr) {
                charWithVariants.dispose();
            }
        }
        this.IlIllIlIIl = null;
    }

    public CharWithVariants[] getChars() {
        if (this.IlIllIlIIl == null) {
            long j = this.IllIIIllII;
            if (j != 0) {
                int iNativeGetCharCount = nativeGetCharCount(j);
                this.IlIllIlIIl = new CharWithVariants[iNativeGetCharCount];
                long[] jArr = new long[iNativeGetCharCount];
                nativeGetChars(this.IllIIIllII, jArr);
                for (int i = 0; i < iNativeGetCharCount; i++) {
                    this.IlIllIlIIl[i] = new CharWithVariants(jArr[i], this);
                }
            }
        }
        return this.IlIllIlIIl;
    }

    public Rectangle getPosition() {
        if (this.llIIlIlIIl == null) {
            long j = this.IllIIIllII;
            if (j != 0) {
                short[] sArr = new short[4];
                nativeGetRectangle(j, sArr);
                this.llIIlIlIIl = new Rectangle(sArr[0], sArr[1], sArr[2], sArr[3]);
            }
        }
        return this.llIIlIlIIl;
    }

    public String toString() {
        CharWithVariants[] chars = getChars();
        if (chars == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(chars.length);
        for (CharWithVariants charWithVariants : chars) {
            sb.append(charWithVariants.getChar().getValue());
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(getPosition(), i);
        CharWithVariants[] chars = getChars();
        if (chars == null || chars.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(chars.length);
            parcel.writeTypedArray(chars, i);
        }
    }

    OcrLine(Parcel parcel) {
        this.llIIlIlIIl = null;
        this.IlIllIlIIl = null;
        this.IllIIIllII = 0L;
        this.llIIlIlIIl = (Rectangle) parcel.readParcelable(Rectangle.class.getClassLoader());
        int i = parcel.readInt();
        if (i > 0) {
            CharWithVariants[] charWithVariantsArr = new CharWithVariants[i];
            this.IlIllIlIIl = charWithVariantsArr;
            parcel.readTypedArray(charWithVariantsArr, CharWithVariants.CREATOR);
        }
    }
}
