package com.amplitude.core.utilities;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import com.amplitude.android.migration.DatabaseConstants;
import com.amplitude.common.Logger;
import com.amplitude.id.utilities.FileUtilsKt;
import com.amplitude.id.utilities.KeyValueStore;
import com.urbanairship.android.framework.proxy.proxies.LiveUpdateRequest;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\u0018\u0000 =2\u00020\u0001:\u0001=B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0006\u0010\u001d\u001a\u00020\u001eJ\b\u0010\u001f\u001a\u00020\u0003H\u0002J\u0012\u0010 \u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010\u0003H\u0002J\u0019\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010$J\u0010\u0010%\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0003H\u0002J\b\u0010&\u001a\u00020'H\u0002J\u0011\u0010(\u001a\u00020\u001eH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010)J\b\u0010*\u001a\u00020'H\u0002J\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00050,J\u000e\u0010-\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u0005J\u000e\u0010.\u001a\u00020'2\u0006\u0010#\u001a\u00020\u0005J\u0010\u0010/\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u0003H\u0002J\b\u00100\u001a\u00020\u001eH\u0002J\u0011\u00101\u001a\u00020\u001eH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010)J\u0016\u00102\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u00052\u0006\u00103\u001a\u000204J\u0019\u00105\u001a\u00020\u001e2\u0006\u00106\u001a\u00020\u0005H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010$J(\u00107\u001a\u00020\u001e2\f\u00103\u001a\b\u0012\u0004\u0012\u0002080,2\u0006\u0010!\u001a\u00020\u00032\b\b\u0002\u00109\u001a\u00020'H\u0002J\"\u0010:\u001a\u00020\u001e2\u0006\u0010;\u001a\u00020<2\u0006\u0010!\u001a\u00020\u00032\b\b\u0002\u00109\u001a\u00020'H\u0002R\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n \u0018*\u0004\u0018\u00010\u00170\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u001a\u001a\n \u0018*\u0004\u0018\u00010\u00170\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006>"}, d2 = {"Lcom/amplitude/core/utilities/EventsFileManager;", "", "directory", "Ljava/io/File;", "storageKey", "", "kvs", "Lcom/amplitude/id/utilities/KeyValueStore;", "logger", "Lcom/amplitude/common/Logger;", "diagnostics", "Lcom/amplitude/core/utilities/Diagnostics;", "(Ljava/io/File;Ljava/lang/String;Lcom/amplitude/id/utilities/KeyValueStore;Lcom/amplitude/common/Logger;Lcom/amplitude/core/utilities/Diagnostics;)V", "curFile", "", "getCurFile", "()Ljava/util/Map;", "fileIndexKey", "filePathSet", "", "getFilePathSet", "()Ljava/util/Set;", "readMutex", "Lkotlinx/coroutines/sync/Mutex;", "kotlin.jvm.PlatformType", "storageVersionKey", "writeMutex", "getWriteMutex", "()Lkotlinx/coroutines/sync/Mutex;", "cleanupMetadata", "", "currentFile", "finish", Action.FILE_ATTRIBUTE, "getEventString", "filePath", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSortKeyForFile", "guardDirectory", "", "handleV1Files", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "incrementFileIndex", "read", "", "release", "remove", "rename", "reset", "rollover", "splitFile", "events", "Lorg/json/JSONArray;", "storeEvent", DatabaseConstants.EVENT_FIELD, "writeEventsToSplitFile", "Lorg/json/JSONObject;", "append", "writeToFile", LiveUpdateRequest.CONTENT, "", "Companion", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEventsFileManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventsFileManager.kt\ncom/amplitude/core/utilities/EventsFileManager\n+ 2 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 5 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,361:1\n73#2,2:362\n73#2,2:365\n1#3:364\n1#3:367\n108#4,10:368\n108#4,10:384\n108#4,8:394\n117#4:404\n108#4,8:406\n117#4:417\n26#5:378\n26#5:405\n26#5:414\n6442#6:379\n13579#6,2:415\n1549#7:380\n1620#7,3:381\n1855#7,2:402\n*S KotlinDebug\n*F\n+ 1 EventsFileManager.kt\ncom/amplitude/core/utilities/EventsFileManager\n*L\n41#1:362,2\n42#1:365,2\n41#1:364\n42#1:367\n57#1:368,10\n127#1:384,10\n156#1:394,8\n156#1:404\n321#1:406,8\n321#1:417\n106#1:378\n241#1:405\n328#1:414\n107#1:379\n329#1:415,2\n109#1:380\n109#1:381,3\n169#1:402,2\n*E\n"})
public final class EventsFileManager {

