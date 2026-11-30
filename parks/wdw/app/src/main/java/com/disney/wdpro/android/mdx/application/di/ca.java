package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.photopass_plus.host_app.PhotoPassPlusHostContext;

/* JADX INFO: loaded from: classes32.dex */
public final class ca implements jm0.e<PhotoPassPlusHostContext> {
    private final jm0.j<Context> contextProvider;
    private final aa module;

    public static PhotoPassPlusHostContext b(aa aaVar, Context context) {
        return (PhotoPassPlusHostContext) jm0.i.e(aaVar.c(context));
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public PhotoPassPlusHostContext get() {
        return b(this.module, (Context) this.contextProvider.get());
    }
}
