package androidx.appcompat.app;

import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: compiled from: LocaleOverlayHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class v {
    private static p047j0.h a(p047j0.h hVar, p047j0.h hVar2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i5 = 0;
        while (i5 < hVar.f() + hVar2.f()) {
            Locale localeC = i5 < hVar.f() ? hVar.c(i5) : hVar2.c(i5 - hVar.f());
            if (localeC != null) {
                linkedHashSet.add(localeC);
            }
            i5++;
        }
        return p047j0.h.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    static p047j0.h b(p047j0.h hVar, p047j0.h hVar2) {
        return (hVar == null || hVar.e()) ? p047j0.h.d() : a(hVar, hVar2);
    }
}
