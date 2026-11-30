package com.disney.wdpro.photopasslib.extension.ui;

import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import com.disney.wdpro.photopass.services.dto.CBAnalytics;
import com.disney.wdpro.photopass.services.dto.CBConditions;
import com.disney.wdpro.photopass.services.dto.CBCustomizableText;
import com.disney.wdpro.photopass.services.dto.CBCustomizableTextStyle;
import com.disney.wdpro.photopass.services.dto.CBExpirationCta;
import com.disney.wdpro.photopass.services.dto.CBLinkedText;
import com.disney.wdpro.photopass.services.dto.CBPhotoPassStyle;
import com.disney.wdpro.photopass.services.model.ExtensionEligibility;
import com.disney.wdpro.photopass.services.model.RedemptionResult;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.compose.widget.LoaderKt;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassTheme;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassThemeKt;
import d0.w0;
import i1.f6;
import i1.h7;
import i1.jg;
import i1.l7;
import i1.r0;
import i1.s0;
import i1.y0;
import j3.g3;
import j3.m0;
import j3.o0;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import n1.b3;
import n1.i0;
import n1.w3;
import n1.z4;
import n3.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001a£\u0001\u0010\u0017\u001a\u00020\n2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0014\u0010\u000e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\n0\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\f2 \u0010\u0014\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020\u00130\u00110\f2\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a/\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001ag\u0010 \u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001e\u001a\u00020\u00132\b\u0010\u001f\u001a\u0004\u0018\u00010\r2\u0014\u0010\u000e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\n0\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\f2\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b \u0010!\u001a7\u0010&\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010$\u001a\u00020#2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b&\u0010'\u001aI\u00100\u001a\u00020\n2\u0006\u0010)\u001a\u00020(2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\f2\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010+\u001a\u00020*2\b\b\u0002\u0010-\u001a\u00020,H\u0003¢\u0006\u0004\b.\u0010/\u001a'\u00104\u001a\u0002032\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010)\u001a\u00020(2\u0006\u00102\u001a\u000201H\u0003¢\u0006\u0004\b4\u00105\u001a\u0019\u00107\u001a\u0002012\b\u00106\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b7\u00108\u001a\u000f\u00109\u001a\u00020\nH\u0003¢\u0006\u0004\b9\u0010:\"\u0014\u0010;\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006="}, d2 = {"Lcom/disney/wdpro/photopasslib/extension/ui/ExtensionScreenUiData;", "uiData", "Lcom/disney/wdpro/photopasscommons/ext/m;", "Lcom/disney/wdpro/photopass/services/model/ExtensionEligibility;", "eligibilityState", "Lcom/disney/wdpro/photopass/services/model/RedemptionResult;", "redemptionState", "", "toolbarTitle", "Lkotlin/Function0;", "", "onBackClick", "Lkotlin/Function1;", "Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;", "onApplyExtension", "Lcom/disney/wdpro/photopass/services/dto/CBLinkedText;", "onLinkedTextClick", "Lkotlin/Pair;", "Lcom/disney/wdpro/photopass/services/dto/CBConditions;", "Lcom/disney/wdpro/photopasslib/extension/ui/ExtensionButtonState;", "resolveCondition", "Landroidx/compose/ui/e;", "modifier", "ExtensionScreen", "(Lcom/disney/wdpro/photopasslib/extension/ui/ExtensionScreenUiData;Lcom/disney/wdpro/photopasscommons/ext/m;Lcom/disney/wdpro/photopasscommons/ext/m;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Ln1/m;II)V", "title", "ExtensionToolbar", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;Ln1/m;II)V", "header", "condition", "buttonState", "analytics", "ExtensionBody", "(Ljava/lang/String;Lcom/disney/wdpro/photopass/services/dto/CBConditions;Lcom/disney/wdpro/photopasslib/extension/ui/ExtensionButtonState;Lcom/disney/wdpro/photopass/services/dto/CBAnalytics;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Ln1/m;II)V", "text", "", "enabled", "onClick", "ExtensionButton", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;Ln1/m;II)V", "Lcom/disney/wdpro/photopass/services/dto/CBCustomizableText;", "customizableText", "Lu3/j;", "textAlign", "", "lineHeightExtra", "StyledTextBlock-UvT535Q", "(Lcom/disney/wdpro/photopass/services/dto/CBCustomizableText;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;IFLn1/m;II)V", "StyledTextBlock", "Lj3/p2;", "baseStyle", "Lj3/e;", "buildStyledAnnotatedString", "(Ljava/lang/String;Lcom/disney/wdpro/photopass/services/dto/CBCustomizableText;Lj3/p2;Ln1/m;I)Lj3/e;", "style", "resolveSpanStyle", "(Ljava/lang/String;)Lj3/p2;", "ExtensionScreenPreview", "(Ln1/m;I)V", "LINKED_TEXT_TAG", "Ljava/lang/String;", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExtensionScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtensionScreen.kt\ncom/disney/wdpro/photopasslib/extension/ui/ExtensionScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 10 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,377:1\n1282#2,6:378\n1282#2,6:502\n1282#2,6:586\n1282#2,6:642\n1282#2,6:648\n70#3:384\n68#3,8:385\n77#3:423\n70#3:466\n68#3,8:467\n77#3:511\n80#4,6:393\n87#4,3:408\n90#4,2:417\n94#4:422\n80#4,6:434\n87#4,3:449\n90#4,2:458\n94#4:464\n80#4,6:475\n87#4,3:490\n90#4,2:499\n94#4:510\n80#4,6:522\n87#4,3:537\n90#4,2:546\n80#4,6:559\n87#4,3:574\n90#4,2:583\n94#4:594\n80#4,6:607\n87#4,3:622\n90#4,2:631\n94#4:636\n94#4:640\n391#5,9:399\n400#5,3:419\n391#5,9:440\n400#5:460\n401#5,2:462\n391#5,9:481\n400#5:501\n401#5,2:508\n391#5,9:528\n400#5:548\n391#5,9:565\n400#5:585\n401#5,2:592\n391#5,9:613\n400#5,3:633\n401#5,2:638\n4360#6,6:411\n4360#6,6:452\n4360#6,6:493\n4360#6,6:540\n4360#6,6:577\n4360#6,6:625\n87#7:424\n84#7,9:425\n94#7:465\n87#7:512\n84#7,9:513\n87#7:549\n84#7,9:550\n94#7:595\n87#7:597\n84#7,9:598\n94#7:637\n94#7:641\n113#8:461\n113#8:596\n1574#9:654\n1394#9,6:655\n1869#10,2:661\n1878#10,3:663\n*S KotlinDebug\n*F\n+ 1 ExtensionScreen.kt\ncom/disney/wdpro/photopasslib/extension/ui/ExtensionScreenKt\n*L\n83#1:378,6\n140#1:502,6\n191#1:586,6\n249#1:642,6\n293#1:648,6\n80#1:384\n80#1:385,8\n80#1:423\n115#1:466\n115#1:467,8\n115#1:511\n80#1:393,6\n80#1:408,3\n80#1:417,2\n80#1:422\n91#1:434,6\n91#1:449,3\n91#1:458,2\n91#1:464\n115#1:475,6\n115#1:490,3\n115#1:499,2\n115#1:510\n155#1:522,6\n155#1:537,3\n155#1:546,2\n157#1:559,6\n157#1:574,3\n157#1:583,2\n157#1:594\n205#1:607,6\n205#1:622,3\n205#1:631,2\n205#1:636\n155#1:640\n80#1:399,9\n80#1:419,3\n91#1:440,9\n91#1:460\n91#1:462,2\n115#1:481,9\n115#1:501\n115#1:508,2\n155#1:528,9\n155#1:548\n157#1:565,9\n157#1:585\n157#1:592,2\n205#1:613,9\n205#1:633,3\n155#1:638,2\n80#1:411,6\n91#1:452,6\n115#1:493,6\n155#1:540,6\n157#1:577,6\n205#1:625,6\n91#1:424\n91#1:425,9\n91#1:465\n155#1:512\n155#1:513,9\n157#1:549\n157#1:550,9\n157#1:595\n205#1:597\n205#1:598,9\n205#1:637\n155#1:641\n93#1:461\n199#1:596\n309#1:654\n310#1:655,6\n315#1:661,2\n330#1:663,3\n*E\n"})
public final class ExtensionScreenKt {

    @NotNull
    private static final String LINKED_TEXT_TAG = "linked_text";

