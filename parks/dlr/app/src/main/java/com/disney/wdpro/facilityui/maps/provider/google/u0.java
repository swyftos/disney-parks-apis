package com.disney.wdpro.facilityui.maps.provider.google;

import com.disney.wdpro.facilityui.maps.provider.b;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0004B+\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000eR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/provider/google/u0;", "Lcom/disney/wdpro/facilityui/maps/provider/b;", "S", "T", "Lcom/disney/wdpro/facilityui/maps/provider/i;", "Ljavax/inject/Provider;", "mapAvailableProvider", "mapUnavailableProvider", "Lcom/disney/wdpro/facilityui/maps/provider/j;", "mapStatus", "<init>", "(Ljavax/inject/Provider;Ljavax/inject/Provider;Lcom/disney/wdpro/facilityui/maps/provider/j;)V", "a", "()Lcom/disney/wdpro/facilityui/maps/provider/b;", "Ljavax/inject/Provider;", "Lcom/disney/wdpro/facilityui/maps/provider/j;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class u0<S extends com.disney.wdpro.facilityui.maps.provider.b, T extends com.disney.wdpro.facilityui.maps.provider.b> implements com.disney.wdpro.facilityui.maps.provider.i {

    @NotNull
    private final Provider<S> mapAvailableProvider;

    @NotNull
    private final com.disney.wdpro.facilityui.maps.provider.j mapStatus;

    @NotNull
    private final Provider<T> mapUnavailableProvider;

    public u0(@NotNull Provider<S> provider, @NotNull Provider<T> provider2, @NotNull com.disney.wdpro.facilityui.maps.provider.j jVar) {
        Intrinsics.checkNotNullParameter(provider, "mapAvailableProvider");
        Intrinsics.checkNotNullParameter(provider2, "mapUnavailableProvider");
        Intrinsics.checkNotNullParameter(jVar, "mapStatus");
        this.mapAvailableProvider = provider;
        this.mapUnavailableProvider = provider2;
        this.mapStatus = jVar;
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.i
    @NotNull
    public com.disney.wdpro.facilityui.maps.provider.b a() {
        if (this.mapStatus.a()) {
            Object obj = this.mapAvailableProvider.get();
            Intrinsics.checkNotNull(obj);
            return (com.disney.wdpro.facilityui.maps.provider.b) obj;
        }
        Object obj2 = this.mapUnavailableProvider.get();
        Intrinsics.checkNotNull(obj2);
        return (com.disney.wdpro.facilityui.maps.provider.b) obj2;
    }
}
