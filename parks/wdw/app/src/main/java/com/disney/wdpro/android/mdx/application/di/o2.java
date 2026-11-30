package com.disney.wdpro.android.mdx.application.di;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/android/mdx/application/di/o2;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/park/deeplink/u;", "a", "()Ljava/util/List;", "Lcom/disney/wdpro/android/mdx/application/di/c2;", "provider", "Lcom/disney/wdpro/commons/deeplink/c0;", "b", "(Lcom/disney/wdpro/android/mdx/application/di/c2;)Lcom/disney/wdpro/commons/deeplink/c0;", "Lcom/disney/wdpro/park/deeplink/a;", "branchIoConfigHelper", "Lcom/disney/wdpro/park/deeplink/w;", "d", "(Lcom/disney/wdpro/park/deeplink/a;)Lcom/disney/wdpro/park/deeplink/w;", "Lcom/disney/wdpro/park/deeplink/f;", "branchIoDeepLinkProcessor", "Lcom/disney/wdpro/park/deeplink/v;", "c", "(Lcom/disney/wdpro/park/deeplink/f;)Lcom/disney/wdpro/park/deeplink/v;", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class o2 {
    @Singleton
    @NotNull
    public final List<com.disney.wdpro.park.deeplink.u> a() {
        com.google.common.collect.y0 y0VarU = com.google.common.collect.y0.u(ll.a.values());
        Intrinsics.checkNotNullExpressionValue(y0VarU, "copyOf(...)");
        return y0VarU;
    }

    @Singleton
    @Named("default_deep_link_navigation_provider")
    @NotNull
    public final com.disney.wdpro.commons.deeplink.c0 b(@NotNull c2 provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return provider;
    }

    @Singleton
    @NotNull
    public final com.disney.wdpro.park.deeplink.v c(@NotNull com.disney.wdpro.park.deeplink.f branchIoDeepLinkProcessor) {
        Intrinsics.checkNotNullParameter(branchIoDeepLinkProcessor, "branchIoDeepLinkProcessor");
        return branchIoDeepLinkProcessor;
    }

    @Singleton
    @NotNull
    public final com.disney.wdpro.park.deeplink.w d(@NotNull com.disney.wdpro.park.deeplink.a branchIoConfigHelper) {
        Intrinsics.checkNotNullParameter(branchIoConfigHelper, "branchIoConfigHelper");
        return branchIoConfigHelper;
    }
}
