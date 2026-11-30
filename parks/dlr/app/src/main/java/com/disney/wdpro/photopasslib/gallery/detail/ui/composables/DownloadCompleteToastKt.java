package com.disney.wdpro.photopasslib.gallery.detail.ui.composables;

import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassColorsKt;
import i1.jg;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a)\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\n\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function0;", "", "onDismissClick", "DownloadCompleteToast", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/DownloadCompleteToastDimensions;", "downloadCompleteToastDimensions", "(Ln1/m;I)Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/DownloadCompleteToastDimensions;", "DownloadCompleteToastPreview", "(Ln1/m;I)V", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDownloadCompleteToast.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadCompleteToast.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/DownloadCompleteToastKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,112:1\n1282#2,6:113\n1282#2,6:160\n99#3:119\n96#3,9:120\n106#3:159\n80#4,6:129\n87#4,3:144\n90#4,2:153\n94#4:158\n391#5,9:135\n400#5,3:155\n4360#6,6:147\n*S KotlinDebug\n*F\n+ 1 DownloadCompleteToast.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/DownloadCompleteToastKt\n*L\n39#1:113,6\n103#1:160,6\n44#1:119\n44#1:120,9\n44#1:159\n44#1:129,6\n44#1:144,3\n44#1:153,2\n44#1:158\n44#1:135,9\n44#1:155,3\n44#1:147,6\n*E\n"})
public final class DownloadCompleteToastKt {
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x005b  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:36:0x006e  */
    /* JADX WARN: Code duplicated, block: B:38:0x007b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0083  */
    /* JADX WARN: Code duplicated, block: B:44:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:53:0x0128  */
    /* JADX WARN: Code duplicated, block: B:56:0x0214  */
    /* JADX WARN: Code duplicated, block: B:58:0x021c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0225  */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    public static final void DownloadCompleteToast(@Nullable androidx.compose.ui.e eVar, @Nullable Function0<Unit> function0, @Nullable n1.m mVar, final int i, final int i2) {
        final androidx.compose.ui.e eVar2;
        int i3;
        final Function0<Unit> function1;
        boolean z;
        w3 w3VarC;
        androidx.compose.ui.e eVar3;
        Function0<Unit> function2;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        Object objN;
        n1.m mVarA2 = mVar.A(-343841095);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = i | (mVarA2.changed(eVar2) ? 4 : 2);
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                function1 = function0;
                i3 |= mVarA2.P(function1) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i4 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    objN = mVarA2.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.n0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN);
                    }
                    function2 = (Function0) objN;
                } else {
                    function2 = function1;
                }
                if (n1.w.P()) {
                    n1.w.Y(-343841095, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadCompleteToast (DownloadCompleteToast.kt:39)");
                }
                DownloadCompleteToastDimensions downloadCompleteToastDimensions = downloadCompleteToastDimensions(mVarA2, 0);
                o0.g gVarD = o0.h.d(downloadCompleteToastDimensions.getCornerRadius());
                androidx.compose.ui.e eVarN = androidx.compose.foundation.layout.p2.n(androidx.compose.foundation.m.h(androidx.compose.foundation.h.c(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.E(eVar3, (b2.e.b) null, false, 3, (Object) null), DetailViewTestTags.DOWNLOAD_COMPLETE_TOAST), PhotoPassColorsKt.getPhotoPassMediaDetail_DownloadCompleteToastBackgroundColor(), gVarD), downloadCompleteToastDimensions.getBorderWidth(), PhotoPassColorsKt.getPhotoPassMediaDetail_DownloadCompleteToastBorderColor(), gVarD), downloadCompleteToastDimensions.getContentPadding());
                x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA2, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarN);
                z2.g.a aVar = z2.g.k0;
                function0A = aVar.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarB, aVar.e());
                z4.b(mVarA, i0VarF, aVar.g());
                function2B = aVar.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar.f());
                androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
                l2.d dVarC = e3.d.c(R.drawable.ic_checkmark, mVarA2, 0);
                androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVar4 = eVar3;
                androidx.compose.foundation.d1.c(dVarC, (String) null, androidx.compose.foundation.layout.i3.r(aVar2, downloadCompleteToastDimensions.getCheckmarkSize()), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA2, 48, 120);
                jg.j(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.download_complete, mVarA2, 0)), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.p(aVar2, downloadCompleteToastDimensions.getTextPadding(), 0.0f, 2, (Object) null), DetailViewTestTags.DOWNLOAD_COMPLETE_TOAST_MESSAGE), PhotoPassColorsKt.getPhotoPassMediaDetail_DownloadCompleteToastContentColor(), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA2, 384, 0, 262136);
                mVarA2 = mVarA2;
                Function0<Unit> function3 = function2;
                androidx.compose.foundation.d1.c(e3.d.c(R.drawable.ic_close_modal, mVarA2, 0), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_header_close, mVarA2, 0)), androidx.compose.foundation.z.j(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.r(aVar2, downloadCompleteToastDimensions.getDismissIconSize()), DetailViewTestTags.DOWNLOAD_COMPLETE_TOAST_DISMISS), false, (String) null, (g3.j) null, (f0.m) null, function3, 15, (Object) null), (b2.e) null, (x2.h) null, 0.0f, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, PhotoPassColorsKt.getPhotoPassMediaDetail_DownloadCompleteToastContentColor(), 0, 2, (Object) null), mVarA2, 1572864, 56);
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function1 = function3;
                eVar2 = eVar4;
            } else {
                mVarA2.n();
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.o0
                    public final Object invoke(Object obj, Object obj2) {
                        return DownloadCompleteToastKt.DownloadCompleteToast$lambda$2(eVar2, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        function1 = function0;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i3 & 1)) {
            if (i4 != 0) {
                eVar3 = androidx.compose.ui.e.a;
            } else {
                eVar3 = eVar2;
            }
            if (i5 != 0) {
                objN = mVarA2.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.n0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA2.G(objN);
                }
                function2 = (Function0) objN;
            } else {
                function2 = function1;
            }
            if (n1.w.P()) {
                n1.w.Y(-343841095, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadCompleteToast (DownloadCompleteToast.kt:39)");
            }
            DownloadCompleteToastDimensions downloadCompleteToastDimensions2 = downloadCompleteToastDimensions(mVarA2, 0);
            o0.g gVarD2 = o0.h.d(downloadCompleteToastDimensions2.getCornerRadius());
            androidx.compose.ui.e eVarN2 = androidx.compose.foundation.layout.p2.n(androidx.compose.foundation.m.h(androidx.compose.foundation.h.c(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.E(eVar3, (b2.e.b) null, false, 3, (Object) null), DetailViewTestTags.DOWNLOAD_COMPLETE_TOAST), PhotoPassColorsKt.getPhotoPassMediaDetail_DownloadCompleteToastBackgroundColor(), gVarD2), downloadCompleteToastDimensions2.getBorderWidth(), PhotoPassColorsKt.getPhotoPassMediaDetail_DownloadCompleteToastBorderColor(), gVarD2), downloadCompleteToastDimensions2.getContentPadding());
            x2.d0 d0VarB2 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA2, 48);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarN2);
            z2.g.a aVar3 = z2.g.k0;
            function0A = aVar3.a();
            if (mVarA2.B() == null) {
                n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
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
            androidx.compose.foundation.layout.g3 g3Var2 = androidx.compose.foundation.layout.g3.a;
            l2.d dVarC2 = e3.d.c(R.drawable.ic_checkmark, mVarA2, 0);
            androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVar5 = eVar3;
            androidx.compose.foundation.d1.c(dVarC2, (String) null, androidx.compose.foundation.layout.i3.r(aVar4, downloadCompleteToastDimensions2.getCheckmarkSize()), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA2, 48, 120);
            jg.j(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.download_complete, mVarA2, 0)), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.p(aVar4, downloadCompleteToastDimensions2.getTextPadding(), 0.0f, 2, (Object) null), DetailViewTestTags.DOWNLOAD_COMPLETE_TOAST_MESSAGE), PhotoPassColorsKt.getPhotoPassMediaDetail_DownloadCompleteToastContentColor(), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA2, 384, 0, 262136);
            mVarA2 = mVarA2;
            Function0<Unit> function4 = function2;
            androidx.compose.foundation.d1.c(e3.d.c(R.drawable.ic_close_modal, mVarA2, 0), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_header_close, mVarA2, 0)), androidx.compose.foundation.z.j(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.r(aVar4, downloadCompleteToastDimensions2.getDismissIconSize()), DetailViewTestTags.DOWNLOAD_COMPLETE_TOAST_DISMISS), false, (String) null, (g3.j) null, (f0.m) null, function4, 15, (Object) null), (b2.e) null, (x2.h) null, 0.0f, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, PhotoPassColorsKt.getPhotoPassMediaDetail_DownloadCompleteToastContentColor(), 0, 2, (Object) null), mVarA2, 1572864, 56);
            mVarA2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            function1 = function4;
            eVar2 = eVar5;
        } else {
            mVarA2.n();
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.o0
                public final Object invoke(Object obj, Object obj2) {
                    return DownloadCompleteToastKt.DownloadCompleteToast$lambda$2(eVar2, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DownloadCompleteToast$lambda$2(androidx.compose.ui.e eVar, Function0 function0, int i, int i2, n1.m mVar, int i3) {
        DownloadCompleteToast(eVar, function0, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void DownloadCompleteToastPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(326422356);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(326422356, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadCompleteToastPreview (DownloadCompleteToast.kt:108)");
            }
            DownloadCompleteToast(null, null, mVarA, 0, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.m0
                public final Object invoke(Object obj, Object obj2) {
                    return DownloadCompleteToastKt.DownloadCompleteToastPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DownloadCompleteToastPreview$lambda$0(int i, n1.m mVar, int i2) {
        DownloadCompleteToastPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final DownloadCompleteToastDimensions downloadCompleteToastDimensions(n1.m mVar, int i) {
        if (n1.w.P()) {
            n1.w.Y(-2035280628, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.downloadCompleteToastDimensions (DownloadCompleteToast.kt:102)");
        }
        Object objN = mVar.N();
        if (objN == n1.m.a.a()) {
            objN = new DownloadCompleteToastPortraitDimensions();
            mVar.G(objN);
        }
        DownloadCompleteToastPortraitDimensions downloadCompleteToastPortraitDimensions = (DownloadCompleteToastPortraitDimensions) objN;
        if (n1.w.P()) {
            n1.w.X();
        }
        return downloadCompleteToastPortraitDimensions;
    }
}
