package f3;

import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002g3.ScrollAxisRange;
import p002g3.a0;
import p002g3.n;
import p002g3.p;
import p002g3.v;
import p002g3.z;
import x2.r;
import x2.s;
import x3.q;
import z2.f1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a5\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00000\n*\u00020\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\f\"E\u0010\u0016\u001a/\b\u0001\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\r*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\"\u0018\u0010\u001a\u001a\u00020\u0017*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lg3/v;", "fromNode", "", "depth", "Lkotlin/Function1;", "Lf3/i;", "", "onCandidate", "d", "(Lg3/v;ILkotlin/jvm/functions/Function1;)V", "", "b", "(Lg3/v;)Ljava/util/List;", "Lkotlin/Function2;", "Lh2/e;", "Lkotlin/ParameterName;", "name", "offset", "Lkotlin/coroutines/Continuation;", "", "c", "(Lg3/v;)Lkotlin/jvm/functions/Function2;", "scrollCaptureScrollByAction", "", "a", "(Lg3/v;)Z", "canScrollVertically", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScrollCapture.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScrollCapture.android.kt\nandroidx/compose/ui/scrollcapture/ScrollCapture_androidKt\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,232:1\n198#1:233\n199#1:237\n200#1:239\n201#1:241\n202#1:243\n203#1,5:249\n1107#2:234\n1085#2,2:235\n1107#2:254\n1085#2,2:255\n136#3:238\n519#3:240\n44#3:242\n136#3:257\n519#3:258\n44#3:259\n136#3:260\n78#4,5:244\n*S KotlinDebug\n*F\n+ 1 ScrollCapture.android.kt\nandroidx/compose/ui/scrollcapture/ScrollCapture_androidKt\n*L\n128#1:233\n128#1:237\n128#1:239\n128#1:241\n128#1:243\n128#1:249,5\n128#1:234\n128#1:235,2\n198#1:254\n198#1:255,2\n128#1:238\n128#1:240\n128#1:242\n199#1:257\n200#1:258\n201#1:259\n204#1:260\n138#1:244,5\n*E\n"})
public final class j {
    private static final boolean a(v vVar) {
        Function2<h2.e, Continuation<? super h2.e>, Object> function2C = c(vVar);
        ScrollAxisRange scrollAxisRange = (ScrollAxisRange) p.a(vVar.getUnmergedConfig(), a0.f11569a.O());
        return (function2C == null || scrollAxisRange == null || ((Number) scrollAxisRange.a().invoke()).floatValue() <= 0.0f) ? false : true;
    }

    private static final List<v> b(v vVar) {
        return vVar.n(false, false, false);
    }

    @Nullable
    public static final Function2<h2.e, Continuation<? super h2.e>, Object> c(@NotNull v vVar) {
        return (Function2) p.a(vVar.getUnmergedConfig(), n.f11672a.v());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private static final void d(v vVar, int i6, Function1<? super ScrollCaptureCandidate, Unit> function1) throws KotlinNothingValueException {
        p1.c cVar = new p1.c(new v[16], 0);
        List<v> listB = b(vVar);
        while (true) {
            cVar.f(cVar.getSize(), listB);
            while (cVar.getSize() != 0) {
                v vVar2 = (v) cVar.u(cVar.getSize() - 1);
                if (!z.c(vVar2) && !vVar2.getUnmergedConfig().g(a0.f11569a.f())) {
                    f1 f1VarF = vVar2.f();
                    if (f1VarF == null) {
                        w2.a.c("Expected semantics node to have a coordinator.");
                        throw new KotlinNothingValueException();
                    }
                    r rVarP = f1VarF.p();
                    x3.p pVarB = q.b(s.c(rVarP));
                    if (pVarB.l()) {
                        continue;
                    } else if (a(vVar2)) {
                        int i7 = i6 + 1;
                        function1.invoke(new ScrollCaptureCandidate(vVar2, i7, pVarB, rVarP));
                        d(vVar2, i7, function1);
                    } else {
                        listB = b(vVar2);
                    }
                }
            }
            return;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    static /* synthetic */ void e(v vVar, int i6, Function1 function1, int i7, Object obj) throws KotlinNothingValueException {
        if ((i7 & 2) != 0) {
            i6 = 0;
        }
        d(vVar, i6, function1);
    }
}
