package com.braze.storage;

import ab.InterfaceC1437h;
import android.content.Context;
import com.braze.storage.n1;
import com.braze.support.StringUtils;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class n1 extends DataStoreProvider {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l1 f15232b = new l1();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f15233c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final za.k f15234a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(final Context context, final String str, final String str2) {
        super(context);
        kotlin.jvm.internal.t.f(context, "context");
        this.f15234a = za.l.a(new Ka.a() { // from class: b3.U1
            public final Object invoke() {
                return n1.a(context, str, str2);
            }
        });
    }

    public static final String a(Context context, String str, String str2) {
        return StringUtils.getCacheFileSuffix(context, str, str2);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1437h getDataStore() {
        return createOrGetDataStore(kotlin.collections.q.e(new p118y0.a(getContext(), "com.appboy.storage.appboy_event_storage" + ((String) this.f15234a.getValue()), null, null, new m1(), 12, null)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f15233c;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return "com.braze.events" + ((String) this.f15234a.getValue());
    }
}
