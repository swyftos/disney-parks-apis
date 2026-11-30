package com.disney.wdpro.photopasslib.gallery.detail.ui;

import a0.v2;
import android.content.res.Configuration;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f2;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.x2;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.common.ui.PhotoPassModalUIState;
import com.disney.wdpro.photopasslib.common.ui.SheetDragHandleKt;
import com.disney.wdpro.photopasslib.common.ui.TextWithIconKt;
import com.disney.wdpro.photopasslib.common.ui.TextWithIconProperties;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaItemUI;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaType;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.dashboard.PhotoPassDashboardManagerImpl;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassColorsKt;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassTheme;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import d0.g2;
import d0.j1;
import i1.c1;
import i1.d1;
import i1.g1;
import i1.id;
import i1.jg;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.b3;
import n1.i4;
import n1.j4;
import n1.v4;
import n1.w3;
import n1.z0;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a|\u0010!\u001a\u00020\u0002*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0016\u001a\u00020\u00152A\u0010 \u001a=\u0012\u0004\u0012\u00020\u0018\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00020\u0017¢\u0006\u0002\b\u001fH\u0007¢\u0006\u0004\b!\u0010\"\u001a\u0017\u0010#\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b#\u0010$\u001a\u0017\u0010%\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b%\u0010$\u001a\u0017\u0010&\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b&\u0010$\u001a\u001f\u0010(\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0005H\u0007¢\u0006\u0004\b(\u0010)\u001a\u000f\u0010*\u001a\u00020\u0002H\u0007¢\u0006\u0004\b*\u0010+\u001a\u000f\u0010,\u001a\u00020\u0002H\u0007¢\u0006\u0004\b,\u0010+¨\u0006/²\u0006\u0014\u0010.\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010-8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0011\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/detail/ui/DetailActivityViewModel;", "mediaDetailActivityViewModel", "", "MediaDetailMetaDataScreen", "(Lcom/disney/wdpro/photopasslib/gallery/detail/ui/DetailActivityViewModel;Ln1/m;I)V", "", "text", "Title", "(Ljava/lang/String;Ln1/m;I)V", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;", "mediaItem", "SheetOrientationHandler", "(Lcom/disney/wdpro/photopasslib/gallery/detail/ui/DetailActivityViewModel;Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;Ln1/m;I)V", "Landroidx/compose/foundation/layout/v;", "", "orientation", "", "drawerVisibilityState", "Ld0/l;", "Li1/id;", "swipeState", "Ld0/w0;", "flingBehavior", "Lkotlin/Function3;", "Lz/e;", "Landroidx/compose/ui/e;", "Lkotlin/ParameterName;", "name", "modifier", "Lo0/g;", "shape", "Lkotlin/ExtensionFunctionType;", "content", "AnimatedVisibilityOrientationHandler", "(Landroidx/compose/foundation/layout/v;IZLd0/l;Ld0/w0;Lkotlin/jvm/functions/Function5;Ln1/m;I)V", "SheetPortrait", "(Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;Ln1/m;I)V", "SheetLandscape", "SheetContent", "accessibilityId", "TextContent", "(Ljava/lang/String;Ljava/lang/String;Ln1/m;I)V", "SheetPortraitPreview", "(Ln1/m;I)V", "SheetLandscapePreview", "Lcom/disney/wdpro/photopasslib/common/ui/PhotoPassModalUIState;", "mediaMetaDataModalState", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediaDetailMetaDataScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaDetailMetaDataScreen.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/MediaDetailMetaDataScreenKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 12 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 13 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 14 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,342:1\n70#2:343\n66#2,10:344\n77#2:384\n70#2:428\n67#2,9:429\n77#2:468\n80#3,6:354\n87#3,3:369\n90#3,2:378\n94#3:383\n80#3,6:438\n87#3,3:453\n90#3,2:462\n94#3:467\n80#3,6:491\n87#3,3:506\n90#3,2:515\n94#3:520\n80#3,6:532\n87#3,3:547\n90#3,2:556\n94#3:562\n80#3,6:573\n87#3,3:588\n90#3,2:597\n94#3:602\n391#4,9:360\n400#4,3:380\n391#4,9:444\n400#4,3:464\n391#4,9:497\n400#4,3:517\n391#4,9:538\n400#4:558\n401#4,2:560\n391#4,9:579\n400#4,3:599\n4360#5,6:372\n4360#5,6:456\n4360#5,6:509\n4360#5,6:550\n4360#5,6:591\n75#6:385\n1282#7,6:386\n1282#7,6:392\n1282#7,6:398\n1282#7,6:404\n1282#7,6:410\n1282#7,6:416\n1282#7,6:422\n1282#7,6:469\n1282#7,6:475\n1282#7,6:608\n1282#7,6:619\n87#8:481\n84#8,9:482\n94#8:521\n87#8:564\n85#8,8:565\n94#8:603\n99#9:522\n96#9,9:523\n106#9:563\n113#10:559\n113#10:614\n113#10:615\n113#10:625\n113#10:626\n85#11:604\n85#11:605\n117#11,2:606\n1#12:616\n32#13:617\n32#13:627\n80#14:618\n80#14:628\n*S KotlinDebug\n*F\n+ 1 MediaDetailMetaDataScreen.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/MediaDetailMetaDataScreenKt\n*L\n91#1:343\n91#1:344,10\n91#1:384\n147#1:428\n147#1:429,9\n147#1:468\n91#1:354,6\n91#1:369,3\n91#1:378,2\n91#1:383\n147#1:438,6\n147#1:453,3\n147#1:462,2\n147#1:467\n251#1:491,6\n251#1:506,3\n251#1:515,2\n251#1:520\n268#1:532,6\n268#1:547,3\n268#1:556,2\n268#1:562\n286#1:573,6\n286#1:588,3\n286#1:597,2\n286#1:602\n91#1:360,9\n91#1:380,3\n147#1:444,9\n147#1:464,3\n251#1:497,9\n251#1:517,3\n268#1:538,9\n268#1:558\n268#1:560,2\n286#1:579,9\n286#1:599,3\n91#1:372,6\n147#1:456,6\n251#1:509,6\n268#1:550,6\n286#1:591,6\n113#1:385\n116#1:386,6\n117#1:392,6\n125#1:398,6\n130#1:404,6\n134#1:410,6\n136#1:416,6\n145#1:422,6\n178#1:469,6\n216#1:475,6\n188#1:608,6\n230#1:619,6\n251#1:481\n251#1:482,9\n251#1:521\n286#1:564\n286#1:565,8\n286#1:603\n268#1:522\n268#1:523,9\n268#1:563\n279#1:559\n202#1:614\n204#1:615\n240#1:625\n241#1:626\n83#1:604\n134#1:605\n134#1:606,2\n188#1:617\n230#1:627\n188#1:618\n230#1:628\n*E\n"})
public final class MediaDetailMetaDataScreenKt {
    public static final void AnimatedVisibilityOrientationHandler(@NotNull final androidx.compose.foundation.layout.v vVar, final int i, final boolean z, @NotNull final d0.l<id> lVar, @NotNull final d0.w0 w0Var, @NotNull final Function5<? super z.e, ? super androidx.compose.ui.e, ? super o0.g, ? super n1.m, ? super Integer, Unit> function5, @Nullable n1.m mVar, final int i2) {
        int i3;
        boolean z2;
        Intrinsics.checkNotNullParameter(vVar, "<this>");
        Intrinsics.checkNotNullParameter(lVar, "swipeState");
        Intrinsics.checkNotNullParameter(w0Var, "flingBehavior");
        Intrinsics.checkNotNullParameter(function5, "content");
        n1.m mVarA = mVar.A(155615947);
        if ((i2 & 6) == 0) {
            i3 = (mVarA.changed(vVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= mVarA.w(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            z2 = z;
            i3 |= mVarA.t(z2) ? 256 : 128;
        } else {
            z2 = z;
        }
        if ((i2 & 3072) == 0) {
            i3 |= mVarA.changed(lVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= mVarA.changed(w0Var) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i3 |= mVarA.P(function5) ? 131072 : 65536;
        }
        if (mVarA.e((74899 & i3) != 74898, i3 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(155615947, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.AnimatedVisibilityOrientationHandler (MediaDetailMetaDataScreen.kt:171)");
            }
            if (i != 1) {
                if (i != 2) {
                    mVarA.s(1676943383);
                } else {
                    mVarA.s(1687284177);
                    androidx.compose.ui.e eVarH = vVar.h(androidx.compose.ui.e.a, b2.e.a.f());
                    v2 v2VarL = a0.l.l(PhotoPassDashboardManagerImpl.DASHBOARD_BITMAP_HEIGHT, 0, a0.g0.d(), 2, (Object) null);
                    Object objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.g
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(MediaDetailMetaDataScreenKt.AnimatedVisibilityOrientationHandler$lambda$2$0(((Integer) obj).intValue()));
                            }
                        };
                        mVarA.G(objN);
                    }
                    z.d.g(z2, eVarH, androidx.compose.animation.f.A(v2VarL, (Function1) objN), (androidx.compose.animation.j) null, (String) null, v1.v.e(1914035332, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.h
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return MediaDetailMetaDataScreenKt.AnimatedVisibilityOrientationHandler$lambda$3(function5, lVar, w0Var, (z.e) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i3 >> 6) & 14) | 196608, 24);
                }
                mVarA.q();
            } else {
                mVarA.s(1685408894);
                androidx.compose.ui.e eVarH2 = vVar.h(androidx.compose.ui.e.a, b2.e.a.b());
                v2 v2VarL2 = a0.l.l(PhotoPassDashboardManagerImpl.DASHBOARD_BITMAP_HEIGHT, 0, a0.g0.d(), 2, (Object) null);
                Object objN2 = mVarA.N();
                if (objN2 == n1.m.a.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.e
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(MediaDetailMetaDataScreenKt.AnimatedVisibilityOrientationHandler$lambda$0$0(((Integer) obj).intValue()));
                        }
                    };
                    mVarA.G(objN2);
                }
                z.d.g(z, eVarH2, androidx.compose.animation.f.C(v2VarL2, (Function1) objN2), (androidx.compose.animation.j) null, (String) null, v1.v.e(-1905733861, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.f
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return MediaDetailMetaDataScreenKt.AnimatedVisibilityOrientationHandler$lambda$1(function5, lVar, w0Var, (z.e) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, ((i3 >> 6) & 14) | 196608, 24);
                mVarA.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.i
                public final Object invoke(Object obj, Object obj2) {
                    return MediaDetailMetaDataScreenKt.AnimatedVisibilityOrientationHandler$lambda$4(vVar, i, z, lVar, w0Var, function5, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int AnimatedVisibilityOrientationHandler$lambda$0$0(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnimatedVisibilityOrientationHandler$lambda$1(Function5 function5, final d0.l lVar, d0.w0 w0Var, z.e eVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
        if (n1.w.P()) {
            n1.w.Y(-1905733861, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.AnimatedVisibilityOrientationHandler.<anonymous> (MediaDetailMetaDataScreen.kt:183)");
        }
        androidx.compose.ui.e eVarI = i3.i(i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), e3.e.a(R.dimen.pp_detail_meta_data_modal_sheet_size, mVar, 0));
        boolean zChanged = mVar.changed(lVar);
        Object objN = mVar.N();
        if (zChanged || objN == n1.m.a.a()) {
            objN = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.u
                public final Object invoke(Object obj) {
                    return MediaDetailMetaDataScreenKt.AnimatedVisibilityOrientationHandler$lambda$1$0$0(lVar, (x3.d) obj);
                }
            };
            mVar.G(objN);
        }
        float f = 0;
        function5.invoke(eVar, PhotoPassExtensionsUtils.m475shadowsBh4DkE(androidx.compose.foundation.gestures.a.r(f2.c(eVarI, (Function1) objN), lVar, j1.Vertical, false, (f0.m) null, (OverscrollEffect) null, w0Var, 28, (Object) null), (112 & 1) != 0 ? androidx.compose.ui.graphics.i0.b.a() : PhotoPassColorsKt.getPhotoPassMediaDetail_ShadowContent(), (112 & 2) != 0 ? x3.h.h(0) : e3.e.a(R.dimen.pp_detail_meta_data_modal_sheet_corner_radius, mVar, 0), (112 & 4) != 0 ? x3.h.h(0) : e3.e.a(R.dimen.pp_detail_meta_data_shadow_blur, mVar, 0), (112 & 8) != 0 ? x3.h.h(0) : e3.e.a(R.dimen.pp_detail_meta_data_shadow_offset, mVar, 0), (112 & PhotoPassExtensionsUtils.PHOTO_PASS_CODE_MAX_LENGTH) != 0 ? x3.h.h(0) : 0.0f, (112 & 32) != 0 ? x3.h.h(0.0f) : 0.0f, (112 & 64) != 0 ? androidx.compose.ui.e.a : null), o0.h.e(e3.e.a(R.dimen.pp_detail_meta_data_modal_sheet_corner_radius, mVar, 0), e3.e.a(R.dimen.pp_detail_meta_data_modal_sheet_corner_radius, mVar, 0), x3.h.h(f), x3.h.h(f)), mVar, Integer.valueOf(i & 14));
        if (n1.w.P()) {
            n1.w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x3.n AnimatedVisibilityOrientationHandler$lambda$1$0$0(d0.l lVar, x3.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$offset");
        Float fValueOf = Float.valueOf(lVar.u());
        if (Float.isNaN(fValueOf.floatValue())) {
            fValueOf = null;
        }
        return x3.n.c(x3.n.d((((long) (fValueOf != null ? (int) fValueOf.floatValue() : 0)) & 4294967295L) | (((long) 0) << 32)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int AnimatedVisibilityOrientationHandler$lambda$2$0(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnimatedVisibilityOrientationHandler$lambda$3(Function5 function5, final d0.l lVar, d0.w0 w0Var, z.e eVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
        if (n1.w.P()) {
            n1.w.Y(1914035332, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.AnimatedVisibilityOrientationHandler.<anonymous> (MediaDetailMetaDataScreen.kt:220)");
        }
        androidx.compose.ui.e eVarR = androidx.compose.foundation.gestures.a.r(i3.w(i3.d(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), e3.e.a(R.dimen.pp_detail_meta_data_modal_sheet_size, mVar, 0)), lVar, j1.Horizontal, false, (f0.m) null, (OverscrollEffect) null, w0Var, 28, (Object) null);
        boolean zChanged = mVar.changed(lVar);
        Object objN = mVar.N();
        if (zChanged || objN == n1.m.a.a()) {
            objN = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.b
                public final Object invoke(Object obj) {
                    return MediaDetailMetaDataScreenKt.AnimatedVisibilityOrientationHandler$lambda$3$0$0(lVar, (x3.d) obj);
                }
            };
            mVar.G(objN);
        }
        float f = 0;
        function5.invoke(eVar, PhotoPassExtensionsUtils.m475shadowsBh4DkE(f2.c(eVarR, (Function1) objN), (112 & 1) != 0 ? androidx.compose.ui.graphics.i0.b.a() : PhotoPassColorsKt.getPhotoPassMediaDetail_ShadowContent(), (112 & 2) != 0 ? x3.h.h(0) : e3.e.a(R.dimen.pp_detail_meta_data_modal_sheet_corner_radius, mVar, 0), (112 & 4) != 0 ? x3.h.h(0) : e3.e.a(R.dimen.pp_detail_meta_data_shadow_blur, mVar, 0), (112 & 8) != 0 ? x3.h.h(0) : 0.0f, (112 & PhotoPassExtensionsUtils.PHOTO_PASS_CODE_MAX_LENGTH) != 0 ? x3.h.h(0) : e3.e.a(R.dimen.pp_detail_meta_data_shadow_offset, mVar, 0), (112 & 32) != 0 ? x3.h.h(0.0f) : 0.0f, (112 & 64) != 0 ? androidx.compose.ui.e.a : null), o0.h.e(e3.e.a(R.dimen.pp_detail_meta_data_modal_sheet_corner_radius, mVar, 0), x3.h.h(f), x3.h.h(f), e3.e.a(R.dimen.pp_detail_meta_data_modal_sheet_corner_radius, mVar, 0)), mVar, Integer.valueOf(i & 14));
        if (n1.w.P()) {
            n1.w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x3.n AnimatedVisibilityOrientationHandler$lambda$3$0$0(d0.l lVar, x3.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$offset");
        Float fValueOf = Float.valueOf(lVar.u());
        if (Float.isNaN(fValueOf.floatValue())) {
            fValueOf = null;
        }
        return x3.n.c(x3.n.d((((long) 0) & 4294967295L) | (((long) (fValueOf != null ? (int) fValueOf.floatValue() : 0)) << 32)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnimatedVisibilityOrientationHandler$lambda$4(androidx.compose.foundation.layout.v vVar, int i, boolean z, d0.l lVar, d0.w0 w0Var, Function5 function5, int i2, n1.m mVar, int i3) {
        AnimatedVisibilityOrientationHandler(vVar, i, z, lVar, w0Var, function5, mVar, b3.a(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final void MediaDetailMetaDataScreen(@NotNull final DetailActivityViewModel detailActivityViewModel, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(detailActivityViewModel, "mediaDetailActivityViewModel");
        n1.m mVarA = mVar.A(2124820748);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(detailActivityViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(2124820748, i2, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.MediaDetailMetaDataScreen (MediaDetailMetaDataScreen.kt:81)");
            }
            v4 v4VarD = w1.c.d(detailActivityViewModel.getMediaMetaDataModalState(), mVarA, 0);
            if (MediaDetailMetaDataScreen$lambda$0(v4VarD) instanceof PhotoPassModalUIState.Show) {
                mVarA.s(1307154723);
                PhotoPassModalUIState<MediaItemUI> photoPassModalUIStateMediaDetailMetaDataScreen$lambda$0 = MediaDetailMetaDataScreen$lambda$0(v4VarD);
                Intrinsics.checkNotNull(photoPassModalUIStateMediaDetailMetaDataScreen$lambda$0, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.common.ui.PhotoPassModalUIState.Show<com.disney.wdpro.photopasslib.gallery.ui.model.MediaItemUI>");
                SheetOrientationHandler(detailActivityViewModel, (MediaItemUI) ((PhotoPassModalUIState.Show) photoPassModalUIStateMediaDetailMetaDataScreen$lambda$0).getData(), mVarA, i2 & 14);
                mVarA.q();
            } else {
                mVarA.s(1307336476);
                androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
                int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
                n1.i0 i0VarF = mVarA.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, aVar);
                z2.g.a aVar2 = z2.g.k0;
                Function0 function0A = aVar2.a();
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
                z4.b(mVarA2, d0VarI, aVar2.e());
                z4.b(mVarA2, i0VarF, aVar2.g());
                Function2 function2B = aVar2.b();
                if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                    mVarA2.G(Integer.valueOf(iHashCode));
                    mVarA2.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA2, eVarE, aVar2.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                mVarA.i();
                mVarA.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.k
                public final Object invoke(Object obj, Object obj2) {
                    return MediaDetailMetaDataScreenKt.MediaDetailMetaDataScreen$lambda$2(detailActivityViewModel, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final PhotoPassModalUIState<MediaItemUI> MediaDetailMetaDataScreen$lambda$0(v4<? extends PhotoPassModalUIState<MediaItemUI>> v4Var) {
        return (PhotoPassModalUIState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaDetailMetaDataScreen$lambda$2(DetailActivityViewModel detailActivityViewModel, int i, n1.m mVar, int i2) {
        MediaDetailMetaDataScreen(detailActivityViewModel, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void SheetContent(@NotNull final MediaItemUI mediaItemUI, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(mediaItemUI, "mediaItem");
        n1.m mVarA = mVar.A(-630492033);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(mediaItemUI) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-630492033, i2, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.SheetContent (MediaDetailMetaDataScreen.kt:284)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarP = p2.p(aVar, e3.e.a(R.dimen.pp_detail_meta_data_modal_sheet_padding, mVarA, 0), 0.0f, 2, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.r(e3.e.a(R.dimen.pp_detail_meta_data_line_spacing, mVarA, 0)), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarP);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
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
            z4.b(mVarA2, d0VarA, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            l3.a(i3.i(aVar, e3.e.a(R.dimen.pp_gallery_filter_top_margin, mVarA, 0)), mVarA, 0);
            Title(mediaItemUI.getEncounterName(), mVarA, 0);
            TextContent(mediaItemUI.getPark(), e3.h.a(R.string.pp_detail_park_name_test_tag, mVarA, 0), mVarA, 0);
            TextContent(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(e3.h.a(R.string.pp_capture_date_text_format, mVarA, 0), mediaItemUI.getCaptureDateTimeFormatted()), e3.h.a(R.string.pp_detail_captured_date_test_tag, mVarA, 0), mVarA, 0);
            TextWithIconKt.TextWithIcon(new TextWithIconProperties(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueTextFormatted(e3.h.a(R.string.pp_expire_date_text_format, mVarA, 0), PhotoPassExtensionsUtils.format(mediaItemUI.getExpirationDate(), PhotoPassDetailFragment.EXPIRATION_DATE_FORMAT)), PhotoPassColorsKt.getPhotoPassMediaDetail_MetaDataExpirationTextColor(), PhotoPassTheme.INSTANCE.getTypography(mVarA, 6).mo448getContentMediumXSAIIZE(), R.drawable.ic_clock, 0L, e3.e.a(R.dimen.pp_detail_meta_data_modal_text_icon_size, mVarA, 0), e3.e.a(R.dimen.pp_detail_meta_data_modal_text_icon_space, mVarA, 0), 16, null), e3.h.a(R.string.pp_detail_expiration_date_test_tag, mVarA, 0), mVarA, 0);
            l3.a(i3.i(aVar, e3.e.a(R.dimen.pp_detail_meta_data_modal_bottom_space, mVarA, 0)), mVarA, 0);
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.a
                public final Object invoke(Object obj, Object obj2) {
                    return MediaDetailMetaDataScreenKt.SheetContent$lambda$1(mediaItemUI, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SheetContent$lambda$1(MediaItemUI mediaItemUI, int i, n1.m mVar, int i2) {
        SheetContent(mediaItemUI, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void SheetLandscape(@NotNull final MediaItemUI mediaItemUI, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(mediaItemUI, "mediaItem");
        n1.m mVarA = mVar.A(-356454467);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(mediaItemUI) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-356454467, i2, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.SheetLandscape (MediaDetailMetaDataScreen.kt:266)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarA = x2.a(p2.p(androidx.compose.foundation.h.d(aVar, PhotoPassColorsKt.getPhotoPassMediaDetail_MetaDataContentBackgroundColor(), (x1) null, 2, (Object) null), e3.e.a(R.dimen.pp_detail_meta_data_modal_sheet_drag_handle_padding, mVarA, 0), 0.0f, 2, (Object) null), e3.h.a(R.string.pp_sheet_landscape_orientation_tag, mVarA, 0));
            x2.d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.l(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarA);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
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
            z4.b(mVarA2, d0VarB, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            g3 g3Var = g3.a;
            SheetDragHandleKt.m47SheetDragHandle73KfpEQ(i3.d(aVar, 0.0f, 1, (Object) null), e3.e.a(R.dimen.pp_draggable_icon_height, mVarA, 0), e3.e.a(R.dimen.pp_draggable_icon_width, mVarA, 0), mVarA, 6);
            l3.a(i3.w(aVar, x3.h.h(8)), mVarA, 6);
            SheetContent(mediaItemUI, mVarA, i2 & 14);
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.t
                public final Object invoke(Object obj, Object obj2) {
                    return MediaDetailMetaDataScreenKt.SheetLandscape$lambda$1(mediaItemUI, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SheetLandscape$lambda$1(MediaItemUI mediaItemUI, int i, n1.m mVar, int i2) {
        SheetLandscape(mediaItemUI, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void SheetLandscapePreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1983992768);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1983992768, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.SheetLandscapePreview (MediaDetailMetaDataScreen.kt:335)");
            }
            SheetLandscape(new MediaItemUI("Encounter Name", "", "", "Walt Disney World", "", "", "", "", "", "", 0, 0, 0, 0, "", MediaType.PICTURE, "", new Date(), new Date(), "", "", "", "", true), mVarA, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.n
                public final Object invoke(Object obj, Object obj2) {
                    return MediaDetailMetaDataScreenKt.SheetLandscapePreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SheetLandscapePreview$lambda$0(int i, n1.m mVar, int i2) {
        SheetLandscapePreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void SheetOrientationHandler(@NotNull final DetailActivityViewModel detailActivityViewModel, @NotNull final MediaItemUI mediaItemUI, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(detailActivityViewModel, "mediaDetailActivityViewModel");
        Intrinsics.checkNotNullParameter(mediaItemUI, "mediaItem");
        n1.m mVarA = mVar.A(1441857828);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(detailActivityViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(mediaItemUI) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1441857828, i2, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.SheetOrientationHandler (MediaDetailMetaDataScreen.kt:111)");
            }
            final Configuration configuration = (Configuration) mVarA.l(AndroidCompositionLocals_androidKt.f());
            final float fA = com.disney.wdpro.photopasscommons.ext.f.a(e3.e.a(R.dimen.pp_detail_meta_data_modal_sheet_size, mVarA, 0));
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new d0.l(id.Expanded);
                mVarA.G(objN);
            }
            final d0.l lVar = (d0.l) objN;
            boolean zU = mVarA.u(fA);
            Object objN2 = mVarA.N();
            if (zU || objN2 == aVar.a()) {
                objN2 = androidx.compose.foundation.gestures.a.g(new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.l
                    public final Object invoke(Object obj) {
                        return MediaDetailMetaDataScreenKt.SheetOrientationHandler$lambda$1$0(fA, (d0.r0) obj);
                    }
                });
                mVarA.G(objN2);
            }
            final d0.q0 q0Var = (d0.q0) objN2;
            boolean zP = mVarA.P(q0Var);
            Object objN3 = mVarA.N();
            if (zP || objN3 == aVar.a()) {
                objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.o
                    public final Object invoke() {
                        return MediaDetailMetaDataScreenKt.SheetOrientationHandler$lambda$2$0(lVar, q0Var);
                    }
                };
                mVarA.G(objN3);
            }
            z0.i((Function0) objN3, mVarA, 0);
            d0.d dVar = d0.d.a;
            Object objN4 = mVarA.N();
            if (objN4 == aVar.a()) {
                objN4 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.p
                    public final Object invoke(Object obj) {
                        return Float.valueOf(MediaDetailMetaDataScreenKt.SheetOrientationHandler$lambda$3$0(((Float) obj).floatValue()));
                    }
                };
                mVarA.G(objN4);
            }
            g2 g2VarC = dVar.c(lVar, (Function1) objN4, a0.l.j(0.0f, 0.0f, (Object) null, 7, (Object) null), mVarA, (d0.d.e << 9) | 438, 0);
            Object[] objArr = new Object[0];
            Object objN5 = mVarA.N();
            if (objN5 == aVar.a()) {
                objN5 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.q
                    public final Object invoke() {
                        return MediaDetailMetaDataScreenKt.SheetOrientationHandler$lambda$4$0();
                    }
                };
                mVarA.G(objN5);
            }
            b2 b2Var = (b2) x1.h.g(objArr, (Function0) objN5, mVarA, 48);
            Object objW = lVar.w();
            boolean zP2 = mVarA.P(detailActivityViewModel) | mVarA.changed(b2Var);
            Object objN6 = mVarA.N();
            if (zP2 || objN6 == aVar.a()) {
                objN6 = new MediaDetailMetaDataScreenKt$SheetOrientationHandler$2$1(lVar, detailActivityViewModel, b2Var, null);
                mVarA.G(objN6);
            }
            z0.g(objW, (Function2) objN6, mVarA, 0);
            Unit unit = Unit.INSTANCE;
            boolean zChanged = mVarA.changed(b2Var);
            Object objN7 = mVarA.N();
            if (zChanged || objN7 == aVar.a()) {
                objN7 = new MediaDetailMetaDataScreenKt$SheetOrientationHandler$3$1(b2Var, null);
                mVarA.G(objN7);
            }
            z0.g(unit, (Function2) objN7, mVarA, 6);
            androidx.compose.ui.e eVarF = i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarF);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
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
            z4.b(mVarA2, d0VarI, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            AnimatedVisibilityOrientationHandler(androidx.compose.foundation.layout.w.a, configuration.orientation, SheetOrientationHandler$lambda$5(b2Var), lVar, g2VarC, v1.v.e(-413746131, true, new Function5() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.r
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                    return MediaDetailMetaDataScreenKt.SheetOrientationHandler$lambda$9$0(configuration, mediaItemUI, (z.e) obj, (androidx.compose.ui.e) obj2, (o0.g) obj3, (n1.m) obj4, ((Integer) obj5).intValue());
                }
            }, mVarA, 54), mVarA, 199686);
            mVarA = mVarA;
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.s
                public final Object invoke(Object obj, Object obj2) {
                    return MediaDetailMetaDataScreenKt.SheetOrientationHandler$lambda$10(detailActivityViewModel, mediaItemUI, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SheetOrientationHandler$lambda$1$0(float f, d0.r0 r0Var) {
        Intrinsics.checkNotNullParameter(r0Var, "$this$DraggableAnchors");
        r0Var.a(id.Expanded, 0.0f);
        r0Var.a(id.Hidden, f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SheetOrientationHandler$lambda$10(DetailActivityViewModel detailActivityViewModel, MediaItemUI mediaItemUI, int i, n1.m mVar, int i2) {
        SheetOrientationHandler(detailActivityViewModel, mediaItemUI, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SheetOrientationHandler$lambda$2$0(d0.l lVar, d0.q0 q0Var) {
        d0.l.P(lVar, q0Var, (Object) null, 2, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float SheetOrientationHandler$lambda$3$0(float f) {
        return f * 0.5f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b2 SheetOrientationHandler$lambda$4$0() {
        return j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
    }

    private static final boolean SheetOrientationHandler$lambda$5(b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SheetOrientationHandler$lambda$6(b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SheetOrientationHandler$lambda$9$0(final Configuration configuration, final MediaItemUI mediaItemUI, z.e eVar, androidx.compose.ui.e eVar2, o0.g gVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibilityOrientationHandler");
        Intrinsics.checkNotNullParameter(eVar2, "modifier");
        Intrinsics.checkNotNullParameter(gVar, "shape");
        if (n1.w.P()) {
            n1.w.Y(-413746131, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.SheetOrientationHandler.<anonymous>.<anonymous> (MediaDetailMetaDataScreen.kt:148)");
        }
        g1.c(x2.a(eVar2, e3.h.a(R.string.pp_sheet_modal_test_tag, mVar, 0)), gVar, c1.a.b(PhotoPassColorsKt.getPhotoPassMediaDetail_MetaDataContentBackgroundColor(), 0L, 0L, 0L, mVar, (c1.b << 12) | 6, 14), (d1) null, (androidx.compose.foundation.t) null, v1.v.e(1073841567, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.d
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MediaDetailMetaDataScreenKt.SheetOrientationHandler$lambda$9$0$0(configuration, mediaItemUI, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        }, mVar, 54), mVar, ((i >> 3) & 112) | 196608, 24);
        if (n1.w.P()) {
            n1.w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SheetOrientationHandler$lambda$9$0$0(Configuration configuration, MediaItemUI mediaItemUI, androidx.compose.foundation.layout.f0 f0Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$Card");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1073841567, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.SheetOrientationHandler.<anonymous>.<anonymous>.<anonymous> (MediaDetailMetaDataScreen.kt:153)");
            }
            int i2 = configuration.orientation;
            if (i2 == 1) {
                mVar.s(1169598659);
                SheetPortrait(mediaItemUI, mVar, 0);
                mVar.q();
            } else if (i2 != 2) {
                mVar.s(1169603843);
                SheetPortrait(mediaItemUI, mVar, 0);
                mVar.q();
            } else {
                mVar.s(1169601732);
                SheetLandscape(mediaItemUI, mVar, 0);
                mVar.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    public static final void SheetPortrait(@NotNull final MediaItemUI mediaItemUI, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(mediaItemUI, "mediaItem");
        n1.m mVarA = mVar.A(-2123816549);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(mediaItemUI) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2123816549, i2, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.SheetPortrait (MediaDetailMetaDataScreen.kt:249)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarA = x2.a(p2.p(androidx.compose.foundation.h.d(aVar, PhotoPassColorsKt.getPhotoPassMediaDetail_MetaDataContentBackgroundColor(), (x1) null, 2, (Object) null), 0.0f, e3.e.a(R.dimen.pp_detail_meta_data_modal_sheet_drag_handle_padding, mVarA, 0), 1, (Object) null), e3.h.a(R.string.pp_sheet_portrait_orientation_tag, mVarA, 0));
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarA);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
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
            z4.b(mVarA2, d0VarA, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            SheetDragHandleKt.m47SheetDragHandle73KfpEQ(i3.h(aVar, 0.0f, 1, (Object) null), e3.e.a(R.dimen.pp_draggable_icon_width, mVarA, 0), e3.e.a(R.dimen.pp_draggable_icon_height, mVarA, 0), mVarA, 6);
            SheetContent(mediaItemUI, mVarA, i2 & 14);
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.c
                public final Object invoke(Object obj, Object obj2) {
                    return MediaDetailMetaDataScreenKt.SheetPortrait$lambda$1(mediaItemUI, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SheetPortrait$lambda$1(MediaItemUI mediaItemUI, int i, n1.m mVar, int i2) {
        SheetPortrait(mediaItemUI, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void SheetPortraitPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-786881378);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-786881378, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.SheetPortraitPreview (MediaDetailMetaDataScreen.kt:326)");
            }
            SheetPortrait(new MediaItemUI("Encounter Name", "", "", "Walt Disney World", "", "", "", "", "", "", 0, 0, 0, 0, "", MediaType.PICTURE, "", new Date(), new Date(), "", "", "", "", true), mVarA, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.v
                public final Object invoke(Object obj, Object obj2) {
                    return MediaDetailMetaDataScreenKt.SheetPortraitPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SheetPortraitPreview$lambda$0(int i, n1.m mVar, int i2) {
        SheetPortraitPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TextContent(@NotNull final String str, @NotNull final String str2, @Nullable n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(str2, "accessibilityId");
        n1.m mVarA = mVar.A(-2044528376);
        if ((i & 6) == 0) {
            i2 = i | (mVarA.changed(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(str2) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2044528376, i2, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.TextContent (MediaDetailMetaDataScreen.kt:314)");
            }
            mVar2 = mVarA;
            jg.j(str, x2.a(androidx.compose.ui.e.a, str2), PhotoPassColorsKt.getPhotoPassMediaDetail_MetaDataContentTextColor(), (p0.i3) null, PhotoPassTheme.INSTANCE.getTypography(mVarA, 6).mo448getContentMediumXSAIIZE(), (n3.z) null, n3.e0.b.e(), (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar2, (i2 & 14) | 1573248, 0, 262056);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.j
                public final Object invoke(Object obj, Object obj2) {
                    return MediaDetailMetaDataScreenKt.TextContent$lambda$0(str, str2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TextContent$lambda$0(String str, String str2, int i, n1.m mVar, int i2) {
        TextContent(str, str2, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void Title(@NotNull final String str, @Nullable n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(str, "text");
        n1.m mVarA = mVar.A(-882497605);
        if ((i & 6) == 0) {
            i2 = i | (mVarA.changed(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-882497605, i2, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.Title (MediaDetailMetaDataScreen.kt:96)");
            }
            mVar2 = mVarA;
            jg.j(str, p2.p(x2.a(androidx.compose.ui.e.a, e3.h.a(R.string.pp_detail_encounter_name_test_tag, mVarA, 0)), 0.0f, e3.e.a(R.dimen.pp_gallery_filter_title_padding, mVarA, 0), 1, (Object) null), PhotoPassColorsKt.getPhotoPassMediaDetail_MetaDataTitleTextColor(), (p0.i3) null, PhotoPassTheme.INSTANCE.getTypography(mVarA, 6).mo451getTitleLargeXSAIIZE(), (n3.z) null, n3.e0.b.a(), (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar2, (i2 & 14) | 1573248, 0, 262056);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.m
                public final Object invoke(Object obj, Object obj2) {
                    return MediaDetailMetaDataScreenKt.Title$lambda$0(str, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Title$lambda$0(String str, int i, n1.m mVar, int i2) {
        Title(str, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
