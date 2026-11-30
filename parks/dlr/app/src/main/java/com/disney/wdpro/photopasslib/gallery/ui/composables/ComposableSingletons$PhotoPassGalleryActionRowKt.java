package com.disney.wdpro.photopasslib.gallery.ui.composables;

import androidx.compose.foundation.layout.f3;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueTextKt;
import com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueTextSource;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassGalleryColors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.z4;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassGalleryActionRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassGalleryActionRow.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/ComposableSingletons$PhotoPassGalleryActionRowKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,158:1\n113#2:159\n113#2:160\n113#2:167\n113#2:168\n113#2:169\n113#2:170\n113#2:212\n113#2:219\n113#2:220\n113#2:221\n1282#3,6:161\n1282#3,6:213\n87#4:171\n84#4,9:172\n94#4:211\n80#5,6:181\n87#5,3:196\n90#5,2:205\n94#5:210\n391#6,9:187\n400#6,3:207\n4360#7,6:199\n*S KotlinDebug\n*F\n+ 1 PhotoPassGalleryActionRow.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/ComposableSingletons$PhotoPassGalleryActionRowKt\n*L\n116#1:159\n102#1:160\n105#1:167\n106#1:168\n107#1:169\n138#1:170\n128#1:212\n131#1:219\n132#1:220\n133#1:221\n104#1:161,6\n130#1:213,6\n135#1:171\n135#1:172,9\n135#1:211\n135#1:181,6\n135#1:196,3\n135#1:205,2\n135#1:210\n135#1:187,9\n135#1:207,3\n135#1:199,6\n*E\n"})
public final class ComposableSingletons$PhotoPassGalleryActionRowKt {

    @NotNull
    public static final ComposableSingletons$PhotoPassGalleryActionRowKt INSTANCE = new ComposableSingletons$PhotoPassGalleryActionRowKt();

