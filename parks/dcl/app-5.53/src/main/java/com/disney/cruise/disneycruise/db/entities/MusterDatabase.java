package com.disney.cruise.disneycruise.db.entities;

import android.app.Application;
import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.db.dao.HomeScreenContentDao;
import com.disney.cruise.disneycruise.db.dao.MusterDrillContentDao;
import com.disney.cruise.disneycruise.db.dao.MusterDrillFlowDao;
import com.disney.cruise.disneycruise.db.dao.MusterDrillRefreshDataDao;
import com.go.disney.disneycruise.util.DbCipherUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MusterDatabase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&¨\u0006\r"}, d2 = {"Lcom/disney/cruise/disneycruise/db/entities/MusterDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "musterDrillContentDao", "Lcom/disney/cruise/disneycruise/db/dao/MusterDrillContentDao;", "homeScreenDao", "Lcom/disney/cruise/disneycruise/db/dao/HomeScreenContentDao;", "musterDrillFlowDao", "Lcom/disney/cruise/disneycruise/db/dao/MusterDrillFlowDao;", "musterDrillRefreshDataDao", "Lcom/disney/cruise/disneycruise/db/dao/MusterDrillRefreshDataDao;", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class MusterDatabase extends RoomDatabase {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile MusterDatabase INSTANCE;

    public abstract HomeScreenContentDao homeScreenDao();

    public abstract MusterDrillContentDao musterDrillContentDao();

    public abstract MusterDrillFlowDao musterDrillFlowDao();

    public abstract MusterDrillRefreshDataDao musterDrillRefreshDataDao();

    /* JADX INFO: compiled from: MusterDatabase.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/cruise/disneycruise/db/entities/MusterDatabase$Companion;", "", "<init>", "()V", "INSTANCE", "Lcom/disney/cruise/disneycruise/db/entities/MusterDatabase;", "getInstance", "context", "Landroid/content/Context;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final MusterDatabase getInstance(Context context) {
            MusterDatabase musterDatabase;
            Intrinsics.checkNotNullParameter(context, "context");
            synchronized (this) {
                musterDatabase = MusterDatabase.INSTANCE;
                if (musterDatabase == null) {
                    DbCipherUtils dbCipherUtils = DbCipherUtils.INSTANCE;
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
                    dbCipherUtils.fixCorruptDB((Application) applicationContext, "muster_station");
                    Context applicationContext2 = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                    musterDatabase = (MusterDatabase) Room.databaseBuilder(applicationContext2, MusterDatabase.class, "muster_station").fallbackToDestructiveMigration().build();
                    MusterDatabase.INSTANCE = musterDatabase;
                }
            }
            return musterDatabase;
        }
    }
}
