package com.disney.wdpro.photopasslib.gallery.ui.composables;

import com.disney.wdpro.photopasslib.gallery.ui.composables.model.AdBannerCtaConfig;
import com.disney.wdpro.photopasslib.gallery.ui.composables.model.AdBannerStyledSpan;
import com.disney.wdpro.photopasslib.gallery.ui.composables.model.AdBannerTextConfig;
import com.disney.wdpro.photopasslib.gallery.ui.composables.model.GalleryAdBannerState;
import com.disney.wdpro.photopasslib.gallery.ui.composables.model.GalleryBannerPosition;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassGalleryColors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassGalleryAdBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassGalleryAdBanner.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/ComposableSingletons$PhotoPassGalleryAdBannerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,442:1\n1282#2,6:443\n1282#2,6:449\n1282#2,6:455\n1282#2,6:461\n1282#2,6:467\n1282#2,6:473\n1282#2,6:479\n1282#2,6:485\n*S KotlinDebug\n*F\n+ 1 PhotoPassGalleryAdBanner.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/ComposableSingletons$PhotoPassGalleryAdBannerKt\n*L\n314#1:443,6\n315#1:449,6\n353#1:455,6\n354#1:461,6\n389#1:467,6\n390#1:473,6\n435#1:479,6\n436#1:485,6\n*E\n"})
public final class ComposableSingletons$PhotoPassGalleryAdBannerKt {

    @NotNull
    public static final ComposableSingletons$PhotoPassGalleryAdBannerKt INSTANCE = new ComposableSingletons$PhotoPassGalleryAdBannerKt();

