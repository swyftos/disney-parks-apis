package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(VersionedParcel versionedParcel) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f17902a = versionedParcel.p(iconCompat.f17902a, 1);
        iconCompat.f17904c = versionedParcel.j(iconCompat.f17904c, 2);
        iconCompat.f17905d = versionedParcel.r(iconCompat.f17905d, 3);
        iconCompat.f17906e = versionedParcel.p(iconCompat.f17906e, 4);
        iconCompat.f17907f = versionedParcel.p(iconCompat.f17907f, 5);
        iconCompat.f17908g = (ColorStateList) versionedParcel.r(iconCompat.f17908g, 6);
        iconCompat.f17910i = versionedParcel.t(iconCompat.f17910i, 7);
        iconCompat.f17911j = versionedParcel.t(iconCompat.f17911j, 8);
        iconCompat.j();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, VersionedParcel versionedParcel) {
        versionedParcel.x(true, true);
        iconCompat.k(versionedParcel.f());
        int i10 = iconCompat.f17902a;
        if (-1 != i10) {
            versionedParcel.F(i10, 1);
        }
        byte[] bArr = iconCompat.f17904c;
        if (bArr != null) {
            versionedParcel.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f17905d;
        if (parcelable != null) {
            versionedParcel.H(parcelable, 3);
        }
        int i11 = iconCompat.f17906e;
        if (i11 != 0) {
            versionedParcel.F(i11, 4);
        }
        int i12 = iconCompat.f17907f;
        if (i12 != 0) {
            versionedParcel.F(i12, 5);
        }
        ColorStateList colorStateList = iconCompat.f17908g;
        if (colorStateList != null) {
            versionedParcel.H(colorStateList, 6);
        }
        String str = iconCompat.f17910i;
        if (str != null) {
            versionedParcel.J(str, 7);
        }
        String str2 = iconCompat.f17911j;
        if (str2 != null) {
            versionedParcel.J(str2, 8);
        }
    }
}
