package sp;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.x1;
import c1.a6;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.i0;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.Nullable;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/graphics/i0;", "backgroundColor", "wheelColor", StringUtils.EMPTY, "b", "(JJLn1/m;I)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFullScreenLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FullScreenLoader.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/loader/FullScreenLoaderKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,38:1\n87#2,6:39\n94#2:75\n80#3,6:45\n87#3,3:60\n90#3,2:69\n94#3:74\n391#4,9:51\n400#4,3:71\n4360#5,6:63\n*S KotlinDebug\n*F\n+ 1 FullScreenLoader.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/loader/FullScreenLoaderKt\n*L\n22#1:39,6\n22#1:75\n22#1:45,6\n22#1:60,3\n22#1:69,2\n22#1:74\n22#1:51,9\n22#1:71,3\n22#1:63,6\n*E\n"})
public final class b {
    public static final void b(final long j, final long j2, @Nullable m mVar, final int i) {
        int i2;
        m mVarA = mVar.A(-1609413386);
        if ((i & 6) == 0) {
            i2 = i | (mVarA.x(j) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.x(j2) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (w.P()) {
                w.Y(-1609413386, i2, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.loader.FullScreenLoader (FullScreenLoader.kt:20)");
            }
            e eVarF = i3.f(h.d(e.a, j, (x1) null, 2, (Object) null), 0.0f, 1, (Object) null);
            d0 d0VarA = c0.a(j.a.e(), b2.e.a.g(), mVarA, 54);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarF);
            g.a aVar = g.k0;
            Function0 function0A = aVar.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            g0 g0Var = g0.a;
            a6.e((e) null, j2, 0.0f, 0L, 0, mVarA, i2 & 112, 29);
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: sp.a
                public final Object invoke(Object obj, Object obj2) {
                    return b.c(j, j2, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(long j, long j2, int i, m mVar, int i2) {
        b(j, j2, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
