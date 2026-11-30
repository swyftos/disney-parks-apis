package com.disney.wdpro.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.disney.wdpro.database.schema.Table;
import com.disney.wdpro.database.schema.TableDefinition;
import com.disney.wdpro.facility.i18n.DisneyLocale;
import com.google.common.io.Closeables;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DisneySqliteOpenHelper extends SQLiteOpenHelper {
    private static final DisneyLocale DEFAULT_LOCALE = new DisneyLocale("en", "us");
    private static DisneySqliteOpenHelper mInstance;
    private DisneyLocale locale;

    private DisneySqliteOpenHelper(Context context, DisneyLocale disneyLocale) {
        super(context, getDatabaseName(disneyLocale), (SQLiteDatabase.CursorFactory) null, TableDefinition.DATABASE.version);
        mInstance = this;
        this.locale = disneyLocale;
    }

    private static String getDatabaseName(DisneyLocale disneyLocale) {
        return String.format(Locale.US, "facilities_%s_%s.db", disneyLocale, Integer.valueOf(TableDefinition.DATABASE.version));
    }

    public static synchronized DisneySqliteOpenHelper getInstance(Context context, DisneyLocale disneyLocale) {
        try {
            DisneySqliteOpenHelper disneySqliteOpenHelper = mInstance;
            if (disneySqliteOpenHelper == null) {
                mInstance = new DisneySqliteOpenHelper(context, disneyLocale);
            } else if (!disneySqliteOpenHelper.locale.equals(disneyLocale)) {
                mInstance.close();
                mInstance = new DisneySqliteOpenHelper(context, disneyLocale);
            }
        } catch (Throwable th) {
            throw th;
        }
        return mInstance;
    }

    public static boolean init(Context context, InputStream inputStream, DisneyLocale disneyLocale) {
        String databaseName = getDatabaseName(disneyLocale);
        File databasePath = context.getDatabasePath(databaseName);
        try {
            if (databasePath.exists()) {
                databasePath.getName();
            } else {
                String parent = databasePath.getParent();
                if (parent != null) {
                    new File(parent).mkdirs();
                }
                if (!databasePath.createNewFile()) {
                    return false;
                }
                databasePath.getName();
                writeAssetToFile(inputStream, databasePath);
            }
            for (File file : databasePath.getParentFile().listFiles()) {
                file.getName();
                if (file.getName().matches("facilities.*\\.db(-.*)?") && !file.getName().contains(databaseName)) {
                    if (file.delete()) {
                        file.getName();
                    } else {
                        file.getName();
                    }
                }
            }
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    private static boolean writeAssetToFile(InputStream inputStream, File file) throws IOException {
        if (file == null) {
            return false;
        }
        try {
            return writeToFile(inputStream, file);
        } catch (IOException unused) {
            return false;
        } finally {
            inputStream.close();
        }
    }

    private static boolean writeToFile(InputStream inputStream, File file) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i <= 0) {
                        Closeables.close(fileOutputStream2, true);
                        return true;
                    }
                    fileOutputStream2.write(bArr, 0, i);
                }
            } catch (FileNotFoundException | IOException unused) {
                fileOutputStream = fileOutputStream2;
                Closeables.close(fileOutputStream, true);
                return false;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                Closeables.close(fileOutputStream, true);
                throw th;
            }
        } catch (FileNotFoundException | IOException unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public SQLiteDatabase getReadableDatabase() {
        SQLiteDatabase readableDatabase = super.getReadableDatabase();
        readableDatabase.enableWriteAheadLogging();
        return readableDatabase;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public SQLiteDatabase getWritableDatabase() {
        SQLiteDatabase writableDatabase = super.getWritableDatabase();
        writableDatabase.enableWriteAheadLogging();
        return writableDatabase;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        Iterator it = TableDefinition.Tables.values().iterator();
        while (it.hasNext()) {
            String createStatement = ((Table) it.next()).getCreateStatement();
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL(createStatement);
            } else {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, createStatement);
            }
        }
        for (String str : TableDefinition.DATABASE.getIndexes()) {
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL(str);
            } else {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, str);
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i < 181) {
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS Avatars");
            } else {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS Avatars");
            }
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS FacilityBuildingsLocation");
            } else {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS FacilityBuildingsLocation");
            }
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS FacilityViewAreas");
            } else {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS FacilityViewAreas");
            }
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS Tickets");
            } else {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS Tickets");
            }
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS TicketsFacilities");
            } else {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS TicketsFacilities");
            }
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS StandbyPass");
            } else {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS StandbyPass");
            }
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS Addresses");
            } else {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS Addresses");
            }
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS MealPeriods");
            } else {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS MealPeriods");
            }
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS Products");
            } else {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS Products");
            }
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS Appearances");
            } else {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS Appearances");
            }
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS Characters");
            } else {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS Characters");
            }
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS Coupons");
            } else {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS Coupons");
            }
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS CouponTags");
            } else {
                NBSSQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS CouponTags");
            }
        }
    }
}
