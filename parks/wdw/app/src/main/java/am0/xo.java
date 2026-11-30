package am0;

import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes31.dex */
public abstract class xo {
    public static final String a(vn vnVar, so soVar) {
        String strA;
        if (so.LOW != soVar) {
            if (soVar != null) {
                synchronized (xf.c) {
                }
            }
            strA = "";
        } else {
            strA = soVar.a();
        }
        return "AttributedRunnable:" + vnVar.a.a + ':' + CollectionsKt.joinToString$default(vnVar.b, ":", null, null, 0, null, null, 62, null) + strA;
    }
}
