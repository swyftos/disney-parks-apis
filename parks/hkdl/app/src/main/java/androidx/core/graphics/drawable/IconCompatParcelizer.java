package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.a;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f7392a = aVar.p(iconCompat.f7392a, 1);
        iconCompat.f7394c = aVar.j(iconCompat.f7394c, 2);
        iconCompat.f7395d = aVar.r(iconCompat.f7395d, 3);
        iconCompat.f7396e = aVar.p(iconCompat.f7396e, 4);
        iconCompat.f7397f = aVar.p(iconCompat.f7397f, 5);
        iconCompat.f7398g = (ColorStateList) aVar.r(iconCompat.f7398g, 6);
        iconCompat.f7400i = aVar.t(iconCompat.f7400i, 7);
        iconCompat.f7401j = aVar.t(iconCompat.f7401j, 8);
        iconCompat.k();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.x(true, true);
        iconCompat.l(aVar.f());
        int i6 = iconCompat.f7392a;
        if (-1 != i6) {
            aVar.F(i6, 1);
        }
        byte[] bArr = iconCompat.f7394c;
        if (bArr != null) {
            aVar.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f7395d;
        if (parcelable != null) {
            aVar.H(parcelable, 3);
        }
        int i7 = iconCompat.f7396e;
        if (i7 != 0) {
            aVar.F(i7, 4);
        }
        int i8 = iconCompat.f7397f;
        if (i8 != 0) {
            aVar.F(i8, 5);
        }
        ColorStateList colorStateList = iconCompat.f7398g;
        if (colorStateList != null) {
            aVar.H(colorStateList, 6);
        }
        String str = iconCompat.f7400i;
        if (str != null) {
            aVar.J(str, 7);
        }
        String str2 = iconCompat.f7401j;
        if (str2 != null) {
            aVar.J(str2, 8);
        }
    }
}
