package com.disney.wdpro.photopasslib.gallery.ui.composables;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueTextKt;
import com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueTextSource;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassGalleryColors;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassThemeKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a7\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u000f\u0010\r\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u000f\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "", "header", "description", "Lkotlin/Function0;", "", "onClick", "PhotoPassPurchaseBanner", "(Landroidx/compose/ui/e;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/PhotoPassPurchaseBannerDimensions;", "photoPassPurchaseBannerDimensions", "(Ln1/m;I)Lcom/disney/wdpro/photopasslib/gallery/ui/composables/PhotoPassPurchaseBannerDimensions;", "PhotoPassPurchaseBannerWdwPreview", "(Ln1/m;I)V", "PhotoPassPurchaseBannerDlrPreview", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassPurchaseBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassPurchaseBanner.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/PhotoPassPurchaseBannerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,201:1\n1282#2,6:202\n1282#2,6:371\n70#3:208\n67#3,9:209\n70#3:282\n68#3,8:283\n77#3:321\n77#3:370\n80#4,6:218\n87#4,3:233\n90#4,2:242\n80#4,6:255\n87#4,3:270\n90#4,2:279\n80#4,6:291\n87#4,3:306\n90#4,2:315\n94#4:320\n80#4,6:332\n87#4,3:347\n90#4,2:356\n94#4:361\n94#4:365\n94#4:369\n391#5,9:224\n400#5:244\n391#5,9:261\n400#5:281\n391#5,9:297\n400#5,3:317\n391#5,9:338\n400#5,3:358\n401#5,2:363\n401#5,2:367\n4360#6,6:236\n4360#6,6:273\n4360#6,6:309\n4360#6,6:350\n99#7:245\n96#7,9:246\n106#7:366\n87#8:322\n84#8,9:323\n94#8:362\n774#9:377\n865#9,2:378\n*S KotlinDebug\n*F\n+ 1 PhotoPassPurchaseBanner.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/PhotoPassPurchaseBannerKt\n*L\n68#1:202,6\n168#1:371,6\n55#1:208\n55#1:209,9\n83#1:282\n83#1:283,8\n83#1:321\n55#1:370\n55#1:218,6\n55#1:233,3\n55#1:242,2\n76#1:255,6\n76#1:270,3\n76#1:279,2\n83#1:291,6\n83#1:306,3\n83#1:315,2\n83#1:320\n101#1:332,6\n101#1:347,3\n101#1:356,2\n101#1:361\n76#1:365\n55#1:369\n55#1:224,9\n55#1:244\n76#1:261,9\n76#1:281\n83#1:297,9\n83#1:317,3\n101#1:338,9\n101#1:358,3\n76#1:363,2\n55#1:367,2\n55#1:236,6\n76#1:273,6\n83#1:309,6\n101#1:350,6\n76#1:245\n76#1:246,9\n76#1:366\n101#1:322\n101#1:323,9\n101#1:362\n70#1:377\n70#1:378,2\n*E\n"})
public final class PhotoPassPurchaseBannerKt {
    public static final void PhotoPassPurchaseBanner(@Nullable androidx.compose.ui.e eVar, @NotNull final String str, @NotNull final String str2, @NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        Intrinsics.checkNotNullParameter(str, "header");
        Intrinsics.checkNotNullParameter(str2, "description");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        n1.m mVarA = mVar.A(1120370094);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(function0) ? 2048 : 1024;
        }
        int i5 = i3;
        if (mVarA.e((i5 & 1171) != 1170, i5 & 1)) {
            androidx.compose.ui.e eVar4 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(1120370094, i5, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassPurchaseBanner (PhotoPassPurchaseBanner.kt:52)");
            }
            PhotoPassPurchaseBannerDimensions photoPassPurchaseBannerDimensions = photoPassPurchaseBannerDimensions(mVarA, 0);
            androidx.compose.ui.e eVarH = i3.h(eVar4, 0.0f, 1, (Object) null);
            float borderWidth = photoPassPurchaseBannerDimensions.getBorderWidth();
            PhotoPassGalleryColors photoPassGalleryColors = PhotoPassGalleryColors.INSTANCE;
            androidx.compose.ui.e eVarC = androidx.compose.foundation.h.c(androidx.compose.foundation.m.h(eVarH, borderWidth, photoPassGalleryColors.m456getEmptyGalleryBuyPhotosBorder0d7_KjU(), o0.h.d(photoPassPurchaseBannerDimensions.getCornerRadius())), photoPassGalleryColors.m472getPurchaseBannerBackground0d7_KjU(), o0.h.d(photoPassPurchaseBannerDimensions.getCornerRadius()));
            androidx.compose.ui.e eVar5 = eVar4;
            androidx.compose.ui.e eVarJ = androidx.compose.foundation.z.j(eVarC, false, (String) null, (g3.j) null, (f0.m) null, function0, 15, (Object) null);
            boolean z = ((i5 & 896) == 256) | ((i5 & 112) == 32);
            Object objN = mVarA.N();
            if (z || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.v2
                    public final Object invoke(Object obj) {
                        return PhotoPassPurchaseBannerKt.PhotoPassPurchaseBanner$lambda$0$0(str, str2, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarP = androidx.compose.foundation.layout.p2.p(g3.u.e(eVarJ, true, (Function1) objN), 0.0f, photoPassPurchaseBannerDimensions.getPaddingVertical(), 1, (Object) null);
            b2.e.a aVar = b2.e.a;
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar.o(), false);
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
            z4.b(mVarA2, d0VarI, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            b2.e.c cVarI = aVar.i();
            androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.p2.r(i3.h(aVar3, 0.0f, 1, (Object) null), photoPassPurchaseBannerDimensions.getIconMarginStart(), 0.0f, photoPassPurchaseBannerDimensions.getArrowEndPadding(), 0.0f, 10, (Object) null);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            x2.d0 d0VarB = c3.b(jVar.j(), cVarI, mVarA, 48);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarR);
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
            n1.m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarB, aVar2.e());
            z4.b(mVarA3, i0VarF2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar2.f());
            g3 g3Var = g3.a;
            b2.e eVarE3 = aVar.e();
            androidx.compose.ui.e eVarC2 = androidx.compose.foundation.h.c(i3.r(aVar3, photoPassPurchaseBannerDimensions.getIconContainerSize()), photoPassGalleryColors.m473getPurchaseBannerIconBackground0d7_KjU(), o0.h.d(photoPassPurchaseBannerDimensions.getIconContainerRadius()));
            x2.d0 d0VarI2 = androidx.compose.foundation.layout.q.i(eVarE3, false);
            int iHashCode3 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF3 = mVarA.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA, eVarC2);
            Function0 function0A3 = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A3);
            } else {
                mVarA.g();
            }
            n1.m mVarA4 = z4.a(mVarA);
            z4.b(mVarA4, d0VarI2, aVar2.e());
            z4.b(mVarA4, i0VarF3, aVar2.g());
            Function2 function2B3 = aVar2.b();
            if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode3))) {
                mVarA4.G(Integer.valueOf(iHashCode3));
                mVarA4.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA4, eVarE4, aVar2.f());
            androidx.compose.foundation.d1.c(e3.d.c(R.drawable.ic_buy_photos, mVarA, 0), (String) null, i3.r(aVar3, photoPassPurchaseBannerDimensions.getIconSize()), (b2.e) null, (x2.h) null, 0.0f, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, photoPassGalleryColors.m457getEmptyGalleryBuyPhotosIconTint0d7_KjU(), 0, 2, (Object) null), mVarA, 1572912, 56);
            mVarA.i();
            androidx.compose.ui.e eVarR2 = androidx.compose.foundation.layout.p2.r(f3.d(g3Var, aVar3, 1.0f, false, 2, (Object) null), photoPassPurchaseBannerDimensions.getTextMarginStart(), 0.0f, 0.0f, 0.0f, 14, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(jVar.k(), aVar.k(), mVarA, 0);
            int iHashCode4 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF4 = mVarA.f();
            androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA, eVarR2);
            Function0 function0A4 = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A4);
            } else {
                mVarA.g();
            }
            n1.m mVarA5 = z4.a(mVarA);
            z4.b(mVarA5, d0VarA, aVar2.e());
            z4.b(mVarA5, i0VarF4, aVar2.g());
            Function2 function2B4 = aVar2.b();
            if (mVarA5.z() || !Intrinsics.areEqual(mVarA5.N(), Integer.valueOf(iHashCode4))) {
                mVarA5.G(Integer.valueOf(iHashCode4));
                mVarA5.c(Integer.valueOf(iHashCode4), function2B4);
            }
            z4.b(mVarA5, eVarE5, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            PhotoPassGlueTextSource.FromString fromString = new PhotoPassGlueTextSource.FromString(str);
            long jM459getEmptyGalleryBuyPhotosText0d7_KjU = photoPassGalleryColors.m459getEmptyGalleryBuyPhotosText0d7_KjU();
            long headerSize = photoPassPurchaseBannerDimensions.getHeaderSize();
            n3.e0.a aVar4 = n3.e0.b;
            PhotoPassGlueTextKt.m412PhotoPassGlueTextjsLyaag(null, fromString, jM459getEmptyGalleryBuyPhotosText0d7_KjU, headerSize, aVar4.b(), null, 0L, 0, 0, null, mVarA, 24960, 993);
            PhotoPassGlueTextKt.m412PhotoPassGlueTextjsLyaag(null, new PhotoPassGlueTextSource.FromString(str2), photoPassGalleryColors.m458getEmptyGalleryBuyPhotosSubtext0d7_KjU(), photoPassPurchaseBannerDimensions.getDescriptionSize(), aVar4.f(), null, 0L, 0, 0, null, mVarA, 24960, 993);
            mVar2 = mVarA;
            mVar2.i();
            androidx.compose.foundation.d1.c(e3.d.c(R.drawable.missing_photos_banner_arrow, mVar2, 0), (String) null, i3.r(aVar3, photoPassPurchaseBannerDimensions.getArrowSize()), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVar2, 48, 120);
            mVar2.i();
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar5;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.w2
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassPurchaseBannerKt.PhotoPassPurchaseBanner$lambda$2(eVar3, str, str2, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassPurchaseBanner$lambda$0$0(String str, String str2, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        List listListOf = CollectionsKt.listOf(new String[]{str, str2});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        g3.d0.f0(g0Var, CollectionsKt.joinToString$default(arrayList, ". ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        g3.d0.q0(g0Var, g3.j.b.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassPurchaseBanner$lambda$2(androidx.compose.ui.e eVar, String str, String str2, Function0 function0, int i, int i2, n1.m mVar, int i3) {
        PhotoPassPurchaseBanner(eVar, str, str2, function0, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void PhotoPassPurchaseBannerDlrPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(261268525);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(261268525, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassPurchaseBannerDlrPreview (PhotoPassPurchaseBanner.kt:188)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$PhotoPassPurchaseBannerKt.INSTANCE.m322getLambda$2105180776$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.y2
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassPurchaseBannerKt.PhotoPassPurchaseBannerDlrPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassPurchaseBannerDlrPreview$lambda$0(int i, n1.m mVar, int i2) {
        PhotoPassPurchaseBannerDlrPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void PhotoPassPurchaseBannerWdwPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1483219597);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1483219597, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassPurchaseBannerWdwPreview (PhotoPassPurchaseBanner.kt:175)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$PhotoPassPurchaseBannerKt.INSTANCE.m323getLambda$883229704$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.x2
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassPurchaseBannerKt.PhotoPassPurchaseBannerWdwPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassPurchaseBannerWdwPreview$lambda$0(int i, n1.m mVar, int i2) {
        PhotoPassPurchaseBannerWdwPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final PhotoPassPurchaseBannerDimensions photoPassPurchaseBannerDimensions(n1.m mVar, int i) {
        if (n1.w.P()) {
            n1.w.Y(-139559835, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.photoPassPurchaseBannerDimensions (PhotoPassPurchaseBanner.kt:167)");
        }
        Object objN = mVar.N();
        if (objN == n1.m.a.a()) {
            objN = new PurchaseBannerPortraitDimensions();
            mVar.G(objN);
        }
        PurchaseBannerPortraitDimensions purchaseBannerPortraitDimensions = (PurchaseBannerPortraitDimensions) objN;
        if (n1.w.P()) {
            n1.w.X();
        }
        return purchaseBannerPortraitDimensions;
    }
}