    /* JADX INFO: renamed from: lambda$-868603985, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f27lambda$868603985 = v1.v.c(-868603985, false, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.v
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PhotoPassGalleryAdBannerKt.lambda__868603985$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-514031895, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f25lambda$514031895 = v1.v.c(-514031895, false, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.y
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PhotoPassGalleryAdBannerKt.lambda__514031895$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1402435666, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f24lambda$1402435666 = v1.v.c(-1402435666, false, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.z
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PhotoPassGalleryAdBannerKt.lambda__1402435666$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-780894271, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f26lambda$780894271 = v1.v.c(-780894271, false, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.a0
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PhotoPassGalleryAdBannerKt.lambda__780894271$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1402435666$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1402435666, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.ComposableSingletons$PhotoPassGalleryAdBannerKt.lambda$-1402435666.<anonymous> (PhotoPassGalleryAdBanner.kt:362)");
            }
            long jM470getPromoBannerDefaultCtaBackground0d7_KjU = PhotoPassGalleryColors.INSTANCE.m470getPromoBannerDefaultCtaBackground0d7_KjU();
            n3.e0.a aVar = n3.e0.b;
            n3.e0 e0VarB = aVar.b();
            n3.z.a aVar2 = n3.z.b;
            GalleryAdBannerState galleryAdBannerState = new GalleryAdBannerState(null, new AdBannerTextConfig("Download your photos now!\n\nTap a photo below and select \"Download\" to begin.", jM470getPromoBannerDefaultCtaBackground0d7_KjU, 16.0f, e0VarB, aVar2.b(), u3.j.b.f(), GalleryBannerPosition.TOP_LEFT, true, CollectionsKt.listOf(new AdBannerStyledSpan("Tap a photo below and select \"Download\" to begin.", Float.valueOf(12.0f), aVar.f(), n3.z.c(aVar2.b()), null)), null), null, null, null, null);
            Object objN = mVar.N();
            n1.m.a aVar3 = n1.m.a;
            if (objN == aVar3.a()) {
                objN = new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.b0
                    public final Object invoke(Object obj, Object obj2) {
                        return ComposableSingletons$PhotoPassGalleryAdBannerKt.lambda__1402435666$lambda$0$0$0((String) obj, (String) obj2);
                    }
                };
                mVar.G(objN);
            }
            Function2 function2 = (Function2) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar3.a()) {
                objN2 = new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.c0
                    public final Object invoke(Object obj, Object obj2) {
                        return ComposableSingletons$PhotoPassGalleryAdBannerKt.lambda__1402435666$lambda$0$1$0((String) obj, (String) obj2);
                    }
                };
                mVar.G(objN2);
            }
            PhotoPassGalleryAdBannerKt.PhotoPassGalleryAdBanner(null, galleryAdBannerState, function2, (Function2) objN2, mVar, 3456, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1402435666$lambda$0$0$0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1402435666$lambda$0$1$0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__514031895$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-514031895, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.ComposableSingletons$PhotoPassGalleryAdBannerKt.lambda$-514031895.<anonymous> (PhotoPassGalleryAdBanner.kt:323)");
            }
            PhotoPassGalleryColors photoPassGalleryColors = PhotoPassGalleryColors.INSTANCE;
            long jM470getPromoBannerDefaultCtaBackground0d7_KjU = photoPassGalleryColors.m470getPromoBannerDefaultCtaBackground0d7_KjU();
            n3.e0.a aVar = n3.e0.b;
            GalleryAdBannerState galleryAdBannerState = new GalleryAdBannerState(null, null, new AdBannerTextConfig("Take home the magic with personalized photo products!", jM470getPromoBannerDefaultCtaBackground0d7_KjU, 18.0f, aVar.f(), n3.z.b.b(), u3.j.b.f(), GalleryBannerPosition.TOP_LEFT, true, CollectionsKt.emptyList(), null), new AdBannerCtaConfig("Learn More", photoPassGalleryColors.m471getPromoBannerDefaultText0d7_KjU(), photoPassGalleryColors.m470getPromoBannerDefaultCtaBackground0d7_KjU(), 12.0f, aVar.b(), GalleryBannerPosition.BOTTOM_LEFT, true, "mdx://photopass/ezprints/", "url", null), "mdx://photopass/ezprints/", "url");
            Object objN = mVar.N();
            n1.m.a aVar2 = n1.m.a;
            if (objN == aVar2.a()) {
                objN = new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.f0
                    public final Object invoke(Object obj, Object obj2) {
                        return ComposableSingletons$PhotoPassGalleryAdBannerKt.lambda__514031895$lambda$0$0$0((String) obj, (String) obj2);
                    }
                };
                mVar.G(objN);
            }
            Function2 function2 = (Function2) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar2.a()) {
                objN2 = new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.g0
                    public final Object invoke(Object obj, Object obj2) {
                        return ComposableSingletons$PhotoPassGalleryAdBannerKt.lambda__514031895$lambda$0$1$0((String) obj, (String) obj2);
                    }
                };
                mVar.G(objN2);
            }
            PhotoPassGalleryAdBannerKt.PhotoPassGalleryAdBanner(null, galleryAdBannerState, function2, (Function2) objN2, mVar, 3456, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__514031895$lambda$0$0$0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__514031895$lambda$0$1$0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__780894271$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-780894271, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.ComposableSingletons$PhotoPassGalleryAdBannerKt.lambda$-780894271.<anonymous> (PhotoPassGalleryAdBanner.kt:398)");
            }
            PhotoPassGalleryColors photoPassGalleryColors = PhotoPassGalleryColors.INSTANCE;
            long jM470getPromoBannerDefaultCtaBackground0d7_KjU = photoPassGalleryColors.m470getPromoBannerDefaultCtaBackground0d7_KjU();
            n3.e0.a aVar = n3.e0.b;
            n3.e0 e0VarF = aVar.f();
            n3.z.a aVar2 = n3.z.b;
            GalleryAdBannerState galleryAdBannerState = new GalleryAdBannerState(null, null, new AdBannerTextConfig("Upgrade your Annual Pass by adding Disney PhotoPass Downloads", jM470getPromoBannerDefaultCtaBackground0d7_KjU, 15.0f, e0VarF, aVar2.b(), u3.j.b.f(), GalleryBannerPosition.TOP_LEFT, true, CollectionsKt.listOf(new AdBannerStyledSpan("Annual Pass", Float.valueOf(15.0f), aVar.b(), n3.z.c(aVar2.b()), null)), null), new AdBannerCtaConfig("Tap to Call", photoPassGalleryColors.m471getPromoBannerDefaultText0d7_KjU(), photoPassGalleryColors.m470getPromoBannerDefaultCtaBackground0d7_KjU(), 12.0f, aVar.b(), GalleryBannerPosition.BOTTOM_LEFT, true, "tel:407-939-7277", "phoneNumber", null), "tel:407-939-7277", "phoneNumber");
            Object objN = mVar.N();
            n1.m.a aVar3 = n1.m.a;
            if (objN == aVar3.a()) {
                objN = new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.w
                    public final Object invoke(Object obj, Object obj2) {
                        return ComposableSingletons$PhotoPassGalleryAdBannerKt.lambda__780894271$lambda$0$0$0((String) obj, (String) obj2);
                    }
                };
                mVar.G(objN);
            }
            Function2 function2 = (Function2) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar3.a()) {
                objN2 = new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.x
                    public final Object invoke(Object obj, Object obj2) {
                        return ComposableSingletons$PhotoPassGalleryAdBannerKt.lambda__780894271$lambda$0$1$0((String) obj, (String) obj2);
                    }
                };
                mVar.G(objN2);
            }
            PhotoPassGalleryAdBannerKt.PhotoPassGalleryAdBanner(null, galleryAdBannerState, function2, (Function2) objN2, mVar, 3456, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__780894271$lambda$0$0$0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__780894271$lambda$0$1$0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__868603985$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-868603985, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.ComposableSingletons$PhotoPassGalleryAdBannerKt.lambda$-868603985.<anonymous> (PhotoPassGalleryAdBanner.kt:277)");
            }
            PhotoPassGalleryColors photoPassGalleryColors = PhotoPassGalleryColors.INSTANCE;
            long jM470getPromoBannerDefaultCtaBackground0d7_KjU = photoPassGalleryColors.m470getPromoBannerDefaultCtaBackground0d7_KjU();
            n3.e0.a aVar = n3.e0.b;
            n3.e0 e0VarB = aVar.b();
            n3.z.a aVar2 = n3.z.b;
            GalleryAdBannerState galleryAdBannerState = new GalleryAdBannerState(null, new AdBannerTextConfig("Save and share\nyour photos with\nMemory Maker!", jM470getPromoBannerDefaultCtaBackground0d7_KjU, 16.0f, e0VarB, aVar2.b(), u3.j.b.f(), GalleryBannerPosition.TOP_LEFT, true, CollectionsKt.listOf(new AdBannerStyledSpan("Link or purchase now", Float.valueOf(12.0f), aVar.f(), n3.z.c(aVar2.b()), null)), null), null, new AdBannerCtaConfig("Learn More", photoPassGalleryColors.m471getPromoBannerDefaultText0d7_KjU(), photoPassGalleryColors.m470getPromoBannerDefaultCtaBackground0d7_KjU(), 12.0f, aVar.b(), GalleryBannerPosition.BOTTOM_LEFT, true, "mdx://memorymaker/", "url", null), "mdx://memorymaker", "url");
            Object objN = mVar.N();
            n1.m.a aVar3 = n1.m.a;
            if (objN == aVar3.a()) {
                objN = new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.d0
                    public final Object invoke(Object obj, Object obj2) {
                        return ComposableSingletons$PhotoPassGalleryAdBannerKt.lambda__868603985$lambda$0$0$0((String) obj, (String) obj2);
                    }
                };
                mVar.G(objN);
            }
            Function2 function2 = (Function2) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar3.a()) {
                objN2 = new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.e0
                    public final Object invoke(Object obj, Object obj2) {
                        return ComposableSingletons$PhotoPassGalleryAdBannerKt.lambda__868603985$lambda$0$1$0((String) obj, (String) obj2);
                    }
                };
                mVar.G(objN2);
            }
            PhotoPassGalleryAdBannerKt.PhotoPassGalleryAdBanner(null, galleryAdBannerState, function2, (Function2) objN2, mVar, 3456, 1);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__868603985$lambda$0$0$0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__868603985$lambda$0$1$0(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-1402435666$photopass_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m314getLambda$1402435666$photopass_release() {
        return f24lambda$1402435666;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-514031895$photopass_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m315getLambda$514031895$photopass_release() {
        return f25lambda$514031895;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-780894271$photopass_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m316getLambda$780894271$photopass_release() {
        return f26lambda$780894271;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-868603985$photopass_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m317getLambda$868603985$photopass_release() {
        return f27lambda$868603985;
    }
}
