package com.disney.wdpro.photopasslib.ui.compose.widget;

import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.platform.x2;
import com.disney.wdpro.profile_ui.utils.ProfilePreference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0003\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0003\u0010\u0002¨\u0006\u0004"}, d2 = {"", "DisneyLoader", "(Ln1/m;I)V", "DisneyLoaderPreview", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Loader.kt\ncom/disney/wdpro/photopasslib/ui/compose/widget/LoaderKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,49:1\n70#2:50\n67#2,9:51\n77#2:90\n80#3,6:60\n87#3,3:75\n90#3,2:84\n94#3:89\n391#4,9:66\n400#4,3:86\n4360#5,6:78\n*S KotlinDebug\n*F\n+ 1 Loader.kt\ncom/disney/wdpro/photopasslib/ui/compose/widget/LoaderKt\n*L\n25#1:50\n25#1:51,9\n25#1:90\n25#1:60,6\n25#1:75,3\n25#1:84,2\n25#1:89\n25#1:66,9\n25#1:86,3\n25#1:78,6\n*E\n"})
public final class LoaderKt {
    public static final void DisneyLoader(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(2083516911);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(2083516911, i, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.DisneyLoader (Loader.kt:23)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarA = x2.a(i3.f(aVar, 0.0f, 1, (Object) null), WidgetTestTags.DISNEY_LOADER);
            b2.e.a aVar2 = b2.e.a;
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar2.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarA);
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
            z4.b(mVarA2, d0VarI, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            b80.e.e(new com.disney.wdpro.support.radial_spinner.g((String) null, (com.disney.wdpro.support.radial_spinner.i) null, com.disney.wdpro.support.radial_spinner.h.MEDIUM, (com.disney.wdpro.support.radial_spinner.f) null, (com.disney.wdpro.support.radial_spinner.d) null, (Function0) null, (Function0) null, ProfilePreference.UPDATE_PROFILE_REQUEST_CODE, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a("Loader", "PhotoPassDisneyLoader", com.disney.wdpro.analytics.t.c.PHOTOPASS, (com.disney.wdpro.analytics.t.b) null, (Map) null, 24, (DefaultConstructorMarker) null), false, i3.C(androidx.compose.foundation.layout.w.a.h(aVar, aVar2.e()), (b2.e) null, false, 3, (Object) null), mVarA, com.disney.wdpro.support.radial_spinner.g.$stable | (com.disney.wdpro.support.radial_spinner.a.$stable << 3), 4);
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.a0
                public final Object invoke(Object obj, Object obj2) {
                    return LoaderKt.DisneyLoader$lambda$1(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisneyLoader$lambda$1(int i, n1.m mVar, int i2) {
        DisneyLoader(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void DisneyLoaderPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(2072186897);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(2072186897, i, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.DisneyLoaderPreview (Loader.kt:45)");
            }
            DisneyLoader(mVarA, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.b0
                public final Object invoke(Object obj, Object obj2) {
                    return LoaderKt.DisneyLoaderPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisneyLoaderPreview$lambda$0(int i, n1.m mVar, int i2) {
        DisneyLoaderPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
