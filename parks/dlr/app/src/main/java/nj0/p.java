package nj0;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.x1;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AttachmentConfiguration;
import g3.g0;
import g3.u;
import i1.z7;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mj0.t0;
import n1.b3;
import n1.i0;
import n1.w;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/AttachmentConfiguration;", "attachmentConfiguration", "", "c", "(Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;Ln1/m;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLoadingFeedPlaceholder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoadingFeedPlaceholder.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/loading/LoadingFeedPlaceholderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,58:1\n1282#2,6:59\n87#3:65\n84#3,9:66\n87#3:102\n85#3,8:103\n94#3:141\n94#3:145\n80#4,6:75\n87#4,3:90\n90#4,2:99\n80#4,6:111\n87#4,3:126\n90#4,2:135\n94#4:140\n94#4:144\n391#5,9:81\n400#5:101\n391#5,9:117\n400#5,3:137\n401#5,2:142\n4360#6,6:93\n4360#6,6:129\n*S KotlinDebug\n*F\n+ 1 LoadingFeedPlaceholder.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/loading/LoadingFeedPlaceholderKt\n*L\n28#1:59,6\n26#1:65\n26#1:66,9\n32#1:102\n32#1:103,8\n32#1:141\n26#1:145\n26#1:75,6\n26#1:90,3\n26#1:99,2\n32#1:111,6\n32#1:126,3\n32#1:135,2\n32#1:140\n26#1:144\n26#1:81,9\n26#1:101\n32#1:117,9\n32#1:137,3\n26#1:142,2\n26#1:93,6\n32#1:129,6\n*E\n"})
public final class p {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void c(@NotNull final AttachmentConfiguration attachmentConfiguration, @Nullable n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        Intrinsics.checkNotNullParameter(attachmentConfiguration, "attachmentConfiguration");
        n1.m mVarA = mVar.A(-608424128);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(attachmentConfiguration) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-608424128, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.loading.LoadingFeedPlaceholder (LoadingFeedPlaceholder.kt:23)");
            }
            final String strA = e3.h.a(ui0.h.w0, mVarA, 0);
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            boolean zChanged = mVarA.changed(strA);
            Object objN = mVarA.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: nj0.n
                    public final Object invoke(Object obj) {
                        return p.d(strA, (g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarE = u.e(aVar, true, (Function1) objN);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK = jVar.k();
            b2.e.a aVar2 = b2.e.a;
            d0 d0VarA = c0.a(mVarK, aVar2.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarE);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE2, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            androidx.compose.ui.e eVarH = i3.h(androidx.compose.foundation.h.d(aVar, zj0.k.j(z7.a, mVarA, z7.b).getLoading().getBackground(), (x1) null, 2, (Object) null), 0.0f, 1, (Object) null);
            zj0.a.c cVar = zj0.a.c.a;
            androidx.compose.ui.e eVarA = g0Var.a(p2.n(eVarH, cVar.a()), 1.0f, true);
            d0 d0VarA2 = c0.a(jVar.r(cVar.a()), aVar2.k(), mVarA, 6);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA, eVarA);
            Function0 function0A2 = aVar3.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            n1.m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarA2, aVar3.e());
            z4.b(mVarA3, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE3, aVar3.f());
            r.b(mVarA, 0);
            zj0.a.e eVar = zj0.a.e.a;
            m.h(true, 0.0f, eVar.h(), mVarA, 390, 2);
            m.h(false, 0.0f, eVar.g(), mVarA, 390, 2);
            m.h(true, 0.0f, eVar.h(), mVarA, 390, 2);
            mVarA.i();
            t0.b0(attachmentConfiguration, mVarA, i2 & 14);
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: nj0.o
                public final Object invoke(Object obj, Object obj2) {
                    return p.e(attachmentConfiguration, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(String str, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.m0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit e(AttachmentConfiguration attachmentConfiguration, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        c(attachmentConfiguration, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
