package com.braze.storage;

import ab.InterfaceC1437h;
import android.content.Context;
import com.braze.storage.k2;
import com.braze.support.StringUtils;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class k2 extends DataStoreProvider {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i2 f15205d = new i2();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f15206e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final za.k f15209c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(final Context context, String str, String str2) {
        super(context);
        kotlin.jvm.internal.t.f(context, "context");
        this.f15207a = str;
        this.f15208b = str2;
        this.f15209c = za.l.a(new Ka.a() { // from class: b3.H1
            public final Object invoke() {
                return k2.a(context, this);
            }
        });
    }

    public static final String a(Context context, k2 k2Var) {
        return StringUtils.getCacheFileSuffix(context, k2Var.f15207a, k2Var.f15208b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1437h getDataStore() {
        return createOrGetDataStore(kotlin.collections.q.e(new p118y0.a(getContext(), "com.braze.storage.push_identifier_storage" + ((String) this.f15209c.getValue()), null, null, new j2(), 12, null)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f15206e;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return "com.braze.push_identifier" + ((String) this.f15209c.getValue());
    }
}
