package com.braze.storage;

import ab.InterfaceC1437h;
import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.storage.d3;
import com.braze.support.StringUtils;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.U;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d3 extends DataStoreProvider {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final SessionStorageDataStoreProvider$Companion f15141d = new SessionStorageDataStoreProvider$Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f15142e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final za.k f15145c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(final Context context, String str, String str2) {
        super(context);
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(str2, "apiKey");
        this.f15143a = str;
        this.f15144b = str2;
        this.f15145c = za.l.a(new Ka.a() { // from class: b3.k1
            public final Object invoke() {
                return d3.a(context, this);
            }
        });
    }

    public static final String a(Context context, d3 d3Var) {
        return StringUtils.getCacheFileSuffix(context, d3Var.f15143a, d3Var.f15144b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1437h getDataStore() {
        return createOrGetDataStore(kotlin.collections.q.n(new p118y0.a[]{p123z0.f.a(getContext(), "com.appboy.storage.session_storage" + ((String) this.f15145c.getValue()), U.c(DataStoreKey.CURRENT_OPEN_SESSION_ID.getKey())), new p118y0.a(getContext(), "com.appboy.storage.session_storage" + ((String) this.f15145c.getValue()), null, null, new c3(f15141d), 12, null)}));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f15142e;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return "com.braze.session_storage" + ((String) this.f15145c.getValue());
    }
}
