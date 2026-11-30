package ij0;

import android.content.ClipData;
import android.net.Uri;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntryStatus;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.NetworkError;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.ChoicesFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.ChoicesResponseFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.FormFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.FormResponseFormat;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.AttachmentConfiguration;
import i1.g8;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import l2.SMIStringResource;
import n1.i4;
import n1.j4;
import n1.v4;
import n1.w3;
import n1.z4;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p003jj0.EntryFocusState;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a«\u0001\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042#\u0010\f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00062!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000b0\u00062\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\u00062\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b0\u00062\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\u0006H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a§\u0001\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042#\u0010\f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00062!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000b0\u00062\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00162\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b0\u00062\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\u0006H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001aI\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b0\u00062\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\u0006H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a+\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b0\u0006H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a3\u0010\"\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\u00162\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016H\u0003¢\u0006\u0004\b\"\u0010#\u001aµ\u0001\u0010(\u001a\u00020\u000b2\b\b\u0002\u0010%\u001a\u00020$2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2#\u0010\f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00062!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000b0\u00062\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00162\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010&\u001a\u00020\u00042\b\b\u0002\u0010'\u001a\u00020\u00042\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016H\u0003¢\u0006\u0004\b(\u0010)\u001a7\u0010-\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00042\b\u0010+\u001a\u0004\u0018\u00010\u00072\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016H\u0003¢\u0006\u0004\b-\u0010.\u001a/\u00100\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b0\u00101\u001aK\u00104\u001a\u00020\u000b2\b\b\u0002\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020\u00042\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00162\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00162\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016H\u0001¢\u0006\u0004\b4\u00105\u001ai\u00108\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002#\u0010\f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00062!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000b0\u00062\b\u00107\u001a\u0004\u0018\u000106H\u0002¢\u0006\u0004\b8\u00109¨\u0006;²\u0006\u000e\u0010*\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\f\u0010:\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lvi0/a$b;", "entry", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;", "attachmentConfiguration", "", "useHumanAgentAvatar", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "attachmentId", "", "navigateToAttachmentViewer", "entryId", "navigateToForm", "Lui0/a$a;", "onRetry", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;", "onSelection", "onCancel", "E", "(Lvi0/a$b;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "Lkotlin/Function0;", "onRetryHandler", "z", "(Lvi0/a$b;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "Ljj0/i1;", "streamedEntryModel", "g0", "(Lvi0/a$b;Ljj0/i1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "i0", "(Lvi0/a$b;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "content", "subContent", "a0", "(Lvi0/a$b;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "Landroidx/compose/ui/e;", "modifier", "showFooter", "isOutboundEntry", "L", "(Landroidx/compose/ui/e;Lvi0/a$b;Ljj0/i1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;ZZZLkotlin/jvm/functions/Function2;Ln1/m;III)V", "isExpanded", "onCopy", "onDismiss", "c0", "(ZZLjava/lang/String;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "wasRevised", "Y", "(Lvi0/a$b;ZZLcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;Ln1/m;I)V", "avatar", "footer", "M", "(Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "Landroidx/compose/ui/platform/c3;", "uriHandler", "l0", "(Lvi0/a$b;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/platform/c3;)V", "focused", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposedEntryContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposedEntryContainer.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/ComposedEntryContainerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 9 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 10 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 11 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 12 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 13 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,588:1\n1282#2,6:589\n1282#2,6:595\n1282#2,6:601\n1282#2,6:608\n1282#2,6:614\n1282#2,6:662\n1282#2,6:668\n1282#2,6:675\n1282#2,6:681\n1282#2,6:687\n1282#2,6:693\n1282#2,6:699\n1282#2,6:705\n1282#2,3:718\n1285#2,3:722\n1282#2,6:936\n1#3:607\n87#4:620\n84#4,9:621\n94#4:660\n87#4:849\n84#4,9:850\n94#4:931\n80#5,6:630\n87#5,3:645\n90#5,2:654\n94#5:659\n80#5,6:735\n87#5,3:750\n90#5,2:759\n80#5,6:773\n87#5,3:788\n90#5,2:797\n94#5:802\n94#5:806\n80#5,6:818\n87#5,3:833\n90#5,2:842\n94#5:847\n80#5,6:859\n87#5,3:874\n90#5,2:883\n80#5,6:897\n87#5,3:912\n90#5,2:921\n94#5:926\n94#5:930\n391#6,9:636\n400#6,3:656\n391#6,9:741\n400#6:761\n391#6,9:779\n400#6,3:799\n401#6,2:804\n391#6,9:824\n400#6,3:844\n391#6,9:865\n400#6:885\n391#6,9:903\n400#6,3:923\n401#6,2:928\n4360#7,6:648\n4360#7,6:753\n4360#7,6:791\n4360#7,6:836\n4360#7,6:877\n4360#7,6:915\n75#8:661\n75#8:674\n75#8:725\n607#9:711\n604#9,6:712\n605#10:721\n99#11:726\n97#11,8:727\n106#11:807\n99#11:886\n95#11,10:887\n106#11:927\n70#12:762\n66#12,10:763\n77#12:803\n70#12:808\n67#12,9:809\n77#12:848\n85#13:932\n117#13,2:933\n85#13:935\n*S KotlinDebug\n*F\n+ 1 ComposedEntryContainer.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/ComposedEntryContainerKt\n*L\n98#1:589,6\n105#1:595,6\n106#1:601,6\n118#1:608,6\n155#1:614,6\n345#1:662,6\n346#1:668,6\n351#1:675,6\n369#1:681,6\n361#1:687,6\n378#1:693,6\n398#1:699,6\n400#1:705,6\n416#1:718,3\n416#1:722,3\n432#1:936,6\n319#1:620\n319#1:621,9\n319#1:660\n471#1:849\n471#1:850,9\n471#1:931\n319#1:630,6\n319#1:645,3\n319#1:654,2\n319#1:659\n419#1:735,6\n419#1:750,3\n419#1:759,2\n423#1:773,6\n423#1:788,3\n423#1:797,2\n423#1:802\n419#1:806\n455#1:818,6\n455#1:833,3\n455#1:842,2\n455#1:847\n471#1:859,6\n471#1:874,3\n471#1:883,2\n474#1:897,6\n474#1:912,3\n474#1:921,2\n474#1:926\n471#1:930\n319#1:636,9\n319#1:656,3\n419#1:741,9\n419#1:761\n423#1:779,9\n423#1:799,3\n419#1:804,2\n455#1:824,9\n455#1:844,3\n471#1:865,9\n471#1:885\n474#1:903,9\n474#1:923,3\n471#1:928,2\n319#1:648,6\n419#1:753,6\n423#1:791,6\n455#1:836,6\n471#1:877,6\n474#1:915,6\n344#1:661\n349#1:674\n417#1:725\n416#1:711\n416#1:712,6\n416#1:721\n419#1:726\n419#1:727,8\n419#1:807\n474#1:886\n474#1:887,10\n474#1:927\n423#1:762\n423#1:763,10\n423#1:803\n455#1:808\n455#1:809,9\n455#1:848\n346#1:932\n346#1:933,2\n350#1:935\n*E\n"})
public final class p2 {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposedEntryContainerKt$ComposedMessageContainer$5$1", f = "ComposedEntryContainer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ androidx.compose.ui.focus.k p;
        final /* synthetic */ EntryFocusState q;
        final /* synthetic */ v4<Boolean> r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.ui.focus.k kVar, EntryFocusState entryFocusState, v4<Boolean> v4Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.p = kVar;
            this.q = entryFocusState;
            this.r = v4Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.p, this.q, this.r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (p2.T(this.r)) {
                androidx.compose.ui.focus.k.g(this.p, 0, 1, (Object) null);
                this.q.j(true);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposedEntryContainerKt$MessageBubbleContextualMenu$1$1$1$1$1$1$1", f = "ComposedEntryContainer.kt", i = {}, l = {435}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ String p;
        final /* synthetic */ androidx.compose.ui.platform.d1 q;
        final /* synthetic */ Function0<Unit> r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, androidx.compose.ui.platform.d1 d1Var, Function0<Unit> function0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.p = str;
            this.q = d1Var;
            this.r = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.p, this.q, this.r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str = this.p;
                ClipData clipDataNewPlainText = ClipData.newPlainText(str, str);
                androidx.compose.ui.platform.d1 d1Var = this.q;
                Intrinsics.checkNotNull(clipDataNewPlainText);
                androidx.compose.ui.platform.c1 c1VarA = androidx.compose.ui.platform.l.a(clipDataNewPlainText);
                this.o = 1;
                if (d1Var.b(c1VarA, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.r.invoke();
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[jj0.i1.b.values().length];
            try {
                iArr[jj0.i1.b.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[jj0.i1.b.INVALID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z.i A(androidx.compose.animation.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$AnimatedContent");
        wi0.e eVar = wi0.e.a;
        return dVar.a(androidx.compose.animation.a.f(eVar.g(1000, 2000), wi0.e.n(eVar, 2000, 0, 2, null)), (z.u) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit B(final vi0.a.b bVar, final p003jj0.i1 i1Var, Function1 function1, Function1 function2, Function0 function0, AttachmentConfiguration attachmentConfiguration, boolean z, final Function1 function3, final Function1 function4, z.b bVar2, jj0.i1.b bVar3, n1.m mVar, int i) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(bVar2, "$this$AnimatedContent");
        if (n1.w.P()) {
            n1.w.Y(-1728162806, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.AnimatedEntryContent.<anonymous> (ComposedEntryContainer.kt:161)");
        }
        int i2 = bVar3 != null ? c.a[bVar3.ordinal()] : -1;
        if (i2 == 1) {
            mVar.s(1387888910);
            mVar.q();
        } else if (i2 != 2) {
            mVar.s(1387898857);
            L(null, bVar, i1Var, function1, function2, function0, attachmentConfiguration, z, false, false, v1.v.e(1780300377, true, new Function2() { // from class: ij0.t1
                public final Object invoke(Object obj, Object obj2) {
                    return p2.C(bVar, i1Var, function3, function4, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 0, 6, 769);
            mVar.q();
        } else {
            mVar.s(1387890540);
            String strA = e3.h.a(ui0.h.o1, mVar, 0);
            zj0.a.c cVar = zj0.a.c.a;
            kj0.k2.d(strA, null, null, androidx.compose.foundation.layout.p2.f(cVar.b(), cVar.f()), mVar, 0, 6);
            mVar.q();
        }
        if (n1.w.P()) {
            n1.w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(vi0.a.b bVar, p003jj0.i1 i1Var, Function1 function1, Function1 function2, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1780300377, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.AnimatedEntryContent.<anonymous>.<anonymous> (ComposedEntryContainer.kt:176)");
            }
            g0(bVar, i1Var, function1, function2, mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(vi0.a.b bVar, AttachmentConfiguration attachmentConfiguration, boolean z, Function1 function1, Function1 function2, Function0 function0, Function1 function3, Function1 function4, int i, n1.m mVar, int i2) {
        z(bVar, attachmentConfiguration, z, function1, function2, function0, function3, function4, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void E(@NotNull final vi0.a.b bVar, @NotNull final AttachmentConfiguration attachmentConfiguration, final boolean z, @NotNull final Function1<? super String, Unit> function1, @NotNull final Function1<? super String, Unit> function2, @NotNull final Function1<? super ui0.a.C0085a, Unit> function3, @NotNull final Function1<? super OptionItem, Unit> function4, @NotNull final Function1<? super ui0.a.C0085a, Unit> function5, @Nullable n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        vi0.a.b bVar2;
        boolean z2;
        vi0.a.b bVar3;
        Intrinsics.checkNotNullParameter(bVar, "entry");
        Intrinsics.checkNotNullParameter(attachmentConfiguration, "attachmentConfiguration");
        Intrinsics.checkNotNullParameter(function1, "navigateToAttachmentViewer");
        Intrinsics.checkNotNullParameter(function2, "navigateToForm");
        Intrinsics.checkNotNullParameter(function3, "onRetry");
        Intrinsics.checkNotNullParameter(function4, "onSelection");
        Intrinsics.checkNotNullParameter(function5, "onCancel");
        n1.m mVarA = mVar.A(-1752969862);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(bVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(attachmentConfiguration) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= mVarA.t(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(function1) ? NewHope.SENDB_BYTES : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.P(function2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= mVarA.P(function3) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= mVarA.P(function4) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= mVarA.P(function5) ? 8388608 : 4194304;
        }
        if (mVarA.e((4793491 & i2) != 4793490, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1752969862, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposedEntryContainer (ComposedEntryContainer.kt:96)");
            }
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            final n1.b2 b2Var = (n1.b2) objN;
            if (((Boolean) b2Var.getValue()).booleanValue()) {
                mVarA.s(-976838836);
                int i3 = ui0.h.f;
                int i4 = ui0.h.e;
                Object objN2 = mVarA.N();
                if (objN2 == aVar.a()) {
                    objN2 = new Function0() { // from class: ij0.b2
                        public final Object invoke() {
                            return p2.F(b2Var);
                        }
                    };
                    mVarA.G(objN2);
                }
                Function0 function0 = (Function0) objN2;
                boolean zP = ((458752 & i2) == 131072) | mVarA.P(bVar);
                Object objN3 = mVarA.N();
                if (zP || objN3 == aVar.a()) {
                    objN3 = new Function0() { // from class: ij0.h2
                        public final Object invoke() {
                            return p2.G(function3, bVar, b2Var);
                        }
                    };
                    mVarA.G(objN3);
                }
                z2 = true;
                bVar2 = null;
                p004xi0.m.i(i3, i4, function0, (Function0) objN3, ui0.h.a, ui0.h.c, null, mVarA, KyberEngine.KyberPolyBytes, 64);
                mVar2 = mVarA;
            } else {
                mVar2 = mVarA;
                bVar2 = null;
                z2 = true;
                mVar2.s(-223694296);
            }
            mVar2.q();
            if (((bVar.getIsOutboundEntry() && bVar.getStatus() == ConversationEntryStatus.Error && !(bVar.getError() instanceof NetworkError.ExpectationFailedError)) ? bVar : bVar2) == null) {
                mVar2.s(-216572481);
                mVar2.q();
                bVar3 = bVar2;
            } else {
                mVar2.s(-216572480);
                Object objN4 = mVar2.N();
                if (objN4 == aVar.a()) {
                    objN4 = new Function0() { // from class: ij0.i2
                        public final Object invoke() {
                            return p2.H(b2Var);
                        }
                    };
                    mVar2.G(objN4);
                }
                bVar3 = (Function0) objN4;
                mVar2.q();
            }
            int i5 = i2;
            final vi0.a.b bVar4 = bVar3;
            a0(bVar, v1.v.e(804221082, z2, new Function2() { // from class: ij0.j2
                public final Object invoke(Object obj, Object obj2) {
                    return p2.I(bVar, attachmentConfiguration, z, function1, function2, bVar4, function4, function5, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar2, 54), v1.v.e(-1351906341, z2, new Function2() { // from class: ij0.k2
                public final Object invoke(Object obj, Object obj2) {
                    return p2.J(bVar, function4, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar2, 54), mVar2, (i5 & 14) | 432);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: ij0.l2
                public final Object invoke(Object obj, Object obj2) {
                    return p2.K(bVar, attachmentConfiguration, z, function1, function2, function3, function4, function5, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(n1.b2 b2Var) {
        b2Var.setValue(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(Function1 function1, vi0.a.b bVar, n1.b2 b2Var) {
        function1.invoke(bVar);
        b2Var.setValue(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(n1.b2 b2Var) {
        b2Var.setValue(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(vi0.a.b bVar, AttachmentConfiguration attachmentConfiguration, boolean z, Function1 function1, Function1 function2, Function0 function0, Function1 function3, Function1 function4, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(804221082, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposedEntryContainer.<anonymous> (ComposedEntryContainer.kt:122)");
            }
            z(bVar, attachmentConfiguration, z, function1, function2, function0, function3, function4, mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J(vi0.a.b bVar, Function1 function1, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1351906341, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposedEntryContainer.<anonymous> (ComposedEntryContainer.kt:134)");
            }
            i0(bVar, function1, mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K(vi0.a.b bVar, AttachmentConfiguration attachmentConfiguration, boolean z, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, int i, n1.m mVar, int i2) {
        E(bVar, attachmentConfiguration, z, function1, function2, function3, function4, function5, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:128:0x0181  */
    /* JADX WARN: Code duplicated, block: B:129:0x018c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0195  */
    /* JADX WARN: Code duplicated, block: B:134:0x01af  */
    /* JADX WARN: Code duplicated, block: B:136:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:139:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:142:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:145:0x0216  */
    /* JADX WARN: Code duplicated, block: B:146:0x021d  */
    /* JADX WARN: Code duplicated, block: B:149:0x023f  */
    /* JADX WARN: Code duplicated, block: B:152:0x0254  */
    /* JADX WARN: Code duplicated, block: B:153:0x026e  */
    /* JADX WARN: Code duplicated, block: B:155:0x0282  */
    /* JADX WARN: Code duplicated, block: B:158:0x0295  */
    /* JADX WARN: Code duplicated, block: B:159:0x0297  */
    /* JADX WARN: Code duplicated, block: B:162:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:163:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:166:0x02af  */
    /* JADX WARN: Code duplicated, block: B:167:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:172:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:180:0x0328  */
    /* JADX WARN: Code duplicated, block: B:183:0x0380  */
    /* JADX WARN: Code duplicated, block: B:188:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:191:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:194:0x03d9  */
    private static final void L(androidx.compose.ui.e eVar, final vi0.a.b bVar, final p003jj0.i1 i1Var, final Function1<? super String, Unit> function1, final Function1<? super String, Unit> function2, final Function0<Unit> function0, final AttachmentConfiguration attachmentConfiguration, final boolean z, boolean z2, boolean z3, final Function2<? super n1.m, ? super Integer, Unit> function3, n1.m mVar, final int i, final int i2, final int i3) throws NoWhenBranchMatchedException {
        androidx.compose.ui.e eVar2;
        int i4;
        Function1<? super String, Unit> function4;
        final boolean isLastInGroup;
        int i5;
        n1.m mVar2;
        final boolean z4;
        final boolean z5;
        int i6;
        final boolean isOutboundEntry;
        boolean isOutboundEntry2;
        String strB;
        final String str;
        final androidx.compose.ui.platform.c3 c3Var;
        Object objN;
        n1.m.a aVar;
        f0.m mVar3;
        Object objN2;
        final n1.b2 b2Var;
        SMIStringResource sMIStringResourceL;
        String primaryText;
        EntryFocusState entryFocusState;
        androidx.compose.ui.e eVar3;
        Object objN3;
        v4<Boolean> v4Var;
        androidx.compose.ui.focus.k kVar;
        Object objN4;
        boolean z6;
        int i7;
        boolean z7;
        boolean z8;
        boolean zP;
        Object objN5;
        androidx.compose.ui.e.a aVarL;
        boolean zChanged;
        Object objN6;
        Object objN7;
        v4<Boolean> v4Var2;
        boolean zChanged2;
        Object objN8;
        n1.m mVarA = mVar.A(-1766053793);
        int i8 = i3 & 1;
        if (i8 != 0) {
            i4 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i4 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= mVarA.P(bVar) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i4 |= mVarA.P(i1Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= mVarA.P(function1) ? NewHope.SENDB_BYTES : 1024;
        }
        if ((i & 24576) == 0) {
            function4 = function2;
            i4 |= mVarA.P(function4) ? 16384 : 8192;
        } else {
            function4 = function2;
        }
        if ((i & 196608) == 0) {
            i4 |= mVarA.P(function0) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i4 |= mVarA.P(attachmentConfiguration) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i4 |= mVarA.t(z) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            if ((i3 & 256) == 0) {
                isLastInGroup = z2;
                int i9 = mVarA.t(isLastInGroup) ? 67108864 : 33554432;
                i4 |= i9;
            } else {
                isLastInGroup = z2;
            }
            i4 |= i9;
        } else {
            isLastInGroup = z2;
        }
        if ((i & 805306368) == 0) {
            i4 |= ((i3 & 512) == 0 && mVarA.t(z3)) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i5 = i2 | (mVarA.P(function3) ? 4 : 2);
        } else {
            i5 = i2;
        }
        if (mVarA.e(((i4 & 306783379) == 306783378 && (i5 & 3) == 2) ? false : true, i4 & 1)) {
            mVarA.Q();
            if ((i & 1) == 0 || mVarA.p()) {
                if (i8 != 0) {
                    eVar2 = androidx.compose.ui.e.a;
                }
                if ((i3 & 256) != 0) {
                    i6 = i4 & (-234881025);
                    isLastInGroup = bVar.getIsLastInGroup();
                } else {
                    i6 = i4;
                }
                if ((i3 & 512) != 0) {
                    isOutboundEntry = bVar.getIsOutboundEntry();
                    i6 &= -1879048193;
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(-1766053793, i6, i5, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposedMessageContainer (ComposedEntryContainer.kt:337)");
                }
                isOutboundEntry2 = bVar.getIsOutboundEntry();
                if (isOutboundEntry2) {
                    mVarA.s(-665593397);
                    strB = e3.h.b(ui0.h.x0, new Object[]{""}, mVarA, 0);
                    mVarA.q();
                } else {
                    if (!isOutboundEntry2) {
                        mVarA.s(-665594857);
                        mVarA.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVarA.s(-665590248);
                    strB = e3.h.b(ui0.h.y0, new Object[]{l2.g.d(bVar)}, mVarA, 0);
                    mVarA.q();
                }
                str = strB;
                c3Var = (androidx.compose.ui.platform.c3) mVarA.l(androidx.compose.ui.platform.g1.r());
                objN = mVarA.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = f0.l.a();
                    mVarA.G(objN);
                }
                mVar3 = (f0.m) objN;
                objN2 = mVarA.N();
                int i10 = i5;
                if (objN2 == aVar.a()) {
                    objN2 = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                    mVarA.G(objN2);
                }
                b2Var = (n1.b2) objN2;
                mVarA.s(-665580093);
                sMIStringResourceL = l2.g.l(bVar, mVarA, 0);
                mVarA.q();
                if (sMIStringResourceL != null) {
                    primaryText = sMIStringResourceL.getPrimaryText();
                } else {
                    primaryText = null;
                }
                entryFocusState = (EntryFocusState) mVarA.l(p003jj0.w2.c());
                eVar3 = eVar2;
                v4<Boolean> v4VarG = entryFocusState.g(bVar.getEntryId(), mVarA, 0);
                objN3 = mVarA.N();
                v4Var = v4VarG;
                if (objN3 == aVar.a()) {
                    objN3 = new androidx.compose.ui.focus.k();
                    mVarA.G(objN3);
                }
                kVar = (androidx.compose.ui.focus.k) objN3;
                if (l2.g.f(bVar) instanceof ChoicesFormat.DisplayableOptionsFormat) {
                    mVarA.s(-665569049);
                    mVarA.q();
                    aVarL = androidx.compose.ui.e.a;
                    isOutboundEntry = isOutboundEntry;
                    isLastInGroup = isLastInGroup;
                    i7 = i6;
                    b2Var = b2Var;
                    eVar3 = eVar3;
                    v4Var = v4Var;
                } else {
                    mVarA.s(-665566101);
                    androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                    objN4 = mVarA.N();
                    if (objN4 == aVar.a()) {
                        objN4 = new Function0() { // from class: ij0.v1
                            public final Object invoke() {
                                return p2.U(b2Var);
                            }
                        };
                        mVarA.G(objN4);
                    }
                    Function0 function5 = (Function0) objN4;
                    if ((458752 & i6) == 131072) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean zP2 = z6 | mVarA.P(bVar);
                    i7 = i6;
                    if ((i6 & 7168) == 2048) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z9 = z7 | zP2;
                    if ((i7 & 57344) == 16384) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zP = z9 | z8 | mVarA.P(c3Var);
                    objN5 = mVarA.N();
                    if (zP || objN5 == aVar.a()) {
                        final Function1<? super String, Unit> function6 = function4;
                        Function0 function7 = new Function0() { // from class: ij0.w1
                            public final Object invoke() {
                                return p2.V(function0, bVar, function1, function6, c3Var);
                            }
                        };
                        mVarA.G(function7);
                        objN5 = function7;
                    }
                    aVarL = androidx.compose.foundation.z.l(aVar2, mVar3, (androidx.compose.foundation.e1) null, false, (String) null, (g3.j) null, (String) null, function5, (Function0) null, false, (Function0) objN5, 444, (Object) null);
                    mVarA.q();
                }
                androidx.compose.ui.e eVarB = androidx.compose.foundation.q0.b(androidx.compose.ui.focus.l.a(eVar3, kVar), false, (f0.m) null, 3, (Object) null);
                zChanged = mVarA.changed(str);
                objN6 = mVarA.N();
                if (zChanged || objN6 == aVar.a()) {
                    objN6 = new Function1() { // from class: ij0.x1
                        public final Object invoke(Object obj) {
                            return p2.W(str, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN6);
                }
                eVar2 = eVar3;
                M(g3.u.f(eVarB, false, (Function1) objN6, 1, (Object) null).then(aVarL), isOutboundEntry, v1.v.e(-930072998, true, new Function2() { // from class: ij0.y1
                    public final Object invoke(Object obj, Object obj2) {
                        return p2.X(bVar, isOutboundEntry, isLastInGroup, z, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), v1.v.e(895562779, true, new Function2() { // from class: ij0.z1
                    public final Object invoke(Object obj, Object obj2) {
                        return p2.N(i1Var, bVar, isLastInGroup, attachmentConfiguration, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), function3, mVarA, ((i7 >> 24) & 112) | 3456 | ((i10 << 12) & 57344), 0);
                mVar2 = mVarA;
                boolean zR = R(b2Var);
                objN7 = mVar2.N();
                if (objN7 == aVar.a()) {
                    final n1.b2 b2Var2 = b2Var;
                    objN7 = new Function0() { // from class: ij0.a2
                        public final Object invoke() {
                            return p2.O(b2Var2);
                        }
                    };
                    mVar2.G(objN7);
                }
                c0(isOutboundEntry, zR, primaryText, (Function0) objN7, mVar2, ((i7 >> 27) & 14) | 3072);
                Boolean boolValueOf = Boolean.valueOf(T(v4Var));
                v4Var2 = v4Var;
                zChanged2 = mVar2.changed(v4Var2) | mVar2.P(entryFocusState);
                objN8 = mVar2.N();
                if (zChanged2 || objN8 == aVar.a()) {
                    objN8 = new a(kVar, entryFocusState, v4Var2, null);
                    mVar2.G(objN8);
                }
                n1.z0.g(boolValueOf, (Function2) objN8, mVar2, 0);
                if (n1.w.P()) {
                    n1.w.X();
                }
                z5 = isLastInGroup;
                z4 = isOutboundEntry;
            } else {
                mVarA.n();
                int i11 = (i3 & 256) != 0 ? i4 & (-234881025) : i4;
                if ((i3 & 512) != 0) {
                    i11 &= -1879048193;
                }
                i6 = i11;
            }
            isOutboundEntry = z3;
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(-1766053793, i6, i5, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposedMessageContainer (ComposedEntryContainer.kt:337)");
            }
            isOutboundEntry2 = bVar.getIsOutboundEntry();
            if (isOutboundEntry2) {
                mVarA.s(-665593397);
                strB = e3.h.b(ui0.h.x0, new Object[]{""}, mVarA, 0);
                mVarA.q();
            } else {
                if (!isOutboundEntry2) {
                    mVarA.s(-665594857);
                    mVarA.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVarA.s(-665590248);
                strB = e3.h.b(ui0.h.y0, new Object[]{l2.g.d(bVar)}, mVarA, 0);
                mVarA.q();
            }
            str = strB;
            c3Var = (androidx.compose.ui.platform.c3) mVarA.l(androidx.compose.ui.platform.g1.r());
            objN = mVarA.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = f0.l.a();
                mVarA.G(objN);
            }
            mVar3 = (f0.m) objN;
            objN2 = mVarA.N();
            int i12 = i5;
            if (objN2 == aVar.a()) {
                objN2 = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                mVarA.G(objN2);
            }
            b2Var = (n1.b2) objN2;
            mVarA.s(-665580093);
            sMIStringResourceL = l2.g.l(bVar, mVarA, 0);
            mVarA.q();
            if (sMIStringResourceL != null) {
                primaryText = sMIStringResourceL.getPrimaryText();
            } else {
                primaryText = null;
            }
            entryFocusState = (EntryFocusState) mVarA.l(p003jj0.w2.c());
            eVar3 = eVar2;
            v4<Boolean> v4VarG2 = entryFocusState.g(bVar.getEntryId(), mVarA, 0);
            objN3 = mVarA.N();
            v4Var = v4VarG2;
            if (objN3 == aVar.a()) {
                objN3 = new androidx.compose.ui.focus.k();
                mVarA.G(objN3);
            }
            kVar = (androidx.compose.ui.focus.k) objN3;
            if (l2.g.f(bVar) instanceof ChoicesFormat.DisplayableOptionsFormat) {
                mVarA.s(-665569049);
                mVarA.q();
                aVarL = androidx.compose.ui.e.a;
                isOutboundEntry = isOutboundEntry;
                isLastInGroup = isLastInGroup;
                i7 = i6;
                b2Var = b2Var;
                eVar3 = eVar3;
                v4Var = v4Var;
            } else {
                mVarA.s(-665566101);
                androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.a;
                objN4 = mVarA.N();
                if (objN4 == aVar.a()) {
                    objN4 = new Function0() { // from class: ij0.v1
                        public final Object invoke() {
                            return p2.U(b2Var);
                        }
                    };
                    mVarA.G(objN4);
                }
                Function0 function8 = (Function0) objN4;
                if ((458752 & i6) == 131072) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean zP3 = z6 | mVarA.P(bVar);
                i7 = i6;
                if ((i6 & 7168) == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z10 = z7 | zP3;
                if ((i7 & 57344) == 16384) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zP = z10 | z8 | mVarA.P(c3Var);
                objN5 = mVarA.N();
                if (zP) {
                    final Function1 function9 = function4;
                    Function0 function10 = new Function0() { // from class: ij0.w1
                        public final Object invoke() {
                            return p2.V(function0, bVar, function1, function9, c3Var);
                        }
                    };
                    mVarA.G(function10);
                    objN5 = function10;
                } else {
                    final Function1 function11 = function4;
                    Function0 function12 = new Function0() { // from class: ij0.w1
                        public final Object invoke() {
                            return p2.V(function0, bVar, function1, function11, c3Var);
                        }
                    };
                    mVarA.G(function12);
                    objN5 = function12;
                }
                aVarL = androidx.compose.foundation.z.l(aVar3, mVar3, (androidx.compose.foundation.e1) null, false, (String) null, (g3.j) null, (String) null, function8, (Function0) null, false, (Function0) objN5, 444, (Object) null);
                mVarA.q();
            }
            androidx.compose.ui.e eVarB2 = androidx.compose.foundation.q0.b(androidx.compose.ui.focus.l.a(eVar3, kVar), false, (f0.m) null, 3, (Object) null);
            zChanged = mVarA.changed(str);
            objN6 = mVarA.N();
            if (zChanged) {
                objN6 = new Function1() { // from class: ij0.x1
                    public final Object invoke(Object obj) {
                        return p2.W(str, (g3.g0) obj);
                    }
                };
                mVarA.G(objN6);
            } else {
                objN6 = new Function1() { // from class: ij0.x1
                    public final Object invoke(Object obj) {
                        return p2.W(str, (g3.g0) obj);
                    }
                };
                mVarA.G(objN6);
            }
            eVar2 = eVar3;
            M(g3.u.f(eVarB2, false, (Function1) objN6, 1, (Object) null).then(aVarL), isOutboundEntry, v1.v.e(-930072998, true, new Function2() { // from class: ij0.y1
                public final Object invoke(Object obj, Object obj2) {
                    return p2.X(bVar, isOutboundEntry, isLastInGroup, z, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), v1.v.e(895562779, true, new Function2() { // from class: ij0.z1
                public final Object invoke(Object obj, Object obj2) {
                    return p2.N(i1Var, bVar, isLastInGroup, attachmentConfiguration, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), function3, mVarA, ((i7 >> 24) & 112) | 3456 | ((i12 << 12) & 57344), 0);
            mVar2 = mVarA;
            boolean zR2 = R(b2Var);
            objN7 = mVar2.N();
            if (objN7 == aVar.a()) {
                final n1.b2 b2Var3 = b2Var;
                objN7 = new Function0() { // from class: ij0.a2
                    public final Object invoke() {
                        return p2.O(b2Var3);
                    }
                };
                mVar2.G(objN7);
            }
            c0(isOutboundEntry, zR2, primaryText, (Function0) objN7, mVar2, ((i7 >> 27) & 14) | 3072);
            Boolean boolValueOf2 = Boolean.valueOf(T(v4Var));
            v4Var2 = v4Var;
            zChanged2 = mVar2.changed(v4Var2) | mVar2.P(entryFocusState);
            objN8 = mVar2.N();
            if (zChanged2) {
                objN8 = new a(kVar, entryFocusState, v4Var2, null);
                mVar2.G(objN8);
            } else {
                objN8 = new a(kVar, entryFocusState, v4Var2, null);
                mVar2.G(objN8);
            }
            n1.z0.g(boolValueOf2, (Function2) objN8, mVar2, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
            z5 = isLastInGroup;
            z4 = isOutboundEntry;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            z4 = z3;
            z5 = isLastInGroup;
        }
        final androidx.compose.ui.e eVar4 = eVar2;
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: ij0.c2
                public final Object invoke(Object obj, Object obj2) {
                    return p2.P(eVar4, bVar, i1Var, function1, function2, function0, attachmentConfiguration, z, z5, z4, function3, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void M(@Nullable androidx.compose.ui.e eVar, final boolean z, @NotNull final Function2<? super n1.m, ? super Integer, Unit> function2, @NotNull final Function2<? super n1.m, ? super Integer, Unit> function3, @NotNull final Function2<? super n1.m, ? super Integer, Unit> function4, @Nullable n1.m mVar, final int i, final int i2) throws NoWhenBranchMatchedException {
        androidx.compose.ui.e eVar2;
        int i3;
        Intrinsics.checkNotNullParameter(function2, "avatar");
        Intrinsics.checkNotNullParameter(function3, "footer");
        Intrinsics.checkNotNullParameter(function4, "content");
        n1.m mVarA = mVar.A(1103671954);
        int i4 = i2 & 1;
        if (i4 != 0) {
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
            i3 |= mVarA.t(z) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= mVarA.P(function2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(function3) ? NewHope.SENDB_BYTES : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= mVarA.P(function4) ? 16384 : 8192;
        }
        if (mVarA.e((i3 & 9363) != 9362, i3 & 1)) {
            if (i4 != 0) {
                eVar2 = androidx.compose.ui.e.a;
            }
            if (n1.w.P()) {
                n1.w.Y(1103671954, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposedMessageContainer (ComposedEntryContainer.kt:469)");
            }
            androidx.compose.ui.e eVarH = androidx.compose.foundation.layout.i3.h(eVar2, 0.0f, 1, (Object) null);
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK = jVar.k();
            b2.e.a aVar = b2.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(mVarK, aVar.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarH);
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
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            androidx.compose.foundation.layout.j.f fVarR = jVar.r(zj0.a.c.a.f());
            b2.e.c cVarA = aVar.a();
            androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.a;
            x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(fVarR, cVarA, mVarA, 54);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, aVar3);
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
            z4.b(mVarA3, d0VarB, aVar2.e());
            z4.b(mVarA3, i0VarF2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar2.f());
            androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
            if (z) {
                mVarA.s(512860918);
                androidx.compose.foundation.layout.l3.a(androidx.compose.foundation.layout.i3.r(aVar3, zj0.a.b.a.c()), mVarA, 6);
                mVarA.q();
            } else {
                if (z) {
                    mVarA.s(512859447);
                    mVarA.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVarA.s(512863060);
                function2.invoke(mVarA, Integer.valueOf((i3 >> 6) & 14));
                mVarA.q();
            }
            function4.invoke(mVarA, Integer.valueOf((i3 >> 12) & 14));
            mVarA.i();
            function3.invoke(mVarA, Integer.valueOf((i3 >> 9) & 14));
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            final androidx.compose.ui.e eVar3 = eVar2;
            w3VarC.a(new Function2() { // from class: ij0.q1
                public final Object invoke(Object obj, Object obj2) {
                    return p2.Q(eVar3, z, function2, function3, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit N(p003jj0.i1 i1Var, vi0.a.b bVar, boolean z, AttachmentConfiguration attachmentConfiguration, n1.m mVar, int i) throws NoWhenBranchMatchedException {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(895562779, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposedMessageContainer.<anonymous> (ComposedEntryContainer.kt:392)");
            }
            Y(bVar, z, i1Var != null ? i1Var.l() : false, attachmentConfiguration, mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O(n1.b2 b2Var) {
        S(b2Var, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit P(androidx.compose.ui.e eVar, vi0.a.b bVar, p003jj0.i1 i1Var, Function1 function1, Function1 function2, Function0 function0, AttachmentConfiguration attachmentConfiguration, boolean z, boolean z2, boolean z3, Function2 function3, int i, int i2, int i3, n1.m mVar, int i4) throws NoWhenBranchMatchedException {
        L(eVar, bVar, i1Var, function1, function2, function0, attachmentConfiguration, z, z2, z3, function3, mVar, n1.b3.a(i | 1), n1.b3.a(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit Q(androidx.compose.ui.e eVar, boolean z, Function2 function2, Function2 function3, Function2 function4, int i, int i2, n1.m mVar, int i3) throws NoWhenBranchMatchedException {
        M(eVar, z, function2, function3, function4, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final boolean R(n1.b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    private static final void S(n1.b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean T(v4<Boolean> v4Var) {
        return ((Boolean) v4Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U(n1.b2 b2Var) {
        S(b2Var, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V(Function0 function0, vi0.a.b bVar, Function1 function1, Function1 function2, androidx.compose.ui.platform.c3 c3Var) {
        if (function0 != null) {
            function0.invoke();
        } else {
            l0(bVar, function1, function2, c3Var);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        g3.d0.l0(g0Var, g3.g.b.b());
        g3.d0.F0(g0Var, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X(vi0.a.b bVar, boolean z, boolean z2, boolean z3, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-930072998, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposedMessageContainer.<anonymous> (ComposedEntryContainer.kt:384)");
            }
            p004xi0.q1.D(l2.g.d(bVar), bVar.getSender().getRoleType(), !z && z2, 0.0f, null, 0L, 0L, z3, mVar, 0, 120);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void Y(final vi0.a.b bVar, final boolean z, final boolean z2, final AttachmentConfiguration attachmentConfiguration, n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        n1.m mVarA = mVar.A(1911045388);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(bVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.t(z) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= mVarA.t(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(attachmentConfiguration) ? NewHope.SENDB_BYTES : 1024;
        }
        if (mVarA.e((i2 & 1171) != 1170, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1911045388, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.FooterContainer (ComposedEntryContainer.kt:451)");
            }
            androidx.compose.ui.e eVarR = z ? androidx.compose.foundation.layout.p2.r(androidx.compose.ui.e.a, 0.0f, zj0.a.c.a.e(), 0.0f, 0.0f, 13, (Object) null) : androidx.compose.ui.e.a;
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarR);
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
            boolean isOutboundEntry = bVar.getIsOutboundEntry();
            if (isOutboundEntry) {
                mVarA.s(-1116332581);
                p003jj0.d1.g(bVar.getStatus(), bVar.getTimestamp(), bVar.getError(), attachmentConfiguration, l2.g.c(bVar), z, mVarA, ((i2 << 12) & 458752) | (i2 & 7168), 0);
                mVarA.q();
            } else {
                if (isOutboundEntry) {
                    mVarA.s(-1116334012);
                    mVarA.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVarA.s(-1116328132);
                p003jj0.o0.n(l2.g.d(bVar), bVar.getTimestamp(), z, z2, 0L, mVarA, (i2 << 3) & 8064, 16);
                mVarA.q();
            }
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: ij0.f2
                public final Object invoke(Object obj, Object obj2) {
                    return p2.Z(bVar, z, z2, attachmentConfiguration, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit Z(vi0.a.b bVar, boolean z, boolean z2, AttachmentConfiguration attachmentConfiguration, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        Y(bVar, z, z2, attachmentConfiguration, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void a0(final vi0.a.b bVar, final Function2<? super n1.m, ? super Integer, Unit> function2, final Function2<? super n1.m, ? super Integer, Unit> function3, n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(626965699);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(bVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function2) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= mVarA.P(function3) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(626965699, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.GroupingEntryContainer (ComposedEntryContainer.kt:316)");
            }
            androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.p2.r(androidx.compose.ui.e.a, 0.0f, 0.0f, 0.0f, bVar.getIsLastInGroup() ? zj0.a.c.a.f() : zj0.a.a.a(), 7, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarR);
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
            z4.b(mVarA2, d0VarA, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            function2.invoke(mVarA, Integer.valueOf((i2 >> 3) & 14));
            function3.invoke(mVarA, Integer.valueOf((i2 >> 6) & 14));
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: ij0.s1
                public final Object invoke(Object obj, Object obj2) {
                    return p2.b0(bVar, function2, function3, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b0(vi0.a.b bVar, Function2 function2, Function2 function3, int i, n1.m mVar, int i2) {
        a0(bVar, function2, function3, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void c0(final boolean z, final boolean z2, final String str, final Function0<Unit> function0, n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        n1.m mVarA = mVar.A(749365452);
        if ((i & 6) == 0) {
            i2 = (mVarA.t(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.t(z2) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= mVarA.changed(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(function0) ? NewHope.SENDB_BYTES : 1024;
        }
        if (mVarA.e((i2 & 1171) != 1170, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(749365452, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.MessageBubbleContextualMenu (ComposedEntryContainer.kt:413)");
            }
            if (str == null) {
                mVarA.s(-893636649);
                mVarA.q();
                mVar2 = mVarA;
            } else {
                mVarA.s(-893636648);
                Object objN = mVarA.N();
                if (objN == n1.m.a.a()) {
                    objN = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                    mVarA.G(objN);
                }
                final kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) objN;
                final androidx.compose.ui.platform.d1 d1Var = (androidx.compose.ui.platform.d1) mVarA.l(androidx.compose.ui.platform.g1.d());
                androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarH = androidx.compose.foundation.layout.i3.h(aVar, 0.0f, 1, (Object) null);
                androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
                androidx.compose.foundation.layout.j.e eVarF = z ? jVar.f() : jVar.j();
                b2.e.a aVar2 = b2.e.a;
                x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(eVarF, aVar2.l(), mVarA, 0);
                int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
                n1.i0 i0VarF = mVarA.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarH);
                z2.g.a aVar3 = z2.g.k0;
                Function0 function0A = aVar3.a();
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
                z4.b(mVarA2, d0VarB, aVar3.e());
                z4.b(mVarA2, i0VarF, aVar3.g());
                Function2 function2B = aVar3.b();
                if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                    mVarA2.G(Integer.valueOf(iHashCode));
                    mVarA2.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA2, eVarE, aVar3.f());
                androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
                x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar2.o(), false);
                int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
                n1.i0 i0VarF2 = mVarA.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, aVar);
                Function0 function0A2 = aVar3.a();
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
                z4.b(mVarA3, d0VarI, aVar3.e());
                z4.b(mVarA3, i0VarF2, aVar3.g());
                Function2 function2B2 = aVar3.b();
                if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                    mVarA3.G(Integer.valueOf(iHashCode2));
                    mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA3, eVarE2, aVar3.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                mVar2 = mVarA;
                i1.o.d(z2, function0, androidx.compose.foundation.layout.p2.n(aVar, zj0.a.a.a()), 0L, (androidx.compose.foundation.w2) null, (androidx.compose.ui.window.r) null, (androidx.compose.ui.graphics.x1) null, 0L, 0.0f, 0.0f, (androidx.compose.foundation.t) null, v1.v.e(430374745, true, new Function3() { // from class: ij0.d2
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return p2.d0(p0Var, str, d1Var, function0, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVar2, ((i2 >> 3) & 14) | KyberEngine.KyberPolyBytes | ((i2 >> 6) & 112), 48, 2040);
                mVar2.i();
                mVar2.i();
                mVar2.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: ij0.e2
                public final Object invoke(Object obj, Object obj2) {
                    return p2.f0(z, z2, str, function0, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d0(final kotlinx.coroutines.p0 p0Var, final String str, final androidx.compose.ui.platform.d1 d1Var, final Function0 function0, androidx.compose.foundation.layout.f0 f0Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$DropdownMenu");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(430374745, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.MessageBubbleContextualMenu.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ComposedEntryContainer.kt:424)");
            }
            Function2<n1.m, Integer, Unit> function2Z = j1.a.z();
            boolean zP = mVar.P(p0Var) | mVar.changed(str) | mVar.P(d1Var) | mVar.changed(function0);
            Object objN = mVar.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: ij0.g2
                    public final Object invoke() {
                        return p2.e0(p0Var, str, d1Var, function0);
                    }
                };
                mVar.G(objN);
            }
            i1.o.e(function2Z, (Function0) objN, (androidx.compose.ui.e) null, (Function2) null, (Function2) null, false, (g8) null, (androidx.compose.foundation.layout.s2) null, (f0.m) null, mVar, 6, 508);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e0(kotlinx.coroutines.p0 p0Var, String str, androidx.compose.ui.platform.d1 d1Var, Function0 function0) {
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b(str, d1Var, function0, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f0(boolean z, boolean z2, String str, Function0 function0, int i, n1.m mVar, int i2) {
        c0(z, z2, str, function0, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void g0(final vi0.a.b bVar, final p003jj0.i1 i1Var, final Function1<? super OptionItem, Unit> function1, final Function1<? super ui0.a.C0085a, Unit> function2, n1.m mVar, final int i) {
        int i2;
        Function1<? super OptionItem, Unit> function3;
        String text;
        n1.m mVarA = mVar.A(-2142593156);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(bVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(i1Var) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            function3 = function1;
            i2 |= mVarA.P(function3) ? 256 : 128;
        } else {
            function3 = function1;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2142593156, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.RenderPayloadType (ComposedEntryContainer.kt:193)");
            }
            EntryPayload.MessagePayload payload = bVar.getPayload();
            if (payload instanceof EntryPayload.StreamingTokenPayload) {
                mVarA.s(1811598731);
                if (i1Var == null) {
                    mVarA.s(1811598730);
                    mVarA.q();
                } else {
                    mVarA.s(1811598731);
                    kj0.t2.g(false, bVar.getEntryId(), i1Var.i(mVarA, 0), null, i1Var.j(), mVarA, 3078, 0);
                    mVarA.q();
                    Unit unit = Unit.INSTANCE;
                }
                mVarA.q();
            } else if (payload instanceof EntryPayload.MessagePayload) {
                mVarA.s(1811991997);
                StaticContentFormat.RichLinkFormat richLinkFormatF = l2.g.f(bVar);
                String strI = null;
                if (richLinkFormatF instanceof StaticContentFormat.RichLinkFormat) {
                    mVarA.s(-1742663556);
                    boolean isOutboundEntry = bVar.getIsOutboundEntry();
                    String entryId = bVar.getEntryId();
                    StaticContentFormat.RichLinkFormat richLinkFormat = richLinkFormatF;
                    String title = richLinkFormat.getLinkItem().getTitleItem().getTitle();
                    Uri uri = richLinkFormat.getLinkItem().getUri();
                    FileAsset.ImageAsset.RichLinkImage image = richLinkFormat.getImage();
                    kj0.a2.f(isOutboundEntry, entryId, title, uri, image != null ? image.getFile() : null, mVarA, 0, 0);
                    mVarA.q();
                    Unit unit2 = Unit.INSTANCE;
                } else if (richLinkFormatF instanceof StaticContentFormat.TextFormat) {
                    mVarA.s(1812346854);
                    boolean isOutboundEntry2 = bVar.getIsOutboundEntry();
                    String entryId2 = bVar.getEntryId();
                    if (i1Var == null) {
                        mVarA.s(1812492057);
                    } else {
                        mVarA.s(-1742647832);
                        strI = i1Var.i(mVarA, (i2 >> 3) & 14);
                    }
                    mVarA.q();
                    if (strI == null) {
                        strI = ((StaticContentFormat.TextFormat) richLinkFormatF).getText();
                    }
                    String str = strI;
                    if (i1Var == null || (text = i1Var.j()) == null) {
                        text = ((StaticContentFormat.TextFormat) richLinkFormatF).getText();
                    }
                    kj0.t2.g(isOutboundEntry2, entryId2, str, ((StaticContentFormat.TextFormat) richLinkFormatF).getCitationContent(), text, mVarA, 0, 0);
                    mVarA.q();
                    Unit unit3 = Unit.INSTANCE;
                } else if (richLinkFormatF instanceof ChoicesFormat.CarouselFormat) {
                    mVarA.s(-1742639747);
                    kj0.s.s(null, (ChoicesFormat.CarouselFormat) richLinkFormatF, payload.getReply(), function3, 0L, 0L, 0.0f, mVarA, (i2 << 3) & 7168, 113);
                    mVarA = mVarA;
                    mVarA.q();
                    Unit unit4 = Unit.INSTANCE;
                } else if (richLinkFormatF instanceof ChoicesFormat.DisplayableOptionsFormat) {
                    mVarA.s(-1742632505);
                    ChoicesFormat.DisplayableOptionsFormat displayableOptionsFormat = (ChoicesFormat.DisplayableOptionsFormat) richLinkFormatF;
                    kj0.a1.o(bVar.getEntryId(), displayableOptionsFormat.getText(), displayableOptionsFormat.getOptionItems(), payload.getReply(), function1, mVarA, (i2 << 6) & 57344);
                    mVarA.q();
                    Unit unit5 = Unit.INSTANCE;
                } else if (richLinkFormatF instanceof ChoicesFormat.QuickRepliesFormat) {
                    mVarA.s(-1742622542);
                    kj0.t2.g(false, bVar.getEntryId(), ((ChoicesFormat.QuickRepliesFormat) richLinkFormatF).getText(), null, null, mVarA, 3078, 16);
                    mVarA.q();
                    Unit unit6 = Unit.INSTANCE;
                } else if (richLinkFormatF instanceof ChoicesResponseFormat.ChoicesResponseSelectionsFormat) {
                    mVarA.s(1813613266);
                    OptionItem.SelectionsOptionItem selectionsOptionItem = (OptionItem.SelectionsOptionItem) CollectionsKt.firstOrNull(((ChoicesResponseFormat.ChoicesResponseSelectionsFormat) richLinkFormatF).getSelectedOptions());
                    String title2 = selectionsOptionItem != null ? selectionsOptionItem.getTitle() : null;
                    if (title2 == null) {
                        mVarA.s(1813613265);
                        mVarA.q();
                    } else {
                        mVarA.s(1813613266);
                        kj0.t2.g(bVar.getIsOutboundEntry(), bVar.getEntryId(), title2, null, null, mVarA, 3072, 16);
                        mVarA.q();
                        Unit unit7 = Unit.INSTANCE;
                    }
                    mVarA.q();
                } else if (richLinkFormatF instanceof FormFormat.InputsFormat) {
                    mVarA.s(-1742601361);
                    kj0.h0.d(bVar.getEntryId(), ((FormFormat.InputsFormat) richLinkFormatF).getMessage().getTitle(), !bVar.getIsOutboundEntry() && payload.getReply() == null, mVarA, 0);
                    mVarA.q();
                    Unit unit8 = Unit.INSTANCE;
                } else if ((richLinkFormatF instanceof FormResponseFormat.InputsFormResponseFormat) || (richLinkFormatF instanceof FormResponseFormat.ResultFormResponseFormat)) {
                    mVarA.s(-1742590481);
                    kj0.s0.o(bVar.getEntryId(), bVar, mVarA, (i2 << 3) & 112);
                    mVarA.q();
                    Unit unit9 = Unit.INSTANCE;
                } else if (richLinkFormatF instanceof StaticContentFormat.AttachmentsFormat) {
                    mVarA.s(-1742584705);
                    StaticContentFormat.AttachmentsFormat attachmentsFormat = (StaticContentFormat.AttachmentsFormat) richLinkFormatF;
                    kj0.c.c(bVar.getIsOutboundEntry(), bVar.getEntryId(), attachmentsFormat.getAttachments(), attachmentsFormat.getText(), mVarA, 0);
                    mVarA = mVarA;
                    mVarA.q();
                    Unit unit10 = Unit.INSTANCE;
                } else if (richLinkFormatF instanceof StaticContentFormat.ExperienceTypeFormat) {
                    mVarA.s(-1742575419);
                    kj0.t2.g(bVar.getIsOutboundEntry(), bVar.getEntryId(), ((StaticContentFormat.ExperienceTypeFormat) richLinkFormatF).getMessage(), null, null, mVarA, 0, 24);
                    mVarA.q();
                    Unit unit11 = Unit.INSTANCE;
                } else {
                    mVarA.s(-1742569303);
                    kj0.x2.d(bVar.getIsOutboundEntry(), mVarA, 0);
                    mVarA.q();
                    Unit unit12 = Unit.INSTANCE;
                }
                mVarA.q();
            } else if ((payload instanceof EntryPayload.RoutingResultPayload) || (payload instanceof EntryPayload.RoutingWorkResultPayload)) {
                mVarA.s(-1742564256);
                mVarA.q();
            } else if (payload instanceof EntryPayload.UnknownEntryPayload) {
                mVarA.s(-1742562551);
                kj0.x2.d(bVar.getIsOutboundEntry(), mVarA, 0);
                mVarA.q();
            } else {
                mVarA.s(-1742560567);
                kj0.x2.d(bVar.getIsOutboundEntry(), mVarA, 0);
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
            w3VarC.a(new Function2() { // from class: ij0.u1
                public final Object invoke(Object obj, Object obj2) {
                    return p2.h0(bVar, i1Var, function1, function2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h0(vi0.a.b bVar, p003jj0.i1 i1Var, Function1 function1, Function1 function2, int i, n1.m mVar, int i2) {
        g0(bVar, i1Var, function1, function2, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void i0(final vi0.a.b bVar, final Function1<? super OptionItem, Unit> function1, n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(-1082626891);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(bVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function1) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1082626891, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.RenderPayloadTypeSubContent (ComposedEntryContainer.kt:293)");
            }
            EntryPayload.MessagePayload payload = bVar.getPayload();
            if (payload instanceof EntryPayload.MessagePayload) {
                mVarA.s(-1628051398);
                ChoicesFormat.QuickRepliesFormat quickRepliesFormatF = l2.g.f(bVar);
                if (quickRepliesFormatF instanceof ChoicesFormat.QuickRepliesFormat) {
                    mVarA.s(-1022345501);
                    kj0.w1.h(quickRepliesFormatF.getOptionItems(), payload.getReply(), function1, mVarA, (i2 << 3) & 896);
                    mVarA.q();
                } else {
                    mVarA.s(-1022339271);
                    mVarA.q();
                }
                mVarA.q();
            } else {
                mVarA.s(-1022337031);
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
            w3VarC.a(new Function2() { // from class: ij0.r1
                public final Object invoke(Object obj, Object obj2) {
                    return p2.j0(bVar, function1, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j0(vi0.a.b bVar, Function1 function1, int i, n1.m mVar, int i2) {
        i0(bVar, function1, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void l0(vi0.a.b bVar, Function1<? super String, Unit> function1, Function1<? super String, Unit> function2, androidx.compose.ui.platform.c3 c3Var) {
        Uri uri;
        String string;
        EntryPayload.MessagePayload payload = bVar.getPayload();
        if (payload instanceof EntryPayload.MessagePayload) {
            StaticContentFormat.AttachmentsFormat attachmentsFormatF = l2.g.f(bVar);
            Object obj = null;
            if (attachmentsFormatF instanceof FormFormat.InputsFormat) {
                if (!bVar.getIsOutboundEntry() && payload.getReply() == null) {
                    obj = bVar;
                }
                if (obj != null) {
                    function2.invoke(bVar.getEntryId());
                    return;
                }
                return;
            }
            if (attachmentsFormatF instanceof StaticContentFormat.AttachmentsFormat) {
                FileAsset fileAsset = (FileAsset) CollectionsKt.firstOrNull(attachmentsFormatF.getAttachments());
                function1.invoke(fileAsset != null ? fileAsset.getId() : null);
            } else {
                if (!(attachmentsFormatF instanceof StaticContentFormat.RichLinkFormat) || (uri = ((StaticContentFormat.RichLinkFormat) attachmentsFormatF).getLinkItem().getUri()) == null || (string = uri.toString()) == null || c3Var == null) {
                    return;
                }
                c3Var.a(string);
            }
        }
    }

    private static final void z(final vi0.a.b bVar, final AttachmentConfiguration attachmentConfiguration, final boolean z, final Function1<? super String, Unit> function1, final Function1<? super String, Unit> function2, final Function0<Unit> function0, final Function1<? super OptionItem, Unit> function3, final Function1<? super ui0.a.C0085a, Unit> function4, n1.m mVar, final int i) {
        int i2;
        final Function1<? super String, Unit> function5;
        final Function1<? super String, Unit> function6;
        final Function0<Unit> function7;
        final Function1<? super OptionItem, Unit> function8;
        final Function1<? super ui0.a.C0085a, Unit> function9;
        n1.m mVar2;
        n1.m mVarA = mVar.A(-1221551216);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(bVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(attachmentConfiguration) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= mVarA.t(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            function5 = function1;
            i2 |= mVarA.P(function5) ? NewHope.SENDB_BYTES : 1024;
        } else {
            function5 = function1;
        }
        if ((i & 24576) == 0) {
            function6 = function2;
            i2 |= mVarA.P(function6) ? 16384 : 8192;
        } else {
            function6 = function2;
        }
        if ((196608 & i) == 0) {
            function7 = function0;
            i2 |= mVarA.P(function7) ? 131072 : 65536;
        } else {
            function7 = function0;
        }
        if ((1572864 & i) == 0) {
            function8 = function3;
            i2 |= mVarA.P(function8) ? 1048576 : 524288;
        } else {
            function8 = function3;
        }
        if ((12582912 & i) == 0) {
            function9 = function4;
            i2 |= mVarA.P(function9) ? 8388608 : 4194304;
        } else {
            function9 = function4;
        }
        if (mVarA.e((4793491 & i2) != 4793490, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1221551216, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.AnimatedEntryContent (ComposedEntryContainer.kt:149)");
            }
            final p003jj0.i1 i1VarD = p003jj0.k1.d(bVar, mVarA, i2 & 14);
            jj0.i1.b bVarK = i1VarD != null ? i1VarD.k() : null;
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: ij0.m2
                    public final Object invoke(Object obj) {
                        return p2.A((androidx.compose.animation.d) obj);
                    }
                };
                mVarA.G(objN);
            }
            mVar2 = mVarA;
            androidx.compose.animation.a.b(bVarK, (androidx.compose.ui.e) null, (Function1) objN, (b2.e) null, (String) null, (Function1) null, v1.v.e(-1728162806, true, new Function4() { // from class: ij0.n2
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return p2.B(bVar, i1VarD, function5, function6, function7, attachmentConfiguration, z, function8, function9, (z.b) obj, (jj0.i1.b) obj2, (n1.m) obj3, ((Integer) obj4).intValue());
                }
            }, mVarA, 54), mVar2, 1573248, 58);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: ij0.o2
                public final Object invoke(Object obj, Object obj2) {
                    return p2.D(bVar, attachmentConfiguration, z, function1, function2, function0, function3, function4, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
