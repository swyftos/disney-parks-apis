package com.disney.id.android.tracker;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.logging.Logger;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jivesoftware.smackx.jingle_filetransfer.element.JingleFileTransferChild;

/* JADX INFO: compiled from: CircularEventTrackingQueue.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\b\u0000\u0018\u0000 22\u00020\u0001:\u00012B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\nJ\r\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\nR\"\u0010\u001a\u001a\u00020\u00198\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR \u0010!\u001a\b\u0012\u0004\u0012\u00020\u000f0 8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010*R\u0014\u0010,\u001a\u00020+8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\u000f0.8F¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00063"}, d2 = {"Lcom/disney/id/android/tracker/CircularEventTrackingQueue;", "", "Landroid/content/Context;", "context", "", "loggingFilePrefix", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "", "removeOldestRequest", "()V", "", "current", "nextSafePosition", "(I)I", "Lcom/disney/id/android/tracker/OneIDTrackerEvent;", "event", ProductAction.ACTION_ADD, "(Lcom/disney/id/android/tracker/OneIDTrackerEvent;)V", "peek", "()Lcom/disney/id/android/tracker/OneIDTrackerEvent;", JingleFileTransferChild.ELEM_SIZE, "()I", "loggingAttemptSuccessful", "loggingAttemptUnexpectedFailure", "Lcom/disney/id/android/logging/Logger;", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "Ljava/util/Queue;", "events", "Ljava/util/Queue;", "getEvents$OneID_release", "()Ljava/util/Queue;", "appContext", "Landroid/content/Context;", "Landroid/content/SharedPreferences;", "filePointerStorage", "Landroid/content/SharedPreferences;", "Ljava/lang/String;", "", "isQueueFull", "()Z", "", "getAllStoredRequests", "()Ljava/util/List;", "allStoredRequests", "Companion", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCircularEventTrackingQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CircularEventTrackingQueue.kt\ncom/disney/id/android/tracker/CircularEventTrackingQueue\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,158:1\n1#2:159\n*E\n"})
public final class CircularEventTrackingQueue {
    private static final String TAG = CircularEventTrackingQueue.class.getSimpleName();
    private final Context appContext;
    private final Queue<OneIDTrackerEvent> events;
    private final SharedPreferences filePointerStorage;

    @Inject
    public Logger logger;
    private final String loggingFilePrefix;

    public CircularEventTrackingQueue(Context context, String loggingFilePrefix) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(loggingFilePrefix, "loggingFilePrefix");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.appContext = applicationContext;
        if (!StringsKt.endsWith$default(loggingFilePrefix, "_", false, 2, (Object) null)) {
            loggingFilePrefix = loggingFilePrefix + "_";
        }
        this.loggingFilePrefix = loggingFilePrefix;
        OneIDDagger.getComponent().inject(this);
        LinkedList linkedList = new LinkedList();
        this.events = linkedList;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("filePointerStorage", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.filePointerStorage = sharedPreferences;
        linkedList.addAll(getAllStoredRequests());
        if (linkedList.isEmpty()) {
            sharedPreferences.edit().putInt("oldestFile", 0).putInt("currentFile", 0).apply();
        }
    }

    public final Logger getLogger$OneID_release() {
        Logger logger = this.logger;
        if (logger != null) {
            return logger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logger");
        return null;
    }

    private final boolean isQueueFull() {
        return this.events.size() == 256;
    }

    public final void add(OneIDTrackerEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (isQueueFull()) {
            removeOldestRequest();
        }
        int i = this.filePointerStorage.getInt("currentFile", 0);
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(this.appContext.openFileOutput(this.loggingFilePrefix + i, 0));
            try {
                objectOutputStream.writeObject(event);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(objectOutputStream, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(objectOutputStream, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            Logger logger$OneID_release = getLogger$OneID_release();
            String TAG2 = TAG;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            logger$OneID_release.e(TAG2, "Error writing event file", e);
        }
        SharedPreferences.Editor editorEdit = this.filePointerStorage.edit();
        editorEdit.putInt("currentFile", nextSafePosition(i));
        editorEdit.apply();
        this.events.add(event);
    }

    public final OneIDTrackerEvent peek() {
        return this.events.peek();
    }

    public final int size() {
        return this.events.size();
    }

    public final void loggingAttemptSuccessful() {
        removeOldestRequest();
    }

    public final void loggingAttemptUnexpectedFailure() {
        removeOldestRequest();
    }

    private final void removeOldestRequest() {
        this.events.remove();
        int i = this.filePointerStorage.getInt("oldestFile", 0);
        this.appContext.deleteFile(this.loggingFilePrefix + i);
        SharedPreferences.Editor editorEdit = this.filePointerStorage.edit();
        editorEdit.putInt("oldestFile", nextSafePosition(i));
        editorEdit.apply();
    }

    private final int nextSafePosition(int current) {
        return (current + 1) % 256;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0071 A[SYNTHETIC] */
    public final List<OneIDTrackerEvent> getAllStoredRequests() {
        OneIDTrackerEvent oneIDTrackerEvent;
        int i = this.filePointerStorage.getInt("oldestFile", 0);
        int i2 = this.filePointerStorage.getInt("currentFile", 0);
        ArrayList arrayList = new ArrayList(Math.abs(i2 - i));
        int iNextSafePosition = i;
        while (iNextSafePosition != i2) {
            OneIDTrackerEvent oneIDTrackerEvent2 = null;
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(this.appContext.openFileInput(this.loggingFilePrefix + iNextSafePosition));
                try {
                    oneIDTrackerEvent = (OneIDTrackerEvent) objectInputStream.readObject();
                    try {
                        Unit unit = Unit.INSTANCE;
                        try {
                            CloseableKt.closeFinally(objectInputStream, null);
                        } catch (Exception unused) {
                            oneIDTrackerEvent2 = oneIDTrackerEvent;
                            Logger logger$OneID_release = getLogger$OneID_release();
                            String TAG2 = TAG;
                            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                            Logger.DefaultImpls.w$default(logger$OneID_release, TAG2, "Error reading event object", null, 4, null);
                            oneIDTrackerEvent = oneIDTrackerEvent2;
                            if (oneIDTrackerEvent != null) {
                                arrayList.add(oneIDTrackerEvent);
                            }
                            iNextSafePosition = nextSafePosition(iNextSafePosition);
                        }
                        if (oneIDTrackerEvent != null) {
                            arrayList.add(oneIDTrackerEvent);
                        }
                        iNextSafePosition = nextSafePosition(iNextSafePosition);
                    } catch (Throwable th) {
                        th = th;
                        Throwable th2 = th;
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally(objectInputStream, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    oneIDTrackerEvent = null;
                }
            } catch (Exception unused2) {
            }
        }
        return arrayList;
    }
}
