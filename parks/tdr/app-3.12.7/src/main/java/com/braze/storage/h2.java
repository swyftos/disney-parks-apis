package com.braze.storage;

import android.content.Context;
import com.braze.storage.h2;
import com.braze.support.StringUtils;
import java.util.concurrent.ConcurrentHashMap;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p275v0.InterfaceC5348h;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class h2 extends DataStoreProvider {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final PushDeliveryDataStoreProvider$Companion f24658c = new PushDeliveryDataStoreProvider$Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f24659d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p337za.k f24661b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(final Context context, String apiKey) {
        super(context);
        C4448t.f(context, "context");
        C4448t.f(apiKey, "apiKey");
        this.f24660a = apiKey;
        this.f24661b = p337za.l.a(new Ka.a() { // from class: a3.q1
            @Override // Ka.a
            public final Object invoke() {
                return h2.a(context, this);
            }
        });
    }

    public static final String a(Context context, h2 h2Var) {
        return StringUtils.getCacheFileSuffix(context, null, h2Var.f24660a);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC5348h getDataStore() {
        return createOrGetDataStore(C4423q.e(new p301x0.a(getContext(), "com.braze.storage.braze_push_delivery_storage" + ((String) this.f24661b.getValue()), null, null, new g2(f24658c), 12, null)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f24659d;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return "com.braze.push_delivery." + this.f24660a;
    }
}
