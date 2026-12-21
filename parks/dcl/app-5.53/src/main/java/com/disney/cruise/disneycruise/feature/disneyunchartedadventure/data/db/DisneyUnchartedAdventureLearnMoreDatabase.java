package com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.db;

import android.app.Application;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.util.DbCipherUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisneyUnchartedAdventureLearnMoreDatabase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/disneyunchartedadventure/data/db/DisneyUnchartedAdventureLearnMoreDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "disneyUnchartedAdventureLearnMoreDao", "Lcom/disney/cruise/disneycruise/feature/disneyunchartedadventure/data/db/DisneyUnchartedAdventureLearnMoreDao;", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class DisneyUnchartedAdventureLearnMoreDatabase extends RoomDatabase {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String DATABASE_NAME = "DisneyUnchartedAdventure.LearnMore.db";

    public abstract DisneyUnchartedAdventureLearnMoreDao disneyUnchartedAdventureLearnMoreDao();

    /* JADX INFO: compiled from: DisneyUnchartedAdventureLearnMoreDatabase.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR \u0010\n\u001a\u00020\t8\u0006X\u0087D¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u000e\u0010\u0003\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/disneyunchartedadventure/data/db/DisneyUnchartedAdventureLearnMoreDatabase$Companion;", "", "<init>", "()V", "Landroid/app/Application;", "application", "Lcom/disney/cruise/disneycruise/feature/disneyunchartedadventure/data/db/DisneyUnchartedAdventureLearnMoreDatabase;", "newInstance", "(Landroid/app/Application;)Lcom/disney/cruise/disneycruise/feature/disneyunchartedadventure/data/db/DisneyUnchartedAdventureLearnMoreDatabase;", "", "DATABASE_NAME", "Ljava/lang/String;", "getDATABASE_NAME", "()Ljava/lang/String;", "getDATABASE_NAME$annotations", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getDATABASE_NAME() {
            return DisneyUnchartedAdventureLearnMoreDatabase.DATABASE_NAME;
        }

        @JvmStatic
        public final DisneyUnchartedAdventureLearnMoreDatabase newInstance(Application application) {
            Intrinsics.checkNotNullParameter(application, "application");
            DbCipherUtils.INSTANCE.fixCorruptDB(application, getDATABASE_NAME());
            return (DisneyUnchartedAdventureLearnMoreDatabase) Room.databaseBuilder(application, DisneyUnchartedAdventureLearnMoreDatabase.class, getDATABASE_NAME()).fallbackToDestructiveMigration().build();
        }
    }
}
