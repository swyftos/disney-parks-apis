package dk0;

import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.x1;
import ck0.t0;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AttachmentConfiguration;
import d3.f0;
import d3.u;
import g1.u7;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import u2.d0;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/AttachmentConfiguration;", "attachmentConfiguration", "", "c", "(Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;Landroidx/compose/runtime/Composer;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLoadingFeedPlaceholder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoadingFeedPlaceholder.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/loading/LoadingFeedPlaceholderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,58:1\n1282#2,6:59\n87#3:65\n84#3,9:66\n87#3:102\n85#3,8:103\n94#3:141\n94#3:145\n80#4,6:75\n87#4,3:90\n90#4,2:99\n80#4,6:111\n87#4,3:126\n90#4,2:135\n94#4:140\n94#4:144\n391#5,9:81\n400#5:101\n391#5,9:117\n400#5,3:137\n401#5,2:142\n4360#6,6:93\n4360#6,6:129\n*S KotlinDebug\n*F\n+ 1 LoadingFeedPlaceholder.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/loading/LoadingFeedPlaceholderKt\n*L\n28#1:59,6\n26#1:65\n26#1:66,9\n32#1:102\n32#1:103,8\n32#1:141\n26#1:145\n26#1:75,6\n26#1:90,3\n26#1:99,2\n32#1:111,6\n32#1:126,3\n32#1:135,2\n32#1:140\n26#1:144\n26#1:81,9\n26#1:101\n32#1:117,9\n32#1:137,3\n26#1:142,2\n26#1:93,6\n32#1:129,6\n*E\n"})
public final class p {
    public static final void c(final AttachmentConfiguration attachmentConfiguration, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(attachmentConfiguration, "attachmentConfiguration");
        Composer composerD = composer.D(-608424128);
        if ((i & 6) == 0) {
            i2 = (composerD.R(attachmentConfiguration) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-608424128, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.loading.LoadingFeedPlaceholder (LoadingFeedPlaceholder.kt:23)");
            }
            final String strA = b3.h.a(kj0.h.w0, composerD, 0);
            Modifier.a aVar = Modifier.a;
            boolean zChanged = composerD.changed(strA);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new Function1() { // from class: dk0.n
                    public final Object invoke(Object obj) {
                        return p.d(strA, (f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierE = u.e(aVar, true, (Function1) objO);
            androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
            androidx.compose.foundation.layout.i.m mVarK = iVar.k();
            y1.e.a aVar2 = y1.e.a;
            d0 d0VarA = b0.a(mVarK, aVar2.k(), composerD, 0);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierE);
            w2.g.a aVar3 = w2.g.y0;
            Function0 function0A = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE2, aVar3.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            Modifier modifierH = g3.h(androidx.compose.foundation.h.d(aVar, pk0.k.j(u7.a, composerD, u7.b).getLoading().getBackground(), (x1) null, 2, (Object) null), 0.0f, 1, (Object) null);
            pk0.a.c cVar = pk0.a.c.a;
            Modifier modifierA = f0Var.a(o2.n(modifierH, cVar.a()), 1.0f, true);
            d0 d0VarA2 = b0.a(iVar.r(cVar.a()), aVar2.k(), composerD, 6);
            int iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierA);
            Function0 function0A2 = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarA2, aVar3.e());
            q3.b(composerA2, c0VarI2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE3, aVar3.f());
            r.b(composerD, 0);
            pk0.a.e eVar = pk0.a.e.a;
            m.h(true, 0.0f, eVar.h(), composerD, 390, 2);
            m.h(false, 0.0f, eVar.g(), composerD, 390, 2);
            m.h(true, 0.0f, eVar.h(), composerD, 390, 2);
            composerD.l();
            t0.b0(attachmentConfiguration, composerD, i2 & 14);
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: dk0.o
                public final Object invoke(Object obj, Object obj2) {
                    return p.e(attachmentConfiguration, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(String str, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.k0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(AttachmentConfiguration attachmentConfiguration, int i, Composer composer, int i2) {
        c(attachmentConfiguration, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
