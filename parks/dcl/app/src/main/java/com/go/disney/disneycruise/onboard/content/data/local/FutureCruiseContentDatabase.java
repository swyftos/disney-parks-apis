package com.go.disney.disneycruise.onboard.content.data.local;

import android.app.Application;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.go.disney.disneycruise.util.DbCipherUtils;

/* JADX INFO: loaded from: classes5.dex */
public abstract class FutureCruiseContentDatabase extends RoomDatabase {
    private static final String DB_NAME = "future_cruise_content.db";

    public abstract FutureCruiseContentDao futureCruiseContentDao();

    public static FutureCruiseContentDatabase newInstance(Application application) {
        DbCipherUtils.INSTANCE.fixCorruptDB(application, DB_NAME);
        return (FutureCruiseContentDatabase) Room.databaseBuilder(application, FutureCruiseContentDatabase.class, DB_NAME).fallbackToDestructiveMigration().build();
    }
}
