package com.disney.wdpro.photopasslib.gallery.ui.composables;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassPurchaseBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassPurchaseBanner.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/ComposableSingletons$PhotoPassPurchaseBannerKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,201:1\n113#2:202\n113#2:209\n1282#3,6:203\n1282#3,6:210\n*S KotlinDebug\n*F\n+ 1 PhotoPassPurchaseBanner.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/ComposableSingletons$PhotoPassPurchaseBannerKt\n*L\n182#1:202\n195#1:209\n181#1:203,6\n194#1:210,6\n*E\n"})
public final class ComposableSingletons$PhotoPassPurchaseBannerKt {

    @NotNull
    public static final ComposableSingletons$PhotoPassPurchaseBannerKt INSTANCE = new ComposableSingletons$PhotoPassPurchaseBannerKt();

    /* JADX INFO: renamed from: lambda$-883229704, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f33lambda$883229704 = v1.v.c(-883229704, false, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.d1
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PhotoPassPurchaseBannerKt.lambda__883229704$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-2105180776, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f32lambda$2105180776 = v1.v.c(-2105180776, false, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.e1
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PhotoPassPurchaseBannerKt.lambda__2105180776$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2105180776$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2105180776, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.ComposableSingletons$PhotoPassPurchaseBannerKt.lambda$-2105180776.<anonymous> (PhotoPassPurchaseBanner.kt:190)");
            }
            androidx.compose.ui.e eVarO = androidx.compose.foundation.layout.p2.o(androidx.compose.ui.e.a, x3.h.h(16), x3.h.h(12));
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.f1
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN);
            }
            PhotoPassPurchaseBannerKt.PhotoPassPurchaseBanner(eVarO, "Purchase individual photos", "Browse photo products for Disneyland", (Function0) objN, mVar, 3510, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__883229704$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-883229704, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.ComposableSingletons$PhotoPassPurchaseBannerKt.lambda$-883229704.<anonymous> (PhotoPassPurchaseBanner.kt:177)");
            }
            androidx.compose.ui.e eVarO = androidx.compose.foundation.layout.p2.o(androidx.compose.ui.e.a, x3.h.h(16), x3.h.h(12));
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.c1
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN);
            }
            PhotoPassPurchaseBannerKt.PhotoPassPurchaseBanner(eVarO, "Want to buy photos?", "Browse our photo products", (Function0) objN, mVar, 3510, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-2105180776$photopass_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m322getLambda$2105180776$photopass_release() {
        return f32lambda$2105180776;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-883229704$photopass_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m323getLambda$883229704$photopass_release() {
        return f33lambda$883229704;
    }
}
