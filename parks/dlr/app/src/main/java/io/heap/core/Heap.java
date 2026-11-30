package io.heap.core;

import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import dm0.a;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vl0.c;
import wl0.NodeInfo;
import xl0.SourceInfo;
import yl0.b;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\b\u0010\u0006J\u0011\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u0011\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\n\u0010\u0006J\u0011\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0006J[\u0010\u0018\u001a\u00020\u00172\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0018\u0010\u0019JW\u0010\u001a\u001a\u00020\u00172\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0002¢\u0006\u0004\b\u001a\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001fR\u0014\u0010\"\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010%R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lio/heap/core/Heap;", Utils.Str.EMPTY_STRING, "<init>", "()V", Utils.Str.EMPTY_STRING, "getEnvironmentId", "()Ljava/lang/String;", "a", "getUserId", "c", "getSessionId", "b", Utils.Str.EMPTY_STRING, "Lwl0/a;", "invisibleToVisibleComponents", "visibleToInvisibleComponents", "Ljava/util/Date;", "timestamp", "Lxl0/b;", "sourceInfo", "Lxl0/a;", "pageview", "activeContexts", Utils.Str.EMPTY_STRING, "trackComponentTransition", "(Ljava/util/List;Ljava/util/List;Ljava/util/Date;Lxl0/b;Lxl0/a;Ljava/util/List;)V", "d", "Lyl0/b;", "Lyl0/b;", "sourceHolder", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "hasInitializedHeapApi", "Ljava/lang/Object;", "heapApiInitializationLock", "Ldm0/a;", "e", "Ldm0/a;", "asyncTransformPipeline", "f", "syncTransformPipeline", "Lyl0/a;", "g", "Lyl0/a;", "contentsquareExternalIntegrationProvider", "core_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class Heap {

    @NotNull
    public static final Heap a = new Heap();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final b sourceHolder = new b();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final AtomicBoolean hasInitializedHeapApi = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private static final Object heapApiInitializationLock = new Object();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private static final a asyncTransformPipeline = new a();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private static final a syncTransformPipeline = new a();

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private static final yl0.a contentsquareExternalIntegrationProvider = new yl0.a();

    private Heap() {
    }

    private final String a() {
        am0.b.a.getClass();
        if (am0.a.a.c()) {
            return null;
        }
        if (hasInitializedHeapApi.get()) {
            Intrinsics.throwUninitializedPropertyAccessException("heapApi");
            throw null;
        }
        cm0.b.b(cm0.b.a, "Heap.startRecording was never called. Ignoring call to Heap.getEnvId. Returning null.", null, null, 6, null);
        return null;
    }

    private final String b() {
        am0.b.a.getClass();
        if (am0.a.a.c()) {
            return null;
        }
        if (hasInitializedHeapApi.get()) {
            Intrinsics.throwUninitializedPropertyAccessException("heapApi");
            return c.a.a(null, null, 1, null);
        }
        cm0.b.b(cm0.b.a, "Heap.startRecording was never called. Ignoring call to Heap.getSessionId. Returning null.", null, null, 6, null);
        return null;
    }

    private final String c() {
        am0.b.a.getClass();
        if (am0.a.a.c()) {
            return null;
        }
        if (hasInitializedHeapApi.get()) {
            Intrinsics.throwUninitializedPropertyAccessException("heapApi");
            throw null;
        }
        cm0.b.b(cm0.b.a, "Heap.startRecording was never called. Ignoring call to Heap.getUserId. Returning null.", null, null, 6, null);
        return null;
    }

    private final void d(List<NodeInfo> invisibleToVisibleComponents, List<NodeInfo> visibleToInvisibleComponents, Date timestamp, SourceInfo sourceInfo, xl0.a pageview, List<NodeInfo> activeContexts) {
        am0.b.a.getClass();
        if (am0.a.a.c()) {
            return;
        }
        if (hasInitializedHeapApi.get()) {
            Intrinsics.throwUninitializedPropertyAccessException("heapApi");
            throw null;
        }
        cm0.b.b(cm0.b.a, "Heap.startRecording was never called. Ignoring call to Heap.trackComponentTransition.", null, null, 6, null);
    }

    @JvmStatic
    @Nullable
    public static final String getEnvironmentId() {
        try {
            return a.a();
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable th) {
            am0.a.a.b(th);
            return null;
        }
    }

    @JvmStatic
    @Nullable
    public static final String getSessionId() {
        try {
            return a.b();
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable th) {
            am0.a.a.b(th);
            return null;
        }
    }

    @JvmStatic
    @Nullable
    public static final String getUserId() {
        try {
            return a.c();
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable th) {
            am0.a.a.b(th);
            return null;
        }
    }

    @JvmStatic
    @JvmOverloads
    public static final void trackComponentTransition(@NotNull List<NodeInfo> invisibleToVisibleComponents, @NotNull List<NodeInfo> visibleToInvisibleComponents, @NotNull Date timestamp, @Nullable SourceInfo sourceInfo, @Nullable xl0.a pageview, @Nullable List<NodeInfo> activeContexts) {
        Intrinsics.checkNotNullParameter(invisibleToVisibleComponents, "invisibleToVisibleComponents");
        Intrinsics.checkNotNullParameter(visibleToInvisibleComponents, "visibleToInvisibleComponents");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        try {
            a.d(invisibleToVisibleComponents, visibleToInvisibleComponents, timestamp, sourceInfo, pageview, activeContexts);
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable th) {
            am0.a.a.b(th);
        }
    }

    public static /* synthetic */ void trackComponentTransition$default(List list, List list2, Date date, SourceInfo sourceInfo, xl0.a aVar, List list3, int i, Object obj) {
        if ((i & 4) != 0) {
            date = new Date();
        }
        Date date2 = date;
        if ((i & 32) != 0) {
            list3 = null;
        }
        trackComponentTransition(list, list2, date2, sourceInfo, aVar, list3);
    }
}
