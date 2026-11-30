package o6;

import j6.j;
import java.util.Map;
import p6.i;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class g {
    public static j a(p6.j jVar, String str, i iVar, int i, Map<String, String> map) {
        return new j.b().i(iVar.b(str)).h(iVar.a).g(iVar.b).f(b(jVar, iVar)).b(i).e(map).a();
    }

    public static String b(p6.j jVar, i iVar) {
        String strJ = jVar.j();
        return strJ != null ? strJ : iVar.b(((p6.b) jVar.c.get(0)).a).toString();
    }
}
