package com.disney.wdpro.photopasslib.gallery.ui.composables;

import android.content.Context;
import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.gallery.ui.composables.model.GalleryMediaCardState;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaType;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassThemeKt;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassNewRelic;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u001aD\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00022\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u000f\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u000f\u0010\u0010\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u000f\u0010\u0012\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0012\u0010\u0011\u001a\u000f\u0010\u0013\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0013\u0010\u0011\u001a\u000f\u0010\u0014\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0014\u0010\u0011\u001a\u000f\u0010\u0015\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0015\u0010\u0011\u001a\u000f\u0010\u0016\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0016\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/GalleryMediaCardState;", "state", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", PhotoPassNewRelic.DownloadMetrics.GUEST_MEDIA_ID, "", "onClick", "Landroidx/compose/ui/e;", "modifier", "PhotoPassGalleryMediaCard", "(Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/GalleryMediaCardState;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Ln1/m;II)V", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/GalleryMediaCardDimensions;", "galleryMediaCardDimensions", "(Ln1/m;I)Lcom/disney/wdpro/photopasslib/gallery/ui/composables/GalleryMediaCardDimensions;", "PhotoPassGalleryMediaCardPhotoPortraitPreview", "(Ln1/m;I)V", "PhotoPassGalleryMediaCardPhotoLandscapePreview", "PhotoPassGalleryMediaCardVideoEntitledPreview", "PhotoPassGalleryMediaCardVideoNotEntitledPreview", "PhotoPassGalleryMediaCardPhotoNotEntitledPreview", "PhotoPassGalleryMediaCardInvalidPreview", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassGalleryMediaCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassGalleryMediaCard.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/PhotoPassGalleryMediaCardKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,249:1\n1282#2,6:250\n1282#2,6:256\n1282#2,6:262\n70#3:268\n66#3,10:269\n77#3:310\n80#4,6:279\n87#4,3:294\n90#4,2:303\n94#4:309\n391#5,9:285\n400#5:305\n401#5,2:307\n4360#6,6:297\n75#7:306\n*S KotlinDebug\n*F\n+ 1 PhotoPassGalleryMediaCard.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/PhotoPassGalleryMediaCardKt\n*L\n64#1:250,6\n68#1:256,6\n134#1:262,6\n70#1:268\n70#1:269,10\n70#1:310\n70#1:279,6\n70#1:294,3\n70#1:303,2\n70#1:309\n70#1:285,9\n70#1:305\n70#1:307,2\n70#1:297,6\n75#1:306\n*E\n"})
public final class PhotoPassGalleryMediaCardKt {
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0060  */
    /* JADX WARN: Code duplicated, block: B:34:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x006b  */
    /* JADX WARN: Code duplicated, block: B:36:0x006e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:62:0x013c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0140  */
    /* JADX WARN: Code duplicated, block: B:66:0x014b  */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    public static final void PhotoPassGalleryMediaCard(@NotNull final GalleryMediaCardState galleryMediaCardState, @NotNull final Function1<? super String, Unit> function1, @Nullable androidx.compose.ui.e eVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        boolean z;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        int i4;
        int i5;
        boolean z2;
        Object objN;
        boolean z3;
        boolean z4;
        Object objN2;
        Intrinsics.checkNotNullParameter(galleryMediaCardState, "state");
        Intrinsics.checkNotNullParameter(function1, "onClick");
        n1.m mVarA = mVar.A(1166230536);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(galleryMediaCardState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(function1) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                eVar2 = eVar;
                i3 |= mVarA.changed(eVar2) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i6 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (n1.w.P()) {
                    n1.w.Y(1166230536, i3, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassGalleryMediaCard (PhotoPassGalleryMediaCard.kt:54)");
                }
                final GalleryMediaCardDimensions galleryMediaCardDimensions = galleryMediaCardDimensions(mVarA, 0);
                o0.g gVarD = o0.h.d(galleryMediaCardDimensions.getCornerRadius());
                i4 = i3;
                eVar3 = eVar4;
                i1.d1 d1VarC = i1.c1.a.c(galleryMediaCardDimensions.getElevation(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, i1.c1.b << 18, 62);
                androidx.compose.ui.e eVarB = androidx.compose.foundation.layout.k.b(i3.h(eVar3, 0.0f, 1, (Object) null), galleryMediaCardState.getAspectRatio(), false, 2, (Object) null);
                i5 = i4 & 14;
                if (i5 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN = mVarA.N();
                if (z2 || objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.j2
                        public final Object invoke(Object obj) {
                            return PhotoPassGalleryMediaCardKt.PhotoPassGalleryMediaCard$lambda$0$0(galleryMediaCardState, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                androidx.compose.ui.e eVarE = g3.u.e(eVarB, true, (Function1) objN);
                if ((i4 & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | (i5 == 4);
                objN2 = mVarA.N();
                if (z4 || objN2 == n1.m.a.a()) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.k2
                        public final Object invoke() {
                            return PhotoPassGalleryMediaCardKt.PhotoPassGalleryMediaCard$lambda$1$0(function1, galleryMediaCardState);
                        }
                    };
                    mVarA.G(objN2);
                }
                i1.g1.c(androidx.compose.foundation.z.j(eVarE, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN2, 15, (Object) null), gVarD, (i1.b1) null, d1VarC, (androidx.compose.foundation.t) null, v1.v.e(-1256445482, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.l2
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return PhotoPassGalleryMediaCardKt.PhotoPassGalleryMediaCard$lambda$2(galleryMediaCardState, galleryMediaCardDimensions, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, 196608, 20);
                mVar2 = mVarA;
                if (n1.w.P()) {
                    n1.w.X();
                }
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.m2
                    public final Object invoke(Object obj, Object obj2) {
                        return PhotoPassGalleryMediaCardKt.PhotoPassGalleryMediaCard$lambda$3(galleryMediaCardState, function1, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        eVar2 = eVar;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            if (i6 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (n1.w.P()) {
                n1.w.Y(1166230536, i3, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassGalleryMediaCard (PhotoPassGalleryMediaCard.kt:54)");
            }
            final GalleryMediaCardDimensions galleryMediaCardDimensions2 = galleryMediaCardDimensions(mVarA, 0);
            o0.g gVarD2 = o0.h.d(galleryMediaCardDimensions2.getCornerRadius());
            i4 = i3;
            eVar3 = eVar4;
            i1.d1 d1VarC2 = i1.c1.a.c(galleryMediaCardDimensions2.getElevation(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, i1.c1.b << 18, 62);
            androidx.compose.ui.e eVarB2 = androidx.compose.foundation.layout.k.b(i3.h(eVar3, 0.0f, 1, (Object) null), galleryMediaCardState.getAspectRatio(), false, 2, (Object) null);
            i5 = i4 & 14;
            if (i5 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objN = mVarA.N();
            if (z2) {
                objN = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.j2
                    public final Object invoke(Object obj) {
                        return PhotoPassGalleryMediaCardKt.PhotoPassGalleryMediaCard$lambda$0$0(galleryMediaCardState, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            } else {
                objN = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.j2
                    public final Object invoke(Object obj) {
                        return PhotoPassGalleryMediaCardKt.PhotoPassGalleryMediaCard$lambda$0$0(galleryMediaCardState, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarE2 = g3.u.e(eVarB2, true, (Function1) objN);
            if ((i4 & 112) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z3 | (i5 == 4);
            objN2 = mVarA.N();
            if (z4) {
                objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.k2
                    public final Object invoke() {
                        return PhotoPassGalleryMediaCardKt.PhotoPassGalleryMediaCard$lambda$1$0(function1, galleryMediaCardState);
                    }
                };
                mVarA.G(objN2);
            } else {
                objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.k2
                    public final Object invoke() {
                        return PhotoPassGalleryMediaCardKt.PhotoPassGalleryMediaCard$lambda$1$0(function1, galleryMediaCardState);
                    }
                };
                mVarA.G(objN2);
            }
            i1.g1.c(androidx.compose.foundation.z.j(eVarE2, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN2, 15, (Object) null), gVarD2, (i1.b1) null, d1VarC2, (androidx.compose.foundation.t) null, v1.v.e(-1256445482, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.l2
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PhotoPassGalleryMediaCardKt.PhotoPassGalleryMediaCard$lambda$2(galleryMediaCardState, galleryMediaCardDimensions2, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, 196608, 20);
            mVar2 = mVarA;
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.m2
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryMediaCardKt.PhotoPassGalleryMediaCard$lambda$3(galleryMediaCardState, function1, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGalleryMediaCard$lambda$0$0(GalleryMediaCardState galleryMediaCardState, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, galleryMediaCardState.getAccessibilityLabel());
        g3.d0.q0(g0Var, g3.j.b.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGalleryMediaCard$lambda$1$0(Function1 function1, GalleryMediaCardState galleryMediaCardState) {
        function1.invoke(galleryMediaCardState.getGuestMediaId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGalleryMediaCard$lambda$2(GalleryMediaCardState galleryMediaCardState, GalleryMediaCardDimensions galleryMediaCardDimensions, androidx.compose.foundation.layout.f0 f0Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$Card");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1256445482, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassGalleryMediaCard.<anonymous> (PhotoPassGalleryMediaCard.kt:69)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            b2.e.a aVar2 = b2.e.a;
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar2.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, aVar);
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
            z4.b(mVarA, d0VarI, aVar3.e());
            z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar3.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            yb.f fVarA = yb.g.a(yb.j.d(yb.j.r(new yb.f.a((Context) mVar.l(AndroidCompositionLocals_androidKt.g())).c(galleryMediaCardState.getThumbnailUrl()), R.drawable.loading_image_square), R.drawable.no_image), true).a();
            x2.h.a aVar4 = x2.h.a;
            ib.t.a(fVarA, (String) null, i3.f(aVar, 0.0f, 1, (Object) null), (Function1) null, (Function1) null, (b2.e) null, aVar4.a(), 0.0f, (androidx.compose.ui.graphics.j0) null, 0, false, mVar, 1573296, 0, 1976);
            if (galleryMediaCardState.getMediaType() == MediaType.VIDEO) {
                mVar.s(-1695864034);
                androidx.compose.foundation.d1.c(e3.d.c(R.drawable.video_badge_icon, mVar, 0), (String) null, i3.r(androidx.compose.foundation.layout.p2.n(wVar.h(aVar, aVar2.o()), galleryMediaCardDimensions.getBadgeMargin()), galleryMediaCardDimensions.getBadgeSize()), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVar, 48, 120);
                if (galleryMediaCardState.isEntitled()) {
                    mVar.s(-1699649134);
                } else {
                    mVar.s(-1695323983);
                    androidx.compose.foundation.d1.c(e3.d.c(R.drawable.video_portrait_watermark, mVar, 0), (String) null, i3.f(aVar, 0.0f, 1, (Object) null), (b2.e) null, aVar4.b(), 0.0f, (androidx.compose.ui.graphics.j0) null, mVar, 25008, 104);
                }
                mVar.q();
            } else {
                mVar.s(-1699649134);
            }
            mVar.q();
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
    public static final Unit PhotoPassGalleryMediaCard$lambda$3(GalleryMediaCardState galleryMediaCardState, Function1 function1, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        PhotoPassGalleryMediaCard(galleryMediaCardState, function1, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void PhotoPassGalleryMediaCardInvalidPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-1259803568);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1259803568, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassGalleryMediaCardInvalidPreview (PhotoPassGalleryMediaCard.kt:231)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$PhotoPassGalleryMediaCardKt.INSTANCE.getLambda$277686971$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.h2
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryMediaCardKt.PhotoPassGalleryMediaCardInvalidPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGalleryMediaCardInvalidPreview$lambda$0(int i, n1.m mVar, int i2) {
        PhotoPassGalleryMediaCardInvalidPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void PhotoPassGalleryMediaCardPhotoLandscapePreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-340062256);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-340062256, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassGalleryMediaCardPhotoLandscapePreview (PhotoPassGalleryMediaCard.kt:159)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$PhotoPassGalleryMediaCardKt.INSTANCE.m318getLambda$476916987$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.f2
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryMediaCardKt.PhotoPassGalleryMediaCardPhotoLandscapePreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGalleryMediaCardPhotoLandscapePreview$lambda$0(int i, n1.m mVar, int i2) {
        PhotoPassGalleryMediaCardPhotoLandscapePreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void PhotoPassGalleryMediaCardPhotoNotEntitledPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1722279357);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1722279357, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassGalleryMediaCardPhotoNotEntitledPreview (PhotoPassGalleryMediaCard.kt:213)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$PhotoPassGalleryMediaCardKt.INSTANCE.m319getLambda$946098254$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.i2
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryMediaCardKt.PhotoPassGalleryMediaCardPhotoNotEntitledPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGalleryMediaCardPhotoNotEntitledPreview$lambda$0(int i, n1.m mVar, int i2) {
        PhotoPassGalleryMediaCardPhotoNotEntitledPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void PhotoPassGalleryMediaCardPhotoPortraitPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1218665862);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1218665862, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassGalleryMediaCardPhotoPortraitPreview (PhotoPassGalleryMediaCard.kt:141)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$PhotoPassGalleryMediaCardKt.INSTANCE.getLambda$937156529$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.g2
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryMediaCardKt.PhotoPassGalleryMediaCardPhotoPortraitPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGalleryMediaCardPhotoPortraitPreview$lambda$0(int i, n1.m mVar, int i2) {
        PhotoPassGalleryMediaCardPhotoPortraitPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void PhotoPassGalleryMediaCardVideoEntitledPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1570454313);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1570454313, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassGalleryMediaCardVideoEntitledPreview (PhotoPassGalleryMediaCard.kt:177)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$PhotoPassGalleryMediaCardKt.INSTANCE.getLambda$1288944980$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.n2
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryMediaCardKt.PhotoPassGalleryMediaCardVideoEntitledPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGalleryMediaCardVideoEntitledPreview$lambda$0(int i, n1.m mVar, int i2) {
        PhotoPassGalleryMediaCardVideoEntitledPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void PhotoPassGalleryMediaCardVideoNotEntitledPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-622912300);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-622912300, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassGalleryMediaCardVideoNotEntitledPreview (PhotoPassGalleryMediaCard.kt:195)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$PhotoPassGalleryMediaCardKt.INSTANCE.getLambda$1003677385$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.e2
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryMediaCardKt.PhotoPassGalleryMediaCardVideoNotEntitledPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGalleryMediaCardVideoNotEntitledPreview$lambda$0(int i, n1.m mVar, int i2) {
        PhotoPassGalleryMediaCardVideoNotEntitledPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final GalleryMediaCardDimensions galleryMediaCardDimensions(n1.m mVar, int i) {
        if (n1.w.P()) {
            n1.w.Y(-1519795056, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.galleryMediaCardDimensions (PhotoPassGalleryMediaCard.kt:133)");
        }
        Object objN = mVar.N();
        if (objN == n1.m.a.a()) {
            objN = new GalleryMediaCardPortraitDimensions();
            mVar.G(objN);
        }
        GalleryMediaCardPortraitDimensions galleryMediaCardPortraitDimensions = (GalleryMediaCardPortraitDimensions) objN;
        if (n1.w.P()) {
            n1.w.X();
        }
        return galleryMediaCardPortraitDimensions;
    }
}
