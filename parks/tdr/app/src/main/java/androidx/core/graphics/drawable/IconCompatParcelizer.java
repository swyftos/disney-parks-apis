package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(VersionedParcel versionedParcel) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f8550a = versionedParcel.p(iconCompat.f8550a, 1);
        iconCompat.f8552c = versionedParcel.j(iconCompat.f8552c, 2);
        iconCompat.f8553d = versionedParcel.r(iconCompat.f8553d, 3);
        iconCompat.f8554e = versionedParcel.p(iconCompat.f8554e, 4);
        iconCompat.f8555f = versionedParcel.p(iconCompat.f8555f, 5);
        iconCompat.f8556g = (ColorStateList) versionedParcel.r(iconCompat.f8556g, 6);
        iconCompat.f8558i = versionedParcel.t(iconCompat.f8558i, 7);
        iconCompat.f8559j = versionedParcel.t(iconCompat.f8559j, 8);
        iconCompat.j();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, VersionedParcel versionedParcel) {
        versionedParcel.x(true, true);
        iconCompat.k(versionedParcel.f());
        int i5 = iconCompat.f8550a;
        if (-1 != i5) {
            versionedParcel.F(i5, 1);
        }
        byte[] bArr = iconCompat.f8552c;
        if (bArr != null) {
            versionedParcel.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f8553d;
        if (parcelable != null) {
            versionedParcel.H(parcelable, 3);
        }
        int i6 = iconCompat.f8554e;
        if (i6 != 0) {
            versionedParcel.F(i6, 4);
        }
        int i7 = iconCompat.f8555f;
        if (i7 != 0) {
            versionedParcel.F(i7, 5);
        }
        ColorStateList colorStateList = iconCompat.f8556g;
        if (colorStateList != null) {
            versionedParcel.H(colorStateList, 6);
        }
        String str = iconCompat.f8558i;
        if (str != null) {
            versionedParcel.J(str, 7);
        }
        String str2 = iconCompat.f8559j;
        if (str2 != null) {
            versionedParcel.J(str2, 8);
        }
    }
}
