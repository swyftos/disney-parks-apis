package com.braze.storage;

import android.content.Context;
import com.braze.storage.n1;
import com.braze.support.StringUtils;
import java.util.concurrent.ConcurrentHashMap;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p275v0.InterfaceC5348h;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class n1 extends DataStoreProvider {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l1 f24710b = new l1();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f24711c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p337za.k f24712a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(final Context context, final String str, final String str2) {
        super(context);
        C4448t.f(context, "context");
        this.f24712a = p337za.l.a(new Ka.a() { // from class: a3.U1
            @Override // Ka.a
            public final Object invoke() {
                return n1.a(context, str, str2);
            }
        });
    }

    public static final String a(Context context, String str, String str2) {
        return StringUtils.getCacheFileSuffix(context, str, str2);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC5348h getDataStore() {
        return createOrGetDataStore(C4423q.e(new p301x0.a(getContext(), "com.appboy.storage.appboy_event_storage" + ((String) this.f24712a.getValue()), null, null, new m1(), 12, null)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f24711c;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return "com.braze.events" + ((String) this.f24712a.getValue());
    }
}
