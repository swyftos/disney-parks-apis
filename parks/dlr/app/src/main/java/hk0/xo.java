package hk0;

import com.venuenext.vncoredata.utils.Utils;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class xo {
    public static final String a(vn vnVar, so soVar) {
        String strA;
        if (so.LOW != soVar) {
            if (soVar != null) {
                synchronized (xf.c) {
                }
            }
            strA = Utils.Str.EMPTY_STRING;
        } else {
            strA = soVar.a();
        }
        return "AttributedRunnable:" + vnVar.a.a + ':' + CollectionsKt.joinToString$default(vnVar.b, ":", null, null, 0, null, null, 62, null) + strA;
    }
}
