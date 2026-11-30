package com.disney.wdpro.photopasslib.gallery.ui.filter.ui;

import android.content.res.Configuration;
import android.view.View;
import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.a4;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.k1;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i2;
import androidx.compose.ui.platform.x2;
import com.disney.wdpro.photopass.services.model.filter.PhotoPassFilterLocation;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryViewModel;
import com.disney.wdpro.photopasslib.gallery.ui.filter.model.PhotoPassFilterSort;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassChipColors;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassChipColorsKt;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassColorsKt;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassTheme;
import d0.j1;
import d0.u0;
import d0.w0;
import i1.f6;
import i1.f9;
import i1.g7;
import i1.gd;
import i1.jg;
import i1.o9;
import i1.oc;
import i1.pc;
import i1.q0;
import i1.r0;
import i1.s0;
import i1.u1;
import i1.y0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.v4;
import n1.w3;
import n1.z0;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p0.i3;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u000f\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\u0004\u001a\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\u0004\u001a\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\u0004\u001a=\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0019²\u0006\f\u0010\u0016\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0018\u001a\u0004\u0018\u00010\u00178\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryViewModel;", "galleryViewModel", "", "PhotoPassGalleryFilterScreen", "(Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryViewModel;Ln1/m;I)V", "Title", "(Ln1/m;I)V", "SortSection", "LocationsSection", "Footer", "", "name", "Landroidx/compose/ui/e;", "modifier", "", "isSelected", "Lcom/disney/wdpro/photopasslib/ui/theme/PhotoPassChipColors;", "chipColors", "Lkotlin/Function0;", "onClick", "PhotoPassFilterChip", "(Ljava/lang/String;Landroidx/compose/ui/e;ZLcom/disney/wdpro/photopasslib/ui/theme/PhotoPassChipColors;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "showFilterDrawer", "Lcom/disney/wdpro/photopasslib/gallery/ui/filter/model/PhotoPassFilterSort;", "sortSelected", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassGalleryFilterScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassGalleryFilterScreen.kt\ncom/disney/wdpro/photopasslib/gallery/ui/filter/ui/PhotoPassGalleryFilterScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 12 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,344:1\n1282#2,6:345\n1282#2,6:351\n1282#2,6:443\n1282#2,6:490\n1282#2,6:497\n1282#2,6:508\n1282#2,6:557\n1282#2,6:563\n1282#2,6:574\n75#3:357\n75#3:400\n75#3:439\n87#4:358\n83#4,10:359\n94#4:399\n87#4:401\n83#4,10:402\n94#4:452\n87#4:515\n84#4,9:516\n94#4:555\n80#5,6:369\n87#5,3:384\n90#5,2:393\n94#5:398\n80#5,6:412\n87#5,3:427\n90#5,2:436\n94#5:451\n80#5,6:462\n87#5,3:477\n90#5,2:486\n94#5:505\n80#5,6:525\n87#5,3:540\n90#5,2:549\n94#5:554\n391#6,9:375\n400#6,3:395\n391#6,9:418\n400#6:438\n401#6,2:449\n391#6,9:468\n400#6:488\n401#6,2:503\n391#6,9:531\n400#6,3:551\n4360#7,6:387\n4360#7,6:430\n4360#7,6:480\n4360#7,6:543\n113#8:440\n113#8:489\n113#8:496\n113#8:507\n66#9:441\n66#9:442\n99#10:453\n97#10,8:454\n106#10:506\n85#11:514\n85#11:556\n774#12:569\n865#12,2:570\n1878#12,2:572\n1880#12:580\n*S KotlinDebug\n*F\n+ 1 PhotoPassGalleryFilterScreen.kt\ncom/disney/wdpro/photopasslib/gallery/ui/filter/ui/PhotoPassGalleryFilterScreenKt\n*L\n77#1:345,6\n80#1:351,6\n227#1:443,6\n270#1:490,6\n296#1:497,6\n323#1:508,6\n171#1:557,6\n181#1:563,6\n250#1:574,6\n143#1:357\n191#1:400\n216#1:439\n147#1:358\n147#1:359,10\n147#1:399\n195#1:401\n195#1:402,10\n195#1:452\n86#1:515\n86#1:516,9\n86#1:555\n147#1:369,6\n147#1:384,3\n147#1:393,2\n147#1:398\n195#1:412,6\n195#1:427,3\n195#1:436,2\n195#1:451\n261#1:462,6\n261#1:477,3\n261#1:486,2\n261#1:505\n86#1:525,6\n86#1:540,3\n86#1:549,2\n86#1:554\n147#1:375,9\n147#1:395,3\n195#1:418,9\n195#1:438\n195#1:449,2\n261#1:468,9\n261#1:488\n261#1:503,2\n86#1:531,9\n86#1:551,3\n147#1:387,6\n195#1:430,6\n261#1:480,6\n86#1:543,6\n217#1:440\n283#1:489\n305#1:496\n341#1:507\n218#1:441\n219#1:442\n261#1:453\n261#1:454,8\n261#1:506\n72#1:514\n145#1:556\n236#1:569\n236#1:570,2\n238#1:572,2\n238#1:580\n*E\n"})
public final class PhotoPassGalleryFilterScreenKt {
    public static final void Footer(@NotNull final GalleryViewModel galleryViewModel, @Nullable n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(galleryViewModel, "galleryViewModel");
        n1.m mVarA = mVar.A(-1224152815);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(galleryViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1224152815, i2, -1, "com.disney.wdpro.photopasslib.gallery.ui.filter.ui.Footer (PhotoPassGalleryFilterScreen.kt:259)");
            }
            androidx.compose.foundation.layout.j.f fVarR = androidx.compose.foundation.layout.j.a.r(e3.e.a(R.dimen.pp_gallery_filter_space_between_ctas, mVarA, 0));
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarR = p2.r(p2.p(aVar, e3.e.a(R.dimen.pp_gallery_filter_cta_container_padding_horizontal, mVarA, 0), 0.0f, 2, (Object) null), 0.0f, e3.e.a(R.dimen.pp_gallery_filter_cta_container_padding_top, mVarA, 0), 0.0f, e3.e.a(R.dimen.pp_gallery_filter_cta_container_padding_bottom, mVarA, 0), 5, (Object) null);
            x2.d0 d0VarB = c3.b(fVarR, b2.e.a.l(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarR);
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
            androidx.compose.ui.e eVarA = x2.a(f3.d(g3Var, aVar, 1.0f, false, 2, (Object) null), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_filter_reset_test_tag, mVarA, 0)));
            r0 r0Var = r0.a;
            long jK = androidx.compose.ui.graphics.i0.b.k();
            int i3 = r0.r;
            q0 q0VarB = r0Var.b(jK, 0L, 0L, 0L, mVarA, (i3 << 12) | 6, 14);
            o0.g gVarD = o0.h.d(e3.e.a(R.dimen.pp_gallery_filter_cta_corner_radius, mVarA, 0));
            androidx.compose.foundation.t tVarA = androidx.compose.foundation.u.a(e3.e.a(R.dimen.pp_gallery_filter_reset_cta_border_stroke, mVarA, 0), PhotoPassColorsKt.getPhotoPassFilterGallery_ResetButtonBorderColor());
            float f = 0;
            s0 s0VarC = r0Var.c(x3.h.h(f), 0.0f, 0.0f, 0.0f, 0.0f, mVarA, (i3 << 15) | 6, 30);
            boolean zP = mVarA.P(galleryViewModel);
            Object objN = mVarA.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.l
                    public final Object invoke() {
                        return PhotoPassGalleryFilterScreenKt.Footer$lambda$0$0$0(galleryViewModel);
                    }
                };
                mVarA.G(objN);
            }
            ComposableSingletons$PhotoPassGalleryFilterScreenKt composableSingletons$PhotoPassGalleryFilterScreenKt = ComposableSingletons$PhotoPassGalleryFilterScreenKt.INSTANCE;
            y0.f((Function0) objN, eVarA, false, gVarD, q0VarB, s0VarC, tVarA, (s2) null, (f0.m) null, composableSingletons$PhotoPassGalleryFilterScreenKt.m394getLambda$245253059$photopass_release(), mVarA, 805306368, 388);
            androidx.compose.ui.e eVarA2 = x2.a(f3.d(g3Var, aVar, 1.0f, false, 2, (Object) null), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_filter_apply_test_tag, mVarA, 0)));
            q0 q0VarB2 = r0Var.b(PhotoPassColorsKt.getPhotoPassFilterGalleryApplyButtonBackgroundColor(), 0L, 0L, 0L, mVarA, (i3 << 12) | 6, 14);
            o0.g gVarD2 = o0.h.d(e3.e.a(R.dimen.pp_gallery_filter_cta_corner_radius, mVarA, 0));
            s0 s0VarC2 = r0Var.c(x3.h.h(f), 0.0f, 0.0f, 0.0f, 0.0f, mVarA, (i3 << 15) | 6, 30);
            boolean zP2 = mVarA.P(galleryViewModel);
            Object objN2 = mVarA.N();
            if (zP2 || objN2 == n1.m.a.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.m
                    public final Object invoke() {
                        return PhotoPassGalleryFilterScreenKt.Footer$lambda$0$1$0(galleryViewModel);
                    }
                };
                mVarA.G(objN2);
            }
            y0.f((Function0) objN2, eVarA2, false, gVarD2, q0VarB2, s0VarC2, (androidx.compose.foundation.t) null, (s2) null, (f0.m) null, composableSingletons$PhotoPassGalleryFilterScreenKt.getLambda$1950663782$photopass_release(), mVarA, 805306368, 452);
            mVar2 = mVarA;
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.n
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryFilterScreenKt.Footer$lambda$1(galleryViewModel, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Footer$lambda$0$0$0(GalleryViewModel galleryViewModel) {
        galleryViewModel.handleSortAndFilterDrawerVisibility(false);
        galleryViewModel.resetFilter(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Footer$lambda$0$1$0(GalleryViewModel galleryViewModel) {
        galleryViewModel.handleSortAndFilterDrawerVisibility(false);
        galleryViewModel.applyFilter();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Footer$lambda$1(GalleryViewModel galleryViewModel, int i, n1.m mVar, int i2) {
        Footer(galleryViewModel, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void LocationsSection(@NotNull GalleryViewModel galleryViewModel, @Nullable n1.m mVar, final int i) {
        int i2;
        final GalleryViewModel galleryViewModel2;
        Intrinsics.checkNotNullParameter(galleryViewModel, "galleryViewModel");
        n1.m mVarA = mVar.A(-465891171);
        if ((i & 6) == 0) {
            i2 = i | (mVarA.P(galleryViewModel) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-465891171, i2, -1, "com.disney.wdpro.photopasslib.gallery.ui.filter.ui.LocationsSection (PhotoPassGalleryFilterScreen.kt:189)");
            }
            final PhotoPassChipColors photoPassChipColors = (PhotoPassChipColors) mVarA.l(PhotoPassChipColorsKt.getLocalPhotoPassFilterChipColors());
            final List<PhotoPassFilterLocation> locationsAvailable = galleryViewModel.getLocationsAvailable();
            if (locationsAvailable.isEmpty()) {
                galleryViewModel2 = galleryViewModel;
                mVarA.s(1960848645);
            } else {
                mVarA.s(1970751874);
                androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
                x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(jVar.k(), b2.e.a.k(), mVarA, 0);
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
                z4.b(mVarA2, d0VarA, aVar2.e());
                z4.b(mVarA2, i0VarF, aVar2.g());
                Function2 function2B = aVar2.b();
                if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                    mVarA2.G(Integer.valueOf(iHashCode));
                    mVarA2.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA2, eVarE, aVar2.f());
                androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                jg.j(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_gallery_filter_title_location_section, mVarA, 0)), p2.r(p2.p(x2.a(aVar, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_filter_include_photos_from_subheader_test_tag, mVarA, 0))), e3.e.a(R.dimen.pp_gallery_filter_title_section_horizontal_padding, mVarA, 0), 0.0f, 2, (Object) null), 0.0f, e3.e.a(R.dimen.pp_gallery_filter_location_title_top_padding, mVarA, 0), 0.0f, e3.e.a(R.dimen.pp_gallery_filter_location_title_bottom_padding, mVarA, 0), 5, (Object) null), PhotoPassColorsKt.getPhotoPassFilterGalleryTitleSectionColor(), (i3) null, PhotoPassTheme.INSTANCE.getTypography(mVarA, 6).mo451getTitleLargeXSAIIZE(), (n3.z) null, n3.e0.b.b(), (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA, 1573248, 0, 262056);
                mVarA = mVarA;
                float fH = x3.h.h(((Configuration) mVarA.l(AndroidCompositionLocals_androidKt.f())).screenHeightDp);
                androidx.compose.ui.e eVarJ = androidx.compose.foundation.layout.i3.j(p2.p(aVar, e3.e.a(R.dimen.pp_gallery_filter_section_content_horizontal_padding, mVarA, 0), 0.0f, 2, (Object) null), x3.h.h(0.3f * fH), x3.h.h(fH * 0.45f));
                j1 j1Var = j1.Vertical;
                Object objN = mVarA.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.t
                        public final Object invoke(Object obj) {
                            return PhotoPassGalleryFilterScreenKt.LocationsSection$lambda$0$0$0(((Float) obj).floatValue());
                        }
                    };
                    mVarA.G(objN);
                }
                galleryViewModel2 = galleryViewModel;
                androidx.compose.foundation.layout.y0.g(androidx.compose.ui.input.nestedscroll.a.b(l2.i(u0.i(eVarJ, u0.j((Function1) objN, mVarA, 6), j1Var, false, (f0.m) null, false, (Function3) null, (Function3) null, false, 252, (Object) null), l2.d(0, mVarA, 0, 1), false, (w0) null, false, 14, (Object) null), i2.h((View) null, mVarA, 0, 1), (s2.b) null, 2, (Object) null), jVar.r(e3.e.a(R.dimen.pp_gallery_filter_chips_padding, mVarA, 0)), (androidx.compose.foundation.layout.j.m) null, (b2.e.c) null, 0, 0, v1.v.e(-2013043609, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.u
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return PhotoPassGalleryFilterScreenKt.LocationsSection$lambda$0$1(locationsAvailable, photoPassChipColors, galleryViewModel2, (k1) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, 1572864, 60);
                mVarA.i();
            }
            mVarA.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            galleryViewModel2 = galleryViewModel;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.v
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryFilterScreenKt.LocationsSection$lambda$1(galleryViewModel2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocationsSection$lambda$0$0$0(float f) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocationsSection$lambda$0$1(List list, PhotoPassChipColors photoPassChipColors, final GalleryViewModel galleryViewModel, k1 k1Var, n1.m mVar, int i) {
        String locationName;
        n1.m mVar2 = mVar;
        Intrinsics.checkNotNullParameter(k1Var, "$this$FlowRow");
        if (mVar2.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2013043609, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.filter.ui.LocationsSection.<anonymous>.<anonymous> (PhotoPassGalleryFilterScreen.kt:235)");
            }
            List list2 = list;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (((PhotoPassFilterLocation) obj).isSelected()) {
                    arrayList.add(obj);
                }
            }
            int i2 = 0;
            for (Object obj2 : list2) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final PhotoPassFilterLocation photoPassFilterLocation = (PhotoPassFilterLocation) obj2;
                String id = photoPassFilterLocation.getId();
                PhotoPassFilterLocation.Companion companion = PhotoPassFilterLocation.Companion;
                if (Intrinsics.areEqual(id, companion.getDEFAULT_FILTER_LOCATION().getId())) {
                    mVar2.s(883835313);
                    locationName = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_gallery_filter_default_location, mVar2, 0));
                    mVar2.q();
                } else {
                    mVar2.s(883967373);
                    mVar2.q();
                    locationName = photoPassFilterLocation.getLocationName();
                }
                androidx.compose.ui.e eVarA = x2.a(androidx.compose.ui.e.a, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_filter_chip_test_tag, mVar2, 0)) + i2);
                boolean zIsSelected = (arrayList.isEmpty() && Intrinsics.areEqual(photoPassFilterLocation.getId(), companion.getDEFAULT_FILTER_LOCATION().getId())) ? true : photoPassFilterLocation.isSelected();
                boolean zP = mVar2.P(galleryViewModel) | mVar2.P(photoPassFilterLocation);
                Object objN = mVar2.N();
                if (zP || objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.p
                        public final Object invoke() {
                            return PhotoPassGalleryFilterScreenKt.LocationsSection$lambda$0$1$1$0$0(galleryViewModel, photoPassFilterLocation);
                        }
                    };
                    mVar2.G(objN);
                }
                PhotoPassFilterChip(locationName, eVarA, zIsSelected, photoPassChipColors, (Function0) objN, mVar2, 0);
                mVar2 = mVar;
                i2 = i3;
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocationsSection$lambda$0$1$1$0$0(GalleryViewModel galleryViewModel, PhotoPassFilterLocation photoPassFilterLocation) {
        galleryViewModel.clickedFilterLocation(photoPassFilterLocation);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocationsSection$lambda$1(GalleryViewModel galleryViewModel, int i, n1.m mVar, int i2) {
        LocationsSection(galleryViewModel, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PhotoPassFilterChip(@NotNull final String str, @NotNull final androidx.compose.ui.e eVar, final boolean z, @NotNull final PhotoPassChipColors photoPassChipColors, @NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i) {
        int i2;
        boolean z2;
        androidx.compose.foundation.t tVarA;
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(eVar, "modifier");
        Intrinsics.checkNotNullParameter(photoPassChipColors, "chipColors");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        n1.m mVarA = mVar.A(710257348);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(eVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.t(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.changed(photoPassChipColors) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.P(function0) ? 16384 : 8192;
        }
        if (mVarA.e((i2 & 9363) != 9362, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(710257348, i2, -1, "com.disney.wdpro.photopasslib.gallery.ui.filter.ui.PhotoPassFilterChip (PhotoPassGalleryFilterScreen.kt:318)");
            }
            o0.g gVarD = o0.h.d(e3.e.a(R.dimen.pp_gallery_filter_chip_corner_radius, mVarA, 0));
            int i3 = i2;
            oc ocVarC = g7.a.c(photoPassChipColors.m442getUnSelectedContainer0d7_KjU(), photoPassChipColors.m443getUnSelectedTextColor0d7_KjU(), 0L, 0L, 0L, 0L, 0L, photoPassChipColors.m439getSelectedContainer0d7_KjU(), 0L, photoPassChipColors.m440getSelectedTextColor0d7_KjU(), 0L, 0L, mVarA, 0, g7.d << 6, 3452);
            mVarA = mVarA;
            if (z) {
                tVarA = androidx.compose.foundation.u.a(x3.h.h(0), androidx.compose.ui.graphics.i0.b.i());
                z2 = true;
            } else {
                z2 = true;
                tVarA = androidx.compose.foundation.u.a(x3.h.h(1), photoPassChipColors.m441getUnSelectedBorderColor0d7_KjU());
            }
            boolean z3 = (i3 & 57344) == 16384 ? z2 : false;
            Object objN = mVarA.N();
            if (z3 || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.q
                    public final Object invoke() {
                        return PhotoPassGalleryFilterScreenKt.PhotoPassFilterChip$lambda$0$0(function0);
                    }
                };
                mVarA.G(objN);
            }
            u1.g(z, (Function0) objN, v1.v.e(-1083803151, z2, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.r
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryFilterScreenKt.PhotoPassFilterChip$lambda$1(str, z, photoPassChipColors, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), eVar, false, (Function2) null, (Function2) null, gVarD, ocVarC, (pc) null, tVarA, (f0.m) null, mVarA, ((i3 >> 6) & 14) | 384 | ((i3 << 6) & 7168), 0, 2672);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.s
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryFilterScreenKt.PhotoPassFilterChip$lambda$2(str, eVar, z, photoPassChipColors, function0, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassFilterChip$lambda$0$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassFilterChip$lambda$1(String str, boolean z, PhotoPassChipColors photoPassChipColors, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1083803151, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.filter.ui.PhotoPassFilterChip.<anonymous> (PhotoPassGalleryFilterScreen.kt:326)");
            }
            jg.j(str, p2.p(androidx.compose.ui.e.a, 0.0f, e3.e.a(R.dimen.pp_gallery_filter_chip_padding_vertical, mVar, 0), 1, (Object) null), z ? photoPassChipColors.m440getSelectedTextColor0d7_KjU() : photoPassChipColors.m443getUnSelectedTextColor0d7_KjU(), (i3) null, PhotoPassTheme.INSTANCE.getTypography(mVar, 6).mo448getContentMediumXSAIIZE(), (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar, 0, 0, 262120);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassFilterChip$lambda$2(String str, androidx.compose.ui.e eVar, boolean z, PhotoPassChipColors photoPassChipColors, Function0 function0, int i, n1.m mVar, int i2) {
        PhotoPassFilterChip(str, eVar, z, photoPassChipColors, function0, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PhotoPassGalleryFilterScreen(@NotNull final GalleryViewModel galleryViewModel, @Nullable n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(galleryViewModel, "galleryViewModel");
        n1.m mVarA = mVar.A(-170963191);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(galleryViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-170963191, i2, -1, "com.disney.wdpro.photopasslib.gallery.ui.filter.ui.PhotoPassGalleryFilterScreen (PhotoPassGalleryFilterScreen.kt:69)");
            }
            gd gdVarT = f9.T(true, (Function1) null, mVarA, 6, 2);
            if (PhotoPassGalleryFilterScreen$lambda$0(w1.c.c(galleryViewModel.getFilterDrawerState(), Boolean.FALSE, mVarA, 48))) {
                mVarA.s(667193070);
                Unit unit = Unit.INSTANCE;
                boolean zChanged = mVarA.changed(gdVarT);
                Object objN = mVarA.N();
                if (zChanged || objN == n1.m.a.a()) {
                    objN = new PhotoPassGalleryFilterScreenKt$PhotoPassGalleryFilterScreen$1$1(gdVarT, null);
                    mVarA.G(objN);
                }
                z0.g(unit, (Function2) objN, mVarA, 6);
                long jK = androidx.compose.ui.graphics.i0.b.k();
                long photoPassFilterGallery_ScrimColor = PhotoPassColorsKt.getPhotoPassFilterGallery_ScrimColor();
                boolean zP = mVarA.P(galleryViewModel);
                Object objN2 = mVarA.N();
                if (zP || objN2 == n1.m.a.a()) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.w
                        public final Object invoke() {
                            return PhotoPassGalleryFilterScreenKt.PhotoPassGalleryFilterScreen$lambda$2$0(galleryViewModel);
                        }
                    };
                    mVarA.G(objN2);
                }
                f9.s((Function0) objN2, (androidx.compose.ui.e) null, gdVarT, 0.0f, false, (x1) null, jK, 0L, 0.0f, photoPassFilterGallery_ScrimColor, (Function2) null, (Function2) null, (o9) null, v1.v.e(1908736368, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.g
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return PhotoPassGalleryFilterScreenKt.PhotoPassGalleryFilterScreen$lambda$3(galleryViewModel, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, 806879232, 3078, 6586);
                mVar2 = mVarA;
            } else {
                mVar2 = mVarA;
                mVar2.s(663029305);
            }
            mVar2.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.h
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryFilterScreenKt.PhotoPassGalleryFilterScreen$lambda$4(galleryViewModel, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean PhotoPassGalleryFilterScreen$lambda$0(v4<Boolean> v4Var) {
        return ((Boolean) v4Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGalleryFilterScreen$lambda$2$0(GalleryViewModel galleryViewModel) {
        galleryViewModel.handleSortAndFilterDrawerVisibility(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGalleryFilterScreen$lambda$3(GalleryViewModel galleryViewModel, androidx.compose.foundation.layout.f0 f0Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$ModalBottomSheet");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1908736368, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.filter.ui.PhotoPassGalleryFilterScreen.<anonymous> (PhotoPassGalleryFilterScreen.kt:85)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarB = a4.b(androidx.compose.foundation.h.d(f2.e.a(aVar, o0.h.f(e3.e.a(R.dimen.pp_gallery_filter_background_corner_radius, mVar, 0), e3.e.a(R.dimen.pp_gallery_filter_background_corner_radius, mVar, 0), 0.0f, 0.0f, 12, (Object) null)), androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null));
            androidx.compose.foundation.layout.j.m mVarK = androidx.compose.foundation.layout.j.a.k();
            b2.e.a aVar2 = b2.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(mVarK, aVar2.k(), mVar, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarB);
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
            z4.b(mVarA, d0VarA, aVar3.e());
            z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            l3.a(androidx.compose.foundation.layout.i3.i(aVar, e3.e.a(R.dimen.pp_gallery_filter_top_margin, mVar, 0)), mVar, 0);
            androidx.compose.foundation.layout.q.b(androidx.compose.foundation.h.c(g0Var.b(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(aVar, e3.e.a(R.dimen.pp_gallery_filter_swipeable_icon_width, mVar, 0)), e3.e.a(R.dimen.pp_gallery_filter_swipeable_icon_height, mVar, 0)), aVar2.g()), PhotoPassColorsKt.getPhotoPassFilterGallery_SwipeableCardIconColor(), o0.h.d(e3.e.a(R.dimen.pp_gallery_filter_swipeable_icon_corner_radius, mVar, 0))), mVar, 0);
            Title(mVar, 0);
            SortSection(galleryViewModel, mVar, 0);
            f6.c(p2.p(aVar, e3.e.a(R.dimen.pp_gallery_filter_divider_padding, mVar, 0), 0.0f, 2, (Object) null), e3.e.a(R.dimen.pp_gallery_filter_divider_thickness, mVar, 0), PhotoPassColorsKt.getPhotoPassFilterGalleryContentDividerColor(), mVar, 384, 0);
            LocationsSection(galleryViewModel, mVar, 0);
            f6.c((androidx.compose.ui.e) null, e3.e.a(R.dimen.pp_gallery_filter_divider_thickness, mVar, 0), PhotoPassColorsKt.getPhotoPassFilterGalleryFooterDividerColor(), mVar, 384, 1);
            Footer(galleryViewModel, mVar, 0);
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGalleryFilterScreen$lambda$4(GalleryViewModel galleryViewModel, int i, n1.m mVar, int i2) {
        PhotoPassGalleryFilterScreen(galleryViewModel, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void SortSection(@NotNull GalleryViewModel galleryViewModel, @Nullable n1.m mVar, final int i) {
        int i2;
        final GalleryViewModel galleryViewModel2;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(galleryViewModel, "galleryViewModel");
        n1.m mVarA = mVar.A(-157446335);
        if ((i & 6) == 0) {
            i2 = i | (mVarA.P(galleryViewModel) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-157446335, i2, -1, "com.disney.wdpro.photopasslib.gallery.ui.filter.ui.SortSection (PhotoPassGalleryFilterScreen.kt:141)");
            }
            final PhotoPassChipColors photoPassChipColors = (PhotoPassChipColors) mVarA.l(PhotoPassChipColorsKt.getLocalPhotoPassFilterChipColors());
            final v4 v4VarC = w1.c.c(galleryViewModel.getSortSelected(), PhotoPassFilterSort.INSTANCE.getDEFAULT_VALUE(), mVarA, 48);
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(jVar.k(), b2.e.a.k(), mVarA, 0);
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
            z4.b(mVarA2, d0VarA, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            mVar2 = mVarA;
            jg.j(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_gallery_filter_title_sort_section, mVarA, 0)), p2.p(x2.a(aVar, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_filter_show_subheader_test_tag, mVarA, 0))), e3.e.a(R.dimen.pp_gallery_filter_title_section_horizontal_padding, mVarA, 0), 0.0f, 2, (Object) null), PhotoPassColorsKt.getPhotoPassFilterGalleryTitleSectionColor(), (i3) null, PhotoPassTheme.INSTANCE.getTypography(mVarA, 6).mo451getTitleLargeXSAIIZE(), (n3.z) null, n3.e0.b.b(), (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar2, 1573248, 0, 262056);
            galleryViewModel2 = galleryViewModel;
            androidx.compose.foundation.layout.y0.g(p2.r(p2.p(aVar, e3.e.a(R.dimen.pp_gallery_filter_section_content_horizontal_padding, mVar2, 0), 0.0f, 2, (Object) null), 0.0f, e3.e.a(R.dimen.pp_gallery_filter_sort_top_padding, mVar2, 0), 0.0f, e3.e.a(R.dimen.pp_gallery_filter_sort_bottom_padding, mVar2, 0), 5, (Object) null), jVar.r(e3.e.a(R.dimen.pp_gallery_filter_chips_padding, mVar2, 0)), (androidx.compose.foundation.layout.j.m) null, (b2.e.c) null, 0, 0, v1.v.e(1862232860, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.j
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PhotoPassGalleryFilterScreenKt.SortSection$lambda$1$0(photoPassChipColors, galleryViewModel2, v4VarC, (k1) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVar2, 54), mVar2, 1572864, 60);
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            galleryViewModel2 = galleryViewModel;
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.k
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryFilterScreenKt.SortSection$lambda$2(galleryViewModel2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final PhotoPassFilterSort SortSection$lambda$0(v4<? extends PhotoPassFilterSort> v4Var) {
        return (PhotoPassFilterSort) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SortSection$lambda$1$0(PhotoPassChipColors photoPassChipColors, final GalleryViewModel galleryViewModel, v4 v4Var, k1 k1Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(k1Var, "$this$FlowRow");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1862232860, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.filter.ui.SortSection.<anonymous>.<anonymous> (PhotoPassGalleryFilterScreen.kt:166)");
            }
            PhotoPassFilterSort photoPassFilterSort = PhotoPassFilterSort.NEWEST_FIRST;
            String strAsPhotoPassGlueText = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(photoPassFilterSort.getSortNameRes(), mVar, 6));
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarA = x2.a(aVar, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_filter_newest_first_test_tag, mVar, 0)));
            boolean z = SortSection$lambda$0(v4Var) == null || SortSection$lambda$0(v4Var) == photoPassFilterSort;
            boolean zP = mVar.P(galleryViewModel);
            Object objN = mVar.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.f
                    public final Object invoke() {
                        return PhotoPassGalleryFilterScreenKt.SortSection$lambda$1$0$0$0(galleryViewModel);
                    }
                };
                mVar.G(objN);
            }
            PhotoPassFilterChip(strAsPhotoPassGlueText, eVarA, z, photoPassChipColors, (Function0) objN, mVar, 0);
            PhotoPassFilterSort photoPassFilterSort2 = PhotoPassFilterSort.OLDEST_FIRST;
            String strAsPhotoPassGlueText2 = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(photoPassFilterSort2.getSortNameRes(), mVar, 6));
            androidx.compose.ui.e eVarA2 = x2.a(aVar, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_filter_oldest_first_test_tag, mVar, 0)));
            boolean z2 = SortSection$lambda$0(v4Var) == photoPassFilterSort2;
            boolean zP2 = mVar.P(galleryViewModel);
            Object objN2 = mVar.N();
            if (zP2 || objN2 == n1.m.a.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.o
                    public final Object invoke() {
                        return PhotoPassGalleryFilterScreenKt.SortSection$lambda$1$0$1$0(galleryViewModel);
                    }
                };
                mVar.G(objN2);
            }
            PhotoPassFilterChip(strAsPhotoPassGlueText2, eVarA2, z2, photoPassChipColors, (Function0) objN2, mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SortSection$lambda$1$0$0$0(GalleryViewModel galleryViewModel) {
        galleryViewModel.selectFilterSort(PhotoPassFilterSort.NEWEST_FIRST);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SortSection$lambda$1$0$1$0(GalleryViewModel galleryViewModel) {
        galleryViewModel.selectFilterSort(PhotoPassFilterSort.OLDEST_FIRST);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SortSection$lambda$2(GalleryViewModel galleryViewModel, int i, n1.m mVar, int i2) {
        SortSection(galleryViewModel, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void Title(@Nullable n1.m mVar, final int i) {
        n1.m mVar2;
        n1.m mVarA = mVar.A(271025060);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(271025060, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.filter.ui.Title (PhotoPassGalleryFilterScreen.kt:124)");
            }
            mVar2 = mVarA;
            jg.j(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_gallery_filter_title, mVarA, 0)), p2.p(p2.r(x2.a(androidx.compose.ui.e.a, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_filter_header_test_tag, mVarA, 0))), 0.0f, e3.e.a(R.dimen.pp_gallery_filter_title_top_padding, mVarA, 0), 0.0f, e3.e.a(R.dimen.pp_gallery_filter_title_bottom_padding, mVarA, 0), 5, (Object) null), e3.e.a(R.dimen.pp_gallery_filter_title_padding, mVarA, 0), 0.0f, 2, (Object) null), PhotoPassColorsKt.getPhotoPassFilterGalleryTitleScreenColor(), (i3) null, PhotoPassTheme.INSTANCE.getTypography(mVarA, 6).mo451getTitleLargeXSAIIZE(), (n3.z) null, n3.e0.b.a(), (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar2, 1573248, 0, 262056);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.i
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryFilterScreenKt.Title$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Title$lambda$0(int i, n1.m mVar, int i2) {
        Title(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