    /* JADX INFO: renamed from: lambda$-159315432, reason: not valid java name */
    @NotNull
    private static Function3<f3, n1.m, Integer, Unit> f21lambda$159315432 = v1.v.c(-159315432, false, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.r
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$PhotoPassGalleryActionRowKt.lambda__159315432$lambda$0((f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1119233698, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f20lambda$1119233698 = v1.v.c(-1119233698, false, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.s
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PhotoPassGalleryActionRowKt.lambda__1119233698$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1968732265, reason: not valid java name */
    @NotNull
    private static Function3<f3, n1.m, Integer, Unit> f23lambda$1968732265 = v1.v.c(-1968732265, false, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.t
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$PhotoPassGalleryActionRowKt.lambda__1968732265$lambda$0((f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1661427439, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f22lambda$1661427439 = v1.v.c(-1661427439, false, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.u
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PhotoPassGalleryActionRowKt.lambda__1661427439$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1119233698$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1119233698, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.ComposableSingletons$PhotoPassGalleryActionRowKt.lambda$-1119233698.<anonymous> (PhotoPassGalleryActionRow.kt:99)");
            }
            int i2 = R.drawable.missing_photos_link_icon;
            float fH = x3.h.h(32);
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.p
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN);
            }
            float f = 16;
            PhotoPassGalleryActionRowKt.m359PhotoPassGalleryActionRow1nPm5Vs(i2, fH, "Button: Link Photos", (Function0) objN, x3.h.h(20), x3.h.h(f), x3.h.h(f), null, f21lambda$159315432, mVar, 102460848, 128);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__159315432$lambda$0(f3 f3Var, n1.m mVar, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(f3Var, "$this$PhotoPassGalleryActionRow");
        if ((i & 6) == 0) {
            i2 = i | (mVar.changed(f3Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVar.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-159315432, i2, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.ComposableSingletons$PhotoPassGalleryActionRowKt.lambda$-159315432.<anonymous> (PhotoPassGalleryActionRow.kt:108)");
            }
            PhotoPassGlueTextKt.m412PhotoPassGlueTextjsLyaag(androidx.compose.foundation.layout.p2.r(f3.d(f3Var, androidx.compose.ui.e.a, 1.0f, false, 2, (Object) null), x3.h.h(15), 0.0f, 0.0f, 0.0f, 14, (Object) null), new PhotoPassGlueTextSource.FromResource(R.string.pp_gallery_missing_photos_banner_link_photos_headline, null, 2, null), PhotoPassGalleryColors.INSTANCE.m467getMissingPhotosBannerSubheaderText0d7_KjU(), x3.w.i(16), n3.e0.b.b(), null, 0L, 0, 0, null, mVar, 28032, 992);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1661427439$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1661427439, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.ComposableSingletons$PhotoPassGalleryActionRowKt.lambda$-1661427439.<anonymous> (PhotoPassGalleryActionRow.kt:125)");
            }
            int i2 = R.drawable.ic_buy_photos;
            float fH = x3.h.h(40);
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.q
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN);
            }
            float f = 16;
            PhotoPassGalleryActionRowKt.m359PhotoPassGalleryActionRow1nPm5Vs(i2, fH, "Buy Photos", (Function0) objN, x3.h.h(20), x3.h.h(f), x3.h.h(f), null, f23lambda$1968732265, mVar, 102460848, 128);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1968732265$lambda$0(f3 f3Var, n1.m mVar, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(f3Var, "$this$PhotoPassGalleryActionRow");
        if ((i & 6) == 0) {
            i2 = i | (mVar.changed(f3Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVar.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1968732265, i2, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.ComposableSingletons$PhotoPassGalleryActionRowKt.lambda$-1968732265.<anonymous> (PhotoPassGalleryActionRow.kt:134)");
            }
            androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.p2.r(f3.d(f3Var, androidx.compose.ui.e.a, 1.0f, false, 2, (Object) null), x3.h.h(12), 0.0f, 0.0f, 0.0f, 14, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVar, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarR);
            z2.g.a aVar = z2.g.k0;
            Function0 function0A = aVar.a();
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
            z4.b(mVarA, d0VarA, aVar.e());
            z4.b(mVarA, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            PhotoPassGlueTextSource.FromString fromString = new PhotoPassGlueTextSource.FromString("Want to buy photos?");
            PhotoPassGalleryColors photoPassGalleryColors = PhotoPassGalleryColors.INSTANCE;
            long jM459getEmptyGalleryBuyPhotosText0d7_KjU = photoPassGalleryColors.m459getEmptyGalleryBuyPhotosText0d7_KjU();
            long jI = x3.w.i(16);
            n3.e0.a aVar2 = n3.e0.b;
            PhotoPassGlueTextKt.m412PhotoPassGlueTextjsLyaag(null, fromString, jM459getEmptyGalleryBuyPhotosText0d7_KjU, jI, aVar2.b(), null, 0L, 0, 0, null, mVar, 28032, 993);
            PhotoPassGlueTextKt.m412PhotoPassGlueTextjsLyaag(null, new PhotoPassGlueTextSource.FromString("Browse our photo products"), photoPassGalleryColors.m458getEmptyGalleryBuyPhotosSubtext0d7_KjU(), x3.w.i(14), aVar2.f(), null, 0L, 0, 0, null, mVar, 28032, 993);
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-1119233698$photopass_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m310getLambda$1119233698$photopass_release() {
        return f20lambda$1119233698;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-159315432$photopass_release, reason: not valid java name */
    public final Function3<f3, n1.m, Integer, Unit> m311getLambda$159315432$photopass_release() {
        return f21lambda$159315432;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-1661427439$photopass_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m312getLambda$1661427439$photopass_release() {
        return f22lambda$1661427439;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-1968732265$photopass_release, reason: not valid java name */
    public final Function3<f3, n1.m, Integer, Unit> m313getLambda$1968732265$photopass_release() {
        return f23lambda$1968732265;
    }
}
