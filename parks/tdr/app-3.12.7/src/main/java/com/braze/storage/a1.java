package com.braze.storage;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.storage.a1;
import com.braze.support.StringUtils;
import java.util.concurrent.ConcurrentHashMap;
import p144kotlin.collections.C4423q;
import p144kotlin.collections.U;
import p144kotlin.jvm.internal.C4448t;
import p275v0.InterfaceC5348h;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a1 extends DataStoreProvider {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f24594d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f24596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p337za.k f24597c;

    static {
        new DustDataStoreProvider$Companion(null);
        f24594d = new ConcurrentHashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(final Context context, String str, String apiKey) {
        super(context);
        C4448t.f(context, "context");
        C4448t.f(apiKey, "apiKey");
        this.f24595a = str;
        this.f24596b = apiKey;
        this.f24597c = p337za.l.a(new Ka.a() { // from class: a3.D0
            @Override // Ka.a
            public final Object invoke() {
                return a1.a(context, this);
            }
        });
    }

    public static final String a(Context context, a1 a1Var) {
        return StringUtils.getCacheFileSuffix(context, a1Var.f24595a, a1Var.f24596b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC5348h getDataStore() {
        return createOrGetDataStore(C4423q.e(p314y0.f.a(getContext(), "com.braze.managers.dust.metadata" + ((String) this.f24597c.getValue()), U.c(DataStoreKey.MITE_KEY.getKey()))));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f24594d;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return "com.braze.dust" + ((String) this.f24597c.getValue());
    }
}
