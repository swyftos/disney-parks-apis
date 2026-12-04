package com.braze.storage;

import ab.InterfaceC1437h;
import android.content.Context;
import com.braze.enums.DataStoreKey;
import com.braze.storage.t2;
import com.braze.support.StringUtils;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.U;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class t2 extends DataStoreProvider {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f15302d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final za.k f15305c;

    static {
        new SdkAuthenticationDataStoreProvider$Companion(null);
        f15302d = new ConcurrentHashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(final Context context, String str, String str2) {
        super(context);
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(str2, "apiKey");
        this.f15303a = str;
        this.f15304b = str2;
        this.f15305c = za.l.a(new Ka.a() { // from class: b3.Y2
            public final Object invoke() {
                return t2.a(context, this);
            }
        });
    }

    public static final String a(Context context, t2 t2Var) {
        return StringUtils.getCacheFileSuffix(context, t2Var.f15303a, t2Var.f15304b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1437h getDataStore() {
        return createOrGetDataStore(kotlin.collections.q.e(p123z0.f.a(getContext(), "com.braze.storage.sdk_auth_cache" + ((String) this.f15305c.getValue()), U.c(DataStoreKey.SDK_AUTH.getKey()))));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f15302d;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return "com.braze.sdk_auth" + ((String) this.f15305c.getValue());
    }
}
