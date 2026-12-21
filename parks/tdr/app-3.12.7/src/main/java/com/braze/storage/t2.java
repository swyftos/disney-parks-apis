package com.braze.storage;

import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.storage.t2;
import com.braze.support.StringUtils;
import java.util.concurrent.ConcurrentHashMap;
import p144kotlin.collections.C4423q;
import p144kotlin.collections.U;
import p144kotlin.jvm.internal.C4448t;
import p275v0.InterfaceC5348h;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class t2 extends DataStoreProvider {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f24780d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f24782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p337za.k f24783c;

    static {
        new SdkAuthenticationDataStoreProvider$Companion(null);
        f24780d = new ConcurrentHashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(final Context context, String str, String apiKey) {
        super(context);
        C4448t.f(context, "context");
        C4448t.f(apiKey, "apiKey");
        this.f24781a = str;
        this.f24782b = apiKey;
        this.f24783c = p337za.l.a(new Ka.a() { // from class: a3.Y2
            @Override // Ka.a
            public final Object invoke() {
                return t2.a(context, this);
            }
        });
    }

    public static final String a(Context context, t2 t2Var) {
        return StringUtils.getCacheFileSuffix(context, t2Var.f24781a, t2Var.f24782b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC5348h getDataStore() {
        return createOrGetDataStore(C4423q.e(p314y0.f.a(getContext(), "com.braze.storage.sdk_auth_cache" + ((String) this.f24783c.getValue()), U.c(DataStoreKey.SDK_AUTH.getKey()))));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f24780d;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return "com.braze.sdk_auth" + ((String) this.f24783c.getValue());
    }
}
