package com.disney.wdpro.photopasslib.gallery.detail.ui.composables;

import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.gallery.detail.ui.model.DownloadProgressUiState;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassColorsKt;
import i1.jg;
import i1.va;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a1\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000e\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u000e\u0010\r\u001a\u000f\u0010\u000f\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/DownloadProgressUiState;", "state", "Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function0;", "", "onCancelClick", "DownloadProgress", "(Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/DownloadProgressUiState;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/DownloadProgressDimensions;", "downloadProgressDimensions", "(Ln1/m;I)Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/DownloadProgressDimensions;", "DownloadProgressPreview", "(Ln1/m;I)V", "DownloadProgressStartPreview", "DownloadProgressNearCompletePreview", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDownloadProgress.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadProgress.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/DownloadProgressKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,136:1\n1282#2,6:137\n1282#2,6:217\n1282#2,6:231\n87#3:143\n84#3,9:144\n94#3:230\n80#4,6:153\n87#4,3:168\n90#4,2:177\n80#4,6:190\n87#4,3:205\n90#4,2:214\n94#4:225\n94#4:229\n391#5,9:159\n400#5:179\n391#5,9:196\n400#5:216\n401#5,2:223\n401#5,2:227\n4360#6,6:171\n4360#6,6:208\n99#7:180\n96#7,9:181\n106#7:226\n113#8:237\n113#8:238\n113#8:239\n*S KotlinDebug\n*F\n+ 1 DownloadProgress.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/DownloadProgressKt\n*L\n42#1:137,6\n65#1:217,6\n106#1:231,6\n46#1:143\n46#1:144,9\n46#1:230\n46#1:153,6\n46#1:168,3\n46#1:177,2\n60#1:190,6\n60#1:205,3\n60#1:214,2\n60#1:225\n46#1:229\n46#1:159,9\n46#1:179\n60#1:196,9\n60#1:216\n60#1:223,2\n46#1:227,2\n46#1:171,6\n60#1:208,6\n60#1:180\n60#1:181,9\n60#1:226\n114#1:237\n123#1:238\n132#1:239\n*E\n"})
public final class DownloadProgressKt {
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Code duplicated, block: B:27:0x004a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0062  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x007f  */
    /* JADX WARN: Code duplicated, block: B:46:0x008c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0094  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:59:0x0107  */
    /* JADX WARN: Code duplicated, block: B:61:0x0115  */
    /* JADX WARN: Code duplicated, block: B:64:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:67:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:68:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:71:0x0215  */
    /* JADX WARN: Code duplicated, block: B:73:0x0223  */
    /* JADX WARN: Code duplicated, block: B:76:0x025f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0261  */
    /* JADX WARN: Code duplicated, block: B:80:0x0268  */
    /* JADX WARN: Code duplicated, block: B:84:0x0274  */
    /* JADX WARN: Code duplicated, block: B:87:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:89:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:92:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    public static final void DownloadProgress(@NotNull DownloadProgressUiState downloadProgressUiState, @Nullable androidx.compose.ui.e eVar, @Nullable Function0<Unit> function0, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        int i4;
        Function0<Unit> function1;
        int i5;
        boolean z;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        final Function0<Unit> function2;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        Function0<Unit> function3;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        int i6;
        int iHashCode2;
        Function0 function0A2;
        n1.m mVarA2;
        Function2 function2B2;
        boolean z2;
        Object objN;
        Object objN2;
        final DownloadProgressUiState downloadProgressUiState2 = downloadProgressUiState;
        Intrinsics.checkNotNullParameter(downloadProgressUiState2, "state");
        n1.m mVarA3 = mVar.A(-1455714253);
        if ((i & 6) == 0) {
            i3 = (mVarA3.changed(downloadProgressUiState2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 == 0) {
            if ((i & 48) == 0) {
                eVar2 = eVar;
                i3 |= mVarA3.changed(eVar2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    function1 = function0;
                    if (mVarA3.P(function1)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i3 & 147) != 146) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA3.e(z, i3 & 1)) {
                    if (i7 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i4 != 0) {
                        objN2 = mVarA3.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.s0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN2);
                        }
                        function3 = (Function0) objN2;
                    } else {
                        function3 = function1;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1455714253, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadProgress (DownloadProgress.kt:42)");
                    }
                    DownloadProgressDimensions downloadProgressDimensions = downloadProgressDimensions(mVarA3, 0);
                    androidx.compose.ui.e eVarA = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.h(eVar4, 0.0f, 1, (Object) null), DetailViewTestTags.DOWNLOAD_PROGRESS);
                    b2.e.a aVar = b2.e.a;
                    b2.e.b bVarG = aVar.g();
                    androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
                    x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(jVar.k(), bVarG, mVarA3, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF = mVarA3.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA3, eVarA);
                    z2.g.a aVar2 = z2.g.k0;
                    function0A = aVar2.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    z4.b(mVarA, d0VarA, aVar2.e());
                    z4.b(mVarA, i0VarF, aVar2.g());
                    function2B = aVar2.b();
                    if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE, aVar2.f());
                    androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                    String strAsPhotoPassGlueTextFormatted = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(e3.h.a(R.string.download_percent_text_format, mVarA3, 0), Integer.valueOf(downloadProgressUiState2.getProgress()));
                    long jA = e3.a.a(R.color.pp_white, mVarA3, 0);
                    androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.a;
                    androidx.compose.ui.e eVar5 = eVar4;
                    i6 = i3;
                    jg.j(strAsPhotoPassGlueTextFormatted, androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar3, 0.0f, 0.0f, 0.0f, downloadProgressDimensions.getPercentBottomPadding(), 7, (Object) null), DetailViewTestTags.DOWNLOAD_PROGRESS_PERCENT), jA, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, 0, 0, 262136);
                    androidx.compose.ui.e eVarH = androidx.compose.foundation.layout.i3.h(aVar3, 0.0f, 1, (Object) null);
                    x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(jVar.j(), aVar.i(), mVarA3, 48);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF2 = mVarA3.f();
                    androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA3, eVarH);
                    function0A2 = aVar2.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    z4.b(mVarA2, d0VarB, aVar2.e());
                    z4.b(mVarA2, i0VarF2, aVar2.g());
                    function2B2 = aVar2.b();
                    if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE2, aVar2.f());
                    androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
                    long jA2 = e3.a.a(R.color.pp_media_detail_progress_bar_level, mVarA3, 0);
                    long photoPassMediaDetail_DownloadProgressTrackColor = PhotoPassColorsKt.getPhotoPassMediaDetail_DownloadProgressTrackColor();
                    androidx.compose.ui.e eVarA2 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.f3.d(g3Var, aVar3, 1.0f, false, 2, (Object) null), DetailViewTestTags.DOWNLOAD_PROGRESS_BAR);
                    if ((i6 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objN = mVarA3.N();
                    if (!z2 || objN == n1.m.a.a()) {
                        downloadProgressUiState2 = downloadProgressUiState;
                        objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t0
                            public final Object invoke() {
                                return Float.valueOf(DownloadProgressKt.DownloadProgress$lambda$1$0$0$0(downloadProgressUiState2));
                            }
                        };
                        mVarA3.G(objN);
                    } else {
                        downloadProgressUiState2 = downloadProgressUiState;
                    }
                    va.p((Function0) objN, eVarA2, jA2, photoPassMediaDetail_DownloadProgressTrackColor, 0, 0.0f, (Function1) null, mVarA3, 3072, 112);
                    Function0<Unit> function4 = function3;
                    androidx.compose.foundation.d1.c(e3.d.c(R.drawable.ic_close_modal, mVarA3, 0), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.cancel_button_accessibility, mVarA3, 0)), androidx.compose.foundation.z.j(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.r(androidx.compose.foundation.layout.p2.r(aVar3, downloadProgressDimensions.getCancelStartPadding(), 0.0f, 0.0f, 0.0f, 14, (Object) null), downloadProgressDimensions.getCancelIconSize()), DetailViewTestTags.DOWNLOAD_PROGRESS_CANCEL), false, (String) null, (g3.j) null, (f0.m) null, function4, 15, (Object) null), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 0, 120);
                    mVar2 = mVarA3;
                    mVar2.i();
                    mVar2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function2 = function4;
                    eVar3 = eVar5;
                } else {
                    mVar2 = mVarA3;
                    mVar2.n();
                    eVar3 = eVar2;
                    function2 = function1;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.u0
                        public final Object invoke(Object obj, Object obj2) {
                            return DownloadProgressKt.DownloadProgress$lambda$2(downloadProgressUiState2, eVar3, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            function1 = function0;
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA3.e(z, i3 & 1)) {
                if (i7 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i4 != 0) {
                    objN2 = mVarA3.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.s0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN2);
                    }
                    function3 = (Function0) objN2;
                } else {
                    function3 = function1;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1455714253, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadProgress (DownloadProgress.kt:42)");
                }
                DownloadProgressDimensions downloadProgressDimensions2 = downloadProgressDimensions(mVarA3, 0);
                androidx.compose.ui.e eVarA3 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.h(eVar4, 0.0f, 1, (Object) null), DetailViewTestTags.DOWNLOAD_PROGRESS);
                b2.e.a aVar4 = b2.e.a;
                b2.e.b bVarG2 = aVar4.g();
                androidx.compose.foundation.layout.j jVar2 = androidx.compose.foundation.layout.j.a;
                x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(jVar2.k(), bVarG2, mVarA3, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF3 = mVarA3.f();
                androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA3, eVarA3);
                z2.g.a aVar5 = z2.g.k0;
                function0A = aVar5.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                z4.b(mVarA, d0VarA2, aVar5.e());
                z4.b(mVarA, i0VarF3, aVar5.g());
                function2B = aVar5.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE3, aVar5.f());
                androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
                String strAsPhotoPassGlueTextFormatted2 = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(e3.h.a(R.string.download_percent_text_format, mVarA3, 0), Integer.valueOf(downloadProgressUiState2.getProgress()));
                long jA3 = e3.a.a(R.color.pp_white, mVarA3, 0);
                androidx.compose.ui.e.a aVar6 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVar6 = eVar4;
                i6 = i3;
                jg.j(strAsPhotoPassGlueTextFormatted2, androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar6, 0.0f, 0.0f, 0.0f, downloadProgressDimensions2.getPercentBottomPadding(), 7, (Object) null), DetailViewTestTags.DOWNLOAD_PROGRESS_PERCENT), jA3, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, 0, 0, 262136);
                androidx.compose.ui.e eVarH2 = androidx.compose.foundation.layout.i3.h(aVar6, 0.0f, 1, (Object) null);
                x2.d0 d0VarB2 = androidx.compose.foundation.layout.c3.b(jVar2.j(), aVar4.i(), mVarA3, 48);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF4 = mVarA3.f();
                androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA3, eVarH2);
                function0A2 = aVar5.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = z4.a(mVarA3);
                z4.b(mVarA2, d0VarB2, aVar5.e());
                z4.b(mVarA2, i0VarF4, aVar5.g());
                function2B2 = aVar5.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE4, aVar5.f());
                androidx.compose.foundation.layout.g3 g3Var2 = androidx.compose.foundation.layout.g3.a;
                long jA4 = e3.a.a(R.color.pp_media_detail_progress_bar_level, mVarA3, 0);
                long photoPassMediaDetail_DownloadProgressTrackColor2 = PhotoPassColorsKt.getPhotoPassMediaDetail_DownloadProgressTrackColor();
                androidx.compose.ui.e eVarA4 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.f3.d(g3Var2, aVar6, 1.0f, false, 2, (Object) null), DetailViewTestTags.DOWNLOAD_PROGRESS_BAR);
                if ((i6 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN = mVarA3.N();
                if (z2) {
                    downloadProgressUiState2 = downloadProgressUiState;
                    objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t0
                        public final Object invoke() {
                            return Float.valueOf(DownloadProgressKt.DownloadProgress$lambda$1$0$0$0(downloadProgressUiState2));
                        }
                    };
                    mVarA3.G(objN);
                } else {
                    downloadProgressUiState2 = downloadProgressUiState;
                    objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t0
                        public final Object invoke() {
                            return Float.valueOf(DownloadProgressKt.DownloadProgress$lambda$1$0$0$0(downloadProgressUiState2));
                        }
                    };
                    mVarA3.G(objN);
                }
                va.p((Function0) objN, eVarA4, jA4, photoPassMediaDetail_DownloadProgressTrackColor2, 0, 0.0f, (Function1) null, mVarA3, 3072, 112);
                Function0<Unit> function5 = function3;
                androidx.compose.foundation.d1.c(e3.d.c(R.drawable.ic_close_modal, mVarA3, 0), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.cancel_button_accessibility, mVarA3, 0)), androidx.compose.foundation.z.j(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.r(androidx.compose.foundation.layout.p2.r(aVar6, downloadProgressDimensions2.getCancelStartPadding(), 0.0f, 0.0f, 0.0f, 14, (Object) null), downloadProgressDimensions2.getCancelIconSize()), DetailViewTestTags.DOWNLOAD_PROGRESS_CANCEL), false, (String) null, (g3.j) null, (f0.m) null, function5, 15, (Object) null), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 0, 120);
                mVar2 = mVarA3;
                mVar2.i();
                mVar2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function2 = function5;
                eVar3 = eVar6;
            } else {
                mVar2 = mVarA3;
                mVar2.n();
                eVar3 = eVar2;
                function2 = function1;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.u0
                    public final Object invoke(Object obj, Object obj2) {
                        return DownloadProgressKt.DownloadProgress$lambda$2(downloadProgressUiState2, eVar3, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        eVar2 = eVar;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                function1 = function0;
                if (mVarA3.P(function1)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA3.e(z, i3 & 1)) {
                if (i7 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i4 != 0) {
                    objN2 = mVarA3.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.s0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN2);
                    }
                    function3 = (Function0) objN2;
                } else {
                    function3 = function1;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1455714253, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadProgress (DownloadProgress.kt:42)");
                }
                DownloadProgressDimensions downloadProgressDimensions3 = downloadProgressDimensions(mVarA3, 0);
                androidx.compose.ui.e eVarA5 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.h(eVar4, 0.0f, 1, (Object) null), DetailViewTestTags.DOWNLOAD_PROGRESS);
                b2.e.a aVar7 = b2.e.a;
                b2.e.b bVarG3 = aVar7.g();
                androidx.compose.foundation.layout.j jVar3 = androidx.compose.foundation.layout.j.a;
                x2.d0 d0VarA3 = androidx.compose.foundation.layout.c0.a(jVar3.k(), bVarG3, mVarA3, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF5 = mVarA3.f();
                androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA3, eVarA5);
                z2.g.a aVar8 = z2.g.k0;
                function0A = aVar8.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                z4.b(mVarA, d0VarA3, aVar8.e());
                z4.b(mVarA, i0VarF5, aVar8.g());
                function2B = aVar8.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE5, aVar8.f());
                androidx.compose.foundation.layout.g0 g0Var3 = androidx.compose.foundation.layout.g0.a;
                String strAsPhotoPassGlueTextFormatted3 = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(e3.h.a(R.string.download_percent_text_format, mVarA3, 0), Integer.valueOf(downloadProgressUiState2.getProgress()));
                long jA5 = e3.a.a(R.color.pp_white, mVarA3, 0);
                androidx.compose.ui.e.a aVar9 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVar7 = eVar4;
                i6 = i3;
                jg.j(strAsPhotoPassGlueTextFormatted3, androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar9, 0.0f, 0.0f, 0.0f, downloadProgressDimensions3.getPercentBottomPadding(), 7, (Object) null), DetailViewTestTags.DOWNLOAD_PROGRESS_PERCENT), jA5, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, 0, 0, 262136);
                androidx.compose.ui.e eVarH3 = androidx.compose.foundation.layout.i3.h(aVar9, 0.0f, 1, (Object) null);
                x2.d0 d0VarB3 = androidx.compose.foundation.layout.c3.b(jVar3.j(), aVar7.i(), mVarA3, 48);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF6 = mVarA3.f();
                androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA3, eVarH3);
                function0A2 = aVar8.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = z4.a(mVarA3);
                z4.b(mVarA2, d0VarB3, aVar8.e());
                z4.b(mVarA2, i0VarF6, aVar8.g());
                function2B2 = aVar8.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE6, aVar8.f());
                androidx.compose.foundation.layout.g3 g3Var3 = androidx.compose.foundation.layout.g3.a;
                long jA6 = e3.a.a(R.color.pp_media_detail_progress_bar_level, mVarA3, 0);
                long photoPassMediaDetail_DownloadProgressTrackColor3 = PhotoPassColorsKt.getPhotoPassMediaDetail_DownloadProgressTrackColor();
                androidx.compose.ui.e eVarA6 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.f3.d(g3Var3, aVar9, 1.0f, false, 2, (Object) null), DetailViewTestTags.DOWNLOAD_PROGRESS_BAR);
                if ((i6 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN = mVarA3.N();
                if (z2) {
                    downloadProgressUiState2 = downloadProgressUiState;
                    objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t0
                        public final Object invoke() {
                            return Float.valueOf(DownloadProgressKt.DownloadProgress$lambda$1$0$0$0(downloadProgressUiState2));
                        }
                    };
                    mVarA3.G(objN);
                } else {
                    downloadProgressUiState2 = downloadProgressUiState;
                    objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t0
                        public final Object invoke() {
                            return Float.valueOf(DownloadProgressKt.DownloadProgress$lambda$1$0$0$0(downloadProgressUiState2));
                        }
                    };
                    mVarA3.G(objN);
                }
                va.p((Function0) objN, eVarA6, jA6, photoPassMediaDetail_DownloadProgressTrackColor3, 0, 0.0f, (Function1) null, mVarA3, 3072, 112);
                Function0<Unit> function6 = function3;
                androidx.compose.foundation.d1.c(e3.d.c(R.drawable.ic_close_modal, mVarA3, 0), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.cancel_button_accessibility, mVarA3, 0)), androidx.compose.foundation.z.j(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.r(androidx.compose.foundation.layout.p2.r(aVar9, downloadProgressDimensions3.getCancelStartPadding(), 0.0f, 0.0f, 0.0f, 14, (Object) null), downloadProgressDimensions3.getCancelIconSize()), DetailViewTestTags.DOWNLOAD_PROGRESS_CANCEL), false, (String) null, (g3.j) null, (f0.m) null, function6, 15, (Object) null), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 0, 120);
                mVar2 = mVarA3;
                mVar2.i();
                mVar2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function2 = function6;
                eVar3 = eVar7;
            } else {
                mVar2 = mVarA3;
                mVar2.n();
                eVar3 = eVar2;
                function2 = function1;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.u0
                    public final Object invoke(Object obj, Object obj2) {
                        return DownloadProgressKt.DownloadProgress$lambda$2(downloadProgressUiState2, eVar3, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function1 = function0;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA3.e(z, i3 & 1)) {
            if (i7 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (i4 != 0) {
                objN2 = mVarA3.N();
                if (objN2 == n1.m.a.a()) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.s0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA3.G(objN2);
                }
                function3 = (Function0) objN2;
            } else {
                function3 = function1;
            }
            if (n1.w.P()) {
                n1.w.Y(-1455714253, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadProgress (DownloadProgress.kt:42)");
            }
            DownloadProgressDimensions downloadProgressDimensions4 = downloadProgressDimensions(mVarA3, 0);
            androidx.compose.ui.e eVarA7 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.h(eVar4, 0.0f, 1, (Object) null), DetailViewTestTags.DOWNLOAD_PROGRESS);
            b2.e.a aVar10 = b2.e.a;
            b2.e.b bVarG4 = aVar10.g();
            androidx.compose.foundation.layout.j jVar4 = androidx.compose.foundation.layout.j.a;
            x2.d0 d0VarA4 = androidx.compose.foundation.layout.c0.a(jVar4.k(), bVarG4, mVarA3, 48);
            iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
            n1.i0 i0VarF7 = mVarA3.f();
            androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA3, eVarA7);
            z2.g.a aVar11 = z2.g.k0;
            function0A = aVar11.a();
            if (mVarA3.B() == null) {
                n1.h.d();
            }
            mVarA3.k();
            if (mVarA3.z()) {
                mVarA3.T(function0A);
            } else {
                mVarA3.g();
            }
            mVarA = z4.a(mVarA3);
            z4.b(mVarA, d0VarA4, aVar11.e());
            z4.b(mVarA, i0VarF7, aVar11.g());
            function2B = aVar11.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE7, aVar11.f());
            androidx.compose.foundation.layout.g0 g0Var4 = androidx.compose.foundation.layout.g0.a;
            String strAsPhotoPassGlueTextFormatted4 = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(e3.h.a(R.string.download_percent_text_format, mVarA3, 0), Integer.valueOf(downloadProgressUiState2.getProgress()));
            long jA7 = e3.a.a(R.color.pp_white, mVarA3, 0);
            androidx.compose.ui.e.a aVar12 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVar8 = eVar4;
            i6 = i3;
            jg.j(strAsPhotoPassGlueTextFormatted4, androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar12, 0.0f, 0.0f, 0.0f, downloadProgressDimensions4.getPercentBottomPadding(), 7, (Object) null), DetailViewTestTags.DOWNLOAD_PROGRESS_PERCENT), jA7, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, 0, 0, 262136);
            androidx.compose.ui.e eVarH4 = androidx.compose.foundation.layout.i3.h(aVar12, 0.0f, 1, (Object) null);
            x2.d0 d0VarB4 = androidx.compose.foundation.layout.c3.b(jVar4.j(), aVar10.i(), mVarA3, 48);
            iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
            n1.i0 i0VarF8 = mVarA3.f();
            androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA3, eVarH4);
            function0A2 = aVar11.a();
            if (mVarA3.B() == null) {
                n1.h.d();
            }
            mVarA3.k();
            if (mVarA3.z()) {
                mVarA3.T(function0A2);
            } else {
                mVarA3.g();
            }
            mVarA2 = z4.a(mVarA3);
            z4.b(mVarA2, d0VarB4, aVar11.e());
            z4.b(mVarA2, i0VarF8, aVar11.g());
            function2B2 = aVar11.b();
            if (mVarA2.z()) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            } else {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE8, aVar11.f());
            androidx.compose.foundation.layout.g3 g3Var4 = androidx.compose.foundation.layout.g3.a;
            long jA8 = e3.a.a(R.color.pp_media_detail_progress_bar_level, mVarA3, 0);
            long photoPassMediaDetail_DownloadProgressTrackColor4 = PhotoPassColorsKt.getPhotoPassMediaDetail_DownloadProgressTrackColor();
            androidx.compose.ui.e eVarA8 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.f3.d(g3Var4, aVar12, 1.0f, false, 2, (Object) null), DetailViewTestTags.DOWNLOAD_PROGRESS_BAR);
            if ((i6 & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objN = mVarA3.N();
            if (z2) {
                downloadProgressUiState2 = downloadProgressUiState;
                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t0
                    public final Object invoke() {
                        return Float.valueOf(DownloadProgressKt.DownloadProgress$lambda$1$0$0$0(downloadProgressUiState2));
                    }
                };
                mVarA3.G(objN);
            } else {
                downloadProgressUiState2 = downloadProgressUiState;
                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t0
                    public final Object invoke() {
                        return Float.valueOf(DownloadProgressKt.DownloadProgress$lambda$1$0$0$0(downloadProgressUiState2));
                    }
                };
                mVarA3.G(objN);
            }
            va.p((Function0) objN, eVarA8, jA8, photoPassMediaDetail_DownloadProgressTrackColor4, 0, 0.0f, (Function1) null, mVarA3, 3072, 112);
            Function0<Unit> function7 = function3;
            androidx.compose.foundation.d1.c(e3.d.c(R.drawable.ic_close_modal, mVarA3, 0), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.cancel_button_accessibility, mVarA3, 0)), androidx.compose.foundation.z.j(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.r(androidx.compose.foundation.layout.p2.r(aVar12, downloadProgressDimensions4.getCancelStartPadding(), 0.0f, 0.0f, 0.0f, 14, (Object) null), downloadProgressDimensions4.getCancelIconSize()), DetailViewTestTags.DOWNLOAD_PROGRESS_CANCEL), false, (String) null, (g3.j) null, (f0.m) null, function7, 15, (Object) null), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 0, 120);
            mVar2 = mVarA3;
            mVar2.i();
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            function2 = function7;
            eVar3 = eVar8;
        } else {
            mVar2 = mVarA3;
            mVar2.n();
            eVar3 = eVar2;
            function2 = function1;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.u0
                public final Object invoke(Object obj, Object obj2) {
                    return DownloadProgressKt.DownloadProgress$lambda$2(downloadProgressUiState2, eVar3, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float DownloadProgress$lambda$1$0$0$0(DownloadProgressUiState downloadProgressUiState) {
        return downloadProgressUiState.getProgress() / 100.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DownloadProgress$lambda$2(DownloadProgressUiState downloadProgressUiState, androidx.compose.ui.e eVar, Function0 function0, int i, int i2, n1.m mVar, int i3) {
        DownloadProgress(downloadProgressUiState, eVar, function0, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void DownloadProgressNearCompletePreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1358045259);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1358045259, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadProgressNearCompletePreview (DownloadProgress.kt:129)");
            }
            DownloadProgress(new DownloadProgressUiState(97), androidx.compose.foundation.layout.p2.n(androidx.compose.ui.e.a, x3.h.h(16)), null, mVarA, 48, 4);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.q0
                public final Object invoke(Object obj, Object obj2) {
                    return DownloadProgressKt.DownloadProgressNearCompletePreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DownloadProgressNearCompletePreview$lambda$0(int i, n1.m mVar, int i2) {
        DownloadProgressNearCompletePreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void DownloadProgressPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1565584362);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1565584362, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadProgressPreview (DownloadProgress.kt:111)");
            }
            DownloadProgress(new DownloadProgressUiState(42), androidx.compose.foundation.layout.p2.n(androidx.compose.ui.e.a, x3.h.h(16)), null, mVarA, 48, 4);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.r0
                public final Object invoke(Object obj, Object obj2) {
                    return DownloadProgressKt.DownloadProgressPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DownloadProgressPreview$lambda$0(int i, n1.m mVar, int i2) {
        DownloadProgressPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void DownloadProgressStartPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-374783482);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-374783482, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadProgressStartPreview (DownloadProgress.kt:120)");
            }
            DownloadProgress(new DownloadProgressUiState(0), androidx.compose.foundation.layout.p2.n(androidx.compose.ui.e.a, x3.h.h(16)), null, mVarA, 48, 4);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.p0
                public final Object invoke(Object obj, Object obj2) {
                    return DownloadProgressKt.DownloadProgressStartPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DownloadProgressStartPreview$lambda$0(int i, n1.m mVar, int i2) {
        DownloadProgressStartPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final DownloadProgressDimensions downloadProgressDimensions(n1.m mVar, int i) {
        if (n1.w.P()) {
            n1.w.Y(1387985729, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.downloadProgressDimensions (DownloadProgress.kt:105)");
        }
        Object objN = mVar.N();
        if (objN == n1.m.a.a()) {
            objN = new DownloadProgressPortraitDimensions();
            mVar.G(objN);
        }
        DownloadProgressPortraitDimensions downloadProgressPortraitDimensions = (DownloadProgressPortraitDimensions) objN;
        if (n1.w.P()) {
            n1.w.X();
        }
        return downloadProgressPortraitDimensions;
    }
}
