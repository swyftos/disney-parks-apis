package com.disney.wdpro.photopasslib.ui.compose.widget;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassGalleryColors;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassThemeKt;
import i1.jg;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aE\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a1\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u000f\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u000f\u0010\u0013\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u000f\u0010\u0015\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "", "isRefreshing", "Lkotlin/Function0;", "", "onRefresh", "", "lastUpdatedText", "content", "PhotoPassPullToRefreshLayout", "(Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "Ll1/r;", "state", "PhotoPassPtrHeader", "(Ll1/r;ZLjava/lang/String;Landroidx/compose/ui/e;Ln1/m;II)V", "Lcom/disney/wdpro/photopasslib/ui/compose/widget/PhotoPassPtrHeaderDimensions;", "photoPassPtrHeaderDimensions", "(Ln1/m;I)Lcom/disney/wdpro/photopasslib/ui/compose/widget/PhotoPassPtrHeaderDimensions;", "PhotoPassPtrHeaderPortraitRefreshingPreview", "(Ln1/m;I)V", "PhotoPassPtrHeaderLandscapeRefreshingPreview", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassPullToRefreshLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassPullToRefreshLayout.kt\ncom/disney/wdpro/photopasslib/ui/compose/widget/PhotoPassPullToRefreshLayoutKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,205:1\n1282#2,6:206\n1282#2,6:249\n99#3,6:212\n106#3:248\n80#4,6:218\n87#4,3:233\n90#4,2:242\n94#4:247\n391#5,9:224\n400#5,3:244\n4360#6,6:236\n*S KotlinDebug\n*F\n+ 1 PhotoPassPullToRefreshLayout.kt\ncom/disney/wdpro/photopasslib/ui/compose/widget/PhotoPassPullToRefreshLayoutKt\n*L\n108#1:206,6\n170#1:249,6\n112#1:212,6\n112#1:248\n112#1:218,6\n112#1:233,3\n112#1:242,2\n112#1:247\n112#1:224,9\n112#1:244,3\n112#1:236,6\n*E\n"})
public final class PhotoPassPullToRefreshLayoutKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:67:0x013a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0146  */
    /* JADX WARN: Code duplicated, block: B:71:0x014a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0177  */
    /* JADX WARN: Code duplicated, block: B:79:0x0205  */
    /* JADX WARN: Code duplicated, block: B:80:0x0209  */
    /* JADX WARN: Code duplicated, block: B:83:0x0213  */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    public static final void PhotoPassPtrHeader(final l1.r rVar, final boolean z, final String str, androidx.compose.ui.e eVar, n1.m mVar, final int i, final int i2) {
        final l1.r rVar2;
        int i3;
        String str2;
        androidx.compose.ui.e eVar2;
        int i4;
        boolean z2;
        androidx.compose.ui.e eVar3;
        w3 w3VarC;
        Function2 function2;
        n1.m mVar2;
        final androidx.compose.ui.e eVar4;
        String strA;
        boolean zChanged;
        Object objN;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        n1.m mVarA2 = mVar.A(-1288779993);
        if ((i & 6) == 0) {
            rVar2 = rVar;
            i3 = (mVarA2.changed(rVar2) ? 4 : 2) | i;
        } else {
            rVar2 = rVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA2.t(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            str2 = str;
            i3 |= mVarA2.changed(str2) ? 256 : 128;
        } else {
            str2 = str;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                eVar2 = eVar;
                i3 |= mVarA2.changed(eVar2) ? 2048 : 1024;
            }
            i4 = i3;
            if ((i4 & 1171) != 1170) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (mVarA2.e(z2, i4 & 1)) {
                if (i5 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                    mVar2 = mVarA2;
                } else {
                    mVar2 = mVarA2;
                    eVar4 = eVar2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1288779993, i4, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassPtrHeader (PhotoPassPullToRefreshLayout.kt:98)");
                }
                if (rVar2.a() == 0.0f || z) {
                    androidx.compose.ui.e eVar5 = eVar4;
                    PhotoPassPtrHeaderDimensions photoPassPtrHeaderDimensions = photoPassPtrHeaderDimensions(mVar2, 0);
                    strA = e3.h.a(R.string.gallery_ptr_spinner, mVar2, 0);
                    zChanged = mVar2.changed(strA);
                    objN = mVar2.N();
                    if (zChanged || objN == n1.m.a.a()) {
                        com.disney.wdpro.support.radial_spinner.g gVar = new com.disney.wdpro.support.radial_spinner.g(strA, (com.disney.wdpro.support.radial_spinner.i) null, (com.disney.wdpro.support.radial_spinner.h) null, (com.disney.wdpro.support.radial_spinner.f) null, (com.disney.wdpro.support.radial_spinner.d) null, (Function0) null, (Function0) null, 126, (DefaultConstructorMarker) null);
                        mVar2.G(gVar);
                        objN = gVar;
                    }
                    com.disney.wdpro.support.radial_spinner.g gVar2 = (com.disney.wdpro.support.radial_spinner.g) objN;
                    b2.e.c cVarI = b2.e.a.i();
                    androidx.compose.foundation.layout.j.e eVarJ = androidx.compose.foundation.layout.j.a.j();
                    androidx.compose.ui.e eVarR = p2.r(i3.A(i3.h(eVar5, 0.0f, 1, (Object) null), (b2.e.c) null, false, 3, (Object) null), photoPassPtrHeaderDimensions.getStartMargin(), photoPassPtrHeaderDimensions.getVerticalPadding(), 0.0f, photoPassPtrHeaderDimensions.getVerticalPadding(), 4, (Object) null);
                    x2.d0 d0VarB = c3.b(eVarJ, cVarI, mVar2, 54);
                    iHashCode = Long.hashCode(n1.h.b(mVar2, 0));
                    n1.i0 i0VarF = mVar2.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar2, eVarR);
                    z2.g.a aVar = z2.g.k0;
                    function0A = aVar.a();
                    if (mVar2.B() == null) {
                        n1.h.d();
                    }
                    mVar2.k();
                    if (mVar2.z()) {
                        mVar2.T(function0A);
                    } else {
                        mVar2.g();
                    }
                    mVarA = z4.a(mVar2);
                    z4.b(mVarA, d0VarB, aVar.e());
                    z4.b(mVarA, i0VarF, aVar.g());
                    function2B = aVar.b();
                    if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE, aVar.f());
                    g3 g3Var = g3.a;
                    androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                    n1.m mVar3 = mVar2;
                    b80.e.e(gVar2, (com.disney.wdpro.support.radial_spinner.a) null, z, i3.r(aVar2, photoPassPtrHeaderDimensions.getSpinnerSize()), mVar3, com.disney.wdpro.support.radial_spinner.g.$stable | ((i4 << 3) & 896), 2);
                    eVar3 = eVar5;
                    jg.j(str, p2.r(aVar2, photoPassPtrHeaderDimensions.getTextMarginStart(), 0.0f, 0.0f, 0.0f, 14, (Object) null), PhotoPassGalleryColors.INSTANCE.m467getMissingPhotosBannerSubheaderText0d7_KjU(), (p0.i3) null, photoPassPtrHeaderDimensions.getTextSize(), (n3.z) null, n3.e0.b.f(), (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar3, ((i4 >> 6) & 14) | 1573248, 0, 262056);
                    mVarA2 = mVar3;
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                } else {
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC == null) {
                        return;
                    }
                    final String str3 = str2;
                    function2 = new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.l0
                        public final Object invoke(Object obj, Object obj2) {
                            return PhotoPassPullToRefreshLayoutKt.PhotoPassPtrHeader$lambda$0(rVar2, z, str3, eVar4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    };
                }
                w3VarC.a(function2);
            }
            mVarA2.n();
            eVar3 = eVar2;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar6 = eVar3;
                function2 = new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.m0
                    public final Object invoke(Object obj, Object obj2) {
                        return PhotoPassPullToRefreshLayoutKt.PhotoPassPtrHeader$lambda$3(rVar, z, str, eVar6, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                };
                w3VarC.a(function2);
            }
        }
        i3 |= 3072;
        eVar2 = eVar;
        i4 = i3;
        if ((i4 & 1171) != 1170) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (mVarA2.e(z2, i4 & 1)) {
            if (i5 != 0) {
                eVar4 = androidx.compose.ui.e.a;
                mVar2 = mVarA2;
            } else {
                mVar2 = mVarA2;
                eVar4 = eVar2;
            }
            if (n1.w.P()) {
                n1.w.Y(-1288779993, i4, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassPtrHeader (PhotoPassPullToRefreshLayout.kt:98)");
            }
            if (rVar2.a() == 0.0f) {
            }
            androidx.compose.ui.e eVar7 = eVar4;
            PhotoPassPtrHeaderDimensions photoPassPtrHeaderDimensions2 = photoPassPtrHeaderDimensions(mVar2, 0);
            strA = e3.h.a(R.string.gallery_ptr_spinner, mVar2, 0);
            zChanged = mVar2.changed(strA);
            objN = mVar2.N();
            if (zChanged) {
                com.disney.wdpro.support.radial_spinner.g gVar3 = new com.disney.wdpro.support.radial_spinner.g(strA, (com.disney.wdpro.support.radial_spinner.i) null, (com.disney.wdpro.support.radial_spinner.h) null, (com.disney.wdpro.support.radial_spinner.f) null, (com.disney.wdpro.support.radial_spinner.d) null, (Function0) null, (Function0) null, 126, (DefaultConstructorMarker) null);
                mVar2.G(gVar3);
                objN = gVar3;
            } else {
                com.disney.wdpro.support.radial_spinner.g gVar4 = new com.disney.wdpro.support.radial_spinner.g(strA, (com.disney.wdpro.support.radial_spinner.i) null, (com.disney.wdpro.support.radial_spinner.h) null, (com.disney.wdpro.support.radial_spinner.f) null, (com.disney.wdpro.support.radial_spinner.d) null, (Function0) null, (Function0) null, 126, (DefaultConstructorMarker) null);
                mVar2.G(gVar4);
                objN = gVar4;
            }
            com.disney.wdpro.support.radial_spinner.g gVar5 = (com.disney.wdpro.support.radial_spinner.g) objN;
            b2.e.c cVarI2 = b2.e.a.i();
            androidx.compose.foundation.layout.j.e eVarJ2 = androidx.compose.foundation.layout.j.a.j();
            androidx.compose.ui.e eVarR2 = p2.r(i3.A(i3.h(eVar7, 0.0f, 1, (Object) null), (b2.e.c) null, false, 3, (Object) null), photoPassPtrHeaderDimensions2.getStartMargin(), photoPassPtrHeaderDimensions2.getVerticalPadding(), 0.0f, photoPassPtrHeaderDimensions2.getVerticalPadding(), 4, (Object) null);
            x2.d0 d0VarB2 = c3.b(eVarJ2, cVarI2, mVar2, 54);
            iHashCode = Long.hashCode(n1.h.b(mVar2, 0));
            n1.i0 i0VarF2 = mVar2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar2, eVarR2);
            z2.g.a aVar3 = z2.g.k0;
            function0A = aVar3.a();
            if (mVar2.B() == null) {
                n1.h.d();
            }
            mVar2.k();
            if (mVar2.z()) {
                mVar2.T(function0A);
            } else {
                mVar2.g();
            }
            mVarA = z4.a(mVar2);
            z4.b(mVarA, d0VarB2, aVar3.e());
            z4.b(mVarA, i0VarF2, aVar3.g());
            function2B = aVar3.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE2, aVar3.f());
            g3 g3Var2 = g3.a;
            androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
            n1.m mVar4 = mVar2;
            b80.e.e(gVar5, (com.disney.wdpro.support.radial_spinner.a) null, z, i3.r(aVar4, photoPassPtrHeaderDimensions2.getSpinnerSize()), mVar4, com.disney.wdpro.support.radial_spinner.g.$stable | ((i4 << 3) & 896), 2);
            eVar3 = eVar7;
            jg.j(str, p2.r(aVar4, photoPassPtrHeaderDimensions2.getTextMarginStart(), 0.0f, 0.0f, 0.0f, 14, (Object) null), PhotoPassGalleryColors.INSTANCE.m467getMissingPhotosBannerSubheaderText0d7_KjU(), (p0.i3) null, photoPassPtrHeaderDimensions2.getTextSize(), (n3.z) null, n3.e0.b.f(), (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar4, ((i4 >> 6) & 14) | 1573248, 0, 262056);
            mVarA2 = mVar4;
            mVarA2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA2.n();
            eVar3 = eVar2;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            final androidx.compose.ui.e eVar8 = eVar3;
            function2 = new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.m0
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassPullToRefreshLayoutKt.PhotoPassPtrHeader$lambda$3(rVar, z, str, eVar8, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            };
            w3VarC.a(function2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassPtrHeader$lambda$0(l1.r rVar, boolean z, String str, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        PhotoPassPtrHeader(rVar, z, str, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassPtrHeader$lambda$3(l1.r rVar, boolean z, String str, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        PhotoPassPtrHeader(rVar, z, str, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void PhotoPassPtrHeaderLandscapeRefreshingPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-1704447479);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1704447479, i, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassPtrHeaderLandscapeRefreshingPreview (PhotoPassPullToRefreshLayout.kt:191)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$PhotoPassPullToRefreshLayoutKt.INSTANCE.getLambda$144955326$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.g0
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassPullToRefreshLayoutKt.PhotoPassPtrHeaderLandscapeRefreshingPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassPtrHeaderLandscapeRefreshingPreview$lambda$0(int i, n1.m mVar, int i2) {
        PhotoPassPtrHeaderLandscapeRefreshingPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void PhotoPassPtrHeaderPortraitRefreshingPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(413861557);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(413861557, i, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassPtrHeaderPortraitRefreshingPreview (PhotoPassPullToRefreshLayout.kt:177)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$PhotoPassPullToRefreshLayoutKt.INSTANCE.getLambda$473519712$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.k0
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassPullToRefreshLayoutKt.PhotoPassPtrHeaderPortraitRefreshingPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassPtrHeaderPortraitRefreshingPreview$lambda$0(int i, n1.m mVar, int i2) {
        PhotoPassPtrHeaderPortraitRefreshingPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PhotoPassPullToRefreshLayout(@Nullable androidx.compose.ui.e eVar, final boolean z, @NotNull final Function0<Unit> function0, @NotNull final String str, @NotNull final Function2<? super n1.m, ? super Integer, Unit> function2, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        final androidx.compose.ui.e eVar2;
        Intrinsics.checkNotNullParameter(function0, "onRefresh");
        Intrinsics.checkNotNullParameter(str, "lastUpdatedText");
        Intrinsics.checkNotNullParameter(function2, "content");
        n1.m mVarA = mVar.A(-2080316366);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.t(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.changed(str) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= mVarA.P(function2) ? 16384 : 8192;
        }
        if (mVarA.e((i3 & 9363) != 9362, i3 & 1)) {
            if (i4 != 0) {
                eVar = androidx.compose.ui.e.a;
            }
            if (n1.w.P()) {
                n1.w.Y(-2080316366, i3, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassPullToRefreshLayout (PhotoPassPullToRefreshLayout.kt:57)");
            }
            final l1.r rVarX = l1.p.x(mVarA, 0);
            int i5 = i3 >> 3;
            int i6 = (i5 & 112) | (i5 & 14) | 1769472 | ((i3 << 6) & 896);
            androidx.compose.ui.e eVar3 = eVar;
            l1.p.n(z, function0, eVar3, rVarX, (b2.e) null, v1.v.e(-1360726727, true, new Function3() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.h0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PhotoPassPullToRefreshLayoutKt.PhotoPassPullToRefreshLayout$lambda$0(rVarX, z, str, (androidx.compose.foundation.layout.v) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), v1.v.e(-1794690408, true, new Function3() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.i0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PhotoPassPullToRefreshLayoutKt.PhotoPassPullToRefreshLayout$lambda$1(function2, (androidx.compose.foundation.layout.v) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, i6, 16);
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar2 = eVar3;
        } else {
            mVarA.n();
            eVar2 = eVar;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.j0
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassPullToRefreshLayoutKt.PhotoPassPullToRefreshLayout$lambda$2(eVar2, z, function0, str, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassPullToRefreshLayout$lambda$0(l1.r rVar, boolean z, String str, androidx.compose.foundation.layout.v vVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(vVar, "$this$PullToRefreshBox");
        if ((i & 6) == 0) {
            i |= mVar.changed(vVar) ? 4 : 2;
        }
        if (mVar.e((i & 19) != 18, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1360726727, i, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassPullToRefreshLayout.<anonymous> (PhotoPassPullToRefreshLayout.kt:66)");
            }
            PhotoPassPtrHeader(rVar, z, str, vVar.h(androidx.compose.ui.e.a, b2.e.a.m()), mVar, 0, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassPullToRefreshLayout$lambda$1(Function2 function2, androidx.compose.foundation.layout.v vVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(vVar, "$this$PullToRefreshBox");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1794690408, i, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassPullToRefreshLayout.<anonymous> (PhotoPassPullToRefreshLayout.kt:74)");
            }
            function2.invoke(mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassPullToRefreshLayout$lambda$2(androidx.compose.ui.e eVar, boolean z, Function0 function0, String str, Function2 function2, int i, int i2, n1.m mVar, int i3) {
        PhotoPassPullToRefreshLayout(eVar, z, function0, str, function2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final PhotoPassPtrHeaderDimensions photoPassPtrHeaderDimensions(n1.m mVar, int i) {
        if (n1.w.P()) {
            n1.w.Y(706725985, i, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.photoPassPtrHeaderDimensions (PhotoPassPullToRefreshLayout.kt:169)");
        }
        Object objN = mVar.N();
        if (objN == n1.m.a.a()) {
            objN = new PortraitDimensions();
            mVar.G(objN);
        }
        PortraitDimensions portraitDimensions = (PortraitDimensions) objN;
        if (n1.w.P()) {
            n1.w.X();
        }
        return portraitDimensions;
    }
}
