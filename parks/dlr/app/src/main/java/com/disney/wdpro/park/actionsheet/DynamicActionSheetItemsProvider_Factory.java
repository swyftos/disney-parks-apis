package com.disney.wdpro.park.actionsheet;

import android.content.Context;
import com.disney.wdpro.commons.utils.a;
import tk0.e;
import tk0.j;
import yn.h;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class DynamicActionSheetItemsProvider_Factory implements e<DynamicActionSheetItemsProvider> {
    private final j<a> appVersionUtilsProvider;
    private final j<Context> contextProvider;
    private final j<h> dynamicActionSheetRepositoryProvider;

    private DynamicActionSheetItemsProvider_Factory(j<Context> jVar, j<a> jVar2, j<h> jVar3) {
        this.contextProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
        this.dynamicActionSheetRepositoryProvider = jVar3;
    }

    public static DynamicActionSheetItemsProvider_Factory create(j<Context> jVar, j<a> jVar2, j<h> jVar3) {
        return new DynamicActionSheetItemsProvider_Factory(jVar, jVar2, jVar3);
    }

    public static DynamicActionSheetItemsProvider newInstance(Context context, a aVar, h hVar) {
        return new DynamicActionSheetItemsProvider(context, aVar, hVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DynamicActionSheetItemsProvider m0get() {
        return newInstance((Context) this.contextProvider.get(), (a) this.appVersionUtilsProvider.get(), (h) this.dynamicActionSheetRepositoryProvider.get());
    }
}
