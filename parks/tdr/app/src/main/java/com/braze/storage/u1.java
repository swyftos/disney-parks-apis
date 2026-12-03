package com.braze.storage;

import ab.InterfaceC1437h;
import android.content.Context;
import com.braze.storage.u1;
import com.braze.support.StringUtils;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class u1 extends DataStoreProvider {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EventDuplicationValidatorDataStoreProvider$Companion f15309d = new EventDuplicationValidatorDataStoreProvider$Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f15310e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final za.k f15313c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(final Context context, String str, String str2) {
        super(context);
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(str2, "apiKey");
        this.f15311a = str;
        this.f15312b = str2;
        this.f15313c = za.l.a(new Ka.a() { // from class: b3.f3
            public final Object invoke() {
                return u1.a(context, this);
            }
        });
    }

    public static final String a(Context context, u1 u1Var) {
        return StringUtils.getCacheFileSuffix(context, u1Var.f15311a, u1Var.f15312b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1437h getDataStore() {
        return createOrGetDataStore(kotlin.collections.q.e(new p118y0.a(getContext(), "com.appboy.storage.event_data_validator" + ((String) this.f15313c.getValue()), null, null, new t1(f15309d), 12, null)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f15310e;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return "com.braze.storage.event_data_validator" + ((String) this.f15313c.getValue());
    }
}
