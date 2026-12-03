package com.braze.communication.dust;

import Ka.p;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import kotlin.coroutines.jvm.internal.l;
import za.G;
import za.s;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g extends l implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f14288a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(String str, Ca.e eVar) {
        super(2, eVar);
        this.f14288a = str;
    }

    public final Ca.e create(Object obj, Ca.e eVar) {
        return new g(this.f14288a, eVar);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new g(this.f14288a, (Ca.e) obj2).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) throws IOException {
        Da.b.f();
        s.b(obj);
        URLConnection uRLConnectionOpenConnection = new URL(this.f14288a).openConnection();
        uRLConnectionOpenConnection.setRequestProperty("Accept", "text/event-stream");
        uRLConnectionOpenConnection.setDoInput(true);
        uRLConnectionOpenConnection.connect();
        return uRLConnectionOpenConnection;
    }
}
