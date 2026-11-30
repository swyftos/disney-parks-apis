package com.disney.wdpro.eservices_ui.olci.ui.components;

import com.disney.wdpro.eservices_ui.key.actions.ActivationAction;
import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.ui.theme.ShapeKt;
import com.disney.wdpro.eservices_ui.olci.ui.theme.ThemeKt;
import com.disney.wdpro.eservices_ui.olci.ui.theme.TypeKt;
import i1.jg;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a@\u0010\t\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001aa\u0010\u0013\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u001b\b\u0002\u0010\u0011\u001a\u0015\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u00052\u001b\b\u0002\u0010\u0012\u001a\u0015\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a(\u0010\u0015\u001a\u00020\u00012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a(\u0010\u0017\u001a\u00020\u00012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u0017\u0010\u0016\u001a/\u0010\u0019\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a/\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u000f\u0010\u001d\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lkotlin/Function0;", "", "header", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f0;", "Lkotlin/ExtensionFunctionType;", ActivationAction.CONTENT, "Landroidx/compose/ui/e;", "modifier", "CheckInCard", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/e;Ln1/m;II)V", "Lm2/d;", "icon", "", "title", "subtitle", "Landroidx/compose/foundation/layout/f3;", "button", "supportingText", "CardContent", "(Lm2/d;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", "CompleteCheckInCard", "(Lkotlin/jvm/functions/Function3;Ln1/m;I)V", "IncompleteCheckInCard", "onClick", "EditButton", "(Landroidx/compose/ui/e;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "ActionButton", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;Ln1/m;II)V", "RequiredCardPreview", "(Ln1/m;I)V", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInCard.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInCardKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,231:1\n113#2:232\n113#2:233\n113#2:234\n113#2:308\n113#2:384\n113#2:391\n113#2:429\n113#2:450\n113#2:451\n87#3:235\n85#3,8:236\n87#3:309\n84#3,9:310\n87#3:392\n84#3,9:393\n94#3:433\n94#3:441\n94#3:449\n87#3:452\n83#3,10:453\n94#3:493\n80#4,6:244\n87#4,3:259\n90#4,2:268\n80#4,6:281\n87#4,3:296\n90#4,2:305\n80#4,6:319\n87#4,3:334\n90#4,2:343\n80#4,6:357\n87#4,3:372\n90#4,2:381\n80#4,6:402\n87#4,3:417\n90#4,2:426\n94#4:432\n94#4:436\n94#4:440\n94#4:444\n94#4:448\n80#4,6:463\n87#4,3:478\n90#4,2:487\n94#4:492\n391#5,9:250\n400#5:270\n391#5,9:287\n400#5:307\n391#5,9:325\n400#5:345\n391#5,9:363\n400#5:383\n391#5,9:408\n400#5:428\n401#5,2:430\n401#5,2:434\n401#5,2:438\n401#5,2:442\n401#5,2:446\n391#5,9:469\n400#5,3:489\n4360#6,6:262\n4360#6,6:299\n4360#6,6:337\n4360#6,6:375\n4360#6,6:420\n4360#6,6:481\n99#7:271\n96#7,9:272\n99#7:346\n95#7,10:347\n106#7:437\n106#7:445\n1282#8,6:385\n*S KotlinDebug\n*F\n+ 1 CheckInCard.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInCardKt\n*L\n47#1:232\n70#1:233\n71#1:234\n80#1:308\n87#1:384\n95#1:391\n107#1:429\n147#1:450\n161#1:451\n67#1:235\n67#1:236,8\n79#1:309\n79#1:310,9\n93#1:392\n93#1:393,9\n93#1:433\n79#1:441\n67#1:449\n52#1:452\n52#1:453,10\n52#1:493\n67#1:244,6\n67#1:259,3\n67#1:268,2\n73#1:281,6\n73#1:296,3\n73#1:305,2\n79#1:319,6\n79#1:334,3\n79#1:343,2\n82#1:357,6\n82#1:372,3\n82#1:381,2\n93#1:402,6\n93#1:417,3\n93#1:426,2\n93#1:432\n82#1:436\n79#1:440\n73#1:444\n67#1:448\n52#1:463,6\n52#1:478,3\n52#1:487,2\n52#1:492\n67#1:250,9\n67#1:270\n73#1:287,9\n73#1:307\n79#1:325,9\n79#1:345\n82#1:363,9\n82#1:383\n93#1:408,9\n93#1:428\n93#1:430,2\n82#1:434,2\n79#1:438,2\n73#1:442,2\n67#1:446,2\n52#1:469,9\n52#1:489,3\n67#1:262,6\n73#1:299,6\n79#1:337,6\n82#1:375,6\n93#1:420,6\n52#1:481,6\n73#1:271\n73#1:272,9\n82#1:346\n82#1:347,10\n82#1:437\n73#1:445\n88#1:385,6\n*E\n"})
public final class CheckInCardKt {
    public static final void ActionButton(@NotNull final String str, @NotNull final Function0<Unit> function0, @Nullable androidx.compose.ui.e eVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        final androidx.compose.ui.e eVar2;
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        n1.m mVarA = mVar.A(744608347);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(function0) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= mVarA.changed(eVar) ? 256 : 128;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            androidx.compose.ui.e eVar3 = i4 != 0 ? androidx.compose.ui.e.a : eVar;
            if (n1.w.P()) {
                n1.w.Y(744608347, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.ActionButton (CheckInCard.kt:155)");
            }
            CheckInButtonKt.CheckInButton(function0, str, androidx.compose.foundation.layout.i3.i(eVar3, x3.h.h(34)), TypeKt.getVistaTypography().E(), mVarA, ((i3 << 3) & 112) | ((i3 >> 3) & 14), 0);
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar2 = eVar3;
        } else {
            mVarA.n();
            eVar2 = eVar;
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.p
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInCardKt.ActionButton$lambda$0(str, function0, eVar2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionButton$lambda$0(String str, Function0 function0, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        ActionButton(str, function0, eVar, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0296  */
    /* JADX WARN: Code duplicated, block: B:103:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:104:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:107:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:109:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:112:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:115:0x0376  */
    /* JADX WARN: Code duplicated, block: B:118:0x0382  */
    /* JADX WARN: Code duplicated, block: B:119:0x0386  */
    /* JADX WARN: Code duplicated, block: B:122:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:124:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:127:0x0474  */
    /* JADX WARN: Code duplicated, block: B:128:0x047e  */
    /* JADX WARN: Code duplicated, block: B:131:0x049d  */
    /* JADX WARN: Code duplicated, block: B:132:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:135:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:138:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:141:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:44:0x0082  */
    /* JADX WARN: Code duplicated, block: B:45:0x0085  */
    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:50:0x0093  */
    /* JADX WARN: Code duplicated, block: B:53:0x009c  */
    /* JADX WARN: Code duplicated, block: B:55:0x009f  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:68:0x0102  */
    /* JADX WARN: Code duplicated, block: B:71:0x0121  */
    /* JADX WARN: Code duplicated, block: B:73:0x012f  */
    /* JADX WARN: Code duplicated, block: B:76:0x017e  */
    /* JADX WARN: Code duplicated, block: B:79:0x018a  */
    /* JADX WARN: Code duplicated, block: B:80:0x018e  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:85:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:88:0x021d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0229  */
    /* JADX WARN: Code duplicated, block: B:92:0x022d  */
    /* JADX WARN: Code duplicated, block: B:95:0x024c  */
    /* JADX WARN: Code duplicated, block: B:97:0x025a  */
    public static final void CardContent(@NotNull final m2.d dVar, @NotNull final String str, @NotNull final String str2, @Nullable Function3<? super androidx.compose.foundation.layout.f3, ? super n1.m, ? super Integer, Unit> function3, @Nullable Function3<? super androidx.compose.foundation.layout.f0, ? super n1.m, ? super Integer, Unit> function4, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        Function3<? super androidx.compose.foundation.layout.f3, ? super n1.m, ? super Integer, Unit> function5;
        int i4;
        Function3<? super androidx.compose.foundation.layout.f0, ? super n1.m, ? super Integer, Unit> function6;
        int i5;
        int i6;
        boolean z;
        final Function3<? super androidx.compose.foundation.layout.f3, ? super n1.m, ? super Integer, Unit> function7;
        final Function3<? super androidx.compose.foundation.layout.f0, ? super n1.m, ? super Integer, Unit> function8;
        n1.w3 w3VarC;
        Function3<? super androidx.compose.foundation.layout.f3, ? super n1.m, ? super Integer, Unit> function9;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        androidx.compose.foundation.layout.g0 g0Var;
        int iHashCode2;
        Function0 function0A2;
        n1.m mVarA2;
        Function2 function2B2;
        androidx.compose.foundation.layout.g3 g3Var;
        int iHashCode3;
        Function0 function0A3;
        n1.m mVarA3;
        Function2 function2B3;
        int iHashCode4;
        Function0 function0A4;
        n1.m mVarA4;
        Function2 function2B4;
        Object objN;
        int iHashCode5;
        Function0 function0A5;
        n1.m mVarA5;
        Function2 function2B5;
        Function3<? super androidx.compose.foundation.layout.f3, ? super n1.m, ? super Integer, Unit> function10;
        int i7;
        Intrinsics.checkNotNullParameter(dVar, "icon");
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "subtitle");
        n1.m mVarA6 = mVar.A(1050109048);
        if ((i & 6) == 0) {
            i3 = (mVarA6.changed(dVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA6.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA6.changed(str2) ? 256 : 128;
        }
        int i8 = i2 & 8;
        if (i8 == 0) {
            if ((i & 3072) == 0) {
                function5 = function3;
                i3 |= mVarA6.P(function5) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    function6 = function4;
                    if (mVarA6.P(function6)) {
                        i5 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i3;
                if ((i6 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA6.e(z, i6 & 1)) {
                    if (i8 != 0) {
                        function9 = null;
                    } else {
                        function9 = function5;
                    }
                    if (i4 != 0) {
                        function6 = null;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(1050109048, i6, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CardContent (CheckInCard.kt:65)");
                    }
                    androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                    float f = 16;
                    androidx.compose.ui.e eVarN = androidx.compose.foundation.layout.p2.n(androidx.compose.foundation.layout.i3.h(aVar, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), x3.h.h(f));
                    androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
                    androidx.compose.foundation.layout.j.f fVarR = jVar.r(x3.h.h(f));
                    b2.e.a aVar2 = b2.e.a;
                    x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(fVarR, aVar2.k(), mVarA6, 6);
                    iHashCode = Long.hashCode(n1.h.b(mVarA6, 0));
                    n1.i0 i0VarF = mVarA6.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA6, eVarN);
                    z2.g.a aVar3 = z2.g.k0;
                    function0A = aVar3.a();
                    if (mVarA6.B() == null) {
                        n1.h.d();
                    }
                    mVarA6.k();
                    if (mVarA6.z()) {
                        mVarA6.T(function0A);
                    } else {
                        mVarA6.g();
                    }
                    mVarA = n1.z4.a(mVarA6);
                    n1.z4.b(mVarA, d0VarA, aVar3.e());
                    n1.z4.b(mVarA, i0VarF, aVar3.g());
                    function2B = aVar3.b();
                    if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    n1.z4.b(mVarA, eVarE, aVar3.f());
                    g0Var = androidx.compose.foundation.layout.g0.a;
                    androidx.compose.ui.e eVarB = androidx.compose.foundation.layout.i3.b(androidx.compose.foundation.layout.u1.a(androidx.compose.foundation.layout.i3.h(aVar, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), androidx.compose.foundation.layout.w1.Min), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 3, (Object) null);
                    x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(jVar.j(), aVar2.l(), mVarA6, 0);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA6, 0));
                    n1.i0 i0VarF2 = mVarA6.f();
                    androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA6, eVarB);
                    function0A2 = aVar3.a();
                    if (mVarA6.B() == null) {
                        n1.h.d();
                    }
                    mVarA6.k();
                    if (mVarA6.z()) {
                        mVarA6.T(function0A2);
                    } else {
                        mVarA6.g();
                    }
                    mVarA2 = n1.z4.a(mVarA6);
                    n1.z4.b(mVarA2, d0VarB, aVar3.e());
                    n1.z4.b(mVarA2, i0VarF2, aVar3.g());
                    function2B2 = aVar3.b();
                    if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    n1.z4.b(mVarA2, eVarE2, aVar3.f());
                    g3Var = androidx.compose.foundation.layout.g3.a;
                    androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.p2.r(androidx.compose.foundation.layout.f3.d(g3Var, aVar, 1.0f, false, 2, (Object) null), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(f), ResortKeyFragment.ALPHA_INVISIBLE, 11, (Object) null);
                    x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(jVar.k(), aVar2.k(), mVarA6, 0);
                    iHashCode3 = Long.hashCode(n1.h.b(mVarA6, 0));
                    n1.i0 i0VarF3 = mVarA6.f();
                    androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA6, eVarR);
                    function0A3 = aVar3.a();
                    if (mVarA6.B() == null) {
                        n1.h.d();
                    }
                    mVarA6.k();
                    if (mVarA6.z()) {
                        mVarA6.T(function0A3);
                    } else {
                        mVarA6.g();
                    }
                    mVarA3 = n1.z4.a(mVarA6);
                    n1.z4.b(mVarA3, d0VarA2, aVar3.e());
                    n1.z4.b(mVarA3, i0VarF3, aVar3.g());
                    function2B3 = aVar3.b();
                    if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode3))) {
                        mVarA3.G(Integer.valueOf(iHashCode3));
                        mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                    }
                    n1.z4.b(mVarA3, eVarE3, aVar3.f());
                    x2.d0 d0VarB2 = androidx.compose.foundation.layout.c3.b(jVar.j(), aVar2.l(), mVarA6, 0);
                    iHashCode4 = Long.hashCode(n1.h.b(mVarA6, 0));
                    n1.i0 i0VarF4 = mVarA6.f();
                    androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA6, aVar);
                    function0A4 = aVar3.a();
                    if (mVarA6.B() == null) {
                        n1.h.d();
                    }
                    mVarA6.k();
                    if (mVarA6.z()) {
                        mVarA6.T(function0A4);
                    } else {
                        mVarA6.g();
                    }
                    mVarA4 = n1.z4.a(mVarA6);
                    n1.z4.b(mVarA4, d0VarB2, aVar3.e());
                    n1.z4.b(mVarA4, i0VarF4, aVar3.g());
                    function2B4 = aVar3.b();
                    if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode4))) {
                        mVarA4.G(Integer.valueOf(iHashCode4));
                        mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
                    }
                    n1.z4.b(mVarA4, eVarE4, aVar3.f());
                    androidx.compose.ui.e eVarR2 = androidx.compose.foundation.layout.i3.r(aVar, x3.h.h(20));
                    objN = mVarA6.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.w
                            public final Object invoke(Object obj) {
                                return CheckInCardKt.CardContent$lambda$0$0$0$0$0$0((g3.g0) obj);
                            }
                        };
                        mVarA6.G(objN);
                    }
                    i1.p7.e(dVar, (String) null, g3.u.f(eVarR2, false, (Function1) objN, 1, (Object) null), e3.a.a(R.color.vista_label, mVarA6, 0), mVarA6, (i6 & 14) | 48, 0);
                    androidx.compose.ui.e eVarD = androidx.compose.foundation.layout.f3.d(g3Var, androidx.compose.foundation.layout.p2.r(aVar, x3.h.h(f), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 14, (Object) null), 1.0f, false, 2, (Object) null);
                    x2.d0 d0VarA3 = androidx.compose.foundation.layout.c0.a(jVar.k(), aVar2.k(), mVarA6, 0);
                    iHashCode5 = Long.hashCode(n1.h.b(mVarA6, 0));
                    n1.i0 i0VarF5 = mVarA6.f();
                    androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA6, eVarD);
                    function0A5 = aVar3.a();
                    if (mVarA6.B() == null) {
                        n1.h.d();
                    }
                    mVarA6.k();
                    if (mVarA6.z()) {
                        mVarA6.T(function0A5);
                    } else {
                        mVarA6.g();
                    }
                    mVarA5 = n1.z4.a(mVarA6);
                    n1.z4.b(mVarA5, d0VarA3, aVar3.e());
                    n1.z4.b(mVarA5, i0VarF5, aVar3.g());
                    function2B5 = aVar3.b();
                    if (mVarA5.z() || !Intrinsics.areEqual(mVarA5.N(), Integer.valueOf(iHashCode5))) {
                        mVarA5.G(Integer.valueOf(iHashCode5));
                        mVarA5.c(Integer.valueOf(iHashCode5), function2B5);
                    }
                    n1.z4.b(mVarA5, eVarE5, aVar3.f());
                    Function3<? super androidx.compose.foundation.layout.f0, ? super n1.m, ? super Integer, Unit> function11 = function6;
                    function10 = function9;
                    jg.j(str, (androidx.compose.ui.e) null, e3.a.a(R.color.vista_on_surface, mVarA6, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().o(), mVarA6, (i6 >> 3) & 14, 0, 131066);
                    i7 = i6 >> 6;
                    jg.j(str2, androidx.compose.foundation.layout.p2.r(aVar, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(4), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), e3.a.a(R.color.vista_on_surface_variant, mVarA6, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().e(), mVarA6, (i7 & 14) | 48, 0, 131064);
                    mVarA6 = mVarA6;
                    mVarA6.i();
                    mVarA6.i();
                    mVarA6.i();
                    if (function10 == null) {
                        mVarA6.s(319357955);
                        mVarA6.q();
                    } else {
                        mVarA6.s(564491198);
                        function10.invoke(g3Var, mVarA6, Integer.valueOf(6 | (i7 & 112)));
                        mVarA6.q();
                        Unit unit = Unit.INSTANCE;
                    }
                    mVarA6.i();
                    function6 = function11;
                    if (function6 == null) {
                        mVarA6.s(-1796960473);
                        mVarA6.q();
                    } else {
                        mVarA6.s(911864858);
                        function6.invoke(g0Var, mVarA6, Integer.valueOf(6 | ((i6 >> 9) & 112)));
                        mVarA6.q();
                        Unit unit2 = Unit.INSTANCE;
                    }
                    mVarA6.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function7 = function10;
                } else {
                    mVarA6.n();
                    function7 = function5;
                }
                n1.m mVar2 = mVarA6;
                function8 = function6;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.x
                        public final Object invoke(Object obj, Object obj2) {
                            return CheckInCardKt.CardContent$lambda$1(dVar, str, str2, function7, function8, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function6 = function4;
            i6 = i3;
            if ((i6 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA6.e(z, i6 & 1)) {
                if (i8 != 0) {
                    function9 = null;
                } else {
                    function9 = function5;
                }
                if (i4 != 0) {
                    function6 = null;
                }
                if (n1.w.P()) {
                    n1.w.Y(1050109048, i6, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CardContent (CheckInCard.kt:65)");
                }
                androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
                float f2 = 16;
                androidx.compose.ui.e eVarN2 = androidx.compose.foundation.layout.p2.n(androidx.compose.foundation.layout.i3.h(aVar4, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), x3.h.h(f2));
                androidx.compose.foundation.layout.j jVar2 = androidx.compose.foundation.layout.j.a;
                androidx.compose.foundation.layout.j.f fVarR2 = jVar2.r(x3.h.h(f2));
                b2.e.a aVar5 = b2.e.a;
                x2.d0 d0VarA4 = androidx.compose.foundation.layout.c0.a(fVarR2, aVar5.k(), mVarA6, 6);
                iHashCode = Long.hashCode(n1.h.b(mVarA6, 0));
                n1.i0 i0VarF6 = mVarA6.f();
                androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA6, eVarN2);
                z2.g.a aVar6 = z2.g.k0;
                function0A = aVar6.a();
                if (mVarA6.B() == null) {
                    n1.h.d();
                }
                mVarA6.k();
                if (mVarA6.z()) {
                    mVarA6.T(function0A);
                } else {
                    mVarA6.g();
                }
                mVarA = n1.z4.a(mVarA6);
                n1.z4.b(mVarA, d0VarA4, aVar6.e());
                n1.z4.b(mVarA, i0VarF6, aVar6.g());
                function2B = aVar6.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                n1.z4.b(mVarA, eVarE6, aVar6.f());
                g0Var = androidx.compose.foundation.layout.g0.a;
                androidx.compose.ui.e eVarB2 = androidx.compose.foundation.layout.i3.b(androidx.compose.foundation.layout.u1.a(androidx.compose.foundation.layout.i3.h(aVar4, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), androidx.compose.foundation.layout.w1.Min), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 3, (Object) null);
                x2.d0 d0VarB3 = androidx.compose.foundation.layout.c3.b(jVar2.j(), aVar5.l(), mVarA6, 0);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA6, 0));
                n1.i0 i0VarF7 = mVarA6.f();
                androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA6, eVarB2);
                function0A2 = aVar6.a();
                if (mVarA6.B() == null) {
                    n1.h.d();
                }
                mVarA6.k();
                if (mVarA6.z()) {
                    mVarA6.T(function0A2);
                } else {
                    mVarA6.g();
                }
                mVarA2 = n1.z4.a(mVarA6);
                n1.z4.b(mVarA2, d0VarB3, aVar6.e());
                n1.z4.b(mVarA2, i0VarF7, aVar6.g());
                function2B2 = aVar6.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                n1.z4.b(mVarA2, eVarE7, aVar6.f());
                g3Var = androidx.compose.foundation.layout.g3.a;
                androidx.compose.ui.e eVarR3 = androidx.compose.foundation.layout.p2.r(androidx.compose.foundation.layout.f3.d(g3Var, aVar4, 1.0f, false, 2, (Object) null), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(f2), ResortKeyFragment.ALPHA_INVISIBLE, 11, (Object) null);
                x2.d0 d0VarA5 = androidx.compose.foundation.layout.c0.a(jVar2.k(), aVar5.k(), mVarA6, 0);
                iHashCode3 = Long.hashCode(n1.h.b(mVarA6, 0));
                n1.i0 i0VarF8 = mVarA6.f();
                androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA6, eVarR3);
                function0A3 = aVar6.a();
                if (mVarA6.B() == null) {
                    n1.h.d();
                }
                mVarA6.k();
                if (mVarA6.z()) {
                    mVarA6.T(function0A3);
                } else {
                    mVarA6.g();
                }
                mVarA3 = n1.z4.a(mVarA6);
                n1.z4.b(mVarA3, d0VarA5, aVar6.e());
                n1.z4.b(mVarA3, i0VarF8, aVar6.g());
                function2B3 = aVar6.b();
                if (mVarA3.z()) {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                } else {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                }
                n1.z4.b(mVarA3, eVarE8, aVar6.f());
                x2.d0 d0VarB4 = androidx.compose.foundation.layout.c3.b(jVar2.j(), aVar5.l(), mVarA6, 0);
                iHashCode4 = Long.hashCode(n1.h.b(mVarA6, 0));
                n1.i0 i0VarF9 = mVarA6.f();
                androidx.compose.ui.e eVarE9 = androidx.compose.ui.c.e(mVarA6, aVar4);
                function0A4 = aVar6.a();
                if (mVarA6.B() == null) {
                    n1.h.d();
                }
                mVarA6.k();
                if (mVarA6.z()) {
                    mVarA6.T(function0A4);
                } else {
                    mVarA6.g();
                }
                mVarA4 = n1.z4.a(mVarA6);
                n1.z4.b(mVarA4, d0VarB4, aVar6.e());
                n1.z4.b(mVarA4, i0VarF9, aVar6.g());
                function2B4 = aVar6.b();
                if (mVarA4.z()) {
                    mVarA4.G(Integer.valueOf(iHashCode4));
                    mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
                } else {
                    mVarA4.G(Integer.valueOf(iHashCode4));
                    mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
                }
                n1.z4.b(mVarA4, eVarE9, aVar6.f());
                androidx.compose.ui.e eVarR4 = androidx.compose.foundation.layout.i3.r(aVar4, x3.h.h(20));
                objN = mVarA6.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.w
                        public final Object invoke(Object obj) {
                            return CheckInCardKt.CardContent$lambda$0$0$0$0$0$0((g3.g0) obj);
                        }
                    };
                    mVarA6.G(objN);
                }
                i1.p7.e(dVar, (String) null, g3.u.f(eVarR4, false, (Function1) objN, 1, (Object) null), e3.a.a(R.color.vista_label, mVarA6, 0), mVarA6, (i6 & 14) | 48, 0);
                androidx.compose.ui.e eVarD2 = androidx.compose.foundation.layout.f3.d(g3Var, androidx.compose.foundation.layout.p2.r(aVar4, x3.h.h(f2), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 14, (Object) null), 1.0f, false, 2, (Object) null);
                x2.d0 d0VarA6 = androidx.compose.foundation.layout.c0.a(jVar2.k(), aVar5.k(), mVarA6, 0);
                iHashCode5 = Long.hashCode(n1.h.b(mVarA6, 0));
                n1.i0 i0VarF10 = mVarA6.f();
                androidx.compose.ui.e eVarE10 = androidx.compose.ui.c.e(mVarA6, eVarD2);
                function0A5 = aVar6.a();
                if (mVarA6.B() == null) {
                    n1.h.d();
                }
                mVarA6.k();
                if (mVarA6.z()) {
                    mVarA6.T(function0A5);
                } else {
                    mVarA6.g();
                }
                mVarA5 = n1.z4.a(mVarA6);
                n1.z4.b(mVarA5, d0VarA6, aVar6.e());
                n1.z4.b(mVarA5, i0VarF10, aVar6.g());
                function2B5 = aVar6.b();
                if (mVarA5.z()) {
                    mVarA5.G(Integer.valueOf(iHashCode5));
                    mVarA5.c(Integer.valueOf(iHashCode5), function2B5);
                } else {
                    mVarA5.G(Integer.valueOf(iHashCode5));
                    mVarA5.c(Integer.valueOf(iHashCode5), function2B5);
                }
                n1.z4.b(mVarA5, eVarE10, aVar6.f());
                Function3<? super androidx.compose.foundation.layout.f0, ? super n1.m, ? super Integer, Unit> function12 = function6;
                function10 = function9;
                jg.j(str, (androidx.compose.ui.e) null, e3.a.a(R.color.vista_on_surface, mVarA6, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().o(), mVarA6, (i6 >> 3) & 14, 0, 131066);
                i7 = i6 >> 6;
                jg.j(str2, androidx.compose.foundation.layout.p2.r(aVar4, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(4), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), e3.a.a(R.color.vista_on_surface_variant, mVarA6, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().e(), mVarA6, (i7 & 14) | 48, 0, 131064);
                mVarA6 = mVarA6;
                mVarA6.i();
                mVarA6.i();
                mVarA6.i();
                if (function10 == null) {
                    mVarA6.s(319357955);
                    mVarA6.q();
                } else {
                    mVarA6.s(564491198);
                    function10.invoke(g3Var, mVarA6, Integer.valueOf(6 | (i7 & 112)));
                    mVarA6.q();
                    Unit unit3 = Unit.INSTANCE;
                }
                mVarA6.i();
                function6 = function12;
                if (function6 == null) {
                    mVarA6.s(-1796960473);
                    mVarA6.q();
                } else {
                    mVarA6.s(911864858);
                    function6.invoke(g0Var, mVarA6, Integer.valueOf(6 | ((i6 >> 9) & 112)));
                    mVarA6.q();
                    Unit unit4 = Unit.INSTANCE;
                }
                mVarA6.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function7 = function10;
            } else {
                mVarA6.n();
                function7 = function5;
            }
            n1.m mVar3 = mVarA6;
            function8 = function6;
            w3VarC = mVar3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.x
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInCardKt.CardContent$lambda$1(dVar, str, str2, function7, function8, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function5 = function3;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                function6 = function4;
                if (mVarA6.P(function6)) {
                    i5 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i3;
            if ((i6 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA6.e(z, i6 & 1)) {
                if (i8 != 0) {
                    function9 = null;
                } else {
                    function9 = function5;
                }
                if (i4 != 0) {
                    function6 = null;
                }
                if (n1.w.P()) {
                    n1.w.Y(1050109048, i6, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CardContent (CheckInCard.kt:65)");
                }
                androidx.compose.ui.e.a aVar7 = androidx.compose.ui.e.a;
                float f3 = 16;
                androidx.compose.ui.e eVarN3 = androidx.compose.foundation.layout.p2.n(androidx.compose.foundation.layout.i3.h(aVar7, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), x3.h.h(f3));
                androidx.compose.foundation.layout.j jVar3 = androidx.compose.foundation.layout.j.a;
                androidx.compose.foundation.layout.j.f fVarR3 = jVar3.r(x3.h.h(f3));
                b2.e.a aVar8 = b2.e.a;
                x2.d0 d0VarA7 = androidx.compose.foundation.layout.c0.a(fVarR3, aVar8.k(), mVarA6, 6);
                iHashCode = Long.hashCode(n1.h.b(mVarA6, 0));
                n1.i0 i0VarF11 = mVarA6.f();
                androidx.compose.ui.e eVarE11 = androidx.compose.ui.c.e(mVarA6, eVarN3);
                z2.g.a aVar9 = z2.g.k0;
                function0A = aVar9.a();
                if (mVarA6.B() == null) {
                    n1.h.d();
                }
                mVarA6.k();
                if (mVarA6.z()) {
                    mVarA6.T(function0A);
                } else {
                    mVarA6.g();
                }
                mVarA = n1.z4.a(mVarA6);
                n1.z4.b(mVarA, d0VarA7, aVar9.e());
                n1.z4.b(mVarA, i0VarF11, aVar9.g());
                function2B = aVar9.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                n1.z4.b(mVarA, eVarE11, aVar9.f());
                g0Var = androidx.compose.foundation.layout.g0.a;
                androidx.compose.ui.e eVarB3 = androidx.compose.foundation.layout.i3.b(androidx.compose.foundation.layout.u1.a(androidx.compose.foundation.layout.i3.h(aVar7, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), androidx.compose.foundation.layout.w1.Min), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 3, (Object) null);
                x2.d0 d0VarB5 = androidx.compose.foundation.layout.c3.b(jVar3.j(), aVar8.l(), mVarA6, 0);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA6, 0));
                n1.i0 i0VarF12 = mVarA6.f();
                androidx.compose.ui.e eVarE12 = androidx.compose.ui.c.e(mVarA6, eVarB3);
                function0A2 = aVar9.a();
                if (mVarA6.B() == null) {
                    n1.h.d();
                }
                mVarA6.k();
                if (mVarA6.z()) {
                    mVarA6.T(function0A2);
                } else {
                    mVarA6.g();
                }
                mVarA2 = n1.z4.a(mVarA6);
                n1.z4.b(mVarA2, d0VarB5, aVar9.e());
                n1.z4.b(mVarA2, i0VarF12, aVar9.g());
                function2B2 = aVar9.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                n1.z4.b(mVarA2, eVarE12, aVar9.f());
                g3Var = androidx.compose.foundation.layout.g3.a;
                androidx.compose.ui.e eVarR5 = androidx.compose.foundation.layout.p2.r(androidx.compose.foundation.layout.f3.d(g3Var, aVar7, 1.0f, false, 2, (Object) null), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(f3), ResortKeyFragment.ALPHA_INVISIBLE, 11, (Object) null);
                x2.d0 d0VarA8 = androidx.compose.foundation.layout.c0.a(jVar3.k(), aVar8.k(), mVarA6, 0);
                iHashCode3 = Long.hashCode(n1.h.b(mVarA6, 0));
                n1.i0 i0VarF13 = mVarA6.f();
                androidx.compose.ui.e eVarE13 = androidx.compose.ui.c.e(mVarA6, eVarR5);
                function0A3 = aVar9.a();
                if (mVarA6.B() == null) {
                    n1.h.d();
                }
                mVarA6.k();
                if (mVarA6.z()) {
                    mVarA6.T(function0A3);
                } else {
                    mVarA6.g();
                }
                mVarA3 = n1.z4.a(mVarA6);
                n1.z4.b(mVarA3, d0VarA8, aVar9.e());
                n1.z4.b(mVarA3, i0VarF13, aVar9.g());
                function2B3 = aVar9.b();
                if (mVarA3.z()) {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                } else {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                }
                n1.z4.b(mVarA3, eVarE13, aVar9.f());
                x2.d0 d0VarB6 = androidx.compose.foundation.layout.c3.b(jVar3.j(), aVar8.l(), mVarA6, 0);
                iHashCode4 = Long.hashCode(n1.h.b(mVarA6, 0));
                n1.i0 i0VarF14 = mVarA6.f();
                androidx.compose.ui.e eVarE14 = androidx.compose.ui.c.e(mVarA6, aVar7);
                function0A4 = aVar9.a();
                if (mVarA6.B() == null) {
                    n1.h.d();
                }
                mVarA6.k();
                if (mVarA6.z()) {
                    mVarA6.T(function0A4);
                } else {
                    mVarA6.g();
                }
                mVarA4 = n1.z4.a(mVarA6);
                n1.z4.b(mVarA4, d0VarB6, aVar9.e());
                n1.z4.b(mVarA4, i0VarF14, aVar9.g());
                function2B4 = aVar9.b();
                if (mVarA4.z()) {
                    mVarA4.G(Integer.valueOf(iHashCode4));
                    mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
                } else {
                    mVarA4.G(Integer.valueOf(iHashCode4));
                    mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
                }
                n1.z4.b(mVarA4, eVarE14, aVar9.f());
                androidx.compose.ui.e eVarR6 = androidx.compose.foundation.layout.i3.r(aVar7, x3.h.h(20));
                objN = mVarA6.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.w
                        public final Object invoke(Object obj) {
                            return CheckInCardKt.CardContent$lambda$0$0$0$0$0$0((g3.g0) obj);
                        }
                    };
                    mVarA6.G(objN);
                }
                i1.p7.e(dVar, (String) null, g3.u.f(eVarR6, false, (Function1) objN, 1, (Object) null), e3.a.a(R.color.vista_label, mVarA6, 0), mVarA6, (i6 & 14) | 48, 0);
                androidx.compose.ui.e eVarD3 = androidx.compose.foundation.layout.f3.d(g3Var, androidx.compose.foundation.layout.p2.r(aVar7, x3.h.h(f3), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 14, (Object) null), 1.0f, false, 2, (Object) null);
                x2.d0 d0VarA9 = androidx.compose.foundation.layout.c0.a(jVar3.k(), aVar8.k(), mVarA6, 0);
                iHashCode5 = Long.hashCode(n1.h.b(mVarA6, 0));
                n1.i0 i0VarF15 = mVarA6.f();
                androidx.compose.ui.e eVarE15 = androidx.compose.ui.c.e(mVarA6, eVarD3);
                function0A5 = aVar9.a();
                if (mVarA6.B() == null) {
                    n1.h.d();
                }
                mVarA6.k();
                if (mVarA6.z()) {
                    mVarA6.T(function0A5);
                } else {
                    mVarA6.g();
                }
                mVarA5 = n1.z4.a(mVarA6);
                n1.z4.b(mVarA5, d0VarA9, aVar9.e());
                n1.z4.b(mVarA5, i0VarF15, aVar9.g());
                function2B5 = aVar9.b();
                if (mVarA5.z()) {
                    mVarA5.G(Integer.valueOf(iHashCode5));
                    mVarA5.c(Integer.valueOf(iHashCode5), function2B5);
                } else {
                    mVarA5.G(Integer.valueOf(iHashCode5));
                    mVarA5.c(Integer.valueOf(iHashCode5), function2B5);
                }
                n1.z4.b(mVarA5, eVarE15, aVar9.f());
                Function3<? super androidx.compose.foundation.layout.f0, ? super n1.m, ? super Integer, Unit> function13 = function6;
                function10 = function9;
                jg.j(str, (androidx.compose.ui.e) null, e3.a.a(R.color.vista_on_surface, mVarA6, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().o(), mVarA6, (i6 >> 3) & 14, 0, 131066);
                i7 = i6 >> 6;
                jg.j(str2, androidx.compose.foundation.layout.p2.r(aVar7, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(4), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), e3.a.a(R.color.vista_on_surface_variant, mVarA6, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().e(), mVarA6, (i7 & 14) | 48, 0, 131064);
                mVarA6 = mVarA6;
                mVarA6.i();
                mVarA6.i();
                mVarA6.i();
                if (function10 == null) {
                    mVarA6.s(319357955);
                    mVarA6.q();
                } else {
                    mVarA6.s(564491198);
                    function10.invoke(g3Var, mVarA6, Integer.valueOf(6 | (i7 & 112)));
                    mVarA6.q();
                    Unit unit5 = Unit.INSTANCE;
                }
                mVarA6.i();
                function6 = function13;
                if (function6 == null) {
                    mVarA6.s(-1796960473);
                    mVarA6.q();
                } else {
                    mVarA6.s(911864858);
                    function6.invoke(g0Var, mVarA6, Integer.valueOf(6 | ((i6 >> 9) & 112)));
                    mVarA6.q();
                    Unit unit6 = Unit.INSTANCE;
                }
                mVarA6.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function7 = function10;
            } else {
                mVarA6.n();
                function7 = function5;
            }
            n1.m mVar4 = mVarA6;
            function8 = function6;
            w3VarC = mVar4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.x
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInCardKt.CardContent$lambda$1(dVar, str, str2, function7, function8, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        function6 = function4;
        i6 = i3;
        if ((i6 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA6.e(z, i6 & 1)) {
            if (i8 != 0) {
                function9 = null;
            } else {
                function9 = function5;
            }
            if (i4 != 0) {
                function6 = null;
            }
            if (n1.w.P()) {
                n1.w.Y(1050109048, i6, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CardContent (CheckInCard.kt:65)");
            }
            androidx.compose.ui.e.a aVar10 = androidx.compose.ui.e.a;
            float f4 = 16;
            androidx.compose.ui.e eVarN4 = androidx.compose.foundation.layout.p2.n(androidx.compose.foundation.layout.i3.h(aVar10, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), x3.h.h(f4));
            androidx.compose.foundation.layout.j jVar4 = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.f fVarR4 = jVar4.r(x3.h.h(f4));
            b2.e.a aVar11 = b2.e.a;
            x2.d0 d0VarA10 = androidx.compose.foundation.layout.c0.a(fVarR4, aVar11.k(), mVarA6, 6);
            iHashCode = Long.hashCode(n1.h.b(mVarA6, 0));
            n1.i0 i0VarF16 = mVarA6.f();
            androidx.compose.ui.e eVarE16 = androidx.compose.ui.c.e(mVarA6, eVarN4);
            z2.g.a aVar12 = z2.g.k0;
            function0A = aVar12.a();
            if (mVarA6.B() == null) {
                n1.h.d();
            }
            mVarA6.k();
            if (mVarA6.z()) {
                mVarA6.T(function0A);
            } else {
                mVarA6.g();
            }
            mVarA = n1.z4.a(mVarA6);
            n1.z4.b(mVarA, d0VarA10, aVar12.e());
            n1.z4.b(mVarA, i0VarF16, aVar12.g());
            function2B = aVar12.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE16, aVar12.f());
            g0Var = androidx.compose.foundation.layout.g0.a;
            androidx.compose.ui.e eVarB4 = androidx.compose.foundation.layout.i3.b(androidx.compose.foundation.layout.u1.a(androidx.compose.foundation.layout.i3.h(aVar10, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), androidx.compose.foundation.layout.w1.Min), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 3, (Object) null);
            x2.d0 d0VarB7 = androidx.compose.foundation.layout.c3.b(jVar4.j(), aVar11.l(), mVarA6, 0);
            iHashCode2 = Long.hashCode(n1.h.b(mVarA6, 0));
            n1.i0 i0VarF17 = mVarA6.f();
            androidx.compose.ui.e eVarE17 = androidx.compose.ui.c.e(mVarA6, eVarB4);
            function0A2 = aVar12.a();
            if (mVarA6.B() == null) {
                n1.h.d();
            }
            mVarA6.k();
            if (mVarA6.z()) {
                mVarA6.T(function0A2);
            } else {
                mVarA6.g();
            }
            mVarA2 = n1.z4.a(mVarA6);
            n1.z4.b(mVarA2, d0VarB7, aVar12.e());
            n1.z4.b(mVarA2, i0VarF17, aVar12.g());
            function2B2 = aVar12.b();
            if (mVarA2.z()) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            } else {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            n1.z4.b(mVarA2, eVarE17, aVar12.f());
            g3Var = androidx.compose.foundation.layout.g3.a;
            androidx.compose.ui.e eVarR7 = androidx.compose.foundation.layout.p2.r(androidx.compose.foundation.layout.f3.d(g3Var, aVar10, 1.0f, false, 2, (Object) null), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(f4), ResortKeyFragment.ALPHA_INVISIBLE, 11, (Object) null);
            x2.d0 d0VarA11 = androidx.compose.foundation.layout.c0.a(jVar4.k(), aVar11.k(), mVarA6, 0);
            iHashCode3 = Long.hashCode(n1.h.b(mVarA6, 0));
            n1.i0 i0VarF18 = mVarA6.f();
            androidx.compose.ui.e eVarE18 = androidx.compose.ui.c.e(mVarA6, eVarR7);
            function0A3 = aVar12.a();
            if (mVarA6.B() == null) {
                n1.h.d();
            }
            mVarA6.k();
            if (mVarA6.z()) {
                mVarA6.T(function0A3);
            } else {
                mVarA6.g();
            }
            mVarA3 = n1.z4.a(mVarA6);
            n1.z4.b(mVarA3, d0VarA11, aVar12.e());
            n1.z4.b(mVarA3, i0VarF18, aVar12.g());
            function2B3 = aVar12.b();
            if (mVarA3.z()) {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
            } else {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
            }
            n1.z4.b(mVarA3, eVarE18, aVar12.f());
            x2.d0 d0VarB8 = androidx.compose.foundation.layout.c3.b(jVar4.j(), aVar11.l(), mVarA6, 0);
            iHashCode4 = Long.hashCode(n1.h.b(mVarA6, 0));
            n1.i0 i0VarF19 = mVarA6.f();
            androidx.compose.ui.e eVarE19 = androidx.compose.ui.c.e(mVarA6, aVar10);
            function0A4 = aVar12.a();
            if (mVarA6.B() == null) {
                n1.h.d();
            }
            mVarA6.k();
            if (mVarA6.z()) {
                mVarA6.T(function0A4);
            } else {
                mVarA6.g();
            }
            mVarA4 = n1.z4.a(mVarA6);
            n1.z4.b(mVarA4, d0VarB8, aVar12.e());
            n1.z4.b(mVarA4, i0VarF19, aVar12.g());
            function2B4 = aVar12.b();
            if (mVarA4.z()) {
                mVarA4.G(Integer.valueOf(iHashCode4));
                mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
            } else {
                mVarA4.G(Integer.valueOf(iHashCode4));
                mVarA4.c(Integer.valueOf(iHashCode4), function2B4);
            }
            n1.z4.b(mVarA4, eVarE19, aVar12.f());
            androidx.compose.ui.e eVarR8 = androidx.compose.foundation.layout.i3.r(aVar10, x3.h.h(20));
            objN = mVarA6.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.w
                    public final Object invoke(Object obj) {
                        return CheckInCardKt.CardContent$lambda$0$0$0$0$0$0((g3.g0) obj);
                    }
                };
                mVarA6.G(objN);
            }
            i1.p7.e(dVar, (String) null, g3.u.f(eVarR8, false, (Function1) objN, 1, (Object) null), e3.a.a(R.color.vista_label, mVarA6, 0), mVarA6, (i6 & 14) | 48, 0);
            androidx.compose.ui.e eVarD4 = androidx.compose.foundation.layout.f3.d(g3Var, androidx.compose.foundation.layout.p2.r(aVar10, x3.h.h(f4), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 14, (Object) null), 1.0f, false, 2, (Object) null);
            x2.d0 d0VarA12 = androidx.compose.foundation.layout.c0.a(jVar4.k(), aVar11.k(), mVarA6, 0);
            iHashCode5 = Long.hashCode(n1.h.b(mVarA6, 0));
            n1.i0 i0VarF110 = mVarA6.f();
            androidx.compose.ui.e eVarE110 = androidx.compose.ui.c.e(mVarA6, eVarD4);
            function0A5 = aVar12.a();
            if (mVarA6.B() == null) {
                n1.h.d();
            }
            mVarA6.k();
            if (mVarA6.z()) {
                mVarA6.T(function0A5);
            } else {
                mVarA6.g();
            }
            mVarA5 = n1.z4.a(mVarA6);
            n1.z4.b(mVarA5, d0VarA12, aVar12.e());
            n1.z4.b(mVarA5, i0VarF110, aVar12.g());
            function2B5 = aVar12.b();
            if (mVarA5.z()) {
                mVarA5.G(Integer.valueOf(iHashCode5));
                mVarA5.c(Integer.valueOf(iHashCode5), function2B5);
            } else {
                mVarA5.G(Integer.valueOf(iHashCode5));
                mVarA5.c(Integer.valueOf(iHashCode5), function2B5);
            }
            n1.z4.b(mVarA5, eVarE110, aVar12.f());
            Function3<? super androidx.compose.foundation.layout.f0, ? super n1.m, ? super Integer, Unit> function14 = function6;
            function10 = function9;
            jg.j(str, (androidx.compose.ui.e) null, e3.a.a(R.color.vista_on_surface, mVarA6, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().o(), mVarA6, (i6 >> 3) & 14, 0, 131066);
            i7 = i6 >> 6;
            jg.j(str2, androidx.compose.foundation.layout.p2.r(aVar10, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(4), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), e3.a.a(R.color.vista_on_surface_variant, mVarA6, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().e(), mVarA6, (i7 & 14) | 48, 0, 131064);
            mVarA6 = mVarA6;
            mVarA6.i();
            mVarA6.i();
            mVarA6.i();
            if (function10 == null) {
                mVarA6.s(319357955);
                mVarA6.q();
            } else {
                mVarA6.s(564491198);
                function10.invoke(g3Var, mVarA6, Integer.valueOf(6 | (i7 & 112)));
                mVarA6.q();
                Unit unit7 = Unit.INSTANCE;
            }
            mVarA6.i();
            function6 = function14;
            if (function6 == null) {
                mVarA6.s(-1796960473);
                mVarA6.q();
            } else {
                mVarA6.s(911864858);
                function6.invoke(g0Var, mVarA6, Integer.valueOf(6 | ((i6 >> 9) & 112)));
                mVarA6.q();
                Unit unit8 = Unit.INSTANCE;
            }
            mVarA6.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            function7 = function10;
        } else {
            mVarA6.n();
            function7 = function5;
        }
        n1.m mVar5 = mVarA6;
        function8 = function6;
        w3VarC = mVar5.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.x
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInCardKt.CardContent$lambda$1(dVar, str, str2, function7, function8, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CardContent$lambda$0$0$0$0$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.v(g0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CardContent$lambda$1(m2.d dVar, String str, String str2, Function3 function3, Function3 function4, int i, int i2, n1.m mVar, int i3) {
        CardContent(dVar, str, str2, function3, function4, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:31:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    /* JADX WARN: Code duplicated, block: B:36:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
    public static final void CheckInCard(@NotNull final Function2<? super n1.m, ? super Integer, Unit> function2, @NotNull final Function3<? super androidx.compose.foundation.layout.f0, ? super n1.m, ? super Integer, Unit> function3, @Nullable androidx.compose.ui.e eVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        boolean z;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        n1.w3 w3VarC;
        androidx.compose.ui.e eVar4;
        Intrinsics.checkNotNullParameter(function2, "header");
        Intrinsics.checkNotNullParameter(function3, ActivationAction.CONTENT);
        n1.m mVarA = mVar.A(807891736);
        if ((i & 6) == 0) {
            i3 = (mVarA.P(function2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(function3) ? 32 : 16;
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
                    n1.w.Y(807891736, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInCard (CheckInCard.kt:42)");
                }
                androidx.compose.ui.e eVarH = androidx.compose.foundation.layout.i3.h(eVar4, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null);
                o0.a aVarB = ShapeKt.getVistaShapes().b();
                androidx.compose.ui.e eVar5 = eVar4;
                i1.c1 c1Var = i1.c1.a;
                float fH = x3.h.h(16);
                int i5 = i1.c1.b;
                i1.g1.c(eVarH, aVarB, c1Var.b(androidx.compose.ui.graphics.i0.b.k(), 0L, 0L, 0L, mVarA, (i5 << 12) | 6, 14), c1Var.c(fH, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, mVarA, (i5 << 18) | 6, 62), (androidx.compose.foundation.t) null, v1.v.e(2113888998, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.u
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CheckInCardKt.CheckInCard$lambda$0(function2, function3, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, 196608, 16);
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
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.v
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInCardKt.CheckInCard$lambda$1(function2, function3, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
                n1.w.Y(807891736, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInCard (CheckInCard.kt:42)");
            }
            androidx.compose.ui.e eVarH2 = androidx.compose.foundation.layout.i3.h(eVar4, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null);
            o0.a aVarB2 = ShapeKt.getVistaShapes().b();
            androidx.compose.ui.e eVar6 = eVar4;
            i1.c1 c1Var2 = i1.c1.a;
            float fH2 = x3.h.h(16);
            int i6 = i1.c1.b;
            i1.g1.c(eVarH2, aVarB2, c1Var2.b(androidx.compose.ui.graphics.i0.b.k(), 0L, 0L, 0L, mVarA, (i6 << 12) | 6, 14), c1Var2.c(fH2, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, mVarA, (i6 << 18) | 6, 62), (androidx.compose.foundation.t) null, v1.v.e(2113888998, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.u
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInCardKt.CheckInCard$lambda$0(function2, function3, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, 196608, 16);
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
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.v
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInCardKt.CheckInCard$lambda$1(function2, function3, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInCard$lambda$0(Function2 function2, Function3 function3, androidx.compose.foundation.layout.f0 f0Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$Card");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(2113888998, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInCard.<anonymous> (CheckInCard.kt:51)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVar, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, aVar);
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
            n1.m mVarA = n1.z4.a(mVar);
            n1.z4.b(mVarA, d0VarA, aVar2.e());
            n1.z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            function2.invoke(mVar, 0);
            function3.invoke(g0Var, mVar, 6);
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
    public static final Unit CheckInCard$lambda$1(Function2 function2, Function3 function3, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        CheckInCard(function2, function3, eVar, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void CompleteCheckInCard(@NotNull Function3<? super androidx.compose.foundation.layout.f0, ? super n1.m, ? super Integer, Unit> function3, @Nullable n1.m mVar, final int i) {
        int i2;
        final Function3<? super androidx.compose.foundation.layout.f0, ? super n1.m, ? super Integer, Unit> function4;
        Intrinsics.checkNotNullParameter(function3, ActivationAction.CONTENT);
        n1.m mVarA = mVar.A(-1323975519);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(function3) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1323975519, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CompleteCheckInCard (CheckInCard.kt:120)");
            }
            function4 = function3;
            CheckInCard(ComposableSingletons$CheckInCardKt.INSTANCE.getLambda$93223411$resort_olci_release(), function4, null, mVarA, ((i2 << 3) & 112) | 6, 4);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            function4 = function3;
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.q
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInCardKt.CompleteCheckInCard$lambda$0(function4, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CompleteCheckInCard$lambda$0(Function3 function3, int i, n1.m mVar, int i2) {
        CompleteCheckInCard(function3, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void EditButton(@Nullable androidx.compose.ui.e eVar, @NotNull final String str, @NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        final androidx.compose.ui.e eVar2;
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        n1.m mVarA = mVar.A(1433131771);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function0) ? 256 : 128;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            androidx.compose.ui.e eVar3 = i4 != 0 ? androidx.compose.ui.e.a : eVar;
            if (n1.w.P()) {
                n1.w.Y(1433131771, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.EditButton (CheckInCard.kt:142)");
            }
            CheckInButtonKt.CheckInOutlinedButton(function0, str, androidx.compose.foundation.layout.i3.i(eVar3, x3.h.h(34)), null, mVarA, (i3 & 112) | ((i3 >> 6) & 14), 8);
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar2 = eVar3;
        } else {
            mVarA.n();
            eVar2 = eVar;
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.r
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInCardKt.EditButton$lambda$0(eVar2, str, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditButton$lambda$0(androidx.compose.ui.e eVar, String str, Function0 function0, int i, int i2, n1.m mVar, int i3) {
        EditButton(eVar, str, function0, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void IncompleteCheckInCard(@NotNull Function3<? super androidx.compose.foundation.layout.f0, ? super n1.m, ? super Integer, Unit> function3, @Nullable n1.m mVar, final int i) {
        int i2;
        final Function3<? super androidx.compose.foundation.layout.f0, ? super n1.m, ? super Integer, Unit> function4;
        Intrinsics.checkNotNullParameter(function3, ActivationAction.CONTENT);
        n1.m mVarA = mVar.A(-960395236);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(function3) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-960395236, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.IncompleteCheckInCard (CheckInCard.kt:130)");
            }
            function4 = function3;
            CheckInCard(ComposableSingletons$CheckInCardKt.INSTANCE.m311getLambda$536856338$resort_olci_release(), function4, null, mVarA, ((i2 << 3) & 112) | 6, 4);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            function4 = function3;
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.s
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInCardKt.IncompleteCheckInCard$lambda$0(function4, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IncompleteCheckInCard$lambda$0(Function3 function3, int i, n1.m mVar, int i2) {
        IncompleteCheckInCard(function3, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void RequiredCardPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(268188612);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(268188612, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.RequiredCardPreview (CheckInCard.kt:167)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInCardKt.INSTANCE.getLambda$1201567707$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.t
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInCardKt.RequiredCardPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RequiredCardPreview$lambda$0(int i, n1.m mVar, int i2) {
        RequiredCardPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
