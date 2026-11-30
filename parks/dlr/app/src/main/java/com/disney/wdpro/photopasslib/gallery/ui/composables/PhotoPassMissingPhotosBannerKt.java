package com.disney.wdpro.photopasslib.gallery.ui.composables;

import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.gallery.ui.composables.model.MissingPhotosBannerState;
import com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueTextKt;
import com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueTextSource;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassGalleryColors;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassThemeKt;
import i1.f6;
import i1.gf;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a=\u0010\b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u000f\u0010\r\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u000f\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u000f\u0010\u000e\u001a\u000f\u0010\u0010\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/MissingPhotosBannerState;", "state", "Lkotlin/Function0;", "", "onLinkPhotosClick", "onVisitSupportClick", "Landroidx/compose/ui/e;", "modifier", "PhotoPassMissingPhotosBanner", "(Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/MissingPhotosBannerState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;Ln1/m;II)V", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/MissingPhotosBannerDimensions;", "missingPhotosBannerDimensions", "(Ln1/m;I)Lcom/disney/wdpro/photopasslib/gallery/ui/composables/MissingPhotosBannerDimensions;", "PhotoPassMissingPhotosBannerStandalonePreview", "(Ln1/m;I)V", "PhotoPassMissingPhotosBannerEmbeddedPreview", "PhotoPassMissingPhotosBannerSpanishPreview", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassMissingPhotosBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassMissingPhotosBanner.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/PhotoPassMissingPhotosBannerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,258:1\n1282#2,6:259\n87#3:265\n84#3,9:266\n94#3:305\n80#4,6:275\n87#4,3:290\n90#4,2:299\n94#4:304\n391#5,9:281\n400#5,3:301\n4360#6,6:293\n*S KotlinDebug\n*F\n+ 1 PhotoPassMissingPhotosBanner.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/PhotoPassMissingPhotosBannerKt\n*L\n191#1:259,6\n53#1:265\n53#1:266,9\n53#1:305\n53#1:275,6\n53#1:290,3\n53#1:299,2\n53#1:304\n53#1:281,9\n53#1:301,3\n53#1:293,6\n*E\n"})
public final class PhotoPassMissingPhotosBannerKt {
    /* JADX WARN: Code duplicated, block: B:37:0x0073  */
    /* JADX WARN: Code duplicated, block: B:38:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x007e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0080  */
    /* JADX WARN: Code duplicated, block: B:43:0x0083  */
    /* JADX WARN: Code duplicated, block: B:46:0x008a  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00df  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    public static final void PhotoPassMissingPhotosBanner(@NotNull final MissingPhotosBannerState missingPhotosBannerState, @NotNull final Function0<Unit> function0, @NotNull final Function0<Unit> function1, @Nullable androidx.compose.ui.e eVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        boolean z;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        Intrinsics.checkNotNullParameter(missingPhotosBannerState, "state");
        Intrinsics.checkNotNullParameter(function0, "onLinkPhotosClick");
        Intrinsics.checkNotNullParameter(function1, "onVisitSupportClick");
        n1.m mVarA = mVar.A(-815841946);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(missingPhotosBannerState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function1) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                eVar2 = eVar;
                i3 |= mVarA.changed(eVar2) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i4 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-815841946, i3, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassMissingPhotosBanner (PhotoPassMissingPhotosBanner.kt:45)");
                }
                final MissingPhotosBannerDimensions missingPhotosBannerDimensions = missingPhotosBannerDimensions(mVarA, 0);
                o0.g gVarD = o0.h.d(missingPhotosBannerDimensions.getCornerRadius());
                long jM464getMissingPhotosBannerBackground0d7_KjU = PhotoPassGalleryColors.INSTANCE.m464getMissingPhotosBannerBackground0d7_KjU();
                androidx.compose.ui.e eVarH = i3.h(eVar4, 0.0f, 1, (Object) null);
                v1.b bVarE = v1.v.e(379421313, true, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.p2
                    public final Object invoke(Object obj, Object obj2) {
                        return PhotoPassMissingPhotosBannerKt.PhotoPassMissingPhotosBanner$lambda$0(missingPhotosBannerDimensions, missingPhotosBannerState, function0, function1, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54);
                androidx.compose.ui.e eVar5 = eVar4;
                mVar2 = mVarA;
                gf.c(eVarH, gVarD, jM464getMissingPhotosBannerBackground0d7_KjU, 0L, 0.0f, 0.0f, (androidx.compose.foundation.t) null, bVarE, mVar2, 12583296, 120);
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar5;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.q2
                    public final Object invoke(Object obj, Object obj2) {
                        return PhotoPassMissingPhotosBannerKt.PhotoPassMissingPhotosBanner$lambda$1(missingPhotosBannerState, function0, function1, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        eVar2 = eVar;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            if (i4 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (n1.w.P()) {
                n1.w.Y(-815841946, i3, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassMissingPhotosBanner (PhotoPassMissingPhotosBanner.kt:45)");
            }
            final MissingPhotosBannerDimensions missingPhotosBannerDimensions2 = missingPhotosBannerDimensions(mVarA, 0);
            o0.g gVarD2 = o0.h.d(missingPhotosBannerDimensions2.getCornerRadius());
            long jM464getMissingPhotosBannerBackground0d7_KjU2 = PhotoPassGalleryColors.INSTANCE.m464getMissingPhotosBannerBackground0d7_KjU();
            androidx.compose.ui.e eVarH2 = i3.h(eVar4, 0.0f, 1, (Object) null);
            v1.b bVarE2 = v1.v.e(379421313, true, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.p2
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassMissingPhotosBannerKt.PhotoPassMissingPhotosBanner$lambda$0(missingPhotosBannerDimensions2, missingPhotosBannerState, function0, function1, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54);
            androidx.compose.ui.e eVar6 = eVar4;
            mVar2 = mVarA;
            gf.c(eVarH2, gVarD2, jM464getMissingPhotosBannerBackground0d7_KjU2, 0L, 0.0f, 0.0f, (androidx.compose.foundation.t) null, bVarE2, mVar2, 12583296, 120);
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar6;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.q2
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassMissingPhotosBannerKt.PhotoPassMissingPhotosBanner$lambda$1(missingPhotosBannerState, function0, function1, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassMissingPhotosBanner$lambda$0(final MissingPhotosBannerDimensions missingPhotosBannerDimensions, final MissingPhotosBannerState missingPhotosBannerState, Function0 function0, Function0 function1, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(379421313, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassMissingPhotosBanner.<anonymous> (PhotoPassMissingPhotosBanner.kt:52)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.p2.r(aVar, 0.0f, missingPhotosBannerDimensions.getInnerPaddingVertical(), 0.0f, missingPhotosBannerDimensions.getInnerPaddingVertical(), 5, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVar, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarR);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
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
            z4.b(mVarA, d0VarA, aVar2.e());
            z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            PhotoPassGlueTextSource.FromResource fromResource = new PhotoPassGlueTextSource.FromResource(missingPhotosBannerState.getHeaderResId(), null, 2, null);
            PhotoPassGalleryColors photoPassGalleryColors = PhotoPassGalleryColors.INSTANCE;
            long jM466getMissingPhotosBannerHeaderText0d7_KjU = photoPassGalleryColors.m466getMissingPhotosBannerHeaderText0d7_KjU();
            long headerTextSize = missingPhotosBannerDimensions.getHeaderTextSize();
            n3.e0.a aVar3 = n3.e0.b;
            PhotoPassGlueTextKt.m412PhotoPassGlueTextjsLyaag(androidx.compose.foundation.layout.p2.r(aVar, missingPhotosBannerDimensions.getInnerMarginStart(), 0.0f, 0.0f, 0.0f, 14, (Object) null), fromResource, jM466getMissingPhotosBannerHeaderText0d7_KjU, headerTextSize, aVar3.a(), null, missingPhotosBannerDimensions.getHeaderTextSize(), 0, 0, null, mVar, 24960, 928);
            l3.a(i3.i(aVar, missingPhotosBannerDimensions.getHeaderSubheaderSpacing()), mVar, 0);
            PhotoPassGlueTextKt.m412PhotoPassGlueTextjsLyaag(androidx.compose.foundation.layout.p2.r(aVar, missingPhotosBannerDimensions.getInnerMarginStart(), 0.0f, 0.0f, 0.0f, 14, (Object) null), new PhotoPassGlueTextSource.FromResource(missingPhotosBannerState.getSubheaderResId(), null, 2, null), photoPassGalleryColors.m467getMissingPhotosBannerSubheaderText0d7_KjU(), missingPhotosBannerDimensions.getSubheaderTextSize(), aVar3.f(), null, missingPhotosBannerDimensions.getSubheaderLineHeight(), 0, 0, null, mVar, 24960, 928);
            l3.a(i3.i(aVar, missingPhotosBannerDimensions.getRowMarginTop()), mVar, 0);
            PhotoPassGalleryActionRowKt.m359PhotoPassGalleryActionRow1nPm5Vs(R.drawable.missing_photos_link_icon, missingPhotosBannerDimensions.getIconSize(), missingPhotosBannerState.getLinkPhotosAccessibility(), function0, missingPhotosBannerDimensions.getInnerMarginStart(), missingPhotosBannerDimensions.getRowEndPadding(), missingPhotosBannerDimensions.getArrowSize(), null, v1.v.e(-386686383, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.t2
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PhotoPassMissingPhotosBannerKt.PhotoPassMissingPhotosBanner$lambda$0$0$0(missingPhotosBannerState, missingPhotosBannerDimensions, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVar, 54), mVar, 100663296, 128);
            f6.c(androidx.compose.foundation.layout.p2.o(aVar, missingPhotosBannerDimensions.getDividerMargin(), missingPhotosBannerDimensions.getDividerMargin()), missingPhotosBannerDimensions.getDividerHeight(), photoPassGalleryColors.m465getMissingPhotosBannerDivider0d7_KjU(), mVar, 384, 0);
            PhotoPassGalleryActionRowKt.m359PhotoPassGalleryActionRow1nPm5Vs(R.drawable.missing_photos_support_icon, missingPhotosBannerDimensions.getIconSize(), missingPhotosBannerState.getVisitSupportAccessibility(), function1, missingPhotosBannerDimensions.getInnerMarginStart(), missingPhotosBannerDimensions.getRowEndPadding(), missingPhotosBannerDimensions.getArrowSize(), null, v1.v.e(-925351046, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.u2
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PhotoPassMissingPhotosBannerKt.PhotoPassMissingPhotosBanner$lambda$0$0$1(missingPhotosBannerState, missingPhotosBannerDimensions, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVar, 54), mVar, 100663296, 128);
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
    public static final Unit PhotoPassMissingPhotosBanner$lambda$0$0$0(MissingPhotosBannerState missingPhotosBannerState, MissingPhotosBannerDimensions missingPhotosBannerDimensions, f3 f3Var, n1.m mVar, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(f3Var, "$this$PhotoPassGalleryActionRow");
        if ((i & 6) == 0) {
            i2 = i | (mVar.changed(f3Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVar.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-386686383, i2, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassMissingPhotosBanner.<anonymous>.<anonymous>.<anonymous> (PhotoPassMissingPhotosBanner.kt:92)");
            }
            PhotoPassGlueTextKt.m412PhotoPassGlueTextjsLyaag(androidx.compose.foundation.layout.p2.r(f3.d(f3Var, androidx.compose.ui.e.a, 1.0f, false, 2, (Object) null), missingPhotosBannerDimensions.getRowLabelMarginStart(), 0.0f, 0.0f, 0.0f, 14, (Object) null), new PhotoPassGlueTextSource.FromResource(missingPhotosBannerState.getLinkPhotosResId(), null, 2, null), PhotoPassGalleryColors.INSTANCE.m467getMissingPhotosBannerSubheaderText0d7_KjU(), missingPhotosBannerDimensions.getRowLabelTextSize(), n3.e0.b.b(), null, 0L, 0, 0, null, mVar, 24960, 992);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassMissingPhotosBanner$lambda$0$0$1(MissingPhotosBannerState missingPhotosBannerState, MissingPhotosBannerDimensions missingPhotosBannerDimensions, f3 f3Var, n1.m mVar, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(f3Var, "$this$PhotoPassGalleryActionRow");
        if ((i & 6) == 0) {
            i2 = i | (mVar.changed(f3Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVar.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-925351046, i2, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassMissingPhotosBanner.<anonymous>.<anonymous>.<anonymous> (PhotoPassMissingPhotosBanner.kt:122)");
            }
            PhotoPassGlueTextKt.m412PhotoPassGlueTextjsLyaag(androidx.compose.foundation.layout.p2.r(f3.d(f3Var, androidx.compose.ui.e.a, 1.0f, false, 2, (Object) null), missingPhotosBannerDimensions.getRowLabelMarginStart(), 0.0f, 0.0f, 0.0f, 14, (Object) null), new PhotoPassGlueTextSource.FromResource(missingPhotosBannerState.getVisitSupportResId(), null, 2, null), PhotoPassGalleryColors.INSTANCE.m467getMissingPhotosBannerSubheaderText0d7_KjU(), missingPhotosBannerDimensions.getRowLabelTextSize(), n3.e0.b.b(), null, 0L, 0, 0, null, mVar, 24960, 992);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassMissingPhotosBanner$lambda$1(MissingPhotosBannerState missingPhotosBannerState, Function0 function0, Function0 function1, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        PhotoPassMissingPhotosBanner(missingPhotosBannerState, function0, function1, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void PhotoPassMissingPhotosBannerEmbeddedPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(793096033);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(793096033, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassMissingPhotosBannerEmbeddedPreview (PhotoPassMissingPhotosBanner.kt:223)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$PhotoPassMissingPhotosBannerKt.INSTANCE.getLambda$656241302$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.o2
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassMissingPhotosBannerKt.PhotoPassMissingPhotosBannerEmbeddedPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassMissingPhotosBannerEmbeddedPreview$lambda$0(int i, n1.m mVar, int i2) {
        PhotoPassMissingPhotosBannerEmbeddedPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void PhotoPassMissingPhotosBannerSpanishPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(38632947);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(38632947, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassMissingPhotosBannerSpanishPreview (PhotoPassMissingPhotosBanner.kt:239)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$PhotoPassMissingPhotosBannerKt.INSTANCE.m320getLambda$242876386$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.r2
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassMissingPhotosBannerKt.PhotoPassMissingPhotosBannerSpanishPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassMissingPhotosBannerSpanishPreview$lambda$0(int i, n1.m mVar, int i2) {
        PhotoPassMissingPhotosBannerSpanishPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void PhotoPassMissingPhotosBannerStandalonePreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-2081877434);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2081877434, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassMissingPhotosBannerStandalonePreview (PhotoPassMissingPhotosBanner.kt:204)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$PhotoPassMissingPhotosBannerKt.INSTANCE.m321getLambda$455287749$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.s2
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassMissingPhotosBannerKt.PhotoPassMissingPhotosBannerStandalonePreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassMissingPhotosBannerStandalonePreview$lambda$0(int i, n1.m mVar, int i2) {
        PhotoPassMissingPhotosBannerStandalonePreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final MissingPhotosBannerDimensions missingPhotosBannerDimensions(n1.m mVar, int i) {
        if (n1.w.P()) {
            n1.w.Y(-1800759255, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.missingPhotosBannerDimensions (PhotoPassMissingPhotosBanner.kt:190)");
        }
        Object objN = mVar.N();
        if (objN == n1.m.a.a()) {
            objN = new MissingPhotosBannerPortraitDimensions();
            mVar.G(objN);
        }
        MissingPhotosBannerPortraitDimensions missingPhotosBannerPortraitDimensions = (MissingPhotosBannerPortraitDimensions) objN;
        if (n1.w.P()) {
            n1.w.X();
        }
        return missingPhotosBannerPortraitDimensions;
    }
}
