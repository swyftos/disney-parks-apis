package com.disney.wdpro.opp.dine.mvvm.core.di;

import android.content.Context;
import androidx.room.x;
import com.disney.wdpro.opp.dine.data.db.MobileOrderDatabase;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.dao.HomeScreenDao;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0007¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/core/di/MobileOrderDatabaseModule;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "provideMobileOrderDatabase", "Lcom/disney/wdpro/opp/dine/data/db/MobileOrderDatabase;", "context", "Landroid/content/Context;", "provideHomeScreenDao", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/dao/HomeScreenDao;", "database", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderDatabaseModule {
    public static final int $stable = 0;

    @Singleton
    @NotNull
    public final HomeScreenDao provideHomeScreenDao(@NotNull MobileOrderDatabase database) {
        Intrinsics.checkNotNullParameter(database, "database");
        return database.getHomeScreenDao();
    }

    @Singleton
    @NotNull
    public final MobileOrderDatabase provideMobileOrderDatabase(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return x.a(applicationContext, MobileOrderDatabase.class, "mobile_order_database").f().e();
    }
}
