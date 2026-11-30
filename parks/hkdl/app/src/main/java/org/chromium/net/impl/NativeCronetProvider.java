package org.chromium.net.impl;

import android.content.Context;
import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class NativeCronetProvider extends org.chromium.net.g {
    private final HttpEngineNativeProvider c;

    public NativeCronetProvider(Context context) {
        super(context);
        this.c = new HttpEngineNativeProvider(this.a);
    }

    private boolean i() {
        org.chromium.net.httpflags.c.b bVar;
        return HttpEngineNativeProvider.i() && (bVar = k1.a(this.a, t0.d.CRONET_SOURCE_STATICALLY_LINKED).b().get("Cronet_OverrideNativeCronetWithHttpEngine")) != null && bVar.d();
    }

    @Override // org.chromium.net.g
    public org.chromium.net.e.a c() {
        return i() ? this.c.c() : new org.chromium.net.i.a(new m1(this.a));
    }

    @Override // org.chromium.net.g
    public String e() {
        return "App-Packaged-Cronet-Provider";
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof NativeCronetProvider) && this.a.equals(((NativeCronetProvider) obj).a);
        }
        return true;
    }

    @Override // org.chromium.net.g
    public String f() {
        return i() ? this.c.f() : ImplVersion.getCronetVersion();
    }

    @Override // org.chromium.net.g
    public boolean g() {
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{NativeCronetProvider.class, this.a});
    }
}
