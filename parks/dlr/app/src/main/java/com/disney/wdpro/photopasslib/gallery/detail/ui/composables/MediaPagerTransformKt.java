package com.disney.wdpro.photopasslib.gallery.detail.ui.composables;

import androidx.compose.foundation.OverscrollEffect;
import com.disney.wdpro.photopasslib.ui.dashboard.PhotoPassDashboardManagerImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import n1.w3;
import n1.z4;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u000f\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "pageOffset", "mediaAlpha", "(F)F", "chromeAlpha", "", "MediaPagerTransformPreview", "(Ln1/m;I)V", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediaPagerTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaPagerTransform.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/MediaPagerTransformKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,65:1\n1282#2,6:66\n1282#2,6:110\n1282#2,6:118\n113#3:72\n113#3:116\n113#3:117\n70#4:73\n67#4,9:74\n77#4:127\n80#5,6:83\n87#5,3:98\n90#5,2:107\n94#5:126\n391#6,9:89\n400#6:109\n401#6,2:124\n4360#7,6:101\n*S KotlinDebug\n*F\n+ 1 MediaPagerTransform.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/MediaPagerTransformKt\n*L\n40#1:66,6\n50#1:110,6\n59#1:118,6\n43#1:72\n57#1:116\n58#1:117\n46#1:73\n46#1:74,9\n46#1:127\n46#1:83,6\n46#1:98,3\n46#1:107,2\n46#1:126\n46#1:89,9\n46#1:109\n46#1:124,2\n46#1:101,6\n*E\n"})
public final class MediaPagerTransformKt {
    private static final void MediaPagerTransformPreview(n1.m mVar, final int i) {
        n1.m mVar2;
        n1.m mVarA = mVar.A(-739195962);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-739195962, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaPagerTransformPreview (MediaPagerTransform.kt:38)");
            }
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.m2
                    public final Object invoke() {
                        return Integer.valueOf(MediaPagerTransformKt.MediaPagerTransformPreview$lambda$0$0());
                    }
                };
                mVarA.G(objN);
            }
            final l0.d1 d1VarN = l0.h1.n(0, 0.0f, (Function0) objN, mVarA, 384, 3);
            mVar2 = mVarA;
            l0.c0.h(d1VarN, androidx.compose.foundation.layout.i3.t(androidx.compose.ui.e.a, x3.h.h(PhotoPassDashboardManagerImpl.DASHBOARD_BITMAP_HEIGHT), x3.h.h(400)), (androidx.compose.foundation.layout.s2) null, (l0.o) null, 0, 0.0f, (b2.e.c) null, (d0.g2) null, false, false, (Function1) null, (s2.a) null, (e0.o) null, (OverscrollEffect) null, v1.v.e(352815653, true, new Function4() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.n2
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return MediaPagerTransformKt.MediaPagerTransformPreview$lambda$1(d1VarN, (l0.r0) obj, ((Integer) obj2).intValue(), (n1.m) obj3, ((Integer) obj4).intValue());
                }
            }, mVarA, 54), mVar2, 48, 24576, 16380);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.o2
                public final Object invoke(Object obj, Object obj2) {
                    return MediaPagerTransformKt.MediaPagerTransformPreview$lambda$2(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int MediaPagerTransformPreview$lambda$0$0() {
        return 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaPagerTransformPreview$lambda$1(l0.d1 d1Var, l0.r0 r0Var, int i, n1.m mVar, int i2) {
        Intrinsics.checkNotNullParameter(r0Var, "$this$HorizontalPager");
        if (n1.w.P()) {
            n1.w.Y(352815653, i2, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaPagerTransformPreview.<anonymous> (MediaPagerTransform.kt:44)");
        }
        final float fD = d1Var.D(i);
        androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
        androidx.compose.ui.e eVarF = androidx.compose.foundation.layout.i3.f(aVar, 0.0f, 1, (Object) null);
        b2.e.a aVar2 = b2.e.a;
        x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar2.o(), false);
        int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
        n1.i0 i0VarF = mVar.f();
        androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarF);
        z2.g.a aVar3 = z2.g.k0;
        Function0 function0A = aVar3.a();
        if (mVar.B() == null) {
            n1.h.d();
        }
        mVar.k();
        if (mVar.z()) {
            mVar.T(function0A);
        } else {
            mVar.g();
        }
        n1.m mVarA = z4.a(mVar);
        z4.b(mVarA, d0VarI, aVar3.e());
        z4.b(mVarA, i0VarF, aVar3.g());
        Function2 function2B = aVar3.b();
        if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
            mVarA.G(Integer.valueOf(iHashCode));
            mVarA.c(Integer.valueOf(iHashCode), function2B);
        }
        z4.b(mVarA, eVarE, aVar3.f());
        androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
        androidx.compose.ui.e eVarF2 = androidx.compose.foundation.layout.i3.f(aVar, 0.0f, 1, (Object) null);
        boolean zU = mVar.u(fD);
        Object objN = mVar.N();
        if (zU || objN == n1.m.a.a()) {
            objN = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.p2
                public final Object invoke(Object obj) {
                    return MediaPagerTransformKt.MediaPagerTransformPreview$lambda$1$0$0$0(fD, (androidx.compose.ui.graphics.x0) obj);
                }
            };
            mVar.G(objN);
        }
        androidx.compose.foundation.layout.q.b(androidx.compose.foundation.h.d(androidx.compose.ui.graphics.w0.a(eVarF2, (Function1) objN), i % 2 == 0 ? androidx.compose.ui.graphics.i0.b.d() : androidx.compose.ui.graphics.i0.b.e(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), mVar, 0);
        androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.i3.r(androidx.compose.foundation.layout.p2.n(wVar.h(aVar, aVar2.o()), x3.h.h(16)), x3.h.h(32));
        boolean zU2 = mVar.u(fD);
        Object objN2 = mVar.N();
        if (zU2 || objN2 == n1.m.a.a()) {
            objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.q2
                public final Object invoke(Object obj) {
                    return MediaPagerTransformKt.MediaPagerTransformPreview$lambda$1$0$1$0(fD, (androidx.compose.ui.graphics.x0) obj);
                }
            };
            mVar.G(objN2);
        }
        androidx.compose.foundation.layout.q.b(androidx.compose.foundation.h.d(androidx.compose.ui.graphics.w0.a(eVarR, (Function1) objN2), androidx.compose.ui.graphics.i0.b.k(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), mVar, 0);
        mVar.i();
        if (n1.w.P()) {
            n1.w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaPagerTransformPreview$lambda$1$0$0$0(float f, androidx.compose.ui.graphics.x0 x0Var) {
        Intrinsics.checkNotNullParameter(x0Var, "$this$graphicsLayer");
        x0Var.c(mediaAlpha(f));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaPagerTransformPreview$lambda$1$0$1$0(float f, androidx.compose.ui.graphics.x0 x0Var) {
        Intrinsics.checkNotNullParameter(x0Var, "$this$graphicsLayer");
        x0Var.c(chromeAlpha(f));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaPagerTransformPreview$lambda$2(int i, n1.m mVar, int i2) {
        MediaPagerTransformPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final float chromeAlpha(float f) {
        return f == 0.0f ? 1.0f : 0.0f;
    }

    public static final float mediaAlpha(float f) {
        return RangesKt.coerceIn(1.0f - Math.abs(f), 0.0f, 1.0f);
    }
}
