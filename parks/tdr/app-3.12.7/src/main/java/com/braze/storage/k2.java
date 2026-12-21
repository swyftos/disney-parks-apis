package com.braze.storage;

import android.content.Context;
import com.braze.storage.k2;
import com.braze.support.StringUtils;
import java.util.concurrent.ConcurrentHashMap;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p275v0.InterfaceC5348h;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class k2 extends DataStoreProvider {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i2 f24683d = new i2();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f24684e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f24686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p337za.k f24687c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(final Context context, String str, String str2) {
        super(context);
        C4448t.f(context, "context");
        this.f24685a = str;
        this.f24686b = str2;
        this.f24687c = p337za.l.a(new Ka.a() { // from class: a3.H1
            @Override // Ka.a
            public final Object invoke() {
                return k2.a(context, this);
            }
        });
    }

    public static final String a(Context context, k2 k2Var) {
        return StringUtils.getCacheFileSuffix(context, k2Var.f24685a, k2Var.f24686b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC5348h getDataStore() {
        return createOrGetDataStore(C4423q.e(new p301x0.a(getContext(), "com.braze.storage.push_identifier_storage" + ((String) this.f24687c.getValue()), null, null, new j2(), 12, null)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f24684e;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return "com.braze.push_identifier" + ((String) this.f24687c.getValue());
    }
}
