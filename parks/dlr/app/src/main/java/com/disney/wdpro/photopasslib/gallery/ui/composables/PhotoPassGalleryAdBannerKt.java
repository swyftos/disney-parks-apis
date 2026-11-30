package com.disney.wdpro.photopasslib.gallery.ui.composables;

import android.content.Context;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.disney.wdpro.photopasslib.gallery.ui.composables.model.AdBannerCtaConfig;
import com.disney.wdpro.photopasslib.gallery.ui.composables.model.AdBannerStyledSpan;
import com.disney.wdpro.photopasslib.gallery.ui.composables.model.AdBannerTextConfig;
import com.disney.wdpro.photopasslib.gallery.ui.composables.model.GalleryAdBannerState;
import com.disney.wdpro.photopasslib.gallery.ui.composables.model.GalleryBannerPosition;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassGalleryColors;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassThemeKt;
import i1.jg;
import j3.g3;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0091\u0001\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u000226\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u000426\u0010\r\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\n0\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aO\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u000226\u0010\r\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\n0\u0004H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a)\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001aY\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u001926\u0010\r\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0013\u0010\u001e\u001a\u00020\u001d*\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u000f\u0010!\u001a\u00020 H\u0003¢\u0006\u0004\b!\u0010\"\u001a\u000f\u0010#\u001a\u00020\nH\u0003¢\u0006\u0004\b#\u0010$\u001a\u000f\u0010%\u001a\u00020\nH\u0003¢\u0006\u0004\b%\u0010$\u001a\u000f\u0010&\u001a\u00020\nH\u0003¢\u0006\u0004\b&\u0010$\u001a\u000f\u0010'\u001a\u00020\nH\u0003¢\u0006\u0004\b'\u0010$¨\u0006("}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/GalleryAdBannerState;", "state", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "type", "deeplink", "", "onBannerClick", "navigateTo", "onCtaClick", "PhotoPassGalleryAdBanner", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/GalleryAdBannerState;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "BannerContentLayout", "(Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/GalleryAdBannerState;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/AdBannerTextConfig;", "config", "Lx3/h;", "constrainedWidth", "BannerText-uFdPcIQ", "(Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/AdBannerTextConfig;FLandroidx/compose/ui/e;Ln1/m;II)V", "BannerText", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/AdBannerCtaConfig;", "BannerCtaButton", "(Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/AdBannerCtaConfig;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/e;Ln1/m;II)V", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/GalleryBannerPosition;", "Lb2/e;", "toAlignment", "(Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/GalleryBannerPosition;)Lb2/e;", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/GalleryAdBannerDimensions;", "galleryAdBannerDimensions", "(Ln1/m;I)Lcom/disney/wdpro/photopasslib/gallery/ui/composables/GalleryAdBannerDimensions;", "PhotoPassGalleryAdBannerMemoryMakerPreview", "(Ln1/m;I)V", "PhotoPassGalleryAdBannerEzPrintsPreview", "PhotoPassGalleryAdBannerActivationPreview", "PhotoPassGalleryAdBannerApAddOnPreview", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassGalleryAdBanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassGalleryAdBanner.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/PhotoPassGalleryAdBannerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 8 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,442:1\n1282#2,6:443\n1282#2,6:494\n1282#2,6:500\n70#3:449\n67#3,9:450\n77#3:490\n80#4,6:459\n87#4,3:474\n90#4,2:483\n94#4:489\n391#5,9:465\n400#5:485\n401#5,2:487\n4360#6,6:477\n75#7:486\n1574#8:491\n1869#9,2:492\n66#10:506\n58#10:507\n*S KotlinDebug\n*F\n+ 1 PhotoPassGalleryAdBanner.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/PhotoPassGalleryAdBannerKt\n*L\n72#1:443,6\n212#1:494,6\n268#1:500,6\n65#1:449\n65#1:450,9\n65#1:490\n65#1:459,6\n65#1:474,3\n65#1:483,2\n65#1:489\n65#1:465,9\n65#1:485\n65#1:487,2\n65#1:477,6\n81#1:486\n164#1:491\n167#1:492,2\n123#1:506\n123#1:507\n*E\n"})
public final class PhotoPassGalleryAdBannerKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GalleryBannerPosition.values().length];
            try {
                iArr[GalleryBannerPosition.TOP_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GalleryBannerPosition.TOP_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GalleryBannerPosition.TOP_RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[GalleryBannerPosition.BOTTOM_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[GalleryBannerPosition.BOTTOM_CENTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[GalleryBannerPosition.BOTTOM_RIGHT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final void BannerContentLayout(final GalleryAdBannerState galleryAdBannerState, final Function2<? super String, ? super String, Unit> function2, n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(921270814);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(galleryAdBannerState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function2) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(921270814, i2, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.BannerContentLayout (PhotoPassGalleryAdBanner.kt:114)");
            }
            androidx.compose.foundation.layout.z.c(androidx.compose.foundation.layout.p2.n(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), galleryAdBannerDimensions(mVarA, 0).getGuidelineMargin()), (b2.e) null, false, v1.v.e(-2125515660, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.w1
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PhotoPassGalleryAdBannerKt.BannerContentLayout$lambda$0(galleryAdBannerState, function2, (androidx.compose.foundation.layout.a0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, 3072, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.x1
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryAdBannerKt.BannerContentLayout$lambda$1(galleryAdBannerState, function2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BannerContentLayout$lambda$0(GalleryAdBannerState galleryAdBannerState, Function2 function2, androidx.compose.foundation.layout.a0 a0Var, n1.m mVar, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(a0Var, "$this$BoxWithConstraints");
        if ((i & 6) == 0) {
            i2 = (mVar.changed(a0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVar.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2125515660, i2, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.BannerContentLayout.<anonymous> (PhotoPassGalleryAdBanner.kt:121)");
            }
            float fH = x3.h.h(x3.h.h(a0Var.e() * 2.0f) / 3.0f);
            AdBannerTextConfig title = galleryAdBannerState.getTitle();
            if (title == null) {
                mVar.s(-534058193);
            } else {
                mVar.s(-534058192);
                m360BannerTextuFdPcIQ(title, fH, a0Var.h(androidx.compose.ui.e.a, toAlignment(title.getPosition())), mVar, 0, 0);
            }
            mVar.q();
            AdBannerTextConfig description = galleryAdBannerState.getDescription();
            if (description == null) {
                mVar.s(-533809201);
            } else {
                mVar.s(-533809200);
                m360BannerTextuFdPcIQ(description, fH, a0Var.h(androidx.compose.ui.e.a, toAlignment(description.getPosition())), mVar, 0, 0);
            }
            mVar.q();
            AdBannerCtaConfig cta = galleryAdBannerState.getCta();
            if (cta == null) {
                mVar.s(-533568083);
            } else {
                mVar.s(-533568082);
                BannerCtaButton(cta, function2, a0Var.h(androidx.compose.ui.e.a, toAlignment(cta.getPosition())), mVar, 0, 0);
            }
            mVar.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BannerContentLayout$lambda$1(GalleryAdBannerState galleryAdBannerState, Function2 function2, int i, n1.m mVar, int i2) {
        BannerContentLayout(galleryAdBannerState, function2, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0061  */
    /* JADX WARN: Code duplicated, block: B:36:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:48:0x008b  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:60:0x0109  */
    /* JADX WARN: Code duplicated, block: B:63:0x0139  */
    /* JADX WARN: Code duplicated, block: B:65:0x013e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0148  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    private static final void BannerCtaButton(final AdBannerCtaConfig adBannerCtaConfig, final Function2<? super String, ? super String, Unit> function2, androidx.compose.ui.e eVar, n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        boolean z;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        boolean z2;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        Object objN;
        n1.m mVarA = mVar.A(-324397751);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(adBannerCtaConfig) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(function2) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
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
                if (i5 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-324397751, i3, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.BannerCtaButton (PhotoPassGalleryAdBanner.kt:208)");
                }
                GalleryAdBannerDimensions galleryAdBannerDimensions = galleryAdBannerDimensions(mVarA, 0);
                if (adBannerCtaConfig.isEnabled() || adBannerCtaConfig.getNavigateTo() == null || adBannerCtaConfig.getNavigationType() == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                androidx.compose.ui.e eVar5 = eVar4;
                z3 = false;
                i4 = i3;
                i1.q0 q0VarB = i1.r0.a.b(adBannerCtaConfig.m379getBackgroundColor0d7_KjU(), adBannerCtaConfig.m380getTextColor0d7_KjU(), androidx.compose.ui.graphics.i0.q(adBannerCtaConfig.m379getBackgroundColor0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), androidx.compose.ui.graphics.i0.q(adBannerCtaConfig.m380getTextColor0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), mVarA, i1.r0.r << 12, 0);
                androidx.compose.ui.e eVarI = i3.i(eVar5, galleryAdBannerDimensions.getCtaHeight());
                if ((i4 & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if ((i4 & 112) == 32) {
                    z3 = true;
                }
                z5 = z4 | z3;
                objN = mVarA.N();
                if (z5 || objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.c2
                        public final Object invoke() {
                            return PhotoPassGalleryAdBannerKt.BannerCtaButton$lambda$0$0(adBannerCtaConfig, function2);
                        }
                    };
                    mVarA.G(objN);
                }
                i1.y0.f((Function0) objN, eVarI, z2, (androidx.compose.ui.graphics.x1) null, q0VarB, (i1.s0) null, (androidx.compose.foundation.t) null, (androidx.compose.foundation.layout.s2) null, (f0.m) null, v1.v.e(-2042603207, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.d2
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return PhotoPassGalleryAdBannerKt.BannerCtaButton$lambda$1(adBannerCtaConfig, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, 805306368, 488);
                mVarA = mVarA;
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar5;
            } else {
                mVarA.n();
                eVar3 = eVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.t1
                    public final Object invoke(Object obj, Object obj2) {
                        return PhotoPassGalleryAdBannerKt.BannerCtaButton$lambda$2(adBannerCtaConfig, function2, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
            if (i5 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (n1.w.P()) {
                n1.w.Y(-324397751, i3, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.BannerCtaButton (PhotoPassGalleryAdBanner.kt:208)");
            }
            GalleryAdBannerDimensions galleryAdBannerDimensions2 = galleryAdBannerDimensions(mVarA, 0);
            if (adBannerCtaConfig.isEnabled()) {
                z2 = false;
            } else {
                z2 = false;
            }
            androidx.compose.ui.e eVar6 = eVar4;
            z3 = false;
            i4 = i3;
            i1.q0 q0VarB2 = i1.r0.a.b(adBannerCtaConfig.m379getBackgroundColor0d7_KjU(), adBannerCtaConfig.m380getTextColor0d7_KjU(), androidx.compose.ui.graphics.i0.q(adBannerCtaConfig.m379getBackgroundColor0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), androidx.compose.ui.graphics.i0.q(adBannerCtaConfig.m380getTextColor0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), mVarA, i1.r0.r << 12, 0);
            androidx.compose.ui.e eVarI2 = i3.i(eVar6, galleryAdBannerDimensions2.getCtaHeight());
            if ((i4 & 14) == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            if ((i4 & 112) == 32) {
                z3 = true;
            }
            z5 = z4 | z3;
            objN = mVarA.N();
            if (z5) {
                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.c2
                    public final Object invoke() {
                        return PhotoPassGalleryAdBannerKt.BannerCtaButton$lambda$0$0(adBannerCtaConfig, function2);
                    }
                };
                mVarA.G(objN);
            } else {
                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.c2
                    public final Object invoke() {
                        return PhotoPassGalleryAdBannerKt.BannerCtaButton$lambda$0$0(adBannerCtaConfig, function2);
                    }
                };
                mVarA.G(objN);
            }
            i1.y0.f((Function0) objN, eVarI2, z2, (androidx.compose.ui.graphics.x1) null, q0VarB2, (i1.s0) null, (androidx.compose.foundation.t) null, (androidx.compose.foundation.layout.s2) null, (f0.m) null, v1.v.e(-2042603207, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.d2
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PhotoPassGalleryAdBannerKt.BannerCtaButton$lambda$1(adBannerCtaConfig, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, 805306368, 488);
            mVarA = mVarA;
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar6;
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.t1
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryAdBannerKt.BannerCtaButton$lambda$2(adBannerCtaConfig, function2, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BannerCtaButton$lambda$0$0(AdBannerCtaConfig adBannerCtaConfig, Function2 function2) {
        String navigateTo;
        String navigationType = adBannerCtaConfig.getNavigationType();
        if (navigationType != null && (navigateTo = adBannerCtaConfig.getNavigateTo()) != null) {
            function2.invoke(navigationType, navigateTo);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BannerCtaButton$lambda$1(AdBannerCtaConfig adBannerCtaConfig, f3 f3Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$Button");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2042603207, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.BannerCtaButton.<anonymous> (PhotoPassGalleryAdBanner.kt:227)");
            }
            jg.j(adBannerCtaConfig.getTitle(), (androidx.compose.ui.e) null, 0L, (p0.i3) null, x3.w.h(adBannerCtaConfig.getSizeSp()), (n3.z) null, adBannerCtaConfig.getFontWeight(), (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVar, 0, 0, 262062);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BannerCtaButton$lambda$2(AdBannerCtaConfig adBannerCtaConfig, Function2 function2, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        BannerCtaButton(adBannerCtaConfig, function2, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0061  */
    /* JADX WARN: Code duplicated, block: B:36:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x008e  */
    /* JADX WARN: Code duplicated, block: B:61:0x013d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0144  */
    /* JADX WARN: Code duplicated, block: B:65:0x0182  */
    /* JADX WARN: Code duplicated, block: B:66:0x0186  */
    /* JADX WARN: Code duplicated, block: B:69:0x0192  */
    /* JADX WARN: Code duplicated, block: B:78:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: BannerText-uFdPcIQ, reason: not valid java name */
    private static final void m360BannerTextuFdPcIQ(final AdBannerTextConfig adBannerTextConfig, final float f, androidx.compose.ui.e eVar, n1.m mVar, final int i, final int i2) {
        AdBannerTextConfig adBannerTextConfig2;
        int i3;
        androidx.compose.ui.e eVar2;
        boolean z;
        n1.m mVar2;
        androidx.compose.ui.e eVar3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        androidx.compose.ui.e eVarW;
        int iIntValue;
        n1.m mVarA = mVar.A(-1212898703);
        if ((i & 6) == 0) {
            adBannerTextConfig2 = adBannerTextConfig;
            i3 = (mVarA.P(adBannerTextConfig2) ? 4 : 2) | i;
        } else {
            adBannerTextConfig2 = adBannerTextConfig;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.u(f) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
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
                if (i4 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1212898703, i3, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.BannerText (PhotoPassGalleryAdBanner.kt:162)");
                }
                j3.e.b bVar = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
                bVar.n(adBannerTextConfig2.getText());
                for (AdBannerStyledSpan adBannerStyledSpan : adBannerTextConfig2.getStyledSpans()) {
                    Pair pairA = com.disney.wdpro.photopasscommons.ext.n.a(adBannerTextConfig2.getText(), adBannerStyledSpan.getText());
                    iIntValue = ((Number) pairA.component1()).intValue();
                    int iIntValue2 = ((Number) pairA.component2()).intValue();
                    if (iIntValue == -1 && iIntValue2 != -1) {
                        Float sizeSp = adBannerStyledSpan.getSizeSp();
                        long jH = x3.w.h(sizeSp != null ? sizeSp.floatValue() : adBannerTextConfig2.getSizeSp());
                        n3.e0 fontWeight = adBannerStyledSpan.getFontWeight();
                        if (fontWeight == null) {
                            fontWeight = adBannerTextConfig2.getFontWeight();
                        }
                        n3.e0 e0Var = fontWeight;
                        n3.z zVarM384getFontStyle4Lr2A7w = adBannerStyledSpan.m384getFontStyle4Lr2A7w();
                        bVar.f(new j3.p2(0L, jH, e0Var, n3.z.c(zVarM384getFontStyle4Lr2A7w != null ? zVarM384getFontStyle4Lr2A7w.i() : adBannerTextConfig2.m391getFontStyle_LCdwA()), (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j3.m0) null, (j2.g) null, 65521, (DefaultConstructorMarker) null), iIntValue, iIntValue2);
                    }
                }
                j3.e eVarX = bVar.x();
                long jM390getColor0d7_KjU = adBannerTextConfig2.m390getColor0d7_KjU();
                long jH2 = x3.w.h(adBannerTextConfig2.getSizeSp());
                n3.e0 fontWeight2 = adBannerTextConfig2.getFontWeight();
                int iM391getFontStyle_LCdwA = adBannerTextConfig2.m391getFontStyle_LCdwA();
                int iM392getTextAligne0LSkKk = adBannerTextConfig2.m392getTextAligne0LSkKk();
                androidx.compose.ui.e eVarC = i3.C(eVar4, (b2.e) null, false, 3, (Object) null);
                if (adBannerTextConfig2.getConstrainWidth()) {
                    eVarW = i3.w(androidx.compose.ui.e.a, f);
                } else {
                    eVarW = androidx.compose.ui.e.a;
                }
                eVar3 = eVar4;
                mVar2 = mVarA;
                jg.k(eVarX, eVarC.then(eVarW), jM390getColor0d7_KjU, (p0.i3) null, jH2, n3.z.c(iM391getFontStyle_LCdwA), fontWeight2, (n3.m) null, 0L, (u3.k) null, u3.j.h(iM392getTextAligne0LSkKk), 0L, 0, false, 0, 0, (Map) null, (Function1) null, (g3) null, mVar2, 0, 0, 523144);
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
                final androidx.compose.ui.e eVar5 = eVar3;
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.z1
                    public final Object invoke(Object obj, Object obj2) {
                        return PhotoPassGalleryAdBannerKt.BannerText_uFdPcIQ$lambda$1(adBannerTextConfig, f, eVar5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
            if (i4 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (n1.w.P()) {
                n1.w.Y(-1212898703, i3, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.BannerText (PhotoPassGalleryAdBanner.kt:162)");
            }
            j3.e.b bVar2 = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
            bVar2.n(adBannerTextConfig2.getText());
            while (r7.hasNext()) {
                Pair pairA2 = com.disney.wdpro.photopasscommons.ext.n.a(adBannerTextConfig2.getText(), adBannerStyledSpan.getText());
                iIntValue = ((Number) pairA2.component1()).intValue();
                int iIntValue3 = ((Number) pairA2.component2()).intValue();
                if (iIntValue == -1) {
                }
            }
            j3.e eVarX2 = bVar2.x();
            long jM390getColor0d7_KjU2 = adBannerTextConfig2.m390getColor0d7_KjU();
            long jH3 = x3.w.h(adBannerTextConfig2.getSizeSp());
            n3.e0 fontWeight3 = adBannerTextConfig2.getFontWeight();
            int iM391getFontStyle_LCdwA2 = adBannerTextConfig2.m391getFontStyle_LCdwA();
            int iM392getTextAligne0LSkKk2 = adBannerTextConfig2.m392getTextAligne0LSkKk();
            androidx.compose.ui.e eVarC2 = i3.C(eVar4, (b2.e) null, false, 3, (Object) null);
            if (adBannerTextConfig2.getConstrainWidth()) {
                eVarW = i3.w(androidx.compose.ui.e.a, f);
            } else {
                eVarW = androidx.compose.ui.e.a;
            }
            eVar3 = eVar4;
            mVar2 = mVarA;
            jg.k(eVarX2, eVarC2.then(eVarW), jM390getColor0d7_KjU2, (p0.i3) null, jH3, n3.z.c(iM391getFontStyle_LCdwA2), fontWeight3, (n3.m) null, 0L, (u3.k) null, u3.j.h(iM392getTextAligne0LSkKk2), 0L, 0, false, 0, 0, (Map) null, (Function1) null, (g3) null, mVar2, 0, 0, 523144);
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
            final androidx.compose.ui.e eVar6 = eVar3;
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.z1
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryAdBannerKt.BannerText_uFdPcIQ$lambda$1(adBannerTextConfig, f, eVar6, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BannerText_uFdPcIQ$lambda$1(AdBannerTextConfig adBannerTextConfig, float f, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        m360BannerTextuFdPcIQ(adBannerTextConfig, f, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void PhotoPassGalleryAdBanner(@Nullable androidx.compose.ui.e eVar, @NotNull final GalleryAdBannerState galleryAdBannerState, @NotNull final Function2<? super String, ? super String, Unit> function2, @NotNull final Function2<? super String, ? super String, Unit> function3, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        androidx.compose.ui.e eVarJ;
        androidx.compose.ui.e eVar4;
        int i4;
        Intrinsics.checkNotNullParameter(galleryAdBannerState, "state");
        Intrinsics.checkNotNullParameter(function2, "onBannerClick");
        Intrinsics.checkNotNullParameter(function3, "onCtaClick");
        n1.m mVarA = mVar.A(-1183242506);
        int i5 = i2 & 1;
        if (i5 != 0) {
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
            i3 |= mVarA.P(galleryAdBannerState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(function3) ? 2048 : 1024;
        }
        if (mVarA.e((i3 & 1171) != 1170, i3 & 1)) {
            androidx.compose.ui.e eVar5 = i5 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(-1183242506, i3, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassGalleryAdBanner (PhotoPassGalleryAdBanner.kt:62)");
            }
            GalleryAdBannerDimensions galleryAdBannerDimensions = galleryAdBannerDimensions(mVarA, 0);
            androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.p2.r(i3.i(i3.h(eVar5, 0.0f, 1, (Object) null), galleryAdBannerDimensions.getHeight()), 0.0f, 0.0f, 0.0f, galleryAdBannerDimensions.getBottomMargin(), 7, (Object) null);
            if (galleryAdBannerState.getBannerDeeplink() == null || galleryAdBannerState.getBannerDeeplinkType() == null) {
                mVarA.s(1070307486);
                mVarA.q();
                eVarJ = androidx.compose.ui.e.a;
            } else {
                mVarA.s(-1180373948);
                androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                boolean zP = ((i3 & 896) == 256) | mVarA.P(galleryAdBannerState);
                Object objN = mVarA.N();
                if (zP || objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.a2
                        public final Object invoke() {
                            return PhotoPassGalleryAdBannerKt.PhotoPassGalleryAdBanner$lambda$0$0(function2, galleryAdBannerState);
                        }
                    };
                    mVarA.G(objN);
                }
                eVarJ = androidx.compose.foundation.z.j(aVar, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN, 15, (Object) null);
                mVarA.q();
            }
            androidx.compose.ui.e eVarThen = eVarR.then(eVarJ);
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarThen);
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
            if (galleryAdBannerState.getBackgroundImageUrl() != null) {
                mVarA.s(-707898012);
                i4 = i3;
                eVar4 = eVar5;
                ib.t.a(yb.g.a(new yb.f.a((Context) mVarA.l(AndroidCompositionLocals_androidKt.g())).c(galleryAdBannerState.getBackgroundImageUrl()), true).a(), (String) null, i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), (Function1) null, (Function1) null, (b2.e) null, x2.h.a.a(), 0.0f, (androidx.compose.ui.graphics.j0) null, 0, false, mVarA, 1573296, 0, 1976);
                mVar2 = mVarA;
                mVar2.q();
            } else {
                eVar4 = eVar5;
                i4 = i3;
                mVar2 = mVarA;
                mVar2.s(-707535808);
                androidx.compose.foundation.layout.q.b(androidx.compose.foundation.h.d(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), PhotoPassGalleryColors.INSTANCE.m469getPromoBannerDefaultBackground0d7_KjU(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), mVar2, 6);
                mVar2.q();
            }
            BannerContentLayout(galleryAdBannerState, function3, mVar2, ((i4 >> 6) & 112) | ((i4 >> 3) & 14));
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar4;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.b2
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryAdBannerKt.PhotoPassGalleryAdBanner$lambda$2(eVar3, galleryAdBannerState, function2, function3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGalleryAdBanner$lambda$0$0(Function2 function2, GalleryAdBannerState galleryAdBannerState) {
        function2.invoke(galleryAdBannerState.getBannerDeeplinkType(), galleryAdBannerState.getBannerDeeplink());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGalleryAdBanner$lambda$2(androidx.compose.ui.e eVar, GalleryAdBannerState galleryAdBannerState, Function2 function2, Function2 function3, int i, int i2, n1.m mVar, int i3) {
        PhotoPassGalleryAdBanner(eVar, galleryAdBannerState, function2, function3, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void PhotoPassGalleryAdBannerActivationPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-1820002119);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1820002119, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassGalleryAdBannerActivationPreview (PhotoPassGalleryAdBanner.kt:360)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$PhotoPassGalleryAdBannerKt.INSTANCE.m314getLambda$1402435666$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.v1
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryAdBannerKt.PhotoPassGalleryAdBannerActivationPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGalleryAdBannerActivationPreview$lambda$0(int i, n1.m mVar, int i2) {
        PhotoPassGalleryAdBannerActivationPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void PhotoPassGalleryAdBannerApAddOnPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-1752325482);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1752325482, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassGalleryAdBannerApAddOnPreview (PhotoPassGalleryAdBanner.kt:396)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$PhotoPassGalleryAdBannerKt.INSTANCE.m316getLambda$780894271$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.y1
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryAdBannerKt.PhotoPassGalleryAdBannerApAddOnPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGalleryAdBannerApAddOnPreview$lambda$0(int i, n1.m mVar, int i2) {
        PhotoPassGalleryAdBannerApAddOnPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void PhotoPassGalleryAdBannerEzPrintsPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-563628364);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-563628364, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassGalleryAdBannerEzPrintsPreview (PhotoPassGalleryAdBanner.kt:321)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$PhotoPassGalleryAdBannerKt.INSTANCE.m315getLambda$514031895$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.s1
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryAdBannerKt.PhotoPassGalleryAdBannerEzPrintsPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGalleryAdBannerEzPrintsPreview$lambda$0(int i, n1.m mVar, int i2) {
        PhotoPassGalleryAdBannerEzPrintsPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void PhotoPassGalleryAdBannerMemoryMakerPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-928262140);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-928262140, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassGalleryAdBannerMemoryMakerPreview (PhotoPassGalleryAdBanner.kt:275)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$PhotoPassGalleryAdBannerKt.INSTANCE.m317getLambda$868603985$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.u1
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryAdBannerKt.PhotoPassGalleryAdBannerMemoryMakerPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGalleryAdBannerMemoryMakerPreview$lambda$0(int i, n1.m mVar, int i2) {
        PhotoPassGalleryAdBannerMemoryMakerPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final GalleryAdBannerDimensions galleryAdBannerDimensions(n1.m mVar, int i) {
        if (n1.w.P()) {
            n1.w.Y(-66941541, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.galleryAdBannerDimensions (PhotoPassGalleryAdBanner.kt:267)");
        }
        Object objN = mVar.N();
        if (objN == n1.m.a.a()) {
            objN = new GalleryAdBannerPortraitDimensions();
            mVar.G(objN);
        }
        GalleryAdBannerPortraitDimensions galleryAdBannerPortraitDimensions = (GalleryAdBannerPortraitDimensions) objN;
        if (n1.w.P()) {
            n1.w.X();
        }
        return galleryAdBannerPortraitDimensions;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final b2.e toAlignment(GalleryBannerPosition galleryBannerPosition) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[galleryBannerPosition.ordinal()]) {
            case 1:
                return b2.e.a.o();
            case 2:
                return b2.e.a.m();
            case 3:
                return b2.e.a.n();
            case 4:
                return b2.e.a.d();
            case 5:
                return b2.e.a.b();
            case 6:
                return b2.e.a.c();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
