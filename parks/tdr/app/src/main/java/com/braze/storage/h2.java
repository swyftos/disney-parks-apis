package com.braze.storage;

import ab.InterfaceC1437h;
import android.content.Context;
import com.braze.storage.h2;
import com.braze.support.StringUtils;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class h2 extends DataStoreProvider {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final PushDeliveryDataStoreProvider$Companion f15180c = new PushDeliveryDataStoreProvider$Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f15181d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final za.k f15183b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(final Context context, String str) {
        super(context);
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(str, "apiKey");
        this.f15182a = str;
        this.f15183b = za.l.a(new Ka.a() { // from class: b3.q1
            public final Object invoke() {
                return h2.a(context, this);
            }
        });
    }

    public static final String a(Context context, h2 h2Var) {
        return StringUtils.getCacheFileSuffix(context, null, h2Var.f15182a);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1437h getDataStore() {
        return createOrGetDataStore(kotlin.collections.q.e(new p118y0.a(getContext(), "com.braze.storage.braze_push_delivery_storage" + ((String) this.f15183b.getValue()), null, null, new g2(f15180c), 12, null)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f15181d;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return "com.braze.push_delivery." + this.f15182a;
    }
}
