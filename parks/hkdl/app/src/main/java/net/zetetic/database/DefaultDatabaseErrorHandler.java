package net.zetetic.database;

import android.database.sqlite.SQLiteException;
import android.util.Pair;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import net.zetetic.database.sqlcipher.SQLiteDatabase;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class DefaultDatabaseErrorHandler implements DatabaseErrorHandler {
    private void b(String str) {
        if (str.equalsIgnoreCase(":memory:") || str.trim().length() == 0) {
            return;
        }
        Logger.b("DefaultDatabaseErrorHandler", "deleting the database file: " + str);
        try {
            SQLiteDatabase.s(new File(str));
        } catch (Exception e) {
            Logger.h("DefaultDatabaseErrorHandler", "delete failed: " + e.getMessage());
        }
    }

    @Override // net.zetetic.database.DatabaseErrorHandler
    public void a(SQLiteDatabase sQLiteDatabase, SQLiteException sQLiteException) {
        Logger.b("DefaultDatabaseErrorHandler", "Corruption reported by sqlite on database: " + sQLiteDatabase.getPath());
        if (SQLiteDatabase.O()) {
            return;
        }
        if (!sQLiteDatabase.isOpen()) {
            b(sQLiteDatabase.getPath());
            return;
        }
        List<Pair<String, String>> listM = null;
        try {
            try {
                listM = sQLiteDatabase.m();
            } catch (SQLiteException unused) {
            }
            try {
                sQLiteDatabase.close();
            } catch (SQLiteException unused2) {
            }
        } finally {
            if (listM != null) {
                Iterator<Pair<String, String>> it = listM.iterator();
                while (it.hasNext()) {
                    b((String) it.next().second);
                }
            } else {
                b(sQLiteDatabase.getPath());
            }
        }
    }
}
