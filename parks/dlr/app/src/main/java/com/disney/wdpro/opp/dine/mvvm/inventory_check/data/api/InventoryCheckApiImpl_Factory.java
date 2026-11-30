package com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.opp.dine.mvvm.core.data.api.moo.url.MooUrlBuilder;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class InventoryCheckApiImpl_Factory implements e<InventoryCheckApiImpl> {
    private final j<String> appVersionNameProvider;
    private final j<InventoryBodyBuilder> bodyBuilderProvider;
    private final j<o> crashHelperProvider;
    private final j<h.a> decoderProvider;
    private final j<y> oAuthApiClientProvider;
    private final j<MooUrlBuilder> urlBuilderProvider;

    private InventoryCheckApiImpl_Factory(j<InventoryBodyBuilder> jVar, j<MooUrlBuilder> jVar2, j<y> jVar3, j<h.a> jVar4, j<String> jVar5, j<o> jVar6) {
        this.bodyBuilderProvider = jVar;
        this.urlBuilderProvider = jVar2;
        this.oAuthApiClientProvider = jVar3;
        this.decoderProvider = jVar4;
        this.appVersionNameProvider = jVar5;
        this.crashHelperProvider = jVar6;
    }

    public static InventoryCheckApiImpl_Factory create(j<InventoryBodyBuilder> jVar, j<MooUrlBuilder> jVar2, j<y> jVar3, j<h.a> jVar4, j<String> jVar5, j<o> jVar6) {
        return new InventoryCheckApiImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static InventoryCheckApiImpl newInstance(InventoryBodyBuilder inventoryBodyBuilder, MooUrlBuilder mooUrlBuilder, y yVar, h.a aVar, String str, o oVar) {
        return new InventoryCheckApiImpl(inventoryBodyBuilder, mooUrlBuilder, yVar, aVar, str, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public InventoryCheckApiImpl m194get() {
        return newInstance((InventoryBodyBuilder) this.bodyBuilderProvider.get(), (MooUrlBuilder) this.urlBuilderProvider.get(), (y) this.oAuthApiClientProvider.get(), (h.a) this.decoderProvider.get(), (String) this.appVersionNameProvider.get(), (o) this.crashHelperProvider.get());
    }
}
