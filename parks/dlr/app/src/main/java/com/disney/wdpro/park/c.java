package com.disney.wdpro.park;

import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/park/c;", "", "<init>", "()V", "Lcom/disney/wdpro/park/n;", "provider", "Lcom/disney/wdpro/commons/deeplink/a0;", "a", "(Lcom/disney/wdpro/park/n;)Lcom/disney/wdpro/commons/deeplink/a0;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c {
    public static final int $stable = 0;

    @Singleton
    @NotNull
    public final com.disney.wdpro.commons.deeplink.a0 a(@NotNull n provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return provider;
    }
}
