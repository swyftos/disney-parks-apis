package com.disney.wdpro.park.map;

import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/park/map/b;", "", "<init>", "()V", "Ljavax/inject/Provider;", "Lcom/disney/wdpro/facilityui/maps/provider/a;", "mapProviderFactory", "", "a", "(Ljavax/inject/Provider;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b {
    public static final int $stable = 0;

    @NotNull
    public static final b INSTANCE = new b();

    private b() {
    }

    public final void a(@NotNull Provider<com.disney.wdpro.facilityui.maps.provider.a> mapProviderFactory) {
        Intrinsics.checkNotNullParameter(mapProviderFactory, "mapProviderFactory");
        bl.d.a.a(new h(mapProviderFactory, null, 2, null));
    }
}
