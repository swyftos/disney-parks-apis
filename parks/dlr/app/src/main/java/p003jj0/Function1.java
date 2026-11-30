package p003jj0;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.h;
import n1.i0;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;
import z2.g;
import zj0.a;

/* JADX INFO: renamed from: jj0.f1, reason: from Kotlin metadata */
/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a(\u0010\u0005\u001a\u00020\u00022\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f3;", "", "Lkotlin/ExtensionFunctionType;", "content", "b", "(Lkotlin/jvm/functions/Function3;Ln1/m;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPageBreak.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageBreak.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/PageBreakKt\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,39:1\n99#2,6:40\n106#2:76\n80#3,6:46\n87#3,3:61\n90#3,2:70\n94#3:75\n391#4,9:52\n400#4,3:72\n4360#5,6:64\n*S KotlinDebug\n*F\n+ 1 PageBreak.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/PageBreakKt\n*L\n19#1:40,6\n19#1:76\n19#1:46,6\n19#1:61,3\n19#1:70,2\n19#1:75\n19#1:52,9\n19#1:72,3\n19#1:64,6\n*E\n"})
public final class Function1 {
    public static final void b(@NotNull final Function3<? super f3, ? super m, ? super Integer, Unit> function3, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(function3, "content");
        m mVarA = mVar.A(1721255592);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(function3) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(1721255592, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.common.PageBreak (PageBreak.kt:17)");
            }
            e eVarH = i3.h(e.a, 0.0f, 1, (Object) null);
            a.c cVar = a.c.a;
            e eVarO = p2.o(eVarH, cVar.f(), cVar.f());
            j jVar = j.a;
            float fE = cVar.e();
            b2.e.a aVar = b2.e.a;
            int i3 = ((i2 << 9) & 7168) | 438;
            d0 d0VarB = c3.b(jVar.s(fE, aVar.g()), aVar.i(), mVarA, 54);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarO);
            g.a aVar2 = g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarB, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            function3.invoke(g3.a, mVarA, Integer.valueOf(((i3 >> 6) & 112) | 6));
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: jj0.e1
                public final Object invoke(Object obj, Object obj2) {
                    return Function1.c(function3, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(Function3 function3, int i, m mVar, int i2) {
        b(function3, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
