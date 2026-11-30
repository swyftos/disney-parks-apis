package com.baidu.mapauto.auth.org.spongycastle.util;

import java.security.PrivilegedAction;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class b implements PrivilegedAction {
    public final /* synthetic */ String a = "org.spongycastle.asn1.allow_unsafe_integer";

    @Override // java.security.PrivilegedAction
    public final Object run() {
        Map map = (Map) c.a.get();
        String str = this.a;
        return map != null ? map.get(str) : System.getProperty(str);
    }
}
