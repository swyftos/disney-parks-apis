package dl0;

import android.content.Context;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam.OrionJamPurchaseModalScreenContent;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.titleItem.TitleItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.ChoicesFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.ChoicesResponseFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat;
import i1.jg;
import i1.p7;
import i1.z7;
import j3.g3;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import l2.C0077v;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a]\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001aM\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001aO\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u00122\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a=\u0010 \u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b \u0010!\u001a)\u0010$\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010#\u001a\u00020\"H\u0003¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/ChoicesFormat$CarouselFormat;", "carousel", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "reply", "Lkotlin/Function1;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;", "", "onSelection", "Landroidx/compose/ui/graphics/i0;", "dotsActiveColor", "dotsInActiveColor", "Lx3/h;", "dotsSize", OrionJamPurchaseModalScreenContent.PluralTemplates.DEFAULT_PLURAL_SUFFIX_PLURAL, "(Landroidx/compose/ui/e;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/ChoicesFormat$CarouselFormat;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;Lkotlin/jvm/functions/Function1;JJFLn1/m;II)V", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$TitleItemWithInteractions;", "optionItems", "Ll0/d1;", "pagerState", "Lkotlinx/coroutines/p0;", "scope", "E", "(Landroidx/compose/ui/e;Ljava/util/List;Ll0/d1;JJFLkotlinx/coroutines/p0;Ln1/m;I)V", "imageCornerRadius", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$ImageAsset;", "image", "item", "p", "(FLandroidx/compose/ui/e;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$ImageAsset;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$TitleItemWithInteractions;Lkotlin/jvm/functions/Function1;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;Ln1/m;I)V", "A", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$TitleItemWithInteractions;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;Ln1/m;I)V", "", "isSelected", "y", "(Landroidx/compose/ui/e;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$ImageAsset;ZLn1/m;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCarouselEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarouselEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/CarouselEntryKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Composer.kt\nandroidx/compose/runtime/Updater\n+ 11 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 12 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 13 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,408:1\n113#2:409\n607#3:410\n604#3,6:411\n1282#4,3:417\n1285#4,3:421\n1282#4,6:438\n1282#4,6:518\n1282#4,6:532\n1282#4,6:574\n1282#4,6:580\n1282#4,6:667\n1282#4,6:718\n605#5:420\n360#6,3:424\n360#6,7:427\n363#6,4:434\n360#6,7:590\n87#7:444\n84#7,9:445\n94#7:531\n87#7,6:597\n87#7,6:630\n94#7:666\n94#7:676\n80#8,6:454\n87#8,3:469\n90#8,2:478\n80#8,6:491\n87#8,3:506\n90#8,2:515\n94#8:526\n94#8:530\n80#8,6:547\n87#8,3:562\n90#8,2:571\n94#8:588\n80#8,6:603\n87#8,3:618\n90#8,2:627\n80#8,6:636\n87#8,3:651\n90#8,2:660\n94#8:665\n94#8:675\n80#8,6:686\n87#8,3:701\n90#8,2:710\n94#8:716\n80#8,6:734\n87#8,3:749\n90#8,2:758\n94#8:763\n391#9,9:460\n400#9:480\n391#9,9:497\n400#9:517\n401#9,2:524\n401#9,2:528\n391#9,9:553\n400#9:573\n401#9,2:586\n391#9,9:609\n400#9:629\n391#9,9:642\n400#9,3:662\n401#9,2:673\n391#9,9:692\n400#9:712\n401#9,2:714\n391#9,9:740\n400#9,3:760\n4360#10,6:472\n4360#10,6:509\n4360#10,6:565\n4360#10,6:621\n4360#10,6:654\n4360#10,6:704\n4360#10,6:752\n99#11:481\n96#11,9:482\n106#11:527\n99#11:538\n97#11,8:539\n106#11:589\n70#12:677\n68#12,8:678\n77#12:717\n70#12:724\n67#12,9:725\n77#12:764\n75#13:713\n*S KotlinDebug\n*F\n+ 1 CarouselEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/CarouselEntryKt\n*L\n79#1:409\n89#1:410\n89#1:411,6\n89#1:417,3\n89#1:421,3\n92#1:438,6\n114#1:518,6\n175#1:532,6\n195#1:574,6\n199#1:580,6\n303#1:667,6\n126#1:718,6\n89#1:420\n97#1:424,3\n98#1:427,7\n97#1:434,4\n222#1:590,7\n105#1:444\n105#1:445,9\n105#1:531\n266#1:597,6\n274#1:630,6\n274#1:666\n266#1:676\n105#1:454,6\n105#1:469,3\n105#1:478,2\n106#1:491,6\n106#1:506,3\n106#1:515,2\n106#1:526\n105#1:530\n171#1:547,6\n171#1:562,3\n171#1:571,2\n171#1:588\n266#1:603,6\n266#1:618,3\n266#1:627,2\n274#1:636,6\n274#1:651,3\n274#1:660,2\n274#1:665\n266#1:675\n328#1:686,6\n328#1:701,3\n328#1:710,2\n328#1:716\n123#1:734,6\n123#1:749,3\n123#1:758,2\n123#1:763\n105#1:460,9\n105#1:480\n106#1:497,9\n106#1:517\n106#1:524,2\n105#1:528,2\n171#1:553,9\n171#1:573\n171#1:586,2\n266#1:609,9\n266#1:629\n274#1:642,9\n274#1:662,3\n266#1:673,2\n328#1:692,9\n328#1:712\n328#1:714,2\n123#1:740,9\n123#1:760,3\n105#1:472,6\n106#1:509,6\n171#1:565,6\n266#1:621,6\n274#1:654,6\n328#1:704,6\n123#1:752,6\n106#1:481\n106#1:482,9\n106#1:527\n171#1:538\n171#1:539,8\n171#1:589\n328#1:677\n328#1:678,8\n328#1:717\n123#1:724\n123#1:725,9\n123#1:764\n337#1:713\n*E\n"})
public final class s {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.CarouselEntryKt$IndicatorDots$2$1$1$1$1", f = "CarouselEntry.kt", i = {}, l = {197}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ l0.d1 p;
        final /* synthetic */ int q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l0.d1 d1Var, int i, Continuation<? super a> continuation) {
            super(2, continuation);
            this.p = d1Var;
            this.q = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.p, this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                l0.d1 d1Var = this.p;
                int i2 = this.q;
                this.o = 1;
                if (l0.d1.j(d1Var, i2, 0.0f, (a0.k) null, this, 6, (Object) null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private static final void A(final TitleItem.TitleItemWithInteractions titleItemWithInteractions, final androidx.compose.ui.e eVar, Function1<? super OptionItem, Unit> function1, Message message, n1.m mVar, final int i) {
        int i2;
        final Function1<? super OptionItem, Unit> function2;
        final Message message2;
        int i3;
        n1.m mVarA = mVar.A(1858020155);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(titleItemWithInteractions) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(eVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(message) ? 2048 : 1024;
        }
        int i4 = i2;
        if (mVarA.e((i4 & 1171) != 1170, i4 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1858020155, i4, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.CarouselTextColumn (CarouselEntry.kt:264)");
            }
            androidx.compose.ui.e eVarF = i3.f(eVar, 0.0f, 1, (Object) null);
            sl0.a.c cVar = sl0.a.c.a;
            androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.p2.r(eVarF, cVar.f(), cVar.f(), cVar.f(), 0.0f, 8, (Object) null);
            b2.e.a aVar = b2.e.a;
            b2.e.b bVarG = aVar.g();
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(jVar.d(), bVarG, mVarA, 54);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarR);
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
            z4.b(mVarA2, d0VarA, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            androidx.compose.ui.e eVarA = androidx.compose.foundation.layout.g0.a.a(androidx.compose.ui.e.a, 1.0f, true);
            x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(jVar.e(), aVar.g(), mVarA, 54);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarA);
            Function0 function0A2 = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            n1.m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarA2, aVar2.e());
            z4.b(mVarA3, i0VarF2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar2.f());
            androidx.compose.ui.e eVarR2 = androidx.compose.foundation.layout.p2.r(eVar, 0.0f, 0.0f, 0.0f, cVar.c(), 7, (Object) null);
            String title = titleItemWithInteractions.getTitleItem().getTitle();
            u3.j.a aVar3 = u3.j.b;
            int iA = aVar3.a();
            z7 z7Var = z7.a;
            int i5 = z7.b;
            g3 g3VarE = z7Var.e(mVarA, i5).E();
            u3.v.a aVar4 = u3.v.a;
            jg.j(title, eVarR2, 0L, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(iA), 0L, aVar4.b(), false, 1, 0, (Function1) null, g3VarE, mVarA, 0, 24960, 109564);
            mVarA = mVarA;
            String subTitle = titleItemWithInteractions.getTitleItem().getSubTitle();
            if (subTitle == null) {
                mVarA.s(1913643398);
                mVarA.q();
                i3 = i4;
            } else {
                mVarA.s(1913643399);
                i3 = i4;
                jg.j(subTitle, eVar, 0L, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(aVar3.a()), 0L, aVar4.b(), false, 3, 0, (Function1) null, z7Var.e(mVarA, i5).g(), mVarA, i4 & 112, 24960, 109564);
                mVarA = mVarA;
                Unit unit = Unit.INSTANCE;
                mVarA.q();
            }
            mVarA.i();
            final OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem = (OptionItem.TypedOptionItem.TitleOptionItem) CollectionsKt.firstOrNull(titleItemWithInteractions.getInteractionItems());
            if (titleOptionItem == null) {
                mVarA.s(803103494);
                mVarA.q();
                function2 = function1;
                message2 = message;
            } else {
                mVarA.s(803103495);
                message2 = message;
                boolean z = message2 == null;
                int i6 = i3;
                boolean zP = mVarA.P(titleOptionItem) | ((i6 & 896) == 256);
                Object objN = mVarA.N();
                if (zP || objN == n1.m.a.a()) {
                    function2 = function1;
                    objN = new Function0() { // from class: dl0.f
                        public final Object invoke() {
                            return s.B(function2, titleOptionItem);
                        }
                    };
                    mVarA.G(objN);
                } else {
                    function2 = function1;
                }
                i1.y0.m((Function0) objN, eVar, z, (androidx.compose.ui.graphics.x1) null, (i1.q0) null, (i1.s0) null, (androidx.compose.foundation.t) null, (androidx.compose.foundation.layout.s2) null, (f0.m) null, v1.v.e(-253066099, true, new Function3() { // from class: dl0.g
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return s.C(titleOptionItem, message2, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, (i6 & 112) | 805306368, 504);
                Unit unit2 = Unit.INSTANCE;
                mVarA.q();
            }
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            function2 = function1;
            message2 = message;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            final Message message3 = message2;
            final Function1<? super OptionItem, Unit> function3 = function2;
            w3VarC.a(new Function2() { // from class: dl0.h
                public final Object invoke(Object obj, Object obj2) {
                    return s.D(titleItemWithInteractions, eVar, function3, message3, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(Function1 function1, OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem) {
        function1.invoke(titleOptionItem);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem, Message message, f3 f3Var, n1.m mVar, int i) {
        long carouselButtonTextDisabled;
        Intrinsics.checkNotNullParameter(f3Var, "$this$TextButton");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-253066099, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.CarouselTextColumn.<anonymous>.<anonymous>.<anonymous> (CarouselEntry.kt:305)");
            }
            String title = titleOptionItem.getTitleItem().getTitle();
            int iA = u3.j.b.a();
            if (message == null) {
                mVar.s(-1424323349);
                carouselButtonTextDisabled = sl0.k.j(z7.a, mVar, z7.b).getCarousel().getCarouselButtonText();
                mVar.q();
            } else {
                mVar.s(-1424211997);
                carouselButtonTextDisabled = sl0.k.j(z7.a, mVar, z7.b).getCarousel().getCarouselButtonTextDisabled();
                mVar.q();
            }
            jg.j(title, (androidx.compose.ui.e) null, carouselButtonTextDisabled, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(iA), 0L, 0, false, 1, 0, (Function1) null, (g3) null, mVar, 0, 24576, 244730);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(TitleItem.TitleItemWithInteractions titleItemWithInteractions, androidx.compose.ui.e eVar, Function1 function1, Message message, int i, n1.m mVar, int i2) {
        A(titleItemWithInteractions, eVar, function1, message, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void E(final androidx.compose.ui.e eVar, final List<TitleItem.TitleItemWithInteractions> list, final l0.d1 d1Var, final long j, final long j2, final float f, final kotlinx.coroutines.p0 p0Var, n1.m mVar, final int i) {
        int i2;
        List<TitleItem.TitleItemWithInteractions> list2;
        androidx.compose.ui.e eVar2 = eVar;
        n1.m mVarA = mVar.A(193351081);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            list2 = list;
            i2 |= mVarA.P(list2) ? 32 : 16;
        } else {
            list2 = list;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.changed(d1Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.x(j) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.x(j2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= mVarA.u(f) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= mVarA.P(p0Var) ? 1048576 : 524288;
        }
        if (mVarA.e((599187 & i2) != 599186, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(193351081, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.IndicatorDots (CarouselEntry.kt:163)");
            }
            final String strB = e3.h.b(nk0.h.smi_carousel_indicator_accessibility, new Object[]{Integer.valueOf(d1Var.s() + 1), Integer.valueOf(list2.size())}, mVarA, 0);
            androidx.compose.ui.e eVarH = i3.h(i3.A(eVar2, (b2.e.c) null, false, 3, (Object) null), 0.0f, 1, (Object) null);
            boolean zChanged = mVarA.changed(strB);
            Object objN = mVarA.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: dl0.n
                    public final Object invoke(Object obj) {
                        return s.F(strB, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarE = g3.u.e(eVarH, true, (Function1) objN);
            x2.d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.e(), b2.e.a.l(), mVarA, 6);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarE);
            z2.g.a aVar = z2.g.k0;
            Function0 function0A = aVar.a();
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
            z4.b(mVarA2, d0VarB, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE2, aVar.f());
            androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
            mVarA.s(1236568316);
            int size = list.size();
            final int i3 = 0;
            while (i3 < size) {
                long j3 = d1Var.s() == i3 ? j : j2;
                int i4 = i3 + 1;
                int i5 = size;
                final String strB2 = e3.h.b(nk0.h.smi_carousel_indicator_dot_accessibility, new Object[]{Integer.valueOf(i4), Integer.valueOf(list.size())}, mVarA, 0);
                androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(i3.r(f2.e.a(androidx.compose.foundation.layout.p2.n(eVar2, sl0.a.c.a.c()), o0.h.g()), f), j3, (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                boolean zP = mVarA.P(p0Var) | ((i2 & 896) == 256) | mVarA.w(i3);
                Object objN2 = mVarA.N();
                if (zP || objN2 == n1.m.a.a()) {
                    objN2 = new Function0() { // from class: dl0.o
                        public final Object invoke() {
                            return s.G(p0Var, d1Var, i3);
                        }
                    };
                    mVarA.G(objN2);
                }
                androidx.compose.ui.e eVarJ = androidx.compose.foundation.z.j(eVarD, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN2, 15, (Object) null);
                boolean zChanged2 = mVarA.changed(strB2);
                Object objN3 = mVarA.N();
                if (zChanged2 || objN3 == n1.m.a.a()) {
                    objN3 = new Function1() { // from class: dl0.p
                        public final Object invoke(Object obj) {
                            return s.H(strB2, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN3);
                }
                androidx.compose.foundation.layout.q.b(g3.u.f(eVarJ, false, (Function1) objN3, 1, (Object) null), mVarA, 0);
                eVar2 = eVar;
                i3 = i4;
                size = i5;
            }
            mVarA.q();
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: dl0.q
                public final Object invoke(Object obj, Object obj2) {
                    return s.I(eVar, list, d1Var, j, j2, f, p0Var, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(kotlinx.coroutines.p0 p0Var, l0.d1 d1Var, int i) {
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(d1Var, i, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(androidx.compose.ui.e eVar, List list, l0.d1 d1Var, long j, long j2, float f, kotlinx.coroutines.p0 p0Var, int i, n1.m mVar, int i2) {
        E(eVar, list, d1Var, j, j2, f, p0Var, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void p(final float f, final androidx.compose.ui.e eVar, final FileAsset.ImageAsset imageAsset, final TitleItem.TitleItemWithInteractions titleItemWithInteractions, final Function1<? super OptionItem, Unit> function1, final Message message, n1.m mVar, final int i) {
        float f2;
        int i2;
        FileAsset.ImageAsset imageAsset2;
        TitleItem.TitleItemWithInteractions titleItemWithInteractions2;
        n1.m mVar2;
        long jI;
        List selectedOptions;
        OptionItem.SelectionsOptionItem selectionsOptionItem;
        n1.m mVarA = mVar.A(197723740);
        if ((i & 6) == 0) {
            f2 = f;
            i2 = (mVarA.u(f2) ? 4 : 2) | i;
        } else {
            f2 = f;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(eVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            imageAsset2 = imageAsset;
            i2 |= mVarA.P(imageAsset2) ? 256 : 128;
        } else {
            imageAsset2 = imageAsset;
        }
        if ((i & 3072) == 0) {
            titleItemWithInteractions2 = titleItemWithInteractions;
            i2 |= mVarA.P(titleItemWithInteractions2) ? 2048 : 1024;
        } else {
            titleItemWithInteractions2 = titleItemWithInteractions;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.P(function1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= mVarA.P(message) ? 131072 : 65536;
        }
        if (mVarA.e((74899 & i2) != 74898, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(197723740, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.CarouselCardItem (CarouselEntry.kt:214)");
            }
            String optionId = null;
            MessageFormat content = message != null ? message.getContent() : null;
            ChoicesResponseFormat.ChoicesResponseSelectionsFormat choicesResponseSelectionsFormat = content instanceof ChoicesResponseFormat.ChoicesResponseSelectionsFormat ? (ChoicesResponseFormat.ChoicesResponseSelectionsFormat) content : null;
            if (choicesResponseSelectionsFormat != null && (selectedOptions = choicesResponseSelectionsFormat.getSelectedOptions()) != null && (selectionsOptionItem = (OptionItem.SelectionsOptionItem) CollectionsKt.firstOrNull(selectedOptions)) != null) {
                optionId = selectionsOptionItem.getOptionId();
            }
            Iterator it = titleItemWithInteractions2.getInteractionItems().iterator();
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i3 = -1;
                    break;
                } else if (Intrinsics.areEqual(optionId, ((OptionItem.TypedOptionItem.TitleOptionItem) it.next()).getOptionId())) {
                    break;
                } else {
                    i3++;
                }
            }
            boolean z = i3 != -1;
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            sl0.a.e eVar2 = sl0.a.e.a;
            androidx.compose.ui.e eVarN = androidx.compose.foundation.layout.p2.n(i3.i(i3.w(aVar, eVar2.d()), eVar2.f()), sl0.a.c.a.f());
            float fB = z ? sl0.a.f.a.b() : sl0.a.a.a();
            if (z) {
                mVarA.s(1988770781);
                jI = sl0.k.j(z7.a, mVarA, z7.b).getCarousel().getCarouselSelectedHighlight();
                mVarA.q();
            } else {
                mVarA.s(1988879653);
                mVarA.q();
                jI = androidx.compose.ui.graphics.i0.b.i();
            }
            androidx.compose.ui.e eVarH = androidx.compose.foundation.m.h(eVarN, fB, jI, o0.h.d(f2));
            i1.c1 c1Var = i1.c1.a;
            float fA = sl0.a.C0056a.a.a();
            int i4 = i1.c1.b;
            i1.d1 d1VarC = c1Var.c(fA, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, mVarA, (i4 << 18) | 6, 62);
            o0.g gVarD = o0.h.d(f2);
            i1.b1 b1VarB = c1Var.b(sl0.k.j(z7.a, mVarA, z7.b).getCarousel().getCarouselBackground(), 0L, 0L, 0L, mVarA, i4 << 12, 14);
            final boolean z2 = z;
            final FileAsset.ImageAsset imageAsset3 = imageAsset2;
            final TitleItem.TitleItemWithInteractions titleItemWithInteractions3 = titleItemWithInteractions2;
            i1.g1.e(eVarH, gVarD, b1VarB, d1VarC, v1.v.e(1483706625, true, new Function3() { // from class: dl0.r
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return s.q(eVar, imageAsset3, z2, titleItemWithInteractions3, function1, message, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, 24576, 0);
            mVar2 = mVarA;
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: dl0.e
                public final Object invoke(Object obj, Object obj2) {
                    return s.r(f, eVar, imageAsset, titleItemWithInteractions, function1, message, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(androidx.compose.ui.e eVar, FileAsset.ImageAsset imageAsset, boolean z, TitleItem.TitleItemWithInteractions titleItemWithInteractions, Function1 function1, Message message, androidx.compose.foundation.layout.f0 f0Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$ElevatedCard");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1483706625, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.CarouselCardItem.<anonymous> (CarouselEntry.kt:253)");
            }
            y(eVar, imageAsset, z, mVar, 0);
            A(titleItemWithInteractions, eVar, function1, message, mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(float f, androidx.compose.ui.e eVar, FileAsset.ImageAsset imageAsset, TitleItem.TitleItemWithInteractions titleItemWithInteractions, Function1 function1, Message message, int i, n1.m mVar, int i2) {
        p(f, eVar, imageAsset, titleItemWithInteractions, function1, message, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x014f  */
    /* JADX WARN: Code duplicated, block: B:101:0x0154  */
    /* JADX WARN: Code duplicated, block: B:104:0x0159  */
    /* JADX WARN: Code duplicated, block: B:105:0x015c  */
    /* JADX WARN: Code duplicated, block: B:107:0x015f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0172  */
    /* JADX WARN: Code duplicated, block: B:115:0x017f  */
    /* JADX WARN: Code duplicated, block: B:118:0x018e  */
    /* JADX WARN: Code duplicated, block: B:121:0x0199  */
    /* JADX WARN: Code duplicated, block: B:124:0x01af  */
    /* JADX WARN: Code duplicated, block: B:127:0x01c2 A[LOOP:1: B:122:0x01a9->B:127:0x01c2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:130:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:131:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:134:0x01ce A[LOOP:0: B:119:0x0193->B:134:0x01ce, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:136:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:139:0x01de  */
    /* JADX WARN: Code duplicated, block: B:141:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:144:0x0240  */
    /* JADX WARN: Code duplicated, block: B:147:0x024c  */
    /* JADX WARN: Code duplicated, block: B:148:0x0250  */
    /* JADX WARN: Code duplicated, block: B:151:0x0271  */
    /* JADX WARN: Code duplicated, block: B:153:0x027f  */
    /* JADX WARN: Code duplicated, block: B:156:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:159:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:160:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:163:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:165:0x0301  */
    /* JADX WARN: Code duplicated, block: B:168:0x0339  */
    /* JADX WARN: Code duplicated, block: B:171:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:173:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:176:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:178:0x01d4 A[EDGE_INSN: B:178:0x01d4->B:137:0x01d4 BREAK  A[LOOP:0: B:119:0x0193->B:134:0x01ce], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x01d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x01c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x01bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f1 A[PHI: r5 r7 r8 r11
  0x00f1: PHI (r5v29 androidx.compose.ui.e) = (r5v6 androidx.compose.ui.e), (r5v3 androidx.compose.ui.e), (r5v3 androidx.compose.ui.e) binds: [B:93:0x0129, B:82:0x00ee, B:83:0x00f0] A[DONT_GENERATE, DONT_INLINE]
  0x00f1: PHI (r7v23 int) = (r7v17 int), (r7v25 int), (r7v26 int) binds: [B:93:0x0129, B:82:0x00ee, B:83:0x00f0] A[DONT_GENERATE, DONT_INLINE]
  0x00f1: PHI (r8v9 long) = (r8v6 long), (r8v5 long), (r8v5 long) binds: [B:93:0x0129, B:82:0x00ee, B:83:0x00f0] A[DONT_GENERATE, DONT_INLINE]
  0x00f1: PHI (r11v12 long) = (r11v5 long), (r11v3 long), (r11v3 long) binds: [B:93:0x0129, B:82:0x00ee, B:83:0x00f0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:85:0x00f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:89:0x0100  */
    /* JADX WARN: Code duplicated, block: B:92:0x0116  */
    /* JADX WARN: Code duplicated, block: B:94:0x012b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0141  */
    public static final void s(@Nullable androidx.compose.ui.e eVar, @NotNull final ChoicesFormat.CarouselFormat carouselFormat, @Nullable final Message message, @NotNull final Function1<? super OptionItem, Unit> function1, long j, long j2, float f, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        long carouselProgressIndicatorActive;
        long carouselProgressIndicatorInActive;
        float f2;
        boolean z;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        final long j3;
        final long j4;
        final float f3;
        w3 w3VarC;
        long j5;
        androidx.compose.ui.e eVar4;
        int i4;
        float fH;
        final List items;
        MessageFormat content;
        ChoicesResponseFormat.ChoicesResponseSelectionsFormat choicesResponseSelectionsFormat;
        String optionId;
        Object objN;
        int i5;
        boolean zP;
        Object objN2;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        int iHashCode2;
        Function0 function0A2;
        n1.m mVarA2;
        Function2 function2B2;
        Object objN3;
        Iterator it;
        Iterator it2;
        int i6;
        int i7;
        boolean z2;
        List selectedOptions;
        OptionItem.SelectionsOptionItem selectionsOptionItem;
        Intrinsics.checkNotNullParameter(carouselFormat, "carousel");
        Intrinsics.checkNotNullParameter(function1, "onSelection");
        n1.m mVarA3 = mVar.A(731398321);
        int i8 = i2 & 1;
        if (i8 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA3.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA3.P(carouselFormat) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA3.P(message) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA3.P(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                carouselProgressIndicatorActive = j;
                int i9 = mVarA3.x(carouselProgressIndicatorActive) ? 16384 : 8192;
                i3 |= i9;
            } else {
                carouselProgressIndicatorActive = j;
            }
            i3 |= i9;
        } else {
            carouselProgressIndicatorActive = j;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                carouselProgressIndicatorInActive = j2;
                int i10 = mVarA3.x(carouselProgressIndicatorInActive) ? 131072 : 65536;
                i3 |= i10;
            } else {
                carouselProgressIndicatorInActive = j2;
            }
            i3 |= i10;
        } else {
            carouselProgressIndicatorInActive = j2;
        }
        int i11 = i2 & 64;
        if (i11 == 0) {
            if ((1572864 & i) == 0) {
                f2 = f;
                i3 |= mVarA3.u(f2) ? 1048576 : 524288;
            }
            if ((599187 & i3) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA3.e(z, i3 & 1)) {
                mVarA3.Q();
                if ((i & 1) != 0 || mVarA3.p()) {
                    if (i8 != 0) {
                        eVar2 = androidx.compose.ui.e.a;
                    }
                    if ((i2 & 16) != 0) {
                        carouselProgressIndicatorActive = sl0.k.j(z7.a, mVarA3, z7.b).getCarousel().getCarouselProgressIndicatorActive();
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        carouselProgressIndicatorInActive = sl0.k.j(z7.a, mVarA3, z7.b).getCarousel().getCarouselProgressIndicatorInActive();
                        i3 &= -458753;
                    }
                    if (i11 != 0) {
                        j5 = carouselProgressIndicatorInActive;
                        eVar4 = eVar2;
                        i4 = i3;
                        fH = x3.h.h(11);
                    }
                    mVarA3.H();
                    if (n1.w.P()) {
                        n1.w.Y(731398321, i4, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.CarouselEntry (CarouselEntry.kt:79)");
                    }
                    items = carouselFormat.getItems();
                    if (message != null) {
                        content = message.getContent();
                    } else {
                        content = null;
                    }
                    if (content instanceof ChoicesResponseFormat.ChoicesResponseSelectionsFormat) {
                        choicesResponseSelectionsFormat = (ChoicesResponseFormat.ChoicesResponseSelectionsFormat) content;
                    } else {
                        choicesResponseSelectionsFormat = null;
                    }
                    if (choicesResponseSelectionsFormat != null || (selectedOptions = choicesResponseSelectionsFormat.getSelectedOptions()) == null || (selectionsOptionItem = (OptionItem.SelectionsOptionItem) CollectionsKt.firstOrNull(selectedOptions)) == null) {
                        optionId = null;
                    } else {
                        optionId = selectionsOptionItem.getOptionId();
                    }
                    objN = mVarA3.N();
                    if (objN == n1.m.a.a()) {
                        objN = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA3);
                        mVarA3.G(objN);
                    }
                    kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) objN;
                    if (optionId != null) {
                        it = items.iterator();
                        i5 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i5 = -1;
                                break;
                            }
                            it2 = ((TitleItem.TitleItemWithInteractions) it.next()).getInteractionItems().iterator();
                            i6 = 0;
                            while (true) {
                                if (!it2.hasNext()) {
                                    i7 = -1;
                                    break;
                                } else {
                                    if (Intrinsics.areEqual(optionId, ((OptionItem.TypedOptionItem.TitleOptionItem) it2.next()).getOptionId())) {
                                        i7 = i6;
                                        break;
                                    }
                                    i6++;
                                }
                            }
                            if (i7 != -1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                    } else {
                        i5 = 0;
                    }
                    zP = mVarA3.P(items);
                    objN2 = mVarA3.N();
                    if (zP || objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: dl0.d
                            public final Object invoke() {
                                return Integer.valueOf(s.t(items));
                            }
                        };
                        mVarA3.G(objN2);
                    }
                    final l0.d1 d1VarN = l0.h1.n(i5, 0.0f, (Function0) objN2, mVarA3, 0, 2);
                    androidx.compose.ui.e eVarW = i3.w(androidx.compose.ui.e.a, sl0.a.e.a.e());
                    androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
                    androidx.compose.foundation.layout.j.m mVarK = jVar.k();
                    b2.e.a aVar = b2.e.a;
                    x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(mVarK, aVar.k(), mVarA3, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF = mVarA3.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA3, eVarW);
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
                    z4.b(mVarA, i0VarF, aVar2.g());
                    function2B = aVar2.b();
                    if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE, aVar2.f());
                    androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                    androidx.compose.ui.e eVarH = i3.h(eVar4, 0.0f, 1, (Object) null);
                    x2.d0 d0VarB = c3.b(jVar.j(), aVar.l(), mVarA3, 0);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF2 = mVarA3.f();
                    androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA3, eVarH);
                    function0A2 = aVar2.a();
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
                    z4.b(mVarA2, d0VarB, aVar2.e());
                    z4.b(mVarA2, i0VarF2, aVar2.g());
                    function2B2 = aVar2.b();
                    if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE2, aVar2.f());
                    androidx.compose.ui.e eVarD = f3.d(androidx.compose.foundation.layout.g3.a, eVar4, 1.0f, false, 2, (Object) null);
                    objN3 = mVarA3.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function1() { // from class: dl0.j
                            public final Object invoke(Object obj) {
                                return s.u((g3.g0) obj);
                            }
                        };
                        mVarA3.G(objN3);
                    }
                    final androidx.compose.ui.e eVar5 = eVar4;
                    int i12 = i4;
                    l0.c0.h(d1VarN, g3.u.f(eVarD, false, (Function1) objN3, 1, (Object) null), (androidx.compose.foundation.layout.s2) null, (l0.o) null, 0, 0.0f, (b2.e.c) null, (d0.g2) null, false, false, (Function1) null, (s2.a) null, (e0.o) null, (OverscrollEffect) null, v1.v.e(1691017676, true, new Function4() { // from class: dl0.k
                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                            return s.v(d1VarN, eVar5, carouselFormat, items, function1, message, (l0.r0) obj, ((Integer) obj2).intValue(), (n1.m) obj3, ((Integer) obj4).intValue());
                        }
                    }, mVarA3, 54), mVarA3, 0, 24576, 16380);
                    mVar2 = mVarA3;
                    mVar2.i();
                    int i13 = i12 & 14;
                    int i14 = i12 >> 3;
                    float f4 = fH;
                    long j6 = carouselProgressIndicatorActive;
                    long j7 = j5;
                    E(eVar5, items, d1VarN, j6, j7, f4, p0Var, mVar2, i13 | (i14 & 7168) | (57344 & i14) | (i14 & 458752));
                    mVar2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar3 = eVar5;
                    j3 = j6;
                    j4 = j7;
                    f3 = f4;
                } else {
                    mVarA3.n();
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        i3 &= -458753;
                    }
                }
                j5 = carouselProgressIndicatorInActive;
                eVar4 = eVar2;
                i4 = i3;
                fH = f2;
                mVarA3.H();
                if (n1.w.P()) {
                    n1.w.Y(731398321, i4, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.CarouselEntry (CarouselEntry.kt:79)");
                }
                items = carouselFormat.getItems();
                if (message != null) {
                    content = message.getContent();
                } else {
                    content = null;
                }
                if (content instanceof ChoicesResponseFormat.ChoicesResponseSelectionsFormat) {
                    choicesResponseSelectionsFormat = (ChoicesResponseFormat.ChoicesResponseSelectionsFormat) content;
                } else {
                    choicesResponseSelectionsFormat = null;
                }
                if (choicesResponseSelectionsFormat != null) {
                    optionId = null;
                } else {
                    optionId = null;
                }
                objN = mVarA3.N();
                if (objN == n1.m.a.a()) {
                    objN = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA3);
                    mVarA3.G(objN);
                }
                kotlinx.coroutines.p0 p0Var2 = (kotlinx.coroutines.p0) objN;
                if (optionId != null) {
                    it = items.iterator();
                    i5 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i5 = -1;
                            break;
                        }
                        it2 = ((TitleItem.TitleItemWithInteractions) it.next()).getInteractionItems().iterator();
                        i6 = 0;
                        while (true) {
                            if (!it2.hasNext()) {
                                i7 = -1;
                                break;
                            } else {
                                if (Intrinsics.areEqual(optionId, ((OptionItem.TypedOptionItem.TitleOptionItem) it2.next()).getOptionId())) {
                                    i7 = i6;
                                    break;
                                }
                                i6++;
                            }
                        }
                        if (i7 != -1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            break;
                            break;
                        }
                        i5++;
                    }
                } else {
                    i5 = 0;
                }
                zP = mVarA3.P(items);
                objN2 = mVarA3.N();
                if (zP) {
                    objN2 = new Function0() { // from class: dl0.d
                        public final Object invoke() {
                            return Integer.valueOf(s.t(items));
                        }
                    };
                    mVarA3.G(objN2);
                } else {
                    objN2 = new Function0() { // from class: dl0.d
                        public final Object invoke() {
                            return Integer.valueOf(s.t(items));
                        }
                    };
                    mVarA3.G(objN2);
                }
                final l0.d1 d1VarN2 = l0.h1.n(i5, 0.0f, (Function0) objN2, mVarA3, 0, 2);
                androidx.compose.ui.e eVarW2 = i3.w(androidx.compose.ui.e.a, sl0.a.e.a.e());
                androidx.compose.foundation.layout.j jVar2 = androidx.compose.foundation.layout.j.a;
                androidx.compose.foundation.layout.j.m mVarK2 = jVar2.k();
                b2.e.a aVar3 = b2.e.a;
                x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(mVarK2, aVar3.k(), mVarA3, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF3 = mVarA3.f();
                androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA3, eVarW2);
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
                z4.b(mVarA, i0VarF3, aVar4.g());
                function2B = aVar4.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE3, aVar4.f());
                androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
                androidx.compose.ui.e eVarH2 = i3.h(eVar4, 0.0f, 1, (Object) null);
                x2.d0 d0VarB2 = c3.b(jVar2.j(), aVar3.l(), mVarA3, 0);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF4 = mVarA3.f();
                androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA3, eVarH2);
                function0A2 = aVar4.a();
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
                z4.b(mVarA2, d0VarB2, aVar4.e());
                z4.b(mVarA2, i0VarF4, aVar4.g());
                function2B2 = aVar4.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE4, aVar4.f());
                androidx.compose.ui.e eVarD2 = f3.d(androidx.compose.foundation.layout.g3.a, eVar4, 1.0f, false, 2, (Object) null);
                objN3 = mVarA3.N();
                if (objN3 == n1.m.a.a()) {
                    objN3 = new Function1() { // from class: dl0.j
                        public final Object invoke(Object obj) {
                            return s.u((g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN3);
                }
                final androidx.compose.ui.e eVar6 = eVar4;
                int i15 = i4;
                l0.c0.h(d1VarN2, g3.u.f(eVarD2, false, (Function1) objN3, 1, (Object) null), (androidx.compose.foundation.layout.s2) null, (l0.o) null, 0, 0.0f, (b2.e.c) null, (d0.g2) null, false, false, (Function1) null, (s2.a) null, (e0.o) null, (OverscrollEffect) null, v1.v.e(1691017676, true, new Function4() { // from class: dl0.k
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        return s.v(d1VarN2, eVar6, carouselFormat, items, function1, message, (l0.r0) obj, ((Integer) obj2).intValue(), (n1.m) obj3, ((Integer) obj4).intValue());
                    }
                }, mVarA3, 54), mVarA3, 0, 24576, 16380);
                mVar2 = mVarA3;
                mVar2.i();
                int i16 = i15 & 14;
                int i17 = i15 >> 3;
                float f5 = fH;
                long j8 = carouselProgressIndicatorActive;
                long j9 = j5;
                E(eVar6, items, d1VarN2, j8, j9, f5, p0Var2, mVar2, i16 | (i17 & 7168) | (57344 & i17) | (i17 & 458752));
                mVar2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar6;
                j3 = j8;
                j4 = j9;
                f3 = f5;
            } else {
                mVar2 = mVarA3;
                mVar2.n();
                eVar3 = eVar2;
                j3 = carouselProgressIndicatorActive;
                j4 = carouselProgressIndicatorInActive;
                f3 = f2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: dl0.l
                    public final Object invoke(Object obj, Object obj2) {
                        return s.x(eVar3, carouselFormat, message, function1, j3, j4, f3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 1572864;
        f2 = f;
        if ((599187 & i3) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA3.e(z, i3 & 1)) {
            mVarA3.Q();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    eVar2 = androidx.compose.ui.e.a;
                }
                if ((i2 & 16) != 0) {
                    carouselProgressIndicatorActive = sl0.k.j(z7.a, mVarA3, z7.b).getCarousel().getCarouselProgressIndicatorActive();
                    i3 &= -57345;
                }
                if ((i2 & 32) != 0) {
                    carouselProgressIndicatorInActive = sl0.k.j(z7.a, mVarA3, z7.b).getCarousel().getCarouselProgressIndicatorInActive();
                    i3 &= -458753;
                }
                if (i11 != 0) {
                    j5 = carouselProgressIndicatorInActive;
                    eVar4 = eVar2;
                    i4 = i3;
                    fH = x3.h.h(11);
                } else {
                    j5 = carouselProgressIndicatorInActive;
                    eVar4 = eVar2;
                    i4 = i3;
                    fH = f2;
                }
            } else {
                if (i8 != 0) {
                    eVar2 = androidx.compose.ui.e.a;
                }
                if ((i2 & 16) != 0) {
                    carouselProgressIndicatorActive = sl0.k.j(z7.a, mVarA3, z7.b).getCarousel().getCarouselProgressIndicatorActive();
                    i3 &= -57345;
                }
                if ((i2 & 32) != 0) {
                    carouselProgressIndicatorInActive = sl0.k.j(z7.a, mVarA3, z7.b).getCarousel().getCarouselProgressIndicatorInActive();
                    i3 &= -458753;
                }
                if (i11 != 0) {
                    j5 = carouselProgressIndicatorInActive;
                    eVar4 = eVar2;
                    i4 = i3;
                    fH = x3.h.h(11);
                } else {
                    j5 = carouselProgressIndicatorInActive;
                    eVar4 = eVar2;
                    i4 = i3;
                    fH = f2;
                }
            }
            mVarA3.H();
            if (n1.w.P()) {
                n1.w.Y(731398321, i4, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.CarouselEntry (CarouselEntry.kt:79)");
            }
            items = carouselFormat.getItems();
            if (message != null) {
                content = message.getContent();
            } else {
                content = null;
            }
            if (content instanceof ChoicesResponseFormat.ChoicesResponseSelectionsFormat) {
                choicesResponseSelectionsFormat = (ChoicesResponseFormat.ChoicesResponseSelectionsFormat) content;
            } else {
                choicesResponseSelectionsFormat = null;
            }
            if (choicesResponseSelectionsFormat != null) {
                optionId = null;
            } else {
                optionId = null;
            }
            objN = mVarA3.N();
            if (objN == n1.m.a.a()) {
                objN = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA3);
                mVarA3.G(objN);
            }
            kotlinx.coroutines.p0 p0Var3 = (kotlinx.coroutines.p0) objN;
            if (optionId != null) {
                it = items.iterator();
                i5 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i5 = -1;
                        break;
                    }
                    it2 = ((TitleItem.TitleItemWithInteractions) it.next()).getInteractionItems().iterator();
                    i6 = 0;
                    while (true) {
                        if (!it2.hasNext()) {
                            i7 = -1;
                            break;
                        } else {
                            if (Intrinsics.areEqual(optionId, ((OptionItem.TypedOptionItem.TitleOptionItem) it2.next()).getOptionId())) {
                                i7 = i6;
                                break;
                            }
                            i6++;
                        }
                    }
                    if (i7 != -1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        break;
                        break;
                    }
                    i5++;
                }
            } else {
                i5 = 0;
            }
            zP = mVarA3.P(items);
            objN2 = mVarA3.N();
            if (zP) {
                objN2 = new Function0() { // from class: dl0.d
                    public final Object invoke() {
                        return Integer.valueOf(s.t(items));
                    }
                };
                mVarA3.G(objN2);
            } else {
                objN2 = new Function0() { // from class: dl0.d
                    public final Object invoke() {
                        return Integer.valueOf(s.t(items));
                    }
                };
                mVarA3.G(objN2);
            }
            final l0.d1 d1VarN3 = l0.h1.n(i5, 0.0f, (Function0) objN2, mVarA3, 0, 2);
            androidx.compose.ui.e eVarW3 = i3.w(androidx.compose.ui.e.a, sl0.a.e.a.e());
            androidx.compose.foundation.layout.j jVar3 = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK3 = jVar3.k();
            b2.e.a aVar5 = b2.e.a;
            x2.d0 d0VarA3 = androidx.compose.foundation.layout.c0.a(mVarK3, aVar5.k(), mVarA3, 0);
            iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
            n1.i0 i0VarF5 = mVarA3.f();
            androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA3, eVarW3);
            z2.g.a aVar6 = z2.g.k0;
            function0A = aVar6.a();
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
            z4.b(mVarA, d0VarA3, aVar6.e());
            z4.b(mVarA, i0VarF5, aVar6.g());
            function2B = aVar6.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE5, aVar6.f());
            androidx.compose.foundation.layout.g0 g0Var3 = androidx.compose.foundation.layout.g0.a;
            androidx.compose.ui.e eVarH3 = i3.h(eVar4, 0.0f, 1, (Object) null);
            x2.d0 d0VarB3 = c3.b(jVar3.j(), aVar5.l(), mVarA3, 0);
            iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
            n1.i0 i0VarF6 = mVarA3.f();
            androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA3, eVarH3);
            function0A2 = aVar6.a();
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
            z4.b(mVarA2, d0VarB3, aVar6.e());
            z4.b(mVarA2, i0VarF6, aVar6.g());
            function2B2 = aVar6.b();
            if (mVarA2.z()) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            } else {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE6, aVar6.f());
            androidx.compose.ui.e eVarD3 = f3.d(androidx.compose.foundation.layout.g3.a, eVar4, 1.0f, false, 2, (Object) null);
            objN3 = mVarA3.N();
            if (objN3 == n1.m.a.a()) {
                objN3 = new Function1() { // from class: dl0.j
                    public final Object invoke(Object obj) {
                        return s.u((g3.g0) obj);
                    }
                };
                mVarA3.G(objN3);
            }
            final androidx.compose.ui.e eVar7 = eVar4;
            int i18 = i4;
            l0.c0.h(d1VarN3, g3.u.f(eVarD3, false, (Function1) objN3, 1, (Object) null), (androidx.compose.foundation.layout.s2) null, (l0.o) null, 0, 0.0f, (b2.e.c) null, (d0.g2) null, false, false, (Function1) null, (s2.a) null, (e0.o) null, (OverscrollEffect) null, v1.v.e(1691017676, true, new Function4() { // from class: dl0.k
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return s.v(d1VarN3, eVar7, carouselFormat, items, function1, message, (l0.r0) obj, ((Integer) obj2).intValue(), (n1.m) obj3, ((Integer) obj4).intValue());
                }
            }, mVarA3, 54), mVarA3, 0, 24576, 16380);
            mVar2 = mVarA3;
            mVar2.i();
            int i19 = i18 & 14;
            int i110 = i18 >> 3;
            float f6 = fH;
            long j10 = carouselProgressIndicatorActive;
            long j11 = j5;
            E(eVar7, items, d1VarN3, j10, j11, f6, p0Var3, mVar2, i19 | (i110 & 7168) | (57344 & i110) | (i110 & 458752));
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar7;
            j3 = j10;
            j4 = j11;
            f3 = f6;
        } else {
            mVar2 = mVarA3;
            mVar2.n();
            eVar3 = eVar2;
            j3 = carouselProgressIndicatorActive;
            j4 = carouselProgressIndicatorInActive;
            f3 = f2;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: dl0.l
                public final Object invoke(Object obj, Object obj2) {
                    return s.x(eVar3, carouselFormat, message, function1, j3, j4, f3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int t(List list) {
        return list.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.l0(g0Var, g3.g.b.a());
        g3.d0.F0(g0Var, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(l0.d1 d1Var, androidx.compose.ui.e eVar, ChoicesFormat.CarouselFormat carouselFormat, List list, Function1 function1, Message message, l0.r0 r0Var, int i, n1.m mVar, int i2) {
        Intrinsics.checkNotNullParameter(r0Var, "$this$HorizontalPager");
        if (n1.w.P()) {
            n1.w.Y(1691017676, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.CarouselEntry.<anonymous>.<anonymous>.<anonymous> (CarouselEntry.kt:118)");
        }
        final float fAbs = ((1.0f - Math.abs((d1Var.s() - i) + d1Var.t())) * 0.25f) + 0.75f;
        boolean zU = mVar.u(fAbs);
        Object objN = mVar.N();
        if (zU || objN == n1.m.a.a()) {
            objN = new Function1() { // from class: dl0.m
                public final Object invoke(Object obj) {
                    return s.w(fAbs, (androidx.compose.ui.graphics.x0) obj);
                }
            };
            mVar.G(objN);
        }
        androidx.compose.ui.e eVarA = f2.a.a(androidx.compose.ui.graphics.w0.a(eVar, (Function1) objN), RangesKt.coerceIn(fAbs, 0.0f, 1.0f));
        sl0.a.d dVar = sl0.a.d.a;
        androidx.compose.ui.e eVarA2 = f2.e.a(eVarA, o0.h.d(dVar.a()));
        x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
        int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
        n1.i0 i0VarF = mVar.f();
        androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarA2);
        z2.g.a aVar = z2.g.k0;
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
        n1.m mVarA = z4.a(mVar);
        z4.b(mVarA, d0VarI, aVar.e());
        z4.b(mVarA, i0VarF, aVar.g());
        Function2 function2B = aVar.b();
        if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
            mVarA.G(Integer.valueOf(iHashCode));
            mVarA.c(Integer.valueOf(iHashCode), function2B);
        }
        z4.b(mVarA, eVarE, aVar.f());
        androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
        p(dVar.a(), eVar, carouselFormat.findImageByInteractionItem((TitleItem.TitleItemWithInteractions) list.get(i)), (TitleItem.TitleItemWithInteractions) list.get(i), function1, message, mVar, 6);
        mVar.i();
        if (n1.w.P()) {
            n1.w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(float f, androidx.compose.ui.graphics.x0 x0Var) {
        Intrinsics.checkNotNullParameter(x0Var, "$this$graphicsLayer");
        x0Var.z(f);
        x0Var.D(f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(androidx.compose.ui.e eVar, ChoicesFormat.CarouselFormat carouselFormat, Message message, Function1 function1, long j, long j2, float f, int i, int i2, n1.m mVar, int i3) {
        s(eVar, carouselFormat, message, function1, j, j2, f, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void y(final androidx.compose.ui.e eVar, final FileAsset.ImageAsset imageAsset, final boolean z, n1.m mVar, final int i) {
        int i2;
        z7 z7Var;
        int i3;
        Unit unit;
        n1.m mVarA = mVar.A(-876708608);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(imageAsset) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.t(z) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-876708608, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.CarouselImage (CarouselEntry.kt:326)");
            }
            z7 z7Var2 = z7.a;
            int i4 = z7.b;
            androidx.compose.ui.e eVarH = i3.h(i3.c(androidx.compose.foundation.h.d(eVar, sl0.k.j(z7Var2, mVarA, i4).getCarousel().getCarouselImageBackground(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), 0.6f), 0.0f, 1, (Object) null);
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.e(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarH);
            z2.g.a aVar = z2.g.k0;
            Function0 function0A = aVar.a();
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
            z4.b(mVarA2, d0VarI, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            Context context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
            File file = imageAsset != null ? imageAsset.getFile() : null;
            if (file == null) {
                mVarA.s(-1759214594);
                mVarA.q();
                i3 = 0;
                z7Var = z7Var2;
                unit = null;
            } else {
                mVarA.s(-1759214593);
                String strA = e3.h.a(nk0.h.smi_carousel_image_accessibility, mVarA, 0);
                hb.s sVarA = tk0.c.a(context);
                z7Var = z7Var2;
                i3 = 0;
                ib.b.d(file, strA, sVarA, i3.h(eVar, 0.0f, 1, (Object) null), (Function1) null, (Function1) null, (b2.e) null, x2.h.a.a(), z ? 0.2f : 1.0f, (androidx.compose.ui.graphics.j0) null, 0, false, mVarA, 12582912, 0, 3696);
                mVarA = mVarA;
                mVarA.q();
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                mVarA.s(-1758623113);
                p7.d(sl0.k.k(z7Var, mVarA, i4).B(mVarA, i3), e3.h.a(nk0.h.smi_carousel_image_placeholder_accessibility, mVarA, i3), i3.r(androidx.compose.ui.e.a, sl0.a.b.a.d()), C0077v.b(sl0.k.j(z7Var, mVarA, i4).getCarousel().getCarouselButtonTextDisabled(), sl0.k.k(z7Var, mVarA, i4).B(mVarA, i3)), mVarA, 384, 0);
                mVarA.q();
            } else {
                mVarA.s(913082513);
                mVarA.q();
            }
            if (z) {
                mVarA.s(-1758146178);
                p7.d(sl0.k.k(z7Var, mVarA, i4).i(mVarA, i3), e3.h.a(nk0.h.smi_carousel_selected_icon_accessibility, mVarA, i3), androidx.compose.foundation.layout.p2.n(androidx.compose.foundation.h.c(i3.r(androidx.compose.ui.e.a, sl0.a.b.a.c()), sl0.k.j(z7Var, mVarA, i4).getCarousel().getCarouselSelectedIconBackground(), o0.h.g()), sl0.a.c.a.e()), C0077v.b(sl0.k.j(z7Var, mVarA, i4).getCarousel().getCarouselSelectedIconForeground(), sl0.k.k(z7Var, mVarA, i4).i(mVarA, i3)), mVarA, 0, 0);
            } else {
                mVarA.s(-1772060280);
            }
            mVarA.q();
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: dl0.i
                public final Object invoke(Object obj, Object obj2) {
                    return s.z(eVar, imageAsset, z, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(androidx.compose.ui.e eVar, FileAsset.ImageAsset imageAsset, boolean z, int i, n1.m mVar, int i2) {
        y(eVar, imageAsset, z, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
