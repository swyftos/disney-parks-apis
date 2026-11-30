package com.tekartik.sqflite;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.DatabaseErrorHandler;
import android.database.SQLException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.os.Build;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import com.tekartik.sqflite.operation.BatchOperation;
import com.tekartik.sqflite.operation.MethodCallOperation;
import com.tekartik.sqflite.operation.Operation;
import com.tekartik.sqflite.operation.QueuedOperation;
import com.tekartik.sqflite.operation.SqlErrorInfo;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
class Database {
    private static Boolean walGloballyEnabled;
    final Context context;
    private Integer currentTransactionId;
    public DatabaseWorkerPool databaseWorkerPool;
    final int id;
    final int logLevel;
    final String path;
    final boolean singleInstance;
    SQLiteDatabase sqliteDatabase;
    final List<QueuedOperation> noTransactionOperationQueue = new ArrayList();
    final Map<Integer, SqfliteCursor> cursors = new HashMap();
    private int transactionDepth = 0;
    private int lastTransactionId = 0;
    private int lastCursorId = 0;

    Database(Context context, String str, int i, boolean z, int i2) {
        this.context = context;
        this.path = str;
        this.singleInstance = z;
        this.id = i;
        this.logLevel = i2;
    }

    protected static boolean checkWalEnabled(Context context) {
        return checkMetaBoolean(context, "com.tekartik.sqflite.wal_enabled", false);
    }

    static ApplicationInfo getApplicationInfoWithMeta32(Context context, String str, int i) throws PackageManager.NameNotFoundException {
        return context.getPackageManager().getApplicationInfo(str, i);
    }

