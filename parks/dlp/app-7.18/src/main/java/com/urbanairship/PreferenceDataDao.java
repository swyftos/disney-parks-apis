package com.urbanairship;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Dao
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class PreferenceDataDao {
    @Query("DELETE FROM preferences WHERE (`_id` == :key)")
    public abstract void delete(@NonNull String str);

    @Query("DELETE FROM preferences")
    public abstract void deleteAll();

    @NonNull
    @Query("SELECT * FROM preferences")
    @Transaction
    public abstract List<PreferenceData> getPreferences();

    @NonNull
    @Query("SELECT _id FROM preferences")
    @Transaction
    public abstract List<String> queryKeys();

    @NonNull
    @Query("SELECT * FROM preferences WHERE (`_id` == :key)")
    @Transaction
    public abstract PreferenceData queryValue(@NonNull String str);

    @Insert(onConflict = 1)
    @Transaction
    public abstract void upsert(@NonNull PreferenceData preferenceData);
}
