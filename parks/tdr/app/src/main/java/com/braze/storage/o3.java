package com.braze.storage;

import ab.InterfaceC1437h;
import android.content.Context;
import com.braze.storage.o3;
import com.braze.support.StringUtils;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class o3 extends DataStoreProvider {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f15247d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final za.k f15250c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(final Context context, String str, String str2) {
        super(context);
        kotlin.jvm.internal.t.f(context, "context");
        this.f15248a = str;
        this.f15249b = str2;
        this.f15250c = za.l.a(new Ka.a() { // from class: b3.g2
            public final Object invoke() {
                return o3.a(context, this);
            }
        });
    }

    public static final String a(Context context, o3 o3Var) {
        return StringUtils.getCacheFileSuffix(context, o3Var.f15248a, o3Var.f15249b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1437h getDataStore() {
        return createOrGetDataStore(kotlin.collections.q.n(new p118y0.a[]{p123z0.f.b(getContext(), "com.appboy.storage.user_cache.v3" + ((String) this.f15250c.getValue()), null, 4, null), p123z0.f.b(getContext(), "com.braze.storage.user_cache.push_token_store" + ((String) this.f15250c.getValue()), null, 4, null)}));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f15247d;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return "com.braze.user_cache" + ((String) this.f15250c.getValue());
    }
}
