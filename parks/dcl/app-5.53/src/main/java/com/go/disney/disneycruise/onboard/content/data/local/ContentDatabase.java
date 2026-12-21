package com.go.disney.disneycruise.onboard.content.data.local;

import android.app.Application;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.data.local.DaySelectorDao;
import com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.data.local.DebarkationInfoDao;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.data.local.DeckPlansDao;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.data.local.DestinationInfoDao;
import com.go.disney.disneycruise.onboard.content.feature.disneyportmap.data.local.DisneyPortMapDao;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.data.local.GoingAshoreInfoDao;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.data.local.HelpCenterDao;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.data.local.ShipTipsDao;
import com.go.disney.disneycruise.util.DbCipherUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public abstract class ContentDatabase extends RoomDatabase {
    private static final String DB_NAME = "content.db";

    public abstract ContentDao contentDao();

    public abstract DaySelectorDao daySelectorDao();

    public abstract DebarkationInfoDao debarkationInfoDao();

    public abstract DeckPlansDao deckPlansDao();

    public abstract DestinationInfoDao destinationInfoDao();

    public abstract DisneyPortMapDao disneyPortMapDao();

    public abstract GoingAshoreInfoDao goingAshoreInfoDao();

    public abstract HelpCenterDao helpCenterDao();

    public abstract ShipTipsDao shipTipsDao();

    public static ContentDatabase newInstance(Application application) {
        DbCipherUtils.INSTANCE.fixCorruptDB(application, DB_NAME);
        return (ContentDatabase) Room.databaseBuilder(application, ContentDatabase.class, DB_NAME).fallbackToDestructiveMigration().build();
    }
}
