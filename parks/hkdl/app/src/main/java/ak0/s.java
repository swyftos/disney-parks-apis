package ak0;

import android.content.Context;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.titleItem.TitleItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.ChoicesFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.ChoicesResponseFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat;
import com.twobigears.audio360.AudioEngine;
import com.venuenext.vncoredata.data.storage.StorageUtil;
import g1.af;
import g1.k7;
import g1.u7;
import g3.z2;
import i2.C0108v;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import k1.d3;
import k1.q3;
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
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a]\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001aM\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001aO\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u00122\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a=\u0010 \u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b \u0010!\u001a)\u0010$\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010#\u001a\u00020\"H\u0003¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/ChoicesFormat$CarouselFormat;", "carousel", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "reply", "Lkotlin/Function1;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;", "", "onSelection", "Landroidx/compose/ui/graphics/i0;", "dotsActiveColor", "dotsInActiveColor", "Lu3/h;", "dotsSize", "s", "(Landroidx/compose/ui/Modifier;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/ChoicesFormat$CarouselFormat;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;Lkotlin/jvm/functions/Function1;JJFLandroidx/compose/runtime/Composer;II)V", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$TitleItemWithInteractions;", "optionItems", "Lk0/d1;", "pagerState", "Lkotlinx/coroutines/p0;", "scope", "E", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Lk0/d1;JJFLkotlinx/coroutines/p0;Landroidx/compose/runtime/Composer;I)V", "imageCornerRadius", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$ImageAsset;", StorageUtil.StorageKeyNames.IMAGE, "item", "p", "(FLandroidx/compose/ui/Modifier;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$ImageAsset;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$TitleItemWithInteractions;Lkotlin/jvm/functions/Function1;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;Landroidx/compose/runtime/Composer;I)V", "A", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$TitleItemWithInteractions;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;Landroidx/compose/runtime/Composer;I)V", "", "isSelected", "y", "(Landroidx/compose/ui/Modifier;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/attachment/FileAsset$ImageAsset;ZLandroidx/compose/runtime/Composer;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCarouselEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarouselEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/CarouselEntryKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Composer.kt\nandroidx/compose/runtime/Updater\n+ 11 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 12 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 13 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,408:1\n113#2:409\n607#3:410\n604#3,6:411\n1282#4,3:417\n1285#4,3:421\n1282#4,6:438\n1282#4,6:518\n1282#4,6:532\n1282#4,6:574\n1282#4,6:580\n1282#4,6:667\n1282#4,6:718\n605#5:420\n360#6,3:424\n360#6,7:427\n363#6,4:434\n360#6,7:590\n87#7:444\n84#7,9:445\n94#7:531\n87#7,6:597\n87#7,6:630\n94#7:666\n94#7:676\n80#8,6:454\n87#8,3:469\n90#8,2:478\n80#8,6:491\n87#8,3:506\n90#8,2:515\n94#8:526\n94#8:530\n80#8,6:547\n87#8,3:562\n90#8,2:571\n94#8:588\n80#8,6:603\n87#8,3:618\n90#8,2:627\n80#8,6:636\n87#8,3:651\n90#8,2:660\n94#8:665\n94#8:675\n80#8,6:686\n87#8,3:701\n90#8,2:710\n94#8:716\n80#8,6:734\n87#8,3:749\n90#8,2:758\n94#8:763\n391#9,9:460\n400#9:480\n391#9,9:497\n400#9:517\n401#9,2:524\n401#9,2:528\n391#9,9:553\n400#9:573\n401#9,2:586\n391#9,9:609\n400#9:629\n391#9,9:642\n400#9,3:662\n401#9,2:673\n391#9,9:692\n400#9:712\n401#9,2:714\n391#9,9:740\n400#9,3:760\n4360#10,6:472\n4360#10,6:509\n4360#10,6:565\n4360#10,6:621\n4360#10,6:654\n4360#10,6:704\n4360#10,6:752\n99#11:481\n96#11,9:482\n106#11:527\n99#11:538\n97#11,8:539\n106#11:589\n70#12:677\n68#12,8:678\n77#12:717\n70#12:724\n67#12,9:725\n77#12:764\n75#13:713\n*S KotlinDebug\n*F\n+ 1 CarouselEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/CarouselEntryKt\n*L\n79#1:409\n89#1:410\n89#1:411,6\n89#1:417,3\n89#1:421,3\n92#1:438,6\n114#1:518,6\n175#1:532,6\n195#1:574,6\n199#1:580,6\n303#1:667,6\n126#1:718,6\n89#1:420\n97#1:424,3\n98#1:427,7\n97#1:434,4\n222#1:590,7\n105#1:444\n105#1:445,9\n105#1:531\n266#1:597,6\n274#1:630,6\n274#1:666\n266#1:676\n105#1:454,6\n105#1:469,3\n105#1:478,2\n106#1:491,6\n106#1:506,3\n106#1:515,2\n106#1:526\n105#1:530\n171#1:547,6\n171#1:562,3\n171#1:571,2\n171#1:588\n266#1:603,6\n266#1:618,3\n266#1:627,2\n274#1:636,6\n274#1:651,3\n274#1:660,2\n274#1:665\n266#1:675\n328#1:686,6\n328#1:701,3\n328#1:710,2\n328#1:716\n123#1:734,6\n123#1:749,3\n123#1:758,2\n123#1:763\n105#1:460,9\n105#1:480\n106#1:497,9\n106#1:517\n106#1:524,2\n105#1:528,2\n171#1:553,9\n171#1:573\n171#1:586,2\n266#1:609,9\n266#1:629\n274#1:642,9\n274#1:662,3\n266#1:673,2\n328#1:692,9\n328#1:712\n328#1:714,2\n123#1:740,9\n123#1:760,3\n105#1:472,6\n106#1:509,6\n171#1:565,6\n266#1:621,6\n274#1:654,6\n328#1:704,6\n123#1:752,6\n106#1:481\n106#1:482,9\n106#1:527\n171#1:538\n171#1:539,8\n171#1:589\n328#1:677\n328#1:678,8\n328#1:717\n123#1:724\n123#1:725,9\n123#1:764\n337#1:713\n*E\n"})
public final class s {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.CarouselEntryKt$IndicatorDots$2$1$1$1$1", f = "CarouselEntry.kt", i = {}, l = {197}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ k0.d1 k;
        final /* synthetic */ int l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(k0.d1 d1Var, int i, Continuation<? super a> continuation) {
            super(2, continuation);
            this.k = d1Var;
            this.l = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.k, this.l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                k0.d1 d1Var = this.k;
                int i2 = this.l;
                this.j = 1;
                if (k0.d1.j(d1Var, i2, 0.0f, (z.k) null, this, 6, (Object) null) == coroutine_suspended) {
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

    private static final void A(final TitleItem.TitleItemWithInteractions titleItemWithInteractions, final Modifier modifier, Function1<? super OptionItem, Unit> function1, Message message, Composer composer, final int i) {
        int i2;
        final Function1<? super OptionItem, Unit> function2;
        final Message message2;
        int i3;
        Composer composerD = composer.D(1858020155);
        if ((i & 6) == 0) {
            i2 = (composerD.R(titleItemWithInteractions) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(function1) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerD.R(message) ? 2048 : 1024;
        }
        int i4 = i2;
        if (composerD.g((i4 & 1171) != 1170, i4 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1858020155, i4, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.CarouselTextColumn (CarouselEntry.kt:264)");
            }
            Modifier modifierF = g3.f(modifier, 0.0f, 1, (Object) null);
            pk0.a.c cVar = pk0.a.c.a;
            Modifier modifierR = androidx.compose.foundation.layout.o2.r(modifierF, cVar.f(), cVar.f(), cVar.f(), 0.0f, 8, (Object) null);
            y1.e.a aVar = y1.e.a;
            y1.e.b bVarG = aVar.g();
            androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(iVar.d(), bVarG, composerD, 54);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierR);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            Modifier modifierA = androidx.compose.foundation.layout.f0.a.a(Modifier.a, 1.0f, true);
            u2.d0 d0VarA2 = androidx.compose.foundation.layout.b0.a(iVar.e(), aVar.g(), composerD, 54);
            int iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierA);
            Function0 function0A2 = aVar2.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarA2, aVar2.e());
            q3.b(composerA2, c0VarI2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar2.f());
            Modifier modifierR2 = androidx.compose.foundation.layout.o2.r(modifier, 0.0f, 0.0f, 0.0f, cVar.c(), 7, (Object) null);
            String title = titleItemWithInteractions.getTitleItem().getTitle();
            r3.j.a aVar3 = r3.j.b;
            int iA = aVar3.a();
            u7 u7Var = u7.a;
            int i5 = u7.b;
            z2 z2VarC = u7Var.e(composerD, i5).C();
            r3.v.a aVar4 = r3.v.a;
            af.g(title, modifierR2, 0L, (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(iA), 0L, aVar4.b(), false, 1, 0, (Function1) null, z2VarC, composerD, 0, 24960, 109564);
            composerD = composerD;
            String subTitle = titleItemWithInteractions.getTitleItem().getSubTitle();
            if (subTitle == null) {
                composerD.v(1913643398);
                composerD.t();
                i3 = i4;
            } else {
                composerD.v(1913643399);
                i3 = i4;
                af.g(subTitle, modifier, 0L, (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(aVar3.a()), 0L, aVar4.b(), false, 3, 0, (Function1) null, u7Var.e(composerD, i5).e(), composerD, i4 & 112, 24960, 109564);
                composerD = composerD;
                Unit unit = Unit.INSTANCE;
                composerD.t();
            }
            composerD.l();
            final OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem = (OptionItem.TypedOptionItem.TitleOptionItem) CollectionsKt.firstOrNull(titleItemWithInteractions.getInteractionItems());
            if (titleOptionItem == null) {
                composerD.v(803103494);
                composerD.t();
                function2 = function1;
                message2 = message;
            } else {
                composerD.v(803103495);
                message2 = message;
                boolean z = message2 == null;
                int i6 = i3;
                boolean zR = composerD.R(titleOptionItem) | ((i6 & 896) == 256);
                Object objO = composerD.O();
                if (zR || objO == Composer.a.a()) {
                    function2 = function1;
                    objO = new Function0() { // from class: ak0.f
                        public final Object invoke() {
                            return s.B(function2, titleOptionItem);
                        }
                    };
                    composerD.I(objO);
                } else {
                    function2 = function1;
                }
                g1.z0.m((Function0) objO, modifier, z, (androidx.compose.ui.graphics.x1) null, (g1.r0) null, (g1.t0) null, (androidx.compose.foundation.t) null, (androidx.compose.foundation.layout.r2) null, (e0.m) null, s1.v.e(-253066099, true, new Function3() { // from class: ak0.g
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return s.C(titleOptionItem, message2, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, (i6 & 112) | 805306368, 504);
                Unit unit2 = Unit.INSTANCE;
                composerD.t();
            }
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            function2 = function1;
            message2 = message;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            final Message message3 = message2;
            final Function1<? super OptionItem, Unit> function3 = function2;
            d3VarF.a(new Function2() { // from class: ak0.h
                public final Object invoke(Object obj, Object obj2) {
                    return s.D(titleItemWithInteractions, modifier, function3, message3, i, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final Unit C(OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem, Message message, e3 e3Var, Composer composer, int i) {
        long carouselButtonTextDisabled;
        Intrinsics.checkNotNullParameter(e3Var, "$this$TextButton");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-253066099, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.CarouselTextColumn.<anonymous>.<anonymous>.<anonymous> (CarouselEntry.kt:305)");
            }
            String title = titleOptionItem.getTitleItem().getTitle();
            int iA = r3.j.b.a();
            if (message == null) {
                composer.v(-1424323349);
                carouselButtonTextDisabled = pk0.k.j(u7.a, composer, u7.b).getCarousel().getCarouselButtonText();
                composer.t();
            } else {
                composer.v(-1424211997);
                carouselButtonTextDisabled = pk0.k.j(u7.a, composer, u7.b).getCarousel().getCarouselButtonTextDisabled();
                composer.t();
            }
            af.g(title, (Modifier) null, carouselButtonTextDisabled, (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(iA), 0L, 0, false, 1, 0, (Function1) null, (z2) null, composer, 0, 24576, 244730);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(TitleItem.TitleItemWithInteractions titleItemWithInteractions, Modifier modifier, Function1 function1, Message message, int i, Composer composer, int i2) {
        A(titleItemWithInteractions, modifier, function1, message, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void E(final Modifier modifier, final List<TitleItem.TitleItemWithInteractions> list, final k0.d1 d1Var, final long j, final long j2, final float f, final kotlinx.coroutines.p0 p0Var, Composer composer, final int i) {
        int i2;
        List<TitleItem.TitleItemWithInteractions> list2;
        Modifier modifier2 = modifier;
        Composer composerD = composer.D(193351081);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            list2 = list;
            i2 |= composerD.R(list2) ? 32 : 16;
        } else {
            list2 = list;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.changed(d1Var) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerD.A(j) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerD.A(j2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerD.x(f) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerD.R(p0Var) ? 1048576 : 524288;
        }
        if (composerD.g((599187 & i2) != 599186, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(193351081, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.IndicatorDots (CarouselEntry.kt:163)");
            }
            final String strB = b3.h.b(kj0.h.k, new Object[]{Integer.valueOf(d1Var.s() + 1), Integer.valueOf(list2.size())}, composerD, 0);
            Modifier modifierH = g3.h(g3.A(modifier2, (y1.e.c) null, false, 3, (Object) null), 0.0f, 1, (Object) null);
            boolean zChanged = composerD.changed(strB);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new Function1() { // from class: ak0.n
                    public final Object invoke(Object obj) {
                        return s.F(strB, (d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierE = d3.u.e(modifierH, true, (Function1) objO);
            u2.d0 d0VarB = b3.b(androidx.compose.foundation.layout.i.a.e(), y1.e.a.l(), composerD, 6);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierE);
            w2.g.a aVar = w2.g.y0;
            Function0 function0A = aVar.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarB, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE2, aVar.f());
            f3 f3Var = f3.a;
            composerD.v(1236568316);
            int size = list.size();
            final int i3 = 0;
            while (i3 < size) {
                long j3 = d1Var.s() == i3 ? j : j2;
                int i4 = i3 + 1;
                int i5 = size;
                final String strB2 = b3.h.b(kj0.h.l, new Object[]{Integer.valueOf(i4), Integer.valueOf(list.size())}, composerD, 0);
                Modifier modifierD = androidx.compose.foundation.h.d(g3.r(c2.e.a(androidx.compose.foundation.layout.o2.n(modifier2, pk0.a.c.a.c()), n0.h.g()), f), j3, (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                boolean zR = composerD.R(p0Var) | ((i2 & 896) == 256) | composerD.z(i3);
                Object objO2 = composerD.O();
                if (zR || objO2 == Composer.a.a()) {
                    objO2 = new Function0() { // from class: ak0.o
                        public final Object invoke() {
                            return s.G(p0Var, d1Var, i3);
                        }
                    };
                    composerD.I(objO2);
                }
                Modifier modifierJ = androidx.compose.foundation.z.j(modifierD, false, (String) null, (d3.j) null, (e0.m) null, (Function0) objO2, 15, (Object) null);
                boolean zChanged2 = composerD.changed(strB2);
                Object objO3 = composerD.O();
                if (zChanged2 || objO3 == Composer.a.a()) {
                    objO3 = new Function1() { // from class: ak0.p
                        public final Object invoke(Object obj) {
                            return s.H(strB2, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                androidx.compose.foundation.layout.p.b(d3.u.f(modifierJ, false, (Function1) objO3, 1, (Object) null), composerD, 0);
                modifier2 = modifier;
                i3 = i4;
                size = i5;
            }
            composerD.t();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.q
                public final Object invoke(Object obj, Object obj2) {
                    return s.I(modifier, list, d1Var, j, j2, f, p0Var, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(String str, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(kotlinx.coroutines.p0 p0Var, k0.d1 d1Var, int i) {
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(d1Var, i, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(String str, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(Modifier modifier, List list, k0.d1 d1Var, long j, long j2, float f, kotlinx.coroutines.p0 p0Var, int i, Composer composer, int i2) {
        E(modifier, list, d1Var, j, j2, f, p0Var, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void p(final float f, final Modifier modifier, final FileAsset.ImageAsset imageAsset, final TitleItem.TitleItemWithInteractions titleItemWithInteractions, final Function1<? super OptionItem, Unit> function1, final Message message, Composer composer, final int i) {
        float f2;
        int i2;
        FileAsset.ImageAsset imageAsset2;
        TitleItem.TitleItemWithInteractions titleItemWithInteractions2;
        Composer composer2;
        long jH;
        List selectedOptions;
        OptionItem.SelectionsOptionItem selectionsOptionItem;
        Composer composerD = composer.D(197723740);
        if ((i & 6) == 0) {
            f2 = f;
            i2 = (composerD.x(f2) ? 4 : 2) | i;
        } else {
            f2 = f;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            imageAsset2 = imageAsset;
            i2 |= composerD.R(imageAsset2) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        } else {
            imageAsset2 = imageAsset;
        }
        if ((i & 3072) == 0) {
            titleItemWithInteractions2 = titleItemWithInteractions;
            i2 |= composerD.R(titleItemWithInteractions2) ? 2048 : 1024;
        } else {
            titleItemWithInteractions2 = titleItemWithInteractions;
        }
        if ((i & 24576) == 0) {
            i2 |= composerD.R(function1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerD.R(message) ? 131072 : 65536;
        }
        if (composerD.g((74899 & i2) != 74898, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(197723740, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.CarouselCardItem (CarouselEntry.kt:214)");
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
            Modifier.a aVar = Modifier.a;
            pk0.a.e eVar = pk0.a.e.a;
            Modifier modifierN = androidx.compose.foundation.layout.o2.n(g3.i(g3.w(aVar, eVar.d()), eVar.f()), pk0.a.c.a.f());
            float fB = z ? pk0.a.f.a.b() : pk0.a.a.a();
            if (z) {
                composerD.v(1988770781);
                jH = pk0.k.j(u7.a, composerD, u7.b).getCarousel().getCarouselSelectedHighlight();
                composerD.t();
            } else {
                composerD.v(1988879653);
                composerD.t();
                jH = androidx.compose.ui.graphics.i0.b.h();
            }
            Modifier modifierH = androidx.compose.foundation.m.h(modifierN, fB, jH, n0.h.d(f2));
            g1.d1 d1Var = g1.d1.a;
            float fA = pk0.a.C0041a.a.a();
            int i4 = g1.d1.b;
            g1.e1 e1VarC = d1Var.c(fA, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, (i4 << 18) | 6, 62);
            n0.g gVarD = n0.h.d(f2);
            g1.c1 c1VarB = d1Var.b(pk0.k.j(u7.a, composerD, u7.b).getCarousel().getCarouselBackground(), 0L, 0L, 0L, composerD, i4 << 12, 14);
            final boolean z2 = z;
            final FileAsset.ImageAsset imageAsset3 = imageAsset2;
            final TitleItem.TitleItemWithInteractions titleItemWithInteractions3 = titleItemWithInteractions2;
            g1.j1.i(modifierH, gVarD, c1VarB, e1VarC, s1.v.e(1483706625, true, new Function3() { // from class: ak0.r
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return s.q(modifier, imageAsset3, z2, titleItemWithInteractions3, function1, message, (androidx.compose.foundation.layout.e0) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, 24576, 0);
            composer2 = composerD;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.e
                public final Object invoke(Object obj, Object obj2) {
                    return s.r(f, modifier, imageAsset, titleItemWithInteractions, function1, message, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(Modifier modifier, FileAsset.ImageAsset imageAsset, boolean z, TitleItem.TitleItemWithInteractions titleItemWithInteractions, Function1 function1, Message message, androidx.compose.foundation.layout.e0 e0Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(e0Var, "$this$ElevatedCard");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1483706625, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.CarouselCardItem.<anonymous> (CarouselEntry.kt:253)");
            }
            y(modifier, imageAsset, z, composer, 0);
            A(titleItemWithInteractions, modifier, function1, message, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(float f, Modifier modifier, FileAsset.ImageAsset imageAsset, TitleItem.TitleItemWithInteractions titleItemWithInteractions, Function1 function1, Message message, int i, Composer composer, int i2) {
        p(f, modifier, imageAsset, titleItemWithInteractions, function1, message, composer, k1.k2.a(i | 1));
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
  0x00f1: PHI (r5v29 androidx.compose.ui.Modifier) = (r5v6 androidx.compose.ui.Modifier), (r5v3 androidx.compose.ui.Modifier), (r5v3 androidx.compose.ui.Modifier) binds: [B:93:0x0129, B:82:0x00ee, B:83:0x00f0] A[DONT_GENERATE, DONT_INLINE]
  0x00f1: PHI (r7v23 int) = (r7v17 int), (r7v25 int), (r7v26 int) binds: [B:93:0x0129, B:82:0x00ee, B:83:0x00f0] A[DONT_GENERATE, DONT_INLINE]
  0x00f1: PHI (r8v9 long) = (r8v6 long), (r8v5 long), (r8v5 long) binds: [B:93:0x0129, B:82:0x00ee, B:83:0x00f0] A[DONT_GENERATE, DONT_INLINE]
  0x00f1: PHI (r11v12 long) = (r11v5 long), (r11v3 long), (r11v3 long) binds: [B:93:0x0129, B:82:0x00ee, B:83:0x00f0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:85:0x00f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:89:0x0100  */
    /* JADX WARN: Code duplicated, block: B:92:0x0116  */
    /* JADX WARN: Code duplicated, block: B:94:0x012b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0141  */
    public static final void s(Modifier modifier, final ChoicesFormat.CarouselFormat carouselFormat, final Message message, final Function1<? super OptionItem, Unit> function1, long j, long j2, float f, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        long carouselProgressIndicatorActive;
        long carouselProgressIndicatorInActive;
        float f2;
        boolean z;
        Composer composer2;
        final Modifier modifier3;
        final long j3;
        final long j4;
        final float f3;
        d3 d3VarF;
        long j5;
        Modifier modifier4;
        int i4;
        float fH;
        final List items;
        MessageFormat content;
        ChoicesResponseFormat.ChoicesResponseSelectionsFormat choicesResponseSelectionsFormat;
        String optionId;
        Object objO;
        int i5;
        boolean zR;
        Object objO2;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        int iHashCode2;
        Function0 function0A2;
        Composer composerA2;
        Function2 function2B2;
        Object objO3;
        Iterator it;
        Iterator it2;
        int i6;
        int i7;
        boolean z2;
        List selectedOptions;
        OptionItem.SelectionsOptionItem selectionsOptionItem;
        Intrinsics.checkNotNullParameter(carouselFormat, "carousel");
        Intrinsics.checkNotNullParameter(function1, "onSelection");
        Composer composerD = composer.D(731398321);
        int i8 = i2 & 1;
        if (i8 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.R(carouselFormat) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(message) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.R(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                carouselProgressIndicatorActive = j;
                int i9 = composerD.A(carouselProgressIndicatorActive) ? 16384 : 8192;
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
                int i10 = composerD.A(carouselProgressIndicatorInActive) ? 131072 : 65536;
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
                i3 |= composerD.x(f2) ? 1048576 : 524288;
            }
            if ((599187 & i3) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                composerD.S();
                if ((i & 1) != 0 || composerD.s()) {
                    if (i8 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if ((i2 & 16) != 0) {
                        carouselProgressIndicatorActive = pk0.k.j(u7.a, composerD, u7.b).getCarousel().getCarouselProgressIndicatorActive();
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        carouselProgressIndicatorInActive = pk0.k.j(u7.a, composerD, u7.b).getCarousel().getCarouselProgressIndicatorInActive();
                        i3 &= -458753;
                    }
                    if (i11 != 0) {
                        j5 = carouselProgressIndicatorInActive;
                        modifier4 = modifier2;
                        i4 = i3;
                        fH = u3.h.h(11);
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(731398321, i4, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.CarouselEntry (CarouselEntry.kt:79)");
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
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = k1.q0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO);
                    }
                    kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) objO;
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
                    zR = composerD.R(items);
                    objO2 = composerD.O();
                    if (zR || objO2 == Composer.a.a()) {
                        objO2 = new Function0() { // from class: ak0.d
                            public final Object invoke() {
                                return Integer.valueOf(s.t(items));
                            }
                        };
                        composerD.I(objO2);
                    }
                    final k0.d1 d1VarN = k0.h1.n(i5, 0.0f, (Function0) objO2, composerD, 0, 2);
                    Modifier modifierW = g3.w(Modifier.a, pk0.a.e.a.e());
                    androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
                    androidx.compose.foundation.layout.i.m mVarK = iVar.k();
                    y1.e.a aVar = y1.e.a;
                    u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(mVarK, aVar.k(), composerD, 0);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    k1.c0 c0VarI = composerD.i();
                    Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierW);
                    w2.g.a aVar2 = w2.g.y0;
                    function0A = aVar2.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarA, aVar2.e());
                    q3.b(composerA, c0VarI, aVar2.g());
                    function2B = aVar2.b();
                    if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE, aVar2.f());
                    androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                    Modifier modifierH = g3.h(modifier4, 0.0f, 1, (Object) null);
                    u2.d0 d0VarB = b3.b(iVar.j(), aVar.l(), composerD, 0);
                    iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                    k1.c0 c0VarI2 = composerD.i();
                    Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierH);
                    function0A2 = aVar2.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A2);
                    } else {
                        composerD.j();
                    }
                    composerA2 = q3.a(composerD);
                    q3.b(composerA2, d0VarB, aVar2.e());
                    q3.b(composerA2, c0VarI2, aVar2.g());
                    function2B2 = aVar2.b();
                    if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    }
                    q3.b(composerA2, modifierE2, aVar2.f());
                    Modifier modifierC = e3.c(f3.a, modifier4, 1.0f, false, 2, (Object) null);
                    objO3 = composerD.O();
                    if (objO3 == Composer.a.a()) {
                        objO3 = new Function1() { // from class: ak0.j
                            public final Object invoke(Object obj) {
                                return s.u((d3.f0) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    final Modifier modifier5 = modifier4;
                    int i12 = i4;
                    k0.c0.h(d1VarN, d3.u.f(modifierC, false, (Function1) objO3, 1, (Object) null), (androidx.compose.foundation.layout.r2) null, (k0.o) null, 0, 0.0f, (y1.e.c) null, (c0.f2) null, false, false, (Function1) null, (p2.a) null, (d0.o) null, (OverscrollEffect) null, s1.v.e(1691017676, true, new Function4() { // from class: ak0.k
                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                            return s.v(d1VarN, modifier5, carouselFormat, items, function1, message, (k0.r0) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composerD, 54), composerD, 0, 24576, 16380);
                    composer2 = composerD;
                    composer2.l();
                    int i13 = i12 & 14;
                    int i14 = i12 >> 3;
                    float f4 = fH;
                    long j6 = carouselProgressIndicatorActive;
                    long j7 = j5;
                    E(modifier5, items, d1VarN, j6, j7, f4, p0Var, composer2, i13 | (i14 & 7168) | (57344 & i14) | (i14 & 458752));
                    composer2.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier5;
                    j3 = j6;
                    j4 = j7;
                    f3 = f4;
                } else {
                    composerD.r();
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        i3 &= -458753;
                    }
                }
                j5 = carouselProgressIndicatorInActive;
                modifier4 = modifier2;
                i4 = i3;
                fH = f2;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(731398321, i4, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.CarouselEntry (CarouselEntry.kt:79)");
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
                objO = composerD.O();
                if (objO == Composer.a.a()) {
                    objO = k1.q0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO);
                }
                kotlinx.coroutines.p0 p0Var2 = (kotlinx.coroutines.p0) objO;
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
                zR = composerD.R(items);
                objO2 = composerD.O();
                if (zR) {
                    objO2 = new Function0() { // from class: ak0.d
                        public final Object invoke() {
                            return Integer.valueOf(s.t(items));
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function0() { // from class: ak0.d
                        public final Object invoke() {
                            return Integer.valueOf(s.t(items));
                        }
                    };
                    composerD.I(objO2);
                }
                final k0.d1 d1VarN2 = k0.h1.n(i5, 0.0f, (Function0) objO2, composerD, 0, 2);
                Modifier modifierW2 = g3.w(Modifier.a, pk0.a.e.a.e());
                androidx.compose.foundation.layout.i iVar2 = androidx.compose.foundation.layout.i.a;
                androidx.compose.foundation.layout.i.m mVarK2 = iVar2.k();
                y1.e.a aVar3 = y1.e.a;
                u2.d0 d0VarA2 = androidx.compose.foundation.layout.b0.a(mVarK2, aVar3.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI3 = composerD.i();
                Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierW2);
                w2.g.a aVar4 = w2.g.y0;
                function0A = aVar4.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarA2, aVar4.e());
                q3.b(composerA, c0VarI3, aVar4.g());
                function2B = aVar4.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE3, aVar4.f());
                androidx.compose.foundation.layout.f0 f0Var2 = androidx.compose.foundation.layout.f0.a;
                Modifier modifierH2 = g3.h(modifier4, 0.0f, 1, (Object) null);
                u2.d0 d0VarB2 = b3.b(iVar2.j(), aVar3.l(), composerD, 0);
                iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI4 = composerD.i();
                Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierH2);
                function0A2 = aVar4.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarB2, aVar4.e());
                q3.b(composerA2, c0VarI4, aVar4.g());
                function2B2 = aVar4.b();
                if (composerA2.C()) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE4, aVar4.f());
                Modifier modifierC2 = e3.c(f3.a, modifier4, 1.0f, false, 2, (Object) null);
                objO3 = composerD.O();
                if (objO3 == Composer.a.a()) {
                    objO3 = new Function1() { // from class: ak0.j
                        public final Object invoke(Object obj) {
                            return s.u((d3.f0) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                final Modifier modifier6 = modifier4;
                int i15 = i4;
                k0.c0.h(d1VarN2, d3.u.f(modifierC2, false, (Function1) objO3, 1, (Object) null), (androidx.compose.foundation.layout.r2) null, (k0.o) null, 0, 0.0f, (y1.e.c) null, (c0.f2) null, false, false, (Function1) null, (p2.a) null, (d0.o) null, (OverscrollEffect) null, s1.v.e(1691017676, true, new Function4() { // from class: ak0.k
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        return s.v(d1VarN2, modifier6, carouselFormat, items, function1, message, (k0.r0) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composerD, 54), composerD, 0, 24576, 16380);
                composer2 = composerD;
                composer2.l();
                int i16 = i15 & 14;
                int i17 = i15 >> 3;
                float f5 = fH;
                long j8 = carouselProgressIndicatorActive;
                long j9 = j5;
                E(modifier6, items, d1VarN2, j8, j9, f5, p0Var2, composer2, i16 | (i17 & 7168) | (57344 & i17) | (i17 & 458752));
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier6;
                j3 = j8;
                j4 = j9;
                f3 = f5;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                j3 = carouselProgressIndicatorActive;
                j4 = carouselProgressIndicatorInActive;
                f3 = f2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: ak0.l
                    public final Object invoke(Object obj, Object obj2) {
                        return s.x(modifier3, carouselFormat, message, function1, j3, j4, f3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
        if (composerD.g(z, i3 & 1)) {
            composerD.S();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    modifier2 = Modifier.a;
                }
                if ((i2 & 16) != 0) {
                    carouselProgressIndicatorActive = pk0.k.j(u7.a, composerD, u7.b).getCarousel().getCarouselProgressIndicatorActive();
                    i3 &= -57345;
                }
                if ((i2 & 32) != 0) {
                    carouselProgressIndicatorInActive = pk0.k.j(u7.a, composerD, u7.b).getCarousel().getCarouselProgressIndicatorInActive();
                    i3 &= -458753;
                }
                if (i11 != 0) {
                    j5 = carouselProgressIndicatorInActive;
                    modifier4 = modifier2;
                    i4 = i3;
                    fH = u3.h.h(11);
                } else {
                    j5 = carouselProgressIndicatorInActive;
                    modifier4 = modifier2;
                    i4 = i3;
                    fH = f2;
                }
            } else {
                if (i8 != 0) {
                    modifier2 = Modifier.a;
                }
                if ((i2 & 16) != 0) {
                    carouselProgressIndicatorActive = pk0.k.j(u7.a, composerD, u7.b).getCarousel().getCarouselProgressIndicatorActive();
                    i3 &= -57345;
                }
                if ((i2 & 32) != 0) {
                    carouselProgressIndicatorInActive = pk0.k.j(u7.a, composerD, u7.b).getCarousel().getCarouselProgressIndicatorInActive();
                    i3 &= -458753;
                }
                if (i11 != 0) {
                    j5 = carouselProgressIndicatorInActive;
                    modifier4 = modifier2;
                    i4 = i3;
                    fH = u3.h.h(11);
                } else {
                    j5 = carouselProgressIndicatorInActive;
                    modifier4 = modifier2;
                    i4 = i3;
                    fH = f2;
                }
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(731398321, i4, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.CarouselEntry (CarouselEntry.kt:79)");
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
            objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = k1.q0.k(EmptyCoroutineContext.INSTANCE, composerD);
                composerD.I(objO);
            }
            kotlinx.coroutines.p0 p0Var3 = (kotlinx.coroutines.p0) objO;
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
            zR = composerD.R(items);
            objO2 = composerD.O();
            if (zR) {
                objO2 = new Function0() { // from class: ak0.d
                    public final Object invoke() {
                        return Integer.valueOf(s.t(items));
                    }
                };
                composerD.I(objO2);
            } else {
                objO2 = new Function0() { // from class: ak0.d
                    public final Object invoke() {
                        return Integer.valueOf(s.t(items));
                    }
                };
                composerD.I(objO2);
            }
            final k0.d1 d1VarN3 = k0.h1.n(i5, 0.0f, (Function0) objO2, composerD, 0, 2);
            Modifier modifierW3 = g3.w(Modifier.a, pk0.a.e.a.e());
            androidx.compose.foundation.layout.i iVar3 = androidx.compose.foundation.layout.i.a;
            androidx.compose.foundation.layout.i.m mVarK3 = iVar3.k();
            y1.e.a aVar5 = y1.e.a;
            u2.d0 d0VarA3 = androidx.compose.foundation.layout.b0.a(mVarK3, aVar5.k(), composerD, 0);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI5 = composerD.i();
            Modifier modifierE5 = androidx.compose.ui.c.e(composerD, modifierW3);
            w2.g.a aVar6 = w2.g.y0;
            function0A = aVar6.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarA3, aVar6.e());
            q3.b(composerA, c0VarI5, aVar6.g());
            function2B = aVar6.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE5, aVar6.f());
            androidx.compose.foundation.layout.f0 f0Var3 = androidx.compose.foundation.layout.f0.a;
            Modifier modifierH3 = g3.h(modifier4, 0.0f, 1, (Object) null);
            u2.d0 d0VarB3 = b3.b(iVar3.j(), aVar5.l(), composerD, 0);
            iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI6 = composerD.i();
            Modifier modifierE6 = androidx.compose.ui.c.e(composerD, modifierH3);
            function0A2 = aVar6.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarB3, aVar6.e());
            q3.b(composerA2, c0VarI6, aVar6.g());
            function2B2 = aVar6.b();
            if (composerA2.C()) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            } else {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE6, aVar6.f());
            Modifier modifierC3 = e3.c(f3.a, modifier4, 1.0f, false, 2, (Object) null);
            objO3 = composerD.O();
            if (objO3 == Composer.a.a()) {
                objO3 = new Function1() { // from class: ak0.j
                    public final Object invoke(Object obj) {
                        return s.u((d3.f0) obj);
                    }
                };
                composerD.I(objO3);
            }
            final Modifier modifier7 = modifier4;
            int i18 = i4;
            k0.c0.h(d1VarN3, d3.u.f(modifierC3, false, (Function1) objO3, 1, (Object) null), (androidx.compose.foundation.layout.r2) null, (k0.o) null, 0, 0.0f, (y1.e.c) null, (c0.f2) null, false, false, (Function1) null, (p2.a) null, (d0.o) null, (OverscrollEffect) null, s1.v.e(1691017676, true, new Function4() { // from class: ak0.k
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return s.v(d1VarN3, modifier7, carouselFormat, items, function1, message, (k0.r0) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composerD, 54), composerD, 0, 24576, 16380);
            composer2 = composerD;
            composer2.l();
            int i19 = i18 & 14;
            int i110 = i18 >> 3;
            float f6 = fH;
            long j10 = carouselProgressIndicatorActive;
            long j11 = j5;
            E(modifier7, items, d1VarN3, j10, j11, f6, p0Var3, composer2, i19 | (i110 & 7168) | (57344 & i110) | (i110 & 458752));
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier7;
            j3 = j10;
            j4 = j11;
            f3 = f6;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
            j3 = carouselProgressIndicatorActive;
            j4 = carouselProgressIndicatorInActive;
            f3 = f2;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.l
                public final Object invoke(Object obj, Object obj2) {
                    return s.x(modifier3, carouselFormat, message, function1, j3, j4, f3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int t(List list) {
        return list.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.j0(f0Var, d3.g.b.a());
        d3.d0.B0(f0Var, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(k0.d1 d1Var, Modifier modifier, ChoicesFormat.CarouselFormat carouselFormat, List list, Function1 function1, Message message, k0.r0 r0Var, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(r0Var, "$this$HorizontalPager");
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1691017676, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.CarouselEntry.<anonymous>.<anonymous>.<anonymous> (CarouselEntry.kt:118)");
        }
        final float fAbs = ((1.0f - Math.abs((d1Var.s() - i) + d1Var.t())) * 0.25f) + 0.75f;
        boolean zX = composer.x(fAbs);
        Object objO = composer.O();
        if (zX || objO == Composer.a.a()) {
            objO = new Function1() { // from class: ak0.m
                public final Object invoke(Object obj) {
                    return s.w(fAbs, (androidx.compose.ui.graphics.x0) obj);
                }
            };
            composer.I(objO);
        }
        Modifier modifierA = c2.a.a(androidx.compose.ui.graphics.w0.a(modifier, (Function1) objO), RangesKt.coerceIn(fAbs, 0.0f, 1.0f));
        pk0.a.d dVar = pk0.a.d.a;
        Modifier modifierA2 = c2.e.a(modifierA, n0.h.d(dVar.a()));
        u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(y1.e.a.o(), false);
        int iHashCode = Long.hashCode(k1.g.b(composer, 0));
        k1.c0 c0VarI = composer.i();
        Modifier modifierE = androidx.compose.ui.c.e(composer, modifierA2);
        w2.g.a aVar = w2.g.y0;
        Function0 function0A = aVar.a();
        if (composer.E() == null) {
            k1.g.d();
        }
        composer.n();
        if (composer.C()) {
            composer.V(function0A);
        } else {
            composer.j();
        }
        Composer composerA = q3.a(composer);
        q3.b(composerA, d0VarI, aVar.e());
        q3.b(composerA, c0VarI, aVar.g());
        Function2 function2B = aVar.b();
        if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
            composerA.I(Integer.valueOf(iHashCode));
            composerA.e(Integer.valueOf(iHashCode), function2B);
        }
        q3.b(composerA, modifierE, aVar.f());
        androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
        p(dVar.a(), modifier, carouselFormat.findImageByInteractionItem((TitleItem.TitleItemWithInteractions) list.get(i)), (TitleItem.TitleItemWithInteractions) list.get(i), function1, message, composer, 6);
        composer.l();
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(float f, androidx.compose.ui.graphics.x0 x0Var) {
        Intrinsics.checkNotNullParameter(x0Var, "$this$graphicsLayer");
        x0Var.z(f);
        x0Var.E(f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(Modifier modifier, ChoicesFormat.CarouselFormat carouselFormat, Message message, Function1 function1, long j, long j2, float f, int i, int i2, Composer composer, int i3) {
        s(modifier, carouselFormat, message, function1, j, j2, f, composer, k1.k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void y(final Modifier modifier, final FileAsset.ImageAsset imageAsset, final boolean z, Composer composer, final int i) {
        int i2;
        u7 u7Var;
        int i3;
        Unit unit;
        Composer composerD = composer.D(-876708608);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(imageAsset) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.w(z) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if (composerD.g((i2 & 147) != 146, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-876708608, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.CarouselImage (CarouselEntry.kt:326)");
            }
            u7 u7Var2 = u7.a;
            int i4 = u7.b;
            Modifier modifierH = g3.h(g3.c(androidx.compose.foundation.h.d(modifier, pk0.k.j(u7Var2, composerD, i4).getCarousel().getCarouselImageBackground(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), 0.6f), 0.0f, 1, (Object) null);
            u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(y1.e.a.e(), false);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierH);
            w2.g.a aVar = w2.g.y0;
            Function0 function0A = aVar.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarI, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
            Context context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
            File file = imageAsset != null ? imageAsset.getFile() : null;
            if (file == null) {
                composerD.v(-1759214594);
                composerD.t();
                i3 = 0;
                u7Var = u7Var2;
                unit = null;
            } else {
                composerD.v(-1759214593);
                String strA = b3.h.a(kj0.h.i, composerD, 0);
                ab.s sVarA = qj0.c.a(context);
                u7Var = u7Var2;
                i3 = 0;
                bb.b.d(file, strA, sVarA, g3.h(modifier, 0.0f, 1, (Object) null), (Function1) null, (Function1) null, (y1.e) null, u2.h.a.a(), z ? 0.2f : 1.0f, (androidx.compose.ui.graphics.j0) null, 0, false, composerD, 12582912, 0, 3696);
                composerD = composerD;
                composerD.t();
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                composerD.v(-1758623113);
                k7.d(pk0.k.k(u7Var, composerD, i4).B(composerD, i3), b3.h.a(kj0.h.j, composerD, i3), g3.r(Modifier.a, pk0.a.b.a.d()), C0108v.b(pk0.k.j(u7Var, composerD, i4).getCarousel().getCarouselButtonTextDisabled(), pk0.k.k(u7Var, composerD, i4).B(composerD, i3)), composerD, 384, 0);
                composerD.t();
            } else {
                composerD.v(913082513);
                composerD.t();
            }
            if (z) {
                composerD.v(-1758146178);
                k7.d(pk0.k.k(u7Var, composerD, i4).i(composerD, i3), b3.h.a(kj0.h.m, composerD, i3), androidx.compose.foundation.layout.o2.n(androidx.compose.foundation.h.c(g3.r(Modifier.a, pk0.a.b.a.c()), pk0.k.j(u7Var, composerD, i4).getCarousel().getCarouselSelectedIconBackground(), n0.h.g()), pk0.a.c.a.e()), C0108v.b(pk0.k.j(u7Var, composerD, i4).getCarousel().getCarouselSelectedIconForeground(), pk0.k.k(u7Var, composerD, i4).i(composerD, i3)), composerD, 0, 0);
            } else {
                composerD.v(-1772060280);
            }
            composerD.t();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.i
                public final Object invoke(Object obj, Object obj2) {
                    return s.z(modifier, imageAsset, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(Modifier modifier, FileAsset.ImageAsset imageAsset, boolean z, int i, Composer composer, int i2) {
        y(modifier, imageAsset, z, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
