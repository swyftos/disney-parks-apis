package com.segment.analytics.kotlin.core.utilities;

import com.rnmaps.maps.MapModule;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\u0018\u0000 +2\u00020\u0001:\u0001+B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\tJ\b\u0010\u0012\u001a\u00020\u0003H\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0018J\b\u0010\u0019\u001a\u00020\u0014H\u0002J\u000e\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0005J\b\u0010\u001c\u001a\u00020\u0014H\u0002J\u0011\u0010\u001d\u001a\u00020\u0014H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0003H\u0002J\u0019\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u0005H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010#J\u001f\u0010$\u001a\u00020\u00142\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00140&H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010'J\u0018\u0010(\u001a\u00020\u00142\u0006\u0010)\u001a\u00020*2\u0006\u0010 \u001a\u00020\u0003H\u0002R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006,"}, d2 = {"Lcom/segment/analytics/kotlin/core/utilities/EventsFileManager;", "", "directory", "Ljava/io/File;", "writeKey", "", "kvs", "Lcom/segment/analytics/kotlin/core/utilities/KVS;", "subject", "(Ljava/io/File;Ljava/lang/String;Lcom/segment/analytics/kotlin/core/utilities/KVS;Ljava/lang/String;)V", "curFile", "getDirectory", "()Ljava/io/File;", "fileIndexKey", "os", "Ljava/io/FileOutputStream;", "semaphore", "Lkotlinx/coroutines/sync/Semaphore;", "currentFile", "finish", "", "incrementFileIndex", "", "read", "", "registerShutdownHook", "remove", "filePath", "reset", "rollover", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "start", MapModule.SNAPSHOT_RESULT_FILE, "storeEvent", "event", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withLock", "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "writeToFile", "content", "", "Companion", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEventsFileManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventsFileManager.kt\ncom/segment/analytics/kotlin/core/utilities/EventsFileManager\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,195:1\n26#2:196\n11335#3:197\n11670#3,3:198\n*S KotlinDebug\n*F\n+ 1 EventsFileManager.kt\ncom/segment/analytics/kotlin/core/utilities/EventsFileManager\n*L\n103#1:196\n104#1:197\n104#1:198,3\n*E\n"})
public final class EventsFileManager {
    public static final int MAX_FILE_SIZE = 475000;
    private File curFile;
    private final File directory;
    private final String fileIndexKey;
    private final KVS kvs;
    private FileOutputStream os;
    private final Semaphore semaphore;
    private final String writeKey;

