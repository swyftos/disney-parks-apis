package androidx.appcompat.app;

import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: compiled from: LocaleOverlayHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class v {
    private static p106i0.h a(p106i0.h hVar, p106i0.h hVar2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i10 = 0;
        while (i10 < hVar.f() + hVar2.f()) {
            Locale localeC = i10 < hVar.f() ? hVar.c(i10) : hVar2.c(i10 - hVar.f());
            if (localeC != null) {
                linkedHashSet.add(localeC);
            }
            i10++;
        }
        return p106i0.h.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    static p106i0.h b(p106i0.h hVar, p106i0.h hVar2) {
        return (hVar == null || hVar.e()) ? p106i0.h.d() : a(hVar, hVar2);
    }
}
