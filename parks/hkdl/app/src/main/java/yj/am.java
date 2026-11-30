package yj;

import com.baidu.platform.comapi.bmsdk.BmLocated;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class am {
    public final String a;
    public final int b;
    public final aj.c c;

    public am(String str) {
        aj.c cVar = new aj.c("SrmPayloadSplitter");
        Intrinsics.checkNotNullParameter(str, "appVersion");
        Intrinsics.checkNotNullParameter(cVar, "logger");
        this.a = str;
        this.b = BmLocated.ALIGN_RIGHT;
        this.c = cVar;
    }
}
