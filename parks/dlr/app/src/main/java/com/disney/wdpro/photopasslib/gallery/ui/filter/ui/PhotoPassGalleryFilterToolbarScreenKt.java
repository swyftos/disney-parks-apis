package com.disney.wdpro.photopasslib.gallery.ui.filter.ui;

import androidx.compose.foundation.d1;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.k1;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.y0;
import androidx.compose.ui.platform.x2;
import com.disney.wdpro.photopass.services.configuration.PhotoPassFilterOptions;
import com.disney.wdpro.photopass.services.configuration.PhotoPassPark;
import com.disney.wdpro.photopass.services.model.filter.PhotoPassFilterLocation;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryActivityActions;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryViewModel;
import com.disney.wdpro.photopasslib.gallery.ui.filter.model.PhotoPassFilterSort;
import com.disney.wdpro.photopasslib.gallery.ui.model.PhotoPassGalleryButtonsState;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassColorsKt;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassTheme;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import i1.g7;
import i1.hf;
import i1.jf;
import i1.jg;
import i1.oc;
import i1.pc;
import i1.u1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.v4;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p0.i3;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001aA\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a1\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a1\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a)\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001b²\u0006\f\u0010\n\u001a\u00020\t8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0019\u001a\u00020\u000b8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\f\u001a\u0004\u0018\u00010\u000b8\nX\u008a\u0084\u0002²\u0006\f\u0010\u001a\u001a\u00020\r8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryViewModel;", "galleryViewModel", "Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryActivityActions;", "galleryActivityActions", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;", "photoPassPark", "", "PhotoPassGalleryFilterToolbarScreen", "(Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryViewModel;Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryActivityActions;Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;Ln1/m;I)V", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassFilterOptions;", "currentFilterOptions", "", "showLoader", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/PhotoPassGalleryButtonsState;", "galleryButtonsState", "PhotoPassFilterToolbar", "(Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryViewModel;Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryActivityActions;Lcom/disney/wdpro/photopass/services/configuration/PhotoPassFilterOptions;Lcom/disney/wdpro/photopass/services/configuration/PhotoPassPark;Ljava/lang/Boolean;Lcom/disney/wdpro/photopasslib/gallery/ui/model/PhotoPassGalleryButtonsState;Ln1/m;I)V", "filterAndSortEnabled", "FilterIconButton", "(Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryViewModel;Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryActivityActions;Ljava/lang/Boolean;ZLn1/m;I)V", "familyAndFriendsEnabled", "FamilyAndFriendsSwitch", "(Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryViewModel;Lcom/disney/wdpro/photopass/services/configuration/PhotoPassFilterOptions;Ljava/lang/Boolean;ZLn1/m;I)V", "PhotoPassFilterToolbarFilterChips", "(Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryViewModel;Lcom/disney/wdpro/photopass/services/configuration/PhotoPassFilterOptions;Ljava/lang/Boolean;Ln1/m;I)V", "showLocationAndSortSection", "currentGalleryButtonsState", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassGalleryFilterToolbarScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassGalleryFilterToolbarScreen.kt\ncom/disney/wdpro/photopasslib/gallery/ui/filter/ui/PhotoPassGalleryFilterToolbarScreenKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,289:1\n87#2:290\n84#2,9:291\n94#2:330\n80#3,6:300\n87#3,3:315\n90#3,2:324\n94#3:329\n80#3,6:337\n87#3,3:352\n90#3,2:361\n94#3:366\n80#3,6:390\n87#3,3:405\n90#3,2:414\n94#3:419\n80#3,6:432\n87#3,3:447\n90#3,2:456\n94#3:479\n391#4,9:306\n400#4,3:326\n391#4,9:343\n400#4,3:363\n391#4,9:396\n400#4,3:416\n391#4,9:438\n400#4:458\n401#4,2:477\n4360#5,6:318\n4360#5,6:355\n4360#5,6:408\n4360#5,6:450\n99#6,6:331\n106#6:367\n99#6:380\n96#6,9:381\n106#6:420\n99#6:421\n95#6,10:422\n106#6:480\n1282#7,6:368\n1282#7,6:374\n1282#7,6:459\n1282#7,6:465\n1282#7,6:471\n1282#7,6:485\n1282#7,6:492\n1282#7,6:499\n85#8:481\n85#8:482\n85#8:483\n85#8:484\n1869#9:491\n1870#9:498\n*S KotlinDebug\n*F\n+ 1 PhotoPassGalleryFilterToolbarScreen.kt\ncom/disney/wdpro/photopasslib/gallery/ui/filter/ui/PhotoPassGalleryFilterToolbarScreenKt\n*L\n80#1:290\n80#1:291,9\n80#1:330\n80#1:300,6\n80#1:315,3\n80#1:324,2\n80#1:329\n98#1:337,6\n98#1:352,3\n98#1:361,2\n98#1:366\n121#1:390,6\n121#1:405,3\n121#1:414,2\n121#1:419\n170#1:432,6\n170#1:447,3\n170#1:456,2\n170#1:479\n80#1:306,9\n80#1:326,3\n98#1:343,9\n98#1:363,3\n121#1:396,9\n121#1:416,3\n170#1:438,9\n170#1:458\n170#1:477,2\n80#1:318,6\n98#1:355,6\n121#1:408,6\n170#1:450,6\n98#1:331,6\n98#1:367\n121#1:380\n121#1:381,9\n121#1:420\n170#1:421\n170#1:422,10\n170#1:480\n123#1:368,6\n127#1:374,6\n175#1:459,6\n185#1:465,6\n206#1:471,6\n236#1:485,6\n266#1:492,6\n283#1:499,6\n75#1:481\n76#1:482\n77#1:483\n78#1:484\n247#1:491\n247#1:498\n*E\n"})
public final class PhotoPassGalleryFilterToolbarScreenKt {
    public static final void FamilyAndFriendsSwitch(@NotNull final GalleryViewModel galleryViewModel, @NotNull final PhotoPassFilterOptions photoPassFilterOptions, @Nullable final Boolean bool, final boolean z, @Nullable n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(galleryViewModel, "galleryViewModel");
        Intrinsics.checkNotNullParameter(photoPassFilterOptions, "currentFilterOptions");
        n1.m mVarA = mVar.A(-887136982);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(galleryViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(photoPassFilterOptions) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.changed(bool) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.t(z) ? 2048 : 1024;
        }
        if (mVarA.e((i2 & 1171) != 1170, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-887136982, i2, -1, "com.disney.wdpro.photopasslib.gallery.ui.filter.ui.FamilyAndFriendsSwitch (PhotoPassGalleryFilterToolbarScreen.kt:166)");
            }
            final String strAsPhotoPassGlueText = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_gallery_filter_header_include_fnf_switch, mVarA, 0));
            b2.e.c cVarI = b2.e.a.i();
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            x2.d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI, mVarA, 48);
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
            z4.b(mVarA2, d0VarB, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            g3 g3Var = g3.a;
            androidx.compose.ui.e eVarA = x2.a(aVar, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_gallery_filter_fnf_label_test_tag, mVarA, 0)));
            Object objN = mVarA.N();
            n1.m.a aVar3 = n1.m.a;
            if (objN == aVar3.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.j0
                    public final Object invoke(Object obj) {
                        return PhotoPassGalleryFilterToolbarScreenKt.FamilyAndFriendsSwitch$lambda$0$0$0((g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            int i3 = i2;
            jg.j(strAsPhotoPassGlueText, g3.u.c(eVarA, (Function1) objN), PhotoPassColorsKt.getPhotoPassFilterToolbarGalleryFFTextColor(), (i3) null, PhotoPassTheme.INSTANCE.getTypography(mVarA, 6).mo448getContentMediumXSAIIZE(), (n3.z) null, n3.e0.b.f(), (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA, 1573248, 0, 262056);
            androidx.compose.ui.e eVarB = f2.l.b(p2.r(x2.a(aVar, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_gallery_filter_fnf_toggle_test_tag, mVarA, 0))), e3.e.a(R.dimen.pp_gallery_filter_fnf_toggle_start_padding, mVarA, 0), 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.85f, 0.8f);
            boolean zChanged = mVarA.changed(strAsPhotoPassGlueText);
            Object objN2 = mVarA.N();
            if (zChanged || objN2 == aVar3.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.k0
                    public final Object invoke(Object obj) {
                        return PhotoPassGalleryFilterToolbarScreenKt.FamilyAndFriendsSwitch$lambda$0$1$0(strAsPhotoPassGlueText, (g3.g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            androidx.compose.ui.e eVarF = g3.u.f(eVarB, false, (Function1) objN2, 1, (Object) null);
            boolean z2 = z && !Intrinsics.areEqual(photoPassFilterOptions.getOnlyMine(), PhotoPassExtensionsUtils.FILTER_ITEM_OWN_ID);
            jf jfVar = jf.a;
            long photoPassFilterToolbarGallery_SwUnselectedThumbColor = PhotoPassColorsKt.getPhotoPassFilterToolbarGallery_SwUnselectedThumbColor();
            long photoPassFilterToolbarGallery_SwUnselectedTrackColor = PhotoPassColorsKt.getPhotoPassFilterToolbarGallery_SwUnselectedTrackColor();
            androidx.compose.ui.graphics.i0.a aVar4 = androidx.compose.ui.graphics.i0.b;
            boolean z3 = true;
            hf hfVarB = jfVar.b(PhotoPassColorsKt.getPhotoPassFilterToolbarGallery_SwSelectedThumbColor(), PhotoPassColorsKt.getPhotoPassFilterToolbarGallery_SwSelectedTrackColor(), aVar4.i(), 0L, photoPassFilterToolbarGallery_SwUnselectedThumbColor, photoPassFilterToolbarGallery_SwUnselectedTrackColor, aVar4.i(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA, 1794486, jf.c << 18, 65416);
            boolean z4 = (i3 & 896) == 256;
            if ((i3 & 7168) != 2048) {
                z3 = false;
            }
            boolean zP = z4 | z3 | mVarA.P(galleryViewModel);
            Object objN3 = mVarA.N();
            if (zP || objN3 == aVar3.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.l0
                    public final Object invoke(Object obj) {
                        return PhotoPassGalleryFilterToolbarScreenKt.FamilyAndFriendsSwitch$lambda$0$2$0(bool, z, galleryViewModel, ((Boolean) obj).booleanValue());
                    }
                };
                mVarA.G(objN3);
            }
            androidx.compose.material3.n.c(z2, (Function1) objN3, eVarF, ComposableSingletons$PhotoPassGalleryFilterToolbarScreenKt.INSTANCE.getLambda$836350082$photopass_release(), false, hfVarB, (f0.m) null, mVarA, 3072, 80);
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
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.m0
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryFilterToolbarScreenKt.FamilyAndFriendsSwitch$lambda$1(galleryViewModel, photoPassFilterOptions, bool, z, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FamilyAndFriendsSwitch$lambda$0$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FamilyAndFriendsSwitch$lambda$0$1$0(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FamilyAndFriendsSwitch$lambda$0$2$0(Boolean bool, boolean z, GalleryViewModel galleryViewModel, boolean z2) {
        if ((bool == null || Intrinsics.areEqual(bool, Boolean.FALSE)) && z) {
            galleryViewModel.toggleFamilyAndFriendsFilter();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FamilyAndFriendsSwitch$lambda$1(GalleryViewModel galleryViewModel, PhotoPassFilterOptions photoPassFilterOptions, Boolean bool, boolean z, int i, n1.m mVar, int i2) {
        FamilyAndFriendsSwitch(galleryViewModel, photoPassFilterOptions, bool, z, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void FilterIconButton(@NotNull final GalleryViewModel galleryViewModel, @NotNull final GalleryActivityActions galleryActivityActions, @Nullable final Boolean bool, final boolean z, @Nullable n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(galleryViewModel, "galleryViewModel");
        Intrinsics.checkNotNullParameter(galleryActivityActions, "galleryActivityActions");
        n1.m mVarA = mVar.A(1451560208);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(galleryViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? mVarA.changed(galleryActivityActions) : mVarA.P(galleryActivityActions) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.changed(bool) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.t(z) ? 2048 : 1024;
        }
        boolean z2 = true;
        if (mVarA.e((i2 & 1171) != 1170, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1451560208, i2, -1, "com.disney.wdpro.photopasslib.gallery.ui.filter.ui.FilterIconButton (PhotoPassGalleryFilterToolbarScreen.kt:118)");
            }
            String strAsPhotoPassGlueText = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_gallery_filter_header_cta, mVarA, 0));
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            Object objN = mVarA.N();
            n1.m.a aVar2 = n1.m.a;
            if (objN == aVar2.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.y
                    public final Object invoke(Object obj) {
                        return PhotoPassGalleryFilterToolbarScreenKt.FilterIconButton$lambda$0$0((g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarA = x2.a(g3.u.e(aVar, true, (Function1) objN), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_gallery_filter_cta_test_tag, mVarA, 0)));
            boolean z3 = (bool == null || Intrinsics.areEqual(bool, Boolean.FALSE)) && z;
            boolean zP = mVarA.P(galleryViewModel);
            if ((i2 & 112) != 32 && ((i2 & 64) == 0 || !mVarA.P(galleryActivityActions))) {
                z2 = false;
            }
            boolean z4 = zP | z2;
            Object objN2 = mVarA.N();
            if (z4 || objN2 == aVar2.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.z
                    public final Object invoke() {
                        return PhotoPassGalleryFilterToolbarScreenKt.FilterIconButton$lambda$1$0(galleryViewModel, galleryActivityActions);
                    }
                };
                mVarA.G(objN2);
            }
            androidx.compose.ui.e eVarJ = androidx.compose.foundation.z.j(eVarA, z3, (String) null, (g3.j) null, (f0.m) null, (Function0) objN2, 14, (Object) null);
            x2.d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarJ);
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
            z4.b(mVarA2, d0VarB, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            g3 g3Var = g3.a;
            d1.c(e3.d.c(R.drawable.pp_filter_items_icon, mVarA, 0), (String) null, androidx.compose.foundation.layout.i3.r(aVar, e3.e.a(R.dimen.pp_gallery_Filter_header_filter_cta_icon_size, mVarA, 0)), (b2.e) null, (x2.h) null, 0.0f, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, !z ? PhotoPassColorsKt.getPhotoPassFilterToolbarGalleryDisabledFilterTextColor() : PhotoPassColorsKt.getPhotoPassFilterToolbarGalleryFilterTextColor(), 0, 2, (Object) null), mVarA, 48, 56);
            l3.a(androidx.compose.foundation.layout.i3.w(aVar, e3.e.a(R.dimen.pp_gallery_filter_chips_padding, mVarA, 0)), mVarA, 0);
            mVar2 = mVarA;
            jg.j(strAsPhotoPassGlueText, (androidx.compose.ui.e) null, !z ? PhotoPassColorsKt.getPhotoPassFilterToolbarGalleryDisabledFilterTextColor() : PhotoPassColorsKt.getPhotoPassFilterToolbarGalleryFilterTextColor(), (i3) null, PhotoPassTheme.INSTANCE.getTypography(mVarA, 6).mo448getContentMediumXSAIIZE(), (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar2, 0, 0, 262122);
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
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.a0
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryFilterToolbarScreenKt.FilterIconButton$lambda$3(galleryViewModel, galleryActivityActions, bool, z, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterIconButton$lambda$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.q0(g0Var, g3.j.b.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterIconButton$lambda$1$0(GalleryViewModel galleryViewModel, GalleryActivityActions galleryActivityActions) {
        galleryViewModel.addMissingLocationFilterIfNeeded();
        galleryActivityActions.showFilterAndSortModal();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterIconButton$lambda$3(GalleryViewModel galleryViewModel, GalleryActivityActions galleryActivityActions, Boolean bool, boolean z, int i, n1.m mVar, int i2) {
        FilterIconButton(galleryViewModel, galleryActivityActions, bool, z, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PhotoPassFilterToolbar(@NotNull final GalleryViewModel galleryViewModel, @NotNull final GalleryActivityActions galleryActivityActions, @NotNull final PhotoPassFilterOptions photoPassFilterOptions, @NotNull final PhotoPassPark photoPassPark, @Nullable final Boolean bool, @NotNull final PhotoPassGalleryButtonsState photoPassGalleryButtonsState, @Nullable n1.m mVar, final int i) {
        int i2;
        Boolean bool2;
        Intrinsics.checkNotNullParameter(galleryViewModel, "galleryViewModel");
        Intrinsics.checkNotNullParameter(galleryActivityActions, "galleryActivityActions");
        Intrinsics.checkNotNullParameter(photoPassFilterOptions, "currentFilterOptions");
        Intrinsics.checkNotNullParameter(photoPassPark, "photoPassPark");
        Intrinsics.checkNotNullParameter(photoPassGalleryButtonsState, "galleryButtonsState");
        n1.m mVarA = mVar.A(1585225972);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(galleryViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? mVarA.changed(galleryActivityActions) : mVarA.P(galleryActivityActions) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(photoPassFilterOptions) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.w(photoPassPark.ordinal()) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            bool2 = bool;
            i2 |= mVarA.changed(bool2) ? 16384 : 8192;
        } else {
            bool2 = bool;
        }
        if ((196608 & i) == 0) {
            i2 |= mVarA.changed(photoPassGalleryButtonsState) ? 131072 : 65536;
        }
        int i3 = i2;
        if (mVarA.e((74899 & i3) != 74898, i3 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1585225972, i3, -1, "com.disney.wdpro.photopasslib.gallery.ui.filter.ui.PhotoPassFilterToolbar (PhotoPassGalleryFilterToolbarScreen.kt:96)");
            }
            androidx.compose.ui.e eVarA = x2.a(androidx.compose.foundation.layout.i3.b(androidx.compose.foundation.layout.i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), 0.0f, e3.e.a(R.dimen.pp_gallery_Filter_header_filter_cta_min_height, mVarA, 0), 1, (Object) null), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_filter_toolbar_test_tag, mVarA, 0)));
            x2.d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.h(), b2.e.a.i(), mVarA, 54);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarA);
            z2.g.a aVar = z2.g.k0;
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
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarB, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            g3 g3Var = g3.a;
            int i4 = i3 & 14;
            int i5 = (i3 >> 6) & 896;
            FilterIconButton(galleryViewModel, galleryActivityActions, bool2, photoPassGalleryButtonsState.getFilterAndSortEnabled(), mVarA, (i3 & 126) | i5);
            if (photoPassPark == PhotoPassPark.WDW) {
                mVarA.s(1908472739);
                FamilyAndFriendsSwitch(galleryViewModel, photoPassFilterOptions, bool, photoPassGalleryButtonsState.getFamilyAndFriendsEnabled(), mVarA, ((i3 >> 3) & 112) | i4 | i5);
            } else {
                mVarA.s(1902715698);
            }
            mVarA.q();
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.d0
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryFilterToolbarScreenKt.PhotoPassFilterToolbar$lambda$1(galleryViewModel, galleryActivityActions, photoPassFilterOptions, photoPassPark, bool, photoPassGalleryButtonsState, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassFilterToolbar$lambda$1(GalleryViewModel galleryViewModel, GalleryActivityActions galleryActivityActions, PhotoPassFilterOptions photoPassFilterOptions, PhotoPassPark photoPassPark, Boolean bool, PhotoPassGalleryButtonsState photoPassGalleryButtonsState, int i, n1.m mVar, int i2) {
        PhotoPassFilterToolbar(galleryViewModel, galleryActivityActions, photoPassFilterOptions, photoPassPark, bool, photoPassGalleryButtonsState, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PhotoPassFilterToolbarFilterChips(@NotNull final GalleryViewModel galleryViewModel, @NotNull final PhotoPassFilterOptions photoPassFilterOptions, @Nullable final Boolean bool, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(galleryViewModel, "galleryViewModel");
        Intrinsics.checkNotNullParameter(photoPassFilterOptions, "currentFilterOptions");
        n1.m mVarA = mVar.A(379719755);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(galleryViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(photoPassFilterOptions) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.changed(bool) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(379719755, i2, -1, "com.disney.wdpro.photopasslib.gallery.ui.filter.ui.PhotoPassFilterToolbarFilterChips (PhotoPassGalleryFilterToolbarScreen.kt:213)");
            }
            y0.g(x2.a(p2.r(androidx.compose.ui.e.a, 0.0f, 0.0f, 0.0f, e3.e.a(R.dimen.pp_gallery_filter_header_bottom_padding, mVarA, 0), 7, (Object) null), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_filter_toolbar_filter_chips_test_tag, mVarA, 0))), androidx.compose.foundation.layout.j.a.r(e3.e.a(R.dimen.pp_gallery_filter_chips_padding, mVarA, 0)), (androidx.compose.foundation.layout.j.m) null, (b2.e.c) null, 0, 0, v1.v.e(-1178641488, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.b0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PhotoPassGalleryFilterToolbarScreenKt.PhotoPassFilterToolbarFilterChips$lambda$0(photoPassFilterOptions, bool, galleryViewModel, (k1) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, 1572864, 60);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.c0
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryFilterToolbarScreenKt.PhotoPassFilterToolbarFilterChips$lambda$1(galleryViewModel, photoPassFilterOptions, bool, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassFilterToolbarFilterChips$lambda$0(PhotoPassFilterOptions photoPassFilterOptions, final Boolean bool, final GalleryViewModel galleryViewModel, k1 k1Var, n1.m mVar, int i) {
        int i2;
        n1.m mVar2 = mVar;
        Intrinsics.checkNotNullParameter(k1Var, "$this$FlowRow");
        int i3 = (i & 6) == 0 ? i | (mVar2.changed(k1Var) ? 4 : 2) : i;
        if (mVar2.e((i3 & 19) != 18, i3 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1178641488, i3, -1, "com.disney.wdpro.photopasslib.gallery.ui.filter.ui.PhotoPassFilterToolbarFilterChips.<anonymous> (PhotoPassGalleryFilterToolbarScreen.kt:221)");
            }
            Boolean showNewestFirst = photoPassFilterOptions.getShowNewestFirst();
            if (showNewestFirst == null) {
                mVar2.s(-1550808050);
                mVar2.q();
                i2 = 0;
            } else {
                mVar2.s(-1550808049);
                final boolean zBooleanValue = showNewestFirst.booleanValue();
                androidx.compose.ui.e eVarA = x2.a(androidx.compose.ui.e.a, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_gallery_filter_chip_0_test_tag, mVar2, 0)));
                i2 = 0;
                oc ocVarC = g7.a.c(0L, 0L, 0L, 0L, 0L, 0L, 0L, PhotoPassColorsKt.getPhotoPassFilterToolbarGalleryChipBackgroundColor(), 0L, PhotoPassColorsKt.getPhotoPassFilterToolbarGalleryChipTextColor(), 0L, 0L, mVar, 817889280, g7.d << 6, 3455);
                mVar2 = mVar;
                o0.g gVarD = o0.h.d(e3.e.a(R.dimen.pp_gallery_filter_header_chip_corner_radius, mVar2, 0));
                boolean zChanged = mVar2.changed(bool) | mVar2.P(galleryViewModel);
                Object objN = mVar2.N();
                if (zChanged || objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.x
                        public final Object invoke() {
                            return PhotoPassGalleryFilterToolbarScreenKt.PhotoPassFilterToolbarFilterChips$lambda$0$0$0$0(bool, galleryViewModel);
                        }
                    };
                    mVar2.G(objN);
                }
                u1.g(true, (Function0) objN, v1.v.e(350894374, true, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.e0
                    public final Object invoke(Object obj, Object obj2) {
                        return PhotoPassGalleryFilterToolbarScreenKt.PhotoPassFilterToolbarFilterChips$lambda$0$0$1(zBooleanValue, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVar2, 54), eVarA, false, (Function2) null, ComposableSingletons$PhotoPassGalleryFilterToolbarScreenKt.INSTANCE.getLambda$760802346$photopass_release(), gVarD, ocVarC, (pc) null, (androidx.compose.foundation.t) null, (f0.m) null, mVar2, 1573254, 0, 3632);
                mVar2.q();
            }
            List<PhotoPassFilterLocation> locations = photoPassFilterOptions.getLocations();
            if (locations == null) {
                mVar2.s(-1549325630);
            } else {
                mVar2.s(-1549325629);
                mVar2.s(1196949748);
                for (final PhotoPassFilterLocation photoPassFilterLocation : locations) {
                    androidx.compose.ui.e eVarA2 = x2.a(androidx.compose.ui.e.a, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_gallery_filter_chip_1_test_tag, mVar2, i2)));
                    oc ocVarC2 = g7.a.c(0L, 0L, 0L, 0L, 0L, 0L, 0L, PhotoPassColorsKt.getPhotoPassFilterToolbarGalleryChipBackgroundColor(), 0L, PhotoPassColorsKt.getPhotoPassFilterToolbarGalleryChipTextColor(), 0L, 0L, mVar, 817889280, g7.d << 6, 3455);
                    mVar2 = mVar;
                    o0.g gVarD2 = o0.h.d(e3.e.a(R.dimen.pp_gallery_filter_header_chip_corner_radius, mVar2, i2));
                    boolean zChanged2 = mVar2.changed(bool) | mVar2.P(galleryViewModel) | mVar2.P(photoPassFilterLocation);
                    Object objN2 = mVar2.N();
                    if (zChanged2 || objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.f0
                            public final Object invoke() {
                                return PhotoPassGalleryFilterToolbarScreenKt.PhotoPassFilterToolbarFilterChips$lambda$0$1$0$0$0(bool, galleryViewModel, photoPassFilterLocation);
                            }
                        };
                        mVar2.G(objN2);
                    }
                    u1.g(true, (Function0) objN2, v1.v.e(-2070090678, true, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.g0
                        public final Object invoke(Object obj, Object obj2) {
                            return PhotoPassGalleryFilterToolbarScreenKt.PhotoPassFilterToolbarFilterChips$lambda$0$1$0$1(photoPassFilterLocation, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVar2, 54), eVarA2, false, (Function2) null, ComposableSingletons$PhotoPassGalleryFilterToolbarScreenKt.INSTANCE.m395getLambda$441980730$photopass_release(), gVarD2, ocVarC2, (pc) null, (androidx.compose.foundation.t) null, (f0.m) null, mVar2, 1573254, 0, 3632);
                }
                mVar2.q();
            }
            mVar2.q();
            String strAsPhotoPassGlueText = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_gallery_filter_cta_clear_all, mVar2, i2));
            long photoPassFilterToolbarGalleryClearAllColor = PhotoPassColorsKt.getPhotoPassFilterToolbarGalleryClearAllColor();
            long jMo448getContentMediumXSAIIZE = PhotoPassTheme.INSTANCE.getTypography(mVar2, 6).mo448getContentMediumXSAIIZE();
            androidx.compose.ui.e eVarB = k1Var.b(x2.a(androidx.compose.ui.e.a, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_gallery_filter_clear_all_test_tag, mVar2, i2))), b2.e.a.i());
            boolean zChanged3 = mVar2.changed(bool) | mVar2.P(galleryViewModel);
            Object objN3 = mVar2.N();
            if (zChanged3 || objN3 == n1.m.a.a()) {
                objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.h0
                    public final Object invoke() {
                        return PhotoPassGalleryFilterToolbarScreenKt.PhotoPassFilterToolbarFilterChips$lambda$0$2$0(bool, galleryViewModel);
                    }
                };
                mVar2.G(objN3);
            }
            jg.j(strAsPhotoPassGlueText, androidx.compose.foundation.z.j(eVarB, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null), photoPassFilterToolbarGalleryClearAllColor, (i3) null, jMo448getContentMediumXSAIIZE, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar, 384, 0, 262120);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassFilterToolbarFilterChips$lambda$0$0$0$0(Boolean bool, GalleryViewModel galleryViewModel) {
        if (bool == null || Intrinsics.areEqual(bool, Boolean.FALSE)) {
            galleryViewModel.unSelectSortFilter();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassFilterToolbarFilterChips$lambda$0$0$1(boolean z, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(350894374, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.filter.ui.PhotoPassFilterToolbarFilterChips.<anonymous>.<anonymous>.<anonymous> (PhotoPassGalleryFilterToolbarScreen.kt:225)");
            }
            jg.j(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a((z ? PhotoPassFilterSort.NEWEST_FIRST : PhotoPassFilterSort.OLDEST_FIRST).getSortNameRes(), mVar, 0)), (androidx.compose.ui.e) null, PhotoPassColorsKt.getPhotoPassFilterToolbarGalleryChipTextColor(), (i3) null, PhotoPassTheme.INSTANCE.getTypography(mVar, 6).mo448getContentMediumXSAIIZE(), (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar, 384, 0, 262122);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassFilterToolbarFilterChips$lambda$0$1$0$0$0(Boolean bool, GalleryViewModel galleryViewModel, PhotoPassFilterLocation photoPassFilterLocation) {
        if (bool == null || Intrinsics.areEqual(bool, Boolean.FALSE)) {
            galleryViewModel.unSelectLocationFilter(photoPassFilterLocation, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassFilterToolbarFilterChips$lambda$0$1$0$1(PhotoPassFilterLocation photoPassFilterLocation, n1.m mVar, int i) {
        String locationName;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2070090678, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.filter.ui.PhotoPassFilterToolbarFilterChips.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PhotoPassGalleryFilterToolbarScreen.kt:250)");
            }
            if (Intrinsics.areEqual(photoPassFilterLocation.getId(), PhotoPassFilterLocation.Companion.getDEFAULT_FILTER_LOCATION().getId())) {
                mVar.s(1364118415);
                locationName = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.pp_gallery_filter_default_location, mVar, 0));
                mVar.q();
            } else {
                mVar.s(1364258659);
                mVar.q();
                locationName = photoPassFilterLocation.getLocationName();
            }
            jg.j(locationName, (androidx.compose.ui.e) null, PhotoPassColorsKt.getPhotoPassFilterToolbarGalleryChipTextColor(), (i3) null, PhotoPassTheme.INSTANCE.getTypography(mVar, 6).mo448getContentMediumXSAIIZE(), (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar, 384, 0, 262122);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassFilterToolbarFilterChips$lambda$0$2$0(Boolean bool, GalleryViewModel galleryViewModel) {
        if (bool == null || Intrinsics.areEqual(bool, Boolean.FALSE)) {
            galleryViewModel.resetFilter(false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassFilterToolbarFilterChips$lambda$1(GalleryViewModel galleryViewModel, PhotoPassFilterOptions photoPassFilterOptions, Boolean bool, int i, n1.m mVar, int i2) {
        PhotoPassFilterToolbarFilterChips(galleryViewModel, photoPassFilterOptions, bool, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PhotoPassGalleryFilterToolbarScreen(@NotNull final GalleryViewModel galleryViewModel, @NotNull final GalleryActivityActions galleryActivityActions, @NotNull final PhotoPassPark photoPassPark, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(galleryViewModel, "galleryViewModel");
        Intrinsics.checkNotNullParameter(galleryActivityActions, "galleryActivityActions");
        Intrinsics.checkNotNullParameter(photoPassPark, "photoPassPark");
        n1.m mVarA = mVar.A(-514047494);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(galleryViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? mVarA.changed(galleryActivityActions) : mVarA.P(galleryActivityActions) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.w(photoPassPark.ordinal()) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-514047494, i2, -1, "com.disney.wdpro.photopasslib.gallery.ui.filter.ui.PhotoPassGalleryFilterToolbarScreen (PhotoPassGalleryFilterToolbarScreen.kt:72)");
            }
            v4 v4VarA = w5.a.a(galleryViewModel.getCurrentFilterOptions(), (androidx.lifecycle.e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVarA, 0, 7);
            v4 v4VarA2 = w5.a.a(galleryViewModel.getShowToolbarLocationsFiltered(), (androidx.lifecycle.e0) null, (androidx.lifecycle.u.b) null, (CoroutineContext) null, mVarA, 0, 7);
            v4 v4VarD = w1.c.d(galleryViewModel.getShowLoader(), mVarA, 0);
            v4 v4VarC = w1.c.c(galleryViewModel.getGalleryButtonsState(), PhotoPassGalleryButtonsState.INSTANCE.getINITIAL_STATE(), mVarA, 48);
            androidx.compose.ui.e eVarP = p2.p(androidx.compose.ui.e.a, e3.e.a(R.dimen.pp_gallery_filter_title_section_horizontal_padding, mVarA, 0), 0.0f, 2, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarP);
            z2.g.a aVar = z2.g.k0;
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
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            int i3 = i2;
            int i4 = i3 & 14;
            PhotoPassFilterToolbar(galleryViewModel, galleryActivityActions, PhotoPassGalleryFilterToolbarScreen$lambda$0(v4VarA), photoPassPark, PhotoPassGalleryFilterToolbarScreen$lambda$2(v4VarD), PhotoPassGalleryFilterToolbarScreen$lambda$3(v4VarC), mVarA, (i3 & 126) | ((i3 << 3) & 7168));
            if (PhotoPassGalleryFilterToolbarScreen$lambda$1(v4VarA2)) {
                mVarA.s(681270469);
                PhotoPassFilterToolbarFilterChips(galleryViewModel, PhotoPassGalleryFilterToolbarScreen$lambda$0(v4VarA), PhotoPassGalleryFilterToolbarScreen$lambda$2(v4VarD), mVarA, i4);
            } else {
                mVarA.s(676495570);
            }
            mVarA.q();
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.filter.ui.i0
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryFilterToolbarScreenKt.PhotoPassGalleryFilterToolbarScreen$lambda$5(galleryViewModel, galleryActivityActions, photoPassPark, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final PhotoPassFilterOptions PhotoPassGalleryFilterToolbarScreen$lambda$0(v4<PhotoPassFilterOptions> v4Var) {
        return (PhotoPassFilterOptions) v4Var.getValue();
    }

    private static final boolean PhotoPassGalleryFilterToolbarScreen$lambda$1(v4<Boolean> v4Var) {
        return ((Boolean) v4Var.getValue()).booleanValue();
    }

    private static final Boolean PhotoPassGalleryFilterToolbarScreen$lambda$2(v4<Boolean> v4Var) {
        return (Boolean) v4Var.getValue();
    }

    private static final PhotoPassGalleryButtonsState PhotoPassGalleryFilterToolbarScreen$lambda$3(v4<PhotoPassGalleryButtonsState> v4Var) {
        return (PhotoPassGalleryButtonsState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGalleryFilterToolbarScreen$lambda$5(GalleryViewModel galleryViewModel, GalleryActivityActions galleryActivityActions, PhotoPassPark photoPassPark, int i, n1.m mVar, int i2) {
        PhotoPassGalleryFilterToolbarScreen(galleryViewModel, galleryActivityActions, photoPassPark, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
