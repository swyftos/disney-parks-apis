package androidx.compose.foundation.lazy;

import androidx.compose.ui.e;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.v4;
import x2.c0;
import z2.e0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0013\u001a\u00020\u0010*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001f¨\u0006#"}, d2 = {"Landroidx/compose/foundation/lazy/d;", "Lz2/e0;", "Landroidx/compose/ui/e$c;", "", "fraction", "Ln1/v4;", "", "widthState", "heightState", "<init>", "(FLn1/v4;Ln1/v4;)V", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "Lx2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure", "a", "F", "getFraction", "()F", "O2", "(F)V", "b", "Ln1/v4;", "getWidthState", "()Ln1/v4;", "Q2", "(Ln1/v4;)V", "c", "getHeightState", "P2", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyItemScopeImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyItemScopeImpl.kt\nandroidx/compose/foundation/lazy/ParentSizeNode\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,163:1\n26#2:164\n26#2:165\n*S KotlinDebug\n*F\n+ 1 LazyItemScopeImpl.kt\nandroidx/compose/foundation/lazy/ParentSizeNode\n*L\n138#1:164\n147#1:165\n*E\n"})
final class d extends e.c implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private float fraction;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private v4<Integer> widthState;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private v4<Integer> heightState;

    public d(float f6, @Nullable v4<Integer> v4Var, @Nullable v4<Integer> v4Var2) {
        this.fraction = f6;
        this.widthState = v4Var;
        this.heightState = v4Var2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N2(v vVar, v.a aVar) {
        v.a.K(aVar, vVar, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    public final void O2(float f6) {
        this.fraction = f6;
    }

    public final void P2(@Nullable v4<Integer> v4Var) {
        this.heightState = v4Var;
    }

    public final void Q2(@Nullable v4<Integer> v4Var) {
        this.widthState = v4Var;
    }

    @Override // z2.e0
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public x2.e0 mo0measure3p2s80s(@NotNull m mVar, @NotNull c0 c0Var, long j6) {
        v4<Integer> v4Var = this.widthState;
        int iRound = (v4Var == null || v4Var.getValue().intValue() == Integer.MAX_VALUE) ? Integer.MAX_VALUE : Math.round(v4Var.getValue().floatValue() * this.fraction);
        v4<Integer> v4Var2 = this.heightState;
        int iRound2 = (v4Var2 == null || v4Var2.getValue().intValue() == Integer.MAX_VALUE) ? Integer.MAX_VALUE : Math.round(v4Var2.getValue().floatValue() * this.fraction);
        int iN = iRound != Integer.MAX_VALUE ? iRound : x3.b.n(j6);
        int iM = iRound2 != Integer.MAX_VALUE ? iRound2 : x3.b.m(j6);
        if (iRound == Integer.MAX_VALUE) {
            iRound = x3.b.l(j6);
        }
        if (iRound2 == Integer.MAX_VALUE) {
            iRound2 = x3.b.k(j6);
        }
        final v vVarU0 = c0Var.u0(x3.c.a(iN, iRound, iM, iRound2));
        return m.s1(mVar, vVarU0.getWidth(), vVarU0.getHeight(), null, new Function1() { // from class: androidx.compose.foundation.lazy.c
            public final Object invoke(Object obj) {
                return d.N2(vVarU0, (v.a) obj);
            }
        }, 4, null);
    }
}
