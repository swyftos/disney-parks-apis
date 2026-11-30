package i6;

import a7.m;
import b8.s;
import c6.k;
import com.google.common.base.p;
import com.google.common.collect.l0;
import j6.i;
import j6.j;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class g {
    public static k a(j jVar, String str, i iVar, int i, Map<String, String> map) {
        return new k.b().i(iVar.b(str)).h(iVar.a).g(iVar.b).f(g(jVar, iVar)).b(i).e(map).a();
    }

    public static e7.g b(c6.g gVar, int i, j jVar) throws IOException {
        return c(gVar, i, jVar, 0);
    }

    public static e7.g c(c6.g gVar, int i, j jVar, int i2) throws IOException {
        if (jVar.n() == null) {
            return null;
        }
        a7.g gVarF = f(i, jVar.b);
        try {
            d(gVarF, gVar, jVar, i2, true);
            return gVarF.b();
        } finally {
            gVarF.release();
        }
    }

    private static void d(a7.g gVar, c6.g gVar2, j jVar, int i, boolean z) throws IOException {
        i iVar = (i) p.s(jVar.n());
        if (z) {
            i iVarM = jVar.m();
            if (iVarM == null) {
                return;
            }
            i iVarA = iVar.a(iVarM, ((j6.b) jVar.c.get(i)).a);
            if (iVarA == null) {
                e(gVar2, jVar, i, gVar, iVar);
                iVar = iVarM;
            } else {
                iVar = iVarA;
            }
        }
        e(gVar2, jVar, i, gVar, iVar);
    }

    private static void e(c6.g gVar, j jVar, int i, a7.g gVar2, i iVar) throws IOException {
        new m(gVar, a(jVar, ((j6.b) jVar.c.get(i)).a, iVar, 0, l0.n()), jVar.b, 0, null, gVar2).a();
    }

    private static a7.g f(int i, androidx.media3.common.a aVar) {
        String str = aVar.n;
        return new a7.d((str == null || !(str.startsWith("video/webm") || str.startsWith("audio/webm"))) ? new y7.h(s.a.a, 32) : new w7.e(s.a.a, 2), i, aVar);
    }

    public static String g(j jVar, i iVar) {
        String strK = jVar.k();
        return strK != null ? strK : iVar.b(((j6.b) jVar.c.get(0)).a).toString();
    }
}
