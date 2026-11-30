package com.disney.wdpro.eservices_ui.olci.ui.cards;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ArrivalTimeCard;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CardButtonsCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticCopiesCommons;
import com.disney.wdpro.eservices_ui.olci.ui.cards.CheckInArrivalTimeCardKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInCardKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTextFieldKt;
import com.disney.wdpro.eservices_ui.olci.ui.screens.CheckInScreenKt;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInInfo;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInMainError;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.CheckInMainErrorType;
import com.disney.wdpro.eservices_ui.olci.ui.theme.ThemeKt;
import e3.i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m2.d;
import n1.b3;
import n1.i0;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;
import x2.d0;
import x3.h;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aC\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a8\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00070\u0010¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u000f\u0010\u0016\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInArrivalTime;", "checkInArrivalTimeInfo", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeCard;", "arrivalTimeCardCopies", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticCopiesCommons;", "commonCopies", "Lkotlin/Function0;", "", "onArrivalTimeClick", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainError;", "checkIncompleteError", "CheckInArrivalTime", "(Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInInfo$CheckInArrivalTime;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeCard;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/CheckInStaticCopiesCommons;Lkotlin/jvm/functions/Function0;Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/CheckInMainError;Ln1/m;I)V", "", "title", "subtitle", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f3;", "Lkotlin/ExtensionFunctionType;", "button", "ArrivalTimeCardContent", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Ln1/m;I)V", "CheckInArrivalTimePreview", "(Ln1/m;I)V", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInArrivalTimeCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInArrivalTimeCard.kt\ncom/disney/wdpro/eservices_ui/olci/ui/cards/CheckInArrivalTimeCardKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,126:1\n113#2:127\n113#2:128\n113#2:129\n113#2:130\n99#3:131\n96#3,9:132\n106#3:171\n80#4,6:141\n87#4,3:156\n90#4,2:165\n94#4:170\n391#5,9:147\n400#5,3:167\n4360#6,6:159\n*S KotlinDebug\n*F\n+ 1 CheckInArrivalTimeCard.kt\ncom/disney/wdpro/eservices_ui/olci/ui/cards/CheckInArrivalTimeCardKt\n*L\n43#1:127\n68#1:128\n69#1:129\n70#1:130\n66#1:131\n66#1:132,9\n66#1:171\n66#1:141,6\n66#1:156,3\n66#1:165,2\n66#1:170\n66#1:147,9\n66#1:167,3\n66#1:159,6\n*E\n"})
public final class CheckInArrivalTimeCardKt {
    public static final void ArrivalTimeCardContent(@NotNull String str, @NotNull String str2, @NotNull Function3<? super f3, ? super m, ? super Integer, Unit> function3, @Nullable m mVar, final int i) {
        int i2;
        final String str3;
        final String str4;
        final Function3<? super f3, ? super m, ? super Integer, Unit> function4;
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "subtitle");
        Intrinsics.checkNotNullParameter(function3, "button");
        m mVarA = mVar.A(1283016051);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(function3) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (w.P()) {
                w.Y(1283016051, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.cards.ArrivalTimeCardContent (CheckInArrivalTimeCard.kt:84)");
            }
            str3 = str;
            str4 = str2;
            function4 = function3;
            CheckInCardKt.CardContent(i.b(d.k, R.drawable.icon_arrival_time, mVarA, 6), str3, str4, function4, null, mVarA, (i2 << 3) & 8176, 16);
            if (w.P()) {
                w.X();
            }
        } else {
            str3 = str;
            str4 = str2;
            function4 = function3;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: on.e
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInArrivalTimeCardKt.ArrivalTimeCardContent$lambda$0(str3, str4, function4, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ArrivalTimeCardContent$lambda$0(String str, String str2, Function3 function3, int i, m mVar, int i2) {
        ArrivalTimeCardContent(str, str2, function3, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CheckInArrivalTime(@NotNull final CheckInInfo.CheckInArrivalTime checkInArrivalTime, @Nullable final ArrivalTimeCard arrivalTimeCard, @Nullable final CheckInStaticCopiesCommons checkInStaticCopiesCommons, @NotNull final Function0<Unit> function0, @Nullable final CheckInMainError checkInMainError, @Nullable m mVar, final int i) {
        int i2;
        ArrivalTimeCard arrivalTimeCard2;
        CheckInMainError checkInMainError2;
        Intrinsics.checkNotNullParameter(checkInArrivalTime, "checkInArrivalTimeInfo");
        Intrinsics.checkNotNullParameter(function0, "onArrivalTimeClick");
        m mVarA = mVar.A(1761267358);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(checkInArrivalTime) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            arrivalTimeCard2 = arrivalTimeCard;
            i2 |= mVarA.changed(arrivalTimeCard2) ? 32 : 16;
        } else {
            arrivalTimeCard2 = arrivalTimeCard;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.changed(checkInStaticCopiesCommons) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            checkInMainError2 = checkInMainError;
            i2 |= mVarA.changed(checkInMainError2) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        } else {
            checkInMainError2 = checkInMainError;
        }
        if (mVarA.e((i2 & 9363) != 9362, i2 & 1)) {
            if (w.P()) {
                w.Y(1761267358, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.cards.CheckInArrivalTime (CheckInArrivalTimeCard.kt:40)");
            }
            final ArrivalTimeCard arrivalTimeCard3 = arrivalTimeCard2;
            final CheckInMainError checkInMainError3 = checkInMainError2;
            CheckInCardKt.CheckInCard(v.e(-355664528, true, new Function2() { // from class: on.b
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInArrivalTimeCardKt.CheckInArrivalTime$lambda$0(checkInArrivalTime, checkInStaticCopiesCommons, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), v.e(769182335, true, new Function3() { // from class: on.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInArrivalTimeCardKt.CheckInArrivalTime$lambda$1(arrivalTimeCard3, checkInArrivalTime, checkInMainError3, checkInStaticCopiesCommons, function0, (f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), p2.r(e.a, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, h.h(20), 7, (Object) null), mVarA, 438, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: on.d
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInArrivalTimeCardKt.CheckInArrivalTime$lambda$2(checkInArrivalTime, arrivalTimeCard, checkInStaticCopiesCommons, function0, checkInMainError, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInArrivalTime$lambda$0(CheckInInfo.CheckInArrivalTime checkInArrivalTime, CheckInStaticCopiesCommons checkInStaticCopiesCommons, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-355664528, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.cards.CheckInArrivalTime.<anonymous> (CheckInArrivalTimeCard.kt:44)");
            }
            CheckInScreenKt.StatusHeader(checkInArrivalTime.isCompleted(), checkInStaticCopiesCommons != null ? checkInStaticCopiesCommons.getCardStatus() : null, mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x004c A[PHI: r7
  0x004c: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v8 java.lang.String) binds: [B:19:0x003f, B:23:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x0129  */
    public static final Unit CheckInArrivalTime$lambda$1(final ArrivalTimeCard arrivalTimeCard, final CheckInInfo.CheckInArrivalTime checkInArrivalTime, CheckInMainError checkInMainError, final CheckInStaticCopiesCommons checkInStaticCopiesCommons, final Function0 function0, f0 f0Var, m mVar, int i) {
        String str;
        Intrinsics.checkNotNullParameter(f0Var, "$this$CheckInCard");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (w.P()) {
                w.Y(769182335, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.cards.CheckInArrivalTime.<anonymous> (CheckInArrivalTimeCard.kt:50)");
            }
            String title = arrivalTimeCard != null ? arrivalTimeCard.getTitle() : null;
            if (title == null) {
                title = "";
            }
            String arrivalTime = checkInArrivalTime.getArrivalTime();
            if (arrivalTime == null) {
                arrivalTime = arrivalTimeCard != null ? arrivalTimeCard.getDescriptionNotSelected() : null;
                str = arrivalTime != null ? arrivalTime : "";
            }
            ArrivalTimeCardContent(title, str, v.e(-930968443, true, new Function3() { // from class: on.a
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInArrivalTimeCardKt.CheckInArrivalTime$lambda$1$0(checkInArrivalTime, checkInStaticCopiesCommons, arrivalTimeCard, function0, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVar, 54), mVar, 384);
            if ((checkInMainError != null ? checkInMainError.getType() : null) instanceof CheckInMainErrorType.IncompleteCheckInInfoError) {
                Boolean boolIsCompleted = checkInArrivalTime.isCompleted();
                Intrinsics.checkNotNull(boolIsCompleted);
                if (boolIsCompleted.booleanValue()) {
                    mVar.s(1058025123);
                } else {
                    mVar.s(1061188828);
                    float f = 16;
                    e eVarR = p2.r(e.a, h.h(f), ResortKeyFragment.ALPHA_INVISIBLE, h.h(f), h.h(f), 2, (Object) null);
                    d0 d0VarB = c3.b(j.a.j(), b2.e.a.l(), mVar, 0);
                    int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
                    i0 i0VarF = mVar.f();
                    e eVarE = c.e(mVar, eVarR);
                    g.a aVar = g.k0;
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
                    m mVarA = z4.a(mVar);
                    z4.b(mVarA, d0VarB, aVar.e());
                    z4.b(mVarA, i0VarF, aVar.g());
                    Function2 function2B = aVar.b();
                    if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE, aVar.f());
                    g3 g3Var = g3.a;
                    CheckInTextFieldKt.SupportingError(arrivalTimeCard != null ? arrivalTimeCard.getRequiredError() : null, mVar, 0, 0);
                    mVar.i();
                }
            } else {
                mVar.s(1058025123);
            }
            mVar.q();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInArrivalTime$lambda$1$0(CheckInInfo.CheckInArrivalTime checkInArrivalTime, CheckInStaticCopiesCommons checkInStaticCopiesCommons, ArrivalTimeCard arrivalTimeCard, Function0 function0, f3 f3Var, m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$ArrivalTimeCardContent");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (w.P()) {
                w.Y(-930968443, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.cards.CheckInArrivalTime.<anonymous>.<anonymous> (CheckInArrivalTimeCard.kt:55)");
            }
            Boolean boolIsCompleted = checkInArrivalTime.isCompleted();
            CardButtonsCopies cardButtons = checkInStaticCopiesCommons != null ? checkInStaticCopiesCommons.getCardButtons() : null;
            String primaryButtonText = arrivalTimeCard != null ? arrivalTimeCard.getPrimaryButtonText() : null;
            if (primaryButtonText == null) {
                primaryButtonText = "";
            }
            CheckInScreenKt.CheckInCardButton(boolIsCompleted, null, cardButtons, primaryButtonText, function0, mVar, 0, 2);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInArrivalTime$lambda$2(CheckInInfo.CheckInArrivalTime checkInArrivalTime, ArrivalTimeCard arrivalTimeCard, CheckInStaticCopiesCommons checkInStaticCopiesCommons, Function0 function0, CheckInMainError checkInMainError, int i, m mVar, int i2) {
        CheckInArrivalTime(checkInArrivalTime, arrivalTimeCard, checkInStaticCopiesCommons, function0, checkInMainError, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CheckInArrivalTimePreview(@Nullable m mVar, final int i) {
        m mVarA = mVar.A(-1020543195);
        if (mVarA.e(i != 0, i & 1)) {
            if (w.P()) {
                w.Y(-1020543195, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.cards.CheckInArrivalTimePreview (CheckInArrivalTimeCard.kt:95)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInArrivalTimeCardKt.INSTANCE.m300getLambda$1155952452$resort_olci_release(), mVarA, 6);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: on.f
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInArrivalTimeCardKt.CheckInArrivalTimePreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInArrivalTimePreview$lambda$0(int i, m mVar, int i2) {
        CheckInArrivalTimePreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
