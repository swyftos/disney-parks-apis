package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.a;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(a aVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f7095a = aVar.p(iconCompat.f7095a, 1);
        iconCompat.f7097c = aVar.j(iconCompat.f7097c, 2);
        iconCompat.f7098d = aVar.r(iconCompat.f7098d, 3);
        iconCompat.f7099e = aVar.p(iconCompat.f7099e, 4);
        iconCompat.f7100f = aVar.p(iconCompat.f7100f, 5);
        iconCompat.f7101g = (ColorStateList) aVar.r(iconCompat.f7101g, 6);
        iconCompat.f7103i = aVar.t(iconCompat.f7103i, 7);
        iconCompat.f7104j = aVar.t(iconCompat.f7104j, 8);
        iconCompat.u();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.x(true, true);
        iconCompat.v(aVar.f());
        int i6 = iconCompat.f7095a;
        if (-1 != i6) {
            aVar.F(i6, 1);
        }
        byte[] bArr = iconCompat.f7097c;
        if (bArr != null) {
            aVar.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f7098d;
        if (parcelable != null) {
            aVar.H(parcelable, 3);
        }
        int i7 = iconCompat.f7099e;
        if (i7 != 0) {
            aVar.F(i7, 4);
        }
        int i8 = iconCompat.f7100f;
        if (i8 != 0) {
            aVar.F(i8, 5);
        }
        ColorStateList colorStateList = iconCompat.f7101g;
        if (colorStateList != null) {
            aVar.H(colorStateList, 6);
        }
        String str = iconCompat.f7103i;
        if (str != null) {
            aVar.J(str, 7);
        }
        String str2 = iconCompat.f7104j;
        if (str2 != null) {
            aVar.J(str2, 8);
        }
    }
}
