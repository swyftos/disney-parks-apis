package com.disney.wdpro.opp.dine.mvvm.core.di;

import android.content.Context;
import com.disney.wdpro.opp.dine.data.db.MobileOrderDatabase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderDatabaseModule_ProvideMobileOrderDatabaseFactory implements e<MobileOrderDatabase> {
    private final j<Context> contextProvider;
    private final MobileOrderDatabaseModule module;

    private MobileOrderDatabaseModule_ProvideMobileOrderDatabaseFactory(MobileOrderDatabaseModule mobileOrderDatabaseModule, j<Context> jVar) {
        this.module = mobileOrderDatabaseModule;
        this.contextProvider = jVar;
    }

    public static MobileOrderDatabaseModule_ProvideMobileOrderDatabaseFactory create(MobileOrderDatabaseModule mobileOrderDatabaseModule, j<Context> jVar) {
        return new MobileOrderDatabaseModule_ProvideMobileOrderDatabaseFactory(mobileOrderDatabaseModule, jVar);
    }

    public static MobileOrderDatabase provideMobileOrderDatabase(MobileOrderDatabaseModule mobileOrderDatabaseModule, Context context) {
        return (MobileOrderDatabase) i.e(mobileOrderDatabaseModule.provideMobileOrderDatabase(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderDatabase m91get() {
        return provideMobileOrderDatabase(this.module, (Context) this.contextProvider.get());
    }
}
