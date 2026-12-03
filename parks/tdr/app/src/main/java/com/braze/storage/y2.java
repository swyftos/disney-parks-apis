package com.braze.storage;

import ab.InterfaceC1437h;
import android.content.Context;
import com.braze.storage.y2;
import com.braze.support.StringUtils;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class y2 extends DataStoreProvider {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final SdkMetadataDataStoreProvider$Companion f15338d = new SdkMetadataDataStoreProvider$Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f15339e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final za.k f15342c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(final Context context, String str, String str2) {
        super(context);
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(str2, "apiKey");
        this.f15340a = str;
        this.f15341b = str2;
        this.f15342c = za.l.a(new Ka.a() { // from class: b3.w3
            public final Object invoke() {
                return y2.a(context, this);
            }
        });
    }

    public static final String a(Context context, y2 y2Var) {
        return StringUtils.getCacheFileSuffix(context, y2Var.f15340a, y2Var.f15341b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1437h getDataStore() {
        return createOrGetDataStore(kotlin.collections.q.e(new p118y0.a(getContext(), "com.braze.storage.sdk_metadata_cache" + ((String) this.f15342c.getValue()), null, null, new x2(f15338d), 12, null)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f15339e;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return "com.braze.sdk_metadata" + ((String) this.f15342c.getValue());
    }
}
