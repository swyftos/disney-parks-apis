package com.braze.storage;

import ab.InterfaceC1437h;
import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class j3 extends DataStoreProvider {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f15200b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15201a;

    static {
        new TriggerAssetDataStoreProvider$Companion(null);
        f15200b = new ConcurrentHashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(Context context, String str) {
        super(context);
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(str, "apiKey");
        this.f15201a = str;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1437h getDataStore() {
        return createOrGetDataStore(kotlin.collections.q.e(p123z0.f.b(getContext(), "com.appboy.storage.triggers.local_assets." + this.f15201a, null, 4, null)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f15200b;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return "com.braze.triggers.assets." + this.f15201a;
    }
}
