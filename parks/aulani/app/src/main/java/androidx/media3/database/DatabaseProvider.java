package androidx.media3.database;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public interface DatabaseProvider {
    public static final String TABLE_PREFIX = "ExoPlayer";

    SQLiteDatabase getReadableDatabase();

    SQLiteDatabase getWritableDatabase();
}
