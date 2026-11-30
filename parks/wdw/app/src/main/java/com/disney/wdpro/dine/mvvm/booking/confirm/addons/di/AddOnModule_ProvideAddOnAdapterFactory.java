package com.disney.wdpro.dine.mvvm.booking.confirm.addons.di;

import android.content.Context;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnAdapter;
import java.util.Map;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class AddOnModule_ProvideAddOnAdapterFactory implements e<AddOnAdapter> {
    private final j<Context> contextProvider;
    private final j<Map<Integer, c<?, ?>>> mapProvider;
    private final AddOnModule module;

    private AddOnModule_ProvideAddOnAdapterFactory(AddOnModule addOnModule, j<Context> jVar, j<Map<Integer, c<?, ?>>> jVar2) {
        this.module = addOnModule;
        this.contextProvider = jVar;
        this.mapProvider = jVar2;
    }

    public static AddOnModule_ProvideAddOnAdapterFactory create(AddOnModule addOnModule, j<Context> jVar, j<Map<Integer, c<?, ?>>> jVar2) {
        return new AddOnModule_ProvideAddOnAdapterFactory(addOnModule, jVar, jVar2);
    }

    public static AddOnAdapter provideAddOnAdapter(AddOnModule addOnModule, Context context, Map<Integer, c<?, ?>> map) {
        return (AddOnAdapter) i.e(addOnModule.provideAddOnAdapter(context, map));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnAdapter m154get() {
        return provideAddOnAdapter(this.module, (Context) this.contextProvider.get(), (Map) this.mapProvider.get());
    }
}
