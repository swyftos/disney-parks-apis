package androidx.compose.ui.layout;

import android.graphics.Rect;
import androidx.collection.f1;
import androidx.collection.q0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p008n1.b2;
import p008n1.z1;
import x2.a1;
import x2.t0;
import z2.k2;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u0010\u001a\u00020\r*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u0007R(\u0010'\u001a\u0013\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0\u001f¢\u0006\u0002\b\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0011\u0010+\u001a\u00020(8F¢\u0006\u0006\u001a\u0004\b)\u0010*R\u001d\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0-0,8F¢\u0006\u0006\u001a\u0004\b/\u00100R\u0017\u00106\u001a\b\u0012\u0004\u0012\u000203028F¢\u0006\u0006\u001a\u0004\b4\u00105R\u0014\u0010:\u001a\u0002078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00109¨\u0006;"}, d2 = {"Landroidx/compose/ui/layout/d0;", "Landroidx/compose/ui/e$c;", "Lz2/e0;", "Lz2/k2;", "Landroidx/compose/ui/layout/g;", "insetsListener", "<init>", "(Landroidx/compose/ui/layout/g;)V", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "Lx2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure", "", "a", "I", "P2", "()I", "R2", "(I)V", "previousGeneration", "value", "b", "Landroidx/compose/ui/layout/g;", "getInsetsListener", "()Landroidx/compose/ui/layout/g;", "Q2", "Lkotlin/Function1;", "Lx2/t0;", "", "Lkotlin/ExtensionFunctionType;", "c", "Lkotlin/jvm/functions/Function1;", "getRulerLambda", "()Lkotlin/jvm/functions/Function1;", "rulerLambda", "Ln1/z1;", "O2", "()Ln1/z1;", "generation", "Landroidx/collection/q0;", "Ln1/b2;", "Landroid/graphics/Rect;", "M2", "()Landroidx/collection/q0;", "cutoutRects", "", "Landroidx/compose/ui/layout/x;", "N2", "()Ljava/util/List;", "cutoutRulers", "", "V0", "()Ljava/lang/Object;", "traverseKey", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class d0 extends androidx.compose.ui.e.c implements z2.e0, k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int previousGeneration = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private g insetsListener;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<t0, Unit> rulerLambda;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function1<v.a, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ v f5341l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(v vVar) {
            super(1);
            this.f5341l = vVar;
        }

        public final void a(v.a aVar) {
            v.a.K(aVar, this.f5341l, 0, 0, 0.0f, 4, null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((v.a) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lx2/t0;", "", "a", "(Lx2/t0;)V"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nWindowInsetsRulers.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsRulers.android.kt\nandroidx/compose/ui/layout/RulerProviderModifierNode$rulerLambda$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,576:1\n61#2:577\n54#2:578\n63#2:580\n59#2:581\n85#3:579\n90#3:582\n13409#4,2:583\n301#5,6:585\n*S KotlinDebug\n*F\n+ 1 WindowInsetsRulers.android.kt\nandroidx/compose/ui/layout/RulerProviderModifierNode$rulerLambda$1\n*L\n183#1:577\n183#1:578\n183#1:580\n183#1:581\n183#1:579\n183#1:582\n184#1:583,2\n194#1:585,6\n*E\n"})
    static final class b extends Lambda implements Function1<t0, Unit> {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ g f5343p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(g gVar) {
            super(1);
            this.f5343p = gVar;
        }

        public final void a(t0 t0Var) {
            d0 d0Var = d0.this;
            d0Var.R2(d0Var.O2().c());
            if (d0.this.getPreviousGeneration() > 0) {
                long jA = t0Var.p().a();
                f1<Object, a1> f1VarJ = this.f5343p.j();
                int i6 = (int) (jA >> 32);
                int i7 = (int) (jA & 4294967295L);
                j0[] j0VarArr = l0.f5473b;
                int length = j0VarArr.length;
                int i8 = 0;
                while (i8 < length) {
                    j0 j0Var = j0VarArr[i8];
                    a1 a1VarE = f1VarJ.e(j0Var);
                    Intrinsics.checkNotNull(a1VarE);
                    a1 a1Var = a1VarE;
                    t0 t0Var2 = t0Var;
                    l0.f(t0Var2, j0Var.getCurrent(), a1Var.getCurrent(), i6, i7);
                    if (a1Var.g()) {
                        l0.f(t0Var2, a1Var.getSource(), a1Var.getSourceValueInsets(), i6, i7);
                        l0.f(t0Var2, a1Var.getTarget(), a1Var.getTargetValueInsets(), i6, i7);
                    }
                    l0.f(t0Var2, j0Var.getMaximum(), a1Var.getMaximum(), i6, i7);
                    i8++;
                    t0Var = t0Var2;
                }
                t0 t0Var3 = t0Var;
                if (d0.this.M2().h()) {
                    q0<b2<Rect>> q0VarM2 = d0.this.M2();
                    d0 d0Var2 = d0.this;
                    Object[] objArr = q0VarM2.content;
                    int i9 = q0VarM2._size;
                    for (int i10 = 0; i10 < i9; i10++) {
                        b2 b2Var = (b2) objArr[i10];
                        x xVar = d0Var2.N2().get(i10);
                        Rect rect = (Rect) b2Var.getValue();
                        t0Var3.h0(xVar.getLeft(), rect.left);
                        t0Var3.h0(xVar.getTop(), rect.top);
                        t0Var3.h0(xVar.getRight(), rect.right);
                        t0Var3.h0(xVar.getBottom(), rect.bottom);
                    }
                }
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((t0) obj);
            return Unit.INSTANCE;
        }
    }

    public d0(@NotNull g gVar) {
        this.insetsListener = gVar;
        this.rulerLambda = new b(gVar);
    }

    @NotNull
    public final q0<b2<Rect>> M2() {
        return this.insetsListener.h();
    }

    @NotNull
    public final List<x> N2() {
        return this.insetsListener.g();
    }

    @NotNull
    public final z1 O2() {
        return this.insetsListener.getGeneration();
    }

    /* JADX INFO: renamed from: P2, reason: from getter */
    public final int getPreviousGeneration() {
        return this.previousGeneration;
    }

    public final void Q2(@NotNull g gVar) {
        if (this.insetsListener != gVar) {
            this.insetsListener = gVar;
            z2.h0.e(this);
        }
    }

    public final void R2(int i6) {
        this.previousGeneration = i6;
    }

    @Override // z2.k2
    @NotNull
    /* JADX INFO: renamed from: V0 */
    public Object getTraverseKey() {
        return "androidx.compose.ui.layout.WindowInsetsRulers";
    }

    @Override // z2.e0
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public x2.e0 mo0measure3p2s80s(@NotNull m mVar, @NotNull x2.c0 c0Var, long j6) {
        v vVarU0 = c0Var.u0(j6);
        return m.Q0(mVar, vVarU0.getWidth(), vVarU0.getHeight(), null, this.rulerLambda, new a(vVarU0), 4, null);
    }
}
