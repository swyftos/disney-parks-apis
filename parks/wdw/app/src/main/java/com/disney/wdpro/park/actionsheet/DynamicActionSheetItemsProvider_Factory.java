package com.disney.wdpro.park.actionsheet;

import android.content.Context;
import com.disney.wdpro.commons.utils.a;
import jm0.e;
import jm0.j;
import oo.i;

/* JADX INFO: loaded from: classes22.dex */
public final class DynamicActionSheetItemsProvider_Factory implements e<DynamicActionSheetItemsProvider> {
    private final j<a> appVersionUtilsProvider;
    private final j<Context> contextProvider;
    private final j<i> dynamicActionSheetRepositoryProvider;

    private DynamicActionSheetItemsProvider_Factory(j<Context> jVar, j<a> jVar2, j<i> jVar3) {
        this.contextProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
        this.dynamicActionSheetRepositoryProvider = jVar3;
    }

    public static DynamicActionSheetItemsProvider_Factory create(j<Context> jVar, j<a> jVar2, j<i> jVar3) {
        return new DynamicActionSheetItemsProvider_Factory(jVar, jVar2, jVar3);
    }

    public static DynamicActionSheetItemsProvider newInstance(Context context, a aVar, i iVar) {
        return new DynamicActionSheetItemsProvider(context, aVar, iVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DynamicActionSheetItemsProvider m0get() {
        return newInstance((Context) this.contextProvider.get(), (a) this.appVersionUtilsProvider.get(), (i) this.dynamicActionSheetRepositoryProvider.get());
    }
}
