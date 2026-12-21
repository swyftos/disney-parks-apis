package com.go.disney.disneycruise.athome.database;

import android.app.Application;
import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.util.DbCipherUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public abstract class SecondaryCardsDatabase extends RoomDatabase {
    private static SecondaryCardsDatabase instance;

    public abstract SecondaryCardsDao getSecondaryCardsDao();

    public static SecondaryCardsDatabase getDatabase(final Context context) {
        if (instance == null) {
            DbCipherUtils.INSTANCE.fixCorruptDB((Application) context.getApplicationContext(), Constants.DCL_PREVOYAGE_DB);
            instance = (SecondaryCardsDatabase) Room.databaseBuilder(context, SecondaryCardsDatabase.class, Constants.DCL_PREVOYAGE_DB).build();
        }
        return instance;
    }

    public void clearAllTables() {
        getSecondaryCardsDao().deleteAll();
    }
}