    /* JADX INFO: renamed from: com.segment.analytics.kotlin.core.utilities.EventsFileManager$withLock$1, reason: invalid class name and case insensitive filesystem */
    static final class C00681 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00681(Continuation continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EventsFileManager.this.withLock(null, this);
        }
    }

    public EventsFileManager(@NotNull File file, @NotNull String str, @NotNull KVS kvs, @Nullable String str2) throws IOException {
        StringBuilder sb;
        Intrinsics.checkNotNullParameter(file, "directory");
        Intrinsics.checkNotNullParameter(str, "writeKey");
        Intrinsics.checkNotNullParameter(kvs, "kvs");
        this.directory = file;
        this.writeKey = str;
        this.kvs = kvs;
        FileUtils.createDirectory(file);
        registerShutdownHook();
        if (str2 == null) {
            sb = new StringBuilder();
            sb.append("segment.events.file.index.");
            sb.append(str);
        } else {
            sb = new StringBuilder();
            sb.append("segment.events.file.index.");
            sb.append(str);
            sb.append('.');
            sb.append(str2);
        }
        this.fileIndexKey = sb.toString();
        this.semaphore = SemaphoreKt.Semaphore$default(1, 0, 2, (Object) null);
    }

    public /* synthetic */ EventsFileManager(File file, String str, KVS kvs, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, str, kvs, (i & 8) != 0 ? null : str2);
    }

    @NotNull
    public final File getDirectory() {
        return this.directory;
    }

    @Nullable
    public final Object storeEvent(@NotNull final String str, @NotNull Continuation<? super Unit> continuation) {
        Object objWithLock = withLock(new Function0() { // from class: com.segment.analytics.kotlin.core.utilities.EventsFileManager.storeEvent.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() throws IOException {
                m490invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m490invoke() throws IOException {
                boolean z;
                File fileCurrentFile = EventsFileManager.this.currentFile();
                boolean z2 = true;
                if (fileCurrentFile.exists()) {
                    z = false;
                } else {
                    fileCurrentFile.createNewFile();
                    EventsFileManager.this.start(fileCurrentFile);
                    z = true;
                }
                if (fileCurrentFile.length() > 475000) {
                    EventsFileManager.this.finish();
                    fileCurrentFile = EventsFileManager.this.currentFile();
                    fileCurrentFile.createNewFile();
                    EventsFileManager.this.start(fileCurrentFile);
                } else {
                    z2 = z;
                }
                String str2 = "";
                if (!z2) {
                    str2 = ",";
                }
                String str3 = str2 + str;
                EventsFileManager eventsFileManager = EventsFileManager.this;
                byte[] bytes = str3.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                eventsFileManager.writeToFile(bytes, fileCurrentFile);
            }
        }, continuation);
        return objWithLock == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithLock : Unit.INSTANCE;
    }

    private final boolean incrementFileIndex() {
        return this.kvs.putInt(this.fileIndexKey, this.kvs.getInt(this.fileIndexKey, 0) + 1);
    }

    @NotNull
    public final List<String> read() {
        File[] fileArrListFiles = this.directory.listFiles(new FilenameFilter() { // from class: com.segment.analytics.kotlin.core.utilities.EventsFileManager$$ExternalSyntheticLambda0
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return EventsFileManager.read$lambda$0(this.f$0, file, str);
            }
        });
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList(fileArrListFiles.length);
        for (File file : fileArrListFiles) {
            arrayList.add(file.getAbsolutePath());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean read$lambda$0(EventsFileManager eventsFileManager, File file, String str) {
        Intrinsics.checkNotNullParameter(eventsFileManager, "this$0");
        Intrinsics.checkNotNullExpressionValue(str, "name");
        return StringsKt.contains$default(str, eventsFileManager.writeKey, false, 2, (Object) null) && !StringsKt.endsWith$default(str, ".tmp", false, 2, (Object) null);
    }

    public final boolean remove(@NotNull String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return new File(filePath).delete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void start(File file) throws IOException {
        byte[] bytes = "{\"batch\":[".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        writeToFile(bytes, file);
    }

    @Nullable
    public final Object rollover(@NotNull Continuation<? super Unit> continuation) {
        Object objWithLock = withLock(new Function0() { // from class: com.segment.analytics.kotlin.core.utilities.EventsFileManager.rollover.2
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() throws IOException {
                m489invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m489invoke() throws IOException {
                EventsFileManager.this.finish();
            }
        }, continuation);
        return objWithLock == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithLock : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finish() throws IOException {
        File fileCurrentFile = currentFile();
        if (fileCurrentFile.exists()) {
            byte[] bytes = ("],\"sentAt\":\"" + SegmentInstant.INSTANCE.now() + "\",\"writeKey\":\"" + this.writeKey + "\"}").getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            writeToFile(bytes, fileCurrentFile);
            fileCurrentFile.renameTo(new File(this.directory, FilesKt.getNameWithoutExtension(fileCurrentFile)));
            FileOutputStream fileOutputStream = this.os;
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
            incrementFileIndex();
            reset();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File currentFile() {
        File file = this.curFile;
        if (file == null) {
            int i = this.kvs.getInt(this.fileIndexKey, 0);
            file = new File(this.directory, this.writeKey + '-' + i + ".tmp");
        }
        this.curFile = file;
        Intrinsics.checkNotNull(file);
        return file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void writeToFile(byte[] content, File file) throws IOException {
        FileOutputStream fileOutputStream = this.os;
        if (fileOutputStream == null) {
            fileOutputStream = new FileOutputStream(file, true);
        }
        this.os = fileOutputStream;
        fileOutputStream.write(content);
        fileOutputStream.flush();
    }

    private final void reset() {
        this.os = null;
        this.curFile = null;
    }

    private final void registerShutdownHook() {
        Runtime.getRuntime().addShutdownHook(new Thread() { // from class: com.segment.analytics.kotlin.core.utilities.EventsFileManager.registerShutdownHook.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() throws IOException {
                FileOutputStream fileOutputStream = EventsFileManager.this.os;
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object withLock(Function0 function0, Continuation continuation) {
        C00681 c00681;
        if (continuation instanceof C00681) {
            c00681 = (C00681) continuation;
            int i = c00681.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00681.label = i - Integer.MIN_VALUE;
            } else {
                c00681 = new C00681(continuation);
            }
        } else {
            c00681 = new C00681(continuation);
        }
        Object obj = c00681.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00681.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Semaphore semaphore = this.semaphore;
            c00681.L$0 = this;
            c00681.L$1 = function0;
            c00681.label = 1;
            if (semaphore.acquire(c00681) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function0 = (Function0) c00681.L$1;
            this = (EventsFileManager) c00681.L$0;
            ResultKt.throwOnFailure(obj);
        }
        function0.invoke();
        this.semaphore.release();
        return Unit.INSTANCE;
    }
}