    protected static boolean checkMetaBoolean(Context context, String str, boolean z) {
        ApplicationInfo applicationInfoWithMeta32;
        try {
            String packageName = context.getPackageName();
            if (Build.VERSION.SDK_INT >= 33) {
                applicationInfoWithMeta32 = context.getPackageManager().getApplicationInfo(packageName, PackageManager.ApplicationInfoFlags.of(128L));
            } else {
                applicationInfoWithMeta32 = getApplicationInfoWithMeta32(context, packageName, 128);
            }
            return applicationInfoWithMeta32.metaData.getBoolean(str, z);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    static void deleteDatabase(String str) {
        SQLiteDatabase.deleteDatabase(new File(str));
    }

    public static boolean existsDatabase(String str) {
        try {
            return new File(str).exists();
        } catch (Exception unused) {
            return false;
        }
    }

    public void open() {
        if (walGloballyEnabled == null) {
            Boolean boolValueOf = Boolean.valueOf(checkWalEnabled(this.context));
            walGloballyEnabled = boolValueOf;
            if (boolValueOf.booleanValue() && LogLevel.hasVerboseLevel(this.logLevel)) {
                LogInstrumentation.d("Sqflite", getThreadLogPrefix() + "[sqflite] WAL enabled");
            }
        }
        this.sqliteDatabase = SQLiteDatabase.openDatabase(this.path, null, walGloballyEnabled.booleanValue() ? 805306368 : 268435456);
    }

    public void openReadOnly() {
        this.sqliteDatabase = SQLiteDatabase.openDatabase(this.path, null, 1, new DatabaseErrorHandler() { // from class: com.tekartik.sqflite.Database.1
            @Override // android.database.DatabaseErrorHandler
            public void onCorruption(SQLiteDatabase sQLiteDatabase) {
            }
        });
    }

    public void close() {
        if (!this.cursors.isEmpty() && LogLevel.hasSqlLevel(this.logLevel)) {
            LogInstrumentation.d("Sqflite", getThreadLogPrefix() + this.cursors.size() + " cursor(s) are left opened");
        }
        this.sqliteDatabase.close();
    }

    public SQLiteDatabase getWritableDatabase() {
        return this.sqliteDatabase;
    }

    public SQLiteDatabase getReadableDatabase() {
        return this.sqliteDatabase;
    }

    String getThreadLogTag() {
        Thread threadCurrentThread = Thread.currentThread();
        return this.id + AnalyticsConstants.ANALYTICS_DELIMITER + threadCurrentThread.getName() + "(" + threadCurrentThread.getId() + ")";
    }

    String getThreadLogPrefix() {
        return "[" + getThreadLogTag() + "] ";
    }

    private Map<String, Object> cursorToResults(Cursor cursor, Integer num) {
        HashMap map = null;
        int columnCount = 0;
        ArrayList arrayList = null;
        while (cursor.moveToNext()) {
            if (map == null) {
                ArrayList arrayList2 = new ArrayList();
                HashMap map2 = new HashMap();
                columnCount = cursor.getColumnCount();
                map2.put("columns", Arrays.asList(cursor.getColumnNames()));
                map2.put("rows", arrayList2);
                arrayList = arrayList2;
                map = map2;
            }
            arrayList.add(Utils.cursorRowToList(cursor, columnCount));
            if (num != null && arrayList.size() >= num.intValue()) {
                break;
            }
        }
        return map == null ? new HashMap() : map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runQueuedOperations() {
        while (!this.noTransactionOperationQueue.isEmpty() && this.currentTransactionId == null) {
            this.noTransactionOperationQueue.get(0).run();
            this.noTransactionOperationQueue.remove(0);
        }
    }

    private void wrapSqlOperationHandler(Operation operation, Runnable runnable) {
        Integer transactionId = operation.getTransactionId();
        Integer num = this.currentTransactionId;
        if (num == null) {
            runnable.run();
            return;
        }
        if (transactionId != null && (transactionId.equals(num) || transactionId.intValue() == -1)) {
            runnable.run();
            if (this.currentTransactionId != null || this.noTransactionOperationQueue.isEmpty()) {
                return;
            }
            this.databaseWorkerPool.post(this, new Runnable() { // from class: com.tekartik.sqflite.Database$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.runQueuedOperations();
                }
            });
            return;
        }
        this.noTransactionOperationQueue.add(new QueuedOperation(operation, runnable));
    }

    public void query(final Operation operation) {
        wrapSqlOperationHandler(operation, new Runnable() { // from class: com.tekartik.sqflite.Database$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f$0.doQuery(operation);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean doQuery(Operation operation) throws Throwable {
        Cursor cursorRawQueryWithFactory;
        Integer num = (Integer) operation.getArgument("cursorPageSize");
        final SqlCommand sqlCommand = operation.getSqlCommand();
        if (LogLevel.hasSqlLevel(this.logLevel)) {
            LogInstrumentation.d("Sqflite", getThreadLogPrefix() + sqlCommand);
        }
        SqfliteCursor sqfliteCursor = null;
        try {
            SQLiteDatabase readableDatabase = getReadableDatabase();
            SQLiteDatabase.CursorFactory cursorFactory = new SQLiteDatabase.CursorFactory() { // from class: com.tekartik.sqflite.Database$$ExternalSyntheticLambda5
                @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
                public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                    return Database.$r8$lambda$g67tCOUdh68csQ_wDhK2H7fw76s(sqlCommand, sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
                }
            };
            String sql = sqlCommand.getSql();
            String[] strArr = Constant.EMPTY_STRING_ARRAY;
            cursorRawQueryWithFactory = readableDatabase == null ? readableDatabase.rawQueryWithFactory(cursorFactory, sql, strArr, null) : SQLiteInstrumentation.rawQueryWithFactory(readableDatabase, cursorFactory, sql, strArr, null);
            try {
                try {
                    Map<String, Object> mapCursorToResults = cursorToResults(cursorRawQueryWithFactory, num);
                    if (num != null && !cursorRawQueryWithFactory.isLast() && !cursorRawQueryWithFactory.isAfterLast()) {
                        int i = this.lastCursorId + 1;
                        this.lastCursorId = i;
                        mapCursorToResults.put("cursorId", Integer.valueOf(i));
                        SqfliteCursor sqfliteCursor2 = new SqfliteCursor(i, num.intValue(), cursorRawQueryWithFactory);
                        try {
                            this.cursors.put(Integer.valueOf(i), sqfliteCursor2);
                            sqfliteCursor = sqfliteCursor2;
                        } catch (Exception e) {
                            e = e;
                            sqfliteCursor = sqfliteCursor2;
                            handleException(e, operation);
                            if (sqfliteCursor != null) {
                                closeCursor(sqfliteCursor);
                            }
                            if (sqfliteCursor != null || cursorRawQueryWithFactory == null) {
                                return false;
                            }
                            cursorRawQueryWithFactory.close();
                            return false;
                        } catch (Throwable th) {
                            th = th;
                            sqfliteCursor = sqfliteCursor2;
                            if (sqfliteCursor == null && cursorRawQueryWithFactory != null) {
                                cursorRawQueryWithFactory.close();
                            }
                            throw th;
                        }
                    }
                    operation.success(mapCursorToResults);
                    if (sqfliteCursor == null && cursorRawQueryWithFactory != null) {
                        cursorRawQueryWithFactory.close();
                    }
                    return true;
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            e = e3;
            cursorRawQueryWithFactory = null;
        } catch (Throwable th3) {
            th = th3;
            cursorRawQueryWithFactory = null;
        }
    }

    public static /* synthetic */ Cursor $r8$lambda$g67tCOUdh68csQ_wDhK2H7fw76s(SqlCommand sqlCommand, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        sqlCommand.bindTo(sQLiteQuery);
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }

    public void queryCursorNext(final Operation operation) {
        wrapSqlOperationHandler(operation, new Runnable() { // from class: com.tekartik.sqflite.Database$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f$0.doQueryCursorNext(operation);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean doQueryCursorNext(Operation operation) throws Throwable {
        boolean z;
        Integer num = (Integer) operation.getArgument("cursorId");
        int iIntValue = num.intValue();
        boolean zEquals = Boolean.TRUE.equals(operation.getArgument("cancel"));
        if (LogLevel.hasVerboseLevel(this.logLevel)) {
            StringBuilder sb = new StringBuilder();
            sb.append(getThreadLogPrefix());
            sb.append("cursor ");
            sb.append(iIntValue);
            sb.append(zEquals ? " cancel" : " next");
            LogInstrumentation.d("Sqflite", sb.toString());
        }
        SqfliteCursor sqfliteCursor = null;
        if (zEquals) {
            closeCursor(iIntValue);
            operation.success(null);
            return true;
        }
        SqfliteCursor sqfliteCursor2 = this.cursors.get(num);
        int i = 0;
        try {
            try {
                if (sqfliteCursor2 == null) {
                    throw new IllegalStateException("Cursor " + iIntValue + " not found");
                }
                Cursor cursor = sqfliteCursor2.cursor;
                Map<String, Object> mapCursorToResults = cursorToResults(cursor, Integer.valueOf(sqfliteCursor2.pageSize));
                z = (cursor.isLast() || cursor.isAfterLast()) ? false : true;
                if (z) {
                    try {
                        mapCursorToResults.put("cursorId", num);
                    } catch (Exception e) {
                        e = e;
                        handleException(e, operation);
                        if (sqfliteCursor2 != null) {
                            closeCursor(sqfliteCursor2);
                        } else {
                            sqfliteCursor = sqfliteCursor2;
                        }
                        if (!z && sqfliteCursor != null) {
                            closeCursor(sqfliteCursor);
                        }
                        return false;
                    }
                }
                operation.success(mapCursorToResults);
                if (!z) {
                    closeCursor(sqfliteCursor2);
                }
                return true;
            } catch (Throwable th) {
                th = th;
                i = iIntValue;
                if (i == 0 && sqfliteCursor2 != null) {
                    closeCursor(sqfliteCursor2);
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            z = false;
        } catch (Throwable th2) {
            th = th2;
            if (i == 0) {
                closeCursor(sqfliteCursor2);
            }
            throw th;
        }
    }

    private void closeCursor(SqfliteCursor sqfliteCursor) {
        try {
            int i = sqfliteCursor.cursorId;
            if (LogLevel.hasVerboseLevel(this.logLevel)) {
                LogInstrumentation.d("Sqflite", getThreadLogPrefix() + "closing cursor " + i);
            }
            this.cursors.remove(Integer.valueOf(i));
            sqfliteCursor.cursor.close();
        } catch (Exception unused) {
        }
    }

    private void closeCursor(int i) {
        SqfliteCursor sqfliteCursor = this.cursors.get(Integer.valueOf(i));
        if (sqfliteCursor != null) {
            closeCursor(sqfliteCursor);
        }
    }

    void handleException(Exception exc, Operation operation) {
        if (exc instanceof SQLiteCantOpenDatabaseException) {
            operation.error("sqlite_error", "open_failed " + this.path, null);
            return;
        }
        if (exc instanceof SQLException) {
            operation.error("sqlite_error", exc.getMessage(), SqlErrorInfo.getMap(operation));
        } else {
            operation.error("sqlite_error", exc.getMessage(), SqlErrorInfo.getMap(operation));
        }
    }

    private boolean executeOrError(Operation operation) {
        SqlCommand sqlCommand = operation.getSqlCommand();
        if (LogLevel.hasSqlLevel(this.logLevel)) {
            LogInstrumentation.d("Sqflite", getThreadLogPrefix() + sqlCommand);
        }
        Boolean inTransactionChange = operation.getInTransactionChange();
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            String sql = sqlCommand.getSql();
            Object[] sqlArguments = sqlCommand.getSqlArguments();
            if (writableDatabase == null) {
                writableDatabase.execSQL(sql, sqlArguments);
            } else {
                SQLiteInstrumentation.execSQL(writableDatabase, sql, sqlArguments);
            }
            enterOrLeaveInTransaction(inTransactionChange);
            return true;
        } catch (Exception e) {
            handleException(e, operation);
            return false;
        }
    }

    public void execute(final Operation operation) {
        wrapSqlOperationHandler(operation, new Runnable() { // from class: com.tekartik.sqflite.Database$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                Database.$r8$lambda$K8PcyFMaKQHnPxBKsYVTjMckAU8(this.f$0, operation);
            }
        });
    }

    public static /* synthetic */ void $r8$lambda$K8PcyFMaKQHnPxBKsYVTjMckAU8(Database database, Operation operation) {
        database.getClass();
        Boolean inTransactionChange = operation.getInTransactionChange();
        boolean z = Boolean.TRUE.equals(inTransactionChange) && operation.hasNullTransactionId();
        if (z) {
            int i = database.lastTransactionId + 1;
            database.lastTransactionId = i;
            database.currentTransactionId = Integer.valueOf(i);
        }
        if (!database.executeOrError(operation)) {
            if (z) {
                database.currentTransactionId = null;
            }
        } else if (z) {
            HashMap map = new HashMap();
            map.put("transactionId", database.currentTransactionId);
            operation.success(map);
        } else {
            if (Boolean.FALSE.equals(inTransactionChange)) {
                database.currentTransactionId = null;
            }
            operation.success(null);
        }
    }

    private boolean doExecute(Operation operation) {
        if (!executeOrError(operation)) {
            return false;
        }
        operation.success(null);
        return true;
    }

    public void insert(final Operation operation) {
        wrapSqlOperationHandler(operation, new Runnable() { // from class: com.tekartik.sqflite.Database$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f$0.doInsert(operation);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean doInsert(Operation operation) throws Throwable {
        if (!executeOrError(operation)) {
            return false;
        }
        Cursor cursor = null;
        try {
            if (operation.getNoResult()) {
                operation.success(null);
                return true;
            }
            try {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                Cursor cursorRawQuery = writableDatabase == null ? writableDatabase.rawQuery("SELECT changes(), last_insert_rowid()", null) : SQLiteInstrumentation.rawQuery(writableDatabase, "SELECT changes(), last_insert_rowid()", null);
                if (cursorRawQuery != null) {
                    try {
                        if (cursorRawQuery.getCount() > 0 && cursorRawQuery.moveToFirst()) {
                            if (cursorRawQuery.getInt(0) == 0) {
                                if (LogLevel.hasSqlLevel(this.logLevel)) {
                                    LogInstrumentation.d("Sqflite", getThreadLogPrefix() + "no changes (id was " + cursorRawQuery.getLong(1) + ")");
                                }
                                operation.success(null);
                                cursorRawQuery.close();
                                return true;
                            }
                            long j = cursorRawQuery.getLong(1);
                            if (LogLevel.hasSqlLevel(this.logLevel)) {
                                LogInstrumentation.d("Sqflite", getThreadLogPrefix() + "inserted " + j);
                            }
                            operation.success(Long.valueOf(j));
                            cursorRawQuery.close();
                            return true;
                        }
                    } catch (Exception e) {
                        cursor = cursorRawQuery;
                        e = e;
                        handleException(e, operation);
                        if (cursor != null) {
                            cursor.close();
                        }
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorRawQuery;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                LogInstrumentation.e("Sqflite", getThreadLogPrefix() + "fail to read changes for Insert");
                operation.success(null);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return true;
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public void update(final Operation operation) {
        wrapSqlOperationHandler(operation, new Runnable() { // from class: com.tekartik.sqflite.Database$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f$0.doUpdate(operation);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean doUpdate(Operation operation) throws Throwable {
        if (!executeOrError(operation)) {
            return false;
        }
        Cursor cursor = null;
        try {
            if (operation.getNoResult()) {
                operation.success(null);
                return true;
            }
            try {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                Cursor cursorRawQuery = writableDatabase == null ? writableDatabase.rawQuery("SELECT changes()", null) : SQLiteInstrumentation.rawQuery(writableDatabase, "SELECT changes()", null);
                if (cursorRawQuery != null) {
                    try {
                        if (cursorRawQuery.getCount() > 0 && cursorRawQuery.moveToFirst()) {
                            int i = cursorRawQuery.getInt(0);
                            if (LogLevel.hasSqlLevel(this.logLevel)) {
                                LogInstrumentation.d("Sqflite", getThreadLogPrefix() + "changed " + i);
                            }
                            operation.success(Integer.valueOf(i));
                            cursorRawQuery.close();
                            return true;
                        }
                    } catch (Exception e) {
                        cursor = cursorRawQuery;
                        e = e;
                        handleException(e, operation);
                        if (cursor != null) {
                            cursor.close();
                        }
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorRawQuery;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                LogInstrumentation.e("Sqflite", getThreadLogPrefix() + "fail to read changes for Update/Delete");
                operation.success(null);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return true;
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void batch(MethodCall methodCall, MethodChannel.Result result) {
        MethodCallOperation methodCallOperation = new MethodCallOperation(methodCall, result);
        boolean noResult = methodCallOperation.getNoResult();
        boolean continueOnError = methodCallOperation.getContinueOnError();
        List list = (List) methodCallOperation.getArgument("operations");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BatchOperation batchOperation = new BatchOperation((Map) it.next(), noResult);
            String method = batchOperation.getMethod();
            method.getClass();
            switch (method) {
                case "execute":
                    if (!doExecute(batchOperation)) {
                        if (continueOnError) {
                            batchOperation.handleErrorContinue(arrayList);
                        } else {
                            batchOperation.handleError(result);
                            return;
                        }
                        break;
                    } else {
                        batchOperation.handleSuccess(arrayList);
                        break;
                    }
                    break;
                case "insert":
                    if (!doInsert(batchOperation)) {
                        if (continueOnError) {
                            batchOperation.handleErrorContinue(arrayList);
                        } else {
                            batchOperation.handleError(result);
                            return;
                        }
                        break;
                    } else {
                        batchOperation.handleSuccess(arrayList);
                        break;
                    }
                    break;
                case "update":
                    if (!doUpdate(batchOperation)) {
                        if (continueOnError) {
                            batchOperation.handleErrorContinue(arrayList);
                        } else {
                            batchOperation.handleError(result);
                            return;
                        }
                        break;
                    } else {
                        batchOperation.handleSuccess(arrayList);
                        break;
                    }
                    break;
                case "query":
                    if (!doQuery(batchOperation)) {
                        if (continueOnError) {
                            batchOperation.handleErrorContinue(arrayList);
                        } else {
                            batchOperation.handleError(result);
                            return;
                        }
                        break;
                    } else {
                        batchOperation.handleSuccess(arrayList);
                        break;
                    }
                    break;
                default:
                    result.error("bad_param", "Batch method '" + method + "' not supported", null);
                    return;
            }
        }
        if (noResult) {
            result.success(null);
        } else {
            result.success(arrayList);
        }
    }

    synchronized boolean isInTransaction() {
        return this.transactionDepth > 0;
    }

    synchronized void enterOrLeaveInTransaction(Boolean bool) {
        try {
            if (Boolean.TRUE.equals(bool)) {
                this.transactionDepth++;
            } else if (Boolean.FALSE.equals(bool)) {
                this.transactionDepth--;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
