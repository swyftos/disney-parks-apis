package androidx.p000work;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.view.m0;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.google.common.util.concurrent.p;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import po0.o0;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u0000 \u000f2\u00020\u0001:\u0002\u000f\u0011B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\u000e2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\r0\tH&¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\r0\tH&¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u001dH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H&¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u0013H&¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b'\u0010&J\u001f\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0(2\u0006\u0010!\u001a\u00020 H&¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0,2\u0006\u0010!\u001a\u00020 H&¢\u0006\u0004\b-\u0010.J#\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\t0,2\u0006\u0010$\u001a\u00020\u0013H&¢\u0006\u0004\b/\u00100J#\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\t0(2\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b1\u00102J#\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\t0,2\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b3\u00100¨\u00064"}, d2 = {"Landroidx/work/t0;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Landroidx/work/u0;", "request", "Landroidx/work/e0;", "f", "(Landroidx/work/u0;)Landroidx/work/e0;", ResidentOffersDataFactory.EMPTY_STRING, "requests", "g", "(Ljava/util/List;)Landroidx/work/e0;", "Landroidx/work/d0;", "Landroidx/work/r0;", "a", "(Landroidx/work/d0;)Landroidx/work/r0;", "b", "(Ljava/util/List;)Landroidx/work/r0;", ResidentOffersDataFactory.EMPTY_STRING, "uniqueWorkName", "Landroidx/work/m;", "existingWorkPolicy", "i", "(Ljava/lang/String;Landroidx/work/m;Landroidx/work/d0;)Landroidx/work/e0;", "j", "(Ljava/lang/String;Landroidx/work/m;Ljava/util/List;)Landroidx/work/e0;", "Landroidx/work/l;", "existingPeriodicWorkPolicy", "Landroidx/work/k0;", "h", "(Ljava/lang/String;Landroidx/work/l;Landroidx/work/k0;)Landroidx/work/e0;", "Ljava/util/UUID;", "id", "e", "(Ljava/util/UUID;)Landroidx/work/e0;", "tag", "c", "(Ljava/lang/String;)Landroidx/work/e0;", "d", "Landroidx/lifecycle/m0;", "Landroidx/work/s0;", "m", "(Ljava/util/UUID;)Landroidx/lifecycle/m0;", "Lcom/google/common/util/concurrent/p;", "l", "(Ljava/util/UUID;)Lcom/google/common/util/concurrent/p;", "n", "(Ljava/lang/String;)Lcom/google/common/util/concurrent/p;", "p", "(Ljava/lang/String;)Landroidx/lifecycle/m0;", "o", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SuppressLint({"AddedAbstractMethod"})
public abstract class t0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: androidx.work.t0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/work/t0$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/work/t0;", "a", "(Landroid/content/Context;)Landroidx/work/t0;", "Landroidx/work/c;", "configuration", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Landroid/content/Context;Landroidx/work/c;)V", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public t0 a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            o0 o0VarW = o0.w(context);
            Intrinsics.checkNotNullExpressionValue(o0VarW, "getInstance(context)");
            return o0VarW;
        }

        @JvmStatic
        public void b(@NotNull Context context, @NotNull c configuration) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            o0.q(context, configuration);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/work/t0$b;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "(Ljava/lang/String;I)V", "NOT_APPLIED", "APPLIED_IMMEDIATELY", "APPLIED_FOR_NEXT_RUN", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum b {
        NOT_APPLIED,
        APPLIED_IMMEDIATELY,
        APPLIED_FOR_NEXT_RUN
    }

    @JvmStatic
    @NotNull
    public static t0 k(@NotNull Context context) {
        return INSTANCE.a(context);
    }

    @JvmStatic
    public static void q(@NotNull Context context, @NotNull c cVar) {
        INSTANCE.b(context, cVar);
    }

    @NotNull
    public final r0 a(@NotNull d0 request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return b(CollectionsKt.listOf(request));
    }

    @NotNull
    public abstract r0 b(@NotNull List<d0> requests);

    @NotNull
    public abstract e0 c(@NotNull String tag);

    @NotNull
    public abstract e0 d(@NotNull String uniqueWorkName);

    @NotNull
    public abstract e0 e(@NotNull UUID id);

    @NotNull
    public final e0 f(@NotNull u0 request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return g(CollectionsKt.listOf(request));
    }

    @NotNull
    public abstract e0 g(@NotNull List<? extends u0> requests);

    @NotNull
    public abstract e0 h(@NotNull String uniqueWorkName, @NotNull l existingPeriodicWorkPolicy, @NotNull k0 request);

    @NotNull
    public e0 i(@NotNull String uniqueWorkName, @NotNull m existingWorkPolicy, @NotNull d0 request) {
        Intrinsics.checkNotNullParameter(uniqueWorkName, "uniqueWorkName");
        Intrinsics.checkNotNullParameter(existingWorkPolicy, "existingWorkPolicy");
        Intrinsics.checkNotNullParameter(request, "request");
        return j(uniqueWorkName, existingWorkPolicy, CollectionsKt.listOf(request));
    }

    @NotNull
    public abstract e0 j(@NotNull String uniqueWorkName, @NotNull m existingWorkPolicy, @NotNull List<d0> requests);

    @NotNull
    public abstract p<s0> l(@NotNull UUID id);

    @NotNull
    public abstract m0<s0> m(@NotNull UUID id);

    @NotNull
    public abstract p<List<s0>> n(@NotNull String tag);

    @NotNull
    public abstract p<List<s0>> o(@NotNull String uniqueWorkName);

    @NotNull
    public abstract m0<List<s0>> p(@NotNull String uniqueWorkName);
}
