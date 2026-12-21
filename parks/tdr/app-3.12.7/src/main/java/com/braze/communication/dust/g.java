package com.braze.communication.dust;

import Ka.p;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import p144kotlin.coroutines.jvm.internal.l;
import p337za.G;
import p337za.s;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class g extends l implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f23766a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(String str, Ca.e eVar) {
        super(2, eVar);
        this.f23766a = str;
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Ca.e create(Object obj, Ca.e eVar) {
        return new g(this.f23766a, eVar);
    }

    @Override // Ka.p
    public final Object invoke(Object obj, Object obj2) {
        return new g(this.f23766a, (Ca.e) obj2).invokeSuspend(G.f62060a);
    }

    @Override // p144kotlin.coroutines.jvm.internal.a
    public final Object invokeSuspend(Object obj) throws IOException {
        Da.b.f();
        s.b(obj);
        URLConnection uRLConnectionOpenConnection = new URL(this.f23766a).openConnection();
        uRLConnectionOpenConnection.setRequestProperty("Accept", "text/event-stream");
        uRLConnectionOpenConnection.setDoInput(true);
        uRLConnectionOpenConnection.connect();
        return uRLConnectionOpenConnection;
    }
}
