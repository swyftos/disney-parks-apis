package com.braze.storage;

import android.content.Context;
import com.braze.storage.m3;
import com.braze.support.StringUtils;
import java.util.concurrent.ConcurrentHashMap;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p275v0.InterfaceC5348h;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class m3 extends DataStoreProvider {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final TriggerDataStoreProvider$Companion f24700d = new TriggerDataStoreProvider$Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f24701e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f24703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p337za.k f24704c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(final Context context, String str, String apiKey) {
        super(context);
        C4448t.f(context, "context");
        C4448t.f(apiKey, "apiKey");
        this.f24702a = str;
        this.f24703b = apiKey;
        this.f24704c = p337za.l.a(new Ka.a() { // from class: a3.R1
            @Override // Ka.a
            public final Object invoke() {
                return m3.a(context, this);
            }
        });
    }

    public static final String a(Context context, m3 m3Var) {
        return StringUtils.getCacheFileSuffix(context, m3Var.f24702a, m3Var.f24703b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC5348h getDataStore() {
        Context context = getContext();
        String str = "com.appboy.storage.triggers.actions" + ((String) this.f24704c.getValue());
        TriggerDataStoreProvider$Companion triggerDataStoreProvider$Companion = f24700d;
        return createOrGetDataStore(C4423q.n(new p301x0.a(context, str, null, null, new k3(triggerDataStoreProvider$Companion), 12, null), new p301x0.a(getContext(), "com.appboy.storage.triggers.re_eligibility" + ((String) this.f24704c.getValue()), null, null, new l3(triggerDataStoreProvider$Companion), 12, null)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f24701e;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return "com.braze.triggers." + ((String) this.f24704c.getValue());
    }
}
