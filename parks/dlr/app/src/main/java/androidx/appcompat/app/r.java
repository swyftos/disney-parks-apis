package androidx.appcompat.app;

import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
final class r {
    private static t4.j a(t4.j jVar, t4.j jVar2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i6 = 0;
        while (i6 < jVar.g() + jVar2.g()) {
            Locale localeC = i6 < jVar.g() ? jVar.c(i6) : jVar2.c(i6 - jVar.g());
            if (localeC != null) {
                linkedHashSet.add(localeC);
            }
            i6++;
        }
        return t4.j.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    static t4.j b(t4.j jVar, t4.j jVar2) {
        return (jVar == null || jVar.f()) ? t4.j.e() : a(jVar, jVar2);
    }
}
