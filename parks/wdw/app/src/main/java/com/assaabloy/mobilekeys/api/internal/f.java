package com.assaabloy.mobilekeys.api.internal;

import android.content.Context;
import com.assaabloy.mobilekeys.api.EventReceiver;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public class f<ListenerType> implements EventReceiver {

    @NotNull
    private final com.assaabloy.mobilekeys.api.internal.a.e broadcaster;

    @Nullable
    private ListenerType connectionListener;

    @NotNull
    private final Class<?> eventClass;

    @NotNull
    private final d<ListenerType> eventReceivedCallback;

    public interface d<T> {
        void eventReceived(T t, @NotNull Object obj);
    }

    public f(@NotNull Context context, @NotNull Class<?> cls, @NotNull d<ListenerType> dVar) {
        Intrinsics.checkNotNullParameter(context, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(cls, ResidentOffersDataFactory.EMPTY_STRING);
        Intrinsics.checkNotNullParameter(dVar, ResidentOffersDataFactory.EMPTY_STRING);
        this.eventClass = cls;
        this.eventReceivedCallback = dVar;
        com.assaabloy.mobilekeys.api.internal.a.e eVarE = com.assaabloy.mobilekeys.api.internal.a.e.e(context.getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(eVarE, ResidentOffersDataFactory.EMPTY_STRING);
        this.broadcaster = eVarE;
    }

    @Override // com.assaabloy.mobilekeys.api.EventReceiver
    public void onEvent(@NotNull Object obj) {
        Intrinsics.checkNotNullParameter(obj, ResidentOffersDataFactory.EMPTY_STRING);
        ListenerType listenertype = this.connectionListener;
        if (listenertype != null) {
            this.eventReceivedCallback.eventReceived(listenertype, obj);
        }
    }

    public void registerReceiver(ListenerType listenertype) {
        this.connectionListener = listenertype;
        com.assaabloy.mobilekeys.api.internal.a.e.a(this, this.eventClass);
    }

    public void unregisterReceiver() {
        this.connectionListener = null;
        com.assaabloy.mobilekeys.api.internal.a.e.c(this, this.eventClass);
    }
}
