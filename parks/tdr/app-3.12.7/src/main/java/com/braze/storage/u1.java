package com.braze.storage;

import android.content.Context;
import com.braze.storage.u1;
import com.braze.support.StringUtils;
import java.util.concurrent.ConcurrentHashMap;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p275v0.InterfaceC5348h;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class u1 extends DataStoreProvider {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EventDuplicationValidatorDataStoreProvider$Companion f24787d = new EventDuplicationValidatorDataStoreProvider$Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f24788e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f24790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p337za.k f24791c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(final Context context, String str, String apiKey) {
        super(context);
        C4448t.f(context, "context");
        C4448t.f(apiKey, "apiKey");
        this.f24789a = str;
        this.f24790b = apiKey;
        this.f24791c = p337za.l.a(new Ka.a() { // from class: a3.f3
            @Override // Ka.a
            public final Object invoke() {
                return u1.a(context, this);
            }
        });
    }

    public static final String a(Context context, u1 u1Var) {
        return StringUtils.getCacheFileSuffix(context, u1Var.f24789a, u1Var.f24790b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC5348h getDataStore() {
        return createOrGetDataStore(C4423q.e(new p301x0.a(getContext(), "com.appboy.storage.event_data_validator" + ((String) this.f24791c.getValue()), null, null, new t1(f24787d), 12, null)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f24788e;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return "com.braze.storage.event_data_validator" + ((String) this.f24791c.getValue());
    }
}
