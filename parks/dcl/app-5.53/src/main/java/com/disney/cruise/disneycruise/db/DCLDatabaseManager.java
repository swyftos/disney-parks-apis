package com.disney.cruise.disneycruise.db;

import android.content.Context;
import androidx.room.Room;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.cache.StateDBPreferenceCache;
import com.go.disney.disneycruise.util.DbCipherUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DCLDatabaseManager {
    private static DCLDatabaseManager instance;
    private DCLDatabase databaseA;
    private DCLDatabase databaseB;
    private boolean switchDB;
    private final Context testingContext;
    private final boolean testingMode;

    public static DCLDatabaseManager getInstance() {
        if (instance == null) {
            instance = new DCLDatabaseManager();
        }
        return instance;
    }

    public DCLDatabaseManager() {
        this(false, null);
        if (this.testingMode) {
            return;
        }
        this.switchDB = StateDBPreferenceCache.getInstance().loadData().booleanValue();
    }

    private DCLDatabaseManager(boolean testingMode, Context testingContext) {
        this.testingMode = testingMode;
        this.testingContext = testingContext;
    }

    public DCLDatabase getFrontDB() {
        return this.switchDB ? getDatabaseB() : getDatabaseA();
    }

    public DCLDatabase getBackDB() {
        return this.switchDB ? getDatabaseA() : getDatabaseB();
    }

    private DCLDatabase getDatabaseA() {
        if (this.testingMode && this.databaseA == null) {
            DCLDatabase dCLDatabase = (DCLDatabase) Room.inMemoryDatabaseBuilder(this.testingContext, DCLDatabase.class).allowMainThreadQueries().fallbackToDestructiveMigration().enableMultiInstanceInvalidation().build();
            this.databaseA = dCLDatabase;
            return dCLDatabase;
        }
        DCLDatabase dCLDatabase2 = this.databaseA;
        if (dCLDatabase2 == null || !dCLDatabase2.isOpen()) {
            DbCipherUtils.INSTANCE.fixCorruptDB(DclApplication.getInstance(), "dcl_content_a_v221");
            this.databaseA = (DCLDatabase) Room.databaseBuilder(DclApplication.getInstance(), DCLDatabase.class, "dcl_content_a_v221").fallbackToDestructiveMigration().build();
        }
        return this.databaseA;
    }

    private DCLDatabase getDatabaseB() {
        if (this.testingMode && this.databaseB == null) {
            DCLDatabase dCLDatabase = (DCLDatabase) Room.inMemoryDatabaseBuilder(this.testingContext, DCLDatabase.class).allowMainThreadQueries().fallbackToDestructiveMigration().enableMultiInstanceInvalidation().build();
            this.databaseB = dCLDatabase;
            return dCLDatabase;
        }
        DCLDatabase dCLDatabase2 = this.databaseB;
        if (dCLDatabase2 == null || !dCLDatabase2.isOpen()) {
            DbCipherUtils.INSTANCE.fixCorruptDB(DclApplication.getInstance(), "dcl_content_b_v221");
            this.databaseB = (DCLDatabase) Room.databaseBuilder(DclApplication.getInstance(), DCLDatabase.class, "dcl_content_b_v221").fallbackToDestructiveMigration().build();
        }
        return this.databaseB;
    }

    public void switchDB() {
        this.switchDB = !this.switchDB;
        if (this.testingMode) {
            return;
        }
        StateDBPreferenceCache.getInstance().saveData(Boolean.valueOf(this.switchDB));
    }
}
