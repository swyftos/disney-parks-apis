package com.disney.commerce.hkdlcommercelib.di;

import android.content.Context;
import com.disney.commerce.hkdlcommercelib.repos.database.HKDLCommerceDatabase;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLCommerceModule_ProvideCommerceDatabaseFactory implements e<HKDLCommerceDatabase> {
    private final j<Context> contextProvider;
    private final HKDLCommerceModule module;

    private HKDLCommerceModule_ProvideCommerceDatabaseFactory(HKDLCommerceModule hKDLCommerceModule, j<Context> jVar) {
        this.module = hKDLCommerceModule;
        this.contextProvider = jVar;
    }

    public static HKDLCommerceModule_ProvideCommerceDatabaseFactory create(HKDLCommerceModule hKDLCommerceModule, j<Context> jVar) {
        return new HKDLCommerceModule_ProvideCommerceDatabaseFactory(hKDLCommerceModule, jVar);
    }

    public static HKDLCommerceDatabase provideCommerceDatabase(HKDLCommerceModule hKDLCommerceModule, Context context) {
        return (HKDLCommerceDatabase) i.e(hKDLCommerceModule.provideCommerceDatabase(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HKDLCommerceDatabase m102get() {
        return provideCommerceDatabase(this.module, (Context) this.contextProvider.get());
    }
}
