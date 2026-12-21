package com.go.disney.disneycruise.athome.database.reservations;

import androidx.room.RoomDatabase;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.database.reservations.daos.ItemStateroomDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.LabelsDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.LinksDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.PastVoyageItemDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.ResAssetDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.ResProfileDao;
import com.go.disney.disneycruise.athome.database.reservations.daos.ReservationItemDao;
import kotlin.Metadata;

/* JADX INFO: compiled from: ReservationsDatabase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0011H&¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/athome/database/reservations/ReservationsDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "reservationItemDao", "Lcom/go/disney/disneycruise/athome/database/reservations/daos/ReservationItemDao;", "resProfileDao", "Lcom/go/disney/disneycruise/athome/database/reservations/daos/ResProfileDao;", "resAssetDao", "Lcom/go/disney/disneycruise/athome/database/reservations/daos/ResAssetDao;", "itemStateroomsDao", "Lcom/go/disney/disneycruise/athome/database/reservations/daos/ItemStateroomDao;", "linksDao", "Lcom/go/disney/disneycruise/athome/database/reservations/daos/LinksDao;", "labelsDao", "Lcom/go/disney/disneycruise/athome/database/reservations/daos/LabelsDao;", "pastVoyageItemDao", "Lcom/go/disney/disneycruise/athome/database/reservations/daos/PastVoyageItemDao;", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public abstract class ReservationsDatabase extends RoomDatabase {
    public static final int $stable = 0;
    public static final String DATABASE_NAME = "reservations.db";

    public abstract ItemStateroomDao itemStateroomsDao();

    public abstract LabelsDao labelsDao();

    public abstract LinksDao linksDao();

    public abstract PastVoyageItemDao pastVoyageItemDao();

    public abstract ResAssetDao resAssetDao();

    public abstract ResProfileDao resProfileDao();

    public abstract ReservationItemDao reservationItemDao();
}