    /* JADX WARN: Code duplicated, block: B:100:0x0271  */
    /* JADX WARN: Code duplicated, block: B:109:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:112:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:113:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:116:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:117:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:122:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:125:0x030f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0315  */
    /* JADX WARN: Code duplicated, block: B:128:0x0318  */
    /* JADX WARN: Code duplicated, block: B:130:0x0323  */
    /* JADX WARN: Code duplicated, block: B:132:0x038f  */
    /* JADX WARN: Code duplicated, block: B:135:0x039b  */
    /* JADX WARN: Code duplicated, block: B:136:0x039f  */
    /* JADX WARN: Code duplicated, block: B:141:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:145:0x0407  */
    /* JADX WARN: Code duplicated, block: B:146:0x040b  */
    /* JADX WARN: Code duplicated, block: B:149:0x0415  */
    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:75:0x0102  */
    /* JADX WARN: Code duplicated, block: B:80:0x012f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0182  */
    /* JADX WARN: Code duplicated, block: B:86:0x018e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0192  */
    /* JADX WARN: Code duplicated, block: B:92:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:95:0x025e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0264  */
    /* JADX WARN: Code duplicated, block: B:98:0x0267  */
    private static final void ExtensionBody(final String str, final CBConditions cBConditions, final ExtensionButtonState extensionButtonState, final CBAnalytics cBAnalytics, final Function1<? super CBAnalytics, Unit> function1, final Function1<? super CBLinkedText, Unit> function2, androidx.compose.ui.e eVar, n1.m mVar, final int i, final int i2) {
        int i3;
        Function1<? super CBLinkedText, Unit> function3;
        androidx.compose.ui.e eVar2;
        boolean z;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        androidx.compose.foundation.layout.j jVar;
        b2.e.a aVar;
        int iHashCode;
        z2.g.a aVar2;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        g0 g0Var;
        androidx.compose.ui.e.a aVar3;
        int iHashCode2;
        Function0 function0A2;
        n1.m mVarA2;
        Function2 function2B2;
        int i4;
        CBCustomizableText description;
        String title;
        boolean z2;
        boolean z3;
        boolean zP;
        Object objN;
        CBCustomizableText definition;
        int iHashCode3;
        Function0 function0A3;
        n1.m mVarA3;
        Function2 function2B3;
        CBExpirationCta cta;
        n1.m mVarA4 = mVar.A(-8698076);
        if ((i & 6) == 0) {
            i3 = (mVarA4.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA4.P(cBConditions) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA4.w(extensionButtonState.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA4.P(cBAnalytics) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= mVarA4.P(function1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            function3 = function2;
            i3 |= mVarA4.P(function3) ? 131072 : 65536;
        } else {
            function3 = function2;
        }
        int i5 = i2 & 64;
        if (i5 == 0) {
            if ((1572864 & i) == 0) {
                eVar2 = eVar;
                i3 |= mVarA4.changed(eVar2) ? 1048576 : 524288;
            }
            if ((599187 & i3) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA4.e(z, i3 & 1)) {
                if (i5 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-8698076, i3, -1, "com.disney.wdpro.photopasslib.extension.ui.ExtensionBody (ExtensionScreen.kt:153)");
                }
                androidx.compose.ui.e eVarF = i3.f(eVar3, 0.0f, 1, (Object) null);
                jVar = androidx.compose.foundation.layout.j.a;
                androidx.compose.foundation.layout.j.m mVarK = jVar.k();
                aVar = b2.e.a;
                d0 d0VarA = c0.a(mVarK, aVar.k(), mVarA4, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
                i0 i0VarF = mVarA4.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA4, eVarF);
                aVar2 = z2.g.k0;
                function0A = aVar2.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A);
                } else {
                    mVarA4.g();
                }
                mVarA = z4.a(mVarA4);
                z4.b(mVarA, d0VarA, aVar2.e());
                z4.b(mVarA, i0VarF, aVar2.g());
                function2B = aVar2.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar2.f());
                g0Var = g0.a;
                aVar3 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarO = p2.o(aVar3, e3.e.a(R.dimen.extension_screen_padding_horizontal, mVarA4, 0), e3.e.a(R.dimen.extension_screen_details_top_margin, mVarA4, 0));
                d0 d0VarA2 = c0.a(jVar.k(), aVar.g(), mVarA4, 48);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
                i0 i0VarF2 = mVarA4.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA4, eVarO);
                function0A2 = aVar2.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A2);
                } else {
                    mVarA4.g();
                }
                mVarA2 = z4.a(mVarA4);
                z4.b(mVarA2, d0VarA2, aVar2.e());
                z4.b(mVarA2, i0VarF2, aVar2.g());
                function2B2 = aVar2.b();
                if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE2, aVar2.f());
                i4 = i3;
                jg.j(str, (androidx.compose.ui.e) null, e3.a.a(R.color.hyperion_slate_900, mVarA4, 0), (p0.i3) null, PhotoPassTheme.INSTANCE.getTypography(mVarA4, 6).mo448getContentMediumXSAIIZE(), (n3.z) null, (e0) null, n3.n.c(new n3.l[]{n3.t.b(R.font.twdc_font_light, (e0) null, 0, 0, 14, (Object) null)}), 0L, (u3.k) null, (u3.j) null, x3.w.i(19), 0, false, 0, 0, (Function1) null, (g3) null, mVarA4, i3 & 14, 48, 259946);
                l3.a(i3.i(aVar3, e3.e.a(R.dimen.extension_screen_details_top_margin, mVarA4, 0)), mVarA4, 0);
                if (cBConditions != null) {
                    description = cBConditions.getDescription();
                } else {
                    description = null;
                }
                if (description == null) {
                    mVarA4.s(-1390038514);
                } else {
                    mVarA4.s(-1390038513);
                    m218StyledTextBlockUvT535Q(description, function3, null, 0, 0.0f, mVarA4, (i4 >> 12) & 112, 28);
                    Unit unit = Unit.INSTANCE;
                }
                mVarA4.q();
                l3.a(i3.i(aVar3, e3.e.a(R.dimen.extension_screen_button_top_margin, mVarA4, 0)), mVarA4, 0);
                if (cBConditions != null || (cta = cBConditions.getCta()) == null || (title = cta.getTitle()) == null) {
                    title = "";
                }
                String str2 = title;
                if (extensionButtonState == ExtensionButtonState.ENABLED) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((i4 & 57344) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zP = z3 | mVarA4.P(cBAnalytics);
                objN = mVarA4.N();
                if (zP || objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.photopasslib.extension.ui.o
                        public final Object invoke() {
                            return ExtensionScreenKt.ExtensionBody$lambda$0$0$1$0(function1, cBAnalytics);
                        }
                    };
                    mVarA4.G(objN);
                }
                ExtensionButton(str2, z2, (Function0) objN, null, mVarA4, 0, 8);
                mVarA4 = mVarA4;
                mVarA4.i();
                androidx.compose.foundation.layout.q.b(androidx.compose.foundation.h.d(i3.i(i3.h(aVar3, 0.0f, 1, (Object) null), x3.h.h(3)), e3.a.a(R.color.extension_screen_split_screen_shadow, mVarA4, 0), (x1) null, 2, (Object) null), mVarA4, 0);
                if (cBConditions != null) {
                    definition = cBConditions.getDefinition();
                } else {
                    definition = null;
                }
                if (definition == null) {
                    mVarA4.s(-1357630372);
                } else {
                    mVarA4.s(-1357630371);
                    androidx.compose.ui.e eVarI = l2.i(p2.n(androidx.compose.foundation.h.d(f0.c(g0Var, i3.h(aVar3, 0.0f, 1, (Object) null), 1.0f, false, 2, (Object) null), e3.a.a(R.color.extension_screen_definition_background, mVarA4, 0), (x1) null, 2, (Object) null), e3.e.a(R.dimen.extension_screen_padding_definition, mVarA4, 0)), l2.d(0, mVarA4, 0, 1), false, (w0) null, false, 14, (Object) null);
                    d0 d0VarA3 = c0.a(jVar.k(), aVar.k(), mVarA4, 0);
                    iHashCode3 = Long.hashCode(n1.h.b(mVarA4, 0));
                    i0 i0VarF3 = mVarA4.f();
                    androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA4, eVarI);
                    function0A3 = aVar2.a();
                    if (mVarA4.B() == null) {
                        n1.h.d();
                    }
                    mVarA4.k();
                    if (mVarA4.z()) {
                        mVarA4.T(function0A3);
                    } else {
                        mVarA4.g();
                    }
                    mVarA3 = z4.a(mVarA4);
                    z4.b(mVarA3, d0VarA3, aVar2.e());
                    z4.b(mVarA3, i0VarF3, aVar2.g());
                    function2B3 = aVar2.b();
                    if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode3))) {
                        mVarA3.G(Integer.valueOf(iHashCode3));
                        mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                    }
                    z4.b(mVarA3, eVarE3, aVar2.f());
                    m218StyledTextBlockUvT535Q(definition, function2, null, u3.j.b.c(), 2.0f, mVarA4, ((i4 >> 12) & 112) | 24576, 4);
                    mVarA4.i();
                    Unit unit2 = Unit.INSTANCE;
                }
                mVarA4.q();
                mVarA4.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
            } else {
                mVarA4.n();
                eVar3 = eVar2;
            }
            w3VarC = mVarA4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.extension.ui.t
                    public final Object invoke(Object obj, Object obj2) {
                        return ExtensionScreenKt.ExtensionBody$lambda$1(str, cBConditions, extensionButtonState, cBAnalytics, function1, function2, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 1572864;
        eVar2 = eVar;
        if ((599187 & i3) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA4.e(z, i3 & 1)) {
            if (i5 != 0) {
                eVar3 = androidx.compose.ui.e.a;
            } else {
                eVar3 = eVar2;
            }
            if (n1.w.P()) {
                n1.w.Y(-8698076, i3, -1, "com.disney.wdpro.photopasslib.extension.ui.ExtensionBody (ExtensionScreen.kt:153)");
            }
            androidx.compose.ui.e eVarF2 = i3.f(eVar3, 0.0f, 1, (Object) null);
            jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK2 = jVar.k();
            aVar = b2.e.a;
            d0 d0VarA4 = c0.a(mVarK2, aVar.k(), mVarA4, 0);
            iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
            i0 i0VarF4 = mVarA4.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA4, eVarF2);
            aVar2 = z2.g.k0;
            function0A = aVar2.a();
            if (mVarA4.B() == null) {
                n1.h.d();
            }
            mVarA4.k();
            if (mVarA4.z()) {
                mVarA4.T(function0A);
            } else {
                mVarA4.g();
            }
            mVarA = z4.a(mVarA4);
            z4.b(mVarA, d0VarA4, aVar2.e());
            z4.b(mVarA, i0VarF4, aVar2.g());
            function2B = aVar2.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE4, aVar2.f());
            g0Var = g0.a;
            aVar3 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarO2 = p2.o(aVar3, e3.e.a(R.dimen.extension_screen_padding_horizontal, mVarA4, 0), e3.e.a(R.dimen.extension_screen_details_top_margin, mVarA4, 0));
            d0 d0VarA5 = c0.a(jVar.k(), aVar.g(), mVarA4, 48);
            iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
            i0 i0VarF5 = mVarA4.f();
            androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA4, eVarO2);
            function0A2 = aVar2.a();
            if (mVarA4.B() == null) {
                n1.h.d();
            }
            mVarA4.k();
            if (mVarA4.z()) {
                mVarA4.T(function0A2);
            } else {
                mVarA4.g();
            }
            mVarA2 = z4.a(mVarA4);
            z4.b(mVarA2, d0VarA5, aVar2.e());
            z4.b(mVarA2, i0VarF5, aVar2.g());
            function2B2 = aVar2.b();
            if (mVarA2.z()) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            } else {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE5, aVar2.f());
            i4 = i3;
            jg.j(str, (androidx.compose.ui.e) null, e3.a.a(R.color.hyperion_slate_900, mVarA4, 0), (p0.i3) null, PhotoPassTheme.INSTANCE.getTypography(mVarA4, 6).mo448getContentMediumXSAIIZE(), (n3.z) null, (e0) null, n3.n.c(new n3.l[]{n3.t.b(R.font.twdc_font_light, (e0) null, 0, 0, 14, (Object) null)}), 0L, (u3.k) null, (u3.j) null, x3.w.i(19), 0, false, 0, 0, (Function1) null, (g3) null, mVarA4, i3 & 14, 48, 259946);
            l3.a(i3.i(aVar3, e3.e.a(R.dimen.extension_screen_details_top_margin, mVarA4, 0)), mVarA4, 0);
            if (cBConditions != null) {
                description = cBConditions.getDescription();
            } else {
                description = null;
            }
            if (description == null) {
                mVarA4.s(-1390038514);
            } else {
                mVarA4.s(-1390038513);
                m218StyledTextBlockUvT535Q(description, function3, null, 0, 0.0f, mVarA4, (i4 >> 12) & 112, 28);
                Unit unit3 = Unit.INSTANCE;
            }
            mVarA4.q();
            l3.a(i3.i(aVar3, e3.e.a(R.dimen.extension_screen_button_top_margin, mVarA4, 0)), mVarA4, 0);
            if (cBConditions != null) {
                title = "";
            } else {
                title = "";
            }
            String str3 = title;
            if (extensionButtonState == ExtensionButtonState.ENABLED) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((i4 & 57344) == 16384) {
                z3 = true;
            } else {
                z3 = false;
            }
            zP = z3 | mVarA4.P(cBAnalytics);
            objN = mVarA4.N();
            if (zP) {
                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.extension.ui.o
                    public final Object invoke() {
                        return ExtensionScreenKt.ExtensionBody$lambda$0$0$1$0(function1, cBAnalytics);
                    }
                };
                mVarA4.G(objN);
            } else {
                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.extension.ui.o
                    public final Object invoke() {
                        return ExtensionScreenKt.ExtensionBody$lambda$0$0$1$0(function1, cBAnalytics);
                    }
                };
                mVarA4.G(objN);
            }
            ExtensionButton(str3, z2, (Function0) objN, null, mVarA4, 0, 8);
            mVarA4 = mVarA4;
            mVarA4.i();
            androidx.compose.foundation.layout.q.b(androidx.compose.foundation.h.d(i3.i(i3.h(aVar3, 0.0f, 1, (Object) null), x3.h.h(3)), e3.a.a(R.color.extension_screen_split_screen_shadow, mVarA4, 0), (x1) null, 2, (Object) null), mVarA4, 0);
            if (cBConditions != null) {
                definition = cBConditions.getDefinition();
            } else {
                definition = null;
            }
            if (definition == null) {
                mVarA4.s(-1357630372);
            } else {
                mVarA4.s(-1357630371);
                androidx.compose.ui.e eVarI2 = l2.i(p2.n(androidx.compose.foundation.h.d(f0.c(g0Var, i3.h(aVar3, 0.0f, 1, (Object) null), 1.0f, false, 2, (Object) null), e3.a.a(R.color.extension_screen_definition_background, mVarA4, 0), (x1) null, 2, (Object) null), e3.e.a(R.dimen.extension_screen_padding_definition, mVarA4, 0)), l2.d(0, mVarA4, 0, 1), false, (w0) null, false, 14, (Object) null);
                d0 d0VarA6 = c0.a(jVar.k(), aVar.k(), mVarA4, 0);
                iHashCode3 = Long.hashCode(n1.h.b(mVarA4, 0));
                i0 i0VarF6 = mVarA4.f();
                androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA4, eVarI2);
                function0A3 = aVar2.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A3);
                } else {
                    mVarA4.g();
                }
                mVarA3 = z4.a(mVarA4);
                z4.b(mVarA3, d0VarA6, aVar2.e());
                z4.b(mVarA3, i0VarF6, aVar2.g());
                function2B3 = aVar2.b();
                if (mVarA3.z()) {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                } else {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                }
                z4.b(mVarA3, eVarE6, aVar2.f());
                m218StyledTextBlockUvT535Q(definition, function2, null, u3.j.b.c(), 2.0f, mVarA4, ((i4 >> 12) & 112) | 24576, 4);
                mVarA4.i();
                Unit unit4 = Unit.INSTANCE;
            }
            mVarA4.q();
            mVarA4.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA4.n();
            eVar3 = eVar2;
        }
        w3VarC = mVarA4.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.extension.ui.t
                public final Object invoke(Object obj, Object obj2) {
                    return ExtensionScreenKt.ExtensionBody$lambda$1(str, cBConditions, extensionButtonState, cBAnalytics, function1, function2, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExtensionBody$lambda$0$0$1$0(Function1 function1, CBAnalytics cBAnalytics) {
        function1.invoke(cBAnalytics);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExtensionBody$lambda$1(String str, CBConditions cBConditions, ExtensionButtonState extensionButtonState, CBAnalytics cBAnalytics, Function1 function1, Function1 function2, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        ExtensionBody(str, cBConditions, extensionButtonState, cBAnalytics, function1, function2, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0086  */
    /* JADX WARN: Code duplicated, block: B:50:0x0096  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:61:0x015e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0164  */
    /* JADX WARN: Code duplicated, block: B:66:0x016f  */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    private static final void ExtensionButton(final String str, final boolean z, final Function0<Unit> function0, androidx.compose.ui.e eVar, n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        boolean z2;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        long jA;
        final String str2;
        boolean zChanged;
        Object objN;
        n1.m mVarA = mVar.A(-589656918);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.t(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function0) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                eVar2 = eVar;
                i3 |= mVarA.changed(eVar2) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (mVarA.e(z2, i3 & 1)) {
                if (i4 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-589656918, i3, -1, "com.disney.wdpro.photopasslib.extension.ui.ExtensionButton (ExtensionScreen.kt:229)");
                }
                if (z) {
                    mVarA.s(-52844311);
                    jA = e3.a.a(R.color.blue_650, mVarA, 0);
                    mVarA.q();
                } else {
                    mVarA.s(-52791208);
                    jA = e3.a.a(R.color.extension_screen_disabled, mVarA, 0);
                    mVarA.q();
                }
                if (z) {
                    mVarA.s(-52679484);
                    mVarA.q();
                    str2 = str;
                } else {
                    mVarA.s(-52651181);
                    str2 = String.format(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.extension_button_disabled, mVarA, 0)), Arrays.copyOf(new Object[]{str}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    mVarA.q();
                }
                androidx.compose.ui.e eVarI = i3.i(i3.h(eVar4, 0.0f, 1, (Object) null), e3.e.a(R.dimen.extension_screen_button_height, mVarA, 0));
                zChanged = mVarA.changed(str2);
                objN = mVarA.N();
                if (zChanged || objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.photopasslib.extension.ui.q
                        public final Object invoke(Object obj) {
                            return ExtensionScreenKt.ExtensionButton$lambda$0$0(str2, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                int i5 = i3;
                androidx.compose.ui.e eVar5 = eVar4;
                long j = jA;
                y0.f(function0, g3.u.f(eVarI, false, (Function1) objN, 1, (Object) null), z, o0.h.d(e3.e.a(R.dimen.background_btn_rounded_corner_radius, mVarA, 0)), r0.a.b(j, 0L, j, 0L, mVarA, r0.r << 12, 10), (s0) null, (androidx.compose.foundation.t) null, (s2) null, (f0.m) null, v1.v.e(-17013606, true, new Function3() { // from class: com.disney.wdpro.photopasslib.extension.ui.r
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return ExtensionScreenKt.ExtensionButton$lambda$1(str, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, ((i5 >> 6) & 14) | 805306368 | ((i5 << 3) & 896), 480);
                mVar2 = mVarA;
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
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.extension.ui.s
                    public final Object invoke(Object obj, Object obj2) {
                        return ExtensionScreenKt.ExtensionButton$lambda$2(str, z, function0, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        eVar2 = eVar;
        if ((i3 & 1171) != 1170) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (mVarA.e(z2, i3 & 1)) {
            if (i4 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (n1.w.P()) {
                n1.w.Y(-589656918, i3, -1, "com.disney.wdpro.photopasslib.extension.ui.ExtensionButton (ExtensionScreen.kt:229)");
            }
            if (z) {
                mVarA.s(-52844311);
                jA = e3.a.a(R.color.blue_650, mVarA, 0);
                mVarA.q();
            } else {
                mVarA.s(-52791208);
                jA = e3.a.a(R.color.extension_screen_disabled, mVarA, 0);
                mVarA.q();
            }
            if (z) {
                mVarA.s(-52679484);
                mVarA.q();
                str2 = str;
            } else {
                mVarA.s(-52651181);
                str2 = String.format(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.extension_button_disabled, mVarA, 0)), Arrays.copyOf(new Object[]{str}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                mVarA.q();
            }
            androidx.compose.ui.e eVarI2 = i3.i(i3.h(eVar4, 0.0f, 1, (Object) null), e3.e.a(R.dimen.extension_screen_button_height, mVarA, 0));
            zChanged = mVarA.changed(str2);
            objN = mVarA.N();
            if (zChanged) {
                objN = new Function1() { // from class: com.disney.wdpro.photopasslib.extension.ui.q
                    public final Object invoke(Object obj) {
                        return ExtensionScreenKt.ExtensionButton$lambda$0$0(str2, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            } else {
                objN = new Function1() { // from class: com.disney.wdpro.photopasslib.extension.ui.q
                    public final Object invoke(Object obj) {
                        return ExtensionScreenKt.ExtensionButton$lambda$0$0(str2, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            int i6 = i3;
            androidx.compose.ui.e eVar6 = eVar4;
            long j2 = jA;
            y0.f(function0, g3.u.f(eVarI2, false, (Function1) objN, 1, (Object) null), z, o0.h.d(e3.e.a(R.dimen.background_btn_rounded_corner_radius, mVarA, 0)), r0.a.b(j2, 0L, j2, 0L, mVarA, r0.r << 12, 10), (s0) null, (androidx.compose.foundation.t) null, (s2) null, (f0.m) null, v1.v.e(-17013606, true, new Function3() { // from class: com.disney.wdpro.photopasslib.extension.ui.r
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ExtensionScreenKt.ExtensionButton$lambda$1(str, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, ((i6 >> 6) & 14) | 805306368 | ((i6 << 3) & 896), 480);
            mVar2 = mVarA;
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
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.extension.ui.s
                public final Object invoke(Object obj, Object obj2) {
                    return ExtensionScreenKt.ExtensionButton$lambda$2(str, z, function0, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExtensionButton$lambda$0$0(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExtensionButton$lambda$1(String str, f3 f3Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$Button");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-17013606, i, -1, "com.disney.wdpro.photopasslib.extension.ui.ExtensionButton.<anonymous> (ExtensionScreen.kt:255)");
            }
            jg.j(str, (androidx.compose.ui.e) null, androidx.compose.ui.graphics.i0.b.k(), (p0.i3) null, PhotoPassTheme.INSTANCE.getTypography(mVar, 6).mo445getButtonMediumXSAIIZE(), (n3.z) null, (e0) null, n3.n.c(new n3.l[]{n3.t.b(R.font.twdc_font_heavy, (e0) null, 0, 0, 14, (Object) null)}), 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVar, 384, 0, 261994);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExtensionButton$lambda$2(String str, boolean z, Function0 function0, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        ExtensionButton(str, z, function0, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:100:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:103:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:108:0x020f  */
    /* JADX WARN: Code duplicated, block: B:111:0x021b  */
    /* JADX WARN: Code duplicated, block: B:112:0x021f  */
    /* JADX WARN: Code duplicated, block: B:117:0x024c  */
    /* JADX WARN: Code duplicated, block: B:120:0x028f  */
    /* JADX WARN: Code duplicated, block: B:121:0x029c  */
    /* JADX WARN: Code duplicated, block: B:123:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:124:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:126:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:130:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:132:0x02da  */
    /* JADX WARN: Code duplicated, block: B:136:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:138:0x0303  */
    /* JADX WARN: Code duplicated, block: B:140:0x0312  */
    /* JADX WARN: Code duplicated, block: B:143:0x031f  */
    /* JADX WARN: Code duplicated, block: B:144:0x0338 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:80:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:83:0x010b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0121  */
    /* JADX WARN: Code duplicated, block: B:88:0x0155  */
    /* JADX WARN: Code duplicated, block: B:91:0x0161  */
    /* JADX WARN: Code duplicated, block: B:92:0x0165  */
    /* JADX WARN: Code duplicated, block: B:97:0x0192  */
    public static final void ExtensionScreen(@Nullable final ExtensionScreenUiData extensionScreenUiData, @NotNull final com.disney.wdpro.photopasscommons.ext.m<ExtensionEligibility> mVar, @Nullable final com.disney.wdpro.photopasscommons.ext.m<? extends RedemptionResult> mVar2, @NotNull final String str, @NotNull final Function0<Unit> function0, @NotNull final Function1<? super CBAnalytics, Unit> function1, @NotNull final Function1<? super CBLinkedText, Unit> function2, @NotNull final Function1<? super ExtensionEligibility, ? extends Pair<CBConditions, ? extends ExtensionButtonState>> function3, @Nullable androidx.compose.ui.e eVar, @Nullable n1.m mVar3, final int i, final int i2) throws NoWhenBranchMatchedException {
        int i3;
        androidx.compose.ui.e eVar2;
        boolean z;
        com.disney.wdpro.photopasscommons.ext.m<ExtensionEligibility> mVar4;
        Function1<? super ExtensionEligibility, ? extends Pair<CBConditions, ? extends ExtensionButtonState>> function4;
        n1.m mVar5;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        Function2 function5;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        String header;
        Object objN;
        int iHashCode2;
        Function0 function0A2;
        n1.m mVarA2;
        Function2 function2B2;
        Intrinsics.checkNotNullParameter(mVar, "eligibilityState");
        Intrinsics.checkNotNullParameter(str, "toolbarTitle");
        Intrinsics.checkNotNullParameter(function0, "onBackClick");
        Intrinsics.checkNotNullParameter(function1, "onApplyExtension");
        Intrinsics.checkNotNullParameter(function2, "onLinkedTextClick");
        Intrinsics.checkNotNullParameter(function3, "resolveCondition");
        n1.m mVarA3 = mVar3.A(-1090705738);
        if ((i & 6) == 0) {
            i3 = (mVarA3.P(extensionScreenUiData) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA3.P(mVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA3.P(mVar2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA3.changed(str) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= mVarA3.P(function0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= mVarA3.P(function1) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= mVarA3.P(function2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= mVarA3.P(function3) ? 8388608 : 4194304;
        }
        int i4 = i2 & 256;
        if (i4 == 0) {
            if ((100663296 & i) == 0) {
                eVar2 = eVar;
                i3 |= mVarA3.changed(eVar2) ? 67108864 : 33554432;
            }
            if ((i3 & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA3.e(z, i3 & 1)) {
                if (i4 != 0) {
                    eVar2 = androidx.compose.ui.e.a;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1090705738, i3, -1, "com.disney.wdpro.photopasslib.extension.ui.ExtensionScreen (ExtensionScreen.kt:76)");
                }
                if (mVar2 instanceof com.disney.wdpro.photopasscommons.ext.m.b) {
                    mVarA3.s(-1786491151);
                    androidx.compose.ui.e eVarF = i3.f(eVar2, 0.0f, 1, (Object) null);
                    objN = mVarA3.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.photopasslib.extension.ui.u
                            public final Object invoke(Object obj) {
                                return ExtensionScreenKt.ExtensionScreen$lambda$0$0((g3.g0) obj);
                            }
                        };
                        mVarA3.G(objN);
                    }
                    androidx.compose.ui.e eVarF2 = g3.u.f(eVarF, false, (Function1) objN, 1, (Object) null);
                    d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.e(), false);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                    i0 i0VarF = mVarA3.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA3, eVarF2);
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
                    z4.b(mVarA2, d0VarI, aVar.e());
                    z4.b(mVarA2, i0VarF, aVar.g());
                    function2B2 = aVar.b();
                    if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE, aVar.f());
                    androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                    LoaderKt.DisneyLoader(mVarA3, 0);
                    mVarA3.i();
                    mVarA3.q();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    w3VarC = mVarA3.C();
                    if (w3VarC != null) {
                        return;
                    }
                    final androidx.compose.ui.e eVar4 = eVar2;
                    function5 = new Function2() { // from class: com.disney.wdpro.photopasslib.extension.ui.v
                        public final Object invoke(Object obj, Object obj2) {
                            return ExtensionScreenKt.ExtensionScreen$lambda$2(extensionScreenUiData, mVar, mVar2, str, function0, function1, function2, function3, eVar4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    };
                } else {
                    mVar4 = mVar;
                    function4 = function3;
                    mVarA3.s(-1790064180);
                    mVarA3.q();
                    androidx.compose.ui.e eVarF3 = i3.f(eVar2, 0.0f, 1, (Object) null);
                    d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                    i0 i0VarF2 = mVarA3.f();
                    androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA3, eVarF3);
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
                    z4.b(mVarA, d0VarA, aVar2.e());
                    z4.b(mVarA, i0VarF2, aVar2.g());
                    function2B = aVar2.b();
                    if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE2, aVar2.f());
                    g0 g0Var = g0.a;
                    ExtensionToolbar(str, function0, null, mVarA3, (i3 >> 9) & 126, 4);
                    mVar5 = mVarA3;
                    f6.c((androidx.compose.ui.e) null, x3.h.h(2), e3.a.a(R.color.pp_divider_header_color, mVar5, 0), mVar5, 48, 1);
                    if (mVar4 instanceof com.disney.wdpro.photopasscommons.ext.m.b) {
                        mVar5.s(76705914);
                        LoaderKt.DisneyLoader(mVar5, 0);
                        mVar5.q();
                    } else if (mVar4 instanceof com.disney.wdpro.photopasscommons.ext.m.a) {
                        mVar5.s(-1917027478);
                        mVar5.q();
                    } else {
                        if (mVar4 instanceof com.disney.wdpro.photopasscommons.ext.m.c) {
                            mVar5.s(76704379);
                            mVar5.q();
                            throw new NoWhenBranchMatchedException();
                        }
                        mVar5.s(-1916927162);
                        Pair pair = (Pair) function4.invoke(((com.disney.wdpro.photopasscommons.ext.m.c) mVar4).a());
                        CBConditions cBConditions = (CBConditions) pair.component1();
                        ExtensionButtonState extensionButtonState = (ExtensionButtonState) pair.component2();
                        if (extensionScreenUiData != null || (header = extensionScreenUiData.getHeader()) == null) {
                            header = "";
                        }
                        ExtensionBody(header, cBConditions, extensionButtonState, extensionScreenUiData != null ? extensionScreenUiData.getScreenAnalytics() : null, function1, function2, null, mVar5, (i3 >> 3) & 516096, 64);
                        mVar5 = mVar5;
                        mVar5.q();
                    }
                    mVar5.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                }
                w3VarC.a(function5);
            }
            mVar4 = mVar;
            function4 = function3;
            mVar5 = mVarA3;
            mVar5.n();
            eVar3 = eVar2;
            w3VarC = mVar5.C();
            if (w3VarC != null) {
                final com.disney.wdpro.photopasscommons.ext.m<ExtensionEligibility> mVar6 = mVar4;
                final Function1<? super ExtensionEligibility, ? extends Pair<CBConditions, ? extends ExtensionButtonState>> function6 = function4;
                function5 = new Function2() { // from class: com.disney.wdpro.photopasslib.extension.ui.w
                    public final Object invoke(Object obj, Object obj2) {
                        return ExtensionScreenKt.ExtensionScreen$lambda$4(extensionScreenUiData, mVar6, mVar2, str, function0, function1, function2, function6, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                };
                w3VarC.a(function5);
            }
        }
        i3 |= 100663296;
        eVar2 = eVar;
        if ((i3 & 38347923) != 38347922) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA3.e(z, i3 & 1)) {
            if (i4 != 0) {
                eVar2 = androidx.compose.ui.e.a;
            }
            if (n1.w.P()) {
                n1.w.Y(-1090705738, i3, -1, "com.disney.wdpro.photopasslib.extension.ui.ExtensionScreen (ExtensionScreen.kt:76)");
            }
            if (mVar2 instanceof com.disney.wdpro.photopasscommons.ext.m.b) {
                mVarA3.s(-1786491151);
                androidx.compose.ui.e eVarF4 = i3.f(eVar2, 0.0f, 1, (Object) null);
                objN = mVarA3.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.photopasslib.extension.ui.u
                        public final Object invoke(Object obj) {
                            return ExtensionScreenKt.ExtensionScreen$lambda$0$0((g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN);
                }
                androidx.compose.ui.e eVarF5 = g3.u.f(eVarF4, false, (Function1) objN, 1, (Object) null);
                d0 d0VarI2 = androidx.compose.foundation.layout.q.i(b2.e.a.e(), false);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                i0 i0VarF3 = mVarA3.f();
                androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA3, eVarF5);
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
                z4.b(mVarA2, d0VarI2, aVar3.e());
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
                androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.a;
                LoaderKt.DisneyLoader(mVarA3, 0);
                mVarA3.i();
                mVarA3.q();
                if (n1.w.P()) {
                    n1.w.X();
                }
                w3VarC = mVarA3.C();
                if (w3VarC != null) {
                    return;
                }
                final androidx.compose.ui.e eVar5 = eVar2;
                function5 = new Function2() { // from class: com.disney.wdpro.photopasslib.extension.ui.v
                    public final Object invoke(Object obj, Object obj2) {
                        return ExtensionScreenKt.ExtensionScreen$lambda$2(extensionScreenUiData, mVar, mVar2, str, function0, function1, function2, function3, eVar5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                };
            } else {
                mVar4 = mVar;
                function4 = function3;
                mVarA3.s(-1790064180);
                mVarA3.q();
                androidx.compose.ui.e eVarF6 = i3.f(eVar2, 0.0f, 1, (Object) null);
                d0 d0VarA2 = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA3, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                i0 i0VarF4 = mVarA3.f();
                androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA3, eVarF6);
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
                z4.b(mVarA, d0VarA2, aVar4.e());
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
                g0 g0Var2 = g0.a;
                ExtensionToolbar(str, function0, null, mVarA3, (i3 >> 9) & 126, 4);
                mVar5 = mVarA3;
                f6.c((androidx.compose.ui.e) null, x3.h.h(2), e3.a.a(R.color.pp_divider_header_color, mVar5, 0), mVar5, 48, 1);
                if (mVar4 instanceof com.disney.wdpro.photopasscommons.ext.m.b) {
                    mVar5.s(76705914);
                    LoaderKt.DisneyLoader(mVar5, 0);
                    mVar5.q();
                } else if (mVar4 instanceof com.disney.wdpro.photopasscommons.ext.m.a) {
                    mVar5.s(-1917027478);
                    mVar5.q();
                } else {
                    if (mVar4 instanceof com.disney.wdpro.photopasscommons.ext.m.c) {
                        mVar5.s(76704379);
                        mVar5.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVar5.s(-1916927162);
                    Pair pair2 = (Pair) function4.invoke(((com.disney.wdpro.photopasscommons.ext.m.c) mVar4).a());
                    CBConditions cBConditions2 = (CBConditions) pair2.component1();
                    ExtensionButtonState extensionButtonState2 = (ExtensionButtonState) pair2.component2();
                    if (extensionScreenUiData != null) {
                        header = "";
                    } else {
                        header = "";
                    }
                    ExtensionBody(header, cBConditions2, extensionButtonState2, extensionScreenUiData != null ? extensionScreenUiData.getScreenAnalytics() : null, function1, function2, null, mVar5, (i3 >> 3) & 516096, 64);
                    mVar5 = mVar5;
                    mVar5.q();
                }
                mVar5.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
            }
            w3VarC.a(function5);
        }
        mVar4 = mVar;
        function4 = function3;
        mVar5 = mVarA3;
        mVar5.n();
        eVar3 = eVar2;
        w3VarC = mVar5.C();
        if (w3VarC != null) {
            final com.disney.wdpro.photopasscommons.ext.m mVar7 = mVar4;
            final Function1 function7 = function4;
            function5 = new Function2() { // from class: com.disney.wdpro.photopasslib.extension.ui.w
                public final Object invoke(Object obj, Object obj2) {
                    return ExtensionScreenKt.ExtensionScreen$lambda$4(extensionScreenUiData, mVar7, mVar2, str, function0, function1, function2, function7, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            };
            w3VarC.a(function5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExtensionScreen$lambda$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, "");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit ExtensionScreen$lambda$2(ExtensionScreenUiData extensionScreenUiData, com.disney.wdpro.photopasscommons.ext.m mVar, com.disney.wdpro.photopasscommons.ext.m mVar2, String str, Function0 function0, Function1 function1, Function1 function2, Function1 function3, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar3, int i3) throws NoWhenBranchMatchedException {
        ExtensionScreen(extensionScreenUiData, mVar, mVar2, str, function0, function1, function2, function3, eVar, mVar3, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit ExtensionScreen$lambda$4(ExtensionScreenUiData extensionScreenUiData, com.disney.wdpro.photopasscommons.ext.m mVar, com.disney.wdpro.photopasscommons.ext.m mVar2, String str, Function0 function0, Function1 function1, Function1 function2, Function1 function3, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar3, int i3) throws NoWhenBranchMatchedException {
        ExtensionScreen(extensionScreenUiData, mVar, mVar2, str, function0, function1, function2, function3, eVar, mVar3, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void ExtensionScreenPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-1631189790);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1631189790, i, -1, "com.disney.wdpro.photopasslib.extension.ui.ExtensionScreenPreview (ExtensionScreen.kt:355)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$ExtensionScreenKt.INSTANCE.getLambda$609829783$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.extension.ui.p
                public final Object invoke(Object obj, Object obj2) {
                    return ExtensionScreenKt.ExtensionScreenPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExtensionScreenPreview$lambda$0(int i, n1.m mVar, int i2) {
        ExtensionScreenPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0061  */
    /* JADX WARN: Code duplicated, block: B:36:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:54:0x015a  */
    /* JADX WARN: Code duplicated, block: B:57:0x019a  */
    /* JADX WARN: Code duplicated, block: B:58:0x019e  */
    /* JADX WARN: Code duplicated, block: B:61:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    private static final void ExtensionToolbar(final String str, final Function0<Unit> function0, androidx.compose.ui.e eVar, n1.m mVar, final int i, final int i2) {
        String str2;
        int i3;
        androidx.compose.ui.e eVar2;
        boolean z;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        Object objN;
        n1.m mVarA2 = mVar.A(1839970381);
        if ((i & 6) == 0) {
            str2 = str;
            i3 = (mVarA2.changed(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA2.P(function0) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                eVar2 = eVar;
                i3 |= mVarA2.changed(eVar2) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i4 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (n1.w.P()) {
                    n1.w.Y(1839970381, i3, -1, "com.disney.wdpro.photopasslib.extension.ui.ExtensionToolbar (ExtensionScreen.kt:113)");
                }
                androidx.compose.ui.e eVarI = i3.i(i3.h(eVar3, 0.0f, 1, (Object) null), e3.e.a(R.dimen.pp_toolbar_height, mVarA2, 0));
                b2.e.a aVar = b2.e.a;
                d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar.e(), false);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarI);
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
                z4.b(mVarA, d0VarI, aVar2.e());
                z4.b(mVarA, i0VarF, aVar2.g());
                function2B = aVar2.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar2.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.a;
                l7.c(function0, wVar.h(aVar3, aVar.h()), false, (h7) null, (f0.m) null, (x1) null, ComposableSingletons$ExtensionScreenKt.INSTANCE.m217getLambda$1663126487$photopass_release(), mVarA2, ((i3 >> 3) & 14) | 1572864, 60);
                n3.m mVarC = n3.n.c(new n3.l[]{n3.t.b(R.font.twdc_font_black_900, (e0) null, 0, 0, 14, (Object) null)});
                long jMo451getTitleLargeXSAIIZE = PhotoPassTheme.INSTANCE.getTypography(mVarA2, 6).mo451getTitleLargeXSAIIZE();
                long jA = e3.a.a(R.color.text_dark_blue, mVarA2, 0);
                int iA = u3.j.b.a();
                objN = mVarA2.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.photopasslib.extension.ui.x
                        public final Object invoke(Object obj) {
                            return ExtensionScreenKt.ExtensionToolbar$lambda$0$0$0((g3.g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                mVar2 = mVarA2;
                jg.j(str2, g3.u.f(aVar3, false, (Function1) objN, 1, (Object) null), jA, (p0.i3) null, jMo451getTitleLargeXSAIIZE, (n3.z) null, (e0) null, mVarC, 0L, (u3.k) null, u3.j.h(iA), 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVar2, i3 & 14, 0, 260968);
                mVar2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
            } else {
                mVar2 = mVarA2;
                mVar2.n();
                eVar3 = eVar2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.extension.ui.y
                    public final Object invoke(Object obj, Object obj2) {
                        return ExtensionScreenKt.ExtensionToolbar$lambda$1(str, function0, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
        if (mVarA2.e(z, i3 & 1)) {
            if (i4 != 0) {
                eVar3 = androidx.compose.ui.e.a;
            } else {
                eVar3 = eVar2;
            }
            if (n1.w.P()) {
                n1.w.Y(1839970381, i3, -1, "com.disney.wdpro.photopasslib.extension.ui.ExtensionToolbar (ExtensionScreen.kt:113)");
            }
            androidx.compose.ui.e eVarI2 = i3.i(i3.h(eVar3, 0.0f, 1, (Object) null), e3.e.a(R.dimen.pp_toolbar_height, mVarA2, 0));
            b2.e.a aVar4 = b2.e.a;
            d0 d0VarI2 = androidx.compose.foundation.layout.q.i(aVar4.e(), false);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarI2);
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
            z4.b(mVarA, d0VarI2, aVar5.e());
            z4.b(mVarA, i0VarF2, aVar5.g());
            function2B = aVar5.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE2, aVar5.f());
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.a;
            androidx.compose.ui.e.a aVar6 = androidx.compose.ui.e.a;
            l7.c(function0, wVar2.h(aVar6, aVar4.h()), false, (h7) null, (f0.m) null, (x1) null, ComposableSingletons$ExtensionScreenKt.INSTANCE.m217getLambda$1663126487$photopass_release(), mVarA2, ((i3 >> 3) & 14) | 1572864, 60);
            n3.m mVarC2 = n3.n.c(new n3.l[]{n3.t.b(R.font.twdc_font_black_900, (e0) null, 0, 0, 14, (Object) null)});
            long jMo451getTitleLargeXSAIIZE2 = PhotoPassTheme.INSTANCE.getTypography(mVarA2, 6).mo451getTitleLargeXSAIIZE();
            long jA2 = e3.a.a(R.color.text_dark_blue, mVarA2, 0);
            int iA2 = u3.j.b.a();
            objN = mVarA2.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.photopasslib.extension.ui.x
                    public final Object invoke(Object obj) {
                        return ExtensionScreenKt.ExtensionToolbar$lambda$0$0$0((g3.g0) obj);
                    }
                };
                mVarA2.G(objN);
            }
            mVar2 = mVarA2;
            jg.j(str2, g3.u.f(aVar6, false, (Function1) objN, 1, (Object) null), jA2, (p0.i3) null, jMo451getTitleLargeXSAIIZE2, (n3.z) null, (e0) null, mVarC2, 0L, (u3.k) null, u3.j.h(iA2), 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVar2, i3 & 14, 0, 260968);
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA2;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.extension.ui.y
                public final Object invoke(Object obj, Object obj2) {
                    return ExtensionScreenKt.ExtensionToolbar$lambda$1(str, function0, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExtensionToolbar$lambda$0$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.u(g0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExtensionToolbar$lambda$1(String str, Function0 function0, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        ExtensionToolbar(str, function0, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:105:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:107:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:110:0x0200  */
    /* JADX WARN: Code duplicated, block: B:112:0x0209  */
    /* JADX WARN: Code duplicated, block: B:115:0x0216  */
    /* JADX WARN: Code duplicated, block: B:116:0x0224 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0053  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:35:0x005e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x006a  */
    /* JADX WARN: Code duplicated, block: B:43:0x006e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0076  */
    /* JADX WARN: Code duplicated, block: B:46:0x0079  */
    /* JADX WARN: Code duplicated, block: B:49:0x007f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:53:0x008b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0094  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:84:0x0101  */
    /* JADX WARN: Code duplicated, block: B:86:0x0107  */
    /* JADX WARN: Code duplicated, block: B:89:0x0110  */
    /* JADX WARN: Code duplicated, block: B:92:0x011d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0128  */
    /* JADX WARN: Code duplicated, block: B:95:0x0135  */
    /* JADX WARN: Code duplicated, block: B:97:0x0138  */
    /* JADX WARN: Code duplicated, block: B:99:0x014f  */
    /* JADX INFO: renamed from: StyledTextBlock-UvT535Q, reason: not valid java name */
    private static final void m218StyledTextBlockUvT535Q(final CBCustomizableText cBCustomizableText, final Function1<? super CBLinkedText, Unit> function1, androidx.compose.ui.e eVar, int i, float f, n1.m mVar, final int i2, final int i3) {
        int i4;
        androidx.compose.ui.e eVar2;
        int iF;
        float f2;
        boolean z;
        final CBCustomizableText cBCustomizableText2;
        final androidx.compose.ui.e eVar3;
        final int i5;
        final float f3;
        w3 w3VarC;
        Function2 function2;
        androidx.compose.ui.e eVar4;
        int i6;
        final androidx.compose.ui.e eVar5;
        int i7;
        final float fA;
        String text;
        Float size;
        x3.v vVarB;
        long jL;
        final j3.e eVarBuildStyledAnnotatedString;
        boolean zChanged;
        Object objN;
        n1.m mVarA = mVar.A(-1319539322);
        if ((i2 & 6) == 0) {
            i4 = (mVarA.P(cBCustomizableText) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i8 = 32;
        if ((i2 & 48) == 0) {
            i4 |= mVarA.P(function1) ? 32 : 16;
        }
        int i9 = i3 & 4;
        if (i9 == 0) {
            if ((i2 & 384) == 0) {
                eVar2 = eVar;
                i4 |= mVarA.changed(eVar2) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                if ((i3 & 8) == 0) {
                    iF = i;
                    int i10 = mVarA.w(iF) ? 2048 : 1024;
                    i4 |= i10;
                } else {
                    iF = i;
                }
                i4 |= i10;
            } else {
                iF = i;
            }
            if ((i2 & 24576) == 0) {
                if ((i3 & 16) == 0) {
                    f2 = f;
                    int i11 = mVarA.u(f2) ? 16384 : 8192;
                    i4 |= i11;
                } else {
                    f2 = f;
                }
                i4 |= i11;
            } else {
                f2 = f;
            }
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i4 & 1)) {
                mVarA.Q();
                if ((i2 & 1) != 0 || mVarA.p()) {
                    if (i9 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i3 & 8) != 0) {
                        i4 &= -7169;
                        iF = u3.j.b.f();
                    }
                    if ((i3 & 16) != 0) {
                        androidx.compose.ui.e eVar6 = eVar4;
                        i6 = i4 & (-57345);
                        eVar5 = eVar6;
                        i8 = 32;
                        fA = e3.e.a(R.dimen.extension_screen_details_line_spacing, mVarA, 0);
                        i7 = iF;
                    } else {
                        androidx.compose.ui.e eVar7 = eVar4;
                        i6 = i4;
                        eVar5 = eVar7;
                        i7 = iF;
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(-1319539322, i6, -1, "com.disney.wdpro.photopasslib.extension.ui.StyledTextBlock (ExtensionScreen.kt:275)");
                    }
                    text = cBCustomizableText.getText();
                    if (text == null) {
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        w3VarC = mVarA.C();
                        if (w3VarC == null) {
                            return;
                        }
                        final int i12 = i7;
                        function2 = new Function2() { // from class: com.disney.wdpro.photopasslib.extension.ui.z
                            public final Object invoke(Object obj, Object obj2) {
                                return ExtensionScreenKt.StyledTextBlock_UvT535Q$lambda$0(cBCustomizableText, function1, eVar5, i12, fA, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        };
                    } else {
                        cBCustomizableText2 = cBCustomizableText;
                        androidx.compose.ui.e eVar8 = eVar5;
                        float f4 = fA;
                        size = cBCustomizableText2.getSize();
                        if (size != null) {
                            vVarB = x3.v.b(x3.w.h(size.floatValue()));
                        } else {
                            vVarB = null;
                        }
                        if (vVarB == null) {
                            mVarA.s(-1061922861);
                            jL = PhotoPassTheme.INSTANCE.getTypography(mVarA, 6).mo448getContentMediumXSAIIZE();
                            mVarA.q();
                        } else {
                            mVarA.s(-1061924566);
                            mVarA.q();
                            jL = vVarB.l();
                        }
                        long j = jL;
                        eVarBuildStyledAnnotatedString = buildStyledAnnotatedString(text, cBCustomizableText2, resolveSpanStyle(cBCustomizableText2.getStyle()), mVarA, (i6 << 3) & 112);
                        g3 g3Var = new g3(e3.a.a(R.color.hyperion_slate_900, mVarA, 0), j, (e0) null, (n3.z) null, (n3.a0) null, n3.n.c(new n3.l[]{n3.t.b(R.font.twdc_font_light, (e0) null, 0, 0, 14, (Object) null)}), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, i7, 0, x3.w.h(x3.v.h(j) + f4), (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16613340, (DefaultConstructorMarker) null);
                        zChanged = mVarA.changed(eVarBuildStyledAnnotatedString) | mVarA.P(cBCustomizableText2) | ((i6 & 112) == i8);
                        objN = mVarA.N();
                        if (zChanged || objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.photopasslib.extension.ui.a0
                                public final Object invoke(Object obj) {
                                    return ExtensionScreenKt.StyledTextBlock_UvT535Q$lambda$1$0(eVarBuildStyledAnnotatedString, cBCustomizableText2, function1, ((Integer) obj).intValue());
                                }
                            };
                            mVarA.G(objN);
                        }
                        p0.r0.d(eVarBuildStyledAnnotatedString, eVar8, g3Var, false, 0, 0, (Function1) null, (Function1) objN, mVarA, (i6 >> 3) & 112, 120);
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        eVar3 = eVar8;
                        i5 = i7;
                        f3 = f4;
                    }
                    w3VarC.a(function2);
                }
                mVarA.n();
                if ((i3 & 8) != 0) {
                    i4 &= -7169;
                }
                if ((i3 & 16) != 0) {
                    i4 &= -57345;
                }
                i6 = i4;
                eVar5 = eVar2;
                i7 = iF;
                fA = f2;
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(-1319539322, i6, -1, "com.disney.wdpro.photopasslib.extension.ui.StyledTextBlock (ExtensionScreen.kt:275)");
                }
                text = cBCustomizableText.getText();
                if (text == null) {
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC == null) {
                        return;
                    }
                    final int i13 = i7;
                    function2 = new Function2() { // from class: com.disney.wdpro.photopasslib.extension.ui.z
                        public final Object invoke(Object obj, Object obj2) {
                            return ExtensionScreenKt.StyledTextBlock_UvT535Q$lambda$0(cBCustomizableText, function1, eVar5, i13, fA, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    };
                } else {
                    cBCustomizableText2 = cBCustomizableText;
                    androidx.compose.ui.e eVar9 = eVar5;
                    float f5 = fA;
                    size = cBCustomizableText2.getSize();
                    if (size != null) {
                        vVarB = x3.v.b(x3.w.h(size.floatValue()));
                    } else {
                        vVarB = null;
                    }
                    if (vVarB == null) {
                        mVarA.s(-1061922861);
                        jL = PhotoPassTheme.INSTANCE.getTypography(mVarA, 6).mo448getContentMediumXSAIIZE();
                        mVarA.q();
                    } else {
                        mVarA.s(-1061924566);
                        mVarA.q();
                        jL = vVarB.l();
                    }
                    long j2 = jL;
                    eVarBuildStyledAnnotatedString = buildStyledAnnotatedString(text, cBCustomizableText2, resolveSpanStyle(cBCustomizableText2.getStyle()), mVarA, (i6 << 3) & 112);
                    g3 g3Var2 = new g3(e3.a.a(R.color.hyperion_slate_900, mVarA, 0), j2, (e0) null, (n3.z) null, (n3.a0) null, n3.n.c(new n3.l[]{n3.t.b(R.font.twdc_font_light, (e0) null, 0, 0, 14, (Object) null)}), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, i7, 0, x3.w.h(x3.v.h(j2) + f5), (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16613340, (DefaultConstructorMarker) null);
                    zChanged = mVarA.changed(eVarBuildStyledAnnotatedString) | mVarA.P(cBCustomizableText2) | ((i6 & 112) == i8);
                    objN = mVarA.N();
                    if (zChanged) {
                        objN = new Function1() { // from class: com.disney.wdpro.photopasslib.extension.ui.a0
                            public final Object invoke(Object obj) {
                                return ExtensionScreenKt.StyledTextBlock_UvT535Q$lambda$1$0(eVarBuildStyledAnnotatedString, cBCustomizableText2, function1, ((Integer) obj).intValue());
                            }
                        };
                        mVarA.G(objN);
                    } else {
                        objN = new Function1() { // from class: com.disney.wdpro.photopasslib.extension.ui.a0
                            public final Object invoke(Object obj) {
                                return ExtensionScreenKt.StyledTextBlock_UvT535Q$lambda$1$0(eVarBuildStyledAnnotatedString, cBCustomizableText2, function1, ((Integer) obj).intValue());
                            }
                        };
                        mVarA.G(objN);
                    }
                    p0.r0.d(eVarBuildStyledAnnotatedString, eVar9, g3Var2, false, 0, 0, (Function1) null, (Function1) objN, mVarA, (i6 >> 3) & 112, 120);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar3 = eVar9;
                    i5 = i7;
                    f3 = f5;
                }
                w3VarC.a(function2);
            }
            cBCustomizableText2 = cBCustomizableText;
            mVarA.n();
            eVar3 = eVar2;
            i5 = iF;
            f3 = f2;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final CBCustomizableText cBCustomizableText3 = cBCustomizableText2;
                function2 = new Function2() { // from class: com.disney.wdpro.photopasslib.extension.ui.b0
                    public final Object invoke(Object obj, Object obj2) {
                        return ExtensionScreenKt.StyledTextBlock_UvT535Q$lambda$2(cBCustomizableText3, function1, eVar3, i5, f3, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                };
                w3VarC.a(function2);
            }
        }
        i4 |= 384;
        eVar2 = eVar;
        if ((i2 & 3072) == 0) {
            if ((i3 & 8) == 0) {
                iF = i;
                if (mVarA.w(iF)) {
                }
                i4 |= i10;
            } else {
                iF = i;
            }
            i4 |= i10;
        } else {
            iF = i;
        }
        if ((i2 & 24576) == 0) {
            if ((i3 & 16) == 0) {
                f2 = f;
                if (mVarA.u(f2)) {
                }
                i4 |= i11;
            } else {
                f2 = f;
            }
            i4 |= i11;
        } else {
            f2 = f;
        }
        if ((i4 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i4 & 1)) {
            mVarA.Q();
            if ((i2 & 1) != 0) {
                if (i9 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if ((i3 & 8) != 0) {
                    i4 &= -7169;
                    iF = u3.j.b.f();
                }
                if ((i3 & 16) != 0) {
                    androidx.compose.ui.e eVar10 = eVar4;
                    i6 = i4 & (-57345);
                    eVar5 = eVar10;
                    i8 = 32;
                    fA = e3.e.a(R.dimen.extension_screen_details_line_spacing, mVarA, 0);
                    i7 = iF;
                } else {
                    androidx.compose.ui.e eVar11 = eVar4;
                    i6 = i4;
                    eVar5 = eVar11;
                    i7 = iF;
                    fA = f2;
                }
            } else {
                if (i9 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if ((i3 & 8) != 0) {
                    i4 &= -7169;
                    iF = u3.j.b.f();
                }
                if ((i3 & 16) != 0) {
                    androidx.compose.ui.e eVar12 = eVar4;
                    i6 = i4 & (-57345);
                    eVar5 = eVar12;
                    i8 = 32;
                    fA = e3.e.a(R.dimen.extension_screen_details_line_spacing, mVarA, 0);
                    i7 = iF;
                } else {
                    androidx.compose.ui.e eVar13 = eVar4;
                    i6 = i4;
                    eVar5 = eVar13;
                    i7 = iF;
                    fA = f2;
                }
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(-1319539322, i6, -1, "com.disney.wdpro.photopasslib.extension.ui.StyledTextBlock (ExtensionScreen.kt:275)");
            }
            text = cBCustomizableText.getText();
            if (text == null) {
                if (n1.w.P()) {
                    n1.w.X();
                }
                w3VarC = mVarA.C();
                if (w3VarC == null) {
                    return;
                }
                final int i14 = i7;
                function2 = new Function2() { // from class: com.disney.wdpro.photopasslib.extension.ui.z
                    public final Object invoke(Object obj, Object obj2) {
                        return ExtensionScreenKt.StyledTextBlock_UvT535Q$lambda$0(cBCustomizableText, function1, eVar5, i14, fA, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                };
            } else {
                cBCustomizableText2 = cBCustomizableText;
                androidx.compose.ui.e eVar14 = eVar5;
                float f6 = fA;
                size = cBCustomizableText2.getSize();
                if (size != null) {
                    vVarB = x3.v.b(x3.w.h(size.floatValue()));
                } else {
                    vVarB = null;
                }
                if (vVarB == null) {
                    mVarA.s(-1061922861);
                    jL = PhotoPassTheme.INSTANCE.getTypography(mVarA, 6).mo448getContentMediumXSAIIZE();
                    mVarA.q();
                } else {
                    mVarA.s(-1061924566);
                    mVarA.q();
                    jL = vVarB.l();
                }
                long j3 = jL;
                eVarBuildStyledAnnotatedString = buildStyledAnnotatedString(text, cBCustomizableText2, resolveSpanStyle(cBCustomizableText2.getStyle()), mVarA, (i6 << 3) & 112);
                g3 g3Var3 = new g3(e3.a.a(R.color.hyperion_slate_900, mVarA, 0), j3, (e0) null, (n3.z) null, (n3.a0) null, n3.n.c(new n3.l[]{n3.t.b(R.font.twdc_font_light, (e0) null, 0, 0, 14, (Object) null)}), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, i7, 0, x3.w.h(x3.v.h(j3) + f6), (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16613340, (DefaultConstructorMarker) null);
                zChanged = mVarA.changed(eVarBuildStyledAnnotatedString) | mVarA.P(cBCustomizableText2) | ((i6 & 112) == i8);
                objN = mVarA.N();
                if (zChanged) {
                    objN = new Function1() { // from class: com.disney.wdpro.photopasslib.extension.ui.a0
                        public final Object invoke(Object obj) {
                            return ExtensionScreenKt.StyledTextBlock_UvT535Q$lambda$1$0(eVarBuildStyledAnnotatedString, cBCustomizableText2, function1, ((Integer) obj).intValue());
                        }
                    };
                    mVarA.G(objN);
                } else {
                    objN = new Function1() { // from class: com.disney.wdpro.photopasslib.extension.ui.a0
                        public final Object invoke(Object obj) {
                            return ExtensionScreenKt.StyledTextBlock_UvT535Q$lambda$1$0(eVarBuildStyledAnnotatedString, cBCustomizableText2, function1, ((Integer) obj).intValue());
                        }
                    };
                    mVarA.G(objN);
                }
                p0.r0.d(eVarBuildStyledAnnotatedString, eVar14, g3Var3, false, 0, 0, (Function1) null, (Function1) objN, mVarA, (i6 >> 3) & 112, 120);
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar14;
                i5 = i7;
                f3 = f6;
            }
            w3VarC.a(function2);
        }
        cBCustomizableText2 = cBCustomizableText;
        mVarA.n();
        eVar3 = eVar2;
        i5 = iF;
        f3 = f2;
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            final CBCustomizableText cBCustomizableText4 = cBCustomizableText2;
            function2 = new Function2() { // from class: com.disney.wdpro.photopasslib.extension.ui.b0
                public final Object invoke(Object obj, Object obj2) {
                    return ExtensionScreenKt.StyledTextBlock_UvT535Q$lambda$2(cBCustomizableText4, function1, eVar3, i5, f3, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            };
            w3VarC.a(function2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StyledTextBlock_UvT535Q$lambda$0(CBCustomizableText cBCustomizableText, Function1 function1, androidx.compose.ui.e eVar, int i, float f, int i2, int i3, n1.m mVar, int i4) {
        m218StyledTextBlockUvT535Q(cBCustomizableText, function1, eVar, i, f, mVar, b3.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StyledTextBlock_UvT535Q$lambda$1$0(j3.e eVar, CBCustomizableText cBCustomizableText, Function1 function1, int i) {
        Integer intOrNull;
        CBLinkedText cBLinkedText;
        j3.e.d dVar = (j3.e.d) CollectionsKt.firstOrNull(eVar.k(LINKED_TEXT_TAG, i, i));
        if (dVar != null && (intOrNull = StringsKt.toIntOrNull((String) dVar.g())) != null) {
            int iIntValue = intOrNull.intValue();
            List linkedTexts = cBCustomizableText.getLinkedTexts();
            if (linkedTexts != null && (cBLinkedText = (CBLinkedText) CollectionsKt.getOrNull(linkedTexts, iIntValue)) != null) {
                function1.invoke(cBLinkedText);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StyledTextBlock_UvT535Q$lambda$2(CBCustomizableText cBCustomizableText, Function1 function1, androidx.compose.ui.e eVar, int i, float f, int i2, int i3, n1.m mVar, int i4) {
        m218StyledTextBlockUvT535Q(cBCustomizableText, function1, eVar, i, f, mVar, b3.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    private static final j3.e buildStyledAnnotatedString(String str, CBCustomizableText cBCustomizableText, j3.p2 p2Var, n1.m mVar, int i) {
        if (n1.w.P()) {
            n1.w.Y(457227622, i, -1, "com.disney.wdpro.photopasslib.extension.ui.buildStyledAnnotatedString (ExtensionScreen.kt:307)");
        }
        mVar.s(1309086523);
        j3.e.b bVar = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
        int iW = bVar.w(p2Var);
        try {
            bVar.n(str);
            Unit unit = Unit.INSTANCE;
            bVar.s(iW);
            List<CBPhotoPassStyle> styled = cBCustomizableText.getStyled();
            if (styled != null) {
                for (CBPhotoPassStyle cBPhotoPassStyle : styled) {
                    String text = cBPhotoPassStyle.getText();
                    if (text != null) {
                        Pair pairA = com.disney.wdpro.photopasscommons.ext.n.a(str, text);
                        int iIntValue = ((Number) pairA.component1()).intValue();
                        int iIntValue2 = ((Number) pairA.component2()).intValue();
                        if (iIntValue != -1 && iIntValue2 != -1) {
                            j3.p2 p2VarResolveSpanStyle = resolveSpanStyle(cBPhotoPassStyle.getStyle());
                            Float size = cBPhotoPassStyle.getSize();
                            bVar.f(j3.p2.b(p2VarResolveSpanStyle, 0L, size != null ? x3.w.h(size.floatValue()) : p2Var.k(), (e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (m0) null, (j2.g) null, 65533, (Object) null), iIntValue, iIntValue2);
                        }
                    }
                }
            }
            List linkedTexts = cBCustomizableText.getLinkedTexts();
            if (linkedTexts == null) {
                mVar.s(1560529538);
            } else {
                mVar.s(1560529539);
                int i2 = 0;
                for (Object obj : linkedTexts) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    String text2 = ((CBLinkedText) obj).getText();
                    if (text2 != null) {
                        Pair pairA2 = com.disney.wdpro.photopasscommons.ext.n.a(str, text2);
                        int iIntValue3 = ((Number) pairA2.component1()).intValue();
                        int iIntValue4 = ((Number) pairA2.component2()).intValue();
                        if (iIntValue3 == -1 || iIntValue4 == -1) {
                            mVar.s(1036300381);
                        } else {
                            mVar.s(1048901509);
                            bVar.f(new j3.p2(e3.a.a(R.color.text_color_blue_header, mVar, 0), 0L, (e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (m0) null, (j2.g) null, 65534, (DefaultConstructorMarker) null), iIntValue3, iIntValue4);
                            bVar.d(LINKED_TEXT_TAG, String.valueOf(i2), iIntValue3, iIntValue4);
                        }
                        mVar.q();
                    }
                    i2 = i3;
                }
            }
            mVar.q();
            j3.e eVarX = bVar.x();
            mVar.q();
            if (n1.w.P()) {
                n1.w.X();
            }
            return eVarX;
        } catch (Throwable th) {
            bVar.s(iW);
            throw th;
        }
    }

    private static final j3.p2 resolveSpanStyle(String str) {
        int style = CBCustomizableTextStyle.Companion.getStyle(str);
        if (style == 1) {
            return new j3.p2(0L, 0L, e0.b.b(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (m0) null, (j2.g) null, 65531, (DefaultConstructorMarker) null);
        }
        if (style != 2) {
            return style != 3 ? new j3.p2(0L, 0L, e0.b.d(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (m0) null, (j2.g) null, 65531, (DefaultConstructorMarker) null) : new j3.p2(0L, 0L, e0.b.b(), n3.z.c(n3.z.b.a()), (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (m0) null, (j2.g) null, 65523, (DefaultConstructorMarker) null);
        }
        return new j3.p2(0L, 0L, (e0) null, n3.z.c(n3.z.b.a()), (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (m0) null, (j2.g) null, 65527, (DefaultConstructorMarker) null);
    }
}
