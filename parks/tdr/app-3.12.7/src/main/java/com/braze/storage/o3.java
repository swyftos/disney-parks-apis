package com.braze.storage;

import android.content.Context;
import com.braze.storage.o3;
import com.braze.support.StringUtils;
import java.util.concurrent.ConcurrentHashMap;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p275v0.InterfaceC5348h;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class o3 extends DataStoreProvider {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f24725d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f24727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p337za.k f24728c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(final Context context, String str, String str2) {
        super(context);
        C4448t.f(context, "context");
        this.f24726a = str;
        this.f24727b = str2;
        this.f24728c = p337za.l.a(new Ka.a() { // from class: a3.g2
            @Override // Ka.a
            public final Object invoke() {
                return o3.a(context, this);
            }
        });
    }

    public static final String a(Context context, o3 o3Var) {
        return StringUtils.getCacheFileSuffix(context, o3Var.f24726a, o3Var.f24727b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC5348h getDataStore() {
        return createOrGetDataStore(C4423q.n(p314y0.f.b(getContext(), "com.appboy.storage.user_cache.v3" + ((String) this.f24728c.getValue()), null, 4, null), p314y0.f.b(getContext(), "com.braze.storage.user_cache.push_token_store" + ((String) this.f24728c.getValue()), null, 4, null)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f24725d;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return "com.braze.user_cache" + ((String) this.f24728c.getValue());
    }
}
