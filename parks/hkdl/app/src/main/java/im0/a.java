package im0;

import io.heap.core.common.proto.TrackProtos$Event;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016¨\u0006\u0019"}, d2 = {"Lim0/a;", "", "<init>", "()V", "Lkotlin/Function0;", "", "block", "d", "(Lkotlin/jvm/functions/Function0;)V", "Lim0/a$a;", "visibilityState", "e", "(Lim0/a$a;)V", "", "Lem0/b;", "b", "Ljava/util/Set;", "listeners", "c", "Lim0/a$a;", "currentAppVisibilityState", "Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/ReentrantLock;", "fairLock", "a", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a {
    public static final a a = new a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final Set<em0.b> listeners = new LinkedHashSet();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static EnumC0028a currentAppVisibilityState = EnumC0028a.VISIBILITY_STATE_UNKNOWN;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final ReentrantLock fairLock = new ReentrantLock(true);

    /* JADX INFO: renamed from: im0.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\n\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lim0/a$a;", "", "Lio/heap/core/common/proto/TrackProtos$Event$a;", "appVisibility", "<init>", "(Ljava/lang/String;ILio/heap/core/common/proto/TrackProtos$Event$a;)V", "Lio/heap/core/common/proto/TrackProtos$Event$a;", "getAppVisibility", "()Lio/heap/core/common/proto/TrackProtos$Event$a;", "VISIBILITY_STATE_UNKNOWN", "VISIBILITY_STATE_APP_FOREGROUND", "VISIBILITY_STATE_APP_BACKGROUND", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum EnumC0028a {
        VISIBILITY_STATE_UNKNOWN(TrackProtos$Event.a.APP_VISIBILITY_UNKNOWN_UNSPECIFIED),
        VISIBILITY_STATE_APP_FOREGROUND(TrackProtos$Event.a.APP_VISIBILITY_FOREGROUNDED),
        VISIBILITY_STATE_APP_BACKGROUND(TrackProtos$Event.a.APP_VISIBILITY_BACKGROUNDED);

        private final TrackProtos$Event.a appVisibility;

        EnumC0028a(TrackProtos$Event.a aVar) {
            this.appVisibility = aVar;
        }

        public final TrackProtos$Event.a getAppVisibility() {
            return this.appVisibility;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAppVisibilityManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppVisibilityManager.kt\nio/heap/core/api/visibility/AppVisibilityManager$publishAppVisibilityState$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,90:1\n1855#2,2:91\n*S KotlinDebug\n*F\n+ 1 AppVisibilityManager.kt\nio/heap/core/api/visibility/AppVisibilityManager$publishAppVisibilityState$1\n*L\n57#1:91,2\n*E\n"})
    static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ EnumC0028a a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(EnumC0028a enumC0028a) {
            super(0);
            this.a = enumC0028a;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.a != a.currentAppVisibilityState) {
                a.currentAppVisibilityState = this.a;
                if (!a.listeners.isEmpty()) {
                    lm0.b.b(lm0.b.a, "Publishing change in app visibility state: " + this.a, null, null, 6, null);
                }
                Iterator it = a.listeners.iterator();
                while (it.hasNext()) {
                    ((em0.b) it.next()).a(a.currentAppVisibilityState);
                }
            }
        }
    }

    private a() {
    }

    private final void d(Function0<Unit> block) {
        fairLock.lock();
        try {
            block.invoke();
        } finally {
            fairLock.unlock();
        }
    }

    public final void e(EnumC0028a visibilityState) {
        Intrinsics.checkNotNullParameter(visibilityState, "visibilityState");
        d(new b(visibilityState));
    }
}
