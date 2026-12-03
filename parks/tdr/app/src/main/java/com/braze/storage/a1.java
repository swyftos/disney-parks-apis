package com.braze.storage;

import ab.InterfaceC1437h;
import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.storage.a1;
import com.braze.support.StringUtils;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.U;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a1 extends DataStoreProvider {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f15116d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final za.k f15119c;

    static {
        new DustDataStoreProvider$Companion(null);
        f15116d = new ConcurrentHashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(final Context context, String str, String str2) {
        super(context);
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(str2, "apiKey");
        this.f15117a = str;
        this.f15118b = str2;
        this.f15119c = za.l.a(new Ka.a() { // from class: b3.D0
            public final Object invoke() {
                return a1.a(context, this);
            }
        });
    }

    public static final String a(Context context, a1 a1Var) {
        return StringUtils.getCacheFileSuffix(context, a1Var.f15117a, a1Var.f15118b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1437h getDataStore() {
        return createOrGetDataStore(kotlin.collections.q.e(p123z0.f.a(getContext(), "com.braze.managers.dust.metadata" + ((String) this.f15119c.getValue()), U.c(DataStoreKey.MITE_KEY.getKey()))));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f15116d;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return "com.braze.dust" + ((String) this.f15119c.getValue());
    }
}
