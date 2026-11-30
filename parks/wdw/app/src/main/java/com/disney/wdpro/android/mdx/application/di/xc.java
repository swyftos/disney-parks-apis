package com.disney.wdpro.android.mdx.application.di;

import java.util.Objects;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes32.dex */
public class xc {
    @Singleton
    s60.k a(com.disney.wdpro.android.mdx.application.d dVar) {
        return dVar;
    }

    @Singleton
    z60.a b(com.disney.wdpro.android.mdx.application.settings.e eVar) {
        return eVar;
    }

    @Singleton
    s60.l c(final com.disney.wdpro.android.mdx.application.g gVar) {
        Objects.requireNonNull(gVar);
        return new s60.l() { // from class: com.disney.wdpro.android.mdx.application.di.wc
            public final void a(int i) {
                gVar.h(i);
            }
        };
    }
}
