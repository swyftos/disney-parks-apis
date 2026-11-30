package com.disney.wdpro.ma.jetpack.compose.composable.ma_switch;

import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.c0;
import x2.e0;
import x2.n;
import x2.o;
import x2.x;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000e\u001a\u00020\u000b*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/composable/ma_switch/MinimumTouchTargetModifier;", "Lx2/x;", "Lx3/k;", "size", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "Lx2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "equals", "(Ljava/lang/Object;)Z", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", "()I", "J", "getSize-MYxV2XQ", "()J", "ma-jetpack-compose_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class MinimumTouchTargetModifier implements x {
    private final long size;

    public /* synthetic */ MinimumTouchTargetModifier(long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit measure_3p2s80s$lambda$0(int i, v vVar, int i2, v.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "$this$layout");
        v.a.K(aVar, vVar, MathKt.roundToInt((i - vVar.S0()) / 2.0f), MathKt.roundToInt((i2 - vVar.L0()) / 2.0f), 0.0f, 4, (Object) null);
        return Unit.INSTANCE;
    }

    public /* bridge */ boolean all(@NotNull Function1<? super androidx.compose.ui.e.b, Boolean> function1) {
        return super/*androidx.compose.ui.e.b*/.all(function1);
    }

    public /* bridge */ boolean any(@NotNull Function1<? super androidx.compose.ui.e.b, Boolean> function1) {
        return super/*androidx.compose.ui.e.b*/.any(function1);
    }

    public boolean equals(@Nullable Object other) {
        MinimumTouchTargetModifier minimumTouchTargetModifier = other instanceof MinimumTouchTargetModifier ? (MinimumTouchTargetModifier) other : null;
        if (minimumTouchTargetModifier == null) {
            return false;
        }
        return x3.k.h(this.size, minimumTouchTargetModifier.size);
    }

    public /* bridge */ <R> R foldIn(R r, @NotNull Function2<? super R, ? super androidx.compose.ui.e.b, ? extends R> function2) {
        return (R) super/*androidx.compose.ui.e.b*/.foldIn(r, function2);
    }

    public /* bridge */ <R> R foldOut(R r, @NotNull Function2<? super androidx.compose.ui.e.b, ? super R, ? extends R> function2) {
        return (R) super/*androidx.compose.ui.e.b*/.foldOut(r, function2);
    }

    /* JADX INFO: renamed from: getSize-MYxV2XQ, reason: not valid java name and from getter */
    public final long getSize() {
        return this.size;
    }

    public int hashCode() {
        return x3.k.k(this.size);
    }

    public /* bridge */ int maxIntrinsicHeight(@NotNull o oVar, @NotNull n nVar, int i) {
        return super.maxIntrinsicHeight(oVar, nVar, i);
    }

    public /* bridge */ int maxIntrinsicWidth(@NotNull o oVar, @NotNull n nVar, int i) {
        return super.maxIntrinsicWidth(oVar, nVar, i);
    }

    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public e0 m262measure3p2s80s(@NotNull m mVar, @NotNull c0 c0Var, long j) {
        Intrinsics.checkNotNullParameter(mVar, "$this$measure");
        Intrinsics.checkNotNullParameter(c0Var, "measurable");
        final v vVarU0 = c0Var.u0(j);
        final int iMax = Math.max(vVarU0.S0(), mVar.r1(x3.k.j(this.size)));
        final int iMax2 = Math.max(vVarU0.L0(), mVar.r1(x3.k.i(this.size)));
        return m.s1(mVar, iMax, iMax2, (Map) null, new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.k
            public final Object invoke(Object obj) {
                return MinimumTouchTargetModifier.measure_3p2s80s$lambda$0(iMax, vVarU0, iMax2, (v.a) obj);
            }
        }, 4, (Object) null);
    }

    public /* bridge */ int minIntrinsicHeight(@NotNull o oVar, @NotNull n nVar, int i) {
        return super.minIntrinsicHeight(oVar, nVar, i);
    }

    public /* bridge */ int minIntrinsicWidth(@NotNull o oVar, @NotNull n nVar, int i) {
        return super.minIntrinsicWidth(oVar, nVar, i);
    }

    @NotNull
    public /* bridge */ androidx.compose.ui.e then(@NotNull androidx.compose.ui.e eVar) {
        return super/*androidx.compose.ui.e*/.then(eVar);
    }

    private MinimumTouchTargetModifier(long j) {
        this.size = j;
    }
}
