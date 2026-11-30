package com.disney.wdpro.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.disney.wdpro.commons.i18n.DisneyLocale;
import com.disney.wdpro.database.schema.Table;
import com.disney.wdpro.database.schema.TableDefinition;
import com.disney.wdpro.dlog.DLog;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DisneySqliteOpenHelper extends SQLiteOpenHelper {
    private static final String DATABASE_ASSET_FORMAT = "facilities_%s_%s.db";
    private static final String DATABASE_ASSET_REGEX = "facilities.*\\.db(-.*)?";
    private static final DisneyLocale DEFAULT_LOCALE = new DisneyLocale("en", OTCCPAGeolocationConstants.US);
    private static DisneySqliteOpenHelper mInstance;
    private DisneyLocale locale;

    private static String getDatabaseName(DisneyLocale disneyLocale) {
        return String.format(Locale.US, DATABASE_ASSET_FORMAT, disneyLocale, Integer.valueOf(TableDefinition.DATABASE.version));
    }

    public static void init(Context context, InputStream inputStream) {
        init(context, inputStream, DEFAULT_LOCALE);
    }

    public static boolean init(Context context, InputStream inputStream, DisneyLocale disneyLocale) {
        String databaseName = getDatabaseName(disneyLocale);
        File databasePath = context.getDatabasePath(databaseName);
        try {
            if (!databasePath.exists()) {
                String parent = databasePath.getParent();
                if (parent != null) {
                    new File(parent).mkdirs();
                }
                if (!databasePath.createNewFile()) {
                    return false;
                }
                DLog.d("Created DB: %s", databasePath.getName());
                writeAssetToFile(inputStream, databasePath);
            } else {
                DLog.d("Using DB: %s", databasePath.getName());
            }
            return deleteOldDB(databasePath, databaseName);
        } catch (IOException e) {
            DLog.e(e, "Failed to copy database from apk.", new Object[0]);
            return false;
        }
    }

    private static boolean deleteOldDB(File file, String str) {
        File[] fileArrListFiles = file.getParentFile().listFiles();
        if (fileArrListFiles == null) {
            return true;
        }
        for (File file2 : fileArrListFiles) {
            if (file2 != null) {
                DLog.d("Found DB: %s", file2.getName());
                if (file2.getName().matches(DATABASE_ASSET_REGEX) && !file2.getName().contains(str)) {
                    if (file2.delete()) {
                        DLog.d("Deleted DB: %s", file2.getName());
                    } else {
                        DLog.d("The DB file %s could not be deleted", file2.getName());
                    }
                }
            }
        }
        return true;
    }

    public static synchronized DisneySqliteOpenHelper getInstance(Context context) {
        return getInstance(context, DEFAULT_LOCALE);
    }

    public static synchronized DisneySqliteOpenHelper getInstance(Context context, DisneyLocale disneyLocale) {
        DisneySqliteOpenHelper disneySqliteOpenHelper = mInstance;
        if (disneySqliteOpenHelper == null) {
            mInstance = new DisneySqliteOpenHelper(context, disneyLocale);
        } else if (!disneySqliteOpenHelper.locale.equals(disneyLocale)) {
            mInstance.close();
            mInstance = new DisneySqliteOpenHelper(context, disneyLocale);
        }
        return mInstance;
    }

    private DisneySqliteOpenHelper(Context context, DisneyLocale disneyLocale) {
        super(context, getDatabaseName(disneyLocale), (SQLiteDatabase.CursorFactory) null, TableDefinition.DATABASE.version);
        mInstance = this;
        this.locale = disneyLocale;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        DLog.d("Creating the database...", new Object[0]);
        Iterator<Table> it = TableDefinition.Tables.values().iterator();
        while (it.hasNext()) {
            String createStatement = it.next().getCreateStatement();
            if (sQLiteDatabase instanceof SQLiteDatabase) {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, createStatement);
            } else {
                sQLiteDatabase.execSQL(createStatement);
            }
        }
        for (String str : TableDefinition.DATABASE.getIndexes()) {
            if (sQLiteDatabase instanceof SQLiteDatabase) {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, str);
            } else {
                sQLiteDatabase.execSQL(str);
            }
        }
        DLog.d("Database created.", new Object[0]);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        DLog.i("upgrading from version " + i + " to " + i2, new Object[0]);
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

    private static boolean writeAssetToFile(InputStream inputStream, File file) {
        if (file == null) {
            return false;
        }
        return writeToFile(inputStream, file);
    }

    private static boolean writeToFile(InputStream inputStream, File file) {
        boolean z;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                int i = inputStream.read(bArr);
                while (i > 0) {
                    fileOutputStream.write(bArr, 0, i);
                    i = inputStream.read(bArr);
                }
                z = true;
                try {
                    fileOutputStream.close();
                    return true;
                } catch (FileNotFoundException e) {
                    e = e;
                    DLog.e(e, "Writing to a file failed", new Object[0]);
                    return z;
                } catch (IOException e2) {
                    e = e2;
                    DLog.e(e, "Writing to a file failed", new Object[0]);
                    return z;
                }
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (FileNotFoundException e3) {
            e = e3;
            z = false;
        } catch (IOException e4) {
            e = e4;
            z = false;
        }
    }
}
