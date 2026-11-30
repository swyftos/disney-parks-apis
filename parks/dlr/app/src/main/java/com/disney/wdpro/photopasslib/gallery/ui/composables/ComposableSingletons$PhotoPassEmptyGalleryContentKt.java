package com.disney.wdpro.photopasslib.gallery.ui.composables;

import com.disney.wdpro.photopasslib.gallery.ui.composables.model.EmptyGalleryBodyItem;
import com.disney.wdpro.photopasslib.gallery.ui.composables.model.EmptyGalleryContentState;
import com.disney.wdpro.photopasslib.gallery.ui.composables.model.EmptyGalleryLink;
import com.disney.wdpro.photopasslib.gallery.ui.composables.model.MissingPhotosBannerState;
import com.disney.wdpro.photopasslib.ui.NavigationType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassEmptyGalleryContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassEmptyGalleryContent.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/ComposableSingletons$PhotoPassEmptyGalleryContentKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,368:1\n1282#2,6:369\n1282#2,6:375\n1282#2,6:381\n1282#2,6:387\n1282#2,6:393\n1282#2,6:399\n1282#2,6:405\n1282#2,6:411\n1282#2,6:417\n1282#2,6:423\n1282#2,6:429\n1282#2,6:435\n*S KotlinDebug\n*F\n+ 1 PhotoPassEmptyGalleryContent.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/ComposableSingletons$PhotoPassEmptyGalleryContentKt\n*L\n303#1:369,6\n304#1:375,6\n305#1:381,6\n306#1:387,6\n335#1:393,6\n336#1:399,6\n337#1:405,6\n338#1:411,6\n359#1:417,6\n360#1:423,6\n361#1:429,6\n362#1:435,6\n*E\n"})
public final class ComposableSingletons$PhotoPassEmptyGalleryContentKt {

    @NotNull
    public static final ComposableSingletons$PhotoPassEmptyGalleryContentKt INSTANCE = new ComposableSingletons$PhotoPassEmptyGalleryContentKt();

