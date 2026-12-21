package com.tekartik.sqflite;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.tekartik.sqflite.dev.Debug;
import com.tekartik.sqflite.operation.MethodCallOperation;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.StandardMethodCodec;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
public class SqflitePlugin implements FlutterPlugin, MethodChannel.MethodCallHandler {
    private static DatabaseWorkerPool databaseWorkerPool;
    static String databasesPath;
    private Context context;
    private MethodChannel methodChannel;
    static final Map<String, Integer> _singleInstancesByPath = new HashMap();

    @SuppressLint({"UseSparseArrays"})
    static final Map<Integer, Database> databaseMap = new HashMap();
    private static final Object databaseMapLocker = new Object();
    private static final Object openCloseLocker = new Object();
    static int logLevel = 0;
    private static int THREAD_PRIORITY = 0;
    private static int THREAD_COUNT = 1;
    private static int databaseId = 0;

    static boolean isInMemoryPath(String str) {
        return str == null || str.equals(":memory:");
    }

    static Map makeOpenResult(int i, boolean z, boolean z2) {
        HashMap map = new HashMap();
        map.put(DistributedTracing.NR_ID_ATTRIBUTE, Integer.valueOf(i));
        if (z) {
            map.put("recovered", Boolean.TRUE);
        }
        if (z2) {
            map.put("recoveredInTransaction", Boolean.TRUE);
        }
        return map;
    }

    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        onAttachedToEngine(flutterPluginBinding.getApplicationContext(), flutterPluginBinding.getBinaryMessenger());
    }

    private void onAttachedToEngine(Context context, BinaryMessenger binaryMessenger) {
        this.context = context;
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "com.tekartik.sqflite", StandardMethodCodec.INSTANCE, binaryMessenger.makeBackgroundTaskQueue());
        this.methodChannel = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.context = null;
        this.methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
        this.methodChannel = null;
    }

    private Database getDatabase(int i) {
        return databaseMap.get(Integer.valueOf(i));
    }

    private Database getDatabaseOrError(MethodCall methodCall, MethodChannel.Result result) {
        int iIntValue = ((Integer) methodCall.argument(DistributedTracing.NR_ID_ATTRIBUTE)).intValue();
        Database database = getDatabase(iIntValue);
        if (database != null) {
            return database;
        }
        result.error("sqlite_error", "database_closed " + iIntValue, (Object) null);
        return null;
    }

    private void onQueryCall(final MethodCall methodCall, final MethodChannel.Result result) {
        final Database databaseOrError = getDatabaseOrError(methodCall, result);
        if (databaseOrError == null) {
            return;
        }
        databaseWorkerPool.post(databaseOrError, new Runnable() { // from class: com.tekartik.sqflite.SqflitePlugin$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                databaseOrError.query(new MethodCallOperation(methodCall, result));
            }
        });
    }

    private void onQueryCursorNextCall(final MethodCall methodCall, final MethodChannel.Result result) {
        final Database databaseOrError = getDatabaseOrError(methodCall, result);
        if (databaseOrError == null) {
            return;
        }
        databaseWorkerPool.post(databaseOrError, new Runnable() { // from class: com.tekartik.sqflite.SqflitePlugin$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                databaseOrError.queryCursorNext(new MethodCallOperation(methodCall, result));
            }
        });
    }

    private void onBatchCall(final MethodCall methodCall, final MethodChannel.Result result) {
        final Database databaseOrError = getDatabaseOrError(methodCall, result);
        if (databaseOrError == null) {
            return;
        }
        databaseWorkerPool.post(databaseOrError, new Runnable() { // from class: com.tekartik.sqflite.SqflitePlugin$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                databaseOrError.batch(methodCall, result);
            }
        });
    }

    private void onInsertCall(final MethodCall methodCall, final MethodChannel.Result result) {
        final Database databaseOrError = getDatabaseOrError(methodCall, result);
        if (databaseOrError == null) {
            return;
        }
        databaseWorkerPool.post(databaseOrError, new Runnable() { // from class: com.tekartik.sqflite.SqflitePlugin$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                databaseOrError.insert(new MethodCallOperation(methodCall, result));
            }
        });
    }

    private void onExecuteCall(final MethodCall methodCall, final MethodChannel.Result result) {
        final Database databaseOrError = getDatabaseOrError(methodCall, result);
        if (databaseOrError == null) {
            return;
        }
        databaseWorkerPool.post(databaseOrError, new Runnable() { // from class: com.tekartik.sqflite.SqflitePlugin$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                databaseOrError.execute(new MethodCallOperation(methodCall, result));
            }
        });
    }

    private void onSetLocaleCall(final MethodCall methodCall, final MethodChannel.Result result) {
        final Database databaseOrError = getDatabaseOrError(methodCall, result);
        if (databaseOrError == null) {
            return;
        }
        databaseWorkerPool.post(databaseOrError, new Runnable() { // from class: com.tekartik.sqflite.SqflitePlugin$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                SqflitePlugin.$r8$lambda$rFrbW3eANsNmJ48a14L4quorass(methodCall, databaseOrError, result);
            }
        });
    }

    public static /* synthetic */ void $r8$lambda$rFrbW3eANsNmJ48a14L4quorass(MethodCall methodCall, Database database, MethodChannel.Result result) {
        try {
            database.sqliteDatabase.setLocale(Utils.localeForLanguateTag((String) methodCall.argument("locale")));
            result.success((Object) null);
        } catch (Exception e) {
            result.error("sqlite_error", "Error calling setLocale: " + e.getMessage(), (Object) null);
        }
    }

    private void onUpdateCall(final MethodCall methodCall, final MethodChannel.Result result) {
        final Database databaseOrError = getDatabaseOrError(methodCall, result);
        if (databaseOrError == null) {
            return;
        }
        databaseWorkerPool.post(databaseOrError, new Runnable() { // from class: com.tekartik.sqflite.SqflitePlugin$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                databaseOrError.update(new MethodCallOperation(methodCall, result));
            }
        });
    }

    private void onDebugCall(MethodCall methodCall, MethodChannel.Result result) {
        String str = (String) methodCall.argument("cmd");
        HashMap map = new HashMap();
        if ("get".equals(str)) {
            int i = logLevel;
            if (i > 0) {
                map.put("logLevel", Integer.valueOf(i));
            }
            Map<Integer, Database> map2 = databaseMap;
            if (!map2.isEmpty()) {
                HashMap map3 = new HashMap();
                for (Map.Entry<Integer, Database> entry : map2.entrySet()) {
                    Database value = entry.getValue();
                    HashMap map4 = new HashMap();
                    map4.put("path", value.path);
                    map4.put("singleInstance", Boolean.valueOf(value.singleInstance));
                    int i2 = value.logLevel;
                    if (i2 > 0) {
                        map4.put("logLevel", Integer.valueOf(i2));
                    }
                    map3.put(entry.getKey().toString(), map4);
                }
                map.put("databases", map3);
            }
        }
        result.success(map);
    }

    private void onDebugModeCall(MethodCall methodCall, MethodChannel.Result result) {
        Debug.LOGV = Boolean.TRUE.equals(methodCall.arguments());
        Debug.EXTRA_LOGV = Debug._EXTRA_LOGV && Debug.LOGV;
        if (Debug.LOGV) {
            if (Debug.EXTRA_LOGV) {
                logLevel = 2;
            } else if (Debug.LOGV) {
                logLevel = 1;
            }
        } else {
            logLevel = 0;
        }
        result.success((Object) null);
    }

    private void onOpenDatabaseCall(final MethodCall methodCall, final MethodChannel.Result result) {
        final int i;
        Database database;
        final String str = (String) methodCall.argument("path");
        final Boolean bool = (Boolean) methodCall.argument("readOnly");
        final boolean zIsInMemoryPath = isInMemoryPath(str);
        boolean z = (Boolean.FALSE.equals(methodCall.argument("singleInstance")) || zIsInMemoryPath) ? false : true;
        if (z) {
            synchronized (databaseMapLocker) {
                try {
                    if (LogLevel.hasVerboseLevel(logLevel)) {
                        LogInstrumentation.d("Sqflite", "Look for " + str + " in " + _singleInstancesByPath.keySet());
                    }
                    Integer num = _singleInstancesByPath.get(str);
                    if (num != null && (database = databaseMap.get(num)) != null) {
                        if (!database.sqliteDatabase.isOpen()) {
                            if (LogLevel.hasVerboseLevel(logLevel)) {
                                LogInstrumentation.d("Sqflite", database.getThreadLogPrefix() + "single instance database of " + str + " not opened");
                            }
                        } else {
                            if (LogLevel.hasVerboseLevel(logLevel)) {
                                StringBuilder sb = new StringBuilder();
                                sb.append(database.getThreadLogPrefix());
                                sb.append("re-opened single instance ");
                                sb.append(database.isInTransaction() ? "(in transaction) " : "");
                                sb.append(num);
                                sb.append(" ");
                                sb.append(str);
                                LogInstrumentation.d("Sqflite", sb.toString());
                            }
                            result.success(makeOpenResult(num.intValue(), true, database.isInTransaction()));
                            return;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Object obj = databaseMapLocker;
        synchronized (obj) {
            i = databaseId + 1;
            databaseId = i;
        }
        final Database database2 = new Database(this.context, str, i, z, logLevel);
        synchronized (obj) {
            try {
                if (databaseWorkerPool == null) {
                    DatabaseWorkerPool databaseWorkerPoolCreate = DatabaseWorkerPool.create("Sqflite", THREAD_COUNT, THREAD_PRIORITY);
                    databaseWorkerPool = databaseWorkerPoolCreate;
                    databaseWorkerPoolCreate.start();
                    if (LogLevel.hasSqlLevel(database2.logLevel)) {
                        LogInstrumentation.d("Sqflite", database2.getThreadLogPrefix() + "starting worker pool with priority " + THREAD_PRIORITY);
                    }
                }
                database2.databaseWorkerPool = databaseWorkerPool;
                if (LogLevel.hasSqlLevel(database2.logLevel)) {
                    LogInstrumentation.d("Sqflite", database2.getThreadLogPrefix() + "opened " + i + " " + str);
                }
                final boolean z2 = z;
                databaseWorkerPool.post(database2, new Runnable() { // from class: com.tekartik.sqflite.SqflitePlugin$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        SqflitePlugin.m1069$r8$lambda$kgumLscN8bcboVLo1KXw1hrIyM(zIsInMemoryPath, str, result, bool, database2, methodCall, z2, i);
                    }
                });
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0049 A[Catch: all -> 0x003f, Exception -> 0x004d, TryCatch #1 {Exception -> 0x004d, blocks: (B:16:0x0041, B:18:0x0049, B:21:0x004f), top: B:45:0x0041, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x004f A[Catch: all -> 0x003f, Exception -> 0x004d, TRY_LEAVE, TryCatch #1 {Exception -> 0x004d, blocks: (B:16:0x0041, B:18:0x0049, B:21:0x004f), top: B:45:0x0041, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0063 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:25:0x0057, B:28:0x0063, B:29:0x006c), top: B:43:0x0057, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0075 A[Catch: all -> 0x003f, TryCatch #2 {, blocks: (B:5:0x0005, B:7:0x0019, B:9:0x001f, B:11:0x0025, B:12:0x003d, B:16:0x0041, B:18:0x0049, B:22:0x0052, B:23:0x0054, B:30:0x006d, B:32:0x0075, B:33:0x009a, B:37:0x00a5, B:21:0x004f, B:38:0x00a6, B:39:0x00ae, B:25:0x0057, B:28:0x0063, B:29:0x006c), top: B:46:0x0005, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x0075, please report this as an issue */
    /* JADX INFO: renamed from: $r8$lambda$kgumLscN8bcbo-VLo1KXw1hrIyM, reason: not valid java name */
    public static /* synthetic */ void m1069$r8$lambda$kgumLscN8bcboVLo1KXw1hrIyM(boolean z, String str, MethodChannel.Result result, Boolean bool, Database database, MethodCall methodCall, boolean z2, int i) {
        synchronized (openCloseLocker) {
            if (!z) {
                File file = new File(new File(str).getParent());
                if (!file.exists() && !file.mkdirs() && !file.exists()) {
                    result.error("sqlite_error", "open_failed " + str, (Object) null);
                    return;
                }
                try {
                    if (Boolean.TRUE.equals(bool)) {
                        database.openReadOnly();
                    } else {
                        database.open();
                    }
                    synchronized (databaseMapLocker) {
                        if (z2) {
                            try {
                                _singleInstancesByPath.put(str, Integer.valueOf(i));
                                databaseMap.put(Integer.valueOf(i), database);
                            } catch (Throwable th) {
                                throw th;
                            }
                        } else {
                            databaseMap.put(Integer.valueOf(i), database);
                        }
                    }
                    if (LogLevel.hasSqlLevel(database.logLevel)) {
                        LogInstrumentation.d("Sqflite", database.getThreadLogPrefix() + "opened " + i + " " + str);
                    }
                    result.success(makeOpenResult(i, false, false));
                    return;
                } catch (Exception e) {
                    database.handleException(e, new MethodCallOperation(methodCall, result));
                    return;
                }
            }
            if (Boolean.TRUE.equals(bool)) {
                database.openReadOnly();
            } else {
                database.open();
            }
            synchronized (databaseMapLocker) {
                if (z2) {
                    _singleInstancesByPath.put(str, Integer.valueOf(i));
                    databaseMap.put(Integer.valueOf(i), database);
                    if (LogLevel.hasSqlLevel(database.logLevel)) {
                        LogInstrumentation.d("Sqflite", database.getThreadLogPrefix() + "opened " + i + " " + str);
                    }
                    result.success(makeOpenResult(i, false, false));
                    return;
                }
                databaseMap.put(Integer.valueOf(i), database);
                if (LogLevel.hasSqlLevel(database.logLevel)) {
                    LogInstrumentation.d("Sqflite", database.getThreadLogPrefix() + "opened " + i + " " + str);
                }
                result.success(makeOpenResult(i, false, false));
                return;
            }
            throw th;
        }
    }

    private void onCloseDatabaseCall(MethodCall methodCall, final MethodChannel.Result result) {
        Integer num = (Integer) methodCall.argument(DistributedTracing.NR_ID_ATTRIBUTE);
        int iIntValue = num.intValue();
        final Database databaseOrError = getDatabaseOrError(methodCall, result);
        if (databaseOrError == null) {
            return;
        }
        if (LogLevel.hasSqlLevel(databaseOrError.logLevel)) {
            LogInstrumentation.d("Sqflite", databaseOrError.getThreadLogPrefix() + "closing " + iIntValue + " " + databaseOrError.path);
        }
        String str = databaseOrError.path;
        synchronized (databaseMapLocker) {
            try {
                databaseMap.remove(num);
                if (databaseOrError.singleInstance) {
                    _singleInstancesByPath.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        databaseWorkerPool.post(databaseOrError, new Runnable() { // from class: com.tekartik.sqflite.SqflitePlugin.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (SqflitePlugin.openCloseLocker) {
                    SqflitePlugin.this.closeDatabase(databaseOrError);
                }
                result.success((Object) null);
            }
        });
    }

    private void onDeleteDatabaseCall(MethodCall methodCall, final MethodChannel.Result result) {
        final Database database;
        Map<Integer, Database> map;
        final String str = (String) methodCall.argument("path");
        synchronized (databaseMapLocker) {
            try {
                if (LogLevel.hasVerboseLevel(logLevel)) {
                    LogInstrumentation.d("Sqflite", "Look for " + str + " in " + _singleInstancesByPath.keySet());
                }
                Map<String, Integer> map2 = _singleInstancesByPath;
                Integer num = map2.get(str);
                if (num == null || (database = (map = databaseMap).get(num)) == null || !database.sqliteDatabase.isOpen()) {
                    database = null;
                } else {
                    if (LogLevel.hasVerboseLevel(logLevel)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(database.getThreadLogPrefix());
                        sb.append("found single instance ");
                        sb.append(database.isInTransaction() ? "(in transaction) " : "");
                        sb.append(num);
                        sb.append(" ");
                        sb.append(str);
                        LogInstrumentation.d("Sqflite", sb.toString());
                    }
                    map.remove(num);
                    map2.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Runnable runnable = new Runnable() { // from class: com.tekartik.sqflite.SqflitePlugin.2
            @Override // java.lang.Runnable
            public void run() {
                synchronized (SqflitePlugin.openCloseLocker) {
                    Database database2 = database;
                    if (database2 != null) {
                        SqflitePlugin.this.closeDatabase(database2);
                    }
                    try {
                        if (LogLevel.hasVerboseLevel(SqflitePlugin.logLevel)) {
                            LogInstrumentation.d("Sqflite", "delete database " + str);
                        }
                        Database.deleteDatabase(str);
                    } catch (Exception e) {
                        LogInstrumentation.e("Sqflite", "error " + e + " while closing database " + SqflitePlugin.databaseId);
                    }
                }
                result.success((Object) null);
            }
        };
        DatabaseWorkerPool databaseWorkerPool2 = databaseWorkerPool;
        if (databaseWorkerPool2 != null) {
            databaseWorkerPool2.post(database, runnable);
        } else {
            runnable.run();
        }
    }

    private void onDatabaseExistsCall(MethodCall methodCall, MethodChannel.Result result) {
        result.success(Boolean.valueOf(Database.existsDatabase((String) methodCall.argument("path"))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeDatabase(Database database) {
        try {
            if (LogLevel.hasSqlLevel(database.logLevel)) {
                LogInstrumentation.d("Sqflite", database.getThreadLogPrefix() + "closing database ");
            }
            database.close();
        } catch (Exception e) {
            LogInstrumentation.e("Sqflite", "error " + e + " while closing database " + databaseId);
        }
        synchronized (databaseMapLocker) {
            try {
                if (databaseMap.isEmpty() && databaseWorkerPool != null) {
                    if (LogLevel.hasSqlLevel(database.logLevel)) {
                        LogInstrumentation.d("Sqflite", database.getThreadLogPrefix() + "stopping thread");
                    }
                    databaseWorkerPool.quit();
                    databaseWorkerPool = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String str = methodCall.method;
        str.getClass();
        switch (str) {
            case "execute":
                onExecuteCall(methodCall, result);
                break;
            case "closeDatabase":
                onCloseDatabaseCall(methodCall, result);
                break;
            case "options":
                onOptionsCall(methodCall, result);
                break;
            case "insert":
                onInsertCall(methodCall, result);
                break;
            case "update":
                onUpdateCall(methodCall, result);
                break;
            case "androidSetLocale":
                onSetLocaleCall(methodCall, result);
                break;
            case "deleteDatabase":
                onDeleteDatabaseCall(methodCall, result);
                break;
            case "debugMode":
                onDebugModeCall(methodCall, result);
                break;
            case "openDatabase":
                onOpenDatabaseCall(methodCall, result);
                break;
            case "batch":
                onBatchCall(methodCall, result);
                break;
            case "debug":
                onDebugCall(methodCall, result);
                break;
            case "query":
                onQueryCall(methodCall, result);
                break;
            case "databaseExists":
                onDatabaseExistsCall(methodCall, result);
                break;
            case "queryCursorNext":
                onQueryCursorNextCall(methodCall, result);
                break;
            case "getPlatformVersion":
                result.success("Android " + Build.VERSION.RELEASE);
                break;
            case "getDatabasesPath":
                onGetDatabasesPathCall(methodCall, result);
                break;
            default:
                result.notImplemented();
                break;
        }
    }

    void onOptionsCall(MethodCall methodCall, MethodChannel.Result result) {
        Object objArgument = methodCall.argument("androidThreadPriority");
        if (objArgument != null) {
            THREAD_PRIORITY = ((Integer) objArgument).intValue();
        }
        Object objArgument2 = methodCall.argument("androidThreadCount");
        if (objArgument2 != null && !objArgument2.equals(Integer.valueOf(THREAD_COUNT))) {
            THREAD_COUNT = ((Integer) objArgument2).intValue();
            DatabaseWorkerPool databaseWorkerPool2 = databaseWorkerPool;
            if (databaseWorkerPool2 != null) {
                databaseWorkerPool2.quit();
                databaseWorkerPool = null;
            }
        }
        Integer logLevel2 = LogLevel.getLogLevel(methodCall);
        if (logLevel2 != null) {
            logLevel = logLevel2.intValue();
        }
        result.success((Object) null);
    }

    void onGetDatabasesPathCall(MethodCall methodCall, MethodChannel.Result result) {
        if (databasesPath == null) {
            databasesPath = this.context.getDatabasePath("tekartik_sqflite.db").getParent();
        }
        result.success(databasesPath);
    }
}
