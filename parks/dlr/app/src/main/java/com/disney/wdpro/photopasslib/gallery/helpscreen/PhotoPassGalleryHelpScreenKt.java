package com.disney.wdpro.photopasslib.gallery.helpscreen;

import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.z;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.x1;
import com.disney.wdpro.photopass.services.dto.CBAnalytics;
import com.disney.wdpro.photopass.services.dto.CBHelpScreenV2;
import com.disney.wdpro.photopass.services.dto.CBHelpScreenV2Item;
import com.disney.wdpro.photopass.services.dto.CBHelpScreenV2Section;
import com.disney.wdpro.photopass.services.dto.CBMedia;
import com.disney.wdpro.photopass.services.dto.CBNavigateTo;
import com.disney.wdpro.photopass.services.dto.CBText;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.analytics.AnalyticsTrackActions;
import com.disney.wdpro.photopasslib.gallery.ui.PhotoPassMissingPhotosHelpActivityActions;
import com.disney.wdpro.photopasslib.gallery.ui.missingphotos.PhotoPassMissingPhotosHelpViewModel;
import com.disney.wdpro.photopasslib.ui.NavigationType;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassColorsKt;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassTheme;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import d0.w0;
import i1.f6;
import i1.h7;
import i1.jg;
import i1.l7;
import ib.t;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.i0;
import n1.m;
import n1.v4;
import n1.w;
import n1.w3;
import n1.z4;
import n3.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\u000b\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a1\u0010\u0011\u001a\u00020\u00042\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a)\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a)\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001b\u0010\u001b\u001a\u00020\u0004*\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u000f\u0010\u001d\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u000f\u0010\u001f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001f\u0010\u001e¨\u0006\"²\u0006\u000e\u0010!\u001a\u0004\u0018\u00010 8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/missingphotos/PhotoPassMissingPhotosHelpViewModel;", "helpScreenViewModel", "Lcom/disney/wdpro/photopasslib/gallery/ui/PhotoPassMissingPhotosHelpActivityActions;", "helpActivityActions", "", "PhotoPassGalleryHelpScreen", "(Lcom/disney/wdpro/photopasslib/gallery/ui/missingphotos/PhotoPassMissingPhotosHelpViewModel;Lcom/disney/wdpro/photopasslib/gallery/ui/PhotoPassMissingPhotosHelpActivityActions;Ln1/m;I)V", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "screenTitle", "Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "closeIcon", "PhotoPassToolbar", "(Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBMedia;Lcom/disney/wdpro/photopasslib/gallery/ui/PhotoPassMissingPhotosHelpActivityActions;Ln1/m;I)V", "", "Lcom/disney/wdpro/photopass/services/dto/CBHelpScreenV2Section;", "sections", "navigationIcon", "PhotoPassHelpContent", "(Ljava/util/List;Lcom/disney/wdpro/photopass/services/dto/CBMedia;Lcom/disney/wdpro/photopasslib/gallery/ui/PhotoPassMissingPhotosHelpActivityActions;Ln1/m;I)V", "sectionData", "PhotoPassHelpSection", "(Lcom/disney/wdpro/photopass/services/dto/CBHelpScreenV2Section;Lcom/disney/wdpro/photopass/services/dto/CBMedia;Lcom/disney/wdpro/photopasslib/gallery/ui/PhotoPassMissingPhotosHelpActivityActions;Ln1/m;I)V", "Lcom/disney/wdpro/photopass/services/dto/CBHelpScreenV2Item;", "item", "PhotoPassHelpItem", "(Lcom/disney/wdpro/photopass/services/dto/CBHelpScreenV2Item;Lcom/disney/wdpro/photopass/services/dto/CBMedia;Lcom/disney/wdpro/photopasslib/gallery/ui/PhotoPassMissingPhotosHelpActivityActions;Ln1/m;I)V", "Landroidx/compose/foundation/layout/f3;", "PhotoPassCircleIcon", "(Landroidx/compose/foundation/layout/f3;Lcom/disney/wdpro/photopass/services/dto/CBHelpScreenV2Item;Ln1/m;I)V", "PhotoPassToolbarPreview", "(Ln1/m;I)V", "PhotoPassHelpContentPreview", "Lcom/disney/wdpro/photopass/services/dto/CBHelpScreenV2;", "helpScreenData", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassGalleryHelpScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassGalleryHelpScreen.kt\ncom/disney/wdpro/photopasslib/gallery/helpscreen/PhotoPassGalleryHelpScreenKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,286:1\n87#2:287\n83#2,10:288\n94#2:328\n87#2:376\n84#2,9:377\n94#2:418\n87#2:419\n84#2,9:420\n87#2:456\n84#2,9:457\n94#2:499\n94#2:503\n87#2:547\n84#2,9:548\n94#2:587\n80#3,6:298\n87#3,3:313\n90#3,2:322\n94#3:327\n80#3,6:339\n87#3,3:354\n90#3,2:363\n94#3:374\n80#3,6:386\n87#3,3:401\n90#3,2:410\n94#3:417\n80#3,6:429\n87#3,3:444\n90#3,2:453\n80#3,6:466\n87#3,3:481\n90#3,2:490\n94#3:498\n94#3:502\n80#3,6:520\n87#3,3:535\n90#3,2:544\n80#3,6:557\n87#3,3:572\n90#3,2:581\n94#3:586\n94#3:590\n80#3,6:601\n87#3,3:616\n90#3,2:625\n94#3:630\n391#4,9:304\n400#4,3:324\n391#4,9:345\n400#4:365\n401#4,2:372\n391#4,9:392\n400#4:412\n401#4,2:415\n391#4,9:435\n400#4:455\n391#4,9:472\n400#4:492\n401#4,2:496\n401#4,2:500\n391#4,9:526\n400#4:546\n391#4,9:563\n400#4,3:583\n401#4,2:588\n391#4,9:607\n400#4,3:627\n4360#5,6:316\n4360#5,6:357\n4360#5,6:404\n4360#5,6:447\n4360#5,6:484\n4360#5,6:538\n4360#5,6:575\n4360#5,6:619\n99#6:329\n96#6,9:330\n106#6:375\n99#6:510\n96#6,9:511\n106#6:591\n1282#7,6:366\n1282#7,6:504\n1869#8,2:413\n1878#8,3:493\n70#9:592\n68#9,8:593\n77#9:631\n85#10:632\n1#11:633\n*S KotlinDebug\n*F\n+ 1 PhotoPassGalleryHelpScreen.kt\ncom/disney/wdpro/photopasslib/gallery/helpscreen/PhotoPassGalleryHelpScreenKt\n*L\n61#1:287\n61#1:288,10\n61#1:328\n100#1:376\n100#1:377,9\n100#1:418\n118#1:419\n118#1:420,9\n142#1:456\n142#1:457,9\n142#1:499\n118#1:503\n198#1:547\n198#1:548,9\n198#1:587\n61#1:298,6\n61#1:313,3\n61#1:322,2\n61#1:327\n71#1:339,6\n71#1:354,3\n71#1:363,2\n71#1:374\n100#1:386,6\n100#1:401,3\n100#1:410,2\n100#1:417\n118#1:429,6\n118#1:444,3\n118#1:453,2\n142#1:466,6\n142#1:481,3\n142#1:490,2\n142#1:498\n118#1:502\n176#1:520,6\n176#1:535,3\n176#1:544,2\n198#1:557,6\n198#1:572,3\n198#1:581,2\n198#1:586\n176#1:590\n233#1:601,6\n233#1:616,3\n233#1:625,2\n233#1:630\n61#1:304,9\n61#1:324,3\n71#1:345,9\n71#1:365\n71#1:372,2\n100#1:392,9\n100#1:412\n100#1:415,2\n118#1:435,9\n118#1:455\n142#1:472,9\n142#1:492\n142#1:496,2\n118#1:500,2\n176#1:526,9\n176#1:546\n198#1:563,9\n198#1:583,3\n176#1:588,2\n233#1:607,9\n233#1:627,3\n61#1:316,6\n71#1:357,6\n100#1:404,6\n118#1:447,6\n142#1:484,6\n176#1:538,6\n198#1:575,6\n233#1:619,6\n71#1:329\n71#1:330,9\n71#1:375\n176#1:510\n176#1:511,9\n176#1:591\n79#1:366,6\n182#1:504,6\n106#1:413,2\n154#1:493,3\n233#1:592\n233#1:593,8\n233#1:631\n59#1:632\n*E\n"})
public final class PhotoPassGalleryHelpScreenKt {
    public static final void PhotoPassCircleIcon(@NotNull final f3 f3Var, @NotNull final CBHelpScreenV2Item cBHelpScreenV2Item, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(f3Var, "<this>");
        Intrinsics.checkNotNullParameter(cBHelpScreenV2Item, "item");
        m mVarA = mVar.A(1996552031);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(f3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(cBHelpScreenV2Item) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (w.P()) {
                w.Y(1996552031, i2, -1, "com.disney.wdpro.photopasslib.gallery.helpscreen.PhotoPassCircleIcon (PhotoPassGalleryHelpScreen.kt:231)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarC = androidx.compose.foundation.h.c(i3.r(aVar, e3.e.a(R.dimen.pp_help_screen_section_icon_background, mVarA, 0)), PhotoPassColorsKt.getBlue_100_a85(), o0.h.g());
            b2.e.a aVar2 = b2.e.a;
            androidx.compose.ui.e eVarB = f3Var.b(eVarC, aVar2.i());
            d0 d0VarI = q.i(aVar2.e(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarB);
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
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarI, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            CBMedia icon = cBHelpScreenV2Item.getIcon();
            String src = icon != null ? icon.getSrc() : null;
            CBMedia icon2 = cBHelpScreenV2Item.getIcon();
            t.a(src, icon2 != null ? icon2.getAccessibility() : null, i3.r(aVar, e3.e.a(R.dimen.pp_help_screen_section_icon_size, mVarA, 0)), (Function1) null, (Function1) null, (b2.e) null, (x2.h) null, 0.0f, (j0) null, 0, false, mVarA, 0, 0, 2040);
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.helpscreen.h
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryHelpScreenKt.PhotoPassCircleIcon$lambda$1(f3Var, cBHelpScreenV2Item, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassCircleIcon$lambda$1(f3 f3Var, CBHelpScreenV2Item cBHelpScreenV2Item, int i, m mVar, int i2) {
        PhotoPassCircleIcon(f3Var, cBHelpScreenV2Item, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PhotoPassGalleryHelpScreen(@NotNull final PhotoPassMissingPhotosHelpViewModel photoPassMissingPhotosHelpViewModel, @NotNull final PhotoPassMissingPhotosHelpActivityActions photoPassMissingPhotosHelpActivityActions, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(photoPassMissingPhotosHelpViewModel, "helpScreenViewModel");
        Intrinsics.checkNotNullParameter(photoPassMissingPhotosHelpActivityActions, "helpActivityActions");
        m mVarA = mVar.A(-1409724098);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(photoPassMissingPhotosHelpViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? mVarA.changed(photoPassMissingPhotosHelpActivityActions) : mVarA.P(photoPassMissingPhotosHelpActivityActions) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (w.P()) {
                w.Y(-1409724098, i2, -1, "com.disney.wdpro.photopasslib.gallery.helpscreen.PhotoPassGalleryHelpScreen (PhotoPassGalleryHelpScreen.kt:57)");
            }
            v4 v4VarD = w1.c.d(photoPassMissingPhotosHelpViewModel.getHelpScreenData(), mVarA, 0);
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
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
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            g0 g0Var = g0.a;
            CBHelpScreenV2 cBHelpScreenV2PhotoPassGalleryHelpScreen$lambda$0 = PhotoPassGalleryHelpScreen$lambda$0(v4VarD);
            CBText screenTitle = cBHelpScreenV2PhotoPassGalleryHelpScreen$lambda$0 != null ? cBHelpScreenV2PhotoPassGalleryHelpScreen$lambda$0.getScreenTitle() : null;
            CBHelpScreenV2 cBHelpScreenV2PhotoPassGalleryHelpScreen$lambda$1 = PhotoPassGalleryHelpScreen$lambda$0(v4VarD);
            int i3 = (i2 << 3) & 896;
            PhotoPassToolbar(screenTitle, cBHelpScreenV2PhotoPassGalleryHelpScreen$lambda$1 != null ? cBHelpScreenV2PhotoPassGalleryHelpScreen$lambda$1.getCloseIcon() : null, photoPassMissingPhotosHelpActivityActions, mVarA, i3);
            CBHelpScreenV2 cBHelpScreenV2PhotoPassGalleryHelpScreen$lambda$2 = PhotoPassGalleryHelpScreen$lambda$0(v4VarD);
            List sections = cBHelpScreenV2PhotoPassGalleryHelpScreen$lambda$2 != null ? cBHelpScreenV2PhotoPassGalleryHelpScreen$lambda$2.getSections() : null;
            CBHelpScreenV2 cBHelpScreenV2PhotoPassGalleryHelpScreen$lambda$3 = PhotoPassGalleryHelpScreen$lambda$0(v4VarD);
            PhotoPassHelpContent(sections, cBHelpScreenV2PhotoPassGalleryHelpScreen$lambda$3 != null ? cBHelpScreenV2PhotoPassGalleryHelpScreen$lambda$3.getItemNavigationIcon() : null, photoPassMissingPhotosHelpActivityActions, mVarA, i3);
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.helpscreen.g
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryHelpScreenKt.PhotoPassGalleryHelpScreen$lambda$2(photoPassMissingPhotosHelpViewModel, photoPassMissingPhotosHelpActivityActions, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final CBHelpScreenV2 PhotoPassGalleryHelpScreen$lambda$0(v4<CBHelpScreenV2> v4Var) {
        return (CBHelpScreenV2) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGalleryHelpScreen$lambda$2(PhotoPassMissingPhotosHelpViewModel photoPassMissingPhotosHelpViewModel, PhotoPassMissingPhotosHelpActivityActions photoPassMissingPhotosHelpActivityActions, int i, m mVar, int i2) {
        PhotoPassGalleryHelpScreen(photoPassMissingPhotosHelpViewModel, photoPassMissingPhotosHelpActivityActions, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PhotoPassHelpContent(@Nullable final List<CBHelpScreenV2Section> list, @Nullable final CBMedia cBMedia, @NotNull final PhotoPassMissingPhotosHelpActivityActions photoPassMissingPhotosHelpActivityActions, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(photoPassMissingPhotosHelpActivityActions, "helpActivityActions");
        m mVarA = mVar.A(-1751334205);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(cBMedia) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? mVarA.changed(photoPassMissingPhotosHelpActivityActions) : mVarA.P(photoPassMissingPhotosHelpActivityActions) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (w.P()) {
                w.Y(-1751334205, i2, -1, "com.disney.wdpro.photopasslib.gallery.helpscreen.PhotoPassHelpContent (PhotoPassGalleryHelpScreen.kt:98)");
            }
            androidx.compose.ui.e eVarI = l2.i(androidx.compose.foundation.h.d(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), PhotoPassColorsKt.getPhotoPassHelpScreen_BackgroundContentColor(), (x1) null, 2, (Object) null), l2.d(0, mVarA, 0, 1), false, (w0) null, false, 14, (Object) null);
            d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarI);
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
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            g0 g0Var = g0.a;
            if (list == null) {
                mVarA.s(1159182855);
            } else {
                mVarA.s(1159182856);
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    PhotoPassHelpSection((CBHelpScreenV2Section) it.next(), cBMedia, photoPassMissingPhotosHelpActivityActions, mVarA, i2 & 1008);
                }
            }
            mVarA.q();
            l3.a(i3.i(androidx.compose.ui.e.a, e3.e.a(R.dimen.pp_help_screen_bottom_margin, mVarA, 0)), mVarA, 0);
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.helpscreen.k
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryHelpScreenKt.PhotoPassHelpContent$lambda$1(list, cBMedia, photoPassMissingPhotosHelpActivityActions, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassHelpContent$lambda$1(List list, CBMedia cBMedia, PhotoPassMissingPhotosHelpActivityActions photoPassMissingPhotosHelpActivityActions, int i, m mVar, int i2) {
        PhotoPassHelpContent(list, cBMedia, photoPassMissingPhotosHelpActivityActions, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PhotoPassHelpContentPreview(@Nullable m mVar, final int i) {
        m mVarA = mVar.A(926829817);
        if (mVarA.e(i != 0, i & 1)) {
            if (w.P()) {
                w.Y(926829817, i, -1, "com.disney.wdpro.photopasslib.gallery.helpscreen.PhotoPassHelpContentPreview (PhotoPassGalleryHelpScreen.kt:262)");
            }
            PhotoPassHelpContent(CollectionsKt.listOf(new CBHelpScreenV2Section(new CBText("Section #1", (String) null, (String) null, (String) null, (String) null, 30, (DefaultConstructorMarker) null), new CBText("Description of Section #1", (String) null, (String) null, (String) null, (String) null, 30, (DefaultConstructorMarker) null), CollectionsKt.listOf(new CBHelpScreenV2Item(new CBText("Item #1", (String) null, (String) null, (String) null, (String) null, 30, (DefaultConstructorMarker) null), new CBText("Description of Item #1", (String) null, (String) null, (String) null, (String) null, 30, (DefaultConstructorMarker) null), (CBMedia) null, (CBNavigateTo) null, 12, (DefaultConstructorMarker) null)))), null, new PhotoPassMissingPhotosHelpActivityActions() { // from class: com.disney.wdpro.photopasslib.gallery.helpscreen.PhotoPassGalleryHelpScreenKt$PhotoPassHelpContentPreview$dummyHelpActivityActions$1
                @Override // com.disney.wdpro.photopasslib.gallery.ui.PhotoPassMissingPhotosHelpActivityActions
                public void navigateBack() {
                }

                @Override // com.disney.wdpro.photopasslib.gallery.ui.PhotoPassMissingPhotosHelpActivityActions
                public void navigateToDeepLinkFromActivity(String deeplink) {
                    Intrinsics.checkNotNullParameter(deeplink, "deeplink");
                }

                @Override // com.disney.wdpro.photopasslib.gallery.ui.PhotoPassMissingPhotosHelpActivityActions
                public void navigateUrlFromActivity(String url) {
                    Intrinsics.checkNotNullParameter(url, "url");
                }

                @Override // com.disney.wdpro.photopasslib.gallery.ui.PhotoPassMissingPhotosHelpActivityActions
                public void sendAnalytics(CBAnalytics analytics, String trackState) {
                    Intrinsics.checkNotNullParameter(analytics, "analytics");
                    Intrinsics.checkNotNullParameter(trackState, "trackState");
                }
            }, mVarA, 48);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.helpscreen.b
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryHelpScreenKt.PhotoPassHelpContentPreview$lambda$0(i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassHelpContentPreview$lambda$0(int i, m mVar, int i2) {
        PhotoPassHelpContentPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PhotoPassHelpItem(@NotNull final CBHelpScreenV2Item cBHelpScreenV2Item, @Nullable final CBMedia cBMedia, @NotNull final PhotoPassMissingPhotosHelpActivityActions photoPassMissingPhotosHelpActivityActions, @Nullable m mVar, final int i) {
        int i2;
        m mVar2;
        int i3;
        int i4;
        androidx.compose.ui.e eVar;
        String str;
        Intrinsics.checkNotNullParameter(cBHelpScreenV2Item, "item");
        Intrinsics.checkNotNullParameter(photoPassMissingPhotosHelpActivityActions, "helpActivityActions");
        m mVarA = mVar.A(-753595188);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(cBHelpScreenV2Item) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(cBMedia) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? mVarA.changed(photoPassMissingPhotosHelpActivityActions) : mVarA.P(photoPassMissingPhotosHelpActivityActions) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (w.P()) {
                w.Y(-753595188, i2, -1, "com.disney.wdpro.photopasslib.gallery.helpscreen.PhotoPassHelpItem (PhotoPassGalleryHelpScreen.kt:174)");
            }
            androidx.compose.ui.e eVar2 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarO = p2.o(eVar2, e3.e.a(R.dimen.pp_help_screen_item_padding_horizontal, mVarA, 0), e3.e.a(R.dimen.pp_help_screen_item_padding_vertical, mVarA, 0));
            boolean zP = mVarA.P(cBHelpScreenV2Item) | ((i2 & 896) == 256 || ((i2 & 512) != 0 && mVarA.P(photoPassMissingPhotosHelpActivityActions)));
            Object objN = mVarA.N();
            if (zP || objN == m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.helpscreen.i
                    public final Object invoke() {
                        return PhotoPassGalleryHelpScreenKt.PhotoPassHelpItem$lambda$0$0(cBHelpScreenV2Item, photoPassMissingPhotosHelpActivityActions);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarJ = z.j(eVarO, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN, 15, (Object) null);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.e eVarJ2 = jVar.j();
            b2.e.a aVar = b2.e.a;
            d0 d0VarB = c3.b(eVarJ2, aVar.l(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarJ);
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
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarB, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            g3 g3Var = g3.a;
            PhotoPassCircleIcon(g3Var, cBHelpScreenV2Item, mVarA, ((i2 << 3) & 112) | 6);
            androidx.compose.ui.e eVarP = p2.p(f3.d(g3Var, eVar2, 1.0f, false, 2, (Object) null), e3.e.a(R.dimen.pp_help_screen_item_text_padding_horizontal, mVarA, 0), 0.0f, 2, (Object) null);
            d0 d0VarA = c0.a(jVar.k(), aVar.k(), mVarA, 0);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarP);
            Function0 function0A2 = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarA, aVar2.e());
            z4.b(mVarA3, i0VarF2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar2.f());
            g0 g0Var = g0.a;
            CBText title = cBHelpScreenV2Item.getTitle();
            if (title == null) {
                mVarA.s(1438806592);
                mVarA.q();
                eVar = eVar2;
                i3 = 0;
                i4 = 1;
            } else {
                mVarA.s(1438806593);
                String text = title.getText();
                if (text == null) {
                    text = "";
                }
                androidx.compose.ui.e eVarH = i3.h(eVar2, 0.0f, 1, (Object) null);
                int iF = u3.j.b.f();
                long jMo453getTitleSmallXSAIIZE = PhotoPassTheme.INSTANCE.getTypography(mVarA, 6).mo453getTitleSmallXSAIIZE();
                String hex = title.getHex();
                i3 = 0;
                i4 = 1;
                eVar = eVar2;
                jg.j(text, eVarH, hex != null ? PhotoPassExtensionsUtils.toComposeColor(hex) : androidx.compose.ui.graphics.i0.b.j(), (p0.i3) null, jMo453getTitleSmallXSAIIZE, (n3.z) null, PhotoPassExtensionsUtils.toComposeFontWeight(title.getFontWeight()), (n3.m) null, 0L, (u3.k) null, u3.j.h(iF), 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA, 48, 0, 261032);
                mVarA = mVarA;
                Unit unit = Unit.INSTANCE;
                mVarA.q();
            }
            l3.a(i3.i(eVar, e3.e.a(R.dimen.pp_help_screen_item_title_description_space, mVarA, i3)), mVarA, i3);
            CBText description = cBHelpScreenV2Item.getDescription();
            if (description == null) {
                mVarA.s(1439331639);
                mVarA.q();
                str = null;
            } else {
                mVarA.s(1439331640);
                String text2 = description.getText();
                String str2 = text2 != null ? text2 : "";
                androidx.compose.ui.e eVarH2 = i3.h(eVar, 0.0f, i4, (Object) null);
                int iF2 = u3.j.b.f();
                PhotoPassTheme photoPassTheme = PhotoPassTheme.INSTANCE;
                long jMo449getContentSmallXSAIIZE = photoPassTheme.getTypography(mVarA, 6).mo449getContentSmallXSAIIZE();
                long jMo450getLineHeightMediumXSAIIZE = photoPassTheme.getTypography(mVarA, 6).mo450getLineHeightMediumXSAIIZE();
                String hex2 = description.getHex();
                str = null;
                m mVar3 = mVarA;
                jg.j(str2, eVarH2, hex2 != null ? PhotoPassExtensionsUtils.toComposeColor(hex2) : androidx.compose.ui.graphics.i0.b.j(), (p0.i3) null, jMo449getContentSmallXSAIIZE, (n3.z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(iF2), jMo450getLineHeightMediumXSAIIZE, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar3, 48, 0, 259048);
                mVarA = mVar3;
                Unit unit2 = Unit.INSTANCE;
                mVarA.q();
            }
            mVarA.i();
            mVar2 = mVarA;
            t.a(cBMedia != null ? cBMedia.getSrc() : str, cBMedia != null ? cBMedia.getAccessibility() : str, i3.r(g3Var.b(eVar, aVar.i()), e3.e.a(R.dimen.pp_help_screen_section_item_nav_icon_size, mVarA, i3)), (Function1) null, (Function1) null, (b2.e) null, (x2.h) null, 0.0f, (j0) null, 0, false, mVar2, 0, 0, 2040);
            mVar2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.helpscreen.j
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryHelpScreenKt.PhotoPassHelpItem$lambda$2(cBHelpScreenV2Item, cBMedia, photoPassMissingPhotosHelpActivityActions, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassHelpItem$lambda$0$0(CBHelpScreenV2Item cBHelpScreenV2Item, PhotoPassMissingPhotosHelpActivityActions photoPassMissingPhotosHelpActivityActions) {
        CBNavigateTo navigateTo;
        String link;
        String link2;
        CBAnalytics analytics;
        CBNavigateTo navigateTo2 = cBHelpScreenV2Item.getNavigateTo();
        if (navigateTo2 != null && (analytics = navigateTo2.getAnalytics()) != null) {
            photoPassMissingPhotosHelpActivityActions.sendAnalytics(analytics, AnalyticsTrackActions.TRACK_STATE_MISSING_PHOTOS_HELP);
        }
        CBNavigateTo navigateTo3 = cBHelpScreenV2Item.getNavigateTo();
        String type = navigateTo3 != null ? navigateTo3.getType() : null;
        if (Intrinsics.areEqual(type, NavigationType.DEEPLINK.getTypeName())) {
            CBNavigateTo navigateTo4 = cBHelpScreenV2Item.getNavigateTo();
            if (navigateTo4 != null && (link2 = navigateTo4.getLink()) != null) {
                photoPassMissingPhotosHelpActivityActions.navigateToDeepLinkFromActivity(link2);
            }
        } else if (Intrinsics.areEqual(type, NavigationType.URL.getTypeName()) && (navigateTo = cBHelpScreenV2Item.getNavigateTo()) != null && (link = navigateTo.getLink()) != null) {
            photoPassMissingPhotosHelpActivityActions.navigateUrlFromActivity(link);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassHelpItem$lambda$2(CBHelpScreenV2Item cBHelpScreenV2Item, CBMedia cBMedia, PhotoPassMissingPhotosHelpActivityActions photoPassMissingPhotosHelpActivityActions, int i, m mVar, int i2) {
        PhotoPassHelpItem(cBHelpScreenV2Item, cBMedia, photoPassMissingPhotosHelpActivityActions, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PhotoPassHelpSection(@NotNull final CBHelpScreenV2Section cBHelpScreenV2Section, @Nullable final CBMedia cBMedia, @NotNull final PhotoPassMissingPhotosHelpActivityActions photoPassMissingPhotosHelpActivityActions, @Nullable m mVar, final int i) {
        int i2;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(cBHelpScreenV2Section, "sectionData");
        Intrinsics.checkNotNullParameter(photoPassMissingPhotosHelpActivityActions, "helpActivityActions");
        m mVarA = mVar.A(1220454274);
        int i5 = (i & 6) == 0 ? (mVarA.P(cBHelpScreenV2Section) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i5 |= mVarA.P(cBMedia) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i5 |= (i & 512) == 0 ? mVarA.changed(photoPassMissingPhotosHelpActivityActions) : mVarA.P(photoPassMissingPhotosHelpActivityActions) ? 256 : 128;
        }
        if (mVarA.e((i5 & 147) != 146, i5 & 1)) {
            if (w.P()) {
                w.Y(1220454274, i5, -1, "com.disney.wdpro.photopasslib.gallery.helpscreen.PhotoPassHelpSection (PhotoPassGalleryHelpScreen.kt:116)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarR = p2.r(p2.p(i3.h(aVar, 0.0f, 1, (Object) null), e3.e.a(R.dimen.pp_help_screen_section_horizontal_padding, mVarA, 0), 0.0f, 2, (Object) null), 0.0f, e3.e.a(R.dimen.pp_help_screen_section_top_padding, mVarA, 0), 0.0f, 0.0f, 13, (Object) null);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK = jVar.k();
            b2.e.a aVar2 = b2.e.a;
            d0 d0VarA = c0.a(mVarK, aVar2.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarR);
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
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            g0 g0Var = g0.a;
            CBText title = cBHelpScreenV2Section.getTitle();
            if (title == null) {
                mVarA.s(-1199853045);
                mVarA.q();
                i4 = i5;
                i2 = 1;
                i3 = 0;
            } else {
                mVarA.s(-1199853044);
                String text = title.getText();
                if (text == null) {
                    text = "";
                }
                e0 composeFontWeight = PhotoPassExtensionsUtils.toComposeFontWeight(title.getFontWeight());
                String hex = title.getHex();
                i2 = 1;
                i3 = 0;
                i4 = i5;
                jg.j(text, (androidx.compose.ui.e) null, hex != null ? PhotoPassExtensionsUtils.toComposeColor(hex) : androidx.compose.ui.graphics.i0.b.j(), (p0.i3) null, PhotoPassTheme.INSTANCE.getTypography(mVarA, 6).mo453getTitleSmallXSAIIZE(), (n3.z) null, composeFontWeight, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA, 0, 0, 262058);
                mVarA = mVarA;
                Unit unit = Unit.INSTANCE;
                mVarA.q();
            }
            l3.a(i3.i(aVar, e3.e.a(R.dimen.pp_help_screen_section_title_description_space, mVarA, i3)), mVarA, i3);
            CBText description = cBHelpScreenV2Section.getDescription();
            if (description == null) {
                mVarA.s(-1199418208);
            } else {
                mVarA.s(-1199418207);
                String text2 = description.getText();
                String str = text2 != null ? text2 : "";
                PhotoPassTheme photoPassTheme = PhotoPassTheme.INSTANCE;
                long jMo449getContentSmallXSAIIZE = photoPassTheme.getTypography(mVarA, 6).mo449getContentSmallXSAIIZE();
                long jMo450getLineHeightMediumXSAIIZE = photoPassTheme.getTypography(mVarA, 6).mo450getLineHeightMediumXSAIIZE();
                String hex2 = description.getHex();
                m mVar2 = mVarA;
                jg.j(str, (androidx.compose.ui.e) null, hex2 != null ? PhotoPassExtensionsUtils.toComposeColor(hex2) : androidx.compose.ui.graphics.i0.b.j(), (p0.i3) null, jMo449getContentSmallXSAIIZE, (n3.z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, jMo450getLineHeightMediumXSAIIZE, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar2, 0, 0, 260074);
                mVarA = mVar2;
                Unit unit2 = Unit.INSTANCE;
            }
            mVarA.q();
            l3.a(i3.i(aVar, e3.e.a(R.dimen.pp_help_screen_section_title_item_margin, mVarA, i3)), mVarA, i3);
            androidx.compose.ui.e eVarA = f2.e.a(androidx.compose.foundation.h.d(f2.m.a(aVar, e3.e.a(R.dimen.pp_help_screen_section_elevation, mVarA, i3), o0.h.d(e3.e.a(R.dimen.pp_help_screen_section_items_corner_radius, mVarA, i3)), true, PhotoPassColorsKt.getPhotoPassHelpScreen_ShadowAmbientColor(), PhotoPassColorsKt.getPhotoPassHelpScreen_ShadowSpotColor()), androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null), o0.h.d(e3.e.a(R.dimen.pp_help_screen_section_items_corner_radius, mVarA, i3)));
            d0 d0VarA2 = c0.a(jVar.k(), aVar2.k(), mVarA, i3);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, i3));
            i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarA);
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
            m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarA2, aVar3.e());
            z4.b(mVarA3, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar3.f());
            List items = cBHelpScreenV2Section.getItems();
            if (items == null) {
                mVarA.s(-140278352);
                mVarA.q();
            } else {
                mVarA.s(-140278351);
                int i6 = i3;
                for (Object obj : items) {
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    CBHelpScreenV2Item cBHelpScreenV2Item = (CBHelpScreenV2Item) obj;
                    List items2 = cBHelpScreenV2Section.getItems();
                    int size = items2 != null ? items2.size() : i2;
                    int i8 = i4;
                    PhotoPassHelpItem(cBHelpScreenV2Item, cBMedia, photoPassMissingPhotosHelpActivityActions, mVarA, i8 & 1008);
                    if (i6 < size - 1) {
                        mVarA.s(208018508);
                        f6.c(p2.p(androidx.compose.ui.e.a, e3.e.a(R.dimen.pp_help_screen_section_horizontal_padding, mVarA, i3), 0.0f, 2, (Object) null), e3.e.a(R.dimen.pp_help_screen_divider_thickness, mVarA, i3), e3.a.a(R.color.grey_100, mVarA, i3), mVarA, 0, 0);
                    } else {
                        mVarA.s(2146489815);
                    }
                    mVarA.q();
                    i6 = i7;
                    i4 = i8;
                }
                mVarA.q();
                Unit unit3 = Unit.INSTANCE;
            }
            mVarA.i();
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.helpscreen.a
                public final Object invoke(Object obj2, Object obj3) {
                    return PhotoPassGalleryHelpScreenKt.PhotoPassHelpSection$lambda$1(cBHelpScreenV2Section, cBMedia, photoPassMissingPhotosHelpActivityActions, i, (m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassHelpSection$lambda$1(CBHelpScreenV2Section cBHelpScreenV2Section, CBMedia cBMedia, PhotoPassMissingPhotosHelpActivityActions photoPassMissingPhotosHelpActivityActions, int i, m mVar, int i2) {
        PhotoPassHelpSection(cBHelpScreenV2Section, cBMedia, photoPassMissingPhotosHelpActivityActions, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PhotoPassToolbar(@Nullable final CBText cBText, @Nullable final CBMedia cBMedia, @NotNull final PhotoPassMissingPhotosHelpActivityActions photoPassMissingPhotosHelpActivityActions, @Nullable m mVar, final int i) {
        int i2;
        m mVar2;
        Intrinsics.checkNotNullParameter(photoPassMissingPhotosHelpActivityActions, "helpActivityActions");
        m mVarA = mVar.A(-1908814952);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(cBText) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(cBMedia) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? mVarA.changed(photoPassMissingPhotosHelpActivityActions) : mVarA.P(photoPassMissingPhotosHelpActivityActions) ? 256 : 128;
        }
        boolean z = false;
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (w.P()) {
                w.Y(-1908814952, i2, -1, "com.disney.wdpro.photopasslib.gallery.helpscreen.PhotoPassToolbar (PhotoPassGalleryHelpScreen.kt:69)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarP = p2.p(i3.i(i3.h(aVar, 0.0f, 1, (Object) null), e3.e.a(R.dimen.pp_toolbar_height, mVarA, 0)), e3.e.a(R.dimen.pp_toolbar_horizontal_padding, mVarA, 0), 0.0f, 2, (Object) null);
            d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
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
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarB, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            g3 g3Var = g3.a;
            androidx.compose.ui.e eVarR = i3.r(aVar, e3.e.a(R.dimen.pp_help_screen_back_icon_size, mVarA, 0));
            if ((i2 & 896) == 256 || ((i2 & 512) != 0 && mVarA.P(photoPassMissingPhotosHelpActivityActions))) {
                z = true;
            }
            Object objN = mVarA.N();
            if (z || objN == m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.helpscreen.d
                    public final Object invoke() {
                        return PhotoPassGalleryHelpScreenKt.PhotoPassToolbar$lambda$0$0$0(photoPassMissingPhotosHelpActivityActions);
                    }
                };
                mVarA.G(objN);
            }
            l7.c((Function0) objN, eVarR, false, (h7) null, (f0.m) null, (x1) null, v.e(-1345066026, true, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.helpscreen.e
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryHelpScreenKt.PhotoPassToolbar$lambda$0$1(cBMedia, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, 1572864, 60);
            if (cBText == null) {
                mVarA.s(-1311182146);
                mVarA.q();
                mVar2 = mVarA;
            } else {
                mVarA.s(-1311182145);
                String text = cBText.getText();
                if (text == null) {
                    text = "";
                }
                androidx.compose.ui.e eVarD = f3.d(g3Var, aVar, 1.0f, false, 2, (Object) null);
                int iA = u3.j.b.a();
                e0 composeFontWeight = PhotoPassExtensionsUtils.toComposeFontWeight(cBText.getFontWeight());
                String hex = cBText.getHex();
                mVar2 = mVarA;
                jg.j(text, eVarD, hex != null ? PhotoPassExtensionsUtils.toComposeColor(hex) : androidx.compose.ui.graphics.i0.b.j(), (p0.i3) null, 0L, (n3.z) null, composeFontWeight, (n3.m) null, 0L, (u3.k) null, u3.j.h(iA), 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar2, 0, 0, 261048);
                mVar2.q();
            }
            mVar2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.helpscreen.f
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryHelpScreenKt.PhotoPassToolbar$lambda$1(cBText, cBMedia, photoPassMissingPhotosHelpActivityActions, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassToolbar$lambda$0$0$0(PhotoPassMissingPhotosHelpActivityActions photoPassMissingPhotosHelpActivityActions) {
        photoPassMissingPhotosHelpActivityActions.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassToolbar$lambda$0$1(CBMedia cBMedia, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1345066026, i, -1, "com.disney.wdpro.photopasslib.gallery.helpscreen.PhotoPassToolbar.<anonymous>.<anonymous> (PhotoPassGalleryHelpScreen.kt:81)");
            }
            t.a(cBMedia != null ? cBMedia.getSrc() : null, cBMedia != null ? cBMedia.getAccessibility() : null, (androidx.compose.ui.e) null, (Function1) null, (Function1) null, (b2.e) null, (x2.h) null, 0.0f, (j0) null, 0, false, mVar, 0, 0, 2044);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassToolbar$lambda$1(CBText cBText, CBMedia cBMedia, PhotoPassMissingPhotosHelpActivityActions photoPassMissingPhotosHelpActivityActions, int i, m mVar, int i2) {
        PhotoPassToolbar(cBText, cBMedia, photoPassMissingPhotosHelpActivityActions, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PhotoPassToolbarPreview(@Nullable m mVar, final int i) {
        m mVarA = mVar.A(1244345302);
        if (mVarA.e(i != 0, i & 1)) {
            if (w.P()) {
                w.Y(1244345302, i, -1, "com.disney.wdpro.photopasslib.gallery.helpscreen.PhotoPassToolbarPreview (PhotoPassGalleryHelpScreen.kt:247)");
            }
            PhotoPassToolbar(new CBText(AnalyticsTrackActions.PHOTO_PASS_FEATURE_NAME, "000000", (String) null, (String) null, (String) null, 28, (DefaultConstructorMarker) null), null, new PhotoPassMissingPhotosHelpActivityActions() { // from class: com.disney.wdpro.photopasslib.gallery.helpscreen.PhotoPassGalleryHelpScreenKt$PhotoPassToolbarPreview$dummyHelpActivityActions$1
                @Override // com.disney.wdpro.photopasslib.gallery.ui.PhotoPassMissingPhotosHelpActivityActions
                public void navigateBack() {
                }

                @Override // com.disney.wdpro.photopasslib.gallery.ui.PhotoPassMissingPhotosHelpActivityActions
                public void navigateToDeepLinkFromActivity(String deeplink) {
                    Intrinsics.checkNotNullParameter(deeplink, "deeplink");
                }

                @Override // com.disney.wdpro.photopasslib.gallery.ui.PhotoPassMissingPhotosHelpActivityActions
                public void navigateUrlFromActivity(String url) {
                    Intrinsics.checkNotNullParameter(url, "url");
                }

                @Override // com.disney.wdpro.photopasslib.gallery.ui.PhotoPassMissingPhotosHelpActivityActions
                public void sendAnalytics(CBAnalytics analytics, String trackState) {
                    Intrinsics.checkNotNullParameter(analytics, "analytics");
                    Intrinsics.checkNotNullParameter(trackState, "trackState");
                }
            }, mVarA, 48);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.helpscreen.c
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryHelpScreenKt.PhotoPassToolbarPreview$lambda$0(i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassToolbarPreview$lambda$0(int i, m mVar, int i2) {
        PhotoPassToolbarPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
