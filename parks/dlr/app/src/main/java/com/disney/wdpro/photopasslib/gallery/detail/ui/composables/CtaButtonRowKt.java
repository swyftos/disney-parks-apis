package com.disney.wdpro.photopasslib.gallery.detail.ui.composables;

import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.gallery.detail.ui.model.CtaButtonRowStyle;
import com.disney.wdpro.photopasslib.gallery.detail.ui.model.CtaButtonRowUiState;
import com.disney.wdpro.photopasslib.gallery.detail.ui.model.PhotoGiftsMode;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.profile_ui.utils.ProfilePreference;
import i1.jg;
import i1.p7;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ai\u0010\f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\f\u0010\r\u001a1\u0010\u0012\u001a\u00020\u0007*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001aO\u0010\u001d\u001a\u00020\u0007*\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0018\u001a\u00020\u00162\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u000f\u0010\u001f\u001a\u00020\u001eH\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u000f\u0010!\u001a\u00020\u0007H\u0003¢\u0006\u0004\b!\u0010\"\u001a\u000f\u0010#\u001a\u00020\u0007H\u0003¢\u0006\u0004\b#\u0010\"\u001a\u000f\u0010$\u001a\u00020\u0007H\u0003¢\u0006\u0004\b$\u0010\"\"\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/CtaButtonRowUiState;", "state", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/CtaButtonRowStyle;", "style", "Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function0;", "", "onBuyClick", "onDownloadClick", "onPhotoGiftsClick", "onMoreClick", "CtaButtonRow", "(Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/CtaButtonRowUiState;Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/CtaButtonRowStyle;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "Landroidx/compose/foundation/layout/f3;", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/PhotoGiftsMode;", "mode", "onClick", "PhotoGiftsButton", "(Landroidx/compose/foundation/layout/f3;Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/PhotoGiftsMode;Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/CtaButtonRowStyle;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "", "iconRes", "", "label", "testTag", "Landroidx/compose/ui/graphics/i0;", "iconTint", "CtaButton-PIknLig", "(Landroidx/compose/foundation/layout/f3;ILjava/lang/String;Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/CtaButtonRowStyle;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/ui/graphics/i0;Ln1/m;II)V", "CtaButton", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/CtaButtonRowDimensions;", "ctaButtonRowDimensions", "(Ln1/m;I)Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/CtaButtonRowDimensions;", "CtaButtonRowStackedEzPrintsPreview", "(Ln1/m;I)V", "CtaButtonRowPillShutterflyPreview", "CtaButtonRowNoPhotoGiftsPreview", "Lx3/v;", "LABEL_FONT_SIZE", "J", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCtaButtonRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CtaButtonRow.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/CtaButtonRowKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,276:1\n1282#2,6:277\n1282#2,6:283\n1282#2,6:289\n1282#2,6:295\n1282#2,6:420\n99#3,6:301\n106#3:337\n99#3:379\n96#3,9:380\n106#3:419\n80#4,6:307\n87#4,3:322\n90#4,2:331\n94#4:336\n80#4,6:348\n87#4,3:363\n90#4,2:372\n94#4:377\n80#4,6:389\n87#4,3:404\n90#4,2:413\n94#4:418\n391#5,9:313\n400#5,3:333\n391#5,9:354\n400#5,3:374\n391#5,9:395\n400#5,3:415\n4360#6,6:325\n4360#6,6:366\n4360#6,6:407\n87#7:338\n84#7,9:339\n94#7:378\n1#8:426\n*S KotlinDebug\n*F\n+ 1 CtaButtonRow.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/CtaButtonRowKt\n*L\n54#1:277,6\n55#1:283,6\n56#1:289,6\n57#1:295,6\n234#1:420,6\n61#1:301,6\n61#1:337\n194#1:379\n194#1:380,9\n194#1:419\n61#1:307,6\n61#1:322,3\n61#1:331,2\n61#1:336\n178#1:348,6\n178#1:363,3\n178#1:372,2\n178#1:377\n194#1:389,6\n194#1:404,3\n194#1:413,2\n194#1:418\n61#1:313,9\n61#1:333,3\n178#1:354,9\n178#1:374,3\n194#1:395,9\n194#1:415,3\n61#1:325,6\n178#1:366,6\n194#1:407,6\n178#1:338\n178#1:339,9\n178#1:378\n*E\n"})
public final class CtaButtonRowKt {
    private static final long LABEL_FONT_SIZE = x3.w.i(12);

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PhotoGiftsMode.values().length];
            try {
                iArr[PhotoGiftsMode.EZPRINTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhotoGiftsMode.SHUTTERFLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0212  */
    /* JADX WARN: Code duplicated, block: B:102:0x025e  */
    /* JADX WARN: Code duplicated, block: B:104:0x026d  */
    /* JADX WARN: Code duplicated, block: B:106:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:109:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:110:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:115:0x02df  */
    /* JADX WARN: Code duplicated, block: B:118:0x0300  */
    /* JADX WARN: Code duplicated, block: B:120:0x0306  */
    /* JADX WARN: Code duplicated, block: B:123:0x0317  */
    /* JADX WARN: Code duplicated, block: B:125:0x0367  */
    /* JADX WARN: Code duplicated, block: B:129:0x037a  */
    /* JADX WARN: Code duplicated, block: B:131:0x0380  */
    /* JADX WARN: Code duplicated, block: B:134:0x038a  */
    /* JADX WARN: Code duplicated, block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00be  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00da  */
    /* JADX WARN: Code duplicated, block: B:77:0x0113  */
    /* JADX WARN: Code duplicated, block: B:78:0x013a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0166  */
    /* JADX WARN: Code duplicated, block: B:83:0x0198  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:95:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:97:0x01fc  */
    /* JADX INFO: renamed from: CtaButton-PIknLig, reason: not valid java name */
    private static final void m255CtaButtonPIknLig(final androidx.compose.foundation.layout.f3 f3Var, final int i, final String str, final CtaButtonRowStyle ctaButtonRowStyle, final Function0<Unit> function0, final String str2, androidx.compose.ui.graphics.i0 i0Var, n1.m mVar, final int i2, final int i3) {
        int i4;
        Function0<Unit> function1;
        androidx.compose.ui.graphics.i0 i0Var2;
        boolean z;
        final androidx.compose.ui.graphics.i0 i0Var3;
        w3 w3VarC;
        androidx.compose.ui.graphics.i0 i0Var4;
        CtaButtonRowStyle ctaButtonRowStyle2;
        long jA;
        long j;
        CtaButtonRowDimensions ctaButtonRowDimensions;
        androidx.compose.ui.e eVar;
        androidx.compose.ui.e eVarJ;
        androidx.compose.ui.e eVar2;
        androidx.compose.ui.e eVar3;
        androidx.compose.ui.e eVarP;
        androidx.compose.ui.e eVarThen;
        int i5;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        long j2;
        int iHashCode2;
        Function0 function0A2;
        n1.m mVarA2;
        Function2 function2B2;
        long j3;
        int i6;
        n1.m mVarA3 = mVar.A(-331256539);
        if ((i2 & 6) == 0) {
            i4 = (mVarA3.changed(f3Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= mVarA3.w(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= mVarA3.changed(str) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= mVarA3.w(ctaButtonRowStyle.ordinal()) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            function1 = function0;
            i4 |= mVarA3.P(function1) ? 16384 : 8192;
        } else {
            function1 = function0;
        }
        if ((196608 & i2) == 0) {
            i4 |= mVarA3.changed(str2) ? 131072 : 65536;
        }
        int i7 = i3 & 32;
        if (i7 == 0) {
            if ((1572864 & i2) == 0) {
                i0Var2 = i0Var;
                i4 |= mVarA3.changed(i0Var2) ? 1048576 : 524288;
            }
            if ((599187 & i4) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA3.e(z, i4 & 1)) {
                if (i7 != 0) {
                    i0Var4 = null;
                } else {
                    i0Var4 = i0Var2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-331256539, i4, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CtaButton (CtaButtonRow.kt:150)");
                }
                ctaButtonRowStyle2 = CtaButtonRowStyle.STACKED;
                if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                    mVarA3.s(1371526167);
                    jA = e3.a.a(R.color.pp_media_detail_icon_text_color, mVarA3, 0);
                    mVarA3.q();
                } else {
                    mVarA3.s(1371600846);
                    jA = e3.a.a(R.color.pp_white, mVarA3, 0);
                    mVarA3.q();
                }
                j = jA;
                ctaButtonRowDimensions = ctaButtonRowDimensions(mVarA3, 0);
                eVar = androidx.compose.ui.e.a;
                eVarJ = androidx.compose.foundation.z.j(androidx.compose.ui.platform.x2.a(eVar, str2), false, (String) null, (g3.j) null, (f0.m) null, function1, 15, (Object) null);
                if (ctaButtonRowStyle == CtaButtonRowStyle.PILL) {
                    mVarA3.s(1371857464);
                    eVarP = androidx.compose.foundation.layout.p2.n(androidx.compose.foundation.h.c(eVar, e3.a.a(R.color.pp_media_detail_cta_background, mVarA3, 0), o0.h.d(ctaButtonRowDimensions.getPillCornerRadius())), ctaButtonRowDimensions.getMediumSpacing());
                    mVarA3.q();
                    eVar3 = eVar;
                    eVar2 = eVarJ;
                } else {
                    mVarA3.s(1372149112);
                    mVarA3.q();
                    eVar2 = eVarJ;
                    eVar3 = eVar;
                    eVarP = androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.layout.f3.d(f3Var, eVar, 1.0f, false, 2, (Object) null), 0.0f, ctaButtonRowDimensions.getSmallSpacing(), 1, (Object) null);
                }
                eVarThen = eVar2.then(eVarP);
                if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                    mVarA3.s(1372350364);
                    x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.g(), mVarA3, 48);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF = mVarA3.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA3, eVarThen);
                    z2.g.a aVar = z2.g.k0;
                    function0A2 = aVar.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    z4.b(mVarA2, d0VarA, aVar.e());
                    z4.b(mVarA2, i0VarF, aVar.g());
                    function2B2 = aVar.b();
                    if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE, aVar.f());
                    androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                    l2.d dVarC = e3.d.c(i, mVarA3, (i4 >> 3) & 14);
                    if (i0Var4 != null) {
                        j3 = i0Var4.A();
                    } else {
                        j3 = androidx.compose.ui.graphics.i0.b.j();
                    }
                    i6 = i4;
                    p7.d(dVarC, (String) null, (androidx.compose.ui.e) null, j3, mVarA3, 48, 4);
                    if (str != null) {
                        mVarA3.s(-457741872);
                        jg.j(str, androidx.compose.foundation.layout.p2.r(eVar3, 0.0f, ctaButtonRowDimensions.getSmallSpacing(), 0.0f, 0.0f, 13, (Object) null), j, (p0.i3) null, LABEL_FONT_SIZE, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, ((i6 >> 6) & 14) | 24576, 0, 262120);
                        mVarA3 = mVarA3;
                    } else {
                        mVarA3.s(-465327634);
                    }
                    mVarA3.q();
                    mVarA3.i();
                    mVarA3.q();
                } else {
                    i5 = i4;
                    mVarA3.s(1372928545);
                    x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA3, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF2 = mVarA3.f();
                    androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA3, eVarThen);
                    z2.g.a aVar2 = z2.g.k0;
                    function0A = aVar2.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    z4.b(mVarA, d0VarB, aVar2.e());
                    z4.b(mVarA, i0VarF2, aVar2.g());
                    function2B = aVar2.b();
                    if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE2, aVar2.f());
                    androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
                    l2.d dVarC2 = e3.d.c(i, mVarA3, (i5 >> 3) & 14);
                    if (i0Var4 != null) {
                        j2 = i0Var4.A();
                    } else {
                        j2 = androidx.compose.ui.graphics.i0.b.j();
                    }
                    p7.d(dVarC2, (String) null, (androidx.compose.ui.e) null, j2, mVarA3, 48, 4);
                    if (str != null) {
                        mVarA3.s(-1057183739);
                        jg.j(str, androidx.compose.foundation.layout.p2.r(eVar3, ctaButtonRowDimensions.getSmallSpacing(), 0.0f, 0.0f, 0.0f, 14, (Object) null), j, (p0.i3) null, LABEL_FONT_SIZE, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, ((i5 >> 6) & 14) | 24576, 0, 262120);
                        mVarA3 = mVarA3;
                    } else {
                        mVarA3.s(-1065340955);
                    }
                    mVarA3.q();
                    mVarA3.i();
                    mVarA3.q();
                }
                if (n1.w.P()) {
                    n1.w.X();
                }
                i0Var3 = i0Var4;
            } else {
                mVarA3.n();
                i0Var3 = i0Var2;
            }
            w3VarC = mVarA3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.b0
                    public final Object invoke(Object obj, Object obj2) {
                        return CtaButtonRowKt.CtaButton_PIknLig$lambda$2(f3Var, i, str, ctaButtonRowStyle, function0, str2, i0Var3, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 1572864;
        i0Var2 = i0Var;
        if ((599187 & i4) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA3.e(z, i4 & 1)) {
            if (i7 != 0) {
                i0Var4 = null;
            } else {
                i0Var4 = i0Var2;
            }
            if (n1.w.P()) {
                n1.w.Y(-331256539, i4, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CtaButton (CtaButtonRow.kt:150)");
            }
            ctaButtonRowStyle2 = CtaButtonRowStyle.STACKED;
            if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                mVarA3.s(1371526167);
                jA = e3.a.a(R.color.pp_media_detail_icon_text_color, mVarA3, 0);
                mVarA3.q();
            } else {
                mVarA3.s(1371600846);
                jA = e3.a.a(R.color.pp_white, mVarA3, 0);
                mVarA3.q();
            }
            j = jA;
            ctaButtonRowDimensions = ctaButtonRowDimensions(mVarA3, 0);
            eVar = androidx.compose.ui.e.a;
            eVarJ = androidx.compose.foundation.z.j(androidx.compose.ui.platform.x2.a(eVar, str2), false, (String) null, (g3.j) null, (f0.m) null, function1, 15, (Object) null);
            if (ctaButtonRowStyle == CtaButtonRowStyle.PILL) {
                mVarA3.s(1371857464);
                eVarP = androidx.compose.foundation.layout.p2.n(androidx.compose.foundation.h.c(eVar, e3.a.a(R.color.pp_media_detail_cta_background, mVarA3, 0), o0.h.d(ctaButtonRowDimensions.getPillCornerRadius())), ctaButtonRowDimensions.getMediumSpacing());
                mVarA3.q();
                eVar3 = eVar;
                eVar2 = eVarJ;
            } else {
                mVarA3.s(1372149112);
                mVarA3.q();
                eVar2 = eVarJ;
                eVar3 = eVar;
                eVarP = androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.layout.f3.d(f3Var, eVar, 1.0f, false, 2, (Object) null), 0.0f, ctaButtonRowDimensions.getSmallSpacing(), 1, (Object) null);
            }
            eVarThen = eVar2.then(eVarP);
            if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                mVarA3.s(1372350364);
                x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.g(), mVarA3, 48);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF3 = mVarA3.f();
                androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA3, eVarThen);
                z2.g.a aVar3 = z2.g.k0;
                function0A2 = aVar3.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = z4.a(mVarA3);
                z4.b(mVarA2, d0VarA2, aVar3.e());
                z4.b(mVarA2, i0VarF3, aVar3.g());
                function2B2 = aVar3.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE3, aVar3.f());
                androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
                l2.d dVarC3 = e3.d.c(i, mVarA3, (i4 >> 3) & 14);
                if (i0Var4 != null) {
                    j3 = i0Var4.A();
                } else {
                    j3 = androidx.compose.ui.graphics.i0.b.j();
                }
                i6 = i4;
                p7.d(dVarC3, (String) null, (androidx.compose.ui.e) null, j3, mVarA3, 48, 4);
                if (str != null) {
                    mVarA3.s(-457741872);
                    jg.j(str, androidx.compose.foundation.layout.p2.r(eVar3, 0.0f, ctaButtonRowDimensions.getSmallSpacing(), 0.0f, 0.0f, 13, (Object) null), j, (p0.i3) null, LABEL_FONT_SIZE, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, ((i6 >> 6) & 14) | 24576, 0, 262120);
                    mVarA3 = mVarA3;
                } else {
                    mVarA3.s(-465327634);
                }
                mVarA3.q();
                mVarA3.i();
                mVarA3.q();
            } else {
                i5 = i4;
                mVarA3.s(1372928545);
                x2.d0 d0VarB2 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA3, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF4 = mVarA3.f();
                androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA3, eVarThen);
                z2.g.a aVar4 = z2.g.k0;
                function0A = aVar4.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                z4.b(mVarA, d0VarB2, aVar4.e());
                z4.b(mVarA, i0VarF4, aVar4.g());
                function2B = aVar4.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE4, aVar4.f());
                androidx.compose.foundation.layout.g3 g3Var2 = androidx.compose.foundation.layout.g3.a;
                l2.d dVarC4 = e3.d.c(i, mVarA3, (i5 >> 3) & 14);
                if (i0Var4 != null) {
                    j2 = i0Var4.A();
                } else {
                    j2 = androidx.compose.ui.graphics.i0.b.j();
                }
                p7.d(dVarC4, (String) null, (androidx.compose.ui.e) null, j2, mVarA3, 48, 4);
                if (str != null) {
                    mVarA3.s(-1057183739);
                    jg.j(str, androidx.compose.foundation.layout.p2.r(eVar3, ctaButtonRowDimensions.getSmallSpacing(), 0.0f, 0.0f, 0.0f, 14, (Object) null), j, (p0.i3) null, LABEL_FONT_SIZE, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, ((i5 >> 6) & 14) | 24576, 0, 262120);
                    mVarA3 = mVarA3;
                } else {
                    mVarA3.s(-1065340955);
                }
                mVarA3.q();
                mVarA3.i();
                mVarA3.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
            i0Var3 = i0Var4;
        } else {
            mVarA3.n();
            i0Var3 = i0Var2;
        }
        w3VarC = mVarA3.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.b0
                public final Object invoke(Object obj, Object obj2) {
                    return CtaButtonRowKt.CtaButton_PIknLig$lambda$2(f3Var, i, str, ctaButtonRowStyle, function0, str2, i0Var3, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0154  */
    /* JADX WARN: Code duplicated, block: B:104:0x015c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0179  */
    /* JADX WARN: Code duplicated, block: B:108:0x0195  */
    /* JADX WARN: Code duplicated, block: B:111:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:112:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:115:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:118:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:119:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:122:0x021c  */
    /* JADX WARN: Code duplicated, block: B:124:0x022a  */
    /* JADX WARN: Code duplicated, block: B:127:0x025c  */
    /* JADX WARN: Code duplicated, block: B:129:0x0264  */
    /* JADX WARN: Code duplicated, block: B:130:0x0267  */
    /* JADX WARN: Code duplicated, block: B:133:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:136:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:138:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:141:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:143:0x0308  */
    /* JADX WARN: Code duplicated, block: B:146:0x0312  */
    /* JADX WARN: Code duplicated, block: B:148:0x031a  */
    /* JADX WARN: Code duplicated, block: B:150:0x031e  */
    /* JADX WARN: Code duplicated, block: B:152:0x0323  */
    /* JADX WARN: Code duplicated, block: B:153:0x0339  */
    /* JADX WARN: Code duplicated, block: B:156:0x036a  */
    /* JADX WARN: Code duplicated, block: B:159:0x0377  */
    /* JADX WARN: Code duplicated, block: B:161:0x0384  */
    /* JADX WARN: Code duplicated, block: B:164:0x0391  */
    /* JADX WARN: Code duplicated, block: B:167:0x039d  */
    /* JADX WARN: Code duplicated, block: B:170:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0062  */
    /* JADX WARN: Code duplicated, block: B:32:0x0067  */
    /* JADX WARN: Code duplicated, block: B:34:0x006b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0073  */
    /* JADX WARN: Code duplicated, block: B:37:0x0076  */
    /* JADX WARN: Code duplicated, block: B:41:0x007d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0082  */
    /* JADX WARN: Code duplicated, block: B:45:0x0086  */
    /* JADX WARN: Code duplicated, block: B:47:0x008e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0091  */
    /* JADX WARN: Code duplicated, block: B:52:0x009a  */
    /* JADX WARN: Code duplicated, block: B:54:0x009e  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:73:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00de  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:85:0x0107  */
    /* JADX WARN: Code duplicated, block: B:87:0x010a  */
    /* JADX WARN: Code duplicated, block: B:89:0x0116  */
    /* JADX WARN: Code duplicated, block: B:92:0x0123  */
    /* JADX WARN: Code duplicated, block: B:94:0x012f  */
    /* JADX WARN: Code duplicated, block: B:97:0x013c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0148  */
    public static final void CtaButtonRow(@NotNull final CtaButtonRowUiState ctaButtonRowUiState, @NotNull final CtaButtonRowStyle ctaButtonRowStyle, @Nullable androidx.compose.ui.e eVar, @Nullable Function0<Unit> function0, @Nullable Function0<Unit> function1, @Nullable Function0<Unit> function2, @Nullable Function0<Unit> function3, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        int i4;
        Function0<Unit> function4;
        int i5;
        int i6;
        Function0<Unit> function5;
        int i7;
        int i8;
        final Function0<Unit> function6;
        int i9;
        int i10;
        int i11;
        boolean z;
        final androidx.compose.ui.e eVar3;
        final Function0<Unit> function7;
        final Function0<Unit> function8;
        final Function0<Unit> function9;
        final Function0<Unit> function10;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        Function0<Unit> function11;
        Function0<Unit> function12;
        CtaButtonRowDimensions ctaButtonRowDimensions;
        CtaButtonRowStyle ctaButtonRowStyle2;
        androidx.compose.ui.e eVarD;
        CtaButtonRowStyle ctaButtonRowStyle3;
        androidx.compose.foundation.layout.j.f fVarE;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        androidx.compose.foundation.layout.g3 g3Var;
        v1.b bVarE;
        CtaButtonRowStyle ctaButtonRowStyle4;
        int i12;
        androidx.compose.ui.graphics.i0 i0Var;
        CtaButtonRowStyle ctaButtonRowStyle5;
        CtaButtonRowStyle ctaButtonRowStyle6;
        Function0<Unit> function13;
        PhotoGiftsMode photoGiftsMode;
        PhotoGiftsMode photoGiftsMode2;
        Function0<Unit> function14;
        PhotoGiftsMode photoGiftsMode3;
        int i13;
        int i14;
        androidx.compose.ui.graphics.i0 i0VarM;
        int i15;
        Object objN;
        Object objN2;
        Object objN3;
        Object objN4;
        Intrinsics.checkNotNullParameter(ctaButtonRowUiState, "state");
        Intrinsics.checkNotNullParameter(ctaButtonRowStyle, "style");
        n1.m mVarA2 = mVar.A(-1625253241);
        if ((i & 6) == 0) {
            i3 = (mVarA2.changed(ctaButtonRowUiState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA2.w(ctaButtonRowStyle.ordinal()) ? 32 : 16;
        }
        int i16 = i2 & 4;
        if (i16 == 0) {
            if ((i & 384) == 0) {
                eVar2 = eVar;
                i3 |= mVarA2.changed(eVar2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    function4 = function0;
                    if (mVarA2.P(function4)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        function5 = function1;
                        if (mVarA2.P(function5)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 32;
                    if (i8 != 0) {
                        if ((196608 & i) == 0) {
                            function6 = function2;
                            if (mVarA2.P(function6)) {
                                i9 = 131072;
                            } else {
                                i9 = 65536;
                            }
                            i3 |= i9;
                        }
                        i10 = i2 & 64;
                        if (i10 != 0) {
                            i3 |= 1572864;
                        } else if ((i & 1572864) == 0) {
                            if (mVarA2.P(function3)) {
                                i11 = 1048576;
                            } else {
                                i11 = 524288;
                            }
                            i3 |= i11;
                        }
                        if ((i3 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (mVarA2.e(z, i3 & 1)) {
                            if (i16 != 0) {
                                eVar4 = androidx.compose.ui.e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i4 != 0) {
                                objN4 = mVarA2.N();
                                if (objN4 == n1.m.a.a()) {
                                    objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e0
                                        public final Object invoke() {
                                            return Unit.INSTANCE;
                                        }
                                    };
                                    mVarA2.G(objN4);
                                }
                                function11 = (Function0) objN4;
                            } else {
                                function11 = function4;
                            }
                            if (i6 != 0) {
                                objN3 = mVarA2.N();
                                if (objN3 == n1.m.a.a()) {
                                    objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f0
                                        public final Object invoke() {
                                            return Unit.INSTANCE;
                                        }
                                    };
                                    mVarA2.G(objN3);
                                }
                                function5 = (Function0) objN3;
                            }
                            if (i8 != 0) {
                                objN2 = mVarA2.N();
                                if (objN2 == n1.m.a.a()) {
                                    objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g0
                                        public final Object invoke() {
                                            return Unit.INSTANCE;
                                        }
                                    };
                                    mVarA2.G(objN2);
                                }
                                function6 = (Function0) objN2;
                            }
                            if (i10 != 0) {
                                objN = mVarA2.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.h0
                                        public final Object invoke() {
                                            return Unit.INSTANCE;
                                        }
                                    };
                                    mVarA2.G(objN);
                                }
                                function12 = (Function0) objN;
                            } else {
                                function12 = function3;
                            }
                            if (n1.w.P()) {
                                n1.w.Y(-1625253241, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CtaButtonRow (CtaButtonRow.kt:57)");
                            }
                            ctaButtonRowDimensions = ctaButtonRowDimensions(mVarA2, 0);
                            androidx.compose.ui.e eVarA = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.h(eVar4, 0.0f, 1, (Object) null), DetailViewTestTags.CTA_BUTTON_ROW);
                            ctaButtonRowStyle2 = CtaButtonRowStyle.STACKED;
                            if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                                mVarA2.s(-752473303);
                                eVarD = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, e3.a.a(R.color.pp_media_detail_cta_background, mVarA2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                                mVarA2.q();
                            } else {
                                mVarA2.s(-752356309);
                                mVarA2.q();
                                eVarD = androidx.compose.ui.e.a;
                            }
                            androidx.compose.ui.e eVarN = androidx.compose.foundation.layout.p2.n(eVarA.then(eVarD), ctaButtonRowDimensions.getOuterPadding());
                            ctaButtonRowStyle3 = CtaButtonRowStyle.PILL;
                            if (ctaButtonRowStyle == ctaButtonRowStyle3) {
                                fVarE = androidx.compose.foundation.layout.j.a.r(ctaButtonRowDimensions.getMediumSpacing());
                            } else {
                                fVarE = androidx.compose.foundation.layout.j.a.e();
                            }
                            androidx.compose.ui.e eVar5 = eVar4;
                            x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(fVarE, b2.e.a.i(), mVarA2, 48);
                            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                            n1.i0 i0VarF = mVarA2.f();
                            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarN);
                            z2.g.a aVar = z2.g.k0;
                            function0A = aVar.a();
                            if (mVarA2.B() == null) {
                                n1.h.d();
                            }
                            mVarA2.k();
                            if (mVarA2.z()) {
                                mVarA2.T(function0A);
                            } else {
                                mVarA2.g();
                            }
                            mVarA = z4.a(mVarA2);
                            z4.b(mVarA, d0VarB, aVar.e());
                            z4.b(mVarA, i0VarF, aVar.g());
                            function2B = aVar.b();
                            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                                mVarA.G(Integer.valueOf(iHashCode));
                                mVarA.c(Integer.valueOf(iHashCode), function2B);
                            }
                            z4.b(mVarA, eVarE, aVar.f());
                            g3Var = androidx.compose.foundation.layout.g3.a;
                            bVarE = v1.v.e(-1984370002, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i0
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return CtaButtonRowKt.CtaButtonRow$lambda$4$0(ctaButtonRowUiState, ctaButtonRowStyle, function6, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                                }
                            }, mVarA2, 54);
                            if (ctaButtonRowUiState.isBuyVisible()) {
                                mVarA2.s(1721043821);
                                if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                                    i15 = R.drawable.ic_media;
                                } else {
                                    i15 = R.drawable.ic_buy_photos;
                                }
                                ctaButtonRowStyle4 = ctaButtonRowStyle2;
                                ctaButtonRowStyle5 = ctaButtonRowStyle3;
                                i12 = 1717519927;
                                i0Var = null;
                                m255CtaButtonPIknLig(g3Var, i15, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_buy_photos_icon, mVarA2, 0)), ctaButtonRowStyle, function11, DetailViewTestTags.CTA_BUTTON_BUY, null, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 << 3) & 57344), 32);
                            } else {
                                ctaButtonRowStyle4 = ctaButtonRowStyle2;
                                i12 = 1717519927;
                                i0Var = null;
                                ctaButtonRowStyle5 = ctaButtonRowStyle3;
                                mVarA2.s(1717519927);
                            }
                            mVarA2.q();
                            if (ctaButtonRowUiState.isDownloadVisible()) {
                                mVarA2.s(1721470691);
                                ctaButtonRowStyle6 = ctaButtonRowStyle;
                                Function0<Unit> function15 = function5;
                                m255CtaButtonPIknLig(g3Var, R.drawable.ic_download_icon, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_download_icon, mVarA2, 0)), ctaButtonRowStyle6, function15, DetailViewTestTags.CTA_BUTTON_DOWNLOAD, null, mVarA2, 196614 | ((i3 << 6) & 7168) | (i3 & 57344), 32);
                                function13 = function15;
                            } else {
                                ctaButtonRowStyle6 = ctaButtonRowStyle;
                                function13 = function5;
                                mVarA2.s(i12);
                            }
                            mVarA2.q();
                            photoGiftsMode = ctaButtonRowUiState.getPhotoGiftsMode();
                            photoGiftsMode2 = PhotoGiftsMode.SHUTTERFLY;
                            if (photoGiftsMode != photoGiftsMode2) {
                                mVarA2.s(-1607019049);
                                bVarE.invoke(g3Var, mVarA2, 54);
                            } else {
                                mVarA2.s(i12);
                            }
                            mVarA2.q();
                            if (ctaButtonRowUiState.isMoreVisible()) {
                                mVarA2.s(1722096302);
                                if (ctaButtonRowStyle6 == ctaButtonRowStyle4) {
                                    i13 = R.drawable.ic_info;
                                } else {
                                    i13 = R.drawable.ic_more;
                                }
                                int i17 = i13;
                                if (ctaButtonRowStyle6 == ctaButtonRowStyle5) {
                                    mVarA2.s(-1607005334);
                                    i14 = 0;
                                    long jA = e3.a.a(R.color.pp_white, mVarA2, 0);
                                    mVarA2.q();
                                    i0VarM = androidx.compose.ui.graphics.i0.m(jA);
                                } else {
                                    i14 = 0;
                                    mVarA2.s(1722478066);
                                    mVarA2.q();
                                    i0VarM = i0Var;
                                }
                                photoGiftsMode3 = photoGiftsMode2;
                                function14 = function12;
                                m255CtaButtonPIknLig(g3Var, i17, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_more_icon, mVarA2, i14)), ctaButtonRowStyle6, function14, DetailViewTestTags.CTA_BUTTON_MORE, i0VarM, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 >> 6) & 57344), 0);
                            } else {
                                function14 = function12;
                                photoGiftsMode3 = photoGiftsMode2;
                                mVarA2.s(i12);
                            }
                            mVarA2.q();
                            if (ctaButtonRowUiState.getPhotoGiftsMode() == photoGiftsMode3) {
                                mVarA2.s(-1606993993);
                                bVarE.invoke(g3Var, mVarA2, 54);
                            } else {
                                mVarA2.s(i12);
                            }
                            mVarA2.q();
                            mVarA2.i();
                            if (n1.w.P()) {
                                n1.w.X();
                            }
                            function9 = function14;
                            eVar3 = eVar5;
                            function7 = function11;
                            function8 = function13;
                        } else {
                            mVarA2.n();
                            eVar3 = eVar2;
                            function7 = function4;
                            function8 = function5;
                            function9 = function3;
                        }
                        function10 = function6;
                        w3VarC = mVarA2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j0
                                public final Object invoke(Object obj, Object obj2) {
                                    return CtaButtonRowKt.CtaButtonRow$lambda$5(ctaButtonRowUiState, ctaButtonRowStyle, eVar3, function7, function8, function10, function9, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 196608;
                    function6 = function2;
                    i10 = i2 & 64;
                    if (i10 != 0) {
                        i3 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        if (mVarA2.P(function3)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i3 |= i11;
                    }
                    if ((i3 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA2.e(z, i3 & 1)) {
                        if (i16 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i4 != 0) {
                            objN4 = mVarA2.N();
                            if (objN4 == n1.m.a.a()) {
                                objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN4);
                            }
                            function11 = (Function0) objN4;
                        } else {
                            function11 = function4;
                        }
                        if (i6 != 0) {
                            objN3 = mVarA2.N();
                            if (objN3 == n1.m.a.a()) {
                                objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN3);
                            }
                            function5 = (Function0) objN3;
                        }
                        if (i8 != 0) {
                            objN2 = mVarA2.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN2);
                            }
                            function6 = (Function0) objN2;
                        }
                        if (i10 != 0) {
                            objN = mVarA2.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.h0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN);
                            }
                            function12 = (Function0) objN;
                        } else {
                            function12 = function3;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-1625253241, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CtaButtonRow (CtaButtonRow.kt:57)");
                        }
                        ctaButtonRowDimensions = ctaButtonRowDimensions(mVarA2, 0);
                        androidx.compose.ui.e eVarA2 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.h(eVar4, 0.0f, 1, (Object) null), DetailViewTestTags.CTA_BUTTON_ROW);
                        ctaButtonRowStyle2 = CtaButtonRowStyle.STACKED;
                        if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                            mVarA2.s(-752473303);
                            eVarD = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, e3.a.a(R.color.pp_media_detail_cta_background, mVarA2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                            mVarA2.q();
                        } else {
                            mVarA2.s(-752356309);
                            mVarA2.q();
                            eVarD = androidx.compose.ui.e.a;
                        }
                        androidx.compose.ui.e eVarN2 = androidx.compose.foundation.layout.p2.n(eVarA2.then(eVarD), ctaButtonRowDimensions.getOuterPadding());
                        ctaButtonRowStyle3 = CtaButtonRowStyle.PILL;
                        if (ctaButtonRowStyle == ctaButtonRowStyle3) {
                            fVarE = androidx.compose.foundation.layout.j.a.r(ctaButtonRowDimensions.getMediumSpacing());
                        } else {
                            fVarE = androidx.compose.foundation.layout.j.a.e();
                        }
                        androidx.compose.ui.e eVar6 = eVar4;
                        x2.d0 d0VarB2 = androidx.compose.foundation.layout.c3.b(fVarE, b2.e.a.i(), mVarA2, 48);
                        iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                        n1.i0 i0VarF2 = mVarA2.f();
                        androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarN2);
                        z2.g.a aVar2 = z2.g.k0;
                        function0A = aVar2.a();
                        if (mVarA2.B() == null) {
                            n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.z()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        z4.b(mVarA, d0VarB2, aVar2.e());
                        z4.b(mVarA, i0VarF2, aVar2.g());
                        function2B = aVar2.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE2, aVar2.f());
                        g3Var = androidx.compose.foundation.layout.g3.a;
                        bVarE = v1.v.e(-1984370002, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i0
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return CtaButtonRowKt.CtaButtonRow$lambda$4$0(ctaButtonRowUiState, ctaButtonRowStyle, function6, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA2, 54);
                        if (ctaButtonRowUiState.isBuyVisible()) {
                            mVarA2.s(1721043821);
                            if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                                i15 = R.drawable.ic_media;
                            } else {
                                i15 = R.drawable.ic_buy_photos;
                            }
                            ctaButtonRowStyle4 = ctaButtonRowStyle2;
                            ctaButtonRowStyle5 = ctaButtonRowStyle3;
                            i12 = 1717519927;
                            i0Var = null;
                            m255CtaButtonPIknLig(g3Var, i15, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_buy_photos_icon, mVarA2, 0)), ctaButtonRowStyle, function11, DetailViewTestTags.CTA_BUTTON_BUY, null, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 << 3) & 57344), 32);
                        } else {
                            ctaButtonRowStyle4 = ctaButtonRowStyle2;
                            i12 = 1717519927;
                            i0Var = null;
                            ctaButtonRowStyle5 = ctaButtonRowStyle3;
                            mVarA2.s(1717519927);
                        }
                        mVarA2.q();
                        if (ctaButtonRowUiState.isDownloadVisible()) {
                            mVarA2.s(1721470691);
                            ctaButtonRowStyle6 = ctaButtonRowStyle;
                            Function0<Unit> function16 = function5;
                            m255CtaButtonPIknLig(g3Var, R.drawable.ic_download_icon, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_download_icon, mVarA2, 0)), ctaButtonRowStyle6, function16, DetailViewTestTags.CTA_BUTTON_DOWNLOAD, null, mVarA2, 196614 | ((i3 << 6) & 7168) | (i3 & 57344), 32);
                            function13 = function16;
                        } else {
                            ctaButtonRowStyle6 = ctaButtonRowStyle;
                            function13 = function5;
                            mVarA2.s(i12);
                        }
                        mVarA2.q();
                        photoGiftsMode = ctaButtonRowUiState.getPhotoGiftsMode();
                        photoGiftsMode2 = PhotoGiftsMode.SHUTTERFLY;
                        if (photoGiftsMode != photoGiftsMode2) {
                            mVarA2.s(-1607019049);
                            bVarE.invoke(g3Var, mVarA2, 54);
                        } else {
                            mVarA2.s(i12);
                        }
                        mVarA2.q();
                        if (ctaButtonRowUiState.isMoreVisible()) {
                            mVarA2.s(1722096302);
                            if (ctaButtonRowStyle6 == ctaButtonRowStyle4) {
                                i13 = R.drawable.ic_info;
                            } else {
                                i13 = R.drawable.ic_more;
                            }
                            int i18 = i13;
                            if (ctaButtonRowStyle6 == ctaButtonRowStyle5) {
                                mVarA2.s(-1607005334);
                                i14 = 0;
                                long jA2 = e3.a.a(R.color.pp_white, mVarA2, 0);
                                mVarA2.q();
                                i0VarM = androidx.compose.ui.graphics.i0.m(jA2);
                            } else {
                                i14 = 0;
                                mVarA2.s(1722478066);
                                mVarA2.q();
                                i0VarM = i0Var;
                            }
                            photoGiftsMode3 = photoGiftsMode2;
                            function14 = function12;
                            m255CtaButtonPIknLig(g3Var, i18, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_more_icon, mVarA2, i14)), ctaButtonRowStyle6, function14, DetailViewTestTags.CTA_BUTTON_MORE, i0VarM, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 >> 6) & 57344), 0);
                        } else {
                            function14 = function12;
                            photoGiftsMode3 = photoGiftsMode2;
                            mVarA2.s(i12);
                        }
                        mVarA2.q();
                        if (ctaButtonRowUiState.getPhotoGiftsMode() == photoGiftsMode3) {
                            mVarA2.s(-1606993993);
                            bVarE.invoke(g3Var, mVarA2, 54);
                        } else {
                            mVarA2.s(i12);
                        }
                        mVarA2.q();
                        mVarA2.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        function9 = function14;
                        eVar3 = eVar6;
                        function7 = function11;
                        function8 = function13;
                    } else {
                        mVarA2.n();
                        eVar3 = eVar2;
                        function7 = function4;
                        function8 = function5;
                        function9 = function3;
                    }
                    function10 = function6;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j0
                            public final Object invoke(Object obj, Object obj2) {
                                return CtaButtonRowKt.CtaButtonRow$lambda$5(ctaButtonRowUiState, ctaButtonRowStyle, eVar3, function7, function8, function10, function9, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                function5 = function1;
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        function6 = function2;
                        if (mVarA2.P(function6)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 64;
                    if (i10 != 0) {
                        i3 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        if (mVarA2.P(function3)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i3 |= i11;
                    }
                    if ((i3 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA2.e(z, i3 & 1)) {
                        if (i16 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i4 != 0) {
                            objN4 = mVarA2.N();
                            if (objN4 == n1.m.a.a()) {
                                objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN4);
                            }
                            function11 = (Function0) objN4;
                        } else {
                            function11 = function4;
                        }
                        if (i6 != 0) {
                            objN3 = mVarA2.N();
                            if (objN3 == n1.m.a.a()) {
                                objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN3);
                            }
                            function5 = (Function0) objN3;
                        }
                        if (i8 != 0) {
                            objN2 = mVarA2.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN2);
                            }
                            function6 = (Function0) objN2;
                        }
                        if (i10 != 0) {
                            objN = mVarA2.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.h0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN);
                            }
                            function12 = (Function0) objN;
                        } else {
                            function12 = function3;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-1625253241, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CtaButtonRow (CtaButtonRow.kt:57)");
                        }
                        ctaButtonRowDimensions = ctaButtonRowDimensions(mVarA2, 0);
                        androidx.compose.ui.e eVarA3 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.h(eVar4, 0.0f, 1, (Object) null), DetailViewTestTags.CTA_BUTTON_ROW);
                        ctaButtonRowStyle2 = CtaButtonRowStyle.STACKED;
                        if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                            mVarA2.s(-752473303);
                            eVarD = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, e3.a.a(R.color.pp_media_detail_cta_background, mVarA2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                            mVarA2.q();
                        } else {
                            mVarA2.s(-752356309);
                            mVarA2.q();
                            eVarD = androidx.compose.ui.e.a;
                        }
                        androidx.compose.ui.e eVarN3 = androidx.compose.foundation.layout.p2.n(eVarA3.then(eVarD), ctaButtonRowDimensions.getOuterPadding());
                        ctaButtonRowStyle3 = CtaButtonRowStyle.PILL;
                        if (ctaButtonRowStyle == ctaButtonRowStyle3) {
                            fVarE = androidx.compose.foundation.layout.j.a.r(ctaButtonRowDimensions.getMediumSpacing());
                        } else {
                            fVarE = androidx.compose.foundation.layout.j.a.e();
                        }
                        androidx.compose.ui.e eVar7 = eVar4;
                        x2.d0 d0VarB3 = androidx.compose.foundation.layout.c3.b(fVarE, b2.e.a.i(), mVarA2, 48);
                        iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                        n1.i0 i0VarF3 = mVarA2.f();
                        androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA2, eVarN3);
                        z2.g.a aVar3 = z2.g.k0;
                        function0A = aVar3.a();
                        if (mVarA2.B() == null) {
                            n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.z()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        z4.b(mVarA, d0VarB3, aVar3.e());
                        z4.b(mVarA, i0VarF3, aVar3.g());
                        function2B = aVar3.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE3, aVar3.f());
                        g3Var = androidx.compose.foundation.layout.g3.a;
                        bVarE = v1.v.e(-1984370002, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i0
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return CtaButtonRowKt.CtaButtonRow$lambda$4$0(ctaButtonRowUiState, ctaButtonRowStyle, function6, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA2, 54);
                        if (ctaButtonRowUiState.isBuyVisible()) {
                            mVarA2.s(1721043821);
                            if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                                i15 = R.drawable.ic_media;
                            } else {
                                i15 = R.drawable.ic_buy_photos;
                            }
                            ctaButtonRowStyle4 = ctaButtonRowStyle2;
                            ctaButtonRowStyle5 = ctaButtonRowStyle3;
                            i12 = 1717519927;
                            i0Var = null;
                            m255CtaButtonPIknLig(g3Var, i15, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_buy_photos_icon, mVarA2, 0)), ctaButtonRowStyle, function11, DetailViewTestTags.CTA_BUTTON_BUY, null, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 << 3) & 57344), 32);
                        } else {
                            ctaButtonRowStyle4 = ctaButtonRowStyle2;
                            i12 = 1717519927;
                            i0Var = null;
                            ctaButtonRowStyle5 = ctaButtonRowStyle3;
                            mVarA2.s(1717519927);
                        }
                        mVarA2.q();
                        if (ctaButtonRowUiState.isDownloadVisible()) {
                            mVarA2.s(1721470691);
                            ctaButtonRowStyle6 = ctaButtonRowStyle;
                            Function0<Unit> function17 = function5;
                            m255CtaButtonPIknLig(g3Var, R.drawable.ic_download_icon, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_download_icon, mVarA2, 0)), ctaButtonRowStyle6, function17, DetailViewTestTags.CTA_BUTTON_DOWNLOAD, null, mVarA2, 196614 | ((i3 << 6) & 7168) | (i3 & 57344), 32);
                            function13 = function17;
                        } else {
                            ctaButtonRowStyle6 = ctaButtonRowStyle;
                            function13 = function5;
                            mVarA2.s(i12);
                        }
                        mVarA2.q();
                        photoGiftsMode = ctaButtonRowUiState.getPhotoGiftsMode();
                        photoGiftsMode2 = PhotoGiftsMode.SHUTTERFLY;
                        if (photoGiftsMode != photoGiftsMode2) {
                            mVarA2.s(-1607019049);
                            bVarE.invoke(g3Var, mVarA2, 54);
                        } else {
                            mVarA2.s(i12);
                        }
                        mVarA2.q();
                        if (ctaButtonRowUiState.isMoreVisible()) {
                            mVarA2.s(1722096302);
                            if (ctaButtonRowStyle6 == ctaButtonRowStyle4) {
                                i13 = R.drawable.ic_info;
                            } else {
                                i13 = R.drawable.ic_more;
                            }
                            int i19 = i13;
                            if (ctaButtonRowStyle6 == ctaButtonRowStyle5) {
                                mVarA2.s(-1607005334);
                                i14 = 0;
                                long jA3 = e3.a.a(R.color.pp_white, mVarA2, 0);
                                mVarA2.q();
                                i0VarM = androidx.compose.ui.graphics.i0.m(jA3);
                            } else {
                                i14 = 0;
                                mVarA2.s(1722478066);
                                mVarA2.q();
                                i0VarM = i0Var;
                            }
                            photoGiftsMode3 = photoGiftsMode2;
                            function14 = function12;
                            m255CtaButtonPIknLig(g3Var, i19, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_more_icon, mVarA2, i14)), ctaButtonRowStyle6, function14, DetailViewTestTags.CTA_BUTTON_MORE, i0VarM, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 >> 6) & 57344), 0);
                        } else {
                            function14 = function12;
                            photoGiftsMode3 = photoGiftsMode2;
                            mVarA2.s(i12);
                        }
                        mVarA2.q();
                        if (ctaButtonRowUiState.getPhotoGiftsMode() == photoGiftsMode3) {
                            mVarA2.s(-1606993993);
                            bVarE.invoke(g3Var, mVarA2, 54);
                        } else {
                            mVarA2.s(i12);
                        }
                        mVarA2.q();
                        mVarA2.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        function9 = function14;
                        eVar3 = eVar7;
                        function7 = function11;
                        function8 = function13;
                    } else {
                        mVarA2.n();
                        eVar3 = eVar2;
                        function7 = function4;
                        function8 = function5;
                        function9 = function3;
                    }
                    function10 = function6;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j0
                            public final Object invoke(Object obj, Object obj2) {
                                return CtaButtonRowKt.CtaButtonRow$lambda$5(ctaButtonRowUiState, ctaButtonRowStyle, eVar3, function7, function8, function10, function9, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 196608;
                function6 = function2;
                i10 = i2 & 64;
                if (i10 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (mVarA2.P(function3)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
                if ((i3 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i3 & 1)) {
                    if (i16 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i4 != 0) {
                        objN4 = mVarA2.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN4);
                        }
                        function11 = (Function0) objN4;
                    } else {
                        function11 = function4;
                    }
                    if (i6 != 0) {
                        objN3 = mVarA2.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN3);
                        }
                        function5 = (Function0) objN3;
                    }
                    if (i8 != 0) {
                        objN2 = mVarA2.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        function6 = (Function0) objN2;
                    }
                    if (i10 != 0) {
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.h0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN);
                        }
                        function12 = (Function0) objN;
                    } else {
                        function12 = function3;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1625253241, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CtaButtonRow (CtaButtonRow.kt:57)");
                    }
                    ctaButtonRowDimensions = ctaButtonRowDimensions(mVarA2, 0);
                    androidx.compose.ui.e eVarA4 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.h(eVar4, 0.0f, 1, (Object) null), DetailViewTestTags.CTA_BUTTON_ROW);
                    ctaButtonRowStyle2 = CtaButtonRowStyle.STACKED;
                    if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                        mVarA2.s(-752473303);
                        eVarD = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, e3.a.a(R.color.pp_media_detail_cta_background, mVarA2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                        mVarA2.q();
                    } else {
                        mVarA2.s(-752356309);
                        mVarA2.q();
                        eVarD = androidx.compose.ui.e.a;
                    }
                    androidx.compose.ui.e eVarN4 = androidx.compose.foundation.layout.p2.n(eVarA4.then(eVarD), ctaButtonRowDimensions.getOuterPadding());
                    ctaButtonRowStyle3 = CtaButtonRowStyle.PILL;
                    if (ctaButtonRowStyle == ctaButtonRowStyle3) {
                        fVarE = androidx.compose.foundation.layout.j.a.r(ctaButtonRowDimensions.getMediumSpacing());
                    } else {
                        fVarE = androidx.compose.foundation.layout.j.a.e();
                    }
                    androidx.compose.ui.e eVar8 = eVar4;
                    x2.d0 d0VarB4 = androidx.compose.foundation.layout.c3.b(fVarE, b2.e.a.i(), mVarA2, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF4 = mVarA2.f();
                    androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVarN4);
                    z2.g.a aVar4 = z2.g.k0;
                    function0A = aVar4.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarB4, aVar4.e());
                    z4.b(mVarA, i0VarF4, aVar4.g());
                    function2B = aVar4.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE4, aVar4.f());
                    g3Var = androidx.compose.foundation.layout.g3.a;
                    bVarE = v1.v.e(-1984370002, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i0
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CtaButtonRowKt.CtaButtonRow$lambda$4$0(ctaButtonRowUiState, ctaButtonRowStyle, function6, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA2, 54);
                    if (ctaButtonRowUiState.isBuyVisible()) {
                        mVarA2.s(1721043821);
                        if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                            i15 = R.drawable.ic_media;
                        } else {
                            i15 = R.drawable.ic_buy_photos;
                        }
                        ctaButtonRowStyle4 = ctaButtonRowStyle2;
                        ctaButtonRowStyle5 = ctaButtonRowStyle3;
                        i12 = 1717519927;
                        i0Var = null;
                        m255CtaButtonPIknLig(g3Var, i15, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_buy_photos_icon, mVarA2, 0)), ctaButtonRowStyle, function11, DetailViewTestTags.CTA_BUTTON_BUY, null, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 << 3) & 57344), 32);
                    } else {
                        ctaButtonRowStyle4 = ctaButtonRowStyle2;
                        i12 = 1717519927;
                        i0Var = null;
                        ctaButtonRowStyle5 = ctaButtonRowStyle3;
                        mVarA2.s(1717519927);
                    }
                    mVarA2.q();
                    if (ctaButtonRowUiState.isDownloadVisible()) {
                        mVarA2.s(1721470691);
                        ctaButtonRowStyle6 = ctaButtonRowStyle;
                        Function0<Unit> function18 = function5;
                        m255CtaButtonPIknLig(g3Var, R.drawable.ic_download_icon, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_download_icon, mVarA2, 0)), ctaButtonRowStyle6, function18, DetailViewTestTags.CTA_BUTTON_DOWNLOAD, null, mVarA2, 196614 | ((i3 << 6) & 7168) | (i3 & 57344), 32);
                        function13 = function18;
                    } else {
                        ctaButtonRowStyle6 = ctaButtonRowStyle;
                        function13 = function5;
                        mVarA2.s(i12);
                    }
                    mVarA2.q();
                    photoGiftsMode = ctaButtonRowUiState.getPhotoGiftsMode();
                    photoGiftsMode2 = PhotoGiftsMode.SHUTTERFLY;
                    if (photoGiftsMode != photoGiftsMode2) {
                        mVarA2.s(-1607019049);
                        bVarE.invoke(g3Var, mVarA2, 54);
                    } else {
                        mVarA2.s(i12);
                    }
                    mVarA2.q();
                    if (ctaButtonRowUiState.isMoreVisible()) {
                        mVarA2.s(1722096302);
                        if (ctaButtonRowStyle6 == ctaButtonRowStyle4) {
                            i13 = R.drawable.ic_info;
                        } else {
                            i13 = R.drawable.ic_more;
                        }
                        int i110 = i13;
                        if (ctaButtonRowStyle6 == ctaButtonRowStyle5) {
                            mVarA2.s(-1607005334);
                            i14 = 0;
                            long jA4 = e3.a.a(R.color.pp_white, mVarA2, 0);
                            mVarA2.q();
                            i0VarM = androidx.compose.ui.graphics.i0.m(jA4);
                        } else {
                            i14 = 0;
                            mVarA2.s(1722478066);
                            mVarA2.q();
                            i0VarM = i0Var;
                        }
                        photoGiftsMode3 = photoGiftsMode2;
                        function14 = function12;
                        m255CtaButtonPIknLig(g3Var, i110, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_more_icon, mVarA2, i14)), ctaButtonRowStyle6, function14, DetailViewTestTags.CTA_BUTTON_MORE, i0VarM, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 >> 6) & 57344), 0);
                    } else {
                        function14 = function12;
                        photoGiftsMode3 = photoGiftsMode2;
                        mVarA2.s(i12);
                    }
                    mVarA2.q();
                    if (ctaButtonRowUiState.getPhotoGiftsMode() == photoGiftsMode3) {
                        mVarA2.s(-1606993993);
                        bVarE.invoke(g3Var, mVarA2, 54);
                    } else {
                        mVarA2.s(i12);
                    }
                    mVarA2.q();
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function9 = function14;
                    eVar3 = eVar8;
                    function7 = function11;
                    function8 = function13;
                } else {
                    mVarA2.n();
                    eVar3 = eVar2;
                    function7 = function4;
                    function8 = function5;
                    function9 = function3;
                }
                function10 = function6;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j0
                        public final Object invoke(Object obj, Object obj2) {
                            return CtaButtonRowKt.CtaButtonRow$lambda$5(ctaButtonRowUiState, ctaButtonRowStyle, eVar3, function7, function8, function10, function9, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function4 = function0;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    function5 = function1;
                    if (mVarA2.P(function5)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        function6 = function2;
                        if (mVarA2.P(function6)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 64;
                    if (i10 != 0) {
                        i3 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        if (mVarA2.P(function3)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i3 |= i11;
                    }
                    if ((i3 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA2.e(z, i3 & 1)) {
                        if (i16 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i4 != 0) {
                            objN4 = mVarA2.N();
                            if (objN4 == n1.m.a.a()) {
                                objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN4);
                            }
                            function11 = (Function0) objN4;
                        } else {
                            function11 = function4;
                        }
                        if (i6 != 0) {
                            objN3 = mVarA2.N();
                            if (objN3 == n1.m.a.a()) {
                                objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN3);
                            }
                            function5 = (Function0) objN3;
                        }
                        if (i8 != 0) {
                            objN2 = mVarA2.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN2);
                            }
                            function6 = (Function0) objN2;
                        }
                        if (i10 != 0) {
                            objN = mVarA2.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.h0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN);
                            }
                            function12 = (Function0) objN;
                        } else {
                            function12 = function3;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-1625253241, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CtaButtonRow (CtaButtonRow.kt:57)");
                        }
                        ctaButtonRowDimensions = ctaButtonRowDimensions(mVarA2, 0);
                        androidx.compose.ui.e eVarA5 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.h(eVar4, 0.0f, 1, (Object) null), DetailViewTestTags.CTA_BUTTON_ROW);
                        ctaButtonRowStyle2 = CtaButtonRowStyle.STACKED;
                        if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                            mVarA2.s(-752473303);
                            eVarD = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, e3.a.a(R.color.pp_media_detail_cta_background, mVarA2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                            mVarA2.q();
                        } else {
                            mVarA2.s(-752356309);
                            mVarA2.q();
                            eVarD = androidx.compose.ui.e.a;
                        }
                        androidx.compose.ui.e eVarN5 = androidx.compose.foundation.layout.p2.n(eVarA5.then(eVarD), ctaButtonRowDimensions.getOuterPadding());
                        ctaButtonRowStyle3 = CtaButtonRowStyle.PILL;
                        if (ctaButtonRowStyle == ctaButtonRowStyle3) {
                            fVarE = androidx.compose.foundation.layout.j.a.r(ctaButtonRowDimensions.getMediumSpacing());
                        } else {
                            fVarE = androidx.compose.foundation.layout.j.a.e();
                        }
                        androidx.compose.ui.e eVar9 = eVar4;
                        x2.d0 d0VarB5 = androidx.compose.foundation.layout.c3.b(fVarE, b2.e.a.i(), mVarA2, 48);
                        iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                        n1.i0 i0VarF5 = mVarA2.f();
                        androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA2, eVarN5);
                        z2.g.a aVar5 = z2.g.k0;
                        function0A = aVar5.a();
                        if (mVarA2.B() == null) {
                            n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.z()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        z4.b(mVarA, d0VarB5, aVar5.e());
                        z4.b(mVarA, i0VarF5, aVar5.g());
                        function2B = aVar5.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE5, aVar5.f());
                        g3Var = androidx.compose.foundation.layout.g3.a;
                        bVarE = v1.v.e(-1984370002, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i0
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return CtaButtonRowKt.CtaButtonRow$lambda$4$0(ctaButtonRowUiState, ctaButtonRowStyle, function6, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA2, 54);
                        if (ctaButtonRowUiState.isBuyVisible()) {
                            mVarA2.s(1721043821);
                            if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                                i15 = R.drawable.ic_media;
                            } else {
                                i15 = R.drawable.ic_buy_photos;
                            }
                            ctaButtonRowStyle4 = ctaButtonRowStyle2;
                            ctaButtonRowStyle5 = ctaButtonRowStyle3;
                            i12 = 1717519927;
                            i0Var = null;
                            m255CtaButtonPIknLig(g3Var, i15, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_buy_photos_icon, mVarA2, 0)), ctaButtonRowStyle, function11, DetailViewTestTags.CTA_BUTTON_BUY, null, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 << 3) & 57344), 32);
                        } else {
                            ctaButtonRowStyle4 = ctaButtonRowStyle2;
                            i12 = 1717519927;
                            i0Var = null;
                            ctaButtonRowStyle5 = ctaButtonRowStyle3;
                            mVarA2.s(1717519927);
                        }
                        mVarA2.q();
                        if (ctaButtonRowUiState.isDownloadVisible()) {
                            mVarA2.s(1721470691);
                            ctaButtonRowStyle6 = ctaButtonRowStyle;
                            Function0<Unit> function19 = function5;
                            m255CtaButtonPIknLig(g3Var, R.drawable.ic_download_icon, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_download_icon, mVarA2, 0)), ctaButtonRowStyle6, function19, DetailViewTestTags.CTA_BUTTON_DOWNLOAD, null, mVarA2, 196614 | ((i3 << 6) & 7168) | (i3 & 57344), 32);
                            function13 = function19;
                        } else {
                            ctaButtonRowStyle6 = ctaButtonRowStyle;
                            function13 = function5;
                            mVarA2.s(i12);
                        }
                        mVarA2.q();
                        photoGiftsMode = ctaButtonRowUiState.getPhotoGiftsMode();
                        photoGiftsMode2 = PhotoGiftsMode.SHUTTERFLY;
                        if (photoGiftsMode != photoGiftsMode2) {
                            mVarA2.s(-1607019049);
                            bVarE.invoke(g3Var, mVarA2, 54);
                        } else {
                            mVarA2.s(i12);
                        }
                        mVarA2.q();
                        if (ctaButtonRowUiState.isMoreVisible()) {
                            mVarA2.s(1722096302);
                            if (ctaButtonRowStyle6 == ctaButtonRowStyle4) {
                                i13 = R.drawable.ic_info;
                            } else {
                                i13 = R.drawable.ic_more;
                            }
                            int i111 = i13;
                            if (ctaButtonRowStyle6 == ctaButtonRowStyle5) {
                                mVarA2.s(-1607005334);
                                i14 = 0;
                                long jA5 = e3.a.a(R.color.pp_white, mVarA2, 0);
                                mVarA2.q();
                                i0VarM = androidx.compose.ui.graphics.i0.m(jA5);
                            } else {
                                i14 = 0;
                                mVarA2.s(1722478066);
                                mVarA2.q();
                                i0VarM = i0Var;
                            }
                            photoGiftsMode3 = photoGiftsMode2;
                            function14 = function12;
                            m255CtaButtonPIknLig(g3Var, i111, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_more_icon, mVarA2, i14)), ctaButtonRowStyle6, function14, DetailViewTestTags.CTA_BUTTON_MORE, i0VarM, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 >> 6) & 57344), 0);
                        } else {
                            function14 = function12;
                            photoGiftsMode3 = photoGiftsMode2;
                            mVarA2.s(i12);
                        }
                        mVarA2.q();
                        if (ctaButtonRowUiState.getPhotoGiftsMode() == photoGiftsMode3) {
                            mVarA2.s(-1606993993);
                            bVarE.invoke(g3Var, mVarA2, 54);
                        } else {
                            mVarA2.s(i12);
                        }
                        mVarA2.q();
                        mVarA2.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        function9 = function14;
                        eVar3 = eVar9;
                        function7 = function11;
                        function8 = function13;
                    } else {
                        mVarA2.n();
                        eVar3 = eVar2;
                        function7 = function4;
                        function8 = function5;
                        function9 = function3;
                    }
                    function10 = function6;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j0
                            public final Object invoke(Object obj, Object obj2) {
                                return CtaButtonRowKt.CtaButtonRow$lambda$5(ctaButtonRowUiState, ctaButtonRowStyle, eVar3, function7, function8, function10, function9, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 196608;
                function6 = function2;
                i10 = i2 & 64;
                if (i10 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (mVarA2.P(function3)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
                if ((i3 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i3 & 1)) {
                    if (i16 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i4 != 0) {
                        objN4 = mVarA2.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN4);
                        }
                        function11 = (Function0) objN4;
                    } else {
                        function11 = function4;
                    }
                    if (i6 != 0) {
                        objN3 = mVarA2.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN3);
                        }
                        function5 = (Function0) objN3;
                    }
                    if (i8 != 0) {
                        objN2 = mVarA2.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        function6 = (Function0) objN2;
                    }
                    if (i10 != 0) {
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.h0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN);
                        }
                        function12 = (Function0) objN;
                    } else {
                        function12 = function3;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1625253241, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CtaButtonRow (CtaButtonRow.kt:57)");
                    }
                    ctaButtonRowDimensions = ctaButtonRowDimensions(mVarA2, 0);
                    androidx.compose.ui.e eVarA6 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.h(eVar4, 0.0f, 1, (Object) null), DetailViewTestTags.CTA_BUTTON_ROW);
                    ctaButtonRowStyle2 = CtaButtonRowStyle.STACKED;
                    if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                        mVarA2.s(-752473303);
                        eVarD = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, e3.a.a(R.color.pp_media_detail_cta_background, mVarA2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                        mVarA2.q();
                    } else {
                        mVarA2.s(-752356309);
                        mVarA2.q();
                        eVarD = androidx.compose.ui.e.a;
                    }
                    androidx.compose.ui.e eVarN6 = androidx.compose.foundation.layout.p2.n(eVarA6.then(eVarD), ctaButtonRowDimensions.getOuterPadding());
                    ctaButtonRowStyle3 = CtaButtonRowStyle.PILL;
                    if (ctaButtonRowStyle == ctaButtonRowStyle3) {
                        fVarE = androidx.compose.foundation.layout.j.a.r(ctaButtonRowDimensions.getMediumSpacing());
                    } else {
                        fVarE = androidx.compose.foundation.layout.j.a.e();
                    }
                    androidx.compose.ui.e eVar10 = eVar4;
                    x2.d0 d0VarB6 = androidx.compose.foundation.layout.c3.b(fVarE, b2.e.a.i(), mVarA2, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF6 = mVarA2.f();
                    androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA2, eVarN6);
                    z2.g.a aVar6 = z2.g.k0;
                    function0A = aVar6.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarB6, aVar6.e());
                    z4.b(mVarA, i0VarF6, aVar6.g());
                    function2B = aVar6.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE6, aVar6.f());
                    g3Var = androidx.compose.foundation.layout.g3.a;
                    bVarE = v1.v.e(-1984370002, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i0
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CtaButtonRowKt.CtaButtonRow$lambda$4$0(ctaButtonRowUiState, ctaButtonRowStyle, function6, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA2, 54);
                    if (ctaButtonRowUiState.isBuyVisible()) {
                        mVarA2.s(1721043821);
                        if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                            i15 = R.drawable.ic_media;
                        } else {
                            i15 = R.drawable.ic_buy_photos;
                        }
                        ctaButtonRowStyle4 = ctaButtonRowStyle2;
                        ctaButtonRowStyle5 = ctaButtonRowStyle3;
                        i12 = 1717519927;
                        i0Var = null;
                        m255CtaButtonPIknLig(g3Var, i15, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_buy_photos_icon, mVarA2, 0)), ctaButtonRowStyle, function11, DetailViewTestTags.CTA_BUTTON_BUY, null, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 << 3) & 57344), 32);
                    } else {
                        ctaButtonRowStyle4 = ctaButtonRowStyle2;
                        i12 = 1717519927;
                        i0Var = null;
                        ctaButtonRowStyle5 = ctaButtonRowStyle3;
                        mVarA2.s(1717519927);
                    }
                    mVarA2.q();
                    if (ctaButtonRowUiState.isDownloadVisible()) {
                        mVarA2.s(1721470691);
                        ctaButtonRowStyle6 = ctaButtonRowStyle;
                        Function0<Unit> function110 = function5;
                        m255CtaButtonPIknLig(g3Var, R.drawable.ic_download_icon, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_download_icon, mVarA2, 0)), ctaButtonRowStyle6, function110, DetailViewTestTags.CTA_BUTTON_DOWNLOAD, null, mVarA2, 196614 | ((i3 << 6) & 7168) | (i3 & 57344), 32);
                        function13 = function110;
                    } else {
                        ctaButtonRowStyle6 = ctaButtonRowStyle;
                        function13 = function5;
                        mVarA2.s(i12);
                    }
                    mVarA2.q();
                    photoGiftsMode = ctaButtonRowUiState.getPhotoGiftsMode();
                    photoGiftsMode2 = PhotoGiftsMode.SHUTTERFLY;
                    if (photoGiftsMode != photoGiftsMode2) {
                        mVarA2.s(-1607019049);
                        bVarE.invoke(g3Var, mVarA2, 54);
                    } else {
                        mVarA2.s(i12);
                    }
                    mVarA2.q();
                    if (ctaButtonRowUiState.isMoreVisible()) {
                        mVarA2.s(1722096302);
                        if (ctaButtonRowStyle6 == ctaButtonRowStyle4) {
                            i13 = R.drawable.ic_info;
                        } else {
                            i13 = R.drawable.ic_more;
                        }
                        int i112 = i13;
                        if (ctaButtonRowStyle6 == ctaButtonRowStyle5) {
                            mVarA2.s(-1607005334);
                            i14 = 0;
                            long jA6 = e3.a.a(R.color.pp_white, mVarA2, 0);
                            mVarA2.q();
                            i0VarM = androidx.compose.ui.graphics.i0.m(jA6);
                        } else {
                            i14 = 0;
                            mVarA2.s(1722478066);
                            mVarA2.q();
                            i0VarM = i0Var;
                        }
                        photoGiftsMode3 = photoGiftsMode2;
                        function14 = function12;
                        m255CtaButtonPIknLig(g3Var, i112, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_more_icon, mVarA2, i14)), ctaButtonRowStyle6, function14, DetailViewTestTags.CTA_BUTTON_MORE, i0VarM, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 >> 6) & 57344), 0);
                    } else {
                        function14 = function12;
                        photoGiftsMode3 = photoGiftsMode2;
                        mVarA2.s(i12);
                    }
                    mVarA2.q();
                    if (ctaButtonRowUiState.getPhotoGiftsMode() == photoGiftsMode3) {
                        mVarA2.s(-1606993993);
                        bVarE.invoke(g3Var, mVarA2, 54);
                    } else {
                        mVarA2.s(i12);
                    }
                    mVarA2.q();
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function9 = function14;
                    eVar3 = eVar10;
                    function7 = function11;
                    function8 = function13;
                } else {
                    mVarA2.n();
                    eVar3 = eVar2;
                    function7 = function4;
                    function8 = function5;
                    function9 = function3;
                }
                function10 = function6;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j0
                        public final Object invoke(Object obj, Object obj2) {
                            return CtaButtonRowKt.CtaButtonRow$lambda$5(ctaButtonRowUiState, ctaButtonRowStyle, eVar3, function7, function8, function10, function9, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function5 = function1;
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    function6 = function2;
                    if (mVarA2.P(function6)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 64;
                if (i10 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (mVarA2.P(function3)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
                if ((i3 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i3 & 1)) {
                    if (i16 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i4 != 0) {
                        objN4 = mVarA2.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN4);
                        }
                        function11 = (Function0) objN4;
                    } else {
                        function11 = function4;
                    }
                    if (i6 != 0) {
                        objN3 = mVarA2.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN3);
                        }
                        function5 = (Function0) objN3;
                    }
                    if (i8 != 0) {
                        objN2 = mVarA2.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        function6 = (Function0) objN2;
                    }
                    if (i10 != 0) {
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.h0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN);
                        }
                        function12 = (Function0) objN;
                    } else {
                        function12 = function3;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1625253241, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CtaButtonRow (CtaButtonRow.kt:57)");
                    }
                    ctaButtonRowDimensions = ctaButtonRowDimensions(mVarA2, 0);
                    androidx.compose.ui.e eVarA7 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.h(eVar4, 0.0f, 1, (Object) null), DetailViewTestTags.CTA_BUTTON_ROW);
                    ctaButtonRowStyle2 = CtaButtonRowStyle.STACKED;
                    if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                        mVarA2.s(-752473303);
                        eVarD = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, e3.a.a(R.color.pp_media_detail_cta_background, mVarA2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                        mVarA2.q();
                    } else {
                        mVarA2.s(-752356309);
                        mVarA2.q();
                        eVarD = androidx.compose.ui.e.a;
                    }
                    androidx.compose.ui.e eVarN7 = androidx.compose.foundation.layout.p2.n(eVarA7.then(eVarD), ctaButtonRowDimensions.getOuterPadding());
                    ctaButtonRowStyle3 = CtaButtonRowStyle.PILL;
                    if (ctaButtonRowStyle == ctaButtonRowStyle3) {
                        fVarE = androidx.compose.foundation.layout.j.a.r(ctaButtonRowDimensions.getMediumSpacing());
                    } else {
                        fVarE = androidx.compose.foundation.layout.j.a.e();
                    }
                    androidx.compose.ui.e eVar11 = eVar4;
                    x2.d0 d0VarB7 = androidx.compose.foundation.layout.c3.b(fVarE, b2.e.a.i(), mVarA2, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF7 = mVarA2.f();
                    androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA2, eVarN7);
                    z2.g.a aVar7 = z2.g.k0;
                    function0A = aVar7.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarB7, aVar7.e());
                    z4.b(mVarA, i0VarF7, aVar7.g());
                    function2B = aVar7.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE7, aVar7.f());
                    g3Var = androidx.compose.foundation.layout.g3.a;
                    bVarE = v1.v.e(-1984370002, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i0
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CtaButtonRowKt.CtaButtonRow$lambda$4$0(ctaButtonRowUiState, ctaButtonRowStyle, function6, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA2, 54);
                    if (ctaButtonRowUiState.isBuyVisible()) {
                        mVarA2.s(1721043821);
                        if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                            i15 = R.drawable.ic_media;
                        } else {
                            i15 = R.drawable.ic_buy_photos;
                        }
                        ctaButtonRowStyle4 = ctaButtonRowStyle2;
                        ctaButtonRowStyle5 = ctaButtonRowStyle3;
                        i12 = 1717519927;
                        i0Var = null;
                        m255CtaButtonPIknLig(g3Var, i15, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_buy_photos_icon, mVarA2, 0)), ctaButtonRowStyle, function11, DetailViewTestTags.CTA_BUTTON_BUY, null, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 << 3) & 57344), 32);
                    } else {
                        ctaButtonRowStyle4 = ctaButtonRowStyle2;
                        i12 = 1717519927;
                        i0Var = null;
                        ctaButtonRowStyle5 = ctaButtonRowStyle3;
                        mVarA2.s(1717519927);
                    }
                    mVarA2.q();
                    if (ctaButtonRowUiState.isDownloadVisible()) {
                        mVarA2.s(1721470691);
                        ctaButtonRowStyle6 = ctaButtonRowStyle;
                        Function0<Unit> function111 = function5;
                        m255CtaButtonPIknLig(g3Var, R.drawable.ic_download_icon, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_download_icon, mVarA2, 0)), ctaButtonRowStyle6, function111, DetailViewTestTags.CTA_BUTTON_DOWNLOAD, null, mVarA2, 196614 | ((i3 << 6) & 7168) | (i3 & 57344), 32);
                        function13 = function111;
                    } else {
                        ctaButtonRowStyle6 = ctaButtonRowStyle;
                        function13 = function5;
                        mVarA2.s(i12);
                    }
                    mVarA2.q();
                    photoGiftsMode = ctaButtonRowUiState.getPhotoGiftsMode();
                    photoGiftsMode2 = PhotoGiftsMode.SHUTTERFLY;
                    if (photoGiftsMode != photoGiftsMode2) {
                        mVarA2.s(-1607019049);
                        bVarE.invoke(g3Var, mVarA2, 54);
                    } else {
                        mVarA2.s(i12);
                    }
                    mVarA2.q();
                    if (ctaButtonRowUiState.isMoreVisible()) {
                        mVarA2.s(1722096302);
                        if (ctaButtonRowStyle6 == ctaButtonRowStyle4) {
                            i13 = R.drawable.ic_info;
                        } else {
                            i13 = R.drawable.ic_more;
                        }
                        int i113 = i13;
                        if (ctaButtonRowStyle6 == ctaButtonRowStyle5) {
                            mVarA2.s(-1607005334);
                            i14 = 0;
                            long jA7 = e3.a.a(R.color.pp_white, mVarA2, 0);
                            mVarA2.q();
                            i0VarM = androidx.compose.ui.graphics.i0.m(jA7);
                        } else {
                            i14 = 0;
                            mVarA2.s(1722478066);
                            mVarA2.q();
                            i0VarM = i0Var;
                        }
                        photoGiftsMode3 = photoGiftsMode2;
                        function14 = function12;
                        m255CtaButtonPIknLig(g3Var, i113, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_more_icon, mVarA2, i14)), ctaButtonRowStyle6, function14, DetailViewTestTags.CTA_BUTTON_MORE, i0VarM, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 >> 6) & 57344), 0);
                    } else {
                        function14 = function12;
                        photoGiftsMode3 = photoGiftsMode2;
                        mVarA2.s(i12);
                    }
                    mVarA2.q();
                    if (ctaButtonRowUiState.getPhotoGiftsMode() == photoGiftsMode3) {
                        mVarA2.s(-1606993993);
                        bVarE.invoke(g3Var, mVarA2, 54);
                    } else {
                        mVarA2.s(i12);
                    }
                    mVarA2.q();
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function9 = function14;
                    eVar3 = eVar11;
                    function7 = function11;
                    function8 = function13;
                } else {
                    mVarA2.n();
                    eVar3 = eVar2;
                    function7 = function4;
                    function8 = function5;
                    function9 = function3;
                }
                function10 = function6;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j0
                        public final Object invoke(Object obj, Object obj2) {
                            return CtaButtonRowKt.CtaButtonRow$lambda$5(ctaButtonRowUiState, ctaButtonRowStyle, eVar3, function7, function8, function10, function9, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 196608;
            function6 = function2;
            i10 = i2 & 64;
            if (i10 != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (mVarA2.P(function3)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i3 |= i11;
            }
            if ((i3 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i16 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i4 != 0) {
                    objN4 = mVarA2.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN4);
                    }
                    function11 = (Function0) objN4;
                } else {
                    function11 = function4;
                }
                if (i6 != 0) {
                    objN3 = mVarA2.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN3);
                    }
                    function5 = (Function0) objN3;
                }
                if (i8 != 0) {
                    objN2 = mVarA2.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    function6 = (Function0) objN2;
                }
                if (i10 != 0) {
                    objN = mVarA2.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.h0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN);
                    }
                    function12 = (Function0) objN;
                } else {
                    function12 = function3;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1625253241, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CtaButtonRow (CtaButtonRow.kt:57)");
                }
                ctaButtonRowDimensions = ctaButtonRowDimensions(mVarA2, 0);
                androidx.compose.ui.e eVarA8 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.h(eVar4, 0.0f, 1, (Object) null), DetailViewTestTags.CTA_BUTTON_ROW);
                ctaButtonRowStyle2 = CtaButtonRowStyle.STACKED;
                if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                    mVarA2.s(-752473303);
                    eVarD = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, e3.a.a(R.color.pp_media_detail_cta_background, mVarA2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                    mVarA2.q();
                } else {
                    mVarA2.s(-752356309);
                    mVarA2.q();
                    eVarD = androidx.compose.ui.e.a;
                }
                androidx.compose.ui.e eVarN8 = androidx.compose.foundation.layout.p2.n(eVarA8.then(eVarD), ctaButtonRowDimensions.getOuterPadding());
                ctaButtonRowStyle3 = CtaButtonRowStyle.PILL;
                if (ctaButtonRowStyle == ctaButtonRowStyle3) {
                    fVarE = androidx.compose.foundation.layout.j.a.r(ctaButtonRowDimensions.getMediumSpacing());
                } else {
                    fVarE = androidx.compose.foundation.layout.j.a.e();
                }
                androidx.compose.ui.e eVar12 = eVar4;
                x2.d0 d0VarB8 = androidx.compose.foundation.layout.c3.b(fVarE, b2.e.a.i(), mVarA2, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF8 = mVarA2.f();
                androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA2, eVarN8);
                z2.g.a aVar8 = z2.g.k0;
                function0A = aVar8.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarB8, aVar8.e());
                z4.b(mVarA, i0VarF8, aVar8.g());
                function2B = aVar8.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE8, aVar8.f());
                g3Var = androidx.compose.foundation.layout.g3.a;
                bVarE = v1.v.e(-1984370002, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CtaButtonRowKt.CtaButtonRow$lambda$4$0(ctaButtonRowUiState, ctaButtonRowStyle, function6, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA2, 54);
                if (ctaButtonRowUiState.isBuyVisible()) {
                    mVarA2.s(1721043821);
                    if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                        i15 = R.drawable.ic_media;
                    } else {
                        i15 = R.drawable.ic_buy_photos;
                    }
                    ctaButtonRowStyle4 = ctaButtonRowStyle2;
                    ctaButtonRowStyle5 = ctaButtonRowStyle3;
                    i12 = 1717519927;
                    i0Var = null;
                    m255CtaButtonPIknLig(g3Var, i15, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_buy_photos_icon, mVarA2, 0)), ctaButtonRowStyle, function11, DetailViewTestTags.CTA_BUTTON_BUY, null, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 << 3) & 57344), 32);
                } else {
                    ctaButtonRowStyle4 = ctaButtonRowStyle2;
                    i12 = 1717519927;
                    i0Var = null;
                    ctaButtonRowStyle5 = ctaButtonRowStyle3;
                    mVarA2.s(1717519927);
                }
                mVarA2.q();
                if (ctaButtonRowUiState.isDownloadVisible()) {
                    mVarA2.s(1721470691);
                    ctaButtonRowStyle6 = ctaButtonRowStyle;
                    Function0<Unit> function112 = function5;
                    m255CtaButtonPIknLig(g3Var, R.drawable.ic_download_icon, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_download_icon, mVarA2, 0)), ctaButtonRowStyle6, function112, DetailViewTestTags.CTA_BUTTON_DOWNLOAD, null, mVarA2, 196614 | ((i3 << 6) & 7168) | (i3 & 57344), 32);
                    function13 = function112;
                } else {
                    ctaButtonRowStyle6 = ctaButtonRowStyle;
                    function13 = function5;
                    mVarA2.s(i12);
                }
                mVarA2.q();
                photoGiftsMode = ctaButtonRowUiState.getPhotoGiftsMode();
                photoGiftsMode2 = PhotoGiftsMode.SHUTTERFLY;
                if (photoGiftsMode != photoGiftsMode2) {
                    mVarA2.s(-1607019049);
                    bVarE.invoke(g3Var, mVarA2, 54);
                } else {
                    mVarA2.s(i12);
                }
                mVarA2.q();
                if (ctaButtonRowUiState.isMoreVisible()) {
                    mVarA2.s(1722096302);
                    if (ctaButtonRowStyle6 == ctaButtonRowStyle4) {
                        i13 = R.drawable.ic_info;
                    } else {
                        i13 = R.drawable.ic_more;
                    }
                    int i114 = i13;
                    if (ctaButtonRowStyle6 == ctaButtonRowStyle5) {
                        mVarA2.s(-1607005334);
                        i14 = 0;
                        long jA8 = e3.a.a(R.color.pp_white, mVarA2, 0);
                        mVarA2.q();
                        i0VarM = androidx.compose.ui.graphics.i0.m(jA8);
                    } else {
                        i14 = 0;
                        mVarA2.s(1722478066);
                        mVarA2.q();
                        i0VarM = i0Var;
                    }
                    photoGiftsMode3 = photoGiftsMode2;
                    function14 = function12;
                    m255CtaButtonPIknLig(g3Var, i114, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_more_icon, mVarA2, i14)), ctaButtonRowStyle6, function14, DetailViewTestTags.CTA_BUTTON_MORE, i0VarM, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 >> 6) & 57344), 0);
                } else {
                    function14 = function12;
                    photoGiftsMode3 = photoGiftsMode2;
                    mVarA2.s(i12);
                }
                mVarA2.q();
                if (ctaButtonRowUiState.getPhotoGiftsMode() == photoGiftsMode3) {
                    mVarA2.s(-1606993993);
                    bVarE.invoke(g3Var, mVarA2, 54);
                } else {
                    mVarA2.s(i12);
                }
                mVarA2.q();
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function9 = function14;
                eVar3 = eVar12;
                function7 = function11;
                function8 = function13;
            } else {
                mVarA2.n();
                eVar3 = eVar2;
                function7 = function4;
                function8 = function5;
                function9 = function3;
            }
            function10 = function6;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j0
                    public final Object invoke(Object obj, Object obj2) {
                        return CtaButtonRowKt.CtaButtonRow$lambda$5(ctaButtonRowUiState, ctaButtonRowStyle, eVar3, function7, function8, function10, function9, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        eVar2 = eVar;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                function4 = function0;
                if (mVarA2.P(function4)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    function5 = function1;
                    if (mVarA2.P(function5)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        function6 = function2;
                        if (mVarA2.P(function6)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 64;
                    if (i10 != 0) {
                        i3 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        if (mVarA2.P(function3)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i3 |= i11;
                    }
                    if ((i3 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA2.e(z, i3 & 1)) {
                        if (i16 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i4 != 0) {
                            objN4 = mVarA2.N();
                            if (objN4 == n1.m.a.a()) {
                                objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN4);
                            }
                            function11 = (Function0) objN4;
                        } else {
                            function11 = function4;
                        }
                        if (i6 != 0) {
                            objN3 = mVarA2.N();
                            if (objN3 == n1.m.a.a()) {
                                objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN3);
                            }
                            function5 = (Function0) objN3;
                        }
                        if (i8 != 0) {
                            objN2 = mVarA2.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN2);
                            }
                            function6 = (Function0) objN2;
                        }
                        if (i10 != 0) {
                            objN = mVarA2.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.h0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN);
                            }
                            function12 = (Function0) objN;
                        } else {
                            function12 = function3;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-1625253241, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CtaButtonRow (CtaButtonRow.kt:57)");
                        }
                        ctaButtonRowDimensions = ctaButtonRowDimensions(mVarA2, 0);
                        androidx.compose.ui.e eVarA9 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.h(eVar4, 0.0f, 1, (Object) null), DetailViewTestTags.CTA_BUTTON_ROW);
                        ctaButtonRowStyle2 = CtaButtonRowStyle.STACKED;
                        if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                            mVarA2.s(-752473303);
                            eVarD = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, e3.a.a(R.color.pp_media_detail_cta_background, mVarA2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                            mVarA2.q();
                        } else {
                            mVarA2.s(-752356309);
                            mVarA2.q();
                            eVarD = androidx.compose.ui.e.a;
                        }
                        androidx.compose.ui.e eVarN9 = androidx.compose.foundation.layout.p2.n(eVarA9.then(eVarD), ctaButtonRowDimensions.getOuterPadding());
                        ctaButtonRowStyle3 = CtaButtonRowStyle.PILL;
                        if (ctaButtonRowStyle == ctaButtonRowStyle3) {
                            fVarE = androidx.compose.foundation.layout.j.a.r(ctaButtonRowDimensions.getMediumSpacing());
                        } else {
                            fVarE = androidx.compose.foundation.layout.j.a.e();
                        }
                        androidx.compose.ui.e eVar13 = eVar4;
                        x2.d0 d0VarB9 = androidx.compose.foundation.layout.c3.b(fVarE, b2.e.a.i(), mVarA2, 48);
                        iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                        n1.i0 i0VarF9 = mVarA2.f();
                        androidx.compose.ui.e eVarE9 = androidx.compose.ui.c.e(mVarA2, eVarN9);
                        z2.g.a aVar9 = z2.g.k0;
                        function0A = aVar9.a();
                        if (mVarA2.B() == null) {
                            n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.z()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        z4.b(mVarA, d0VarB9, aVar9.e());
                        z4.b(mVarA, i0VarF9, aVar9.g());
                        function2B = aVar9.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE9, aVar9.f());
                        g3Var = androidx.compose.foundation.layout.g3.a;
                        bVarE = v1.v.e(-1984370002, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i0
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return CtaButtonRowKt.CtaButtonRow$lambda$4$0(ctaButtonRowUiState, ctaButtonRowStyle, function6, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA2, 54);
                        if (ctaButtonRowUiState.isBuyVisible()) {
                            mVarA2.s(1721043821);
                            if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                                i15 = R.drawable.ic_media;
                            } else {
                                i15 = R.drawable.ic_buy_photos;
                            }
                            ctaButtonRowStyle4 = ctaButtonRowStyle2;
                            ctaButtonRowStyle5 = ctaButtonRowStyle3;
                            i12 = 1717519927;
                            i0Var = null;
                            m255CtaButtonPIknLig(g3Var, i15, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_buy_photos_icon, mVarA2, 0)), ctaButtonRowStyle, function11, DetailViewTestTags.CTA_BUTTON_BUY, null, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 << 3) & 57344), 32);
                        } else {
                            ctaButtonRowStyle4 = ctaButtonRowStyle2;
                            i12 = 1717519927;
                            i0Var = null;
                            ctaButtonRowStyle5 = ctaButtonRowStyle3;
                            mVarA2.s(1717519927);
                        }
                        mVarA2.q();
                        if (ctaButtonRowUiState.isDownloadVisible()) {
                            mVarA2.s(1721470691);
                            ctaButtonRowStyle6 = ctaButtonRowStyle;
                            Function0<Unit> function113 = function5;
                            m255CtaButtonPIknLig(g3Var, R.drawable.ic_download_icon, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_download_icon, mVarA2, 0)), ctaButtonRowStyle6, function113, DetailViewTestTags.CTA_BUTTON_DOWNLOAD, null, mVarA2, 196614 | ((i3 << 6) & 7168) | (i3 & 57344), 32);
                            function13 = function113;
                        } else {
                            ctaButtonRowStyle6 = ctaButtonRowStyle;
                            function13 = function5;
                            mVarA2.s(i12);
                        }
                        mVarA2.q();
                        photoGiftsMode = ctaButtonRowUiState.getPhotoGiftsMode();
                        photoGiftsMode2 = PhotoGiftsMode.SHUTTERFLY;
                        if (photoGiftsMode != photoGiftsMode2) {
                            mVarA2.s(-1607019049);
                            bVarE.invoke(g3Var, mVarA2, 54);
                        } else {
                            mVarA2.s(i12);
                        }
                        mVarA2.q();
                        if (ctaButtonRowUiState.isMoreVisible()) {
                            mVarA2.s(1722096302);
                            if (ctaButtonRowStyle6 == ctaButtonRowStyle4) {
                                i13 = R.drawable.ic_info;
                            } else {
                                i13 = R.drawable.ic_more;
                            }
                            int i115 = i13;
                            if (ctaButtonRowStyle6 == ctaButtonRowStyle5) {
                                mVarA2.s(-1607005334);
                                i14 = 0;
                                long jA9 = e3.a.a(R.color.pp_white, mVarA2, 0);
                                mVarA2.q();
                                i0VarM = androidx.compose.ui.graphics.i0.m(jA9);
                            } else {
                                i14 = 0;
                                mVarA2.s(1722478066);
                                mVarA2.q();
                                i0VarM = i0Var;
                            }
                            photoGiftsMode3 = photoGiftsMode2;
                            function14 = function12;
                            m255CtaButtonPIknLig(g3Var, i115, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_more_icon, mVarA2, i14)), ctaButtonRowStyle6, function14, DetailViewTestTags.CTA_BUTTON_MORE, i0VarM, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 >> 6) & 57344), 0);
                        } else {
                            function14 = function12;
                            photoGiftsMode3 = photoGiftsMode2;
                            mVarA2.s(i12);
                        }
                        mVarA2.q();
                        if (ctaButtonRowUiState.getPhotoGiftsMode() == photoGiftsMode3) {
                            mVarA2.s(-1606993993);
                            bVarE.invoke(g3Var, mVarA2, 54);
                        } else {
                            mVarA2.s(i12);
                        }
                        mVarA2.q();
                        mVarA2.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        function9 = function14;
                        eVar3 = eVar13;
                        function7 = function11;
                        function8 = function13;
                    } else {
                        mVarA2.n();
                        eVar3 = eVar2;
                        function7 = function4;
                        function8 = function5;
                        function9 = function3;
                    }
                    function10 = function6;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j0
                            public final Object invoke(Object obj, Object obj2) {
                                return CtaButtonRowKt.CtaButtonRow$lambda$5(ctaButtonRowUiState, ctaButtonRowStyle, eVar3, function7, function8, function10, function9, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 196608;
                function6 = function2;
                i10 = i2 & 64;
                if (i10 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (mVarA2.P(function3)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
                if ((i3 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i3 & 1)) {
                    if (i16 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i4 != 0) {
                        objN4 = mVarA2.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN4);
                        }
                        function11 = (Function0) objN4;
                    } else {
                        function11 = function4;
                    }
                    if (i6 != 0) {
                        objN3 = mVarA2.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN3);
                        }
                        function5 = (Function0) objN3;
                    }
                    if (i8 != 0) {
                        objN2 = mVarA2.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        function6 = (Function0) objN2;
                    }
                    if (i10 != 0) {
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.h0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN);
                        }
                        function12 = (Function0) objN;
                    } else {
                        function12 = function3;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1625253241, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CtaButtonRow (CtaButtonRow.kt:57)");
                    }
                    ctaButtonRowDimensions = ctaButtonRowDimensions(mVarA2, 0);
                    androidx.compose.ui.e eVarA10 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.h(eVar4, 0.0f, 1, (Object) null), DetailViewTestTags.CTA_BUTTON_ROW);
                    ctaButtonRowStyle2 = CtaButtonRowStyle.STACKED;
                    if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                        mVarA2.s(-752473303);
                        eVarD = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, e3.a.a(R.color.pp_media_detail_cta_background, mVarA2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                        mVarA2.q();
                    } else {
                        mVarA2.s(-752356309);
                        mVarA2.q();
                        eVarD = androidx.compose.ui.e.a;
                    }
                    androidx.compose.ui.e eVarN10 = androidx.compose.foundation.layout.p2.n(eVarA10.then(eVarD), ctaButtonRowDimensions.getOuterPadding());
                    ctaButtonRowStyle3 = CtaButtonRowStyle.PILL;
                    if (ctaButtonRowStyle == ctaButtonRowStyle3) {
                        fVarE = androidx.compose.foundation.layout.j.a.r(ctaButtonRowDimensions.getMediumSpacing());
                    } else {
                        fVarE = androidx.compose.foundation.layout.j.a.e();
                    }
                    androidx.compose.ui.e eVar14 = eVar4;
                    x2.d0 d0VarB10 = androidx.compose.foundation.layout.c3.b(fVarE, b2.e.a.i(), mVarA2, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF10 = mVarA2.f();
                    androidx.compose.ui.e eVarE10 = androidx.compose.ui.c.e(mVarA2, eVarN10);
                    z2.g.a aVar10 = z2.g.k0;
                    function0A = aVar10.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarB10, aVar10.e());
                    z4.b(mVarA, i0VarF10, aVar10.g());
                    function2B = aVar10.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE10, aVar10.f());
                    g3Var = androidx.compose.foundation.layout.g3.a;
                    bVarE = v1.v.e(-1984370002, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i0
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CtaButtonRowKt.CtaButtonRow$lambda$4$0(ctaButtonRowUiState, ctaButtonRowStyle, function6, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA2, 54);
                    if (ctaButtonRowUiState.isBuyVisible()) {
                        mVarA2.s(1721043821);
                        if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                            i15 = R.drawable.ic_media;
                        } else {
                            i15 = R.drawable.ic_buy_photos;
                        }
                        ctaButtonRowStyle4 = ctaButtonRowStyle2;
                        ctaButtonRowStyle5 = ctaButtonRowStyle3;
                        i12 = 1717519927;
                        i0Var = null;
                        m255CtaButtonPIknLig(g3Var, i15, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_buy_photos_icon, mVarA2, 0)), ctaButtonRowStyle, function11, DetailViewTestTags.CTA_BUTTON_BUY, null, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 << 3) & 57344), 32);
                    } else {
                        ctaButtonRowStyle4 = ctaButtonRowStyle2;
                        i12 = 1717519927;
                        i0Var = null;
                        ctaButtonRowStyle5 = ctaButtonRowStyle3;
                        mVarA2.s(1717519927);
                    }
                    mVarA2.q();
                    if (ctaButtonRowUiState.isDownloadVisible()) {
                        mVarA2.s(1721470691);
                        ctaButtonRowStyle6 = ctaButtonRowStyle;
                        Function0<Unit> function114 = function5;
                        m255CtaButtonPIknLig(g3Var, R.drawable.ic_download_icon, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_download_icon, mVarA2, 0)), ctaButtonRowStyle6, function114, DetailViewTestTags.CTA_BUTTON_DOWNLOAD, null, mVarA2, 196614 | ((i3 << 6) & 7168) | (i3 & 57344), 32);
                        function13 = function114;
                    } else {
                        ctaButtonRowStyle6 = ctaButtonRowStyle;
                        function13 = function5;
                        mVarA2.s(i12);
                    }
                    mVarA2.q();
                    photoGiftsMode = ctaButtonRowUiState.getPhotoGiftsMode();
                    photoGiftsMode2 = PhotoGiftsMode.SHUTTERFLY;
                    if (photoGiftsMode != photoGiftsMode2) {
                        mVarA2.s(-1607019049);
                        bVarE.invoke(g3Var, mVarA2, 54);
                    } else {
                        mVarA2.s(i12);
                    }
                    mVarA2.q();
                    if (ctaButtonRowUiState.isMoreVisible()) {
                        mVarA2.s(1722096302);
                        if (ctaButtonRowStyle6 == ctaButtonRowStyle4) {
                            i13 = R.drawable.ic_info;
                        } else {
                            i13 = R.drawable.ic_more;
                        }
                        int i116 = i13;
                        if (ctaButtonRowStyle6 == ctaButtonRowStyle5) {
                            mVarA2.s(-1607005334);
                            i14 = 0;
                            long jA10 = e3.a.a(R.color.pp_white, mVarA2, 0);
                            mVarA2.q();
                            i0VarM = androidx.compose.ui.graphics.i0.m(jA10);
                        } else {
                            i14 = 0;
                            mVarA2.s(1722478066);
                            mVarA2.q();
                            i0VarM = i0Var;
                        }
                        photoGiftsMode3 = photoGiftsMode2;
                        function14 = function12;
                        m255CtaButtonPIknLig(g3Var, i116, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_more_icon, mVarA2, i14)), ctaButtonRowStyle6, function14, DetailViewTestTags.CTA_BUTTON_MORE, i0VarM, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 >> 6) & 57344), 0);
                    } else {
                        function14 = function12;
                        photoGiftsMode3 = photoGiftsMode2;
                        mVarA2.s(i12);
                    }
                    mVarA2.q();
                    if (ctaButtonRowUiState.getPhotoGiftsMode() == photoGiftsMode3) {
                        mVarA2.s(-1606993993);
                        bVarE.invoke(g3Var, mVarA2, 54);
                    } else {
                        mVarA2.s(i12);
                    }
                    mVarA2.q();
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function9 = function14;
                    eVar3 = eVar14;
                    function7 = function11;
                    function8 = function13;
                } else {
                    mVarA2.n();
                    eVar3 = eVar2;
                    function7 = function4;
                    function8 = function5;
                    function9 = function3;
                }
                function10 = function6;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j0
                        public final Object invoke(Object obj, Object obj2) {
                            return CtaButtonRowKt.CtaButtonRow$lambda$5(ctaButtonRowUiState, ctaButtonRowStyle, eVar3, function7, function8, function10, function9, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function5 = function1;
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    function6 = function2;
                    if (mVarA2.P(function6)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 64;
                if (i10 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (mVarA2.P(function3)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
                if ((i3 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i3 & 1)) {
                    if (i16 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i4 != 0) {
                        objN4 = mVarA2.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN4);
                        }
                        function11 = (Function0) objN4;
                    } else {
                        function11 = function4;
                    }
                    if (i6 != 0) {
                        objN3 = mVarA2.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN3);
                        }
                        function5 = (Function0) objN3;
                    }
                    if (i8 != 0) {
                        objN2 = mVarA2.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        function6 = (Function0) objN2;
                    }
                    if (i10 != 0) {
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.h0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN);
                        }
                        function12 = (Function0) objN;
                    } else {
                        function12 = function3;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1625253241, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CtaButtonRow (CtaButtonRow.kt:57)");
                    }
                    ctaButtonRowDimensions = ctaButtonRowDimensions(mVarA2, 0);
                    androidx.compose.ui.e eVarA11 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.h(eVar4, 0.0f, 1, (Object) null), DetailViewTestTags.CTA_BUTTON_ROW);
                    ctaButtonRowStyle2 = CtaButtonRowStyle.STACKED;
                    if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                        mVarA2.s(-752473303);
                        eVarD = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, e3.a.a(R.color.pp_media_detail_cta_background, mVarA2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                        mVarA2.q();
                    } else {
                        mVarA2.s(-752356309);
                        mVarA2.q();
                        eVarD = androidx.compose.ui.e.a;
                    }
                    androidx.compose.ui.e eVarN11 = androidx.compose.foundation.layout.p2.n(eVarA11.then(eVarD), ctaButtonRowDimensions.getOuterPadding());
                    ctaButtonRowStyle3 = CtaButtonRowStyle.PILL;
                    if (ctaButtonRowStyle == ctaButtonRowStyle3) {
                        fVarE = androidx.compose.foundation.layout.j.a.r(ctaButtonRowDimensions.getMediumSpacing());
                    } else {
                        fVarE = androidx.compose.foundation.layout.j.a.e();
                    }
                    androidx.compose.ui.e eVar15 = eVar4;
                    x2.d0 d0VarB11 = androidx.compose.foundation.layout.c3.b(fVarE, b2.e.a.i(), mVarA2, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF11 = mVarA2.f();
                    androidx.compose.ui.e eVarE11 = androidx.compose.ui.c.e(mVarA2, eVarN11);
                    z2.g.a aVar11 = z2.g.k0;
                    function0A = aVar11.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarB11, aVar11.e());
                    z4.b(mVarA, i0VarF11, aVar11.g());
                    function2B = aVar11.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE11, aVar11.f());
                    g3Var = androidx.compose.foundation.layout.g3.a;
                    bVarE = v1.v.e(-1984370002, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i0
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CtaButtonRowKt.CtaButtonRow$lambda$4$0(ctaButtonRowUiState, ctaButtonRowStyle, function6, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA2, 54);
                    if (ctaButtonRowUiState.isBuyVisible()) {
                        mVarA2.s(1721043821);
                        if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                            i15 = R.drawable.ic_media;
                        } else {
                            i15 = R.drawable.ic_buy_photos;
                        }
                        ctaButtonRowStyle4 = ctaButtonRowStyle2;
                        ctaButtonRowStyle5 = ctaButtonRowStyle3;
                        i12 = 1717519927;
                        i0Var = null;
                        m255CtaButtonPIknLig(g3Var, i15, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_buy_photos_icon, mVarA2, 0)), ctaButtonRowStyle, function11, DetailViewTestTags.CTA_BUTTON_BUY, null, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 << 3) & 57344), 32);
                    } else {
                        ctaButtonRowStyle4 = ctaButtonRowStyle2;
                        i12 = 1717519927;
                        i0Var = null;
                        ctaButtonRowStyle5 = ctaButtonRowStyle3;
                        mVarA2.s(1717519927);
                    }
                    mVarA2.q();
                    if (ctaButtonRowUiState.isDownloadVisible()) {
                        mVarA2.s(1721470691);
                        ctaButtonRowStyle6 = ctaButtonRowStyle;
                        Function0<Unit> function115 = function5;
                        m255CtaButtonPIknLig(g3Var, R.drawable.ic_download_icon, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_download_icon, mVarA2, 0)), ctaButtonRowStyle6, function115, DetailViewTestTags.CTA_BUTTON_DOWNLOAD, null, mVarA2, 196614 | ((i3 << 6) & 7168) | (i3 & 57344), 32);
                        function13 = function115;
                    } else {
                        ctaButtonRowStyle6 = ctaButtonRowStyle;
                        function13 = function5;
                        mVarA2.s(i12);
                    }
                    mVarA2.q();
                    photoGiftsMode = ctaButtonRowUiState.getPhotoGiftsMode();
                    photoGiftsMode2 = PhotoGiftsMode.SHUTTERFLY;
                    if (photoGiftsMode != photoGiftsMode2) {
                        mVarA2.s(-1607019049);
                        bVarE.invoke(g3Var, mVarA2, 54);
                    } else {
                        mVarA2.s(i12);
                    }
                    mVarA2.q();
                    if (ctaButtonRowUiState.isMoreVisible()) {
                        mVarA2.s(1722096302);
                        if (ctaButtonRowStyle6 == ctaButtonRowStyle4) {
                            i13 = R.drawable.ic_info;
                        } else {
                            i13 = R.drawable.ic_more;
                        }
                        int i117 = i13;
                        if (ctaButtonRowStyle6 == ctaButtonRowStyle5) {
                            mVarA2.s(-1607005334);
                            i14 = 0;
                            long jA11 = e3.a.a(R.color.pp_white, mVarA2, 0);
                            mVarA2.q();
                            i0VarM = androidx.compose.ui.graphics.i0.m(jA11);
                        } else {
                            i14 = 0;
                            mVarA2.s(1722478066);
                            mVarA2.q();
                            i0VarM = i0Var;
                        }
                        photoGiftsMode3 = photoGiftsMode2;
                        function14 = function12;
                        m255CtaButtonPIknLig(g3Var, i117, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_more_icon, mVarA2, i14)), ctaButtonRowStyle6, function14, DetailViewTestTags.CTA_BUTTON_MORE, i0VarM, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 >> 6) & 57344), 0);
                    } else {
                        function14 = function12;
                        photoGiftsMode3 = photoGiftsMode2;
                        mVarA2.s(i12);
                    }
                    mVarA2.q();
                    if (ctaButtonRowUiState.getPhotoGiftsMode() == photoGiftsMode3) {
                        mVarA2.s(-1606993993);
                        bVarE.invoke(g3Var, mVarA2, 54);
                    } else {
                        mVarA2.s(i12);
                    }
                    mVarA2.q();
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function9 = function14;
                    eVar3 = eVar15;
                    function7 = function11;
                    function8 = function13;
                } else {
                    mVarA2.n();
                    eVar3 = eVar2;
                    function7 = function4;
                    function8 = function5;
                    function9 = function3;
                }
                function10 = function6;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j0
                        public final Object invoke(Object obj, Object obj2) {
                            return CtaButtonRowKt.CtaButtonRow$lambda$5(ctaButtonRowUiState, ctaButtonRowStyle, eVar3, function7, function8, function10, function9, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 196608;
            function6 = function2;
            i10 = i2 & 64;
            if (i10 != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (mVarA2.P(function3)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i3 |= i11;
            }
            if ((i3 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i16 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i4 != 0) {
                    objN4 = mVarA2.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN4);
                    }
                    function11 = (Function0) objN4;
                } else {
                    function11 = function4;
                }
                if (i6 != 0) {
                    objN3 = mVarA2.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN3);
                    }
                    function5 = (Function0) objN3;
                }
                if (i8 != 0) {
                    objN2 = mVarA2.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    function6 = (Function0) objN2;
                }
                if (i10 != 0) {
                    objN = mVarA2.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.h0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN);
                    }
                    function12 = (Function0) objN;
                } else {
                    function12 = function3;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1625253241, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CtaButtonRow (CtaButtonRow.kt:57)");
                }
                ctaButtonRowDimensions = ctaButtonRowDimensions(mVarA2, 0);
                androidx.compose.ui.e eVarA12 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.h(eVar4, 0.0f, 1, (Object) null), DetailViewTestTags.CTA_BUTTON_ROW);
                ctaButtonRowStyle2 = CtaButtonRowStyle.STACKED;
                if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                    mVarA2.s(-752473303);
                    eVarD = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, e3.a.a(R.color.pp_media_detail_cta_background, mVarA2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                    mVarA2.q();
                } else {
                    mVarA2.s(-752356309);
                    mVarA2.q();
                    eVarD = androidx.compose.ui.e.a;
                }
                androidx.compose.ui.e eVarN12 = androidx.compose.foundation.layout.p2.n(eVarA12.then(eVarD), ctaButtonRowDimensions.getOuterPadding());
                ctaButtonRowStyle3 = CtaButtonRowStyle.PILL;
                if (ctaButtonRowStyle == ctaButtonRowStyle3) {
                    fVarE = androidx.compose.foundation.layout.j.a.r(ctaButtonRowDimensions.getMediumSpacing());
                } else {
                    fVarE = androidx.compose.foundation.layout.j.a.e();
                }
                androidx.compose.ui.e eVar16 = eVar4;
                x2.d0 d0VarB12 = androidx.compose.foundation.layout.c3.b(fVarE, b2.e.a.i(), mVarA2, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF12 = mVarA2.f();
                androidx.compose.ui.e eVarE12 = androidx.compose.ui.c.e(mVarA2, eVarN12);
                z2.g.a aVar12 = z2.g.k0;
                function0A = aVar12.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarB12, aVar12.e());
                z4.b(mVarA, i0VarF12, aVar12.g());
                function2B = aVar12.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE12, aVar12.f());
                g3Var = androidx.compose.foundation.layout.g3.a;
                bVarE = v1.v.e(-1984370002, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CtaButtonRowKt.CtaButtonRow$lambda$4$0(ctaButtonRowUiState, ctaButtonRowStyle, function6, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA2, 54);
                if (ctaButtonRowUiState.isBuyVisible()) {
                    mVarA2.s(1721043821);
                    if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                        i15 = R.drawable.ic_media;
                    } else {
                        i15 = R.drawable.ic_buy_photos;
                    }
                    ctaButtonRowStyle4 = ctaButtonRowStyle2;
                    ctaButtonRowStyle5 = ctaButtonRowStyle3;
                    i12 = 1717519927;
                    i0Var = null;
                    m255CtaButtonPIknLig(g3Var, i15, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_buy_photos_icon, mVarA2, 0)), ctaButtonRowStyle, function11, DetailViewTestTags.CTA_BUTTON_BUY, null, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 << 3) & 57344), 32);
                } else {
                    ctaButtonRowStyle4 = ctaButtonRowStyle2;
                    i12 = 1717519927;
                    i0Var = null;
                    ctaButtonRowStyle5 = ctaButtonRowStyle3;
                    mVarA2.s(1717519927);
                }
                mVarA2.q();
                if (ctaButtonRowUiState.isDownloadVisible()) {
                    mVarA2.s(1721470691);
                    ctaButtonRowStyle6 = ctaButtonRowStyle;
                    Function0<Unit> function116 = function5;
                    m255CtaButtonPIknLig(g3Var, R.drawable.ic_download_icon, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_download_icon, mVarA2, 0)), ctaButtonRowStyle6, function116, DetailViewTestTags.CTA_BUTTON_DOWNLOAD, null, mVarA2, 196614 | ((i3 << 6) & 7168) | (i3 & 57344), 32);
                    function13 = function116;
                } else {
                    ctaButtonRowStyle6 = ctaButtonRowStyle;
                    function13 = function5;
                    mVarA2.s(i12);
                }
                mVarA2.q();
                photoGiftsMode = ctaButtonRowUiState.getPhotoGiftsMode();
                photoGiftsMode2 = PhotoGiftsMode.SHUTTERFLY;
                if (photoGiftsMode != photoGiftsMode2) {
                    mVarA2.s(-1607019049);
                    bVarE.invoke(g3Var, mVarA2, 54);
                } else {
                    mVarA2.s(i12);
                }
                mVarA2.q();
                if (ctaButtonRowUiState.isMoreVisible()) {
                    mVarA2.s(1722096302);
                    if (ctaButtonRowStyle6 == ctaButtonRowStyle4) {
                        i13 = R.drawable.ic_info;
                    } else {
                        i13 = R.drawable.ic_more;
                    }
                    int i118 = i13;
                    if (ctaButtonRowStyle6 == ctaButtonRowStyle5) {
                        mVarA2.s(-1607005334);
                        i14 = 0;
                        long jA12 = e3.a.a(R.color.pp_white, mVarA2, 0);
                        mVarA2.q();
                        i0VarM = androidx.compose.ui.graphics.i0.m(jA12);
                    } else {
                        i14 = 0;
                        mVarA2.s(1722478066);
                        mVarA2.q();
                        i0VarM = i0Var;
                    }
                    photoGiftsMode3 = photoGiftsMode2;
                    function14 = function12;
                    m255CtaButtonPIknLig(g3Var, i118, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_more_icon, mVarA2, i14)), ctaButtonRowStyle6, function14, DetailViewTestTags.CTA_BUTTON_MORE, i0VarM, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 >> 6) & 57344), 0);
                } else {
                    function14 = function12;
                    photoGiftsMode3 = photoGiftsMode2;
                    mVarA2.s(i12);
                }
                mVarA2.q();
                if (ctaButtonRowUiState.getPhotoGiftsMode() == photoGiftsMode3) {
                    mVarA2.s(-1606993993);
                    bVarE.invoke(g3Var, mVarA2, 54);
                } else {
                    mVarA2.s(i12);
                }
                mVarA2.q();
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function9 = function14;
                eVar3 = eVar16;
                function7 = function11;
                function8 = function13;
            } else {
                mVarA2.n();
                eVar3 = eVar2;
                function7 = function4;
                function8 = function5;
                function9 = function3;
            }
            function10 = function6;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j0
                    public final Object invoke(Object obj, Object obj2) {
                        return CtaButtonRowKt.CtaButtonRow$lambda$5(ctaButtonRowUiState, ctaButtonRowStyle, eVar3, function7, function8, function10, function9, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function4 = function0;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                function5 = function1;
                if (mVarA2.P(function5)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    function6 = function2;
                    if (mVarA2.P(function6)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 64;
                if (i10 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (mVarA2.P(function3)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
                if ((i3 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i3 & 1)) {
                    if (i16 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i4 != 0) {
                        objN4 = mVarA2.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN4);
                        }
                        function11 = (Function0) objN4;
                    } else {
                        function11 = function4;
                    }
                    if (i6 != 0) {
                        objN3 = mVarA2.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN3);
                        }
                        function5 = (Function0) objN3;
                    }
                    if (i8 != 0) {
                        objN2 = mVarA2.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        function6 = (Function0) objN2;
                    }
                    if (i10 != 0) {
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.h0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN);
                        }
                        function12 = (Function0) objN;
                    } else {
                        function12 = function3;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1625253241, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CtaButtonRow (CtaButtonRow.kt:57)");
                    }
                    ctaButtonRowDimensions = ctaButtonRowDimensions(mVarA2, 0);
                    androidx.compose.ui.e eVarA13 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.h(eVar4, 0.0f, 1, (Object) null), DetailViewTestTags.CTA_BUTTON_ROW);
                    ctaButtonRowStyle2 = CtaButtonRowStyle.STACKED;
                    if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                        mVarA2.s(-752473303);
                        eVarD = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, e3.a.a(R.color.pp_media_detail_cta_background, mVarA2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                        mVarA2.q();
                    } else {
                        mVarA2.s(-752356309);
                        mVarA2.q();
                        eVarD = androidx.compose.ui.e.a;
                    }
                    androidx.compose.ui.e eVarN13 = androidx.compose.foundation.layout.p2.n(eVarA13.then(eVarD), ctaButtonRowDimensions.getOuterPadding());
                    ctaButtonRowStyle3 = CtaButtonRowStyle.PILL;
                    if (ctaButtonRowStyle == ctaButtonRowStyle3) {
                        fVarE = androidx.compose.foundation.layout.j.a.r(ctaButtonRowDimensions.getMediumSpacing());
                    } else {
                        fVarE = androidx.compose.foundation.layout.j.a.e();
                    }
                    androidx.compose.ui.e eVar17 = eVar4;
                    x2.d0 d0VarB13 = androidx.compose.foundation.layout.c3.b(fVarE, b2.e.a.i(), mVarA2, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF13 = mVarA2.f();
                    androidx.compose.ui.e eVarE13 = androidx.compose.ui.c.e(mVarA2, eVarN13);
                    z2.g.a aVar13 = z2.g.k0;
                    function0A = aVar13.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarB13, aVar13.e());
                    z4.b(mVarA, i0VarF13, aVar13.g());
                    function2B = aVar13.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE13, aVar13.f());
                    g3Var = androidx.compose.foundation.layout.g3.a;
                    bVarE = v1.v.e(-1984370002, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i0
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CtaButtonRowKt.CtaButtonRow$lambda$4$0(ctaButtonRowUiState, ctaButtonRowStyle, function6, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA2, 54);
                    if (ctaButtonRowUiState.isBuyVisible()) {
                        mVarA2.s(1721043821);
                        if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                            i15 = R.drawable.ic_media;
                        } else {
                            i15 = R.drawable.ic_buy_photos;
                        }
                        ctaButtonRowStyle4 = ctaButtonRowStyle2;
                        ctaButtonRowStyle5 = ctaButtonRowStyle3;
                        i12 = 1717519927;
                        i0Var = null;
                        m255CtaButtonPIknLig(g3Var, i15, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_buy_photos_icon, mVarA2, 0)), ctaButtonRowStyle, function11, DetailViewTestTags.CTA_BUTTON_BUY, null, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 << 3) & 57344), 32);
                    } else {
                        ctaButtonRowStyle4 = ctaButtonRowStyle2;
                        i12 = 1717519927;
                        i0Var = null;
                        ctaButtonRowStyle5 = ctaButtonRowStyle3;
                        mVarA2.s(1717519927);
                    }
                    mVarA2.q();
                    if (ctaButtonRowUiState.isDownloadVisible()) {
                        mVarA2.s(1721470691);
                        ctaButtonRowStyle6 = ctaButtonRowStyle;
                        Function0<Unit> function117 = function5;
                        m255CtaButtonPIknLig(g3Var, R.drawable.ic_download_icon, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_download_icon, mVarA2, 0)), ctaButtonRowStyle6, function117, DetailViewTestTags.CTA_BUTTON_DOWNLOAD, null, mVarA2, 196614 | ((i3 << 6) & 7168) | (i3 & 57344), 32);
                        function13 = function117;
                    } else {
                        ctaButtonRowStyle6 = ctaButtonRowStyle;
                        function13 = function5;
                        mVarA2.s(i12);
                    }
                    mVarA2.q();
                    photoGiftsMode = ctaButtonRowUiState.getPhotoGiftsMode();
                    photoGiftsMode2 = PhotoGiftsMode.SHUTTERFLY;
                    if (photoGiftsMode != photoGiftsMode2) {
                        mVarA2.s(-1607019049);
                        bVarE.invoke(g3Var, mVarA2, 54);
                    } else {
                        mVarA2.s(i12);
                    }
                    mVarA2.q();
                    if (ctaButtonRowUiState.isMoreVisible()) {
                        mVarA2.s(1722096302);
                        if (ctaButtonRowStyle6 == ctaButtonRowStyle4) {
                            i13 = R.drawable.ic_info;
                        } else {
                            i13 = R.drawable.ic_more;
                        }
                        int i119 = i13;
                        if (ctaButtonRowStyle6 == ctaButtonRowStyle5) {
                            mVarA2.s(-1607005334);
                            i14 = 0;
                            long jA13 = e3.a.a(R.color.pp_white, mVarA2, 0);
                            mVarA2.q();
                            i0VarM = androidx.compose.ui.graphics.i0.m(jA13);
                        } else {
                            i14 = 0;
                            mVarA2.s(1722478066);
                            mVarA2.q();
                            i0VarM = i0Var;
                        }
                        photoGiftsMode3 = photoGiftsMode2;
                        function14 = function12;
                        m255CtaButtonPIknLig(g3Var, i119, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_more_icon, mVarA2, i14)), ctaButtonRowStyle6, function14, DetailViewTestTags.CTA_BUTTON_MORE, i0VarM, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 >> 6) & 57344), 0);
                    } else {
                        function14 = function12;
                        photoGiftsMode3 = photoGiftsMode2;
                        mVarA2.s(i12);
                    }
                    mVarA2.q();
                    if (ctaButtonRowUiState.getPhotoGiftsMode() == photoGiftsMode3) {
                        mVarA2.s(-1606993993);
                        bVarE.invoke(g3Var, mVarA2, 54);
                    } else {
                        mVarA2.s(i12);
                    }
                    mVarA2.q();
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function9 = function14;
                    eVar3 = eVar17;
                    function7 = function11;
                    function8 = function13;
                } else {
                    mVarA2.n();
                    eVar3 = eVar2;
                    function7 = function4;
                    function8 = function5;
                    function9 = function3;
                }
                function10 = function6;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j0
                        public final Object invoke(Object obj, Object obj2) {
                            return CtaButtonRowKt.CtaButtonRow$lambda$5(ctaButtonRowUiState, ctaButtonRowStyle, eVar3, function7, function8, function10, function9, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 196608;
            function6 = function2;
            i10 = i2 & 64;
            if (i10 != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (mVarA2.P(function3)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i3 |= i11;
            }
            if ((i3 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i16 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i4 != 0) {
                    objN4 = mVarA2.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN4);
                    }
                    function11 = (Function0) objN4;
                } else {
                    function11 = function4;
                }
                if (i6 != 0) {
                    objN3 = mVarA2.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN3);
                    }
                    function5 = (Function0) objN3;
                }
                if (i8 != 0) {
                    objN2 = mVarA2.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    function6 = (Function0) objN2;
                }
                if (i10 != 0) {
                    objN = mVarA2.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.h0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN);
                    }
                    function12 = (Function0) objN;
                } else {
                    function12 = function3;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1625253241, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CtaButtonRow (CtaButtonRow.kt:57)");
                }
                ctaButtonRowDimensions = ctaButtonRowDimensions(mVarA2, 0);
                androidx.compose.ui.e eVarA14 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.h(eVar4, 0.0f, 1, (Object) null), DetailViewTestTags.CTA_BUTTON_ROW);
                ctaButtonRowStyle2 = CtaButtonRowStyle.STACKED;
                if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                    mVarA2.s(-752473303);
                    eVarD = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, e3.a.a(R.color.pp_media_detail_cta_background, mVarA2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                    mVarA2.q();
                } else {
                    mVarA2.s(-752356309);
                    mVarA2.q();
                    eVarD = androidx.compose.ui.e.a;
                }
                androidx.compose.ui.e eVarN14 = androidx.compose.foundation.layout.p2.n(eVarA14.then(eVarD), ctaButtonRowDimensions.getOuterPadding());
                ctaButtonRowStyle3 = CtaButtonRowStyle.PILL;
                if (ctaButtonRowStyle == ctaButtonRowStyle3) {
                    fVarE = androidx.compose.foundation.layout.j.a.r(ctaButtonRowDimensions.getMediumSpacing());
                } else {
                    fVarE = androidx.compose.foundation.layout.j.a.e();
                }
                androidx.compose.ui.e eVar18 = eVar4;
                x2.d0 d0VarB14 = androidx.compose.foundation.layout.c3.b(fVarE, b2.e.a.i(), mVarA2, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF14 = mVarA2.f();
                androidx.compose.ui.e eVarE14 = androidx.compose.ui.c.e(mVarA2, eVarN14);
                z2.g.a aVar14 = z2.g.k0;
                function0A = aVar14.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarB14, aVar14.e());
                z4.b(mVarA, i0VarF14, aVar14.g());
                function2B = aVar14.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE14, aVar14.f());
                g3Var = androidx.compose.foundation.layout.g3.a;
                bVarE = v1.v.e(-1984370002, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CtaButtonRowKt.CtaButtonRow$lambda$4$0(ctaButtonRowUiState, ctaButtonRowStyle, function6, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA2, 54);
                if (ctaButtonRowUiState.isBuyVisible()) {
                    mVarA2.s(1721043821);
                    if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                        i15 = R.drawable.ic_media;
                    } else {
                        i15 = R.drawable.ic_buy_photos;
                    }
                    ctaButtonRowStyle4 = ctaButtonRowStyle2;
                    ctaButtonRowStyle5 = ctaButtonRowStyle3;
                    i12 = 1717519927;
                    i0Var = null;
                    m255CtaButtonPIknLig(g3Var, i15, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_buy_photos_icon, mVarA2, 0)), ctaButtonRowStyle, function11, DetailViewTestTags.CTA_BUTTON_BUY, null, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 << 3) & 57344), 32);
                } else {
                    ctaButtonRowStyle4 = ctaButtonRowStyle2;
                    i12 = 1717519927;
                    i0Var = null;
                    ctaButtonRowStyle5 = ctaButtonRowStyle3;
                    mVarA2.s(1717519927);
                }
                mVarA2.q();
                if (ctaButtonRowUiState.isDownloadVisible()) {
                    mVarA2.s(1721470691);
                    ctaButtonRowStyle6 = ctaButtonRowStyle;
                    Function0<Unit> function118 = function5;
                    m255CtaButtonPIknLig(g3Var, R.drawable.ic_download_icon, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_download_icon, mVarA2, 0)), ctaButtonRowStyle6, function118, DetailViewTestTags.CTA_BUTTON_DOWNLOAD, null, mVarA2, 196614 | ((i3 << 6) & 7168) | (i3 & 57344), 32);
                    function13 = function118;
                } else {
                    ctaButtonRowStyle6 = ctaButtonRowStyle;
                    function13 = function5;
                    mVarA2.s(i12);
                }
                mVarA2.q();
                photoGiftsMode = ctaButtonRowUiState.getPhotoGiftsMode();
                photoGiftsMode2 = PhotoGiftsMode.SHUTTERFLY;
                if (photoGiftsMode != photoGiftsMode2) {
                    mVarA2.s(-1607019049);
                    bVarE.invoke(g3Var, mVarA2, 54);
                } else {
                    mVarA2.s(i12);
                }
                mVarA2.q();
                if (ctaButtonRowUiState.isMoreVisible()) {
                    mVarA2.s(1722096302);
                    if (ctaButtonRowStyle6 == ctaButtonRowStyle4) {
                        i13 = R.drawable.ic_info;
                    } else {
                        i13 = R.drawable.ic_more;
                    }
                    int i1110 = i13;
                    if (ctaButtonRowStyle6 == ctaButtonRowStyle5) {
                        mVarA2.s(-1607005334);
                        i14 = 0;
                        long jA14 = e3.a.a(R.color.pp_white, mVarA2, 0);
                        mVarA2.q();
                        i0VarM = androidx.compose.ui.graphics.i0.m(jA14);
                    } else {
                        i14 = 0;
                        mVarA2.s(1722478066);
                        mVarA2.q();
                        i0VarM = i0Var;
                    }
                    photoGiftsMode3 = photoGiftsMode2;
                    function14 = function12;
                    m255CtaButtonPIknLig(g3Var, i1110, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_more_icon, mVarA2, i14)), ctaButtonRowStyle6, function14, DetailViewTestTags.CTA_BUTTON_MORE, i0VarM, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 >> 6) & 57344), 0);
                } else {
                    function14 = function12;
                    photoGiftsMode3 = photoGiftsMode2;
                    mVarA2.s(i12);
                }
                mVarA2.q();
                if (ctaButtonRowUiState.getPhotoGiftsMode() == photoGiftsMode3) {
                    mVarA2.s(-1606993993);
                    bVarE.invoke(g3Var, mVarA2, 54);
                } else {
                    mVarA2.s(i12);
                }
                mVarA2.q();
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function9 = function14;
                eVar3 = eVar18;
                function7 = function11;
                function8 = function13;
            } else {
                mVarA2.n();
                eVar3 = eVar2;
                function7 = function4;
                function8 = function5;
                function9 = function3;
            }
            function10 = function6;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j0
                    public final Object invoke(Object obj, Object obj2) {
                        return CtaButtonRowKt.CtaButtonRow$lambda$5(ctaButtonRowUiState, ctaButtonRowStyle, eVar3, function7, function8, function10, function9, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        function5 = function1;
        i8 = i2 & 32;
        if (i8 != 0) {
            if ((196608 & i) == 0) {
                function6 = function2;
                if (mVarA2.P(function6)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i3 |= i9;
            }
            i10 = i2 & 64;
            if (i10 != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (mVarA2.P(function3)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i3 |= i11;
            }
            if ((i3 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i16 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i4 != 0) {
                    objN4 = mVarA2.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN4);
                    }
                    function11 = (Function0) objN4;
                } else {
                    function11 = function4;
                }
                if (i6 != 0) {
                    objN3 = mVarA2.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN3);
                    }
                    function5 = (Function0) objN3;
                }
                if (i8 != 0) {
                    objN2 = mVarA2.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    function6 = (Function0) objN2;
                }
                if (i10 != 0) {
                    objN = mVarA2.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.h0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN);
                    }
                    function12 = (Function0) objN;
                } else {
                    function12 = function3;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1625253241, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CtaButtonRow (CtaButtonRow.kt:57)");
                }
                ctaButtonRowDimensions = ctaButtonRowDimensions(mVarA2, 0);
                androidx.compose.ui.e eVarA15 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.h(eVar4, 0.0f, 1, (Object) null), DetailViewTestTags.CTA_BUTTON_ROW);
                ctaButtonRowStyle2 = CtaButtonRowStyle.STACKED;
                if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                    mVarA2.s(-752473303);
                    eVarD = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, e3.a.a(R.color.pp_media_detail_cta_background, mVarA2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                    mVarA2.q();
                } else {
                    mVarA2.s(-752356309);
                    mVarA2.q();
                    eVarD = androidx.compose.ui.e.a;
                }
                androidx.compose.ui.e eVarN15 = androidx.compose.foundation.layout.p2.n(eVarA15.then(eVarD), ctaButtonRowDimensions.getOuterPadding());
                ctaButtonRowStyle3 = CtaButtonRowStyle.PILL;
                if (ctaButtonRowStyle == ctaButtonRowStyle3) {
                    fVarE = androidx.compose.foundation.layout.j.a.r(ctaButtonRowDimensions.getMediumSpacing());
                } else {
                    fVarE = androidx.compose.foundation.layout.j.a.e();
                }
                androidx.compose.ui.e eVar19 = eVar4;
                x2.d0 d0VarB15 = androidx.compose.foundation.layout.c3.b(fVarE, b2.e.a.i(), mVarA2, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF15 = mVarA2.f();
                androidx.compose.ui.e eVarE15 = androidx.compose.ui.c.e(mVarA2, eVarN15);
                z2.g.a aVar15 = z2.g.k0;
                function0A = aVar15.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarB15, aVar15.e());
                z4.b(mVarA, i0VarF15, aVar15.g());
                function2B = aVar15.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE15, aVar15.f());
                g3Var = androidx.compose.foundation.layout.g3.a;
                bVarE = v1.v.e(-1984370002, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CtaButtonRowKt.CtaButtonRow$lambda$4$0(ctaButtonRowUiState, ctaButtonRowStyle, function6, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA2, 54);
                if (ctaButtonRowUiState.isBuyVisible()) {
                    mVarA2.s(1721043821);
                    if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                        i15 = R.drawable.ic_media;
                    } else {
                        i15 = R.drawable.ic_buy_photos;
                    }
                    ctaButtonRowStyle4 = ctaButtonRowStyle2;
                    ctaButtonRowStyle5 = ctaButtonRowStyle3;
                    i12 = 1717519927;
                    i0Var = null;
                    m255CtaButtonPIknLig(g3Var, i15, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_buy_photos_icon, mVarA2, 0)), ctaButtonRowStyle, function11, DetailViewTestTags.CTA_BUTTON_BUY, null, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 << 3) & 57344), 32);
                } else {
                    ctaButtonRowStyle4 = ctaButtonRowStyle2;
                    i12 = 1717519927;
                    i0Var = null;
                    ctaButtonRowStyle5 = ctaButtonRowStyle3;
                    mVarA2.s(1717519927);
                }
                mVarA2.q();
                if (ctaButtonRowUiState.isDownloadVisible()) {
                    mVarA2.s(1721470691);
                    ctaButtonRowStyle6 = ctaButtonRowStyle;
                    Function0<Unit> function119 = function5;
                    m255CtaButtonPIknLig(g3Var, R.drawable.ic_download_icon, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_download_icon, mVarA2, 0)), ctaButtonRowStyle6, function119, DetailViewTestTags.CTA_BUTTON_DOWNLOAD, null, mVarA2, 196614 | ((i3 << 6) & 7168) | (i3 & 57344), 32);
                    function13 = function119;
                } else {
                    ctaButtonRowStyle6 = ctaButtonRowStyle;
                    function13 = function5;
                    mVarA2.s(i12);
                }
                mVarA2.q();
                photoGiftsMode = ctaButtonRowUiState.getPhotoGiftsMode();
                photoGiftsMode2 = PhotoGiftsMode.SHUTTERFLY;
                if (photoGiftsMode != photoGiftsMode2) {
                    mVarA2.s(-1607019049);
                    bVarE.invoke(g3Var, mVarA2, 54);
                } else {
                    mVarA2.s(i12);
                }
                mVarA2.q();
                if (ctaButtonRowUiState.isMoreVisible()) {
                    mVarA2.s(1722096302);
                    if (ctaButtonRowStyle6 == ctaButtonRowStyle4) {
                        i13 = R.drawable.ic_info;
                    } else {
                        i13 = R.drawable.ic_more;
                    }
                    int i1111 = i13;
                    if (ctaButtonRowStyle6 == ctaButtonRowStyle5) {
                        mVarA2.s(-1607005334);
                        i14 = 0;
                        long jA15 = e3.a.a(R.color.pp_white, mVarA2, 0);
                        mVarA2.q();
                        i0VarM = androidx.compose.ui.graphics.i0.m(jA15);
                    } else {
                        i14 = 0;
                        mVarA2.s(1722478066);
                        mVarA2.q();
                        i0VarM = i0Var;
                    }
                    photoGiftsMode3 = photoGiftsMode2;
                    function14 = function12;
                    m255CtaButtonPIknLig(g3Var, i1111, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_more_icon, mVarA2, i14)), ctaButtonRowStyle6, function14, DetailViewTestTags.CTA_BUTTON_MORE, i0VarM, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 >> 6) & 57344), 0);
                } else {
                    function14 = function12;
                    photoGiftsMode3 = photoGiftsMode2;
                    mVarA2.s(i12);
                }
                mVarA2.q();
                if (ctaButtonRowUiState.getPhotoGiftsMode() == photoGiftsMode3) {
                    mVarA2.s(-1606993993);
                    bVarE.invoke(g3Var, mVarA2, 54);
                } else {
                    mVarA2.s(i12);
                }
                mVarA2.q();
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function9 = function14;
                eVar3 = eVar19;
                function7 = function11;
                function8 = function13;
            } else {
                mVarA2.n();
                eVar3 = eVar2;
                function7 = function4;
                function8 = function5;
                function9 = function3;
            }
            function10 = function6;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j0
                    public final Object invoke(Object obj, Object obj2) {
                        return CtaButtonRowKt.CtaButtonRow$lambda$5(ctaButtonRowUiState, ctaButtonRowStyle, eVar3, function7, function8, function10, function9, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 196608;
        function6 = function2;
        i10 = i2 & 64;
        if (i10 != 0) {
            i3 |= 1572864;
        } else if ((i & 1572864) == 0) {
            if (mVarA2.P(function3)) {
                i11 = 1048576;
            } else {
                i11 = 524288;
            }
            i3 |= i11;
        }
        if ((i3 & 599187) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i3 & 1)) {
            if (i16 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (i4 != 0) {
                objN4 = mVarA2.N();
                if (objN4 == n1.m.a.a()) {
                    objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA2.G(objN4);
                }
                function11 = (Function0) objN4;
            } else {
                function11 = function4;
            }
            if (i6 != 0) {
                objN3 = mVarA2.N();
                if (objN3 == n1.m.a.a()) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA2.G(objN3);
                }
                function5 = (Function0) objN3;
            }
            if (i8 != 0) {
                objN2 = mVarA2.N();
                if (objN2 == n1.m.a.a()) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA2.G(objN2);
                }
                function6 = (Function0) objN2;
            }
            if (i10 != 0) {
                objN = mVarA2.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.h0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA2.G(objN);
                }
                function12 = (Function0) objN;
            } else {
                function12 = function3;
            }
            if (n1.w.P()) {
                n1.w.Y(-1625253241, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CtaButtonRow (CtaButtonRow.kt:57)");
            }
            ctaButtonRowDimensions = ctaButtonRowDimensions(mVarA2, 0);
            androidx.compose.ui.e eVarA16 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.h(eVar4, 0.0f, 1, (Object) null), DetailViewTestTags.CTA_BUTTON_ROW);
            ctaButtonRowStyle2 = CtaButtonRowStyle.STACKED;
            if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                mVarA2.s(-752473303);
                eVarD = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, e3.a.a(R.color.pp_media_detail_cta_background, mVarA2, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                mVarA2.q();
            } else {
                mVarA2.s(-752356309);
                mVarA2.q();
                eVarD = androidx.compose.ui.e.a;
            }
            androidx.compose.ui.e eVarN16 = androidx.compose.foundation.layout.p2.n(eVarA16.then(eVarD), ctaButtonRowDimensions.getOuterPadding());
            ctaButtonRowStyle3 = CtaButtonRowStyle.PILL;
            if (ctaButtonRowStyle == ctaButtonRowStyle3) {
                fVarE = androidx.compose.foundation.layout.j.a.r(ctaButtonRowDimensions.getMediumSpacing());
            } else {
                fVarE = androidx.compose.foundation.layout.j.a.e();
            }
            androidx.compose.ui.e eVar110 = eVar4;
            x2.d0 d0VarB16 = androidx.compose.foundation.layout.c3.b(fVarE, b2.e.a.i(), mVarA2, 48);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF16 = mVarA2.f();
            androidx.compose.ui.e eVarE16 = androidx.compose.ui.c.e(mVarA2, eVarN16);
            z2.g.a aVar16 = z2.g.k0;
            function0A = aVar16.a();
            if (mVarA2.B() == null) {
                n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarB16, aVar16.e());
            z4.b(mVarA, i0VarF16, aVar16.g());
            function2B = aVar16.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE16, aVar16.f());
            g3Var = androidx.compose.foundation.layout.g3.a;
            bVarE = v1.v.e(-1984370002, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CtaButtonRowKt.CtaButtonRow$lambda$4$0(ctaButtonRowUiState, ctaButtonRowStyle, function6, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA2, 54);
            if (ctaButtonRowUiState.isBuyVisible()) {
                mVarA2.s(1721043821);
                if (ctaButtonRowStyle == ctaButtonRowStyle2) {
                    i15 = R.drawable.ic_media;
                } else {
                    i15 = R.drawable.ic_buy_photos;
                }
                ctaButtonRowStyle4 = ctaButtonRowStyle2;
                ctaButtonRowStyle5 = ctaButtonRowStyle3;
                i12 = 1717519927;
                i0Var = null;
                m255CtaButtonPIknLig(g3Var, i15, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_buy_photos_icon, mVarA2, 0)), ctaButtonRowStyle, function11, DetailViewTestTags.CTA_BUTTON_BUY, null, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 << 3) & 57344), 32);
            } else {
                ctaButtonRowStyle4 = ctaButtonRowStyle2;
                i12 = 1717519927;
                i0Var = null;
                ctaButtonRowStyle5 = ctaButtonRowStyle3;
                mVarA2.s(1717519927);
            }
            mVarA2.q();
            if (ctaButtonRowUiState.isDownloadVisible()) {
                mVarA2.s(1721470691);
                ctaButtonRowStyle6 = ctaButtonRowStyle;
                Function0<Unit> function1110 = function5;
                m255CtaButtonPIknLig(g3Var, R.drawable.ic_download_icon, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_download_icon, mVarA2, 0)), ctaButtonRowStyle6, function1110, DetailViewTestTags.CTA_BUTTON_DOWNLOAD, null, mVarA2, 196614 | ((i3 << 6) & 7168) | (i3 & 57344), 32);
                function13 = function1110;
            } else {
                ctaButtonRowStyle6 = ctaButtonRowStyle;
                function13 = function5;
                mVarA2.s(i12);
            }
            mVarA2.q();
            photoGiftsMode = ctaButtonRowUiState.getPhotoGiftsMode();
            photoGiftsMode2 = PhotoGiftsMode.SHUTTERFLY;
            if (photoGiftsMode != photoGiftsMode2) {
                mVarA2.s(-1607019049);
                bVarE.invoke(g3Var, mVarA2, 54);
            } else {
                mVarA2.s(i12);
            }
            mVarA2.q();
            if (ctaButtonRowUiState.isMoreVisible()) {
                mVarA2.s(1722096302);
                if (ctaButtonRowStyle6 == ctaButtonRowStyle4) {
                    i13 = R.drawable.ic_info;
                } else {
                    i13 = R.drawable.ic_more;
                }
                int i1112 = i13;
                if (ctaButtonRowStyle6 == ctaButtonRowStyle5) {
                    mVarA2.s(-1607005334);
                    i14 = 0;
                    long jA16 = e3.a.a(R.color.pp_white, mVarA2, 0);
                    mVarA2.q();
                    i0VarM = androidx.compose.ui.graphics.i0.m(jA16);
                } else {
                    i14 = 0;
                    mVarA2.s(1722478066);
                    mVarA2.q();
                    i0VarM = i0Var;
                }
                photoGiftsMode3 = photoGiftsMode2;
                function14 = function12;
                m255CtaButtonPIknLig(g3Var, i1112, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_more_icon, mVarA2, i14)), ctaButtonRowStyle6, function14, DetailViewTestTags.CTA_BUTTON_MORE, i0VarM, mVarA2, 196614 | ((i3 << 6) & 7168) | ((i3 >> 6) & 57344), 0);
            } else {
                function14 = function12;
                photoGiftsMode3 = photoGiftsMode2;
                mVarA2.s(i12);
            }
            mVarA2.q();
            if (ctaButtonRowUiState.getPhotoGiftsMode() == photoGiftsMode3) {
                mVarA2.s(-1606993993);
                bVarE.invoke(g3Var, mVarA2, 54);
            } else {
                mVarA2.s(i12);
            }
            mVarA2.q();
            mVarA2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            function9 = function14;
            eVar3 = eVar110;
            function7 = function11;
            function8 = function13;
        } else {
            mVarA2.n();
            eVar3 = eVar2;
            function7 = function4;
            function8 = function5;
            function9 = function3;
        }
        function10 = function6;
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j0
                public final Object invoke(Object obj, Object obj2) {
                    return CtaButtonRowKt.CtaButtonRow$lambda$5(ctaButtonRowUiState, ctaButtonRowStyle, eVar3, function7, function8, function10, function9, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit CtaButtonRow$lambda$4$0(CtaButtonRowUiState ctaButtonRowUiState, CtaButtonRowStyle ctaButtonRowStyle, Function0 function0, androidx.compose.foundation.layout.f3 f3Var, n1.m mVar, int i) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(f3Var, "<this>");
        if ((i & 6) == 0) {
            i |= mVar.changed(f3Var) ? 4 : 2;
        }
        if (mVar.e((i & 19) != 18, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1984370002, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CtaButtonRow.<anonymous>.<anonymous> (CtaButtonRow.kt:80)");
            }
            PhotoGiftsMode photoGiftsMode = ctaButtonRowUiState.getPhotoGiftsMode();
            if (photoGiftsMode == null) {
                mVar.s(-436829741);
                mVar.q();
            } else {
                mVar.s(-436829740);
                PhotoGiftsButton(f3Var, photoGiftsMode, ctaButtonRowStyle, function0, mVar, i & 14);
                mVar.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CtaButtonRow$lambda$5(CtaButtonRowUiState ctaButtonRowUiState, CtaButtonRowStyle ctaButtonRowStyle, androidx.compose.ui.e eVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i, int i2, n1.m mVar, int i3) {
        CtaButtonRow(ctaButtonRowUiState, ctaButtonRowStyle, eVar, function0, function1, function2, function3, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void CtaButtonRowNoPhotoGiftsPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(410582204);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(410582204, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CtaButtonRowNoPhotoGiftsPreview (CtaButtonRow.kt:265)");
            }
            CtaButtonRow(new CtaButtonRowUiState(true, false, null, false, 8, null), CtaButtonRowStyle.PILL, null, null, null, null, null, mVarA, 48, ProfilePreference.MAGIC_BAND_LINKED_REQUEST_CODE);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.k0
                public final Object invoke(Object obj, Object obj2) {
                    return CtaButtonRowKt.CtaButtonRowNoPhotoGiftsPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CtaButtonRowNoPhotoGiftsPreview$lambda$0(int i, n1.m mVar, int i2) {
        CtaButtonRowNoPhotoGiftsPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void CtaButtonRowPillShutterflyPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(953620649);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(953620649, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CtaButtonRowPillShutterflyPreview (CtaButtonRow.kt:252)");
            }
            CtaButtonRow(new CtaButtonRowUiState(false, true, PhotoGiftsMode.SHUTTERFLY, false, 8, null), CtaButtonRowStyle.PILL, null, null, null, null, null, mVarA, 48, ProfilePreference.MAGIC_BAND_LINKED_REQUEST_CODE);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.l0
                public final Object invoke(Object obj, Object obj2) {
                    return CtaButtonRowKt.CtaButtonRowPillShutterflyPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CtaButtonRowPillShutterflyPreview$lambda$0(int i, n1.m mVar, int i2) {
        CtaButtonRowPillShutterflyPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void CtaButtonRowStackedEzPrintsPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-719806944);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-719806944, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CtaButtonRowStackedEzPrintsPreview (CtaButtonRow.kt:239)");
            }
            CtaButtonRow(new CtaButtonRowUiState(true, false, PhotoGiftsMode.EZPRINTS, false, 8, null), CtaButtonRowStyle.STACKED, null, null, null, null, null, mVarA, 48, ProfilePreference.MAGIC_BAND_LINKED_REQUEST_CODE);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d0
                public final Object invoke(Object obj, Object obj2) {
                    return CtaButtonRowKt.CtaButtonRowStackedEzPrintsPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CtaButtonRowStackedEzPrintsPreview$lambda$0(int i, n1.m mVar, int i2) {
        CtaButtonRowStackedEzPrintsPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CtaButton_PIknLig$lambda$2(androidx.compose.foundation.layout.f3 f3Var, int i, String str, CtaButtonRowStyle ctaButtonRowStyle, Function0 function0, String str2, androidx.compose.ui.graphics.i0 i0Var, int i2, int i3, n1.m mVar, int i4) {
        m255CtaButtonPIknLig(f3Var, i, str, ctaButtonRowStyle, function0, str2, i0Var, mVar, n1.b3.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void PhotoGiftsButton(final androidx.compose.foundation.layout.f3 f3Var, final PhotoGiftsMode photoGiftsMode, final CtaButtonRowStyle ctaButtonRowStyle, final Function0<Unit> function0, n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        n1.m mVarA = mVar.A(-1658528304);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(f3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.w(photoGiftsMode.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.w(ctaButtonRowStyle.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(function0) ? 2048 : 1024;
        }
        if (mVarA.e((i2 & 1171) != 1170, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1658528304, i2, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.PhotoGiftsButton (CtaButtonRow.kt:121)");
            }
            int i3 = WhenMappings.$EnumSwitchMapping$0[photoGiftsMode.ordinal()];
            if (i3 == 1) {
                mVarA.s(-412828115);
                int i4 = 196608 | (i2 & 14);
                int i5 = i2 << 3;
                m255CtaButtonPIknLig(f3Var, R.drawable.ic_ezprints, PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_photo_gifts_icon, mVarA, 0)), ctaButtonRowStyle, function0, DetailViewTestTags.CTA_BUTTON_PHOTO_GIFTS, null, mVarA, i4 | (i5 & 7168) | (i5 & 57344), 32);
                mVarA.q();
            } else {
                if (i3 != 2) {
                    mVarA.s(-412829188);
                    mVarA.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVarA.s(-412811896);
                int i6 = (i2 & 14) | 196992;
                int i7 = i2 << 3;
                m255CtaButtonPIknLig(f3Var, R.drawable.ic_shutterfly, null, ctaButtonRowStyle, function0, DetailViewTestTags.CTA_BUTTON_PHOTO_GIFTS, null, mVarA, i6 | (i7 & 7168) | (i7 & 57344), 32);
                mVarA.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c0
                public final Object invoke(Object obj, Object obj2) {
                    return CtaButtonRowKt.PhotoGiftsButton$lambda$0(f3Var, photoGiftsMode, ctaButtonRowStyle, function0, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit PhotoGiftsButton$lambda$0(androidx.compose.foundation.layout.f3 f3Var, PhotoGiftsMode photoGiftsMode, CtaButtonRowStyle ctaButtonRowStyle, Function0 function0, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        PhotoGiftsButton(f3Var, photoGiftsMode, ctaButtonRowStyle, function0, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final CtaButtonRowDimensions ctaButtonRowDimensions(n1.m mVar, int i) {
        if (n1.w.P()) {
            n1.w.Y(102092248, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.ctaButtonRowDimensions (CtaButtonRow.kt:233)");
        }
        Object objN = mVar.N();
        if (objN == n1.m.a.a()) {
            objN = new CtaButtonRowPortraitDimensions();
            mVar.G(objN);
        }
        CtaButtonRowPortraitDimensions ctaButtonRowPortraitDimensions = (CtaButtonRowPortraitDimensions) objN;
        if (n1.w.P()) {
            n1.w.X();
        }
        return ctaButtonRowPortraitDimensions;
    }
}
