package com.microblink.blinkcard.results.ocr;

import android.os.Parcel;
import android.os.Parcelable;
import com.microblink.blinkcard.geometry.Rectangle;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class OcrChar implements Parcelable {
    public static final Parcelable.Creator<OcrChar> CREATOR = new a();
    private Character a;
    private Integer b;
    private Boolean c;
    private Integer d;
    private Rectangle e;
    private wg0.a f;
    private final Object g;
    private long h;

    public class a implements Parcelable.Creator<OcrChar> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public OcrChar createFromParcel(Parcel parcel) {
            return new OcrChar(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public OcrChar[] newArray(int i) {
            return new OcrChar[i];
        }
    }

    public OcrChar(long j, Object obj) {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = j;
        this.g = obj;
    }

    private static native int nativeGetFont(long j);

    private static native int nativeGetHeight(long j);

    private static native int nativeGetQuality(long j);

    private static native void nativeGetRectangle(long j, short[] sArr);

    private static native char nativeGetValue(long j);

    private static native boolean nativeIsUncertain(long j);

    final void a() {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = 0L;
    }

    public wg0.a b() {
        if (this.f == null) {
            long j = this.h;
            if (j != 0) {
                int iNativeGetFont = nativeGetFont(j);
                if (iNativeGetFont > 0) {
                    this.f = wg0.a.values()[iNativeGetFont];
                } else {
                    this.f = wg0.a.OCR_FONT_ANY;
                }
            }
        }
        return this.f;
    }

    public Rectangle c() {
        if (this.e == null) {
            long j = this.h;
            if (j != 0) {
                short[] sArr = new short[4];
                nativeGetRectangle(j, sArr);
                this.e = new Rectangle(sArr[0], sArr[1], sArr[2], sArr[3]);
            }
        }
        return this.e;
    }

    public int d() {
        if (this.d == null) {
            this.d = Integer.valueOf(nativeGetQuality(this.h));
        }
        return this.d.intValue();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public char e() {
        if (this.a == null) {
            this.a = Character.valueOf(nativeGetValue(this.h));
        }
        return this.a.charValue();
    }

    public boolean g() {
        if (this.c == null) {
            this.c = Boolean.valueOf(nativeIsUncertain(this.h));
        }
        return this.c.booleanValue();
    }

    public int getHeight() {
        if (this.b == null) {
            this.b = Integer.valueOf(nativeGetHeight(this.h));
        }
        return this.b.intValue();
    }

    public String toString() {
        return String.valueOf(e());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeCharArray(new char[]{e()});
        parcel.writeInt(getHeight());
        parcel.writeInt(d());
        parcel.writeParcelable(c(), i);
        parcel.writeByte(g() ? (byte) 1 : (byte) 0);
        wg0.a aVarB = b();
        parcel.writeInt(aVarB == null ? -1 : aVarB.ordinal());
    }

    OcrChar(Parcel parcel) {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.h = 0L;
        char[] cArr = new char[1];
        parcel.readCharArray(cArr);
        this.a = Character.valueOf(cArr[0]);
        this.b = Integer.valueOf(parcel.readInt());
        this.d = Integer.valueOf(parcel.readInt());
        this.e = (Rectangle) parcel.readParcelable(Rectangle.class.getClassLoader());
        this.c = Boolean.valueOf(parcel.readByte() == 1);
        int i = parcel.readInt();
        if (i == -1) {
            this.f = null;
        } else {
            this.f = wg0.a.values()[i];
        }
    }
}
