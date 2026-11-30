package androidx.p000work;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.lifecycle.m0;
import com.baidu.mapsdkplatform.comapi.d;
import com.google.common.util.concurrent.p;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ln0.o0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001f\u001dB\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\tH&¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00110\tH&¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0018H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0!2\u0006\u0010\u001c\u001a\u00020\u001bH&¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0%2\u0006\u0010\u001c\u001a\u00020\u001bH&¢\u0006\u0004\b&\u0010'J#\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\t0%2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b(\u0010)¨\u0006*"}, d2 = {"Landroidx/work/t0;", "", "<init>", "()V", "Landroidx/work/u0;", "request", "Landroidx/work/e0;", "c", "(Landroidx/work/u0;)Landroidx/work/e0;", "", "requests", d.a, "(Ljava/util/List;)Landroidx/work/e0;", "", "uniqueWorkName", "Landroidx/work/m;", "existingWorkPolicy", "Landroidx/work/d0;", "f", "(Ljava/lang/String;Landroidx/work/m;Landroidx/work/d0;)Landroidx/work/e0;", "g", "(Ljava/lang/String;Landroidx/work/m;Ljava/util/List;)Landroidx/work/e0;", "Landroidx/work/l;", "existingPeriodicWorkPolicy", "Landroidx/work/k0;", "e", "(Ljava/lang/String;Landroidx/work/l;Landroidx/work/k0;)Landroidx/work/e0;", "Ljava/util/UUID;", "id", "b", "(Ljava/util/UUID;)Landroidx/work/e0;", "a", "(Ljava/lang/String;)Landroidx/work/e0;", "Landroidx/lifecycle/m0;", "Landroidx/work/s0;", "j", "(Ljava/util/UUID;)Landroidx/lifecycle/m0;", "Lcom/google/common/util/concurrent/p;", "i", "(Ljava/util/UUID;)Lcom/google/common/util/concurrent/p;", "k", "(Ljava/lang/String;)Lcom/google/common/util/concurrent/p;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SuppressLint({"AddedAbstractMethod"})
public abstract class t0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: androidx.work.t0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/work/t0$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/work/t0;", "a", "(Landroid/content/Context;)Landroidx/work/t0;", "Landroidx/work/c;", "configuration", "", "b", "(Landroid/content/Context;Landroidx/work/c;)V", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public t0 a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            o0 o0VarR = o0.r(context);
            Intrinsics.checkNotNullExpressionValue(o0VarR, "getInstance(context)");
            return o0VarR;
        }

        @JvmStatic
        public void b(Context context, c configuration) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            o0.l(context, configuration);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/work/t0$b;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_APPLIED", "APPLIED_IMMEDIATELY", "APPLIED_FOR_NEXT_RUN", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum b {
        NOT_APPLIED,
        APPLIED_IMMEDIATELY,
        APPLIED_FOR_NEXT_RUN
    }

    @JvmStatic
    public static t0 h(Context context) {
        return INSTANCE.a(context);
    }

    @JvmStatic
    public static void l(Context context, c cVar) {
        INSTANCE.b(context, cVar);
    }

    public abstract e0 a(String uniqueWorkName);

    public abstract e0 b(UUID id);

    public final e0 c(u0 request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return d(CollectionsKt.listOf(request));
    }

    public abstract e0 d(List<? extends u0> requests);

    public abstract e0 e(String uniqueWorkName, l existingPeriodicWorkPolicy, k0 request);

    public e0 f(String uniqueWorkName, m existingWorkPolicy, d0 request) {
        Intrinsics.checkNotNullParameter(uniqueWorkName, "uniqueWorkName");
        Intrinsics.checkNotNullParameter(existingWorkPolicy, "existingWorkPolicy");
        Intrinsics.checkNotNullParameter(request, "request");
        return g(uniqueWorkName, existingWorkPolicy, CollectionsKt.listOf(request));
    }

    public abstract e0 g(String uniqueWorkName, m existingWorkPolicy, List<d0> requests);

    public abstract p<s0> i(UUID id);

    public abstract m0<s0> j(UUID id);

    public abstract p<List<s0>> k(String uniqueWorkName);
}
