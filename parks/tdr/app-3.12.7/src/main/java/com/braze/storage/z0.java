package com.braze.storage;

import android.content.Context;
import com.braze.support.StringUtils;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ConcurrentHashMap;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p275v0.InterfaceC5348h;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class z0 extends DataStoreProvider {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x0 f24823b = new x0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f24824c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24825a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(Context context, String apiKey) {
        super(context);
        C4448t.f(context, "context");
        C4448t.f(apiKey, "apiKey");
        this.f24825a = apiKey;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC5348h getDataStore() throws NoSuchAlgorithmException {
        return createOrGetDataStore(C4423q.n(p314y0.f.b(getContext(), "com.braze.device_id" + StringUtils.getCacheFileSuffix(getContext(), null, this.f24825a), null, 4, null), new p301x0.a(getContext(), "com.appboy.device", null, null, new y0(), 12, null)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f24824c;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() throws NoSuchAlgorithmException {
        return "com.braze.device_id" + StringUtils.getCacheFileSuffix(getContext(), null, this.f24825a);
    }
}
