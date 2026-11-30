package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.a;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f7278a = aVar.p(iconCompat.f7278a, 1);
        iconCompat.f7280c = aVar.j(iconCompat.f7280c, 2);
        iconCompat.f7281d = aVar.r(iconCompat.f7281d, 3);
        iconCompat.f7282e = aVar.p(iconCompat.f7282e, 4);
        iconCompat.f7283f = aVar.p(iconCompat.f7283f, 5);
        iconCompat.f7284g = (ColorStateList) aVar.r(iconCompat.f7284g, 6);
        iconCompat.f7286i = aVar.t(iconCompat.f7286i, 7);
        iconCompat.f7287j = aVar.t(iconCompat.f7287j, 8);
        iconCompat.u();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.x(true, true);
        iconCompat.v(aVar.f());
        int i6 = iconCompat.f7278a;
        if (-1 != i6) {
            aVar.F(i6, 1);
        }
        byte[] bArr = iconCompat.f7280c;
        if (bArr != null) {
            aVar.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f7281d;
        if (parcelable != null) {
            aVar.H(parcelable, 3);
        }
        int i7 = iconCompat.f7282e;
        if (i7 != 0) {
            aVar.F(i7, 4);
        }
        int i8 = iconCompat.f7283f;
        if (i8 != 0) {
            aVar.F(i8, 5);
        }
        ColorStateList colorStateList = iconCompat.f7284g;
        if (colorStateList != null) {
            aVar.H(colorStateList, 6);
        }
        String str = iconCompat.f7286i;
        if (str != null) {
            aVar.J(str, 7);
        }
        String str2 = iconCompat.f7287j;
        if (str2 != null) {
            aVar.J(str2, 8);
        }
    }
}
