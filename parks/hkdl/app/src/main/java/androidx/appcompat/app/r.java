package androidx.appcompat.app;

import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class r {
    private static p4.j a(p4.j jVar, p4.j jVar2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i6 = 0;
        while (i6 < jVar.f() + jVar2.f()) {
            Locale localeC = i6 < jVar.f() ? jVar.c(i6) : jVar2.c(i6 - jVar.f());
            if (localeC != null) {
                linkedHashSet.add(localeC);
            }
            i6++;
        }
        return p4.j.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    static p4.j b(p4.j jVar, p4.j jVar2) {
        return (jVar == null || jVar.e()) ? p4.j.d() : a(jVar, jVar2);
    }
}
