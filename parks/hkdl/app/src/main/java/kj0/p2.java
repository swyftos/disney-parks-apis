package kj0;

import ak0.a1;
import ak0.a2;
import ak0.h0;
import ak0.k2;
import ak0.s;
import ak0.s0;
import ak0.t2;
import ak0.w1;
import ak0.x2;
import android.content.ClipData;
import android.net.Uri;
import androidx.compose.animation.d;
import androidx.compose.foundation.e1;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.q0;
import androidx.compose.foundation.t;
import androidx.compose.foundation.v2;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.k;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.a3;
import androidx.compose.ui.platform.c1;
import androidx.compose.ui.platform.d1;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.l;
import androidx.compose.ui.window.r;
import b3.h;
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
import com.twobigears.audio360.AudioEngine;
import d3.f0;
import d3.j;
import g1.b8;
import g1.o;
import i2.SMIStringResource;
import i2.g;
import k1.c0;
import k1.d3;
import k1.l3;
import k1.m;
import k1.n3;
import k1.o1;
import k1.q1;
import k1.q3;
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
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import mj0.e;
import p003zj0.EntryFocusState;
import p003zj0.g2;
import p003zj0.i1;
import p003zj0.k1;
import p003zj0.o0;
import s1.v;
import y.b;
import y.i;
import y.u;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a«\u0001\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042#\u0010\f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00062!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000b0\u00062\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\u00062\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b0\u00062\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\u0006H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a§\u0001\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042#\u0010\f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00062!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000b0\u00062\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00162\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b0\u00062\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\u0006H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001aI\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b0\u00062\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\u0006H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a+\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b0\u0006H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a3\u0010\"\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\u00162\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016H\u0003¢\u0006\u0004\b\"\u0010#\u001aµ\u0001\u0010(\u001a\u00020\u000b2\b\b\u0002\u0010%\u001a\u00020$2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2#\u0010\f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00062!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000b0\u00062\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00162\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010&\u001a\u00020\u00042\b\b\u0002\u0010'\u001a\u00020\u00042\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016H\u0003¢\u0006\u0004\b(\u0010)\u001a7\u0010-\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00042\b\u0010+\u001a\u0004\u0018\u00010\u00072\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016H\u0003¢\u0006\u0004\b-\u0010.\u001a/\u00100\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b0\u00101\u001aK\u00104\u001a\u00020\u000b2\b\b\u0002\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020\u00042\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00162\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00162\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016H\u0001¢\u0006\u0004\b4\u00105\u001ai\u00108\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002#\u0010\f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00062!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000b0\u00062\b\u00107\u001a\u0004\u0018\u000106H\u0002¢\u0006\u0004\b8\u00109¨\u0006;²\u0006\u000e\u0010*\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\f\u0010:\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Llj0/a$b;", "entry", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;", "attachmentConfiguration", "", "useHumanAgentAvatar", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "attachmentId", "", "navigateToAttachmentViewer", "entryId", "navigateToForm", "Lkj0/a$a;", "onRetry", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;", "onSelection", "onCancel", "E", "(Llj0/a$b;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Lkotlin/Function0;", "onRetryHandler", "z", "(Llj0/a$b;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Lzj0/i1;", "streamedEntryModel", "g0", "(Llj0/a$b;Lzj0/i1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "i0", "(Llj0/a$b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "content", "subContent", "a0", "(Llj0/a$b;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "showFooter", "isOutboundEntry", "L", "(Landroidx/compose/ui/Modifier;Llj0/a$b;Lzj0/i1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;ZZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "isExpanded", "onCopy", "onDismiss", "c0", "(ZZLjava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "wasRevised", "Y", "(Llj0/a$b;ZZLcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/AttachmentConfiguration;Landroidx/compose/runtime/Composer;I)V", "avatar", "footer", "M", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/platform/a3;", "uriHandler", "l0", "(Llj0/a$b;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/platform/a3;)V", "focused", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposedEntryContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposedEntryContainer.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/ComposedEntryContainerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 9 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 10 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 11 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 12 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 13 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,588:1\n1282#2,6:589\n1282#2,6:595\n1282#2,6:601\n1282#2,6:608\n1282#2,6:614\n1282#2,6:662\n1282#2,6:668\n1282#2,6:675\n1282#2,6:681\n1282#2,6:687\n1282#2,6:693\n1282#2,6:699\n1282#2,6:705\n1282#2,3:718\n1285#2,3:722\n1282#2,6:936\n1#3:607\n87#4:620\n84#4,9:621\n94#4:660\n87#4:849\n84#4,9:850\n94#4:931\n80#5,6:630\n87#5,3:645\n90#5,2:654\n94#5:659\n80#5,6:735\n87#5,3:750\n90#5,2:759\n80#5,6:773\n87#5,3:788\n90#5,2:797\n94#5:802\n94#5:806\n80#5,6:818\n87#5,3:833\n90#5,2:842\n94#5:847\n80#5,6:859\n87#5,3:874\n90#5,2:883\n80#5,6:897\n87#5,3:912\n90#5,2:921\n94#5:926\n94#5:930\n391#6,9:636\n400#6,3:656\n391#6,9:741\n400#6:761\n391#6,9:779\n400#6,3:799\n401#6,2:804\n391#6,9:824\n400#6,3:844\n391#6,9:865\n400#6:885\n391#6,9:903\n400#6,3:923\n401#6,2:928\n4360#7,6:648\n4360#7,6:753\n4360#7,6:791\n4360#7,6:836\n4360#7,6:877\n4360#7,6:915\n75#8:661\n75#8:674\n75#8:725\n607#9:711\n604#9,6:712\n605#10:721\n99#11:726\n97#11,8:727\n106#11:807\n99#11:886\n95#11,10:887\n106#11:927\n70#12:762\n66#12,10:763\n77#12:803\n70#12:808\n67#12,9:809\n77#12:848\n85#13:932\n117#13,2:933\n85#13:935\n*S KotlinDebug\n*F\n+ 1 ComposedEntryContainer.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/ComposedEntryContainerKt\n*L\n98#1:589,6\n105#1:595,6\n106#1:601,6\n118#1:608,6\n155#1:614,6\n345#1:662,6\n346#1:668,6\n351#1:675,6\n369#1:681,6\n361#1:687,6\n378#1:693,6\n398#1:699,6\n400#1:705,6\n416#1:718,3\n416#1:722,3\n432#1:936,6\n319#1:620\n319#1:621,9\n319#1:660\n471#1:849\n471#1:850,9\n471#1:931\n319#1:630,6\n319#1:645,3\n319#1:654,2\n319#1:659\n419#1:735,6\n419#1:750,3\n419#1:759,2\n423#1:773,6\n423#1:788,3\n423#1:797,2\n423#1:802\n419#1:806\n455#1:818,6\n455#1:833,3\n455#1:842,2\n455#1:847\n471#1:859,6\n471#1:874,3\n471#1:883,2\n474#1:897,6\n474#1:912,3\n474#1:921,2\n474#1:926\n471#1:930\n319#1:636,9\n319#1:656,3\n419#1:741,9\n419#1:761\n423#1:779,9\n423#1:799,3\n419#1:804,2\n455#1:824,9\n455#1:844,3\n471#1:865,9\n471#1:885\n474#1:903,9\n474#1:923,3\n471#1:928,2\n319#1:648,6\n419#1:753,6\n423#1:791,6\n455#1:836,6\n471#1:877,6\n474#1:915,6\n344#1:661\n349#1:674\n417#1:725\n416#1:711\n416#1:712,6\n416#1:721\n419#1:726\n419#1:727,8\n419#1:807\n474#1:886\n474#1:887,10\n474#1:927\n423#1:762\n423#1:763,10\n423#1:803\n455#1:808\n455#1:809,9\n455#1:848\n346#1:932\n346#1:933,2\n350#1:935\n*E\n"})
public final class p2 {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposedEntryContainerKt$ComposedMessageContainer$5$1", f = "ComposedEntryContainer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ k k;
        final /* synthetic */ EntryFocusState l;
        final /* synthetic */ n3<Boolean> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(k kVar, EntryFocusState entryFocusState, n3<Boolean> n3Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.k = kVar;
            this.l = entryFocusState;
            this.m = n3Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.k, this.l, this.m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (p2.T(this.m)) {
                k.g(this.k, 0, 1, (Object) null);
                this.l.j(true);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposedEntryContainerKt$MessageBubbleContextualMenu$1$1$1$1$1$1$1", f = "ComposedEntryContainer.kt", i = {}, l = {435}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ String k;
        final /* synthetic */ d1 l;
        final /* synthetic */ Function0<Unit> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, d1 d1Var, Function0<Unit> function0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.k = str;
            this.l = d1Var;
            this.m = function0;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.k, this.l, this.m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str = this.k;
                ClipData clipDataNewPlainText = ClipData.newPlainText(str, str);
                d1 d1Var = this.l;
                Intrinsics.checkNotNull(clipDataNewPlainText);
                c1 c1VarA = l.a(clipDataNewPlainText);
                this.j = 1;
                if (d1Var.b(c1VarA, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.m.invoke();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[i1.b.values().length];
            try {
                iArr[i1.b.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[i1.b.INVALID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i A(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$AnimatedContent");
        e eVar = e.a;
        return dVar.a(androidx.compose.animation.a.f(eVar.g(1000, 2000), e.n(eVar, 2000, 0, 2, null)), (u) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit B(final lj0.a.b bVar, final i1 i1Var, Function1 function1, Function1 function2, Function0 function0, AttachmentConfiguration attachmentConfiguration, boolean z, final Function1 function3, final Function1 function4, y.b bVar2, i1.b bVar3, Composer composer, int i) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(bVar2, "$this$AnimatedContent");
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1728162806, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.AnimatedEntryContent.<anonymous> (ComposedEntryContainer.kt:161)");
        }
        int i2 = bVar3 != null ? c.a[bVar3.ordinal()] : -1;
        if (i2 == 1) {
            composer.v(1387888910);
            composer.t();
        } else if (i2 != 2) {
            composer.v(1387898857);
            L(null, bVar, i1Var, function1, function2, function0, attachmentConfiguration, z, false, false, v.e(1780300377, true, new Function2() { // from class: yj0.t1
                public final Object invoke(Object obj, Object obj2) {
                    return p2.C(bVar, i1Var, function3, function4, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 0, 6, 769);
            composer.t();
        } else {
            composer.v(1387890540);
            String strA = h.a(h.o1, composer, 0);
            pk0.a.c cVar = pk0.a.c.a;
            k2.d(strA, null, null, o2.f(cVar.b(), cVar.f()), composer, 0, 6);
            composer.t();
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit C(lj0.a.b bVar, i1 i1Var, Function1 function1, Function1 function2, Composer composer, int i) throws NoWhenBranchMatchedException {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1780300377, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.AnimatedEntryContent.<anonymous>.<anonymous> (ComposedEntryContainer.kt:176)");
            }
            g0(bVar, i1Var, function1, function2, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit D(lj0.a.b bVar, AttachmentConfiguration attachmentConfiguration, boolean z, Function1 function1, Function1 function2, Function0 function0, Function1 function3, Function1 function4, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        z(bVar, attachmentConfiguration, z, function1, function2, function0, function3, function4, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void E(final lj0.a.b bVar, final AttachmentConfiguration attachmentConfiguration, final boolean z, final Function1<? super String, Unit> function1, final Function1<? super String, Unit> function2, final Function1<? super kj0.a.a, Unit> function3, final Function1<? super OptionItem, Unit> function4, final Function1<? super kj0.a.a, Unit> function5, Composer composer, final int i) {
        int i2;
        Composer composer2;
        lj0.a.b bVar2;
        boolean z2;
        lj0.a.b bVar3;
        Intrinsics.checkNotNullParameter(bVar, "entry");
        Intrinsics.checkNotNullParameter(attachmentConfiguration, "attachmentConfiguration");
        Intrinsics.checkNotNullParameter(function1, "navigateToAttachmentViewer");
        Intrinsics.checkNotNullParameter(function2, "navigateToForm");
        Intrinsics.checkNotNullParameter(function3, "onRetry");
        Intrinsics.checkNotNullParameter(function4, "onSelection");
        Intrinsics.checkNotNullParameter(function5, "onCancel");
        Composer composerD = composer.D(-1752969862);
        if ((i & 6) == 0) {
            i2 = (composerD.R(bVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(attachmentConfiguration) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.w(z) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerD.R(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerD.R(function2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerD.R(function3) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerD.R(function4) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerD.R(function5) ? 8388608 : 4194304;
        }
        if (composerD.g((4793491 & i2) != 4793490, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1752969862, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposedEntryContainer (ComposedEntryContainer.kt:96)");
            }
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            final o1 o1Var = (o1) objO;
            if (((Boolean) o1Var.getValue()).booleanValue()) {
                composerD.v(-976838836);
                int i3 = h.f;
                int i4 = h.e;
                Object objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    objO2 = new Function0() { // from class: yj0.b2
                        public final Object invoke() {
                            return p2.F(o1Var);
                        }
                    };
                    composerD.I(objO2);
                }
                Function0 function0 = (Function0) objO2;
                boolean zR = ((458752 & i2) == 131072) | composerD.R(bVar);
                Object objO3 = composerD.O();
                if (zR || objO3 == aVar.a()) {
                    objO3 = new Function0() { // from class: yj0.h2
                        public final Object invoke() {
                            return p2.G(function3, bVar, o1Var);
                        }
                    };
                    composerD.I(objO3);
                }
                z2 = true;
                bVar2 = null;
                m.i(i3, i4, function0, (Function0) objO3, h.a, h.c, null, composerD, 384, 64);
                composer2 = composerD;
            } else {
                composer2 = composerD;
                bVar2 = null;
                z2 = true;
                composer2.v(-223694296);
            }
            composer2.t();
            if (((bVar.b() && bVar.getStatus() == ConversationEntryStatus.Error && !(bVar.getError() instanceof NetworkError.ExpectationFailedError)) ? bVar : bVar2) == null) {
                composer2.v(-216572481);
                composer2.t();
                bVar3 = bVar2;
            } else {
                composer2.v(-216572480);
                Object objO4 = composer2.O();
                if (objO4 == aVar.a()) {
                    objO4 = new Function0() { // from class: yj0.i2
                        public final Object invoke() {
                            return p2.H(o1Var);
                        }
                    };
                    composer2.I(objO4);
                }
                bVar3 = (Function0) objO4;
                composer2.t();
            }
            int i5 = i2;
            final lj0.a.b bVar4 = bVar3;
            a0(bVar, v.e(804221082, z2, new Function2() { // from class: yj0.j2
                public final Object invoke(Object obj, Object obj2) {
                    return p2.I(bVar, attachmentConfiguration, z, function1, function2, bVar4, function4, function5, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer2, 54), v.e(-1351906341, z2, new Function2() { // from class: yj0.k2
                public final Object invoke(Object obj, Object obj2) {
                    return p2.J(bVar, function4, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer2, 54), composer2, (i5 & 14) | 432);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: yj0.l2
                public final Object invoke(Object obj, Object obj2) {
                    return p2.K(bVar, attachmentConfiguration, z, function1, function2, function3, function4, function5, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(o1 o1Var) {
        o1Var.setValue(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(Function1 function1, lj0.a.b bVar, o1 o1Var) {
        function1.invoke(bVar);
        o1Var.setValue(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(o1 o1Var) {
        o1Var.setValue(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit I(lj0.a.b bVar, AttachmentConfiguration attachmentConfiguration, boolean z, Function1 function1, Function1 function2, Function0 function0, Function1 function3, Function1 function4, Composer composer, int i) throws NoWhenBranchMatchedException {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(804221082, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposedEntryContainer.<anonymous> (ComposedEntryContainer.kt:122)");
            }
            z(bVar, attachmentConfiguration, z, function1, function2, function0, function3, function4, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J(lj0.a.b bVar, Function1 function1, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1351906341, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposedEntryContainer.<anonymous> (ComposedEntryContainer.kt:134)");
            }
            i0(bVar, function1, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K(lj0.a.b bVar, AttachmentConfiguration attachmentConfiguration, boolean z, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, int i, Composer composer, int i2) {
        E(bVar, attachmentConfiguration, z, function1, function2, function3, function4, function5, composer, k1.k2.a(i | 1));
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
    private static final void L(Modifier modifier, final lj0.a.b bVar, final i1 i1Var, final Function1<? super String, Unit> function1, final Function1<? super String, Unit> function2, final Function0<Unit> function0, final AttachmentConfiguration attachmentConfiguration, final boolean z, boolean z2, boolean z3, final Function2<? super Composer, ? super Integer, Unit> function3, Composer composer, final int i, final int i2, final int i3) throws NoWhenBranchMatchedException {
        Modifier modifier2;
        int i4;
        Function1<? super String, Unit> function4;
        final boolean zA;
        int i5;
        Composer composer2;
        final boolean z4;
        final boolean z5;
        int i6;
        final boolean zB;
        boolean zB2;
        String strB;
        final String str;
        final a3 a3Var;
        Object objO;
        Composer.a aVar;
        e0.m mVar;
        Object objO2;
        final o1 o1Var;
        SMIStringResource sMIStringResourceL;
        String primaryText;
        EntryFocusState entryFocusState;
        Modifier modifier3;
        Object objO3;
        n3<Boolean> n3Var;
        k kVar;
        Object objO4;
        boolean z6;
        int i7;
        boolean z7;
        boolean z8;
        boolean zR;
        Object objO5;
        Modifier.a aVarL;
        boolean zChanged;
        Object objO6;
        Object objO7;
        n3<Boolean> n3Var2;
        boolean zChanged2;
        Object objO8;
        Composer composerD = composer.D(-1766053793);
        int i8 = i3 & 1;
        if (i8 != 0) {
            i4 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i4 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= composerD.R(bVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= composerD.R(i1Var) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= composerD.R(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            function4 = function2;
            i4 |= composerD.R(function4) ? 16384 : 8192;
        } else {
            function4 = function2;
        }
        if ((i & 196608) == 0) {
            i4 |= composerD.R(function0) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i4 |= composerD.R(attachmentConfiguration) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i4 |= composerD.w(z) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            if ((i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) == 0) {
                zA = z2;
                int i9 = composerD.w(zA) ? 67108864 : 33554432;
                i4 |= i9;
            } else {
                zA = z2;
            }
            i4 |= i9;
        } else {
            zA = z2;
        }
        if ((i & 805306368) == 0) {
            i4 |= ((i3 & 512) == 0 && composerD.w(z3)) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i5 = i2 | (composerD.R(function3) ? 4 : 2);
        } else {
            i5 = i2;
        }
        if (composerD.g(((i4 & 306783379) == 306783378 && (i5 & 3) == 2) ? false : true, i4 & 1)) {
            composerD.S();
            if ((i & 1) == 0 || composerD.s()) {
                if (i8 != 0) {
                    modifier2 = Modifier.a;
                }
                if ((i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0) {
                    i6 = i4 & (-234881025);
                    zA = bVar.a();
                } else {
                    i6 = i4;
                }
                if ((i3 & 512) != 0) {
                    zB = bVar.b();
                    i6 &= -1879048193;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1766053793, i6, i5, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposedMessageContainer (ComposedEntryContainer.kt:337)");
                }
                zB2 = bVar.b();
                if (zB2) {
                    composerD.v(-665593397);
                    strB = h.b(h.x0, new Object[]{""}, composerD, 0);
                    composerD.t();
                } else {
                    if (!zB2) {
                        composerD.v(-665594857);
                        composerD.t();
                        throw new NoWhenBranchMatchedException();
                    }
                    composerD.v(-665590248);
                    strB = h.b(h.y0, new Object[]{g.d(bVar)}, composerD, 0);
                    composerD.t();
                }
                str = strB;
                a3Var = (a3) composerD.p(g1.r());
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = e0.l.a();
                    composerD.I(objO);
                }
                mVar = (e0.m) objO;
                objO2 = composerD.O();
                int i10 = i5;
                if (objO2 == aVar.a()) {
                    objO2 = d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                    composerD.I(objO2);
                }
                o1Var = (o1) objO2;
                composerD.v(-665580093);
                sMIStringResourceL = g.l(bVar, composerD, 0);
                composerD.t();
                if (sMIStringResourceL != null) {
                    primaryText = sMIStringResourceL.getPrimaryText();
                } else {
                    primaryText = null;
                }
                entryFocusState = (EntryFocusState) composerD.p(g2.c());
                modifier3 = modifier2;
                n3<Boolean> n3VarG = entryFocusState.g(bVar.getEntryId(), composerD, 0);
                objO3 = composerD.O();
                n3Var = n3VarG;
                if (objO3 == aVar.a()) {
                    objO3 = new k();
                    composerD.I(objO3);
                }
                kVar = (k) objO3;
                if (g.f(bVar) instanceof ChoicesFormat.DisplayableOptionsFormat) {
                    composerD.v(-665569049);
                    composerD.t();
                    aVarL = Modifier.a;
                    zB = zB;
                    zA = zA;
                    i7 = i6;
                    o1Var = o1Var;
                    modifier3 = modifier3;
                    n3Var = n3Var;
                } else {
                    composerD.v(-665566101);
                    Modifier.a aVar2 = Modifier.a;
                    objO4 = composerD.O();
                    if (objO4 == aVar.a()) {
                        objO4 = new Function0() { // from class: yj0.v1
                            public final Object invoke() {
                                return p2.U(o1Var);
                            }
                        };
                        composerD.I(objO4);
                    }
                    Function0 function5 = (Function0) objO4;
                    if ((458752 & i6) == 131072) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean zR2 = z6 | composerD.R(bVar);
                    i7 = i6;
                    if ((i6 & 7168) == 2048) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z9 = z7 | zR2;
                    if ((i7 & 57344) == 16384) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zR = z9 | z8 | composerD.R(a3Var);
                    objO5 = composerD.O();
                    if (zR || objO5 == aVar.a()) {
                        final Function1<? super String, Unit> function6 = function4;
                        Function0 function7 = new Function0() { // from class: yj0.w1
                            public final Object invoke() {
                                return p2.V(function0, bVar, function1, function6, a3Var);
                            }
                        };
                        composerD.I(function7);
                        objO5 = function7;
                    }
                    aVarL = z.l(aVar2, mVar, (e1) null, false, (String) null, (j) null, (String) null, function5, (Function0) null, false, (Function0) objO5, 444, (Object) null);
                    composerD.t();
                }
                Modifier modifierB = q0.b(androidx.compose.ui.focus.l.a(modifier3, kVar), false, (e0.m) null, 3, (Object) null);
                zChanged = composerD.changed(str);
                objO6 = composerD.O();
                if (zChanged || objO6 == aVar.a()) {
                    objO6 = new Function1() { // from class: yj0.x1
                        public final Object invoke(Object obj) {
                            return p2.W(str, (f0) obj);
                        }
                    };
                    composerD.I(objO6);
                }
                modifier2 = modifier3;
                M(d3.u.f(modifierB, false, (Function1) objO6, 1, (Object) null).then(aVarL), zB, v.e(-930072998, true, new Function2() { // from class: yj0.y1
                    public final Object invoke(Object obj, Object obj2) {
                        return p2.X(bVar, zB, zA, z, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54), v.e(895562779, true, new Function2() { // from class: yj0.z1
                    public final Object invoke(Object obj, Object obj2) {
                        return p2.N(i1Var, bVar, zA, attachmentConfiguration, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54), function3, composerD, ((i7 >> 24) & 112) | 3456 | ((i10 << 12) & 57344), 0);
                composer2 = composerD;
                boolean zR3 = R(o1Var);
                objO7 = composer2.O();
                if (objO7 == aVar.a()) {
                    final o1 o1Var2 = o1Var;
                    objO7 = new Function0() { // from class: yj0.a2
                        public final Object invoke() {
                            return p2.O(o1Var2);
                        }
                    };
                    composer2.I(objO7);
                }
                c0(zB, zR3, primaryText, (Function0) objO7, composer2, ((i7 >> 27) & 14) | 3072);
                Boolean boolValueOf = Boolean.valueOf(T(n3Var));
                n3Var2 = n3Var;
                zChanged2 = composer2.changed(n3Var2) | composer2.R(entryFocusState);
                objO8 = composer2.O();
                if (zChanged2 || objO8 == aVar.a()) {
                    objO8 = new a(kVar, entryFocusState, n3Var2, null);
                    composer2.I(objO8);
                }
                k1.q0.g(boolValueOf, (Function2) objO8, composer2, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z5 = zA;
                z4 = zB;
            } else {
                composerD.r();
                int i11 = (i3 & AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE) != 0 ? i4 & (-234881025) : i4;
                if ((i3 & 512) != 0) {
                    i11 &= -1879048193;
                }
                i6 = i11;
            }
            zB = z3;
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1766053793, i6, i5, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposedMessageContainer (ComposedEntryContainer.kt:337)");
            }
            zB2 = bVar.b();
            if (zB2) {
                composerD.v(-665593397);
                strB = h.b(h.x0, new Object[]{""}, composerD, 0);
                composerD.t();
            } else {
                if (!zB2) {
                    composerD.v(-665594857);
                    composerD.t();
                    throw new NoWhenBranchMatchedException();
                }
                composerD.v(-665590248);
                strB = h.b(h.y0, new Object[]{g.d(bVar)}, composerD, 0);
                composerD.t();
            }
            str = strB;
            a3Var = (a3) composerD.p(g1.r());
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = e0.l.a();
                composerD.I(objO);
            }
            mVar = (e0.m) objO;
            objO2 = composerD.O();
            int i12 = i5;
            if (objO2 == aVar.a()) {
                objO2 = d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                composerD.I(objO2);
            }
            o1Var = (o1) objO2;
            composerD.v(-665580093);
            sMIStringResourceL = g.l(bVar, composerD, 0);
            composerD.t();
            if (sMIStringResourceL != null) {
                primaryText = sMIStringResourceL.getPrimaryText();
            } else {
                primaryText = null;
            }
            entryFocusState = (EntryFocusState) composerD.p(g2.c());
            modifier3 = modifier2;
            n3<Boolean> n3VarG2 = entryFocusState.g(bVar.getEntryId(), composerD, 0);
            objO3 = composerD.O();
            n3Var = n3VarG2;
            if (objO3 == aVar.a()) {
                objO3 = new k();
                composerD.I(objO3);
            }
            kVar = (k) objO3;
            if (g.f(bVar) instanceof ChoicesFormat.DisplayableOptionsFormat) {
                composerD.v(-665569049);
                composerD.t();
                aVarL = Modifier.a;
                zB = zB;
                zA = zA;
                i7 = i6;
                o1Var = o1Var;
                modifier3 = modifier3;
                n3Var = n3Var;
            } else {
                composerD.v(-665566101);
                Modifier.a aVar3 = Modifier.a;
                objO4 = composerD.O();
                if (objO4 == aVar.a()) {
                    objO4 = new Function0() { // from class: yj0.v1
                        public final Object invoke() {
                            return p2.U(o1Var);
                        }
                    };
                    composerD.I(objO4);
                }
                Function0 function8 = (Function0) objO4;
                if ((458752 & i6) == 131072) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean zR4 = z6 | composerD.R(bVar);
                i7 = i6;
                if ((i6 & 7168) == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z10 = z7 | zR4;
                if ((i7 & 57344) == 16384) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zR = z10 | z8 | composerD.R(a3Var);
                objO5 = composerD.O();
                if (zR) {
                    final Function1 function9 = function4;
                    Function0 function10 = new Function0() { // from class: yj0.w1
                        public final Object invoke() {
                            return p2.V(function0, bVar, function1, function9, a3Var);
                        }
                    };
                    composerD.I(function10);
                    objO5 = function10;
                } else {
                    final Function1 function11 = function4;
                    Function0 function12 = new Function0() { // from class: yj0.w1
                        public final Object invoke() {
                            return p2.V(function0, bVar, function1, function11, a3Var);
                        }
                    };
                    composerD.I(function12);
                    objO5 = function12;
                }
                aVarL = z.l(aVar3, mVar, (e1) null, false, (String) null, (j) null, (String) null, function8, (Function0) null, false, (Function0) objO5, 444, (Object) null);
                composerD.t();
            }
            Modifier modifierB2 = q0.b(androidx.compose.ui.focus.l.a(modifier3, kVar), false, (e0.m) null, 3, (Object) null);
            zChanged = composerD.changed(str);
            objO6 = composerD.O();
            if (zChanged) {
                objO6 = new Function1() { // from class: yj0.x1
                    public final Object invoke(Object obj) {
                        return p2.W(str, (f0) obj);
                    }
                };
                composerD.I(objO6);
            } else {
                objO6 = new Function1() { // from class: yj0.x1
                    public final Object invoke(Object obj) {
                        return p2.W(str, (f0) obj);
                    }
                };
                composerD.I(objO6);
            }
            modifier2 = modifier3;
            M(d3.u.f(modifierB2, false, (Function1) objO6, 1, (Object) null).then(aVarL), zB, v.e(-930072998, true, new Function2() { // from class: yj0.y1
                public final Object invoke(Object obj, Object obj2) {
                    return p2.X(bVar, zB, zA, z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), v.e(895562779, true, new Function2() { // from class: yj0.z1
                public final Object invoke(Object obj, Object obj2) {
                    return p2.N(i1Var, bVar, zA, attachmentConfiguration, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), function3, composerD, ((i7 >> 24) & 112) | 3456 | ((i12 << 12) & 57344), 0);
            composer2 = composerD;
            boolean zR5 = R(o1Var);
            objO7 = composer2.O();
            if (objO7 == aVar.a()) {
                final o1 o1Var3 = o1Var;
                objO7 = new Function0() { // from class: yj0.a2
                    public final Object invoke() {
                        return p2.O(o1Var3);
                    }
                };
                composer2.I(objO7);
            }
            c0(zB, zR5, primaryText, (Function0) objO7, composer2, ((i7 >> 27) & 14) | 3072);
            Boolean boolValueOf2 = Boolean.valueOf(T(n3Var));
            n3Var2 = n3Var;
            zChanged2 = composer2.changed(n3Var2) | composer2.R(entryFocusState);
            objO8 = composer2.O();
            if (zChanged2) {
                objO8 = new a(kVar, entryFocusState, n3Var2, null);
                composer2.I(objO8);
            } else {
                objO8 = new a(kVar, entryFocusState, n3Var2, null);
                composer2.I(objO8);
            }
            k1.q0.g(boolValueOf2, (Function2) objO8, composer2, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            z5 = zA;
            z4 = zB;
        } else {
            composer2 = composerD;
            composer2.r();
            z4 = z3;
            z5 = zA;
        }
        final Modifier modifier4 = modifier2;
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: yj0.c2
                public final Object invoke(Object obj, Object obj2) {
                    return p2.P(modifier4, bVar, i1Var, function1, function2, function0, attachmentConfiguration, z, z5, z4, function3, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void M(Modifier modifier, final boolean z, final Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> function3, final Function2<? super Composer, ? super Integer, Unit> function4, Composer composer, final int i, final int i2) throws NoWhenBranchMatchedException {
        Modifier modifier2;
        int i3;
        Intrinsics.checkNotNullParameter(function2, "avatar");
        Intrinsics.checkNotNullParameter(function3, "footer");
        Intrinsics.checkNotNullParameter(function4, "content");
        Composer composerD = composer.D(1103671954);
        int i4 = i2 & 1;
        if (i4 != 0) {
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
            i3 |= composerD.w(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(function2) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.R(function3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerD.R(function4) ? 16384 : 8192;
        }
        if (composerD.g((i3 & 9363) != 9362, i3 & 1)) {
            if (i4 != 0) {
                modifier2 = Modifier.a;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1103671954, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposedMessageContainer (ComposedEntryContainer.kt:469)");
            }
            Modifier modifierH = g3.h(modifier2, 0.0f, 1, (Object) null);
            androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
            androidx.compose.foundation.layout.i.m mVarK = iVar.k();
            y1.e.a aVar = y1.e.a;
            u2.d0 d0VarA = b0.a(mVarK, aVar.k(), composerD, 0);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierH);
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
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            androidx.compose.foundation.layout.i.f fVarR = iVar.r(pk0.a.c.a.f());
            y1.e.c cVarA = aVar.a();
            Modifier.a aVar3 = Modifier.a;
            u2.d0 d0VarB = b3.b(fVarR, cVarA, composerD, 54);
            int iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, aVar3);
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
            q3.b(composerA2, d0VarB, aVar2.e());
            q3.b(composerA2, c0VarI2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar2.f());
            f3 f3Var = f3.a;
            if (z) {
                composerD.v(512860918);
                j3.a(g3.r(aVar3, pk0.a.b.a.c()), composerD, 6);
                composerD.t();
            } else {
                if (z) {
                    composerD.v(512859447);
                    composerD.t();
                    throw new NoWhenBranchMatchedException();
                }
                composerD.v(512863060);
                function2.invoke(composerD, Integer.valueOf((i3 >> 6) & 14));
                composerD.t();
            }
            function4.invoke(composerD, Integer.valueOf((i3 >> 12) & 14));
            composerD.l();
            function3.invoke(composerD, Integer.valueOf((i3 >> 9) & 14));
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            final Modifier modifier3 = modifier2;
            d3VarF.a(new Function2() { // from class: yj0.q1
                public final Object invoke(Object obj, Object obj2) {
                    return p2.Q(modifier3, z, function2, function3, function4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit N(i1 i1Var, lj0.a.b bVar, boolean z, AttachmentConfiguration attachmentConfiguration, Composer composer, int i) throws NoWhenBranchMatchedException {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(895562779, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposedMessageContainer.<anonymous> (ComposedEntryContainer.kt:392)");
            }
            Y(bVar, z, i1Var != null ? i1Var.l() : false, attachmentConfiguration, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O(o1 o1Var) {
        S(o1Var, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit P(Modifier modifier, lj0.a.b bVar, i1 i1Var, Function1 function1, Function1 function2, Function0 function0, AttachmentConfiguration attachmentConfiguration, boolean z, boolean z2, boolean z3, Function2 function3, int i, int i2, int i3, Composer composer, int i4) throws NoWhenBranchMatchedException {
        L(modifier, bVar, i1Var, function1, function2, function0, attachmentConfiguration, z, z2, z3, function3, composer, k1.k2.a(i | 1), k1.k2.a(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit Q(Modifier modifier, boolean z, Function2 function2, Function2 function3, Function2 function4, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        M(modifier, z, function2, function3, function4, composer, k1.k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final boolean R(o1<Boolean> o1Var) {
        return ((Boolean) o1Var.getValue()).booleanValue();
    }

    private static final void S(o1<Boolean> o1Var, boolean z) {
        o1Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean T(n3<Boolean> n3Var) {
        return ((Boolean) n3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U(o1 o1Var) {
        S(o1Var, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V(Function0 function0, lj0.a.b bVar, Function1 function1, Function1 function2, a3 a3Var) {
        if (function0 != null) {
            function0.invoke();
        } else {
            l0(bVar, function1, function2, a3Var);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W(String str, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, str);
        d3.d0.j0(f0Var, d3.g.b.b());
        d3.d0.B0(f0Var, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X(lj0.a.b bVar, boolean z, boolean z2, boolean z3, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-930072998, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.ComposedMessageContainer.<anonymous> (ComposedEntryContainer.kt:384)");
            }
            q1.D(g.d(bVar), bVar.getSender().getRoleType(), !z && z2, 0.0f, null, 0L, 0L, z3, composer, 0, 120);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void Y(final lj0.a.b bVar, final boolean z, final boolean z2, final AttachmentConfiguration attachmentConfiguration, Composer composer, final int i) throws NoWhenBranchMatchedException {
        int i2;
        Composer composerD = composer.D(1911045388);
        if ((i & 6) == 0) {
            i2 = (composerD.R(bVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.w(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.w(z2) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerD.R(attachmentConfiguration) ? 2048 : 1024;
        }
        if (composerD.g((i2 & 1171) != 1170, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1911045388, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.FooterContainer (ComposedEntryContainer.kt:451)");
            }
            Modifier modifierR = z ? o2.r(Modifier.a, 0.0f, pk0.a.c.a.e(), 0.0f, 0.0f, 13, (Object) null) : Modifier.a;
            u2.d0 d0VarI = p.i(y1.e.a.o(), false);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierR);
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
            boolean zB = bVar.b();
            if (zB) {
                composerD.v(-1116332581);
                p003zj0.d1.g(bVar.getStatus(), bVar.getTimestamp(), bVar.getError(), attachmentConfiguration, g.c(bVar), z, composerD, ((i2 << 12) & 458752) | (i2 & 7168), 0);
                composerD.t();
            } else {
                if (zB) {
                    composerD.v(-1116334012);
                    composerD.t();
                    throw new NoWhenBranchMatchedException();
                }
                composerD.v(-1116328132);
                o0.n(g.d(bVar), bVar.getTimestamp(), z, z2, 0L, composerD, (i2 << 3) & 8064, 16);
                composerD.t();
            }
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: yj0.f2
                public final Object invoke(Object obj, Object obj2) {
                    return p2.Z(bVar, z, z2, attachmentConfiguration, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit Z(lj0.a.b bVar, boolean z, boolean z2, AttachmentConfiguration attachmentConfiguration, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        Y(bVar, z, z2, attachmentConfiguration, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void a0(final lj0.a.b bVar, final Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> function3, Composer composer, final int i) {
        int i2;
        Composer composerD = composer.D(626965699);
        if ((i & 6) == 0) {
            i2 = (composerD.R(bVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(function3) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if (composerD.g((i2 & 147) != 146, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(626965699, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.GroupingEntryContainer (ComposedEntryContainer.kt:316)");
            }
            Modifier modifierR = o2.r(Modifier.a, 0.0f, 0.0f, 0.0f, bVar.a() ? pk0.a.c.a.f() : pk0.a.a.a(), 7, (Object) null);
            u2.d0 d0VarA = b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierR);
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
            q3.b(composerA, d0VarA, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            function2.invoke(composerD, Integer.valueOf((i2 >> 3) & 14));
            function3.invoke(composerD, Integer.valueOf((i2 >> 6) & 14));
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: yj0.s1
                public final Object invoke(Object obj, Object obj2) {
                    return p2.b0(bVar, function2, function3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b0(lj0.a.b bVar, Function2 function2, Function2 function3, int i, Composer composer, int i2) {
        a0(bVar, function2, function3, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void c0(final boolean z, final boolean z2, final String str, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerD = composer.D(749365452);
        if ((i & 6) == 0) {
            i2 = (composerD.w(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.w(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.changed(str) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerD.R(function0) ? 2048 : 1024;
        }
        if (composerD.g((i2 & 1171) != 1170, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(749365452, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.MessageBubbleContextualMenu (ComposedEntryContainer.kt:413)");
            }
            if (str == null) {
                composerD.v(-893636649);
                composerD.t();
                composer2 = composerD;
            } else {
                composerD.v(-893636648);
                Object objO = composerD.O();
                if (objO == Composer.a.a()) {
                    objO = k1.q0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO);
                }
                final p0 p0Var = (p0) objO;
                final d1 d1Var = (d1) composerD.p(g1.d());
                Modifier.a aVar = Modifier.a;
                Modifier modifierH = g3.h(aVar, 0.0f, 1, (Object) null);
                androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
                androidx.compose.foundation.layout.i.e eVarF = z ? iVar.f() : iVar.j();
                y1.e.a aVar2 = y1.e.a;
                u2.d0 d0VarB = b3.b(eVarF, aVar2.l(), composerD, 0);
                int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierH);
                w2.g.a aVar3 = w2.g.y0;
                Function0 function0A = aVar3.a();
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
                q3.b(composerA, d0VarB, aVar3.e());
                q3.b(composerA, c0VarI, aVar3.g());
                Function2 function2B = aVar3.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar3.f());
                f3 f3Var = f3.a;
                u2.d0 d0VarI = p.i(aVar2.o(), false);
                int iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, aVar);
                Function0 function0A2 = aVar3.a();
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
                q3.b(composerA2, d0VarI, aVar3.e());
                q3.b(composerA2, c0VarI2, aVar3.g());
                Function2 function2B2 = aVar3.b();
                if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE2, aVar3.f());
                androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
                composer2 = composerD;
                o.d(z2, function0, o2.n(aVar, pk0.a.a.a()), 0L, (v2) null, (r) null, (x1) null, 0L, 0.0f, 0.0f, (t) null, v.e(430374745, true, new Function3() { // from class: yj0.d2
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return p2.d0(p0Var, str, d1Var, function0, (e0) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composer2, ((i2 >> 3) & 14) | 384 | ((i2 >> 6) & 112), 48, 2040);
                composer2.l();
                composer2.l();
                composer2.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: yj0.e2
                public final Object invoke(Object obj, Object obj2) {
                    return p2.f0(z, z2, str, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d0(final p0 p0Var, final String str, final d1 d1Var, final Function0 function0, e0 e0Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(e0Var, "$this$DropdownMenu");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(430374745, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.MessageBubbleContextualMenu.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ComposedEntryContainer.kt:424)");
            }
            Function2<Composer, Integer, Unit> function2Z = j1.a.z();
            boolean zR = composer.R(p0Var) | composer.changed(str) | composer.R(d1Var) | composer.changed(function0);
            Object objO = composer.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function0() { // from class: yj0.g2
                    public final Object invoke() {
                        return p2.e0(p0Var, str, d1Var, function0);
                    }
                };
                composer.I(objO);
            }
            o.e(function2Z, (Function0) objO, (Modifier) null, (Function2) null, (Function2) null, false, (b8) null, (r2) null, (e0.m) null, composer, 6, 508);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e0(p0 p0Var, String str, d1 d1Var, Function0 function0) {
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new b(str, d1Var, function0, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f0(boolean z, boolean z2, String str, Function0 function0, int i, Composer composer, int i2) {
        c0(z, z2, str, function0, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void g0(final lj0.a.b bVar, final i1 i1Var, final Function1<? super OptionItem, Unit> function1, final Function1<? super kj0.a.a, Unit> function2, Composer composer, final int i) throws NoWhenBranchMatchedException {
        int i2;
        Function1<? super OptionItem, Unit> function3;
        String text;
        Composer composerD = composer.D(-2142593156);
        if ((i & 6) == 0) {
            i2 = (composerD.R(bVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(i1Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            function3 = function1;
            i2 |= composerD.R(function3) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        } else {
            function3 = function1;
        }
        if (composerD.g((i2 & 147) != 146, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-2142593156, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.RenderPayloadType (ComposedEntryContainer.kt:193)");
            }
            EntryPayload.MessagePayload payload = bVar.getPayload();
            if (payload instanceof EntryPayload.StreamingTokenPayload) {
                composerD.v(1811598731);
                if (i1Var == null) {
                    composerD.v(1811598730);
                    composerD.t();
                } else {
                    composerD.v(1811598731);
                    t2.g(false, bVar.getEntryId(), i1Var.i(composerD, 0), null, i1Var.j(), composerD, 3078, 0);
                    composerD.t();
                    Unit unit = Unit.INSTANCE;
                }
                composerD.t();
            } else if (payload instanceof EntryPayload.MessagePayload) {
                composerD.v(1811991997);
                StaticContentFormat.RichLinkFormat richLinkFormatF = g.f(bVar);
                String strI = null;
                if (richLinkFormatF instanceof StaticContentFormat.RichLinkFormat) {
                    composerD.v(-1742663556);
                    boolean zB = bVar.b();
                    String entryId = bVar.getEntryId();
                    StaticContentFormat.RichLinkFormat richLinkFormat = richLinkFormatF;
                    String title = richLinkFormat.getLinkItem().getTitleItem().getTitle();
                    Uri uri = richLinkFormat.getLinkItem().getUri();
                    FileAsset.ImageAsset.RichLinkImage image = richLinkFormat.getImage();
                    a2.f(zB, entryId, title, uri, image != null ? image.getFile() : null, composerD, 0, 0);
                    composerD.t();
                    Unit unit2 = Unit.INSTANCE;
                } else if (richLinkFormatF instanceof StaticContentFormat.TextFormat) {
                    composerD.v(1812346854);
                    boolean zB2 = bVar.b();
                    String entryId2 = bVar.getEntryId();
                    if (i1Var == null) {
                        composerD.v(1812492057);
                    } else {
                        composerD.v(-1742647832);
                        strI = i1Var.i(composerD, (i2 >> 3) & 14);
                    }
                    composerD.t();
                    if (strI == null) {
                        strI = ((StaticContentFormat.TextFormat) richLinkFormatF).getText();
                    }
                    String str = strI;
                    if (i1Var == null || (text = i1Var.j()) == null) {
                        text = ((StaticContentFormat.TextFormat) richLinkFormatF).getText();
                    }
                    t2.g(zB2, entryId2, str, ((StaticContentFormat.TextFormat) richLinkFormatF).getCitationContent(), text, composerD, 0, 0);
                    composerD.t();
                    Unit unit3 = Unit.INSTANCE;
                } else if (richLinkFormatF instanceof ChoicesFormat.CarouselFormat) {
                    composerD.v(-1742639747);
                    s.s(null, (ChoicesFormat.CarouselFormat) richLinkFormatF, payload.getReply(), function3, 0L, 0L, 0.0f, composerD, (i2 << 3) & 7168, 113);
                    composerD = composerD;
                    composerD.t();
                    Unit unit4 = Unit.INSTANCE;
                } else if (richLinkFormatF instanceof ChoicesFormat.DisplayableOptionsFormat) {
                    composerD.v(-1742632505);
                    ChoicesFormat.DisplayableOptionsFormat displayableOptionsFormat = (ChoicesFormat.DisplayableOptionsFormat) richLinkFormatF;
                    a1.o(bVar.getEntryId(), displayableOptionsFormat.getText(), displayableOptionsFormat.getOptionItems(), payload.getReply(), function1, composerD, (i2 << 6) & 57344);
                    composerD.t();
                    Unit unit5 = Unit.INSTANCE;
                } else if (richLinkFormatF instanceof ChoicesFormat.QuickRepliesFormat) {
                    composerD.v(-1742622542);
                    t2.g(false, bVar.getEntryId(), ((ChoicesFormat.QuickRepliesFormat) richLinkFormatF).getText(), null, null, composerD, 3078, 16);
                    composerD.t();
                    Unit unit6 = Unit.INSTANCE;
                } else if (richLinkFormatF instanceof ChoicesResponseFormat.ChoicesResponseSelectionsFormat) {
                    composerD.v(1813613266);
                    OptionItem.SelectionsOptionItem selectionsOptionItem = (OptionItem.SelectionsOptionItem) CollectionsKt.firstOrNull(((ChoicesResponseFormat.ChoicesResponseSelectionsFormat) richLinkFormatF).getSelectedOptions());
                    String title2 = selectionsOptionItem != null ? selectionsOptionItem.getTitle() : null;
                    if (title2 == null) {
                        composerD.v(1813613265);
                        composerD.t();
                    } else {
                        composerD.v(1813613266);
                        t2.g(bVar.b(), bVar.getEntryId(), title2, null, null, composerD, 3072, 16);
                        composerD.t();
                        Unit unit7 = Unit.INSTANCE;
                    }
                    composerD.t();
                } else if (richLinkFormatF instanceof FormFormat.InputsFormat) {
                    composerD.v(-1742601361);
                    h0.d(bVar.getEntryId(), ((FormFormat.InputsFormat) richLinkFormatF).getMessage().getTitle(), !bVar.b() && payload.getReply() == null, composerD, 0);
                    composerD.t();
                    Unit unit8 = Unit.INSTANCE;
                } else if ((richLinkFormatF instanceof FormResponseFormat.InputsFormResponseFormat) || (richLinkFormatF instanceof FormResponseFormat.ResultFormResponseFormat)) {
                    composerD.v(-1742590481);
                    s0.o(bVar.getEntryId(), bVar, composerD, (i2 << 3) & 112);
                    composerD.t();
                    Unit unit9 = Unit.INSTANCE;
                } else if (richLinkFormatF instanceof StaticContentFormat.AttachmentsFormat) {
                    composerD.v(-1742584705);
                    StaticContentFormat.AttachmentsFormat attachmentsFormat = (StaticContentFormat.AttachmentsFormat) richLinkFormatF;
                    ak0.c.c(bVar.b(), bVar.getEntryId(), attachmentsFormat.getAttachments(), attachmentsFormat.getText(), composerD, 0);
                    composerD = composerD;
                    composerD.t();
                    Unit unit10 = Unit.INSTANCE;
                } else if (richLinkFormatF instanceof StaticContentFormat.ExperienceTypeFormat) {
                    composerD.v(-1742575419);
                    t2.g(bVar.b(), bVar.getEntryId(), ((StaticContentFormat.ExperienceTypeFormat) richLinkFormatF).getMessage(), null, null, composerD, 0, 24);
                    composerD.t();
                    Unit unit11 = Unit.INSTANCE;
                } else {
                    composerD.v(-1742569303);
                    x2.d(bVar.b(), composerD, 0);
                    composerD.t();
                    Unit unit12 = Unit.INSTANCE;
                }
                composerD.t();
            } else if ((payload instanceof EntryPayload.RoutingResultPayload) || (payload instanceof EntryPayload.RoutingWorkResultPayload)) {
                composerD.v(-1742564256);
                composerD.t();
            } else if (payload instanceof EntryPayload.UnknownEntryPayload) {
                composerD.v(-1742562551);
                x2.d(bVar.b(), composerD, 0);
                composerD.t();
            } else {
                composerD.v(-1742560567);
                x2.d(bVar.b(), composerD, 0);
                composerD.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: yj0.u1
                public final Object invoke(Object obj, Object obj2) {
                    return p2.h0(bVar, i1Var, function1, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit h0(lj0.a.b bVar, i1 i1Var, Function1 function1, Function1 function2, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        g0(bVar, i1Var, function1, function2, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void i0(final lj0.a.b bVar, final Function1<? super OptionItem, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composerD = composer.D(-1082626891);
        if ((i & 6) == 0) {
            i2 = (composerD.R(bVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function1) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1082626891, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.RenderPayloadTypeSubContent (ComposedEntryContainer.kt:293)");
            }
            EntryPayload.MessagePayload payload = bVar.getPayload();
            if (payload instanceof EntryPayload.MessagePayload) {
                composerD.v(-1628051398);
                ChoicesFormat.QuickRepliesFormat quickRepliesFormatF = g.f(bVar);
                if (quickRepliesFormatF instanceof ChoicesFormat.QuickRepliesFormat) {
                    composerD.v(-1022345501);
                    w1.h(quickRepliesFormatF.getOptionItems(), payload.getReply(), function1, composerD, (i2 << 3) & 896);
                    composerD.t();
                } else {
                    composerD.v(-1022339271);
                    composerD.t();
                }
                composerD.t();
            } else {
                composerD.v(-1022337031);
                composerD.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: yj0.r1
                public final Object invoke(Object obj, Object obj2) {
                    return p2.j0(bVar, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j0(lj0.a.b bVar, Function1 function1, int i, Composer composer, int i2) {
        i0(bVar, function1, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void l0(lj0.a.b bVar, Function1<? super String, Unit> function1, Function1<? super String, Unit> function2, a3 a3Var) {
        Uri uri;
        String string;
        EntryPayload.MessagePayload payload = bVar.getPayload();
        if (payload instanceof EntryPayload.MessagePayload) {
            StaticContentFormat.AttachmentsFormat attachmentsFormatF = g.f(bVar);
            Object obj = null;
            if (attachmentsFormatF instanceof FormFormat.InputsFormat) {
                if (!bVar.b() && payload.getReply() == null) {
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
                if (!(attachmentsFormatF instanceof StaticContentFormat.RichLinkFormat) || (uri = ((StaticContentFormat.RichLinkFormat) attachmentsFormatF).getLinkItem().getUri()) == null || (string = uri.toString()) == null || a3Var == null) {
                    return;
                }
                a3Var.a(string);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void z(final lj0.a.b bVar, final AttachmentConfiguration attachmentConfiguration, final boolean z, final Function1<? super String, Unit> function1, final Function1<? super String, Unit> function2, final Function0<Unit> function0, final Function1<? super OptionItem, Unit> function3, final Function1<? super kj0.a.a, Unit> function4, Composer composer, final int i) throws NoWhenBranchMatchedException {
        int i2;
        final Function1<? super String, Unit> function5;
        final Function1<? super String, Unit> function6;
        final Function0<Unit> function7;
        final Function1<? super OptionItem, Unit> function8;
        final Function1<? super kj0.a.a, Unit> function9;
        Composer composer2;
        Composer composerD = composer.D(-1221551216);
        if ((i & 6) == 0) {
            i2 = (composerD.R(bVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(attachmentConfiguration) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.w(z) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            function5 = function1;
            i2 |= composerD.R(function5) ? 2048 : 1024;
        } else {
            function5 = function1;
        }
        if ((i & 24576) == 0) {
            function6 = function2;
            i2 |= composerD.R(function6) ? 16384 : 8192;
        } else {
            function6 = function2;
        }
        if ((196608 & i) == 0) {
            function7 = function0;
            i2 |= composerD.R(function7) ? 131072 : 65536;
        } else {
            function7 = function0;
        }
        if ((1572864 & i) == 0) {
            function8 = function3;
            i2 |= composerD.R(function8) ? 1048576 : 524288;
        } else {
            function8 = function3;
        }
        if ((12582912 & i) == 0) {
            function9 = function4;
            i2 |= composerD.R(function9) ? 8388608 : 4194304;
        } else {
            function9 = function4;
        }
        if (composerD.g((4793491 & i2) != 4793490, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1221551216, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.AnimatedEntryContent (ComposedEntryContainer.kt:149)");
            }
            final i1 i1VarD = k1.d(bVar, composerD, i2 & 14);
            i1.b bVarK = i1VarD != null ? i1VarD.k() : null;
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = new Function1() { // from class: yj0.m2
                    public final Object invoke(Object obj) {
                        return p2.A((d) obj);
                    }
                };
                composerD.I(objO);
            }
            composer2 = composerD;
            androidx.compose.animation.a.a(bVarK, (Modifier) null, (Function1) objO, (y1.e) null, (String) null, (Function1) null, v.e(-1728162806, true, new Function4() { // from class: yj0.n2
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return p2.B(bVar, i1VarD, function5, function6, function7, attachmentConfiguration, z, function8, function9, (b) obj, (i1.b) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composerD, 54), composer2, 1573248, 58);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: yj0.o2
                public final Object invoke(Object obj, Object obj2) {
                    return p2.D(bVar, attachmentConfiguration, z, function1, function2, function0, function3, function4, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
