package com.go.disney.disneycruise.athome.di;

import android.app.Application;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.database.reservations.ReservationsDatabase;
import com.go.disney.disneycruise.athome.database.reservations.daos.ItemStateroomDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.LabelsDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.LinksDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.PastVoyageItemDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.ResAssetDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.ResProfileDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.ReservationItemDao;
import com.go.disney.disneycruise.util.encrypt.EncryptedDatabase;
import com.go.disney.disneycruise.util.encrypt.EncryptedRoomDatabaseBuilder;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: ReservationsRepositoryModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u001d\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0001¢\u0006\u0002\b\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u0005H\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u0005H\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u0005H\u0007J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u0005H\u0007J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u0005H\u0007J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u0005H\u0007¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/athome/di/ReservationsRepositoryModule;", "", "<init>", "()V", "providesReservationsDatabase", "Lcom/go/disney/disneycruise/athome/database/reservations/ReservationsDatabase;", "application", "Landroid/app/Application;", "buildEncryptedDatabase", "databaseName", "", "buildEncryptedDatabase$dcl_athome_release", "providesResAssetDao", "Lcom/go/disney/disneycruise/athome/database/reservations/daos/ResAssetDao;", "database", "providesReservationItemDao", "Lcom/go/disney/disneycruise/athome/database/reservations/daos/ReservationItemDao;", "providesResProfileDao", "Lcom/go/disney/disneycruise/athome/database/reservations/daos/ResProfileDao;", "providesItemStateroomDao", "Lcom/go/disney/disneycruise/athome/database/reservations/daos/ItemStateroomDao;", "providesLinkDao", "Lcom/go/disney/disneycruise/athome/database/reservations/daos/LinksDao;", "providesReservationListLabels", "Lcom/go/disney/disneycruise/athome/database/reservations/daos/LabelsDao;", "providePastReservationItemDao", "Lcom/go/disney/disneycruise/athome/database/reservations/daos/PastVoyageItemDao;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Module
public final class ReservationsRepositoryModule {
    public static final int $stable = 0;

    @Provides
    @Singleton
    public final ReservationsDatabase providesReservationsDatabase(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        return buildEncryptedDatabase$dcl_athome_release(application, ReservationsDatabase.DATABASE_NAME);
    }

    public final ReservationsDatabase buildEncryptedDatabase$dcl_athome_release(Application application, String databaseName) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(databaseName, "databaseName");
        return (ReservationsDatabase) EncryptedRoomDatabaseBuilder.build$default(application, databaseName, EncryptedDatabase.ReservationsDatabase.INSTANCE, Reflection.getOrCreateKotlinClass(ReservationsDatabase.class), false, null, 48, null);
    }

    @Provides
    public final ResAssetDao providesResAssetDao(ReservationsDatabase database) {
        Intrinsics.checkNotNullParameter(database, "database");
        return database.resAssetDao();
    }

    @Provides
    public final ReservationItemDao providesReservationItemDao(ReservationsDatabase database) {
        Intrinsics.checkNotNullParameter(database, "database");
        return database.reservationItemDao();
    }

    @Provides
    public final ResProfileDao providesResProfileDao(ReservationsDatabase database) {
        Intrinsics.checkNotNullParameter(database, "database");
        return database.resProfileDao();
    }

    @Provides
    public final ItemStateroomDao providesItemStateroomDao(ReservationsDatabase database) {
        Intrinsics.checkNotNullParameter(database, "database");
        return database.itemStateroomsDao();
    }

    @Provides
    public final LinksDao providesLinkDao(ReservationsDatabase database) {
        Intrinsics.checkNotNullParameter(database, "database");
        return database.linksDao();
    }

    @Provides
    public final LabelsDao providesReservationListLabels(ReservationsDatabase database) {
        Intrinsics.checkNotNullParameter(database, "database");
        return database.labelsDao();
    }

    @Provides
    public final PastVoyageItemDao providePastReservationItemDao(ReservationsDatabase database) {
        Intrinsics.checkNotNullParameter(database, "database");
        return database.pastVoyageItemDao();
    }
}
