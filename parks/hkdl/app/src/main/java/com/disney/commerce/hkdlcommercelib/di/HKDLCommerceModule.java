package com.disney.commerce.hkdlcommercelib.di;

import android.content.Context;
import androidx.room.x;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.repos.database.HKDLCommerceDatabase;
import com.disney.commerce.hkdlcommercelib.repos.services.CommerceService;
import com.disney.hkdlcore.di.managers.HKDLRetrofitManager;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007¨\u0006\f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/di/HKDLCommerceModule;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "provideCommerceDatabase", "Lcom/disney/commerce/hkdlcommercelib/repos/database/HKDLCommerceDatabase;", "context", "Landroid/content/Context;", "provideCommerceService", "Lcom/disney/commerce/hkdlcommercelib/repos/services/CommerceService;", "retrofitManager", "Lcom/disney/hkdlcore/di/managers/HKDLRetrofitManager;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class HKDLCommerceModule {
    public static final int $stable = 0;

    @Singleton
    public final HKDLCommerceDatabase provideCommerceDatabase(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (HKDLCommerceDatabase) x.a(context, HKDLCommerceDatabase.class, HKDLCommerceDatabase.DATABASE_NAME).c().e().d();
    }

    @Singleton
    public final CommerceService provideCommerceService(HKDLRetrofitManager retrofitManager) {
        Intrinsics.checkNotNullParameter(retrofitManager, "retrofitManager");
        return new CommerceService(retrofitManager);
    }
}
