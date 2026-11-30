package zl0;

import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vl0.ActivityInfo;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lzl0/b;", Utils.Str.EMPTY_STRING, "<init>", "()V", "Lvl0/a;", "activity", Utils.Str.EMPTY_STRING, "a", "(Lvl0/a;)V", Utils.Str.EMPTY_STRING, "Lzl0/b$a;", "b", "Ljava/util/Set;", "listeners", "c", "Lvl0/a;", "currentActivity", "core_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
@SourceDebugExtension({"SMAP\nCurrentActivityTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CurrentActivityTracker.kt\nio/heap/core/api/visibility/CurrentActivityTracker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,44:1\n1855#2,2:45\n*S KotlinDebug\n*F\n+ 1 CurrentActivityTracker.kt\nio/heap/core/api/visibility/CurrentActivityTracker\n*L\n24#1:45,2\n*E\n"})
public final class b {

    @NotNull
    public static final b a = new b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final Set<a> listeners = new LinkedHashSet();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private static ActivityInfo currentActivity;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lzl0/b$a;", Utils.Str.EMPTY_STRING, "Lvl0/a;", "activity", Utils.Str.EMPTY_STRING, "a", "(Lvl0/a;)V", "core_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public interface a {
        void a(@NotNull ActivityInfo activity);
    }

    private b() {
    }

    public final void a(@NotNull ActivityInfo activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Set<a> set = listeners;
        synchronized (set) {
            try {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).a(activity);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        currentActivity = activity;
    }
}
