package com.braze.storage;

import ab.InterfaceC1437h;
import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.storage.o2;
import com.braze.support.StringUtils;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.U;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class o2 extends DataStoreProvider {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final PushMaxDataStoreProvider$Companion f15242d = new PushMaxDataStoreProvider$Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f15243e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final za.k f15246c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(final Context context, String str, String str2) {
        super(context);
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(str2, "apiKey");
        this.f15244a = str;
        this.f15245b = str2;
        this.f15246c = za.l.a(new Ka.a() { // from class: b3.f2
            public final Object invoke() {
                return o2.a(context, this);
            }
        });
    }

    public static final String a(Context context, o2 o2Var) {
        return StringUtils.getCacheFileSuffix(context, o2Var.f15244a, o2Var.f15245b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1437h getDataStore() {
        return createOrGetDataStore(kotlin.collections.q.n(new p118y0.a[]{p123z0.f.a(getContext(), "com.braze.storage.braze_push_max_metadata" + ((String) this.f15246c.getValue()), U.c(DataStoreKey.PUSH_MAX_LAST_UPDATE.getKey())), new p118y0.a(getContext(), "com.braze.storage.braze_push_max_storage" + ((String) this.f15246c.getValue()), null, null, new n2(f15242d), 12, null)}));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f15243e;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return "com.braze.pushmax" + ((String) this.f15246c.getValue());
    }
}
