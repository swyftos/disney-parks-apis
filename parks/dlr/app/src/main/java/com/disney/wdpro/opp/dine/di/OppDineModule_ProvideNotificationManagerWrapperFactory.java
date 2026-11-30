package com.disney.wdpro.opp.dine.di;

import android.content.Context;
import com.disney.wdpro.opp.dine.util.NotificationManagerWrapper;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineModule_ProvideNotificationManagerWrapperFactory implements tk0.e<NotificationManagerWrapper> {
    private final tk0.j<Context> contextProvider;
    private final OppDineModule module;

    private OppDineModule_ProvideNotificationManagerWrapperFactory(OppDineModule oppDineModule, tk0.j<Context> jVar) {
        this.module = oppDineModule;
        this.contextProvider = jVar;
    }

    public static OppDineModule_ProvideNotificationManagerWrapperFactory create(OppDineModule oppDineModule, tk0.j<Context> jVar) {
        return new OppDineModule_ProvideNotificationManagerWrapperFactory(oppDineModule, jVar);
    }

    public static NotificationManagerWrapper provideNotificationManagerWrapper(OppDineModule oppDineModule, Context context) {
        return (NotificationManagerWrapper) tk0.i.e(oppDineModule.provideNotificationManagerWrapper(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NotificationManagerWrapper m1262get() {
        return provideNotificationManagerWrapper(this.module, (Context) this.contextProvider.get());
    }
}
