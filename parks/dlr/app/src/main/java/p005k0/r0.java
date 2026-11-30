package p005k0;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.Function0;
import p008n1.b3;
import p008n1.h0;
import p008n1.m;
import p008n1.v0;
import p008n1.w;
import p008n1.w0;
import p008n1.w3;
import p008n1.x2;
import x2.p0;
import x2.q0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a7\u0010\t\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "key", "", "index", "Lk0/s0;", "pinnedItemList", "Lkotlin/Function0;", "", "content", "c", "(Ljava/lang/Object;ILk0/s0;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyLayoutPinnableItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPinnableItem.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutPinnableItemKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,161:1\n1282#2,6:162\n1282#2,6:169\n75#3:168\n66#4,5:175\n*S KotlinDebug\n*F\n+ 1 LazyLayoutPinnableItem.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutPinnableItemKt\n*L\n52#1:162,6\n55#1:169,6\n54#1:168\n55#1:175,5\n*E\n"})
public final class r0 {

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"k0/r0$a", "Ln1/v0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 LazyLayoutPinnableItem.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutPinnableItemKt\n*L\n1#1,69:1\n55#2:70\n*E\n"})
    public static final class a implements v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o0 f17375a;

        public a(o0 o0Var) {
            this.f17375a = o0Var;
        }

        @Override // p008n1.v0
        public void dispose() {
            this.f17375a.d();
        }
    }

    public static final void c(@Nullable final Object obj, final int i6, @NotNull final s0 s0Var, @NotNull final Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, final int i7) {
        int i8;
        m mVarA = mVar.A(872548579);
        if ((i7 & 6) == 0) {
            i8 = (mVarA.P(obj) ? 4 : 2) | i7;
        } else {
            i8 = i7;
        }
        if ((i7 & 48) == 0) {
            i8 |= mVarA.w(i6) ? 32 : 16;
        }
        if ((i7 & 384) == 0) {
            i8 |= mVarA.P(s0Var) ? 256 : 128;
        }
        if ((i7 & 3072) == 0) {
            i8 |= mVarA.P(function2) ? 2048 : 1024;
        }
        if (mVarA.e((i8 & 1171) != 1170, i8 & 1)) {
            if (w.P()) {
                w.Y(872548579, i8, -1, "androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItem (LazyLayoutPinnableItem.kt:50)");
            }
            boolean zChanged = mVarA.changed(obj) | mVarA.changed(s0Var);
            Object objN = mVarA.N();
            if (zChanged || objN == m.INSTANCE.a()) {
                objN = new o0(obj, s0Var);
                mVarA.G(objN);
            }
            final o0 o0Var = (o0) objN;
            o0Var.e(i6);
            o0Var.f((p0) mVarA.l(q0.a()));
            boolean zChanged2 = mVarA.changed(o0Var);
            Object objN2 = mVarA.N();
            if (zChanged2 || objN2 == m.INSTANCE.a()) {
                objN2 = new Function1() { // from class: k0.p0
                    public final Object invoke(Object obj2) {
                        return r0.d(o0Var, (w0) obj2);
                    }
                };
                mVarA.G(objN2);
            }
            Function0.c(o0Var, (Function1) objN2, mVarA, 0);
            h0.c(q0.a().d(o0Var), function2, mVarA, ((i8 >> 6) & 112) | x2.f19849i);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: k0.q0
                public final Object invoke(Object obj2, Object obj3) {
                    return r0.e(obj, i6, s0Var, function2, i7, (m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v0 d(o0 o0Var, w0 w0Var) {
        return new a(o0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(Object obj, int i6, s0 s0Var, Function2 function2, int i7, m mVar, int i8) {
        c(obj, i6, s0Var, function2, mVar, b3.a(i7 | 1));
        return Unit.INSTANCE;
    }
}
