package com.disney.wdpro.facilityui.datasources;

import java.util.Map;
import javax.inject.Inject;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B-\b\u0007\u0012\"\u0010\u0007\u001a\u001e\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u0004\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u00040\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fR0\u0010\u0007\u001a\u001e\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u0004\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/facilityui/datasources/b0;", "Lcom/disney/wdpro/facilityui/datasources/a0;", "", "", "Lkotlin/jvm/JvmSuppressWildcards;", "Ljavax/inject/Provider;", "Lcom/disney/wdpro/facilityui/datasources/z;", "genericMapDataSources", "<init>", "(Ljava/util/Map;)V", "mapType", "a", "(Ljava/lang/String;)Lcom/disney/wdpro/facilityui/datasources/z;", "Ljava/util/Map;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b0 implements a0 {

    @NotNull
    private final Map<String, Provider<z>> genericMapDataSources;

    @Inject
    public b0(@NotNull Map<String, Provider<z>> map) {
        Intrinsics.checkNotNullParameter(map, "genericMapDataSources");
        this.genericMapDataSources = map;
    }

    @Override // com.disney.wdpro.facilityui.datasources.a0
    @NotNull
    public z a(@NotNull String mapType) {
        Intrinsics.checkNotNullParameter(mapType, "mapType");
        Object obj = ((Provider) MapsKt.getValue(this.genericMapDataSources, mapType)).get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (z) obj;
    }
}