    /* JADX INFO: renamed from: lambda$-632657112, reason: not valid java name */
    @NotNull
    private static Function2<n1.m, Integer, Unit> f19lambda$632657112 = v1.v.c(-632657112, false, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.a
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PhotoPassEmptyGalleryContentKt.lambda__632657112$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function2<n1.m, Integer, Unit> lambda$1066397064 = v1.v.c(1066397064, false, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.g
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PhotoPassEmptyGalleryContentKt.lambda_1066397064$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    @NotNull
    private static Function2<n1.m, Integer, Unit> lambda$363017467 = v1.v.c(363017467, false, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.h
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PhotoPassEmptyGalleryContentKt.lambda_363017467$lambda$0((n1.m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1066397064$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1066397064, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.ComposableSingletons$PhotoPassEmptyGalleryContentKt.lambda$1066397064.<anonymous> (PhotoPassEmptyGalleryContent.kt:316)");
            }
            EmptyGalleryContentState emptyGalleryContentState = new EmptyGalleryContentState("Your Disneyland photos will appear here.", null, CollectionsKt.listOf(new EmptyGalleryBodyItem("Photos may take up to 48 hours to appear.", null, CollectionsKt.emptyList())), MissingPhotosBannerState.INSTANCE.m393default("Button: Link Photos", "Button: Visit Support"), "Purchase individual photos", "Browse photo products for Disneyland");
            Object objN = mVar.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.m
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN);
            }
            Function0 function0 = (Function0) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.n
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN2);
            }
            Function0 function1 = (Function0) objN2;
            Object objN3 = mVar.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.o
                    public final Object invoke(Object obj, Object obj2) {
                        return ComposableSingletons$PhotoPassEmptyGalleryContentKt.lambda_1066397064$lambda$0$2$0((NavigationType) obj, (String) obj2);
                    }
                };
                mVar.G(objN3);
            }
            Function2 function2 = (Function2) objN3;
            Object objN4 = mVar.N();
            if (objN4 == aVar.a()) {
                objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.b
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN4);
            }
            PhotoPassEmptyGalleryContentKt.PhotoPassEmptyGalleryContent(emptyGalleryContentState, function0, function1, function2, (Function0) objN4, null, mVar, 28080, 32);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1066397064$lambda$0$2$0(NavigationType navigationType, String str) {
        Intrinsics.checkNotNullParameter(navigationType, "<unused var>");
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_363017467$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(363017467, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.ComposableSingletons$PhotoPassEmptyGalleryContentKt.lambda$363017467.<anonymous> (PhotoPassEmptyGalleryContent.kt:346)");
            }
            EmptyGalleryContentState emptyGalleryContentState = new EmptyGalleryContentState("No photos yet.", null, CollectionsKt.emptyList(), MissingPhotosBannerState.INSTANCE.m393default("", ""), "Buy photos", "Browse products");
            Object objN = mVar.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.i
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN);
            }
            Function0 function0 = (Function0) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.j
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN2);
            }
            Function0 function1 = (Function0) objN2;
            Object objN3 = mVar.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.k
                    public final Object invoke(Object obj, Object obj2) {
                        return ComposableSingletons$PhotoPassEmptyGalleryContentKt.lambda_363017467$lambda$0$2$0((NavigationType) obj, (String) obj2);
                    }
                };
                mVar.G(objN3);
            }
            Function2 function2 = (Function2) objN3;
            Object objN4 = mVar.N();
            if (objN4 == aVar.a()) {
                objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.l
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN4);
            }
            PhotoPassEmptyGalleryContentKt.PhotoPassEmptyGalleryContent(emptyGalleryContentState, function0, function1, function2, (Function0) objN4, null, mVar, 28080, 32);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_363017467$lambda$0$2$0(NavigationType navigationType, String str) {
        Intrinsics.checkNotNullParameter(navigationType, "<unused var>");
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__632657112$lambda$0(n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-632657112, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.ComposableSingletons$PhotoPassEmptyGalleryContentKt.lambda$-632657112.<anonymous> (PhotoPassEmptyGalleryContent.kt:272)");
            }
            EmptyGalleryContentState emptyGalleryContentState = new EmptyGalleryContentState("Your PhotoPass photos will appear here.", null, CollectionsKt.listOf(new EmptyGalleryBodyItem[]{new EmptyGalleryBodyItem("Photos may take up to 48 hours to appear.", null, CollectionsKt.emptyList()), new EmptyGalleryBodyItem("Missing photos? Try linking your tickets and MagicBands.", "Missing photos? Try linking your tickets and MagicBands.", CollectionsKt.listOf(new EmptyGalleryLink("linking your tickets and MagicBands", NavigationType.DEEPLINK, "wdw://photopass", null)))}), MissingPhotosBannerState.INSTANCE.m393default("Button: Link Photos", "Button: Visit Support"), "Want to buy photos?", "Browse our photo products");
            Object objN = mVar.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.c
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN);
            }
            Function0 function0 = (Function0) objN;
            Object objN2 = mVar.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.d
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN2);
            }
            Function0 function1 = (Function0) objN2;
            Object objN3 = mVar.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.e
                    public final Object invoke(Object obj, Object obj2) {
                        return ComposableSingletons$PhotoPassEmptyGalleryContentKt.lambda__632657112$lambda$0$2$0((NavigationType) obj, (String) obj2);
                    }
                };
                mVar.G(objN3);
            }
            Function2 function2 = (Function2) objN3;
            Object objN4 = mVar.N();
            if (objN4 == aVar.a()) {
                objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.f
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN4);
            }
            PhotoPassEmptyGalleryContentKt.PhotoPassEmptyGalleryContent(emptyGalleryContentState, function0, function1, function2, (Function0) objN4, androidx.compose.foundation.l2.i(androidx.compose.ui.e.a, androidx.compose.foundation.l2.d(0, mVar, 0, 1), false, (d0.w0) null, false, 14, (Object) null), mVar, 28080, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__632657112$lambda$0$2$0(NavigationType navigationType, String str) {
        Intrinsics.checkNotNullParameter(navigationType, "<unused var>");
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-632657112$photopass_release, reason: not valid java name */
    public final Function2<n1.m, Integer, Unit> m309getLambda$632657112$photopass_release() {
        return f19lambda$632657112;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> getLambda$1066397064$photopass_release() {
        return lambda$1066397064;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> getLambda$363017467$photopass_release() {
        return lambda$363017467;
    }
}
