package com.braze.storage;

import ab.InterfaceC1437h;
import android.content.Context;
import com.braze.support.StringUtils;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class z0 extends DataStoreProvider {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x0 f15345b = new x0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f15346c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15347a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(Context context, String str) {
        super(context);
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(str, "apiKey");
        this.f15347a = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1437h getDataStore() throws NoWhenBranchMatchedException, NoSuchAlgorithmException {
        return createOrGetDataStore(kotlin.collections.q.n(new p118y0.a[]{p123z0.f.b(getContext(), "com.braze.device_id" + StringUtils.getCacheFileSuffix(getContext(), null, this.f15347a), null, 4, null), new p118y0.a(getContext(), "com.appboy.device", null, null, new y0(), 12, null)}));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f15346c;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() throws NoWhenBranchMatchedException, NoSuchAlgorithmException {
        return "com.braze.device_id" + StringUtils.getCacheFileSuffix(getContext(), null, this.f15347a);
    }
}
