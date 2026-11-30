package androidx.compose.ui.platform;

import android.view.View;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Landroidx/compose/ui/platform/h2;", "Ls2/a;", "Landroid/view/View;", "view", "", "minFlingVelocity", "<init>", "(Landroid/view/View;F)V", "", "a", "()V", "Lh2/e;", "available", "Ls2/e;", "source", "P1", "(JI)J", "consumed", "g0", "(JJI)J", "Lx3/y;", "E0", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "M", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/view/View;", "b", "F", "Landroidx/core/view/z;", "c", "Landroidx/core/view/z;", "nestedScrollChildHelper", "", "d", "[I", "consumedScrollCache", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNestedScrollInteropConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NestedScrollInteropConnection.android.kt\nandroidx/compose/ui/platform/NestedScrollInteropConnection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,365:1\n1#2:366\n65#3:367\n69#3:370\n65#3:373\n69#3:376\n65#3:379\n69#3:382\n60#4:368\n70#4:371\n60#4:374\n70#4:377\n60#4:380\n70#4:383\n22#5:369\n22#5:372\n22#5:375\n22#5:378\n22#5:381\n22#5:384\n*S KotlinDebug\n*F\n+ 1 NestedScrollInteropConnection.android.kt\nandroidx/compose/ui/platform/NestedScrollInteropConnection\n*L\n71#1:367\n72#1:370\n94#1:373\n95#1:376\n96#1:379\n97#1:382\n71#1:368\n72#1:371\n94#1:374\n95#1:377\n96#1:380\n97#1:383\n71#1:369\n72#1:372\n94#1:375\n95#1:378\n96#1:381\n97#1:384\n*E\n"})
public final class h2 implements s2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final View view;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float minFlingVelocity;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final androidx.core.view.z nestedScrollChildHelper;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final int[] consumedScrollCache;

    public h2(@NotNull View view, float f6) {
        this.view = view;
        this.minFlingVelocity = f6;
        androidx.core.view.z zVar = new androidx.core.view.z(view);
        zVar.n(true);
        this.nestedScrollChildHelper = zVar;
        this.consumedScrollCache = new int[2];
        androidx.core.view.r0.z0(view, true);
    }

    private final void a() {
        if (this.nestedScrollChildHelper.l(0)) {
            this.nestedScrollChildHelper.s(0);
        }
        if (this.nestedScrollChildHelper.l(1)) {
            this.nestedScrollChildHelper.s(1);
        }
    }

    @Override // s2.a
    @Nullable
    public Object E0(long j6, @NotNull Continuation<? super x3.y> continuation) {
        if (!this.nestedScrollChildHelper.b(i2.l(x3.y.h(j6)), i2.l(x3.y.i(j6))) && !this.nestedScrollChildHelper.a(i2.l(x3.y.h(j6)), i2.l(x3.y.i(j6)), true)) {
            j6 = x3.y.INSTANCE.a();
        }
        return x3.y.b(j6);
    }

    @Override // s2.a
    @Nullable
    public Object M(long j6, long j7, @NotNull Continuation<? super x3.y> continuation) {
        a();
        return x3.y.b(x3.y.INSTANCE.a());
    }

    @Override // s2.a
    public long P1(long available, int source) {
        if (!this.nestedScrollChildHelper.q(i2.g(available), i2.k(source))) {
            return h2.e.INSTANCE.c();
        }
        ArraysKt.fill$default(this.consumedScrollCache, 0, 0, 0, 6, (Object) null);
        this.nestedScrollChildHelper.d(i2.f(Float.intBitsToFloat((int) (available >> 32))), i2.f(Float.intBitsToFloat((int) (4294967295L & available))), this.consumedScrollCache, null, i2.k(source));
        return i2.j(this.consumedScrollCache, available);
    }

    @Override // s2.a
    public long g0(long consumed, long available, int source) {
        if (!this.nestedScrollChildHelper.q(i2.g(available), i2.k(source))) {
            return h2.e.INSTANCE.c();
        }
        ArraysKt.fill$default(this.consumedScrollCache, 0, 0, 0, 6, (Object) null);
        this.nestedScrollChildHelper.e(i2.f(Float.intBitsToFloat((int) (consumed >> 32))), i2.f(Float.intBitsToFloat((int) (consumed & 4294967295L))), i2.f(Float.intBitsToFloat((int) (available >> 32))), i2.f(Float.intBitsToFloat((int) (available & 4294967295L))), null, i2.k(source), this.consumedScrollCache);
        return i2.j(this.consumedScrollCache, available);
    }
}
