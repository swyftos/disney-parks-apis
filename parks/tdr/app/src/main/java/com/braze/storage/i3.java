package com.braze.storage;

import ab.InterfaceC1437h;
import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class i3 extends DataStoreProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f15195a;

    static {
        new StringUtilsDataStoreProvider$Companion(null);
        f15195a = new ConcurrentHashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(Context context) {
        super(context);
        kotlin.jvm.internal.t.f(context, "context");
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1437h getDataStore() {
        return createOrGetDataStore(kotlin.collections.q.e(p123z0.f.b(getContext(), "com.appboy.support.stringutils.cachefilesuffix", null, 4, null)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f15195a;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return "com.appboy.support.stringutils.cachefilesuffix";
    }
}