    @NotNull
    public static final String DELIMITER = "\u0000";
    public static final int MAX_FILE_SIZE = 975000;
    private final Map curFile;
    private final Diagnostics diagnostics;
    private final File directory;
    private final String fileIndexKey;
    private final Set filePathSet;
    private final KeyValueStore kvs;
    private final Logger logger;
    private final Mutex readMutex;
    private final String storageKey;
    private final String storageVersionKey;
    private final Mutex writeMutex;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final ConcurrentHashMap writeMutexMap = new ConcurrentHashMap();
    private static final ConcurrentHashMap readMutexMap = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.amplitude.core.utilities.EventsFileManager$getEventString$1, reason: invalid class name and case insensitive filesystem */
    static final class C01141 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C01141(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EventsFileManager.this.getEventString(null, this);
        }
    }

    /* JADX INFO: renamed from: com.amplitude.core.utilities.EventsFileManager$handleV1Files$1, reason: invalid class name and case insensitive filesystem */
    static final class C01151 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01151(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EventsFileManager.this.handleV1Files(this);
        }
    }

    /* JADX INFO: renamed from: com.amplitude.core.utilities.EventsFileManager$rollover$1, reason: invalid class name and case insensitive filesystem */
    static final class C01161 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01161(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EventsFileManager.this.rollover(this);
        }
    }

    /* JADX INFO: renamed from: com.amplitude.core.utilities.EventsFileManager$storeEvent$1, reason: invalid class name and case insensitive filesystem */
    static final class C01171 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C01171(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EventsFileManager.this.storeEvent(null, this);
        }
    }

    public EventsFileManager(@NotNull File file, @NotNull String str, @NotNull KeyValueStore keyValueStore, @NotNull Logger logger, @NotNull Diagnostics diagnostics) {
        Object objPutIfAbsent;
        Object objPutIfAbsent2;
        Intrinsics.checkNotNullParameter(file, "directory");
        Intrinsics.checkNotNullParameter(str, "storageKey");
        Intrinsics.checkNotNullParameter(keyValueStore, "kvs");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(diagnostics, "diagnostics");
        this.directory = file;
        this.storageKey = str;
        this.kvs = keyValueStore;
        this.logger = logger;
        this.diagnostics = diagnostics;
        this.fileIndexKey = "amplitude.events.file.index." + str;
        this.storageVersionKey = "amplitude.events.file.version." + str;
        Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        Intrinsics.checkNotNullExpressionValue(setNewSetFromMap, "newSetFromMap(ConcurrentHashMap())");
        this.filePathSet = setNewSetFromMap;
        this.curFile = new ConcurrentHashMap();
        ConcurrentHashMap concurrentHashMap = writeMutexMap;
        Object objMutex$default = concurrentHashMap.get(str);
        if (objMutex$default == null && (objPutIfAbsent2 = concurrentHashMap.putIfAbsent(str, (objMutex$default = MutexKt.Mutex$default(false, 1, (Object) null)))) != null) {
            objMutex$default = objPutIfAbsent2;
        }
        this.writeMutex = (Mutex) objMutex$default;
        ConcurrentHashMap concurrentHashMap2 = readMutexMap;
        Object objMutex$default2 = concurrentHashMap2.get(str);
        if (objMutex$default2 == null && (objPutIfAbsent = concurrentHashMap2.putIfAbsent(str, (objMutex$default2 = MutexKt.Mutex$default(false, 1, (Object) null)))) != null) {
            objMutex$default2 = objPutIfAbsent;
        }
        this.readMutex = (Mutex) objMutex$default2;
        guardDirectory();
        BuildersKt.runBlocking$default((CoroutineContext) null, new AnonymousClass1(null), 1, (Object) null);
    }

    @NotNull
    public final Set<String> getFilePathSet() {
        return this.filePathSet;
    }

    @NotNull
    public final Map<String, File> getCurFile() {
        return this.curFile;
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/amplitude/core/utilities/EventsFileManager$Companion;", "", "()V", "DELIMITER", "", "MAX_FILE_SIZE", "", "readMutexMap", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlinx/coroutines/sync/Mutex;", "getReadMutexMap", "()Ljava/util/concurrent/ConcurrentHashMap;", "writeMutexMap", "getWriteMutexMap", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final ConcurrentHashMap<String, Mutex> getWriteMutexMap() {
            return EventsFileManager.writeMutexMap;
        }

        @NotNull
        public final ConcurrentHashMap<String, Mutex> getReadMutexMap() {
            return EventsFileManager.readMutexMap;
        }
    }

    public final Mutex getWriteMutex() {
        return this.writeMutex;
    }

    /* JADX INFO: renamed from: com.amplitude.core.utilities.EventsFileManager$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return EventsFileManager.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                EventsFileManager eventsFileManager = EventsFileManager.this;
                this.label = 1;
                if (eventsFileManager.handleV1Files(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b5 A[Catch: all -> 0x0074, TRY_LEAVE, TryCatch #1 {all -> 0x0074, blocks: (B:18:0x005c, B:39:0x0122, B:21:0x0064, B:24:0x0070, B:30:0x00aa, B:32:0x00b5, B:34:0x00c2, B:37:0x00c7, B:38:0x00f8, B:29:0x0078), top: B:46:0x005c, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object storeEvent(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        C01171 c01171;
        Mutex mutex;
        String str2;
        if (continuation instanceof C01171) {
            c01171 = (C01171) continuation;
            int i = c01171.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01171.label = i - Integer.MIN_VALUE;
            } else {
                c01171 = new C01171(continuation);
            }
        } else {
            c01171 = new C01171(continuation);
        }
        Object obj = c01171.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01171.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            mutex = this.writeMutex;
            Intrinsics.checkNotNullExpressionValue(mutex, "writeMutex");
            c01171.L$0 = this;
            c01171.L$1 = str;
            c01171.L$2 = mutex;
            c01171.label = 1;
            if (mutex.lock((Object) null, c01171) == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = str;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Mutex mutex2 = (Mutex) c01171.L$2;
            String str3 = (String) c01171.L$1;
            EventsFileManager eventsFileManager = (EventsFileManager) c01171.L$0;
            ResultKt.throwOnFailure(obj);
            mutex = mutex2;
            str2 = str3;
            this = eventsFileManager;
        }
        try {
            if (this.guardDirectory()) {
                File fileCurrentFile = this.currentFile();
                if (!fileCurrentFile.exists()) {
                    try {
                        fileCurrentFile.createNewFile();
                        while (fileCurrentFile.length() > 975000) {
                            this.finish(fileCurrentFile);
                            fileCurrentFile = this.currentFile();
                            if (!fileCurrentFile.exists()) {
                                try {
                                    fileCurrentFile.createNewFile();
                                } catch (IOException e) {
                                    this.diagnostics.addErrorLog("Failed to create new storage file: " + e.getMessage());
                                    this.logger.error("Failed to create new storage file: " + fileCurrentFile.getPath());
                                    Unit unit = Unit.INSTANCE;
                                    mutex.unlock((Object) null);
                                    return Unit.INSTANCE;
                                }
                            }
                        }
                        byte[] bytes = (StringsKt.replace$default(str2, DELIMITER, "", false, 4, (Object) null) + (char) 0).getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                        this.writeToFile(bytes, fileCurrentFile, true);
                    } catch (IOException e2) {
                        this.diagnostics.addErrorLog("Failed to create new storage file: " + e2.getMessage());
                        this.logger.error("Failed to create new storage file: " + fileCurrentFile.getPath());
                    }
                } else {
                    while (fileCurrentFile.length() > 975000) {
                        this.finish(fileCurrentFile);
                        fileCurrentFile = this.currentFile();
                        if (!fileCurrentFile.exists()) {
                            fileCurrentFile.createNewFile();
                        }
                    }
                    byte[] bytes2 = (StringsKt.replace$default(str2, DELIMITER, "", false, 4, (Object) null) + (char) 0).getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
                    this.writeToFile(bytes2, fileCurrentFile, true);
                }
            }
            Unit unit2 = Unit.INSTANCE;
            mutex.unlock((Object) null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutex.unlock((Object) null);
            throw th;
        }
    }

    private final boolean incrementFileIndex() {
        return this.kvs.putLong(this.fileIndexKey, this.kvs.getLong(this.fileIndexKey, 0L) + 1);
    }

    @NotNull
    public final List<String> read() {
        File[] fileArrListFiles = this.directory.listFiles(new FilenameFilter() { // from class: com.amplitude.core.utilities.EventsFileManager$$ExternalSyntheticLambda0
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return EventsFileManager.read$lambda$3(this.f$0, file, str);
            }
        });
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        List listSortedWith = ArraysKt.sortedWith(fileArrListFiles, new Comparator() { // from class: com.amplitude.core.utilities.EventsFileManager$read$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                File file = (File) t;
                EventsFileManager eventsFileManager = this.this$0;
                Intrinsics.checkNotNullExpressionValue(file, "it");
                String sortKeyForFile = eventsFileManager.getSortKeyForFile(file);
                File file2 = (File) t2;
                EventsFileManager eventsFileManager2 = this.this$0;
                Intrinsics.checkNotNullExpressionValue(file2, "it");
                return ComparisonsKt.compareValues(sortKeyForFile, eventsFileManager2.getSortKeyForFile(file2));
            }
        });
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it = listSortedWith.iterator();
        while (it.hasNext()) {
            arrayList.add(((File) it.next()).getAbsolutePath());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean read$lambda$3(EventsFileManager eventsFileManager, File file, String str) {
        Intrinsics.checkNotNullParameter(eventsFileManager, "this$0");
        Intrinsics.checkNotNullExpressionValue(str, "name");
        return (!StringsKt.contains$default(str, eventsFileManager.storageKey, false, 2, (Object) null) || StringsKt.endsWith$default(str, ".tmp", false, 2, (Object) null) || StringsKt.endsWith$default(str, ".properties", false, 2, (Object) null)) ? false : true;
    }

    public final boolean remove(@NotNull String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.filePathSet.remove(filePath);
        return new File(filePath).delete();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object rollover(@NotNull Continuation<? super Unit> continuation) {
        C01161 c01161;
        Mutex mutex;
        if (continuation instanceof C01161) {
            c01161 = (C01161) continuation;
            int i = c01161.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01161.label = i - Integer.MIN_VALUE;
            } else {
                c01161 = new C01161(continuation);
            }
        } else {
            c01161 = new C01161(continuation);
        }
        Object obj = c01161.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01161.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            mutex = this.writeMutex;
            Intrinsics.checkNotNullExpressionValue(mutex, "writeMutex");
            c01161.L$0 = this;
            c01161.L$1 = mutex;
            c01161.label = 1;
            if (mutex.lock((Object) null, c01161) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Mutex mutex2 = (Mutex) c01161.L$1;
            EventsFileManager eventsFileManager = (EventsFileManager) c01161.L$0;
            ResultKt.throwOnFailure(obj);
            mutex = mutex2;
            this = eventsFileManager;
        }
        try {
            File fileCurrentFile = this.currentFile();
            if (fileCurrentFile.exists() && fileCurrentFile.length() > 0) {
                this.finish(fileCurrentFile);
            }
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            mutex.unlock((Object) null);
        }
    }

    public final void splitFile(@NotNull String filePath, @NotNull JSONArray events) throws JSONException {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(events, "events");
        File file = new File(filePath);
        if (file.exists()) {
            String name = file.getName();
            File file2 = new File(this.directory, name + "-1.tmp");
            File file3 = new File(this.directory, name + "-2.tmp");
            Pair<List<JSONObject>, List<JSONObject>> pairSplit = JSONUtilKt.split(events);
            writeEventsToSplitFile$default(this, (List) pairSplit.getFirst(), file2, false, 4, null);
            writeEventsToSplitFile$default(this, (List) pairSplit.getSecond(), file3, false, 4, null);
            remove(filePath);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    @Nullable
    public final Object getEventString(@NotNull String str, @NotNull Continuation<? super String> continuation) {
        C01141 c01141;
        Mutex mutex;
        if (continuation instanceof C01141) {
            c01141 = (C01141) continuation;
            int i = c01141.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01141.label = i - Integer.MIN_VALUE;
            } else {
                c01141 = new C01141(continuation);
            }
        } else {
            c01141 = new C01141(continuation);
        }
        Object obj = c01141.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01141.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            mutex = this.readMutex;
            Intrinsics.checkNotNullExpressionValue(mutex, "readMutex");
            c01141.L$0 = this;
            c01141.L$1 = str;
            c01141.L$2 = mutex;
            c01141.label = 1;
            if (mutex.lock((Object) null, c01141) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Mutex mutex2 = (Mutex) c01141.L$2;
            str = (String) c01141.L$1;
            EventsFileManager eventsFileManager = (EventsFileManager) c01141.L$0;
            ResultKt.throwOnFailure(obj);
            mutex = mutex2;
            this = eventsFileManager;
        }
        try {
            String string = "";
            if (this.filePathSet.contains(str)) {
                this.filePathSet.remove(str);
            } else {
                this.filePathSet.add(str);
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(new File(str)), Charsets.UTF_8), 8192);
                try {
                    String text = TextStreamsKt.readText(bufferedReader);
                    if (StringsKt.endsWith$default(text, DELIMITER, false, 2, (Object) null)) {
                        JSONArray jSONArray = new JSONArray();
                        for (String str2 : StringsKt.split$default(text, new String[]{DELIMITER}, false, 0, 6, (Object) null)) {
                            if (str2.length() > 0) {
                                try {
                                    jSONArray.put(new JSONObject(str2));
                                } catch (JSONException unused) {
                                    this.diagnostics.addMalformedEvent(str2);
                                    this.logger.error("Failed to parse event: " + str2);
                                }
                            }
                        }
                        string = jSONArray.length() > 0 ? jSONArray.toString() : "";
                        Intrinsics.checkNotNullExpressionValue(string, "if (events.length() > 0)… \"\"\n                    }");
                    } else {
                        String str3 = '[' + StringsKt.trimEnd(StringsKt.trimStart(text, new char[]{'[', CoreConstants.COMMA_CHAR}), new char[]{']', CoreConstants.COMMA_CHAR}) + ']';
                        try {
                            String string2 = new JSONArray(str3).toString();
                            Intrinsics.checkNotNullExpressionValue(string2, "jsonArray.toString()");
                            string = string2;
                        } catch (JSONException unused2) {
                            this.diagnostics.addMalformedEvent(str3);
                            this.logger.error("Failed to parse events: " + str3 + ", dropping file: " + str);
                            this.remove(str);
                            string = str3;
                        }
                    }
                    CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(bufferedReader, th);
                        throw th2;
                    }
                }
            }
            mutex.unlock((Object) null);
            return string;
        } catch (Throwable th3) {
            mutex.unlock((Object) null);
            throw th3;
        }
    }

    public final void release(@NotNull String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.filePathSet.remove(filePath);
    }

    public final void cleanupMetadata() {
        this.kvs.deleteKey(this.fileIndexKey);
        this.kvs.deleteKey(this.storageVersionKey);
    }

    private final void finish(File file) {
        if (file == null) {
            return;
        }
        rename(file);
        incrementFileIndex();
        reset();
    }

    private final void rename(File file) {
        if (!file.exists() || FilesKt.getExtension(file).length() == 0) {
            return;
        }
        String nameWithoutExtension = FilesKt.getNameWithoutExtension(file);
        File file2 = new File(this.directory, nameWithoutExtension);
        if (file2.exists()) {
            this.logger.debug("File already exists: " + file2 + ", handle gracefully.");
            file.renameTo(new File(this.directory, nameWithoutExtension + CoreConstants.DASH_CHAR + System.currentTimeMillis() + CoreConstants.DASH_CHAR + new Random().nextInt(1000)));
            return;
        }
        file.renameTo(new File(this.directory, FilesKt.getNameWithoutExtension(file)));
    }

    private final File currentFile() {
        File file = (File) this.curFile.get(this.storageKey);
        if (file == null) {
            File[] fileArrListFiles = this.directory.listFiles(new FilenameFilter() { // from class: com.amplitude.core.utilities.EventsFileManager$$ExternalSyntheticLambda1
                @Override // java.io.FilenameFilter
                public final boolean accept(File file2, String str) {
                    return EventsFileManager.currentFile$lambda$11$lambda$10(this.f$0, file2, str);
                }
            });
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
            file = (File) ArraysKt.getOrNull(fileArrListFiles, 0);
        }
        long j = this.kvs.getLong(this.fileIndexKey, 0L);
        Map map = this.curFile;
        String str = this.storageKey;
        if (file == null) {
            file = new File(this.directory, this.storageKey + CoreConstants.DASH_CHAR + j + ".tmp");
        }
        map.put(str, file);
        Object obj = this.curFile.get(this.storageKey);
        Intrinsics.checkNotNull(obj);
        return (File) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean currentFile$lambda$11$lambda$10(EventsFileManager eventsFileManager, File file, String str) {
        Intrinsics.checkNotNullParameter(eventsFileManager, "$this_run");
        Intrinsics.checkNotNullExpressionValue(str, "name");
        return StringsKt.contains$default(str, eventsFileManager.storageKey, false, 2, (Object) null) && StringsKt.endsWith$default(str, ".tmp", false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSortKeyForFile(File file) {
        String strReplace$default = StringsKt.replace$default(FilesKt.getNameWithoutExtension(file), this.storageKey + CoreConstants.DASH_CHAR, "", false, 4, (Object) null);
        int iIndexOf$default = StringsKt.indexOf$default(strReplace$default, CoreConstants.DASH_CHAR, 0, false, 6, (Object) null);
        if (iIndexOf$default < 0) {
            return strReplace$default;
        }
        StringBuilder sb = new StringBuilder();
        String strSubstring = strReplace$default.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        sb.append(StringsKt.padStart(strSubstring, 10, '0'));
        String strSubstring2 = strReplace$default.substring(iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
        sb.append(strSubstring2);
        return sb.toString();
    }

    private final void writeToFile(byte[] content, File file, boolean append) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file, append);
            try {
                fileOutputStream.write(content);
                fileOutputStream.flush();
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (FileNotFoundException e) {
            this.diagnostics.addErrorLog("Error writing to file: " + e.getMessage());
            this.logger.error("File not found: " + file.getPath());
        } catch (IOException e2) {
            this.diagnostics.addErrorLog("Error writing to file: " + e2.getMessage());
            this.logger.error("Failed to write to file: " + file.getPath());
        } catch (SecurityException e3) {
            this.diagnostics.addErrorLog("Error writing to file: " + e3.getMessage());
            this.logger.error("Security exception when saving event: " + e3.getMessage());
        } catch (Exception e4) {
            this.diagnostics.addErrorLog("Error writing to file: " + e4.getMessage());
            this.logger.error("Failed to write to file: " + file.getPath());
        }
    }

    static /* synthetic */ void writeEventsToSplitFile$default(EventsFileManager eventsFileManager, List list, File file, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        eventsFileManager.writeEventsToSplitFile(list, file, z);
    }

    private final void writeEventsToSplitFile(List events, File file, boolean append) {
        try {
            String strJoinToString$default = CollectionsKt.joinToString$default(events, DELIMITER, (CharSequence) null, DELIMITER, 0, (CharSequence) null, new Function1() { // from class: com.amplitude.core.utilities.EventsFileManager$writeEventsToSplitFile$contents$1
                public final CharSequence invoke(JSONObject jSONObject) {
                    Intrinsics.checkNotNullParameter(jSONObject, "it");
                    String string = jSONObject.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "it.toString()");
                    return StringsKt.replace$default(string, EventsFileManager.DELIMITER, "", false, 4, (Object) null);
                }
            }, 26, (Object) null);
            file.createNewFile();
            byte[] bytes = strJoinToString$default.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            writeToFile(bytes, file, append);
            rename(file);
        } catch (IOException e) {
            this.diagnostics.addErrorLog("Failed to create or write to split file: " + e.getMessage());
            this.logger.error("Failed to create or write to split file: " + file.getPath());
        } catch (Exception e2) {
            this.diagnostics.addErrorLog("Failed to write to split file: " + e2.getMessage());
            this.logger.error("Failed to write to split file: " + file.getPath() + " for error: " + e2.getMessage());
        }
    }

    private final void reset() {
        this.curFile.remove(this.storageKey);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object handleV1Files(Continuation continuation) {
        C01151 c01151;
        Mutex mutex;
        if (continuation instanceof C01151) {
            c01151 = (C01151) continuation;
            int i = c01151.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01151.label = i - Integer.MIN_VALUE;
            } else {
                c01151 = new C01151(continuation);
            }
        } else {
            c01151 = new C01151(continuation);
        }
        Object obj = c01151.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01151.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            mutex = this.writeMutex;
            Intrinsics.checkNotNullExpressionValue(mutex, "writeMutex");
            c01151.L$0 = this;
            c01151.L$1 = mutex;
            c01151.label = 1;
            if (mutex.lock((Object) null, c01151) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Mutex mutex2 = (Mutex) c01151.L$1;
            EventsFileManager eventsFileManager = (EventsFileManager) c01151.L$0;
            ResultKt.throwOnFailure(obj);
            mutex = mutex2;
            this = eventsFileManager;
        }
        try {
            if (this.kvs.getLong(this.storageVersionKey, 1L) <= 1) {
                File[] fileArrListFiles = this.directory.listFiles(new FilenameFilter() { // from class: com.amplitude.core.utilities.EventsFileManager$$ExternalSyntheticLambda2
                    @Override // java.io.FilenameFilter
                    public final boolean accept(File file, String str) {
                        return EventsFileManager.handleV1Files$lambda$15$lambda$13(this.f$0, file, str);
                    }
                });
                if (fileArrListFiles == null) {
                    fileArrListFiles = new File[0];
                }
                for (File file : fileArrListFiles) {
                    Intrinsics.checkNotNullExpressionValue(file, "it");
                    String text$default = FilesKt.readText$default(file, (Charset) null, 1, (Object) null);
                    if (!StringsKt.endsWith$default(text$default, DELIMITER, false, 2, (Object) null)) {
                        String str = '[' + StringsKt.trimEnd(StringsKt.trimStart(text$default, new char[]{'[', CoreConstants.COMMA_CHAR}), new char[]{']', CoreConstants.COMMA_CHAR}) + ']';
                        try {
                            this.writeEventsToSplitFile(JSONUtilKt.toJSONObjectList(new JSONArray(str)), file, false);
                            if (Intrinsics.areEqual(FilesKt.getExtension(file), "tmp")) {
                                this.finish(file);
                            }
                        } catch (JSONException unused) {
                            this.logger.error("Failed to parse events: " + str + ", dropping file: " + file.getPath());
                            String path = file.getPath();
                            Intrinsics.checkNotNullExpressionValue(path, "it.path");
                            this.remove(path);
                        }
                    }
                }
                this.kvs.putLong(this.storageVersionKey, 2L);
            }
            Unit unit = Unit.INSTANCE;
            mutex.unlock((Object) null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutex.unlock((Object) null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean handleV1Files$lambda$15$lambda$13(EventsFileManager eventsFileManager, File file, String str) {
        Intrinsics.checkNotNullParameter(eventsFileManager, "this$0");
        Intrinsics.checkNotNullExpressionValue(str, "name");
        return StringsKt.contains$default(str, eventsFileManager.storageKey, false, 2, (Object) null) && !StringsKt.endsWith$default(str, ".properties", false, 2, (Object) null);
    }

    private final boolean guardDirectory() {
        try {
            FileUtilsKt.createDirectory(this.directory);
            return true;
        } catch (IOException e) {
            this.diagnostics.addErrorLog("Failed to create directory: " + e.getMessage());
            this.logger.error("Failed to create directory for events storage: " + this.directory.getPath());
            return false;
        }
    }
}
