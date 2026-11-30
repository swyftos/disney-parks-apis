package f3;

import android.graphics.Point;
import android.view.ScrollCaptureTarget;
import android.view.View;
import androidx.compose.ui.graphics.p1;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import p002g3.y;
import p008n1.b2;
import p008n1.q4;
import x2.s;
import x3.n;
import x3.q;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0003R+\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lf3/h;", "Lf3/b$a;", "<init>", "()V", "Landroid/view/View;", "view", "Lg3/y;", "semanticsOwner", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Ljava/util/function/Consumer;", "Landroid/view/ScrollCaptureTarget;", "targets", "", "d", "(Landroid/view/View;Lg3/y;Lkotlin/coroutines/CoroutineContext;Ljava/util/function/Consumer;)V", "b", "a", "", "<set-?>", "Ln1/b2;", "c", "()Z", "e", "(Z)V", "scrollCaptureInProgress", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScrollCapture.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScrollCapture.android.kt\nandroidx/compose/ui/scrollcapture/ScrollCapture\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,232:1\n85#2:233\n117#2,2:234\n1107#3:236\n1085#3,2:237\n563#4:239\n516#4:240\n44#4:241\n472#4:242\n1#5:243\n*S KotlinDebug\n*F\n+ 1 ScrollCapture.android.kt\nandroidx/compose/ui/scrollcapture/ScrollCapture\n*L\n50#1:233\n50#1:234,2\n76#1:236\n76#1:237,2\n85#1:239\n85#1:240\n85#1:241\n85#1:242\n*E\n"})
public final class h implements f3.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 scrollCaptureInProgress = q4.d(Boolean.FALSE, null, 2, null);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class a extends AdaptedFunctionReference implements Function1<ScrollCaptureCandidate, Unit> {
        a(Object obj) {
            super(1, obj, p1.c.class, "add", "add(Ljava/lang/Object;)Z", 8);
        }

        public final void a(ScrollCaptureCandidate scrollCaptureCandidate) {
            ((p1.c) ((AdaptedFunctionReference) this).receiver).d(scrollCaptureCandidate);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((ScrollCaptureCandidate) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lf3/i;", "it", "", "a", "(Lf3/i;)Ljava/lang/Comparable;"}, k = 3, mv = {2, 0, 0})
    static final class b extends Lambda implements Function1<ScrollCaptureCandidate, Comparable<?>> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final b f11416l = new b();

        b() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Comparable<?> invoke(ScrollCaptureCandidate scrollCaptureCandidate) {
            return Integer.valueOf(scrollCaptureCandidate.getDepth());
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lf3/i;", "it", "", "a", "(Lf3/i;)Ljava/lang/Comparable;"}, k = 3, mv = {2, 0, 0})
    static final class c extends Lambda implements Function1<ScrollCaptureCandidate, Comparable<?>> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final c f11417l = new c();

        c() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Comparable<?> invoke(ScrollCaptureCandidate scrollCaptureCandidate) {
            return Integer.valueOf(scrollCaptureCandidate.getViewportBoundsInWindow().f());
        }
    }

    private final void e(boolean z5) {
        this.scrollCaptureInProgress.setValue(Boolean.valueOf(z5));
    }

    @Override // f3.b.a
    public void a() {
        e(false);
    }

    @Override // f3.b.a
    public void b() {
        e(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean c() {
        return ((Boolean) this.scrollCaptureInProgress.getValue()).booleanValue();
    }

    public final void d(@NotNull View view, @NotNull y semanticsOwner, @NotNull CoroutineContext coroutineContext, @NotNull Consumer<ScrollCaptureTarget> targets) {
        p1.c cVar = new p1.c(new ScrollCaptureCandidate[16], 0);
        j.e(semanticsOwner.d(), 0, new a(cVar), 2, null);
        cVar.A(ComparisonsKt.compareBy(new Function1[]{b.f11416l, c.f11417l}));
        ScrollCaptureCandidate scrollCaptureCandidate = (ScrollCaptureCandidate) (cVar.getSize() != 0 ? cVar.content[cVar.getSize() - 1] : null);
        if (scrollCaptureCandidate == null) {
            return;
        }
        f3.b bVar = new f3.b(scrollCaptureCandidate.getNode(), scrollCaptureCandidate.getViewportBoundsInWindow(), q0.a(coroutineContext), this, view);
        h2.g gVarB = s.b(scrollCaptureCandidate.getCoordinates());
        long j6 = scrollCaptureCandidate.getViewportBoundsInWindow().j();
        ScrollCaptureTarget scrollCaptureTargetA = g.a(view, p1.b(q.b(gVarB)), new Point(n.i(j6), n.j(j6)), bVar);
        scrollCaptureTargetA.setScrollBounds(p1.b(scrollCaptureCandidate.getViewportBoundsInWindow()));
        targets.accept(scrollCaptureTargetA);
    }
}
