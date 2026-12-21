package com.braze.storage;

import android.content.Context;
import com.braze.storage.y2;
import com.braze.support.StringUtils;
import java.util.concurrent.ConcurrentHashMap;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p275v0.InterfaceC5348h;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class y2 extends DataStoreProvider {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final SdkMetadataDataStoreProvider$Companion f24816d = new SdkMetadataDataStoreProvider$Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f24817e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f24819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p337za.k f24820c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(final Context context, String str, String apiKey) {
        super(context);
        C4448t.f(context, "context");
        C4448t.f(apiKey, "apiKey");
        this.f24818a = str;
        this.f24819b = apiKey;
        this.f24820c = p337za.l.a(new Ka.a() { // from class: a3.w3
            @Override // Ka.a
            public final Object invoke() {
                return y2.a(context, this);
            }
        });
    }

    public static final String a(Context context, y2 y2Var) {
        return StringUtils.getCacheFileSuffix(context, y2Var.f24818a, y2Var.f24819b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC5348h getDataStore() {
        return createOrGetDataStore(C4423q.e(new p301x0.a(getContext(), "com.braze.storage.sdk_metadata_cache" + ((String) this.f24820c.getValue()), null, null, new x2(f24816d), 12, null)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f24817e;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return "com.braze.sdk_metadata" + ((String) this.f24820c.getValue());
    }
}
