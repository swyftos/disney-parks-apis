package rrdmyaixwdidvtq;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import com.disney.wdpro.opp.dine.common.DinePlanGuestStatus;
import com.disney.wdpro.opp.dine.data.services.order.OppErrorCodes;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderState;
import java.util.Set;
import jq0.DisplayInfo;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"Lcom/inmobile/sse/datacollection/core/ScreenLogsProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "Lkotlinx/serialization/json/JsonArray;", "Landroid/content/Context;", "appContext", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "dataManager", "<init>", "(Landroid/content/Context;Lcom/inmobile/sse/datacollection/providers/DataManager;)V", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "Lcom/inmobile/sse/datacollection/LogBuilder;", "logBuilder", "Lcom/inmobile/sse/datacollection/LogBuilder;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScreenLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenLogsProvider.kt\ncom/inmobile/sse/datacollection/core/ScreenLogsProvider\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,87:1\n50#2,3:88\n53#2:93\n1855#3,2:91\n*S KotlinDebug\n*F\n+ 1 ScreenLogsProvider.kt\ncom/inmobile/sse/datacollection/core/ScreenLogsProvider\n*L\n30#1:88,3\n30#1:93\n31#1:91,2\n*E\n"})
public final class g extends jq0.d<JsonArray> {

    @NotNull
    public static final b k = new b(null);

    @NotNull
    private static final b0.j l = new b0.j(29, null, 2, null);
    public static int m = 72;
    public static int n = 0;
    public static int o = 1;
    public static int p = 2;

    @NotNull
    private final Context h;

    @NotNull
    private final j i;

    @NotNull
    private final b0 j;

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00060\u0002R\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "Lcom/inmobile/sse/datacollection/LogBuilder$LogBuilderSession;", "Lcom/inmobile/sse/datacollection/LogBuilder;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.ScreenLogsProvider$provide$2$1$1", f = "ScreenLogsProvider.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, DinePlanGuestStatus.MULTIPLE_RESERVATIONS, DinePlanGuestStatus.MULTIPLE_RESERVATIONS, DinePlanGuestStatus.MULTIPLE_RESERVATIONS, DinePlanGuestStatus.MULTIPLE_RESERVATIONS, DinePlanGuestStatus.MULTIPLE_RESERVATIONS, OppOrderState.CANCELLED, OppOrderState.CANCELLED, OppOrderState.CANCELLED, OppOrderState.CANCELLED, OppOrderState.CANCELLED, OppOrderState.REFUNDED, OppOrderState.REFUNDED, OppOrderState.REFUNDED, OppOrderState.REFUNDED, OppOrderState.REFUNDED, 8, 8, 8, 8, 8, OppOrderState.REFUND_FAILED, OppOrderState.REFUND_FAILED, OppOrderState.REFUND_FAILED, OppOrderState.REFUND_FAILED, OppOrderState.REFUND_FAILED, OppOrderState.SETTLEMENT_FAILED, OppOrderState.SETTLEMENT_FAILED, OppOrderState.SETTLEMENT_FAILED, OppOrderState.SETTLEMENT_FAILED, OppOrderState.SETTLEMENT_FAILED, OppOrderState.NOT_COLLECTED, OppOrderState.NOT_COLLECTED, OppOrderState.NOT_COLLECTED, OppOrderState.NOT_COLLECTED}, l = {OppErrorCodes.SERVICES_ERROR_RETRYABLE, 151, 195, 239, 283, 327, 371, 415, 459, 503, 547, 591}, m = "invokeSuspend", n = {"$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "I$0"})
    @SourceDebugExtension({"SMAP\nScreenLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenLogsProvider.kt\ncom/inmobile/sse/datacollection/core/ScreenLogsProvider$provide$2$1$1\n+ 2 LogBuilder.kt\ncom/inmobile/sse/datacollection/LogBuilder$LogBuilderSession\n*L\n1#1,87:1\n217#2,8:88\n131#2,35:96\n231#2:131\n241#2,8:132\n131#2,35:140\n255#2:175\n241#2,8:176\n131#2,35:184\n255#2:219\n241#2,8:220\n131#2,35:228\n255#2:263\n241#2,8:264\n131#2,35:272\n255#2:307\n241#2,8:308\n131#2,35:316\n255#2:351\n241#2,8:352\n131#2,35:360\n255#2:395\n241#2,8:396\n131#2,35:404\n255#2:439\n241#2,8:440\n131#2,35:448\n255#2:483\n241#2,8:484\n131#2,35:492\n255#2:527\n241#2,8:528\n131#2,35:536\n255#2:571\n217#2,8:572\n131#2,35:580\n231#2:615\n*S KotlinDebug\n*F\n+ 1 ScreenLogsProvider.kt\ncom/inmobile/sse/datacollection/core/ScreenLogsProvider$provide$2$1$1\n*L\n33#1:88,8\n33#1:96,35\n33#1:131\n42#1:132,8\n42#1:140,35\n42#1:175\n43#1:176,8\n43#1:184,35\n43#1:219\n44#1:220,8\n44#1:228,35\n44#1:263\n64#1:264,8\n64#1:272,35\n64#1:307\n65#1:308,8\n65#1:316,35\n65#1:351\n70#1:352,8\n70#1:360,35\n70#1:395\n71#1:396,8\n71#1:404,35\n71#1:439\n72#1:440,8\n72#1:448,35\n72#1:483\n73#1:484,8\n73#1:492,35\n73#1:527\n74#1:528,8\n74#1:536,35\n74#1:571\n75#1:572,8\n75#1:580,35\n75#1:615\n*E\n"})
    public static final class a extends SuspendLambda implements Function2<b0.i, Continuation<? super Unit>, Object> {
        public Object o;
        public Object p;
        public Object q;
        public int r;
        public int s;
        private /* synthetic */ Object t;
        public final /* synthetic */ DisplayInfo u;
        public final /* synthetic */ g v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(DisplayInfo displayInfo, g gVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.u = displayInfo;
            this.v = gVar;
        }

        public static int k() {
            return 76;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 0;
        }

        public static int n() {
            return 1;
        }

        @Nullable
        public final Object a(@NotNull b0.i iVar, @Nullable Continuation<? super Unit> continuation) {
            a aVarCreate = create(iVar, continuation);
            int iK = ((k() + n()) * k()) % l();
            m();
            return aVarCreate.invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            if (((k() + n()) * k()) % l() != m()) {
                int iK = ((k() + n()) * k()) % l();
                m();
            }
            a aVar = new a(this.u, this.v, continuation);
            aVar.t = obj;
            return aVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            int iK = ((k() + n()) * k()) % l();
            m();
            return a((b0.i) obj, (Continuation) obj2);
        }

        /* JADX WARN: Code duplicated, block: B:188:0x0461  */
        /* JADX WARN: Code duplicated, block: B:190:0x046b  */
        /* JADX WARN: Code duplicated, block: B:192:0x046f  */
        /* JADX WARN: Code duplicated, block: B:193:0x047a  */
        /* JADX WARN: Code duplicated, block: B:195:0x047e  */
        /* JADX WARN: Code duplicated, block: B:196:0x0489  */
        /* JADX WARN: Code duplicated, block: B:198:0x048d  */
        /* JADX WARN: Code duplicated, block: B:199:0x0498  */
        /* JADX WARN: Code duplicated, block: B:201:0x049c  */
        /* JADX WARN: Code duplicated, block: B:202:0x04a4  */
        /* JADX WARN: Code duplicated, block: B:206:0x04bf  */
        /* JADX WARN: Code duplicated, block: B:210:0x04ef  */
        /* JADX WARN: Code duplicated, block: B:211:0x04fa  */
        /* JADX WARN: Code duplicated, block: B:221:0x0541  */
        /* JADX WARN: Code duplicated, block: B:224:0x0548 A[Catch: all -> 0x0549, TRY_ENTER, TRY_LEAVE, TryCatch #17 {all -> 0x0549, blocks: (B:212:0x0509, B:219:0x053b, B:224:0x0548, B:218:0x0531, B:213:0x050b, B:215:0x052b), top: B:724:0x0509, inners: #5 }] */
        /* JADX WARN: Code duplicated, block: B:230:0x055c A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:233:0x0562  */
        /* JADX WARN: Code duplicated, block: B:235:0x056d  */
        /* JADX WARN: Code duplicated, block: B:237:0x0571  */
        /* JADX WARN: Code duplicated, block: B:238:0x057c  */
        /* JADX WARN: Code duplicated, block: B:240:0x0580  */
        /* JADX WARN: Code duplicated, block: B:241:0x05bf  */
        /* JADX WARN: Code duplicated, block: B:243:0x05c3  */
        /* JADX WARN: Code duplicated, block: B:244:0x05ce  */
        /* JADX WARN: Code duplicated, block: B:246:0x05d2  */
        /* JADX WARN: Code duplicated, block: B:247:0x05da  */
        /* JADX WARN: Code duplicated, block: B:251:0x05f5  */
        /* JADX WARN: Code duplicated, block: B:253:0x0647  */
        /* JADX WARN: Code duplicated, block: B:258:0x069e  */
        /* JADX WARN: Code duplicated, block: B:266:0x06cb  */
        /* JADX WARN: Code duplicated, block: B:269:0x06d2 A[Catch: all -> 0x06d3, TRY_ENTER, TRY_LEAVE, TryCatch #23 {all -> 0x06d3, blocks: (B:259:0x06a9, B:264:0x06c5, B:269:0x06d2, B:263:0x06bb, B:260:0x06ab), top: B:734:0x06a9, inners: #10 }] */
        /* JADX WARN: Code duplicated, block: B:275:0x06e6 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:278:0x06ec  */
        /* JADX WARN: Code duplicated, block: B:280:0x06f6  */
        /* JADX WARN: Code duplicated, block: B:282:0x06fa  */
        /* JADX WARN: Code duplicated, block: B:283:0x0705  */
        /* JADX WARN: Code duplicated, block: B:285:0x0709  */
        /* JADX WARN: Code duplicated, block: B:286:0x0714  */
        /* JADX WARN: Code duplicated, block: B:288:0x0718  */
        /* JADX WARN: Code duplicated, block: B:289:0x0723  */
        /* JADX WARN: Code duplicated, block: B:291:0x0727  */
        /* JADX WARN: Code duplicated, block: B:292:0x072f  */
        /* JADX WARN: Code duplicated, block: B:296:0x074a  */
        /* JADX WARN: Code duplicated, block: B:300:0x078b  */
        /* JADX WARN: Code duplicated, block: B:308:0x07b1 A[Catch: all -> 0x07bd, TryCatch #12 {all -> 0x07bd, blocks: (B:303:0x079b, B:306:0x07ac, B:308:0x07b1, B:312:0x07c9, B:311:0x07bf, B:314:0x07cf, B:315:0x07d2, B:305:0x07a8), top: B:717:0x079b, outer: #31, inners: #21 }] */
        /* JADX WARN: Code duplicated, block: B:311:0x07bf A[Catch: all -> 0x07bd, TryCatch #12 {all -> 0x07bd, blocks: (B:303:0x079b, B:306:0x07ac, B:308:0x07b1, B:312:0x07c9, B:311:0x07bf, B:314:0x07cf, B:315:0x07d2, B:305:0x07a8), top: B:717:0x079b, outer: #31, inners: #21 }] */
        /* JADX WARN: Code duplicated, block: B:319:0x07e3  */
        /* JADX WARN: Code duplicated, block: B:322:0x07ea A[Catch: all -> 0x07eb, TRY_ENTER, TRY_LEAVE, TryCatch #31 {all -> 0x07eb, blocks: (B:301:0x0796, B:317:0x07dd, B:322:0x07ea, B:316:0x07d3, B:303:0x079b, B:306:0x07ac, B:308:0x07b1, B:312:0x07c9, B:311:0x07bf, B:314:0x07cf, B:315:0x07d2, B:305:0x07a8), top: B:744:0x0796, inners: #12 }] */
        /* JADX WARN: Code duplicated, block: B:328:0x07fe A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:331:0x0804  */
        /* JADX WARN: Code duplicated, block: B:333:0x080e  */
        /* JADX WARN: Code duplicated, block: B:335:0x0812  */
        /* JADX WARN: Code duplicated, block: B:336:0x081d  */
        /* JADX WARN: Code duplicated, block: B:338:0x0821  */
        /* JADX WARN: Code duplicated, block: B:339:0x082c  */
        /* JADX WARN: Code duplicated, block: B:341:0x0830  */
        /* JADX WARN: Code duplicated, block: B:342:0x083b  */
        /* JADX WARN: Code duplicated, block: B:344:0x083f  */
        /* JADX WARN: Code duplicated, block: B:345:0x0847  */
        /* JADX WARN: Code duplicated, block: B:349:0x0862  */
        /* JADX WARN: Code duplicated, block: B:353:0x0892  */
        /* JADX WARN: Code duplicated, block: B:361:0x08bf  */
        /* JADX WARN: Code duplicated, block: B:364:0x08c6 A[Catch: all -> 0x08c7, TRY_ENTER, TRY_LEAVE, TryCatch #15 {all -> 0x08c7, blocks: (B:354:0x089d, B:359:0x08b9, B:364:0x08c6, B:358:0x08af, B:355:0x089f), top: B:720:0x089d, inners: #3 }] */
        /* JADX WARN: Code duplicated, block: B:370:0x08da A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:373:0x08e0  */
        /* JADX WARN: Code duplicated, block: B:375:0x08ea  */
        /* JADX WARN: Code duplicated, block: B:377:0x08ee  */
        /* JADX WARN: Code duplicated, block: B:378:0x08f9  */
        /* JADX WARN: Code duplicated, block: B:380:0x08fd  */
        /* JADX WARN: Code duplicated, block: B:381:0x091e  */
        /* JADX WARN: Code duplicated, block: B:383:0x0922  */
        /* JADX WARN: Code duplicated, block: B:384:0x092d  */
        /* JADX WARN: Code duplicated, block: B:386:0x0931  */
        /* JADX WARN: Code duplicated, block: B:387:0x0939  */
        /* JADX WARN: Code duplicated, block: B:391:0x0954  */
        /* JADX WARN: Code duplicated, block: B:395:0x0982  */
        /* JADX WARN: Code duplicated, block: B:403:0x09a9  */
        /* JADX WARN: Code duplicated, block: B:406:0x09b0 A[Catch: all -> 0x09b1, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x09b1, blocks: (B:396:0x098d, B:401:0x09a3, B:406:0x09b0, B:400:0x0999, B:397:0x098f), top: B:707:0x098d, inners: #46 }] */
        /* JADX WARN: Code duplicated, block: B:412:0x09c4 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:415:0x09ca  */
        /* JADX WARN: Code duplicated, block: B:417:0x09d4  */
        /* JADX WARN: Code duplicated, block: B:419:0x09d8  */
        /* JADX WARN: Code duplicated, block: B:420:0x09e3  */
        /* JADX WARN: Code duplicated, block: B:422:0x09e7  */
        /* JADX WARN: Code duplicated, block: B:423:0x09f2  */
        /* JADX WARN: Code duplicated, block: B:425:0x09f6  */
        /* JADX WARN: Code duplicated, block: B:426:0x0a01  */
        /* JADX WARN: Code duplicated, block: B:428:0x0a05  */
        /* JADX WARN: Code duplicated, block: B:429:0x0a0d  */
        /* JADX WARN: Code duplicated, block: B:433:0x0a28  */
        /* JADX WARN: Code duplicated, block: B:437:0x0a58  */
        /* JADX WARN: Code duplicated, block: B:445:0x0a85  */
        /* JADX WARN: Code duplicated, block: B:448:0x0a8c A[Catch: all -> 0x0a8d, TRY_ENTER, TRY_LEAVE, TryCatch #41 {all -> 0x0a8d, blocks: (B:438:0x0a63, B:443:0x0a7f, B:448:0x0a8c, B:442:0x0a75, B:439:0x0a65), top: B:757:0x0a63, inners: #33 }] */
        /* JADX WARN: Code duplicated, block: B:454:0x0aa0 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:457:0x0aa6  */
        /* JADX WARN: Code duplicated, block: B:459:0x0ab0  */
        /* JADX WARN: Code duplicated, block: B:461:0x0ab4  */
        /* JADX WARN: Code duplicated, block: B:462:0x0abf  */
        /* JADX WARN: Code duplicated, block: B:464:0x0ac3  */
        /* JADX WARN: Code duplicated, block: B:465:0x0ace  */
        /* JADX WARN: Code duplicated, block: B:467:0x0ad2  */
        /* JADX WARN: Code duplicated, block: B:468:0x0add  */
        /* JADX WARN: Code duplicated, block: B:470:0x0ae1  */
        /* JADX WARN: Code duplicated, block: B:471:0x0ae9  */
        /* JADX WARN: Code duplicated, block: B:475:0x0b04  */
        /* JADX WARN: Code duplicated, block: B:479:0x0b34  */
        /* JADX WARN: Code duplicated, block: B:487:0x0b61  */
        /* JADX WARN: Code duplicated, block: B:490:0x0b68 A[Catch: all -> 0x0b69, TRY_ENTER, TRY_LEAVE, TryCatch #30 {all -> 0x0b69, blocks: (B:480:0x0b3f, B:485:0x0b5b, B:490:0x0b68, B:484:0x0b51, B:481:0x0b41), top: B:742:0x0b3f, inners: #22 }] */
        /* JADX WARN: Code duplicated, block: B:496:0x0b7c A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:499:0x0b82  */
        /* JADX WARN: Code duplicated, block: B:501:0x0b8c  */
        /* JADX WARN: Code duplicated, block: B:503:0x0b90  */
        /* JADX WARN: Code duplicated, block: B:504:0x0b9b  */
        /* JADX WARN: Code duplicated, block: B:506:0x0b9f  */
        /* JADX WARN: Code duplicated, block: B:507:0x0baa  */
        /* JADX WARN: Code duplicated, block: B:509:0x0bae  */
        /* JADX WARN: Code duplicated, block: B:510:0x0bb9  */
        /* JADX WARN: Code duplicated, block: B:512:0x0bbd  */
        /* JADX WARN: Code duplicated, block: B:513:0x0bc5  */
        /* JADX WARN: Code duplicated, block: B:517:0x0be0  */
        /* JADX WARN: Code duplicated, block: B:521:0x0c26  */
        /* JADX WARN: Code duplicated, block: B:529:0x0c53  */
        /* JADX WARN: Code duplicated, block: B:532:0x0c86 A[Catch: all -> 0x0c87, TRY_ENTER, TRY_LEAVE, TryCatch #39 {all -> 0x0c87, blocks: (B:522:0x0c31, B:527:0x0c4d, B:532:0x0c86, B:526:0x0c43, B:523:0x0c33), top: B:755:0x0c31, inners: #13 }] */
        /* JADX WARN: Code duplicated, block: B:538:0x0c9a A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:541:0x0ca0  */
        /* JADX WARN: Code duplicated, block: B:542:0x0caa  */
        /* JADX WARN: Code duplicated, block: B:544:0x0cae  */
        /* JADX WARN: Code duplicated, block: B:545:0x0cb9  */
        /* JADX WARN: Code duplicated, block: B:547:0x0cbd  */
        /* JADX WARN: Code duplicated, block: B:548:0x0cc8  */
        /* JADX WARN: Code duplicated, block: B:550:0x0ccc  */
        /* JADX WARN: Code duplicated, block: B:551:0x0cd7  */
        /* JADX WARN: Code duplicated, block: B:553:0x0cdb  */
        /* JADX WARN: Code duplicated, block: B:554:0x0cf5  */
        /* JADX WARN: Code duplicated, block: B:558:0x0d10  */
        /* JADX WARN: Code duplicated, block: B:562:0x0d40  */
        /* JADX WARN: Code duplicated, block: B:570:0x0d7c  */
        /* JADX WARN: Code duplicated, block: B:573:0x0d83 A[Catch: all -> 0x0d84, TRY_ENTER, TRY_LEAVE, TryCatch #38 {all -> 0x0d84, blocks: (B:563:0x0d4b, B:568:0x0d76, B:573:0x0d83, B:567:0x0d6c, B:564:0x0d4d), top: B:753:0x0d4b, inners: #32 }] */
        /* JADX WARN: Code duplicated, block: B:579:0x0d97 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:582:0x0d9d  */
        /* JADX WARN: Code duplicated, block: B:584:0x0da8  */
        /* JADX WARN: Code duplicated, block: B:586:0x0dac  */
        /* JADX WARN: Code duplicated, block: B:587:0x0db7  */
        /* JADX WARN: Code duplicated, block: B:589:0x0dbb  */
        /* JADX WARN: Code duplicated, block: B:590:0x0dc6  */
        /* JADX WARN: Code duplicated, block: B:592:0x0dca  */
        /* JADX WARN: Code duplicated, block: B:593:0x0dd5  */
        /* JADX WARN: Code duplicated, block: B:595:0x0dd9  */
        /* JADX WARN: Code duplicated, block: B:596:0x0df7  */
        /* JADX WARN: Code duplicated, block: B:600:0x0e30  */
        /* JADX WARN: Code duplicated, block: B:604:0x0e60  */
        /* JADX WARN: Code duplicated, block: B:613:0x0eb3  */
        /* JADX WARN: Code duplicated, block: B:616:0x0eba A[Catch: all -> 0x0ebb, TRY_ENTER, TRY_LEAVE, TryCatch #11 {all -> 0x0ebb, blocks: (B:605:0x0e82, B:611:0x0ead, B:616:0x0eba, B:610:0x0ea3, B:607:0x0e93), top: B:715:0x0e82, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:622:0x0ece A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:625:0x0ed4  */
        /* JADX WARN: Code duplicated, block: B:627:0x0ede  */
        /* JADX WARN: Code duplicated, block: B:629:0x0ee2  */
        /* JADX WARN: Code duplicated, block: B:630:0x0eed  */
        /* JADX WARN: Code duplicated, block: B:632:0x0ef1  */
        /* JADX WARN: Code duplicated, block: B:633:0x0efc  */
        /* JADX WARN: Code duplicated, block: B:635:0x0f00  */
        /* JADX WARN: Code duplicated, block: B:636:0x0f0b  */
        /* JADX WARN: Code duplicated, block: B:638:0x0f0f  */
        /* JADX WARN: Code duplicated, block: B:639:0x0f17  */
        /* JADX WARN: Code duplicated, block: B:643:0x0f32  */
        /* JADX WARN: Code duplicated, block: B:647:0x0f68  */
        /* JADX WARN: Code duplicated, block: B:651:0x0f89  */
        /* JADX WARN: Code duplicated, block: B:653:0x0f8d  */
        /* JADX WARN: Code duplicated, block: B:656:0x0f92  */
        /* JADX WARN: Code duplicated, block: B:657:0x0f95  */
        /* JADX WARN: Code duplicated, block: B:663:0x0fae  */
        /* JADX WARN: Code duplicated, block: B:666:0x0fb4 A[Catch: all -> 0x0fb5, TRY_ENTER, TRY_LEAVE, TryCatch #9 {all -> 0x0fb5, blocks: (B:648:0x0f73, B:661:0x0fa8, B:666:0x0fb4, B:660:0x0f9d, B:649:0x0f75, B:658:0x0f97), top: B:711:0x0f73, inners: #42 }] */
        /* JADX WARN: Code duplicated, block: B:672:0x0fc7 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:675:0x0fcd  */
        /* JADX WARN: Code duplicated, block: B:677:0x0fd7  */
        /* JADX WARN: Code duplicated, block: B:679:0x0fdb  */
        /* JADX WARN: Code duplicated, block: B:680:0x0fe6  */
        /* JADX WARN: Code duplicated, block: B:682:0x0fea  */
        /* JADX WARN: Code duplicated, block: B:683:0x0ff5  */
        /* JADX WARN: Code duplicated, block: B:685:0x0ff9  */
        /* JADX WARN: Code duplicated, block: B:686:0x1004  */
        /* JADX WARN: Code duplicated, block: B:688:0x1008  */
        /* JADX WARN: Code duplicated, block: B:689:0x1010  */
        /* JADX WARN: Code duplicated, block: B:693:0x102b  */
        /* JADX WARN: Code duplicated, block: B:707:0x098d A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:711:0x0f73 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:715:0x0e82 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:720:0x089d A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:734:0x06a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:742:0x0b3f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:744:0x0796 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:753:0x0d4b A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:755:0x0c31 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:757:0x0a63 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Instruction removed from duplicated block: B:202:0x04a4, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:206:0x04bf, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:247:0x05da, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:251:0x05f5, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:292:0x072f, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:296:0x074a, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:345:0x0847, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:349:0x0862, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:387:0x0939, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:391:0x0954, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:429:0x0a0d, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:433:0x0a28, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:471:0x0ae9, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:475:0x0b04, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:513:0x0bc5, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:517:0x0be0, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:554:0x0cf5, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:558:0x0d10, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:596:0x0df7, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:600:0x0e30, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:639:0x0f17, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:643:0x0f32, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:689:0x1010, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:693:0x102b, please report this as an issue */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            b0.i iVar;
            String str;
            b0.i iVar2;
            Object obj2;
            g gVar;
            DisplayInfo displayInfo;
            String str2;
            b0.d dVarF;
            int i;
            b0.i iVar3;
            Object obj3;
            Throwable th;
            TypedArray typedArrayObtainStyledAttributes;
            int dimensionPixelSize;
            Integer numBoxInt;
            Throwable th2;
            JsonObjectBuilder jsonObjectBuilderH;
            JsonNull jsonNull;
            Object obj4;
            DisplayInfo displayInfo2;
            String str3;
            b0.d dVarF2;
            int i2;
            b0.i iVar4;
            Object obj5;
            Throwable th3;
            Throwable th4;
            JsonObjectBuilder jsonObjectBuilderH2;
            JsonNull jsonNull2;
            Object obj6;
            b0.i iVar5;
            String str4;
            Object obj7;
            b0.d dVarF3;
            Object obj8;
            Throwable th5;
            Throwable th6;
            JsonObjectBuilder jsonObjectBuilderH3;
            JsonNull jsonNull3;
            DisplayInfo displayInfo3;
            String str5;
            b0.d dVarF4;
            int i3;
            b0.i iVar6;
            Object obj9;
            Throwable th7;
            Throwable th8;
            JsonObjectBuilder jsonObjectBuilderH4;
            JsonNull jsonNull4;
            Object obj10;
            DisplayInfo displayInfo4;
            String str6;
            b0.d dVarF5;
            int i4;
            b0.i iVar7;
            Object obj11;
            Throwable th9;
            Throwable th10;
            JsonObjectBuilder jsonObjectBuilderH5;
            JsonNull jsonNull5;
            Object obj12;
            b0.i iVar8;
            String str7;
            Object obj13;
            DisplayInfo displayInfo5;
            b0.d dVarF6;
            Object obj14;
            Throwable th11;
            Throwable th12;
            JsonObjectBuilder jsonObjectBuilderH6;
            JsonNull jsonNull6;
            DisplayInfo displayInfo6;
            String str8;
            b0.d dVarF7;
            int i5;
            b0.i iVar9;
            Object obj15;
            Throwable th13;
            Throwable th14;
            Object obj16;
            b0.i iVar10;
            String str9;
            Object obj17;
            DisplayInfo displayInfo7;
            b0.d dVarF8;
            Object obj18;
            Throwable th15;
            b0.i iVar11;
            Throwable th16;
            JsonObjectBuilder jsonObjectBuilderH7;
            JsonNull jsonNull7;
            g gVar2;
            b0.d dVarF9;
            String str10;
            Object obj19;
            Object obj20;
            Throwable th17;
            int i6;
            String str11;
            Throwable th18;
            JsonObjectBuilder jsonObjectBuilderH8;
            JsonNull jsonNull8;
            Object obj21;
            Throwable th19;
            JsonObjectBuilder jsonObjectBuilderH9;
            JsonNull jsonNull9;
            String str12;
            int i7;
            b0.i iVar12;
            Object obj22;
            String str13;
            Object obj23;
            DisplayInfo displayInfo8;
            String str14;
            b0.d dVarF10;
            int i8;
            b0.i iVar13;
            Object obj24;
            Throwable th20;
            Throwable th21;
            JsonObjectBuilder jsonObjectBuilderH10;
            JsonNull jsonNull10;
            Object obj25;
            DisplayInfo displayInfo9;
            b0.d dVarF11;
            Object obj26;
            Throwable th22;
            Throwable th23;
            int iK;
            int iN;
            JsonObjectBuilder jsonObjectBuilderH11;
            JsonNull jsonNull11;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i9 = this.s;
            int i11 = 1;
            try {
                try {
                    try {
                        try {
                            switch (i9) {
                                case 0:
                                    ResultKt.throwOnFailure(obj);
                                    iVar2 = (b0.i) this.t;
                                    DisplayInfo displayInfo10 = this.u;
                                    str12 = "orientation";
                                    b0.d dVarF12 = b0.i.f(iVar2, "orientation", CollectionsKt.emptyList());
                                    if (dVarF12 == null) {
                                        try {
                                            Result.Companion companion = Result.Companion;
                                            try {
                                                int iE = displayInfo10.e();
                                                if (iE == 0) {
                                                    str13 = "portrait";
                                                } else if (iE == 1) {
                                                    str13 = "landscape_right";
                                                } else if (iE != 2) {
                                                    str13 = iE != 3 ? "PORTRAIT_NORMAL" : "landscape_left";
                                                } else {
                                                    str13 = "portrait_upside_down";
                                                }
                                                obj22 = Result.constructor-impl(str13);
                                            } catch (Throwable th24) {
                                                Result.Companion companion2 = Result.Companion;
                                                obj22 = Result.constructor-impl(ResultKt.createFailure(th24));
                                            }
                                            Throwable th25 = Result.exceptionOrNull-impl(obj22);
                                            if (th25 != null) {
                                                throw th25;
                                            }
                                            i7 = 1;
                                            iVar12 = iVar2;
                                            obj23 = Result.constructor-impl(obj22);
                                        } catch (Throwable th26) {
                                            th = th26;
                                            i7 = 1;
                                            iVar12 = iVar2;
                                            Result.Companion companion3 = Result.Companion;
                                            obj23 = Result.constructor-impl(ResultKt.createFailure(th));
                                        }
                                        if (Result.isSuccess-impl(obj23) && (i7 != 0 || obj23 != null)) {
                                            if (obj23 == null) {
                                                jsonObjectBuilderH10 = b0.i.h(iVar2);
                                                jsonNull10 = JsonNull.INSTANCE;
                                            } else if (obj23 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str12, (String) obj23);
                                            } else if (obj23 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str12, (Number) obj23);
                                            } else if (obj23 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str12, (Boolean) obj23);
                                            } else {
                                                if (obj23 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj23);
                                                }
                                                jsonObjectBuilderH10 = b0.i.h(iVar2);
                                                jsonNull10 = (JsonElement) obj23;
                                            }
                                            jsonObjectBuilderH10.put(str12, jsonNull10);
                                        }
                                        th21 = Result.exceptionOrNull-impl(obj23);
                                        if (th21 != null) {
                                            s0.a aVar = s0.a;
                                            aVar.h("Collection of attribute " + str12 + " failed.", new Object[0]);
                                            aVar.d(th21);
                                            b0.i.k(iVar2, str12, th21);
                                        }
                                        iVar2 = iVar12;
                                        break;
                                    } else {
                                        iVar2.j().add(dVarF12);
                                    }
                                    displayInfo8 = this.u;
                                    str14 = "bounds_height";
                                    dVarF10 = b0.i.f(iVar2, "bounds_height", CollectionsKt.emptyList());
                                    if (dVarF10 == null) {
                                        int iK2 = k();
                                        int iN2 = (iK2 * (n() + iK2)) % l();
                                        try {
                                            Result.Companion companion4 = Result.Companion;
                                            try {
                                                Integer numBoxInt2 = Boxing.boxInt(displayInfo8.d().widthPixels);
                                                int iK3 = ((k() + n()) * k()) % l();
                                                m();
                                                obj24 = Result.constructor-impl(numBoxInt2);
                                            } catch (Throwable th27) {
                                                Result.Companion companion5 = Result.Companion;
                                                obj24 = Result.constructor-impl(ResultKt.createFailure(th27));
                                            }
                                            th20 = Result.exceptionOrNull-impl(obj24);
                                            if (th20 == null) {
                                                throw th20;
                                            }
                                            i8 = 1;
                                            iVar13 = iVar2;
                                            obj25 = Result.constructor-impl(obj24);
                                        } catch (Throwable th28) {
                                            th = th28;
                                            i8 = 1;
                                            iVar13 = iVar2;
                                            Result.Companion companion6 = Result.Companion;
                                            obj25 = Result.constructor-impl(ResultKt.createFailure(th));
                                        }
                                        if (Result.isSuccess-impl(obj25) && (i8 != 0 || obj25 != null)) {
                                            if (obj25 == null) {
                                                jsonObjectBuilderH11 = b0.i.h(iVar2);
                                                jsonNull11 = JsonNull.INSTANCE;
                                            } else if (obj25 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str14, (String) obj25);
                                            } else if (obj25 instanceof Number) {
                                                JsonObjectBuilder jsonObjectBuilderH12 = b0.i.h(iVar2);
                                                int iK4 = k();
                                                int iN3 = (iK4 * (n() + iK4)) % l();
                                                int iK5 = k();
                                                int iN4 = (iK5 * (n() + iK5)) % l();
                                                JsonElementBuildersKt.put(jsonObjectBuilderH12, str14, (Number) obj25);
                                                int iK6 = ((k() + n()) * k()) % l();
                                                m();
                                            } else if (obj25 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str14, (Boolean) obj25);
                                            } else {
                                                if (!(obj25 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj25);
                                                }
                                                jsonObjectBuilderH11 = b0.i.h(iVar2);
                                                jsonNull11 = (JsonElement) obj25;
                                            }
                                            jsonObjectBuilderH11.put(str14, jsonNull11);
                                        }
                                        th23 = Result.exceptionOrNull-impl(obj25);
                                        if (th23 != null) {
                                            int iK7 = ((k() + n()) * k()) % l();
                                            m();
                                            s0.a aVar2 = s0.a;
                                            String str15 = "Collection of attribute " + str14 + " failed.";
                                            iK = k();
                                            iN = n();
                                            int iK8 = k();
                                            int iN5 = (iK8 * (n() + iK8)) % l();
                                            if (((iK + iN) * k()) % l() != m()) {
                                                int iK9 = ((k() + n()) * k()) % l();
                                                m();
                                            }
                                            aVar2.h(str15, new Object[0]);
                                            aVar2.d(th23);
                                            b0.i.k(iVar2, str14, th23);
                                            int iK10 = k();
                                            int iK11 = ((k() + n()) * k()) % l();
                                            m();
                                            int iN6 = (iK10 * (n() + iK10)) % l();
                                        }
                                        iVar2 = iVar13;
                                        break;
                                    } else {
                                        iVar2.j().add(dVarF10);
                                    }
                                    displayInfo9 = this.u;
                                    str = "bounds_width";
                                    dVarF11 = b0.i.f(iVar2, "bounds_width", CollectionsKt.emptyList());
                                    if (dVarF11 == null) {
                                        try {
                                            Result.Companion companion7 = Result.Companion;
                                            try {
                                                obj26 = Result.constructor-impl(Boxing.boxInt(displayInfo9.d().heightPixels));
                                            } catch (Throwable th29) {
                                                Result.Companion companion8 = Result.Companion;
                                                obj26 = Result.constructor-impl(ResultKt.createFailure(th29));
                                            }
                                            th22 = Result.exceptionOrNull-impl(obj26);
                                            if (th22 != null) {
                                                throw th22;
                                            }
                                            i9 = 1;
                                            iVar = iVar2;
                                            obj2 = Result.constructor-impl(obj26);
                                        } catch (Throwable th30) {
                                            th = th30;
                                            i9 = 1;
                                            iVar = iVar2;
                                            Result.Companion companion9 = Result.Companion;
                                            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                                        }
                                        if (Result.isSuccess-impl(obj2) && (i9 != 0 || obj2 != null)) {
                                            if (obj2 == null) {
                                                jsonObjectBuilderH = b0.i.h(iVar2);
                                                jsonNull = JsonNull.INSTANCE;
                                            } else if (obj2 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str, (String) obj2);
                                            } else if (obj2 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str, (Number) obj2);
                                            } else if (obj2 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str, (Boolean) obj2);
                                            } else {
                                                if (obj2 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj2);
                                                }
                                                jsonObjectBuilderH = b0.i.h(iVar2);
                                                jsonNull = (JsonElement) obj2;
                                            }
                                            jsonObjectBuilderH.put(str, jsonNull);
                                        }
                                        th2 = Result.exceptionOrNull-impl(obj2);
                                        if (th2 != null) {
                                            s0.a aVar3 = s0.a;
                                            aVar3.h("Collection of attribute " + str + " failed.", new Object[0]);
                                            aVar3.d(th2);
                                            b0.i.k(iVar2, str, th2);
                                        }
                                        iVar2 = iVar;
                                        break;
                                    } else {
                                        iVar2.j().add(dVarF11);
                                    }
                                    int iK12 = k();
                                    int iN7 = (iK12 * (n() + iK12)) % l();
                                    gVar = this.v;
                                    displayInfo = this.u;
                                    str2 = "size_height";
                                    dVarF = b0.i.f(iVar2, "size_height", CollectionsKt.emptyList());
                                    if (dVarF != null) {
                                        iVar2.j().add(dVarF);
                                    } else {
                                        try {
                                            Result.Companion companion10 = Result.Companion;
                                            try {
                                                typedArrayObtainStyledAttributes = g.j(gVar).obtainStyledAttributes(new int[]{R.attr.actionBarSize});
                                                try {
                                                    dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
                                                    typedArrayObtainStyledAttributes.recycle();
                                                    if (dimensionPixelSize > 0) {
                                                        numBoxInt = Boxing.boxInt(displayInfo.d().heightPixels - dimensionPixelSize);
                                                    } else {
                                                        numBoxInt = Boxing.boxInt(displayInfo.d().heightPixels);
                                                    }
                                                    obj3 = Result.constructor-impl(numBoxInt);
                                                    th = Result.exceptionOrNull-impl(obj3);
                                                    if (th == null) {
                                                        throw th;
                                                    }
                                                    i = 1;
                                                    iVar3 = iVar2;
                                                    obj4 = Result.constructor-impl(obj3);
                                                    if (Result.isSuccess-impl(obj4) && (i != 0 || obj4 != null)) {
                                                        if (obj4 == null) {
                                                            jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                            jsonNull2 = JsonNull.INSTANCE;
                                                        } else if (obj4 instanceof String) {
                                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (String) obj4);
                                                        } else if (obj4 instanceof Number) {
                                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Number) obj4);
                                                        } else if (obj4 instanceof Boolean) {
                                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Boolean) obj4);
                                                        } else {
                                                            if (!(obj4 instanceof JsonElement)) {
                                                                throw new IllegalArgumentException("The following value is of an unsupported type: " + obj4);
                                                            }
                                                            jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                            jsonNull2 = (JsonElement) obj4;
                                                        }
                                                        jsonObjectBuilderH2.put(str2, jsonNull2);
                                                    }
                                                    th4 = Result.exceptionOrNull-impl(obj4);
                                                    if (th4 != null) {
                                                        s0.a aVar4 = s0.a;
                                                        aVar4.h("Collection of attribute " + str2 + " failed.", new Object[0]);
                                                        aVar4.d(th4);
                                                        b0.i.k(iVar2, str2, th4);
                                                    }
                                                    iVar2 = iVar3;
                                                } catch (Throwable th31) {
                                                    typedArrayObtainStyledAttributes.recycle();
                                                    throw th31;
                                                }
                                            } catch (Throwable th32) {
                                                Result.Companion companion11 = Result.Companion;
                                                obj3 = Result.constructor-impl(ResultKt.createFailure(th32));
                                            }
                                        } catch (Throwable th33) {
                                            th = th33;
                                            i = 1;
                                            iVar3 = iVar2;
                                            Result.Companion companion12 = Result.Companion;
                                            obj4 = Result.constructor-impl(ResultKt.createFailure(th));
                                        }
                                    }
                                    displayInfo2 = this.u;
                                    str3 = "size_width";
                                    dVarF2 = b0.i.f(iVar2, "size_width", CollectionsKt.emptyList());
                                    if (dVarF2 == null) {
                                        try {
                                            Result.Companion companion13 = Result.Companion;
                                            try {
                                                obj5 = Result.constructor-impl(Boxing.boxInt(displayInfo2.d().widthPixels));
                                            } catch (Throwable th34) {
                                                Result.Companion companion14 = Result.Companion;
                                                obj5 = Result.constructor-impl(ResultKt.createFailure(th34));
                                            }
                                            th3 = Result.exceptionOrNull-impl(obj5);
                                            if (th3 != null) {
                                                throw th3;
                                            }
                                            i2 = 1;
                                            iVar4 = iVar2;
                                            obj6 = Result.constructor-impl(obj5);
                                        } catch (Throwable th35) {
                                            th = th35;
                                            i2 = 1;
                                            iVar4 = iVar2;
                                            Result.Companion companion15 = Result.Companion;
                                            obj6 = Result.constructor-impl(ResultKt.createFailure(th));
                                        }
                                        if (Result.isSuccess-impl(obj6) && (i2 != 0 || obj6 != null)) {
                                            if (obj6 == null) {
                                                jsonObjectBuilderH3 = b0.i.h(iVar2);
                                                jsonNull3 = JsonNull.INSTANCE;
                                            } else if (obj6 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (String) obj6);
                                            } else if (obj6 instanceof Number) {
                                                JsonObjectBuilder jsonObjectBuilderH13 = b0.i.h(iVar2);
                                                int iK13 = ((k() + n()) * k()) % l();
                                                m();
                                                JsonElementBuildersKt.put(jsonObjectBuilderH13, str3, (Number) obj6);
                                            } else if (obj6 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Boolean) obj6);
                                            } else {
                                                if (obj6 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj6);
                                                }
                                                jsonObjectBuilderH3 = b0.i.h(iVar2);
                                                jsonNull3 = (JsonElement) obj6;
                                            }
                                            jsonObjectBuilderH3.put(str3, jsonNull3);
                                        }
                                        th6 = Result.exceptionOrNull-impl(obj6);
                                        if (th6 != null) {
                                            s0.a aVar5 = s0.a;
                                            aVar5.h("Collection of attribute " + str3 + " failed.", new Object[0]);
                                            aVar5.d(th6);
                                            b0.i.k(iVar2, str3, th6);
                                        }
                                        iVar2 = iVar4;
                                        break;
                                    } else {
                                        iVar2.j().add(dVarF2);
                                    }
                                    str4 = "color_depth";
                                    dVarF3 = b0.i.f(iVar2, "color_depth", CollectionsKt.emptyList());
                                    if (dVarF3 == null) {
                                        try {
                                            Result.Companion companion16 = Result.Companion;
                                            try {
                                                obj8 = Result.constructor-impl(Boxing.boxInt(1));
                                            } catch (Throwable th36) {
                                                Result.Companion companion17 = Result.Companion;
                                                obj8 = Result.constructor-impl(ResultKt.createFailure(th36));
                                            }
                                            th5 = Result.exceptionOrNull-impl(obj8);
                                            if (th5 == null) {
                                                throw th5;
                                            }
                                            i9 = 1;
                                            iVar5 = iVar2;
                                            obj7 = Result.constructor-impl(obj8);
                                        } catch (Throwable th37) {
                                            th = th37;
                                            i9 = 1;
                                            iVar5 = iVar2;
                                            Result.Companion companion18 = Result.Companion;
                                            obj7 = Result.constructor-impl(ResultKt.createFailure(th));
                                        }
                                        if (Result.isSuccess-impl(obj7) && (i9 != 0 || obj7 != null)) {
                                            if (obj7 == null) {
                                                jsonObjectBuilderH4 = b0.i.h(iVar2);
                                                jsonNull4 = JsonNull.INSTANCE;
                                            } else if (obj7 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (String) obj7);
                                            } else if (obj7 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Number) obj7);
                                            } else if (obj7 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Boolean) obj7);
                                            } else {
                                                if (obj7 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj7);
                                                }
                                                jsonObjectBuilderH4 = b0.i.h(iVar2);
                                                jsonNull4 = (JsonElement) obj7;
                                            }
                                            jsonObjectBuilderH4.put(str4, jsonNull4);
                                        }
                                        th8 = Result.exceptionOrNull-impl(obj7);
                                        if (th8 != null) {
                                            s0.a aVar6 = s0.a;
                                            aVar6.h("Collection of attribute " + str4 + " failed.", new Object[0]);
                                            aVar6.d(th8);
                                            b0.i.k(iVar2, str4, th8);
                                        }
                                        iVar2 = iVar5;
                                        break;
                                    } else {
                                        iVar2.j().add(dVarF3);
                                    }
                                    displayInfo3 = this.u;
                                    str5 = "density";
                                    dVarF4 = b0.i.f(iVar2, "density", CollectionsKt.emptyList());
                                    if (dVarF4 == null) {
                                        try {
                                            Result.Companion companion19 = Result.Companion;
                                            try {
                                                obj9 = Result.constructor-impl(Boxing.boxInt(displayInfo3.d().densityDpi));
                                            } catch (Throwable th38) {
                                                Result.Companion companion20 = Result.Companion;
                                                obj9 = Result.constructor-impl(ResultKt.createFailure(th38));
                                            }
                                            th7 = Result.exceptionOrNull-impl(obj9);
                                            if (th7 == null) {
                                                throw th7;
                                            }
                                            i3 = 1;
                                            iVar6 = iVar2;
                                            obj10 = Result.constructor-impl(obj9);
                                        } catch (Throwable th39) {
                                            th = th39;
                                            i3 = 1;
                                            iVar6 = iVar2;
                                            Result.Companion companion21 = Result.Companion;
                                            obj10 = Result.constructor-impl(ResultKt.createFailure(th));
                                        }
                                        if (Result.isSuccess-impl(obj10) && (i3 != 0 || obj10 != null)) {
                                            if (obj10 == null) {
                                                jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                jsonNull5 = JsonNull.INSTANCE;
                                            } else if (obj10 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (String) obj10);
                                            } else if (obj10 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Number) obj10);
                                            } else if (obj10 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Boolean) obj10);
                                            } else {
                                                if (!(obj10 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj10);
                                                }
                                                jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                jsonNull5 = (JsonElement) obj10;
                                            }
                                            jsonObjectBuilderH5.put(str5, jsonNull5);
                                        }
                                        th10 = Result.exceptionOrNull-impl(obj10);
                                        if (th10 != null) {
                                            s0.a aVar7 = s0.a;
                                            aVar7.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                                            aVar7.d(th10);
                                            b0.i.k(iVar2, str5, th10);
                                        }
                                        iVar2 = iVar6;
                                        break;
                                    } else {
                                        iVar2.j().add(dVarF4);
                                    }
                                    displayInfo4 = this.u;
                                    str6 = "density_dpi";
                                    dVarF5 = b0.i.f(iVar2, "density_dpi", CollectionsKt.emptyList());
                                    if (dVarF5 == null) {
                                        try {
                                            Result.Companion companion22 = Result.Companion;
                                            try {
                                                obj11 = Result.constructor-impl(Boxing.boxFloat(displayInfo4.d().density));
                                            } catch (Throwable th40) {
                                                Result.Companion companion23 = Result.Companion;
                                                obj11 = Result.constructor-impl(ResultKt.createFailure(th40));
                                            }
                                            th9 = Result.exceptionOrNull-impl(obj11);
                                            if (th9 != null) {
                                                throw th9;
                                            }
                                            i4 = 1;
                                            iVar7 = iVar2;
                                            obj12 = Result.constructor-impl(obj11);
                                        } catch (Throwable th41) {
                                            th = th41;
                                            i4 = 1;
                                            iVar7 = iVar2;
                                            Result.Companion companion24 = Result.Companion;
                                            obj12 = Result.constructor-impl(ResultKt.createFailure(th));
                                        }
                                        if (Result.isSuccess-impl(obj12) && (i4 != 0 || obj12 != null)) {
                                            if (obj12 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                jsonNull6 = JsonNull.INSTANCE;
                                            } else if (obj12 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (String) obj12);
                                            } else if (obj12 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Number) obj12);
                                            } else if (obj12 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Boolean) obj12);
                                            } else {
                                                if (obj12 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj12);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                jsonNull6 = (JsonElement) obj12;
                                            }
                                            jsonObjectBuilderH6.put(str6, jsonNull6);
                                        }
                                        th12 = Result.exceptionOrNull-impl(obj12);
                                        if (th12 != null) {
                                            s0.a aVar8 = s0.a;
                                            int iK14 = ((k() + n()) * k()) % l();
                                            m();
                                            aVar8.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                            aVar8.d(th12);
                                            b0.i.k(iVar2, str6, th12);
                                        }
                                        iVar2 = iVar7;
                                        break;
                                    } else {
                                        iVar2.j().add(dVarF5);
                                    }
                                    displayInfo5 = this.u;
                                    str7 = "scaled_density";
                                    dVarF6 = b0.i.f(iVar2, "scaled_density", CollectionsKt.emptyList());
                                    if (dVarF6 == null) {
                                        try {
                                            Result.Companion companion25 = Result.Companion;
                                            try {
                                                obj14 = Result.constructor-impl(Boxing.boxFloat(displayInfo5.d().scaledDensity));
                                            } catch (Throwable th42) {
                                                Result.Companion companion26 = Result.Companion;
                                                obj14 = Result.constructor-impl(ResultKt.createFailure(th42));
                                            }
                                            th11 = Result.exceptionOrNull-impl(obj14);
                                            if (th11 == null) {
                                                throw th11;
                                            }
                                            int iK15 = ((k() + n()) * k()) % l();
                                            m();
                                            int iK16 = ((k() + n()) * k()) % l();
                                            m();
                                            i9 = 1;
                                            iVar8 = iVar2;
                                            obj13 = Result.constructor-impl(obj14);
                                        } catch (Throwable th43) {
                                            th = th43;
                                            i9 = 1;
                                            iVar8 = iVar2;
                                            Result.Companion companion27 = Result.Companion;
                                            obj13 = Result.constructor-impl(ResultKt.createFailure(th));
                                        }
                                        if (Result.isSuccess-impl(obj13) && (i9 != 0 || obj13 != null)) {
                                            if (obj13 == null) {
                                                b0.i.h(iVar2).put(str7, JsonNull.INSTANCE);
                                            } else if (obj13 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (String) obj13);
                                            } else if (obj13 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Number) obj13);
                                            } else if (obj13 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Boolean) obj13);
                                            } else {
                                                if (obj13 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj13);
                                                }
                                                b0.i.h(iVar2).put(str7, (JsonElement) obj13);
                                                int iK17 = k();
                                                int iN8 = (iK17 * (n() + iK17)) % l();
                                            }
                                        }
                                        th14 = Result.exceptionOrNull-impl(obj13);
                                        if (th14 != null) {
                                            s0.a aVar9 = s0.a;
                                            aVar9.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                            aVar9.d(th14);
                                            b0.i.k(iVar2, str7, th14);
                                        }
                                        iVar2 = iVar8;
                                        break;
                                    } else {
                                        iVar2.j().add(dVarF6);
                                    }
                                    displayInfo6 = this.u;
                                    str8 = "xdpi";
                                    dVarF7 = b0.i.f(iVar2, "xdpi", CollectionsKt.emptyList());
                                    if (dVarF7 != null) {
                                        iVar2.j().add(dVarF7);
                                    } else {
                                        try {
                                            Result.Companion companion28 = Result.Companion;
                                            try {
                                                obj15 = Result.constructor-impl(Boxing.boxFloat(displayInfo6.d().xdpi));
                                                int iK18 = k();
                                                int iN9 = (iK18 * (n() + iK18)) % l();
                                            } catch (Throwable th44) {
                                                Result.Companion companion29 = Result.Companion;
                                                obj15 = Result.constructor-impl(ResultKt.createFailure(th44));
                                            }
                                            th13 = Result.exceptionOrNull-impl(obj15);
                                            if (th13 == null) {
                                                throw th13;
                                            }
                                            i5 = 1;
                                            iVar9 = iVar2;
                                            obj16 = Result.constructor-impl(obj15);
                                        } catch (Throwable th45) {
                                            th = th45;
                                            i5 = 1;
                                            iVar9 = iVar2;
                                            Result.Companion companion30 = Result.Companion;
                                            obj16 = Result.constructor-impl(ResultKt.createFailure(th));
                                        }
                                        if (Result.isSuccess-impl(obj16) && (i5 != 0 || obj16 != null)) {
                                            if (obj16 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                jsonNull7 = JsonNull.INSTANCE;
                                            } else if (obj16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (String) obj16);
                                            } else if (obj16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Number) obj16);
                                            } else if (obj16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Boolean) obj16);
                                            } else {
                                                if (!(obj16 instanceof JsonElement)) {
                                                    IllegalArgumentException illegalArgumentException = new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                    int iK19 = k();
                                                    int iN10 = (iK19 * (n() + iK19)) % l();
                                                    int iK20 = k();
                                                    int iN11 = (iK20 * (n() + iK20)) % l();
                                                    throw illegalArgumentException;
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                jsonNull7 = (JsonElement) obj16;
                                                int iK21 = ((k() + n()) * k()) % l();
                                                m();
                                            }
                                            jsonObjectBuilderH7.put(str8, jsonNull7);
                                        }
                                        th16 = Result.exceptionOrNull-impl(obj16);
                                        if (th16 != null) {
                                            s0.a aVar10 = s0.a;
                                            aVar10.h("Collection of attribute " + str8 + " failed.", new Object[0]);
                                            aVar10.d(th16);
                                            b0.i.k(iVar2, str8, th16);
                                        }
                                        iVar2 = iVar9;
                                    }
                                    displayInfo7 = this.u;
                                    str9 = "ydpi";
                                    dVarF8 = b0.i.f(iVar2, "ydpi", CollectionsKt.emptyList());
                                    if (dVarF8 == null) {
                                        try {
                                            Result.Companion companion31 = Result.Companion;
                                            int iK22 = k();
                                            int iN12 = (iK22 * (n() + iK22)) % l();
                                            try {
                                                obj18 = Result.constructor-impl(Boxing.boxFloat(displayInfo7.d().ydpi));
                                            } catch (Throwable th46) {
                                                Result.Companion companion32 = Result.Companion;
                                                obj18 = Result.constructor-impl(ResultKt.createFailure(th46));
                                            }
                                            th15 = Result.exceptionOrNull-impl(obj18);
                                            if (th15 != null) {
                                                throw th15;
                                            }
                                            i9 = 1;
                                            iVar10 = iVar2;
                                            obj17 = Result.constructor-impl(obj18);
                                        } catch (Throwable th47) {
                                            th = th47;
                                            i9 = 1;
                                            iVar10 = iVar2;
                                            Result.Companion companion33 = Result.Companion;
                                            obj17 = Result.constructor-impl(ResultKt.createFailure(th));
                                        }
                                        if (Result.isSuccess-impl(obj17) && (i9 != 0 || obj17 != null)) {
                                            if (obj17 == null) {
                                                jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                jsonNull8 = JsonNull.INSTANCE;
                                            } else if (obj17 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (String) obj17);
                                            } else if (obj17 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Number) obj17);
                                            } else if (obj17 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Boolean) obj17);
                                            } else {
                                                if (!(obj17 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                                                }
                                                jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                jsonNull8 = (JsonElement) obj17;
                                            }
                                            jsonObjectBuilderH8.put(str9, jsonNull8);
                                        }
                                        th18 = Result.exceptionOrNull-impl(obj17);
                                        if (th18 != null) {
                                            s0.a aVar11 = s0.a;
                                            aVar11.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar11.d(th18);
                                            b0.i.k(iVar2, str9, th18);
                                        }
                                        iVar11 = iVar10;
                                        break;
                                    } else {
                                        iVar2.j().add(dVarF8);
                                        int iK23 = ((k() + n()) * k()) % l();
                                        m();
                                        iVar11 = iVar2;
                                    }
                                    Set of = SetsKt.setOf(g.k.a());
                                    gVar2 = this.v;
                                    dVarF9 = b0.i.f(iVar11, "user_interface_style", of);
                                    if (dVarF9 == null) {
                                        try {
                                            Result.Companion companion34 = Result.Companion;
                                            try {
                                                i6 = g.j(gVar2).getResources().getConfiguration().uiMode & 48;
                                                if (i6 == 16) {
                                                    str11 = "nightmode_disabled";
                                                } else if (i6 != 32) {
                                                    str11 = "nightmode_undefined";
                                                } else {
                                                    str11 = "nightmode_enabled";
                                                }
                                                obj19 = Result.constructor-impl(str11);
                                            } catch (Throwable th48) {
                                                Result.Companion companion35 = Result.Companion;
                                                obj19 = Result.constructor-impl(ResultKt.createFailure(th48));
                                            }
                                            obj20 = obj19;
                                            th17 = Result.exceptionOrNull-impl(obj20);
                                            if (th17 != null) {
                                                throw th17;
                                            }
                                            str10 = "user_interface_style";
                                            obj21 = Result.constructor-impl(obj20);
                                        } catch (Throwable th49) {
                                            th = th49;
                                            str10 = "user_interface_style";
                                            Result.Companion companion36 = Result.Companion;
                                            obj21 = Result.constructor-impl(ResultKt.createFailure(th));
                                        }
                                        if (Result.isSuccess-impl(obj21) && (i11 != 0 || obj21 != null)) {
                                            if (obj21 == null) {
                                                jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                jsonNull9 = JsonNull.INSTANCE;
                                            } else if (obj21 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) obj21);
                                            } else if (obj21 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) obj21);
                                            } else if (obj21 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) obj21);
                                            } else {
                                                if (obj21 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj21);
                                                }
                                                jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                jsonNull9 = (JsonElement) obj21;
                                            }
                                            jsonObjectBuilderH9.put(str10, jsonNull9);
                                        }
                                        th19 = Result.exceptionOrNull-impl(obj21);
                                        if (th19 != null) {
                                            s0.a aVar12 = s0.a;
                                            aVar12.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar12.d(th19);
                                            b0.i.k(iVar11, str10, th19);
                                        }
                                        break;
                                    } else {
                                        iVar11.j().add(dVarF9);
                                    }
                                    return Unit.INSTANCE;
                                case 1:
                                    i7 = this.r;
                                    Throwable th50 = (Throwable) this.q;
                                    iVar2 = (b0.i) this.p;
                                    str12 = (String) this.o;
                                    iVar12 = (b0.i) this.t;
                                    try {
                                        try {
                                            ResultKt.throwOnFailure(obj);
                                            obj22 = Result.constructor-impl(obj);
                                            break;
                                        } catch (Throwable th51) {
                                            Result.Companion companion37 = Result.Companion;
                                            obj22 = Result.constructor-impl(ResultKt.createFailure(th51));
                                        }
                                        int iK24 = k();
                                        int iN13 = (iK24 * (n() + iK24)) % l();
                                        Throwable th52 = Result.exceptionOrNull-impl(obj22);
                                        if (th52 != null) {
                                            s0.a aVar13 = s0.a;
                                            aVar13.h("Fallback for attribute " + str12 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                            aVar13.d(th52);
                                            throw th50;
                                        }
                                        obj23 = Result.constructor-impl(obj22);
                                        if (Result.isSuccess-impl(obj23)) {
                                            if (obj23 == null) {
                                                jsonObjectBuilderH10 = b0.i.h(iVar2);
                                                jsonNull10 = JsonNull.INSTANCE;
                                            } else if (obj23 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str12, (String) obj23);
                                            } else if (obj23 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str12, (Number) obj23);
                                            } else if (obj23 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str12, (Boolean) obj23);
                                            } else {
                                                if (obj23 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj23);
                                                }
                                                jsonObjectBuilderH10 = b0.i.h(iVar2);
                                                jsonNull10 = (JsonElement) obj23;
                                            }
                                            jsonObjectBuilderH10.put(str12, jsonNull10);
                                        }
                                        th21 = Result.exceptionOrNull-impl(obj23);
                                        if (th21 != null) {
                                            s0.a aVar14 = s0.a;
                                            aVar14.h("Collection of attribute " + str12 + " failed.", new Object[0]);
                                            aVar14.d(th21);
                                            b0.i.k(iVar2, str12, th21);
                                        }
                                        iVar2 = iVar12;
                                        displayInfo8 = this.u;
                                        str14 = "bounds_height";
                                        dVarF10 = b0.i.f(iVar2, "bounds_height", CollectionsKt.emptyList());
                                        if (dVarF10 == null) {
                                            iVar2.j().add(dVarF10);
                                        } else {
                                            int iK25 = k();
                                            int iN14 = (iK25 * (n() + iK25)) % l();
                                            Result.Companion companion38 = Result.Companion;
                                            Integer numBoxInt3 = Boxing.boxInt(displayInfo8.d().widthPixels);
                                            int iK26 = ((k() + n()) * k()) % l();
                                            m();
                                            obj24 = Result.constructor-impl(numBoxInt3);
                                            th20 = Result.exceptionOrNull-impl(obj24);
                                            if (th20 == null) {
                                                throw th20;
                                            }
                                            i8 = 1;
                                            iVar13 = iVar2;
                                            obj25 = Result.constructor-impl(obj24);
                                            if (Result.isSuccess-impl(obj25)) {
                                                if (obj25 == null) {
                                                    jsonObjectBuilderH11 = b0.i.h(iVar2);
                                                    jsonNull11 = JsonNull.INSTANCE;
                                                } else if (obj25 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str14, (String) obj25);
                                                } else if (obj25 instanceof Number) {
                                                    JsonObjectBuilder jsonObjectBuilderH14 = b0.i.h(iVar2);
                                                    int iK27 = k();
                                                    int iN15 = (iK27 * (n() + iK27)) % l();
                                                    int iK28 = k();
                                                    int iN16 = (iK28 * (n() + iK28)) % l();
                                                    JsonElementBuildersKt.put(jsonObjectBuilderH14, str14, (Number) obj25);
                                                    int iK29 = ((k() + n()) * k()) % l();
                                                    m();
                                                } else if (obj25 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str14, (Boolean) obj25);
                                                } else {
                                                    if (!(obj25 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj25);
                                                    }
                                                    jsonObjectBuilderH11 = b0.i.h(iVar2);
                                                    jsonNull11 = (JsonElement) obj25;
                                                }
                                                jsonObjectBuilderH11.put(str14, jsonNull11);
                                            }
                                            th23 = Result.exceptionOrNull-impl(obj25);
                                            if (th23 != null) {
                                                int iK30 = ((k() + n()) * k()) % l();
                                                m();
                                                s0.a aVar15 = s0.a;
                                                String str16 = "Collection of attribute " + str14 + " failed.";
                                                iK = k();
                                                iN = n();
                                                int iK31 = k();
                                                int iN17 = (iK31 * (n() + iK31)) % l();
                                                if (((iK + iN) * k()) % l() != m()) {
                                                    int iK32 = ((k() + n()) * k()) % l();
                                                    m();
                                                }
                                                aVar15.h(str16, new Object[0]);
                                                aVar15.d(th23);
                                                b0.i.k(iVar2, str14, th23);
                                                int iK110 = k();
                                                int iK111 = ((k() + n()) * k()) % l();
                                                m();
                                                int iN18 = (iK110 * (n() + iK110)) % l();
                                            }
                                            iVar2 = iVar13;
                                        }
                                        displayInfo9 = this.u;
                                        str = "bounds_width";
                                        dVarF11 = b0.i.f(iVar2, "bounds_width", CollectionsKt.emptyList());
                                        if (dVarF11 == null) {
                                            iVar2.j().add(dVarF11);
                                        } else {
                                            Result.Companion companion39 = Result.Companion;
                                            obj26 = Result.constructor-impl(Boxing.boxInt(displayInfo9.d().heightPixels));
                                            th22 = Result.exceptionOrNull-impl(obj26);
                                            if (th22 != null) {
                                                throw th22;
                                            }
                                            i9 = 1;
                                            iVar = iVar2;
                                            obj2 = Result.constructor-impl(obj26);
                                            if (Result.isSuccess-impl(obj2)) {
                                                if (obj2 == null) {
                                                    jsonObjectBuilderH = b0.i.h(iVar2);
                                                    jsonNull = JsonNull.INSTANCE;
                                                } else if (obj2 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str, (String) obj2);
                                                } else if (obj2 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str, (Number) obj2);
                                                } else if (obj2 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str, (Boolean) obj2);
                                                } else {
                                                    if (obj2 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj2);
                                                    }
                                                    jsonObjectBuilderH = b0.i.h(iVar2);
                                                    jsonNull = (JsonElement) obj2;
                                                }
                                                jsonObjectBuilderH.put(str, jsonNull);
                                            }
                                            th2 = Result.exceptionOrNull-impl(obj2);
                                            if (th2 != null) {
                                                s0.a aVar16 = s0.a;
                                                aVar16.h("Collection of attribute " + str + " failed.", new Object[0]);
                                                aVar16.d(th2);
                                                b0.i.k(iVar2, str, th2);
                                            }
                                            iVar2 = iVar;
                                        }
                                        int iK112 = k();
                                        int iN19 = (iK112 * (n() + iK112)) % l();
                                        gVar = this.v;
                                        displayInfo = this.u;
                                        str2 = "size_height";
                                        dVarF = b0.i.f(iVar2, "size_height", CollectionsKt.emptyList());
                                        if (dVarF != null) {
                                            iVar2.j().add(dVarF);
                                        } else {
                                            Result.Companion companion110 = Result.Companion;
                                            typedArrayObtainStyledAttributes = g.j(gVar).obtainStyledAttributes(new int[]{R.attr.actionBarSize});
                                            dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
                                            typedArrayObtainStyledAttributes.recycle();
                                            if (dimensionPixelSize > 0) {
                                                numBoxInt = Boxing.boxInt(displayInfo.d().heightPixels - dimensionPixelSize);
                                            } else {
                                                numBoxInt = Boxing.boxInt(displayInfo.d().heightPixels);
                                            }
                                            obj3 = Result.constructor-impl(numBoxInt);
                                            th = Result.exceptionOrNull-impl(obj3);
                                            if (th == null) {
                                                throw th;
                                            }
                                            i = 1;
                                            iVar3 = iVar2;
                                            obj4 = Result.constructor-impl(obj3);
                                            if (Result.isSuccess-impl(obj4)) {
                                                if (obj4 == null) {
                                                    jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                    jsonNull2 = JsonNull.INSTANCE;
                                                } else if (obj4 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (String) obj4);
                                                } else if (obj4 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Number) obj4);
                                                } else if (obj4 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Boolean) obj4);
                                                } else {
                                                    if (!(obj4 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj4);
                                                    }
                                                    jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                    jsonNull2 = (JsonElement) obj4;
                                                }
                                                jsonObjectBuilderH2.put(str2, jsonNull2);
                                            }
                                            th4 = Result.exceptionOrNull-impl(obj4);
                                            if (th4 != null) {
                                                s0.a aVar17 = s0.a;
                                                aVar17.h("Collection of attribute " + str2 + " failed.", new Object[0]);
                                                aVar17.d(th4);
                                                b0.i.k(iVar2, str2, th4);
                                            }
                                            iVar2 = iVar3;
                                        }
                                        displayInfo2 = this.u;
                                        str3 = "size_width";
                                        dVarF2 = b0.i.f(iVar2, "size_width", CollectionsKt.emptyList());
                                        if (dVarF2 == null) {
                                            iVar2.j().add(dVarF2);
                                        } else {
                                            Result.Companion companion111 = Result.Companion;
                                            obj5 = Result.constructor-impl(Boxing.boxInt(displayInfo2.d().widthPixels));
                                            th3 = Result.exceptionOrNull-impl(obj5);
                                            if (th3 != null) {
                                                throw th3;
                                            }
                                            i2 = 1;
                                            iVar4 = iVar2;
                                            obj6 = Result.constructor-impl(obj5);
                                            if (Result.isSuccess-impl(obj6)) {
                                                if (obj6 == null) {
                                                    jsonObjectBuilderH3 = b0.i.h(iVar2);
                                                    jsonNull3 = JsonNull.INSTANCE;
                                                } else if (obj6 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (String) obj6);
                                                } else if (obj6 instanceof Number) {
                                                    JsonObjectBuilder jsonObjectBuilderH15 = b0.i.h(iVar2);
                                                    int iK113 = ((k() + n()) * k()) % l();
                                                    m();
                                                    JsonElementBuildersKt.put(jsonObjectBuilderH15, str3, (Number) obj6);
                                                } else if (obj6 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Boolean) obj6);
                                                } else {
                                                    if (obj6 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj6);
                                                    }
                                                    jsonObjectBuilderH3 = b0.i.h(iVar2);
                                                    jsonNull3 = (JsonElement) obj6;
                                                }
                                                jsonObjectBuilderH3.put(str3, jsonNull3);
                                            }
                                            th6 = Result.exceptionOrNull-impl(obj6);
                                            if (th6 != null) {
                                                s0.a aVar18 = s0.a;
                                                aVar18.h("Collection of attribute " + str3 + " failed.", new Object[0]);
                                                aVar18.d(th6);
                                                b0.i.k(iVar2, str3, th6);
                                            }
                                            iVar2 = iVar4;
                                        }
                                        str4 = "color_depth";
                                        dVarF3 = b0.i.f(iVar2, "color_depth", CollectionsKt.emptyList());
                                        if (dVarF3 == null) {
                                            iVar2.j().add(dVarF3);
                                        } else {
                                            Result.Companion companion112 = Result.Companion;
                                            obj8 = Result.constructor-impl(Boxing.boxInt(1));
                                            th5 = Result.exceptionOrNull-impl(obj8);
                                            if (th5 == null) {
                                                throw th5;
                                            }
                                            i9 = 1;
                                            iVar5 = iVar2;
                                            obj7 = Result.constructor-impl(obj8);
                                            if (Result.isSuccess-impl(obj7)) {
                                                if (obj7 == null) {
                                                    jsonObjectBuilderH4 = b0.i.h(iVar2);
                                                    jsonNull4 = JsonNull.INSTANCE;
                                                } else if (obj7 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (String) obj7);
                                                } else if (obj7 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Number) obj7);
                                                } else if (obj7 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Boolean) obj7);
                                                } else {
                                                    if (obj7 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj7);
                                                    }
                                                    jsonObjectBuilderH4 = b0.i.h(iVar2);
                                                    jsonNull4 = (JsonElement) obj7;
                                                }
                                                jsonObjectBuilderH4.put(str4, jsonNull4);
                                            }
                                            th8 = Result.exceptionOrNull-impl(obj7);
                                            if (th8 != null) {
                                                s0.a aVar19 = s0.a;
                                                aVar19.h("Collection of attribute " + str4 + " failed.", new Object[0]);
                                                aVar19.d(th8);
                                                b0.i.k(iVar2, str4, th8);
                                            }
                                            iVar2 = iVar5;
                                        }
                                        displayInfo3 = this.u;
                                        str5 = "density";
                                        dVarF4 = b0.i.f(iVar2, "density", CollectionsKt.emptyList());
                                        if (dVarF4 == null) {
                                            iVar2.j().add(dVarF4);
                                        } else {
                                            Result.Companion companion113 = Result.Companion;
                                            obj9 = Result.constructor-impl(Boxing.boxInt(displayInfo3.d().densityDpi));
                                            th7 = Result.exceptionOrNull-impl(obj9);
                                            if (th7 == null) {
                                                throw th7;
                                            }
                                            i3 = 1;
                                            iVar6 = iVar2;
                                            obj10 = Result.constructor-impl(obj9);
                                            if (Result.isSuccess-impl(obj10)) {
                                                if (obj10 == null) {
                                                    jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                    jsonNull5 = JsonNull.INSTANCE;
                                                } else if (obj10 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (String) obj10);
                                                } else if (obj10 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Number) obj10);
                                                } else if (obj10 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Boolean) obj10);
                                                } else {
                                                    if (!(obj10 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj10);
                                                    }
                                                    jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                    jsonNull5 = (JsonElement) obj10;
                                                }
                                                jsonObjectBuilderH5.put(str5, jsonNull5);
                                            }
                                            th10 = Result.exceptionOrNull-impl(obj10);
                                            if (th10 != null) {
                                                s0.a aVar20 = s0.a;
                                                aVar20.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                                                aVar20.d(th10);
                                                b0.i.k(iVar2, str5, th10);
                                            }
                                            iVar2 = iVar6;
                                        }
                                        displayInfo4 = this.u;
                                        str6 = "density_dpi";
                                        dVarF5 = b0.i.f(iVar2, "density_dpi", CollectionsKt.emptyList());
                                        if (dVarF5 == null) {
                                            iVar2.j().add(dVarF5);
                                        } else {
                                            Result.Companion companion210 = Result.Companion;
                                            obj11 = Result.constructor-impl(Boxing.boxFloat(displayInfo4.d().density));
                                            th9 = Result.exceptionOrNull-impl(obj11);
                                            if (th9 != null) {
                                                throw th9;
                                            }
                                            i4 = 1;
                                            iVar7 = iVar2;
                                            obj12 = Result.constructor-impl(obj11);
                                            if (Result.isSuccess-impl(obj12)) {
                                                if (obj12 == null) {
                                                    jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                    jsonNull6 = JsonNull.INSTANCE;
                                                } else if (obj12 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (String) obj12);
                                                } else if (obj12 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Number) obj12);
                                                } else if (obj12 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Boolean) obj12);
                                                } else {
                                                    if (obj12 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj12);
                                                    }
                                                    jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                    jsonNull6 = (JsonElement) obj12;
                                                }
                                                jsonObjectBuilderH6.put(str6, jsonNull6);
                                            }
                                            th12 = Result.exceptionOrNull-impl(obj12);
                                            if (th12 != null) {
                                                s0.a aVar21 = s0.a;
                                                int iK114 = ((k() + n()) * k()) % l();
                                                m();
                                                aVar21.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                                aVar21.d(th12);
                                                b0.i.k(iVar2, str6, th12);
                                            }
                                            iVar2 = iVar7;
                                        }
                                        displayInfo5 = this.u;
                                        str7 = "scaled_density";
                                        dVarF6 = b0.i.f(iVar2, "scaled_density", CollectionsKt.emptyList());
                                        if (dVarF6 == null) {
                                            iVar2.j().add(dVarF6);
                                        } else {
                                            Result.Companion companion211 = Result.Companion;
                                            obj14 = Result.constructor-impl(Boxing.boxFloat(displayInfo5.d().scaledDensity));
                                            th11 = Result.exceptionOrNull-impl(obj14);
                                            if (th11 == null) {
                                                throw th11;
                                            }
                                            int iK115 = ((k() + n()) * k()) % l();
                                            m();
                                            int iK116 = ((k() + n()) * k()) % l();
                                            m();
                                            i9 = 1;
                                            iVar8 = iVar2;
                                            obj13 = Result.constructor-impl(obj14);
                                            if (Result.isSuccess-impl(obj13)) {
                                                if (obj13 == null) {
                                                    b0.i.h(iVar2).put(str7, JsonNull.INSTANCE);
                                                } else if (obj13 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (String) obj13);
                                                } else if (obj13 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Number) obj13);
                                                } else if (obj13 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Boolean) obj13);
                                                } else {
                                                    if (obj13 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj13);
                                                    }
                                                    b0.i.h(iVar2).put(str7, (JsonElement) obj13);
                                                    int iK117 = k();
                                                    int iN20 = (iK117 * (n() + iK117)) % l();
                                                }
                                            }
                                            th14 = Result.exceptionOrNull-impl(obj13);
                                            if (th14 != null) {
                                                s0.a aVar22 = s0.a;
                                                aVar22.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                                aVar22.d(th14);
                                                b0.i.k(iVar2, str7, th14);
                                            }
                                            iVar2 = iVar8;
                                        }
                                        displayInfo6 = this.u;
                                        str8 = "xdpi";
                                        dVarF7 = b0.i.f(iVar2, "xdpi", CollectionsKt.emptyList());
                                        if (dVarF7 != null) {
                                            iVar2.j().add(dVarF7);
                                        } else {
                                            Result.Companion companion212 = Result.Companion;
                                            obj15 = Result.constructor-impl(Boxing.boxFloat(displayInfo6.d().xdpi));
                                            int iK118 = k();
                                            int iN21 = (iK118 * (n() + iK118)) % l();
                                            th13 = Result.exceptionOrNull-impl(obj15);
                                            if (th13 == null) {
                                                throw th13;
                                            }
                                            i5 = 1;
                                            iVar9 = iVar2;
                                            obj16 = Result.constructor-impl(obj15);
                                            if (Result.isSuccess-impl(obj16)) {
                                                if (obj16 == null) {
                                                    jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                    jsonNull7 = JsonNull.INSTANCE;
                                                } else if (obj16 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (String) obj16);
                                                } else if (obj16 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Number) obj16);
                                                } else if (obj16 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Boolean) obj16);
                                                } else {
                                                    if (!(obj16 instanceof JsonElement)) {
                                                        IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                        int iK119 = k();
                                                        int iN110 = (iK119 * (n() + iK119)) % l();
                                                        int iK210 = k();
                                                        int iN111 = (iK210 * (n() + iK210)) % l();
                                                        throw illegalArgumentException2;
                                                    }
                                                    jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                    jsonNull7 = (JsonElement) obj16;
                                                    int iK211 = ((k() + n()) * k()) % l();
                                                    m();
                                                }
                                                jsonObjectBuilderH7.put(str8, jsonNull7);
                                            }
                                            th16 = Result.exceptionOrNull-impl(obj16);
                                            if (th16 != null) {
                                                s0.a aVar110 = s0.a;
                                                aVar110.h("Collection of attribute " + str8 + " failed.", new Object[0]);
                                                aVar110.d(th16);
                                                b0.i.k(iVar2, str8, th16);
                                            }
                                            iVar2 = iVar9;
                                        }
                                        displayInfo7 = this.u;
                                        str9 = "ydpi";
                                        dVarF8 = b0.i.f(iVar2, "ydpi", CollectionsKt.emptyList());
                                        if (dVarF8 == null) {
                                            iVar2.j().add(dVarF8);
                                            int iK212 = ((k() + n()) * k()) % l();
                                            m();
                                            iVar11 = iVar2;
                                        } else {
                                            Result.Companion companion310 = Result.Companion;
                                            int iK213 = k();
                                            int iN112 = (iK213 * (n() + iK213)) % l();
                                            obj18 = Result.constructor-impl(Boxing.boxFloat(displayInfo7.d().ydpi));
                                            th15 = Result.exceptionOrNull-impl(obj18);
                                            if (th15 != null) {
                                                throw th15;
                                            }
                                            i9 = 1;
                                            iVar10 = iVar2;
                                            obj17 = Result.constructor-impl(obj18);
                                            if (Result.isSuccess-impl(obj17)) {
                                                if (obj17 == null) {
                                                    jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                    jsonNull8 = JsonNull.INSTANCE;
                                                } else if (obj17 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (String) obj17);
                                                } else if (obj17 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Number) obj17);
                                                } else if (obj17 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Boolean) obj17);
                                                } else {
                                                    if (!(obj17 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                                                    }
                                                    jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                    jsonNull8 = (JsonElement) obj17;
                                                }
                                                jsonObjectBuilderH8.put(str9, jsonNull8);
                                            }
                                            th18 = Result.exceptionOrNull-impl(obj17);
                                            if (th18 != null) {
                                                s0.a aVar111 = s0.a;
                                                aVar111.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                                aVar111.d(th18);
                                                b0.i.k(iVar2, str9, th18);
                                            }
                                            iVar11 = iVar10;
                                        }
                                        Set of2 = SetsKt.setOf(g.k.a());
                                        gVar2 = this.v;
                                        dVarF9 = b0.i.f(iVar11, "user_interface_style", of2);
                                        if (dVarF9 == null) {
                                            iVar11.j().add(dVarF9);
                                        } else {
                                            Result.Companion companion311 = Result.Companion;
                                            i6 = g.j(gVar2).getResources().getConfiguration().uiMode & 48;
                                            if (i6 == 16) {
                                                str11 = "nightmode_disabled";
                                            } else if (i6 != 32) {
                                                str11 = "nightmode_undefined";
                                            } else {
                                                str11 = "nightmode_enabled";
                                            }
                                            obj19 = Result.constructor-impl(str11);
                                            obj20 = obj19;
                                            th17 = Result.exceptionOrNull-impl(obj20);
                                            if (th17 != null) {
                                                throw th17;
                                            }
                                            str10 = "user_interface_style";
                                            obj21 = Result.constructor-impl(obj20);
                                            if (Result.isSuccess-impl(obj21)) {
                                                if (obj21 == null) {
                                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                    jsonNull9 = JsonNull.INSTANCE;
                                                } else if (obj21 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) obj21);
                                                } else if (obj21 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) obj21);
                                                } else if (obj21 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) obj21);
                                                } else {
                                                    if (obj21 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj21);
                                                    }
                                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                    jsonNull9 = (JsonElement) obj21;
                                                }
                                                jsonObjectBuilderH9.put(str10, jsonNull9);
                                            }
                                            th19 = Result.exceptionOrNull-impl(obj21);
                                            if (th19 != null) {
                                                s0.a aVar112 = s0.a;
                                                aVar112.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                                aVar112.d(th19);
                                                b0.i.k(iVar11, str10, th19);
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    } catch (Throwable th53) {
                                        th = th53;
                                        Result.Companion companion40 = Result.Companion;
                                        obj23 = Result.constructor-impl(ResultKt.createFailure(th));
                                    }
                                    break;
                                case 2:
                                    i8 = this.r;
                                    Throwable th54 = (Throwable) this.q;
                                    iVar2 = (b0.i) this.p;
                                    str14 = (String) this.o;
                                    iVar13 = (b0.i) this.t;
                                    try {
                                        try {
                                            ResultKt.throwOnFailure(obj);
                                            int iK33 = k();
                                            int iN22 = (iK33 * (n() + iK33)) % l();
                                            obj24 = Result.constructor-impl(obj);
                                            break;
                                        } catch (Throwable th55) {
                                            Result.Companion companion41 = Result.Companion;
                                            obj24 = Result.constructor-impl(ResultKt.createFailure(th55));
                                        }
                                        Throwable th56 = Result.exceptionOrNull-impl(obj24);
                                        if (th56 != null) {
                                            s0.a aVar23 = s0.a;
                                            aVar23.h("Fallback for attribute " + str14 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                            aVar23.d(th56);
                                            throw th54;
                                        }
                                        obj25 = Result.constructor-impl(obj24);
                                        if (Result.isSuccess-impl(obj25)) {
                                            if (obj25 == null) {
                                                jsonObjectBuilderH11 = b0.i.h(iVar2);
                                                jsonNull11 = JsonNull.INSTANCE;
                                            } else if (obj25 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str14, (String) obj25);
                                            } else if (obj25 instanceof Number) {
                                                JsonObjectBuilder jsonObjectBuilderH16 = b0.i.h(iVar2);
                                                int iK214 = k();
                                                int iN113 = (iK214 * (n() + iK214)) % l();
                                                int iK215 = k();
                                                int iN114 = (iK215 * (n() + iK215)) % l();
                                                JsonElementBuildersKt.put(jsonObjectBuilderH16, str14, (Number) obj25);
                                                int iK216 = ((k() + n()) * k()) % l();
                                                m();
                                            } else if (obj25 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str14, (Boolean) obj25);
                                            } else {
                                                if (!(obj25 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj25);
                                                }
                                                jsonObjectBuilderH11 = b0.i.h(iVar2);
                                                jsonNull11 = (JsonElement) obj25;
                                            }
                                            jsonObjectBuilderH11.put(str14, jsonNull11);
                                        }
                                        th23 = Result.exceptionOrNull-impl(obj25);
                                        if (th23 != null) {
                                            int iK34 = ((k() + n()) * k()) % l();
                                            m();
                                            s0.a aVar113 = s0.a;
                                            String str17 = "Collection of attribute " + str14 + " failed.";
                                            iK = k();
                                            iN = n();
                                            int iK35 = k();
                                            int iN115 = (iK35 * (n() + iK35)) % l();
                                            if (((iK + iN) * k()) % l() != m()) {
                                                int iK36 = ((k() + n()) * k()) % l();
                                                m();
                                            }
                                            aVar113.h(str17, new Object[0]);
                                            aVar113.d(th23);
                                            b0.i.k(iVar2, str14, th23);
                                            int iK1110 = k();
                                            int iK1111 = ((k() + n()) * k()) % l();
                                            m();
                                            int iN116 = (iK1110 * (n() + iK1110)) % l();
                                        }
                                        iVar2 = iVar13;
                                        displayInfo9 = this.u;
                                        str = "bounds_width";
                                        dVarF11 = b0.i.f(iVar2, "bounds_width", CollectionsKt.emptyList());
                                        if (dVarF11 == null) {
                                            iVar2.j().add(dVarF11);
                                        } else {
                                            Result.Companion companion312 = Result.Companion;
                                            obj26 = Result.constructor-impl(Boxing.boxInt(displayInfo9.d().heightPixels));
                                            th22 = Result.exceptionOrNull-impl(obj26);
                                            if (th22 != null) {
                                                throw th22;
                                            }
                                            i9 = 1;
                                            iVar = iVar2;
                                            obj2 = Result.constructor-impl(obj26);
                                            if (Result.isSuccess-impl(obj2)) {
                                                if (obj2 == null) {
                                                    jsonObjectBuilderH = b0.i.h(iVar2);
                                                    jsonNull = JsonNull.INSTANCE;
                                                } else if (obj2 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str, (String) obj2);
                                                } else if (obj2 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str, (Number) obj2);
                                                } else if (obj2 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str, (Boolean) obj2);
                                                } else {
                                                    if (obj2 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj2);
                                                    }
                                                    jsonObjectBuilderH = b0.i.h(iVar2);
                                                    jsonNull = (JsonElement) obj2;
                                                }
                                                jsonObjectBuilderH.put(str, jsonNull);
                                            }
                                            th2 = Result.exceptionOrNull-impl(obj2);
                                            if (th2 != null) {
                                                s0.a aVar114 = s0.a;
                                                aVar114.h("Collection of attribute " + str + " failed.", new Object[0]);
                                                aVar114.d(th2);
                                                b0.i.k(iVar2, str, th2);
                                            }
                                            iVar2 = iVar;
                                        }
                                        int iK1112 = k();
                                        int iN117 = (iK1112 * (n() + iK1112)) % l();
                                        gVar = this.v;
                                        displayInfo = this.u;
                                        str2 = "size_height";
                                        dVarF = b0.i.f(iVar2, "size_height", CollectionsKt.emptyList());
                                        if (dVarF != null) {
                                            iVar2.j().add(dVarF);
                                        } else {
                                            Result.Companion companion114 = Result.Companion;
                                            typedArrayObtainStyledAttributes = g.j(gVar).obtainStyledAttributes(new int[]{R.attr.actionBarSize});
                                            dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
                                            typedArrayObtainStyledAttributes.recycle();
                                            if (dimensionPixelSize > 0) {
                                                numBoxInt = Boxing.boxInt(displayInfo.d().heightPixels - dimensionPixelSize);
                                            } else {
                                                numBoxInt = Boxing.boxInt(displayInfo.d().heightPixels);
                                            }
                                            obj3 = Result.constructor-impl(numBoxInt);
                                            th = Result.exceptionOrNull-impl(obj3);
                                            if (th == null) {
                                                throw th;
                                            }
                                            i = 1;
                                            iVar3 = iVar2;
                                            obj4 = Result.constructor-impl(obj3);
                                            if (Result.isSuccess-impl(obj4)) {
                                                if (obj4 == null) {
                                                    jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                    jsonNull2 = JsonNull.INSTANCE;
                                                } else if (obj4 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (String) obj4);
                                                } else if (obj4 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Number) obj4);
                                                } else if (obj4 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Boolean) obj4);
                                                } else {
                                                    if (!(obj4 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj4);
                                                    }
                                                    jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                    jsonNull2 = (JsonElement) obj4;
                                                }
                                                jsonObjectBuilderH2.put(str2, jsonNull2);
                                            }
                                            th4 = Result.exceptionOrNull-impl(obj4);
                                            if (th4 != null) {
                                                s0.a aVar115 = s0.a;
                                                aVar115.h("Collection of attribute " + str2 + " failed.", new Object[0]);
                                                aVar115.d(th4);
                                                b0.i.k(iVar2, str2, th4);
                                            }
                                            iVar2 = iVar3;
                                        }
                                        displayInfo2 = this.u;
                                        str3 = "size_width";
                                        dVarF2 = b0.i.f(iVar2, "size_width", CollectionsKt.emptyList());
                                        if (dVarF2 == null) {
                                            iVar2.j().add(dVarF2);
                                        } else {
                                            Result.Companion companion115 = Result.Companion;
                                            obj5 = Result.constructor-impl(Boxing.boxInt(displayInfo2.d().widthPixels));
                                            th3 = Result.exceptionOrNull-impl(obj5);
                                            if (th3 != null) {
                                                throw th3;
                                            }
                                            i2 = 1;
                                            iVar4 = iVar2;
                                            obj6 = Result.constructor-impl(obj5);
                                            if (Result.isSuccess-impl(obj6)) {
                                                if (obj6 == null) {
                                                    jsonObjectBuilderH3 = b0.i.h(iVar2);
                                                    jsonNull3 = JsonNull.INSTANCE;
                                                } else if (obj6 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (String) obj6);
                                                } else if (obj6 instanceof Number) {
                                                    JsonObjectBuilder jsonObjectBuilderH17 = b0.i.h(iVar2);
                                                    int iK1113 = ((k() + n()) * k()) % l();
                                                    m();
                                                    JsonElementBuildersKt.put(jsonObjectBuilderH17, str3, (Number) obj6);
                                                } else if (obj6 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Boolean) obj6);
                                                } else {
                                                    if (obj6 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj6);
                                                    }
                                                    jsonObjectBuilderH3 = b0.i.h(iVar2);
                                                    jsonNull3 = (JsonElement) obj6;
                                                }
                                                jsonObjectBuilderH3.put(str3, jsonNull3);
                                            }
                                            th6 = Result.exceptionOrNull-impl(obj6);
                                            if (th6 != null) {
                                                s0.a aVar116 = s0.a;
                                                aVar116.h("Collection of attribute " + str3 + " failed.", new Object[0]);
                                                aVar116.d(th6);
                                                b0.i.k(iVar2, str3, th6);
                                            }
                                            iVar2 = iVar4;
                                        }
                                        str4 = "color_depth";
                                        dVarF3 = b0.i.f(iVar2, "color_depth", CollectionsKt.emptyList());
                                        if (dVarF3 == null) {
                                            iVar2.j().add(dVarF3);
                                        } else {
                                            Result.Companion companion116 = Result.Companion;
                                            obj8 = Result.constructor-impl(Boxing.boxInt(1));
                                            th5 = Result.exceptionOrNull-impl(obj8);
                                            if (th5 == null) {
                                                throw th5;
                                            }
                                            i9 = 1;
                                            iVar5 = iVar2;
                                            obj7 = Result.constructor-impl(obj8);
                                            if (Result.isSuccess-impl(obj7)) {
                                                if (obj7 == null) {
                                                    jsonObjectBuilderH4 = b0.i.h(iVar2);
                                                    jsonNull4 = JsonNull.INSTANCE;
                                                } else if (obj7 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (String) obj7);
                                                } else if (obj7 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Number) obj7);
                                                } else if (obj7 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Boolean) obj7);
                                                } else {
                                                    if (obj7 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj7);
                                                    }
                                                    jsonObjectBuilderH4 = b0.i.h(iVar2);
                                                    jsonNull4 = (JsonElement) obj7;
                                                }
                                                jsonObjectBuilderH4.put(str4, jsonNull4);
                                            }
                                            th8 = Result.exceptionOrNull-impl(obj7);
                                            if (th8 != null) {
                                                s0.a aVar117 = s0.a;
                                                aVar117.h("Collection of attribute " + str4 + " failed.", new Object[0]);
                                                aVar117.d(th8);
                                                b0.i.k(iVar2, str4, th8);
                                            }
                                            iVar2 = iVar5;
                                        }
                                        displayInfo3 = this.u;
                                        str5 = "density";
                                        dVarF4 = b0.i.f(iVar2, "density", CollectionsKt.emptyList());
                                        if (dVarF4 == null) {
                                            iVar2.j().add(dVarF4);
                                        } else {
                                            Result.Companion companion117 = Result.Companion;
                                            obj9 = Result.constructor-impl(Boxing.boxInt(displayInfo3.d().densityDpi));
                                            th7 = Result.exceptionOrNull-impl(obj9);
                                            if (th7 == null) {
                                                throw th7;
                                            }
                                            i3 = 1;
                                            iVar6 = iVar2;
                                            obj10 = Result.constructor-impl(obj9);
                                            if (Result.isSuccess-impl(obj10)) {
                                                if (obj10 == null) {
                                                    jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                    jsonNull5 = JsonNull.INSTANCE;
                                                } else if (obj10 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (String) obj10);
                                                } else if (obj10 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Number) obj10);
                                                } else if (obj10 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Boolean) obj10);
                                                } else {
                                                    if (!(obj10 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj10);
                                                    }
                                                    jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                    jsonNull5 = (JsonElement) obj10;
                                                }
                                                jsonObjectBuilderH5.put(str5, jsonNull5);
                                            }
                                            th10 = Result.exceptionOrNull-impl(obj10);
                                            if (th10 != null) {
                                                s0.a aVar24 = s0.a;
                                                aVar24.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                                                aVar24.d(th10);
                                                b0.i.k(iVar2, str5, th10);
                                            }
                                            iVar2 = iVar6;
                                        }
                                        displayInfo4 = this.u;
                                        str6 = "density_dpi";
                                        dVarF5 = b0.i.f(iVar2, "density_dpi", CollectionsKt.emptyList());
                                        if (dVarF5 == null) {
                                            iVar2.j().add(dVarF5);
                                        } else {
                                            Result.Companion companion213 = Result.Companion;
                                            obj11 = Result.constructor-impl(Boxing.boxFloat(displayInfo4.d().density));
                                            th9 = Result.exceptionOrNull-impl(obj11);
                                            if (th9 != null) {
                                                throw th9;
                                            }
                                            i4 = 1;
                                            iVar7 = iVar2;
                                            obj12 = Result.constructor-impl(obj11);
                                            if (Result.isSuccess-impl(obj12)) {
                                                if (obj12 == null) {
                                                    jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                    jsonNull6 = JsonNull.INSTANCE;
                                                } else if (obj12 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (String) obj12);
                                                } else if (obj12 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Number) obj12);
                                                } else if (obj12 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Boolean) obj12);
                                                } else {
                                                    if (obj12 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj12);
                                                    }
                                                    jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                    jsonNull6 = (JsonElement) obj12;
                                                }
                                                jsonObjectBuilderH6.put(str6, jsonNull6);
                                            }
                                            th12 = Result.exceptionOrNull-impl(obj12);
                                            if (th12 != null) {
                                                s0.a aVar25 = s0.a;
                                                int iK1114 = ((k() + n()) * k()) % l();
                                                m();
                                                aVar25.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                                aVar25.d(th12);
                                                b0.i.k(iVar2, str6, th12);
                                            }
                                            iVar2 = iVar7;
                                        }
                                        displayInfo5 = this.u;
                                        str7 = "scaled_density";
                                        dVarF6 = b0.i.f(iVar2, "scaled_density", CollectionsKt.emptyList());
                                        if (dVarF6 == null) {
                                            iVar2.j().add(dVarF6);
                                        } else {
                                            Result.Companion companion214 = Result.Companion;
                                            obj14 = Result.constructor-impl(Boxing.boxFloat(displayInfo5.d().scaledDensity));
                                            th11 = Result.exceptionOrNull-impl(obj14);
                                            if (th11 == null) {
                                                throw th11;
                                            }
                                            int iK1115 = ((k() + n()) * k()) % l();
                                            m();
                                            int iK1116 = ((k() + n()) * k()) % l();
                                            m();
                                            i9 = 1;
                                            iVar8 = iVar2;
                                            obj13 = Result.constructor-impl(obj14);
                                            if (Result.isSuccess-impl(obj13)) {
                                                if (obj13 == null) {
                                                    b0.i.h(iVar2).put(str7, JsonNull.INSTANCE);
                                                } else if (obj13 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (String) obj13);
                                                } else if (obj13 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Number) obj13);
                                                } else if (obj13 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Boolean) obj13);
                                                } else {
                                                    if (obj13 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj13);
                                                    }
                                                    b0.i.h(iVar2).put(str7, (JsonElement) obj13);
                                                    int iK1117 = k();
                                                    int iN23 = (iK1117 * (n() + iK1117)) % l();
                                                }
                                            }
                                            th14 = Result.exceptionOrNull-impl(obj13);
                                            if (th14 != null) {
                                                s0.a aVar26 = s0.a;
                                                aVar26.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                                aVar26.d(th14);
                                                b0.i.k(iVar2, str7, th14);
                                            }
                                            iVar2 = iVar8;
                                        }
                                        displayInfo6 = this.u;
                                        str8 = "xdpi";
                                        dVarF7 = b0.i.f(iVar2, "xdpi", CollectionsKt.emptyList());
                                        if (dVarF7 != null) {
                                            iVar2.j().add(dVarF7);
                                        } else {
                                            Result.Companion companion215 = Result.Companion;
                                            obj15 = Result.constructor-impl(Boxing.boxFloat(displayInfo6.d().xdpi));
                                            int iK1118 = k();
                                            int iN24 = (iK1118 * (n() + iK1118)) % l();
                                            th13 = Result.exceptionOrNull-impl(obj15);
                                            if (th13 == null) {
                                                throw th13;
                                            }
                                            i5 = 1;
                                            iVar9 = iVar2;
                                            obj16 = Result.constructor-impl(obj15);
                                            if (Result.isSuccess-impl(obj16)) {
                                                if (obj16 == null) {
                                                    jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                    jsonNull7 = JsonNull.INSTANCE;
                                                } else if (obj16 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (String) obj16);
                                                } else if (obj16 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Number) obj16);
                                                } else if (obj16 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Boolean) obj16);
                                                } else {
                                                    if (!(obj16 instanceof JsonElement)) {
                                                        IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                        int iK1119 = k();
                                                        int iN118 = (iK1119 * (n() + iK1119)) % l();
                                                        int iK217 = k();
                                                        int iN119 = (iK217 * (n() + iK217)) % l();
                                                        throw illegalArgumentException3;
                                                    }
                                                    jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                    jsonNull7 = (JsonElement) obj16;
                                                    int iK218 = ((k() + n()) * k()) % l();
                                                    m();
                                                }
                                                jsonObjectBuilderH7.put(str8, jsonNull7);
                                            }
                                            th16 = Result.exceptionOrNull-impl(obj16);
                                            if (th16 != null) {
                                                s0.a aVar118 = s0.a;
                                                aVar118.h("Collection of attribute " + str8 + " failed.", new Object[0]);
                                                aVar118.d(th16);
                                                b0.i.k(iVar2, str8, th16);
                                            }
                                            iVar2 = iVar9;
                                        }
                                        displayInfo7 = this.u;
                                        str9 = "ydpi";
                                        dVarF8 = b0.i.f(iVar2, "ydpi", CollectionsKt.emptyList());
                                        if (dVarF8 == null) {
                                            iVar2.j().add(dVarF8);
                                            int iK219 = ((k() + n()) * k()) % l();
                                            m();
                                            iVar11 = iVar2;
                                        } else {
                                            Result.Companion companion313 = Result.Companion;
                                            int iK2110 = k();
                                            int iN1110 = (iK2110 * (n() + iK2110)) % l();
                                            obj18 = Result.constructor-impl(Boxing.boxFloat(displayInfo7.d().ydpi));
                                            th15 = Result.exceptionOrNull-impl(obj18);
                                            if (th15 != null) {
                                                throw th15;
                                            }
                                            i9 = 1;
                                            iVar10 = iVar2;
                                            obj17 = Result.constructor-impl(obj18);
                                            if (Result.isSuccess-impl(obj17)) {
                                                if (obj17 == null) {
                                                    jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                    jsonNull8 = JsonNull.INSTANCE;
                                                } else if (obj17 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (String) obj17);
                                                } else if (obj17 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Number) obj17);
                                                } else if (obj17 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Boolean) obj17);
                                                } else {
                                                    if (!(obj17 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                                                    }
                                                    jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                    jsonNull8 = (JsonElement) obj17;
                                                }
                                                jsonObjectBuilderH8.put(str9, jsonNull8);
                                            }
                                            th18 = Result.exceptionOrNull-impl(obj17);
                                            if (th18 != null) {
                                                s0.a aVar119 = s0.a;
                                                aVar119.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                                aVar119.d(th18);
                                                b0.i.k(iVar2, str9, th18);
                                            }
                                            iVar11 = iVar10;
                                        }
                                        Set of3 = SetsKt.setOf(g.k.a());
                                        gVar2 = this.v;
                                        dVarF9 = b0.i.f(iVar11, "user_interface_style", of3);
                                        if (dVarF9 == null) {
                                            iVar11.j().add(dVarF9);
                                        } else {
                                            Result.Companion companion314 = Result.Companion;
                                            i6 = g.j(gVar2).getResources().getConfiguration().uiMode & 48;
                                            if (i6 == 16) {
                                                str11 = "nightmode_disabled";
                                            } else if (i6 != 32) {
                                                str11 = "nightmode_undefined";
                                            } else {
                                                str11 = "nightmode_enabled";
                                            }
                                            obj19 = Result.constructor-impl(str11);
                                            obj20 = obj19;
                                            th17 = Result.exceptionOrNull-impl(obj20);
                                            if (th17 != null) {
                                                throw th17;
                                            }
                                            str10 = "user_interface_style";
                                            obj21 = Result.constructor-impl(obj20);
                                            if (Result.isSuccess-impl(obj21)) {
                                                if (obj21 == null) {
                                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                    jsonNull9 = JsonNull.INSTANCE;
                                                } else if (obj21 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) obj21);
                                                } else if (obj21 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) obj21);
                                                } else if (obj21 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) obj21);
                                                } else {
                                                    if (obj21 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj21);
                                                    }
                                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                    jsonNull9 = (JsonElement) obj21;
                                                }
                                                jsonObjectBuilderH9.put(str10, jsonNull9);
                                            }
                                            th19 = Result.exceptionOrNull-impl(obj21);
                                            if (th19 != null) {
                                                s0.a aVar1110 = s0.a;
                                                aVar1110.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                                aVar1110.d(th19);
                                                b0.i.k(iVar11, str10, th19);
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    } catch (Throwable th57) {
                                        th = th57;
                                        Result.Companion companion42 = Result.Companion;
                                        obj25 = Result.constructor-impl(ResultKt.createFailure(th));
                                    }
                                    break;
                                case 3:
                                    i9 = this.r;
                                    Throwable th58 = (Throwable) this.q;
                                    iVar2 = (b0.i) this.p;
                                    str = (String) this.o;
                                    iVar = (b0.i) this.t;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        obj26 = Result.constructor-impl(obj);
                                        break;
                                    } catch (Throwable th59) {
                                        Result.Companion companion43 = Result.Companion;
                                        obj26 = Result.constructor-impl(ResultKt.createFailure(th59));
                                    }
                                    Throwable th60 = Result.exceptionOrNull-impl(obj26);
                                    if (th60 != null) {
                                        s0.a aVar27 = s0.a;
                                        aVar27.h("Fallback for attribute " + str + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                        aVar27.d(th60);
                                        throw th58;
                                    }
                                    obj2 = Result.constructor-impl(obj26);
                                    if (Result.isSuccess-impl(obj2)) {
                                        if (obj2 == null) {
                                            jsonObjectBuilderH = b0.i.h(iVar2);
                                            jsonNull = JsonNull.INSTANCE;
                                        } else if (obj2 instanceof String) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str, (String) obj2);
                                        } else if (obj2 instanceof Number) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str, (Number) obj2);
                                        } else if (obj2 instanceof Boolean) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str, (Boolean) obj2);
                                        } else {
                                            if (obj2 instanceof JsonElement) {
                                                throw new IllegalArgumentException("The following value is of an unsupported type: " + obj2);
                                            }
                                            jsonObjectBuilderH = b0.i.h(iVar2);
                                            jsonNull = (JsonElement) obj2;
                                        }
                                        jsonObjectBuilderH.put(str, jsonNull);
                                    }
                                    th2 = Result.exceptionOrNull-impl(obj2);
                                    if (th2 != null) {
                                        s0.a aVar1111 = s0.a;
                                        aVar1111.h("Collection of attribute " + str + " failed.", new Object[0]);
                                        aVar1111.d(th2);
                                        b0.i.k(iVar2, str, th2);
                                    }
                                    iVar2 = iVar;
                                    int iK11110 = k();
                                    int iN1111 = (iK11110 * (n() + iK11110)) % l();
                                    gVar = this.v;
                                    displayInfo = this.u;
                                    str2 = "size_height";
                                    dVarF = b0.i.f(iVar2, "size_height", CollectionsKt.emptyList());
                                    if (dVarF != null) {
                                        iVar2.j().add(dVarF);
                                    } else {
                                        Result.Companion companion118 = Result.Companion;
                                        typedArrayObtainStyledAttributes = g.j(gVar).obtainStyledAttributes(new int[]{R.attr.actionBarSize});
                                        dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
                                        typedArrayObtainStyledAttributes.recycle();
                                        if (dimensionPixelSize > 0) {
                                            numBoxInt = Boxing.boxInt(displayInfo.d().heightPixels - dimensionPixelSize);
                                        } else {
                                            numBoxInt = Boxing.boxInt(displayInfo.d().heightPixels);
                                        }
                                        obj3 = Result.constructor-impl(numBoxInt);
                                        th = Result.exceptionOrNull-impl(obj3);
                                        if (th == null) {
                                            throw th;
                                        }
                                        i = 1;
                                        iVar3 = iVar2;
                                        obj4 = Result.constructor-impl(obj3);
                                        if (Result.isSuccess-impl(obj4)) {
                                            if (obj4 == null) {
                                                jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                jsonNull2 = JsonNull.INSTANCE;
                                            } else if (obj4 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (String) obj4);
                                            } else if (obj4 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Number) obj4);
                                            } else if (obj4 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Boolean) obj4);
                                            } else {
                                                if (!(obj4 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj4);
                                                }
                                                jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                jsonNull2 = (JsonElement) obj4;
                                            }
                                            jsonObjectBuilderH2.put(str2, jsonNull2);
                                        }
                                        th4 = Result.exceptionOrNull-impl(obj4);
                                        if (th4 != null) {
                                            s0.a aVar1112 = s0.a;
                                            aVar1112.h("Collection of attribute " + str2 + " failed.", new Object[0]);
                                            aVar1112.d(th4);
                                            b0.i.k(iVar2, str2, th4);
                                        }
                                        iVar2 = iVar3;
                                    }
                                    displayInfo2 = this.u;
                                    str3 = "size_width";
                                    dVarF2 = b0.i.f(iVar2, "size_width", CollectionsKt.emptyList());
                                    if (dVarF2 == null) {
                                        iVar2.j().add(dVarF2);
                                    } else {
                                        Result.Companion companion119 = Result.Companion;
                                        obj5 = Result.constructor-impl(Boxing.boxInt(displayInfo2.d().widthPixels));
                                        th3 = Result.exceptionOrNull-impl(obj5);
                                        if (th3 != null) {
                                            throw th3;
                                        }
                                        i2 = 1;
                                        iVar4 = iVar2;
                                        obj6 = Result.constructor-impl(obj5);
                                        if (Result.isSuccess-impl(obj6)) {
                                            if (obj6 == null) {
                                                jsonObjectBuilderH3 = b0.i.h(iVar2);
                                                jsonNull3 = JsonNull.INSTANCE;
                                            } else if (obj6 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (String) obj6);
                                            } else if (obj6 instanceof Number) {
                                                JsonObjectBuilder jsonObjectBuilderH18 = b0.i.h(iVar2);
                                                int iK11111 = ((k() + n()) * k()) % l();
                                                m();
                                                JsonElementBuildersKt.put(jsonObjectBuilderH18, str3, (Number) obj6);
                                            } else if (obj6 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Boolean) obj6);
                                            } else {
                                                if (obj6 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj6);
                                                }
                                                jsonObjectBuilderH3 = b0.i.h(iVar2);
                                                jsonNull3 = (JsonElement) obj6;
                                            }
                                            jsonObjectBuilderH3.put(str3, jsonNull3);
                                        }
                                        th6 = Result.exceptionOrNull-impl(obj6);
                                        if (th6 != null) {
                                            s0.a aVar1113 = s0.a;
                                            aVar1113.h("Collection of attribute " + str3 + " failed.", new Object[0]);
                                            aVar1113.d(th6);
                                            b0.i.k(iVar2, str3, th6);
                                        }
                                        iVar2 = iVar4;
                                    }
                                    str4 = "color_depth";
                                    dVarF3 = b0.i.f(iVar2, "color_depth", CollectionsKt.emptyList());
                                    if (dVarF3 == null) {
                                        iVar2.j().add(dVarF3);
                                    } else {
                                        Result.Companion companion1110 = Result.Companion;
                                        obj8 = Result.constructor-impl(Boxing.boxInt(1));
                                        th5 = Result.exceptionOrNull-impl(obj8);
                                        if (th5 == null) {
                                            throw th5;
                                        }
                                        i9 = 1;
                                        iVar5 = iVar2;
                                        obj7 = Result.constructor-impl(obj8);
                                        if (Result.isSuccess-impl(obj7)) {
                                            if (obj7 == null) {
                                                jsonObjectBuilderH4 = b0.i.h(iVar2);
                                                jsonNull4 = JsonNull.INSTANCE;
                                            } else if (obj7 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (String) obj7);
                                            } else if (obj7 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Number) obj7);
                                            } else if (obj7 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Boolean) obj7);
                                            } else {
                                                if (obj7 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj7);
                                                }
                                                jsonObjectBuilderH4 = b0.i.h(iVar2);
                                                jsonNull4 = (JsonElement) obj7;
                                            }
                                            jsonObjectBuilderH4.put(str4, jsonNull4);
                                        }
                                        th8 = Result.exceptionOrNull-impl(obj7);
                                        if (th8 != null) {
                                            s0.a aVar1114 = s0.a;
                                            aVar1114.h("Collection of attribute " + str4 + " failed.", new Object[0]);
                                            aVar1114.d(th8);
                                            b0.i.k(iVar2, str4, th8);
                                        }
                                        iVar2 = iVar5;
                                    }
                                    displayInfo3 = this.u;
                                    str5 = "density";
                                    dVarF4 = b0.i.f(iVar2, "density", CollectionsKt.emptyList());
                                    if (dVarF4 == null) {
                                        iVar2.j().add(dVarF4);
                                    } else {
                                        Result.Companion companion1111 = Result.Companion;
                                        obj9 = Result.constructor-impl(Boxing.boxInt(displayInfo3.d().densityDpi));
                                        th7 = Result.exceptionOrNull-impl(obj9);
                                        if (th7 == null) {
                                            throw th7;
                                        }
                                        i3 = 1;
                                        iVar6 = iVar2;
                                        obj10 = Result.constructor-impl(obj9);
                                        if (Result.isSuccess-impl(obj10)) {
                                            if (obj10 == null) {
                                                jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                jsonNull5 = JsonNull.INSTANCE;
                                            } else if (obj10 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (String) obj10);
                                            } else if (obj10 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Number) obj10);
                                            } else if (obj10 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Boolean) obj10);
                                            } else {
                                                if (!(obj10 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj10);
                                                }
                                                jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                jsonNull5 = (JsonElement) obj10;
                                            }
                                            jsonObjectBuilderH5.put(str5, jsonNull5);
                                        }
                                        th10 = Result.exceptionOrNull-impl(obj10);
                                        if (th10 != null) {
                                            s0.a aVar28 = s0.a;
                                            aVar28.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                                            aVar28.d(th10);
                                            b0.i.k(iVar2, str5, th10);
                                        }
                                        iVar2 = iVar6;
                                    }
                                    displayInfo4 = this.u;
                                    str6 = "density_dpi";
                                    dVarF5 = b0.i.f(iVar2, "density_dpi", CollectionsKt.emptyList());
                                    if (dVarF5 == null) {
                                        iVar2.j().add(dVarF5);
                                    } else {
                                        Result.Companion companion216 = Result.Companion;
                                        obj11 = Result.constructor-impl(Boxing.boxFloat(displayInfo4.d().density));
                                        th9 = Result.exceptionOrNull-impl(obj11);
                                        if (th9 != null) {
                                            throw th9;
                                        }
                                        i4 = 1;
                                        iVar7 = iVar2;
                                        obj12 = Result.constructor-impl(obj11);
                                        if (Result.isSuccess-impl(obj12)) {
                                            if (obj12 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                jsonNull6 = JsonNull.INSTANCE;
                                            } else if (obj12 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (String) obj12);
                                            } else if (obj12 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Number) obj12);
                                            } else if (obj12 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Boolean) obj12);
                                            } else {
                                                if (obj12 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj12);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                jsonNull6 = (JsonElement) obj12;
                                            }
                                            jsonObjectBuilderH6.put(str6, jsonNull6);
                                        }
                                        th12 = Result.exceptionOrNull-impl(obj12);
                                        if (th12 != null) {
                                            s0.a aVar29 = s0.a;
                                            int iK11112 = ((k() + n()) * k()) % l();
                                            m();
                                            aVar29.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                            aVar29.d(th12);
                                            b0.i.k(iVar2, str6, th12);
                                        }
                                        iVar2 = iVar7;
                                    }
                                    displayInfo5 = this.u;
                                    str7 = "scaled_density";
                                    dVarF6 = b0.i.f(iVar2, "scaled_density", CollectionsKt.emptyList());
                                    if (dVarF6 == null) {
                                        iVar2.j().add(dVarF6);
                                    } else {
                                        Result.Companion companion217 = Result.Companion;
                                        obj14 = Result.constructor-impl(Boxing.boxFloat(displayInfo5.d().scaledDensity));
                                        th11 = Result.exceptionOrNull-impl(obj14);
                                        if (th11 == null) {
                                            throw th11;
                                        }
                                        int iK11113 = ((k() + n()) * k()) % l();
                                        m();
                                        int iK11114 = ((k() + n()) * k()) % l();
                                        m();
                                        i9 = 1;
                                        iVar8 = iVar2;
                                        obj13 = Result.constructor-impl(obj14);
                                        if (Result.isSuccess-impl(obj13)) {
                                            if (obj13 == null) {
                                                b0.i.h(iVar2).put(str7, JsonNull.INSTANCE);
                                            } else if (obj13 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (String) obj13);
                                            } else if (obj13 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Number) obj13);
                                            } else if (obj13 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Boolean) obj13);
                                            } else {
                                                if (obj13 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj13);
                                                }
                                                b0.i.h(iVar2).put(str7, (JsonElement) obj13);
                                                int iK11115 = k();
                                                int iN25 = (iK11115 * (n() + iK11115)) % l();
                                            }
                                        }
                                        th14 = Result.exceptionOrNull-impl(obj13);
                                        if (th14 != null) {
                                            s0.a aVar210 = s0.a;
                                            aVar210.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                            aVar210.d(th14);
                                            b0.i.k(iVar2, str7, th14);
                                        }
                                        iVar2 = iVar8;
                                    }
                                    displayInfo6 = this.u;
                                    str8 = "xdpi";
                                    dVarF7 = b0.i.f(iVar2, "xdpi", CollectionsKt.emptyList());
                                    if (dVarF7 != null) {
                                        iVar2.j().add(dVarF7);
                                    } else {
                                        Result.Companion companion218 = Result.Companion;
                                        obj15 = Result.constructor-impl(Boxing.boxFloat(displayInfo6.d().xdpi));
                                        int iK11116 = k();
                                        int iN26 = (iK11116 * (n() + iK11116)) % l();
                                        th13 = Result.exceptionOrNull-impl(obj15);
                                        if (th13 == null) {
                                            throw th13;
                                        }
                                        i5 = 1;
                                        iVar9 = iVar2;
                                        obj16 = Result.constructor-impl(obj15);
                                        if (Result.isSuccess-impl(obj16)) {
                                            if (obj16 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                jsonNull7 = JsonNull.INSTANCE;
                                            } else if (obj16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (String) obj16);
                                            } else if (obj16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Number) obj16);
                                            } else if (obj16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Boolean) obj16);
                                            } else {
                                                if (!(obj16 instanceof JsonElement)) {
                                                    IllegalArgumentException illegalArgumentException4 = new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                    int iK11117 = k();
                                                    int iN1112 = (iK11117 * (n() + iK11117)) % l();
                                                    int iK2111 = k();
                                                    int iN1113 = (iK2111 * (n() + iK2111)) % l();
                                                    throw illegalArgumentException4;
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                jsonNull7 = (JsonElement) obj16;
                                                int iK2112 = ((k() + n()) * k()) % l();
                                                m();
                                            }
                                            jsonObjectBuilderH7.put(str8, jsonNull7);
                                        }
                                        th16 = Result.exceptionOrNull-impl(obj16);
                                        if (th16 != null) {
                                            s0.a aVar1115 = s0.a;
                                            aVar1115.h("Collection of attribute " + str8 + " failed.", new Object[0]);
                                            aVar1115.d(th16);
                                            b0.i.k(iVar2, str8, th16);
                                        }
                                        iVar2 = iVar9;
                                    }
                                    displayInfo7 = this.u;
                                    str9 = "ydpi";
                                    dVarF8 = b0.i.f(iVar2, "ydpi", CollectionsKt.emptyList());
                                    if (dVarF8 == null) {
                                        iVar2.j().add(dVarF8);
                                        int iK2113 = ((k() + n()) * k()) % l();
                                        m();
                                        iVar11 = iVar2;
                                    } else {
                                        Result.Companion companion315 = Result.Companion;
                                        int iK2114 = k();
                                        int iN1114 = (iK2114 * (n() + iK2114)) % l();
                                        obj18 = Result.constructor-impl(Boxing.boxFloat(displayInfo7.d().ydpi));
                                        th15 = Result.exceptionOrNull-impl(obj18);
                                        if (th15 != null) {
                                            throw th15;
                                        }
                                        i9 = 1;
                                        iVar10 = iVar2;
                                        obj17 = Result.constructor-impl(obj18);
                                        if (Result.isSuccess-impl(obj17)) {
                                            if (obj17 == null) {
                                                jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                jsonNull8 = JsonNull.INSTANCE;
                                            } else if (obj17 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (String) obj17);
                                            } else if (obj17 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Number) obj17);
                                            } else if (obj17 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Boolean) obj17);
                                            } else {
                                                if (!(obj17 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                                                }
                                                jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                jsonNull8 = (JsonElement) obj17;
                                            }
                                            jsonObjectBuilderH8.put(str9, jsonNull8);
                                        }
                                        th18 = Result.exceptionOrNull-impl(obj17);
                                        if (th18 != null) {
                                            s0.a aVar1116 = s0.a;
                                            aVar1116.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar1116.d(th18);
                                            b0.i.k(iVar2, str9, th18);
                                        }
                                        iVar11 = iVar10;
                                    }
                                    Set of4 = SetsKt.setOf(g.k.a());
                                    gVar2 = this.v;
                                    dVarF9 = b0.i.f(iVar11, "user_interface_style", of4);
                                    if (dVarF9 == null) {
                                        iVar11.j().add(dVarF9);
                                    } else {
                                        Result.Companion companion316 = Result.Companion;
                                        i6 = g.j(gVar2).getResources().getConfiguration().uiMode & 48;
                                        if (i6 == 16) {
                                            str11 = "nightmode_disabled";
                                        } else if (i6 != 32) {
                                            str11 = "nightmode_undefined";
                                        } else {
                                            str11 = "nightmode_enabled";
                                        }
                                        obj19 = Result.constructor-impl(str11);
                                        obj20 = obj19;
                                        th17 = Result.exceptionOrNull-impl(obj20);
                                        if (th17 != null) {
                                            throw th17;
                                        }
                                        str10 = "user_interface_style";
                                        obj21 = Result.constructor-impl(obj20);
                                        if (Result.isSuccess-impl(obj21)) {
                                            if (obj21 == null) {
                                                jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                jsonNull9 = JsonNull.INSTANCE;
                                            } else if (obj21 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) obj21);
                                            } else if (obj21 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) obj21);
                                            } else if (obj21 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) obj21);
                                            } else {
                                                if (obj21 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj21);
                                                }
                                                jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                jsonNull9 = (JsonElement) obj21;
                                            }
                                            jsonObjectBuilderH9.put(str10, jsonNull9);
                                        }
                                        th19 = Result.exceptionOrNull-impl(obj21);
                                        if (th19 != null) {
                                            s0.a aVar1117 = s0.a;
                                            aVar1117.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar1117.d(th19);
                                            b0.i.k(iVar11, str10, th19);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                case 4:
                                    i = this.r;
                                    Throwable th61 = (Throwable) this.q;
                                    iVar2 = (b0.i) this.p;
                                    str2 = (String) this.o;
                                    iVar3 = (b0.i) this.t;
                                    try {
                                        try {
                                            ResultKt.throwOnFailure(obj);
                                            obj3 = Result.constructor-impl(obj);
                                            break;
                                        } catch (Throwable th62) {
                                            Result.Companion companion44 = Result.Companion;
                                            obj3 = Result.constructor-impl(ResultKt.createFailure(th62));
                                        }
                                        Throwable th63 = Result.exceptionOrNull-impl(obj3);
                                        if (th63 != null) {
                                            s0.a aVar30 = s0.a;
                                            aVar30.h("Fallback for attribute " + str2 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                            aVar30.d(th63);
                                            throw th61;
                                        }
                                        obj4 = Result.constructor-impl(obj3);
                                        if (Result.isSuccess-impl(obj4)) {
                                            if (obj4 == null) {
                                                jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                jsonNull2 = JsonNull.INSTANCE;
                                            } else if (obj4 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (String) obj4);
                                            } else if (obj4 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Number) obj4);
                                            } else if (obj4 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Boolean) obj4);
                                            } else {
                                                if (!(obj4 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj4);
                                                }
                                                jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                jsonNull2 = (JsonElement) obj4;
                                            }
                                            jsonObjectBuilderH2.put(str2, jsonNull2);
                                        }
                                        th4 = Result.exceptionOrNull-impl(obj4);
                                        if (th4 != null) {
                                            s0.a aVar1118 = s0.a;
                                            aVar1118.h("Collection of attribute " + str2 + " failed.", new Object[0]);
                                            aVar1118.d(th4);
                                            b0.i.k(iVar2, str2, th4);
                                        }
                                        iVar2 = iVar3;
                                        displayInfo2 = this.u;
                                        str3 = "size_width";
                                        dVarF2 = b0.i.f(iVar2, "size_width", CollectionsKt.emptyList());
                                        if (dVarF2 == null) {
                                            iVar2.j().add(dVarF2);
                                        } else {
                                            Result.Companion companion1112 = Result.Companion;
                                            obj5 = Result.constructor-impl(Boxing.boxInt(displayInfo2.d().widthPixels));
                                            th3 = Result.exceptionOrNull-impl(obj5);
                                            if (th3 != null) {
                                                throw th3;
                                            }
                                            i2 = 1;
                                            iVar4 = iVar2;
                                            obj6 = Result.constructor-impl(obj5);
                                            if (Result.isSuccess-impl(obj6)) {
                                                if (obj6 == null) {
                                                    jsonObjectBuilderH3 = b0.i.h(iVar2);
                                                    jsonNull3 = JsonNull.INSTANCE;
                                                } else if (obj6 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (String) obj6);
                                                } else if (obj6 instanceof Number) {
                                                    JsonObjectBuilder jsonObjectBuilderH19 = b0.i.h(iVar2);
                                                    int iK11118 = ((k() + n()) * k()) % l();
                                                    m();
                                                    JsonElementBuildersKt.put(jsonObjectBuilderH19, str3, (Number) obj6);
                                                } else if (obj6 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Boolean) obj6);
                                                } else {
                                                    if (obj6 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj6);
                                                    }
                                                    jsonObjectBuilderH3 = b0.i.h(iVar2);
                                                    jsonNull3 = (JsonElement) obj6;
                                                }
                                                jsonObjectBuilderH3.put(str3, jsonNull3);
                                            }
                                            th6 = Result.exceptionOrNull-impl(obj6);
                                            if (th6 != null) {
                                                s0.a aVar1119 = s0.a;
                                                aVar1119.h("Collection of attribute " + str3 + " failed.", new Object[0]);
                                                aVar1119.d(th6);
                                                b0.i.k(iVar2, str3, th6);
                                            }
                                            iVar2 = iVar4;
                                        }
                                        str4 = "color_depth";
                                        dVarF3 = b0.i.f(iVar2, "color_depth", CollectionsKt.emptyList());
                                        if (dVarF3 == null) {
                                            iVar2.j().add(dVarF3);
                                        } else {
                                            Result.Companion companion1113 = Result.Companion;
                                            obj8 = Result.constructor-impl(Boxing.boxInt(1));
                                            th5 = Result.exceptionOrNull-impl(obj8);
                                            if (th5 == null) {
                                                throw th5;
                                            }
                                            i9 = 1;
                                            iVar5 = iVar2;
                                            obj7 = Result.constructor-impl(obj8);
                                            if (Result.isSuccess-impl(obj7)) {
                                                if (obj7 == null) {
                                                    jsonObjectBuilderH4 = b0.i.h(iVar2);
                                                    jsonNull4 = JsonNull.INSTANCE;
                                                } else if (obj7 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (String) obj7);
                                                } else if (obj7 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Number) obj7);
                                                } else if (obj7 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Boolean) obj7);
                                                } else {
                                                    if (obj7 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj7);
                                                    }
                                                    jsonObjectBuilderH4 = b0.i.h(iVar2);
                                                    jsonNull4 = (JsonElement) obj7;
                                                }
                                                jsonObjectBuilderH4.put(str4, jsonNull4);
                                            }
                                            th8 = Result.exceptionOrNull-impl(obj7);
                                            if (th8 != null) {
                                                s0.a aVar11110 = s0.a;
                                                aVar11110.h("Collection of attribute " + str4 + " failed.", new Object[0]);
                                                aVar11110.d(th8);
                                                b0.i.k(iVar2, str4, th8);
                                            }
                                            iVar2 = iVar5;
                                        }
                                        displayInfo3 = this.u;
                                        str5 = "density";
                                        dVarF4 = b0.i.f(iVar2, "density", CollectionsKt.emptyList());
                                        if (dVarF4 == null) {
                                            iVar2.j().add(dVarF4);
                                        } else {
                                            Result.Companion companion1114 = Result.Companion;
                                            obj9 = Result.constructor-impl(Boxing.boxInt(displayInfo3.d().densityDpi));
                                            th7 = Result.exceptionOrNull-impl(obj9);
                                            if (th7 == null) {
                                                throw th7;
                                            }
                                            i3 = 1;
                                            iVar6 = iVar2;
                                            obj10 = Result.constructor-impl(obj9);
                                            if (Result.isSuccess-impl(obj10)) {
                                                if (obj10 == null) {
                                                    jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                    jsonNull5 = JsonNull.INSTANCE;
                                                } else if (obj10 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (String) obj10);
                                                } else if (obj10 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Number) obj10);
                                                } else if (obj10 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Boolean) obj10);
                                                } else {
                                                    if (!(obj10 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj10);
                                                    }
                                                    jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                    jsonNull5 = (JsonElement) obj10;
                                                }
                                                jsonObjectBuilderH5.put(str5, jsonNull5);
                                            }
                                            th10 = Result.exceptionOrNull-impl(obj10);
                                            if (th10 != null) {
                                                s0.a aVar211 = s0.a;
                                                aVar211.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                                                aVar211.d(th10);
                                                b0.i.k(iVar2, str5, th10);
                                            }
                                            iVar2 = iVar6;
                                        }
                                        displayInfo4 = this.u;
                                        str6 = "density_dpi";
                                        dVarF5 = b0.i.f(iVar2, "density_dpi", CollectionsKt.emptyList());
                                        if (dVarF5 == null) {
                                            iVar2.j().add(dVarF5);
                                        } else {
                                            Result.Companion companion219 = Result.Companion;
                                            obj11 = Result.constructor-impl(Boxing.boxFloat(displayInfo4.d().density));
                                            th9 = Result.exceptionOrNull-impl(obj11);
                                            if (th9 != null) {
                                                throw th9;
                                            }
                                            i4 = 1;
                                            iVar7 = iVar2;
                                            obj12 = Result.constructor-impl(obj11);
                                            if (Result.isSuccess-impl(obj12)) {
                                                if (obj12 == null) {
                                                    jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                    jsonNull6 = JsonNull.INSTANCE;
                                                } else if (obj12 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (String) obj12);
                                                } else if (obj12 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Number) obj12);
                                                } else if (obj12 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Boolean) obj12);
                                                } else {
                                                    if (obj12 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj12);
                                                    }
                                                    jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                    jsonNull6 = (JsonElement) obj12;
                                                }
                                                jsonObjectBuilderH6.put(str6, jsonNull6);
                                            }
                                            th12 = Result.exceptionOrNull-impl(obj12);
                                            if (th12 != null) {
                                                s0.a aVar212 = s0.a;
                                                int iK11119 = ((k() + n()) * k()) % l();
                                                m();
                                                aVar212.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                                aVar212.d(th12);
                                                b0.i.k(iVar2, str6, th12);
                                            }
                                            iVar2 = iVar7;
                                        }
                                        displayInfo5 = this.u;
                                        str7 = "scaled_density";
                                        dVarF6 = b0.i.f(iVar2, "scaled_density", CollectionsKt.emptyList());
                                        if (dVarF6 == null) {
                                            iVar2.j().add(dVarF6);
                                        } else {
                                            Result.Companion companion2110 = Result.Companion;
                                            obj14 = Result.constructor-impl(Boxing.boxFloat(displayInfo5.d().scaledDensity));
                                            th11 = Result.exceptionOrNull-impl(obj14);
                                            if (th11 == null) {
                                                throw th11;
                                            }
                                            int iK111110 = ((k() + n()) * k()) % l();
                                            m();
                                            int iK111111 = ((k() + n()) * k()) % l();
                                            m();
                                            i9 = 1;
                                            iVar8 = iVar2;
                                            obj13 = Result.constructor-impl(obj14);
                                            if (Result.isSuccess-impl(obj13)) {
                                                if (obj13 == null) {
                                                    b0.i.h(iVar2).put(str7, JsonNull.INSTANCE);
                                                } else if (obj13 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (String) obj13);
                                                } else if (obj13 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Number) obj13);
                                                } else if (obj13 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Boolean) obj13);
                                                } else {
                                                    if (obj13 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj13);
                                                    }
                                                    b0.i.h(iVar2).put(str7, (JsonElement) obj13);
                                                    int iK111112 = k();
                                                    int iN27 = (iK111112 * (n() + iK111112)) % l();
                                                }
                                            }
                                            th14 = Result.exceptionOrNull-impl(obj13);
                                            if (th14 != null) {
                                                s0.a aVar213 = s0.a;
                                                aVar213.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                                aVar213.d(th14);
                                                b0.i.k(iVar2, str7, th14);
                                            }
                                            iVar2 = iVar8;
                                        }
                                        displayInfo6 = this.u;
                                        str8 = "xdpi";
                                        dVarF7 = b0.i.f(iVar2, "xdpi", CollectionsKt.emptyList());
                                        if (dVarF7 != null) {
                                            iVar2.j().add(dVarF7);
                                        } else {
                                            Result.Companion companion2111 = Result.Companion;
                                            obj15 = Result.constructor-impl(Boxing.boxFloat(displayInfo6.d().xdpi));
                                            int iK111113 = k();
                                            int iN28 = (iK111113 * (n() + iK111113)) % l();
                                            th13 = Result.exceptionOrNull-impl(obj15);
                                            if (th13 == null) {
                                                throw th13;
                                            }
                                            i5 = 1;
                                            iVar9 = iVar2;
                                            obj16 = Result.constructor-impl(obj15);
                                            if (Result.isSuccess-impl(obj16)) {
                                                if (obj16 == null) {
                                                    jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                    jsonNull7 = JsonNull.INSTANCE;
                                                } else if (obj16 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (String) obj16);
                                                } else if (obj16 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Number) obj16);
                                                } else if (obj16 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Boolean) obj16);
                                                } else {
                                                    if (!(obj16 instanceof JsonElement)) {
                                                        IllegalArgumentException illegalArgumentException5 = new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                        int iK111114 = k();
                                                        int iN1115 = (iK111114 * (n() + iK111114)) % l();
                                                        int iK2115 = k();
                                                        int iN1116 = (iK2115 * (n() + iK2115)) % l();
                                                        throw illegalArgumentException5;
                                                    }
                                                    jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                    jsonNull7 = (JsonElement) obj16;
                                                    int iK2116 = ((k() + n()) * k()) % l();
                                                    m();
                                                }
                                                jsonObjectBuilderH7.put(str8, jsonNull7);
                                            }
                                            th16 = Result.exceptionOrNull-impl(obj16);
                                            if (th16 != null) {
                                                s0.a aVar11111 = s0.a;
                                                aVar11111.h("Collection of attribute " + str8 + " failed.", new Object[0]);
                                                aVar11111.d(th16);
                                                b0.i.k(iVar2, str8, th16);
                                            }
                                            iVar2 = iVar9;
                                        }
                                        displayInfo7 = this.u;
                                        str9 = "ydpi";
                                        dVarF8 = b0.i.f(iVar2, "ydpi", CollectionsKt.emptyList());
                                        if (dVarF8 == null) {
                                            iVar2.j().add(dVarF8);
                                            int iK2117 = ((k() + n()) * k()) % l();
                                            m();
                                            iVar11 = iVar2;
                                        } else {
                                            Result.Companion companion317 = Result.Companion;
                                            int iK2118 = k();
                                            int iN1117 = (iK2118 * (n() + iK2118)) % l();
                                            obj18 = Result.constructor-impl(Boxing.boxFloat(displayInfo7.d().ydpi));
                                            th15 = Result.exceptionOrNull-impl(obj18);
                                            if (th15 != null) {
                                                throw th15;
                                            }
                                            i9 = 1;
                                            iVar10 = iVar2;
                                            obj17 = Result.constructor-impl(obj18);
                                            if (Result.isSuccess-impl(obj17)) {
                                                if (obj17 == null) {
                                                    jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                    jsonNull8 = JsonNull.INSTANCE;
                                                } else if (obj17 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (String) obj17);
                                                } else if (obj17 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Number) obj17);
                                                } else if (obj17 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Boolean) obj17);
                                                } else {
                                                    if (!(obj17 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                                                    }
                                                    jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                    jsonNull8 = (JsonElement) obj17;
                                                }
                                                jsonObjectBuilderH8.put(str9, jsonNull8);
                                            }
                                            th18 = Result.exceptionOrNull-impl(obj17);
                                            if (th18 != null) {
                                                s0.a aVar11112 = s0.a;
                                                aVar11112.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                                aVar11112.d(th18);
                                                b0.i.k(iVar2, str9, th18);
                                            }
                                            iVar11 = iVar10;
                                        }
                                        Set of5 = SetsKt.setOf(g.k.a());
                                        gVar2 = this.v;
                                        dVarF9 = b0.i.f(iVar11, "user_interface_style", of5);
                                        if (dVarF9 == null) {
                                            iVar11.j().add(dVarF9);
                                        } else {
                                            Result.Companion companion318 = Result.Companion;
                                            i6 = g.j(gVar2).getResources().getConfiguration().uiMode & 48;
                                            if (i6 == 16) {
                                                str11 = "nightmode_disabled";
                                            } else if (i6 != 32) {
                                                str11 = "nightmode_undefined";
                                            } else {
                                                str11 = "nightmode_enabled";
                                            }
                                            obj19 = Result.constructor-impl(str11);
                                            obj20 = obj19;
                                            th17 = Result.exceptionOrNull-impl(obj20);
                                            if (th17 != null) {
                                                throw th17;
                                            }
                                            str10 = "user_interface_style";
                                            obj21 = Result.constructor-impl(obj20);
                                            if (Result.isSuccess-impl(obj21)) {
                                                if (obj21 == null) {
                                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                    jsonNull9 = JsonNull.INSTANCE;
                                                } else if (obj21 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) obj21);
                                                } else if (obj21 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) obj21);
                                                } else if (obj21 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) obj21);
                                                } else {
                                                    if (obj21 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj21);
                                                    }
                                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                    jsonNull9 = (JsonElement) obj21;
                                                }
                                                jsonObjectBuilderH9.put(str10, jsonNull9);
                                            }
                                            th19 = Result.exceptionOrNull-impl(obj21);
                                            if (th19 != null) {
                                                s0.a aVar11113 = s0.a;
                                                aVar11113.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                                aVar11113.d(th19);
                                                b0.i.k(iVar11, str10, th19);
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    } catch (Throwable th64) {
                                        th = th64;
                                        Result.Companion companion120 = Result.Companion;
                                        obj4 = Result.constructor-impl(ResultKt.createFailure(th));
                                    }
                                    break;
                                case DinePlanGuestStatus.MULTIPLE_RESERVATIONS /* 5 */:
                                    i2 = this.r;
                                    Throwable th65 = (Throwable) this.q;
                                    iVar2 = (b0.i) this.p;
                                    str3 = (String) this.o;
                                    iVar4 = (b0.i) this.t;
                                    try {
                                        try {
                                            ResultKt.throwOnFailure(obj);
                                            obj5 = Result.constructor-impl(obj);
                                            break;
                                        } catch (Throwable th66) {
                                            Result.Companion companion45 = Result.Companion;
                                            obj5 = Result.constructor-impl(ResultKt.createFailure(th66));
                                        }
                                        Throwable th67 = Result.exceptionOrNull-impl(obj5);
                                        if (th67 != null) {
                                            s0.a aVar31 = s0.a;
                                            aVar31.h("Fallback for attribute " + str3 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                            aVar31.d(th67);
                                            throw th65;
                                        }
                                        obj6 = Result.constructor-impl(obj5);
                                        if (Result.isSuccess-impl(obj6)) {
                                            if (obj6 == null) {
                                                jsonObjectBuilderH3 = b0.i.h(iVar2);
                                                jsonNull3 = JsonNull.INSTANCE;
                                            } else if (obj6 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (String) obj6);
                                            } else if (obj6 instanceof Number) {
                                                JsonObjectBuilder jsonObjectBuilderH110 = b0.i.h(iVar2);
                                                int iK111115 = ((k() + n()) * k()) % l();
                                                m();
                                                JsonElementBuildersKt.put(jsonObjectBuilderH110, str3, (Number) obj6);
                                            } else if (obj6 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Boolean) obj6);
                                            } else {
                                                if (obj6 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj6);
                                                }
                                                jsonObjectBuilderH3 = b0.i.h(iVar2);
                                                jsonNull3 = (JsonElement) obj6;
                                            }
                                            jsonObjectBuilderH3.put(str3, jsonNull3);
                                        }
                                        th6 = Result.exceptionOrNull-impl(obj6);
                                        if (th6 != null) {
                                            s0.a aVar11114 = s0.a;
                                            aVar11114.h("Collection of attribute " + str3 + " failed.", new Object[0]);
                                            aVar11114.d(th6);
                                            b0.i.k(iVar2, str3, th6);
                                        }
                                        iVar2 = iVar4;
                                        str4 = "color_depth";
                                        dVarF3 = b0.i.f(iVar2, "color_depth", CollectionsKt.emptyList());
                                        if (dVarF3 == null) {
                                            iVar2.j().add(dVarF3);
                                        } else {
                                            Result.Companion companion1115 = Result.Companion;
                                            obj8 = Result.constructor-impl(Boxing.boxInt(1));
                                            th5 = Result.exceptionOrNull-impl(obj8);
                                            if (th5 == null) {
                                                throw th5;
                                            }
                                            i9 = 1;
                                            iVar5 = iVar2;
                                            obj7 = Result.constructor-impl(obj8);
                                            if (Result.isSuccess-impl(obj7)) {
                                                if (obj7 == null) {
                                                    jsonObjectBuilderH4 = b0.i.h(iVar2);
                                                    jsonNull4 = JsonNull.INSTANCE;
                                                } else if (obj7 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (String) obj7);
                                                } else if (obj7 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Number) obj7);
                                                } else if (obj7 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Boolean) obj7);
                                                } else {
                                                    if (obj7 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj7);
                                                    }
                                                    jsonObjectBuilderH4 = b0.i.h(iVar2);
                                                    jsonNull4 = (JsonElement) obj7;
                                                }
                                                jsonObjectBuilderH4.put(str4, jsonNull4);
                                            }
                                            th8 = Result.exceptionOrNull-impl(obj7);
                                            if (th8 != null) {
                                                s0.a aVar11115 = s0.a;
                                                aVar11115.h("Collection of attribute " + str4 + " failed.", new Object[0]);
                                                aVar11115.d(th8);
                                                b0.i.k(iVar2, str4, th8);
                                            }
                                            iVar2 = iVar5;
                                        }
                                        displayInfo3 = this.u;
                                        str5 = "density";
                                        dVarF4 = b0.i.f(iVar2, "density", CollectionsKt.emptyList());
                                        if (dVarF4 == null) {
                                            iVar2.j().add(dVarF4);
                                        } else {
                                            Result.Companion companion1116 = Result.Companion;
                                            obj9 = Result.constructor-impl(Boxing.boxInt(displayInfo3.d().densityDpi));
                                            th7 = Result.exceptionOrNull-impl(obj9);
                                            if (th7 == null) {
                                                throw th7;
                                            }
                                            i3 = 1;
                                            iVar6 = iVar2;
                                            obj10 = Result.constructor-impl(obj9);
                                            if (Result.isSuccess-impl(obj10)) {
                                                if (obj10 == null) {
                                                    jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                    jsonNull5 = JsonNull.INSTANCE;
                                                } else if (obj10 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (String) obj10);
                                                } else if (obj10 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Number) obj10);
                                                } else if (obj10 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Boolean) obj10);
                                                } else {
                                                    if (!(obj10 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj10);
                                                    }
                                                    jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                    jsonNull5 = (JsonElement) obj10;
                                                }
                                                jsonObjectBuilderH5.put(str5, jsonNull5);
                                            }
                                            th10 = Result.exceptionOrNull-impl(obj10);
                                            if (th10 != null) {
                                                s0.a aVar214 = s0.a;
                                                aVar214.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                                                aVar214.d(th10);
                                                b0.i.k(iVar2, str5, th10);
                                            }
                                            iVar2 = iVar6;
                                        }
                                        displayInfo4 = this.u;
                                        str6 = "density_dpi";
                                        dVarF5 = b0.i.f(iVar2, "density_dpi", CollectionsKt.emptyList());
                                        if (dVarF5 == null) {
                                            iVar2.j().add(dVarF5);
                                        } else {
                                            Result.Companion companion2112 = Result.Companion;
                                            obj11 = Result.constructor-impl(Boxing.boxFloat(displayInfo4.d().density));
                                            th9 = Result.exceptionOrNull-impl(obj11);
                                            if (th9 != null) {
                                                throw th9;
                                            }
                                            i4 = 1;
                                            iVar7 = iVar2;
                                            obj12 = Result.constructor-impl(obj11);
                                            if (Result.isSuccess-impl(obj12)) {
                                                if (obj12 == null) {
                                                    jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                    jsonNull6 = JsonNull.INSTANCE;
                                                } else if (obj12 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (String) obj12);
                                                } else if (obj12 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Number) obj12);
                                                } else if (obj12 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Boolean) obj12);
                                                } else {
                                                    if (obj12 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj12);
                                                    }
                                                    jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                    jsonNull6 = (JsonElement) obj12;
                                                }
                                                jsonObjectBuilderH6.put(str6, jsonNull6);
                                            }
                                            th12 = Result.exceptionOrNull-impl(obj12);
                                            if (th12 != null) {
                                                s0.a aVar215 = s0.a;
                                                int iK111116 = ((k() + n()) * k()) % l();
                                                m();
                                                aVar215.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                                aVar215.d(th12);
                                                b0.i.k(iVar2, str6, th12);
                                            }
                                            iVar2 = iVar7;
                                        }
                                        displayInfo5 = this.u;
                                        str7 = "scaled_density";
                                        dVarF6 = b0.i.f(iVar2, "scaled_density", CollectionsKt.emptyList());
                                        if (dVarF6 == null) {
                                            iVar2.j().add(dVarF6);
                                        } else {
                                            Result.Companion companion2113 = Result.Companion;
                                            obj14 = Result.constructor-impl(Boxing.boxFloat(displayInfo5.d().scaledDensity));
                                            th11 = Result.exceptionOrNull-impl(obj14);
                                            if (th11 == null) {
                                                throw th11;
                                            }
                                            int iK111117 = ((k() + n()) * k()) % l();
                                            m();
                                            int iK111118 = ((k() + n()) * k()) % l();
                                            m();
                                            i9 = 1;
                                            iVar8 = iVar2;
                                            obj13 = Result.constructor-impl(obj14);
                                            if (Result.isSuccess-impl(obj13)) {
                                                if (obj13 == null) {
                                                    b0.i.h(iVar2).put(str7, JsonNull.INSTANCE);
                                                } else if (obj13 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (String) obj13);
                                                } else if (obj13 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Number) obj13);
                                                } else if (obj13 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Boolean) obj13);
                                                } else {
                                                    if (obj13 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj13);
                                                    }
                                                    b0.i.h(iVar2).put(str7, (JsonElement) obj13);
                                                    int iK111119 = k();
                                                    int iN29 = (iK111119 * (n() + iK111119)) % l();
                                                }
                                            }
                                            th14 = Result.exceptionOrNull-impl(obj13);
                                            if (th14 != null) {
                                                s0.a aVar216 = s0.a;
                                                aVar216.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                                aVar216.d(th14);
                                                b0.i.k(iVar2, str7, th14);
                                            }
                                            iVar2 = iVar8;
                                        }
                                        displayInfo6 = this.u;
                                        str8 = "xdpi";
                                        dVarF7 = b0.i.f(iVar2, "xdpi", CollectionsKt.emptyList());
                                        if (dVarF7 != null) {
                                            iVar2.j().add(dVarF7);
                                        } else {
                                            Result.Companion companion2114 = Result.Companion;
                                            obj15 = Result.constructor-impl(Boxing.boxFloat(displayInfo6.d().xdpi));
                                            int iK1111110 = k();
                                            int iN210 = (iK1111110 * (n() + iK1111110)) % l();
                                            th13 = Result.exceptionOrNull-impl(obj15);
                                            if (th13 == null) {
                                                throw th13;
                                            }
                                            i5 = 1;
                                            iVar9 = iVar2;
                                            obj16 = Result.constructor-impl(obj15);
                                            if (Result.isSuccess-impl(obj16)) {
                                                if (obj16 == null) {
                                                    jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                    jsonNull7 = JsonNull.INSTANCE;
                                                } else if (obj16 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (String) obj16);
                                                } else if (obj16 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Number) obj16);
                                                } else if (obj16 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Boolean) obj16);
                                                } else {
                                                    if (!(obj16 instanceof JsonElement)) {
                                                        IllegalArgumentException illegalArgumentException6 = new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                        int iK1111111 = k();
                                                        int iN1118 = (iK1111111 * (n() + iK1111111)) % l();
                                                        int iK2119 = k();
                                                        int iN1119 = (iK2119 * (n() + iK2119)) % l();
                                                        throw illegalArgumentException6;
                                                    }
                                                    jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                    jsonNull7 = (JsonElement) obj16;
                                                    int iK21110 = ((k() + n()) * k()) % l();
                                                    m();
                                                }
                                                jsonObjectBuilderH7.put(str8, jsonNull7);
                                            }
                                            th16 = Result.exceptionOrNull-impl(obj16);
                                            if (th16 != null) {
                                                s0.a aVar11116 = s0.a;
                                                aVar11116.h("Collection of attribute " + str8 + " failed.", new Object[0]);
                                                aVar11116.d(th16);
                                                b0.i.k(iVar2, str8, th16);
                                            }
                                            iVar2 = iVar9;
                                        }
                                        displayInfo7 = this.u;
                                        str9 = "ydpi";
                                        dVarF8 = b0.i.f(iVar2, "ydpi", CollectionsKt.emptyList());
                                        if (dVarF8 == null) {
                                            iVar2.j().add(dVarF8);
                                            int iK21111 = ((k() + n()) * k()) % l();
                                            m();
                                            iVar11 = iVar2;
                                        } else {
                                            Result.Companion companion319 = Result.Companion;
                                            int iK21112 = k();
                                            int iN11110 = (iK21112 * (n() + iK21112)) % l();
                                            obj18 = Result.constructor-impl(Boxing.boxFloat(displayInfo7.d().ydpi));
                                            th15 = Result.exceptionOrNull-impl(obj18);
                                            if (th15 != null) {
                                                throw th15;
                                            }
                                            i9 = 1;
                                            iVar10 = iVar2;
                                            obj17 = Result.constructor-impl(obj18);
                                            if (Result.isSuccess-impl(obj17)) {
                                                if (obj17 == null) {
                                                    jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                    jsonNull8 = JsonNull.INSTANCE;
                                                } else if (obj17 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (String) obj17);
                                                } else if (obj17 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Number) obj17);
                                                } else if (obj17 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Boolean) obj17);
                                                } else {
                                                    if (!(obj17 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                                                    }
                                                    jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                    jsonNull8 = (JsonElement) obj17;
                                                }
                                                jsonObjectBuilderH8.put(str9, jsonNull8);
                                            }
                                            th18 = Result.exceptionOrNull-impl(obj17);
                                            if (th18 != null) {
                                                s0.a aVar11117 = s0.a;
                                                aVar11117.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                                aVar11117.d(th18);
                                                b0.i.k(iVar2, str9, th18);
                                            }
                                            iVar11 = iVar10;
                                        }
                                        Set of6 = SetsKt.setOf(g.k.a());
                                        gVar2 = this.v;
                                        dVarF9 = b0.i.f(iVar11, "user_interface_style", of6);
                                        if (dVarF9 == null) {
                                            iVar11.j().add(dVarF9);
                                        } else {
                                            Result.Companion companion3110 = Result.Companion;
                                            i6 = g.j(gVar2).getResources().getConfiguration().uiMode & 48;
                                            if (i6 == 16) {
                                                str11 = "nightmode_disabled";
                                            } else if (i6 != 32) {
                                                str11 = "nightmode_undefined";
                                            } else {
                                                str11 = "nightmode_enabled";
                                            }
                                            obj19 = Result.constructor-impl(str11);
                                            obj20 = obj19;
                                            th17 = Result.exceptionOrNull-impl(obj20);
                                            if (th17 != null) {
                                                throw th17;
                                            }
                                            str10 = "user_interface_style";
                                            obj21 = Result.constructor-impl(obj20);
                                            if (Result.isSuccess-impl(obj21)) {
                                                if (obj21 == null) {
                                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                    jsonNull9 = JsonNull.INSTANCE;
                                                } else if (obj21 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) obj21);
                                                } else if (obj21 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) obj21);
                                                } else if (obj21 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) obj21);
                                                } else {
                                                    if (obj21 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj21);
                                                    }
                                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                    jsonNull9 = (JsonElement) obj21;
                                                }
                                                jsonObjectBuilderH9.put(str10, jsonNull9);
                                            }
                                            th19 = Result.exceptionOrNull-impl(obj21);
                                            if (th19 != null) {
                                                s0.a aVar11118 = s0.a;
                                                aVar11118.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                                aVar11118.d(th19);
                                                b0.i.k(iVar11, str10, th19);
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    } catch (Throwable th68) {
                                        th = th68;
                                        Result.Companion companion121 = Result.Companion;
                                        obj6 = Result.constructor-impl(ResultKt.createFailure(th));
                                    }
                                    break;
                                case OppOrderState.CANCELLED /* 6 */:
                                    i9 = this.r;
                                    Throwable th69 = (Throwable) this.q;
                                    iVar2 = (b0.i) this.p;
                                    str4 = (String) this.o;
                                    iVar5 = (b0.i) this.t;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        obj8 = Result.constructor-impl(obj);
                                        break;
                                    } catch (Throwable th70) {
                                        Result.Companion companion46 = Result.Companion;
                                        obj8 = Result.constructor-impl(ResultKt.createFailure(th70));
                                    }
                                    Throwable th71 = Result.exceptionOrNull-impl(obj8);
                                    if (th71 != null) {
                                        s0.a aVar32 = s0.a;
                                        aVar32.h("Fallback for attribute " + str4 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                        aVar32.d(th71);
                                        throw th69;
                                    }
                                    obj7 = Result.constructor-impl(obj8);
                                    if (Result.isSuccess-impl(obj7)) {
                                        if (obj7 == null) {
                                            jsonObjectBuilderH4 = b0.i.h(iVar2);
                                            jsonNull4 = JsonNull.INSTANCE;
                                        } else if (obj7 instanceof String) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (String) obj7);
                                        } else if (obj7 instanceof Number) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Number) obj7);
                                        } else if (obj7 instanceof Boolean) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Boolean) obj7);
                                        } else {
                                            if (obj7 instanceof JsonElement) {
                                                throw new IllegalArgumentException("The following value is of an unsupported type: " + obj7);
                                            }
                                            jsonObjectBuilderH4 = b0.i.h(iVar2);
                                            jsonNull4 = (JsonElement) obj7;
                                        }
                                        jsonObjectBuilderH4.put(str4, jsonNull4);
                                    }
                                    th8 = Result.exceptionOrNull-impl(obj7);
                                    if (th8 != null) {
                                        s0.a aVar11119 = s0.a;
                                        aVar11119.h("Collection of attribute " + str4 + " failed.", new Object[0]);
                                        aVar11119.d(th8);
                                        b0.i.k(iVar2, str4, th8);
                                    }
                                    iVar2 = iVar5;
                                    displayInfo3 = this.u;
                                    str5 = "density";
                                    dVarF4 = b0.i.f(iVar2, "density", CollectionsKt.emptyList());
                                    if (dVarF4 == null) {
                                        iVar2.j().add(dVarF4);
                                    } else {
                                        Result.Companion companion1117 = Result.Companion;
                                        obj9 = Result.constructor-impl(Boxing.boxInt(displayInfo3.d().densityDpi));
                                        th7 = Result.exceptionOrNull-impl(obj9);
                                        if (th7 == null) {
                                            throw th7;
                                        }
                                        i3 = 1;
                                        iVar6 = iVar2;
                                        obj10 = Result.constructor-impl(obj9);
                                        if (Result.isSuccess-impl(obj10)) {
                                            if (obj10 == null) {
                                                jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                jsonNull5 = JsonNull.INSTANCE;
                                            } else if (obj10 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (String) obj10);
                                            } else if (obj10 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Number) obj10);
                                            } else if (obj10 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Boolean) obj10);
                                            } else {
                                                if (!(obj10 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj10);
                                                }
                                                jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                jsonNull5 = (JsonElement) obj10;
                                            }
                                            jsonObjectBuilderH5.put(str5, jsonNull5);
                                        }
                                        th10 = Result.exceptionOrNull-impl(obj10);
                                        if (th10 != null) {
                                            s0.a aVar217 = s0.a;
                                            aVar217.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                                            aVar217.d(th10);
                                            b0.i.k(iVar2, str5, th10);
                                        }
                                        iVar2 = iVar6;
                                    }
                                    displayInfo4 = this.u;
                                    str6 = "density_dpi";
                                    dVarF5 = b0.i.f(iVar2, "density_dpi", CollectionsKt.emptyList());
                                    if (dVarF5 == null) {
                                        iVar2.j().add(dVarF5);
                                    } else {
                                        Result.Companion companion2115 = Result.Companion;
                                        obj11 = Result.constructor-impl(Boxing.boxFloat(displayInfo4.d().density));
                                        th9 = Result.exceptionOrNull-impl(obj11);
                                        if (th9 != null) {
                                            throw th9;
                                        }
                                        i4 = 1;
                                        iVar7 = iVar2;
                                        obj12 = Result.constructor-impl(obj11);
                                        if (Result.isSuccess-impl(obj12)) {
                                            if (obj12 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                jsonNull6 = JsonNull.INSTANCE;
                                            } else if (obj12 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (String) obj12);
                                            } else if (obj12 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Number) obj12);
                                            } else if (obj12 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Boolean) obj12);
                                            } else {
                                                if (obj12 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj12);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                jsonNull6 = (JsonElement) obj12;
                                            }
                                            jsonObjectBuilderH6.put(str6, jsonNull6);
                                        }
                                        th12 = Result.exceptionOrNull-impl(obj12);
                                        if (th12 != null) {
                                            s0.a aVar218 = s0.a;
                                            int iK1111112 = ((k() + n()) * k()) % l();
                                            m();
                                            aVar218.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                            aVar218.d(th12);
                                            b0.i.k(iVar2, str6, th12);
                                        }
                                        iVar2 = iVar7;
                                    }
                                    displayInfo5 = this.u;
                                    str7 = "scaled_density";
                                    dVarF6 = b0.i.f(iVar2, "scaled_density", CollectionsKt.emptyList());
                                    if (dVarF6 == null) {
                                        iVar2.j().add(dVarF6);
                                    } else {
                                        Result.Companion companion2116 = Result.Companion;
                                        obj14 = Result.constructor-impl(Boxing.boxFloat(displayInfo5.d().scaledDensity));
                                        th11 = Result.exceptionOrNull-impl(obj14);
                                        if (th11 == null) {
                                            throw th11;
                                        }
                                        int iK1111113 = ((k() + n()) * k()) % l();
                                        m();
                                        int iK1111114 = ((k() + n()) * k()) % l();
                                        m();
                                        i9 = 1;
                                        iVar8 = iVar2;
                                        obj13 = Result.constructor-impl(obj14);
                                        if (Result.isSuccess-impl(obj13)) {
                                            if (obj13 == null) {
                                                b0.i.h(iVar2).put(str7, JsonNull.INSTANCE);
                                            } else if (obj13 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (String) obj13);
                                            } else if (obj13 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Number) obj13);
                                            } else if (obj13 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Boolean) obj13);
                                            } else {
                                                if (obj13 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj13);
                                                }
                                                b0.i.h(iVar2).put(str7, (JsonElement) obj13);
                                                int iK1111115 = k();
                                                int iN211 = (iK1111115 * (n() + iK1111115)) % l();
                                            }
                                        }
                                        th14 = Result.exceptionOrNull-impl(obj13);
                                        if (th14 != null) {
                                            s0.a aVar219 = s0.a;
                                            aVar219.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                            aVar219.d(th14);
                                            b0.i.k(iVar2, str7, th14);
                                        }
                                        iVar2 = iVar8;
                                    }
                                    displayInfo6 = this.u;
                                    str8 = "xdpi";
                                    dVarF7 = b0.i.f(iVar2, "xdpi", CollectionsKt.emptyList());
                                    if (dVarF7 != null) {
                                        iVar2.j().add(dVarF7);
                                    } else {
                                        Result.Companion companion2117 = Result.Companion;
                                        obj15 = Result.constructor-impl(Boxing.boxFloat(displayInfo6.d().xdpi));
                                        int iK1111116 = k();
                                        int iN212 = (iK1111116 * (n() + iK1111116)) % l();
                                        th13 = Result.exceptionOrNull-impl(obj15);
                                        if (th13 == null) {
                                            throw th13;
                                        }
                                        i5 = 1;
                                        iVar9 = iVar2;
                                        obj16 = Result.constructor-impl(obj15);
                                        if (Result.isSuccess-impl(obj16)) {
                                            if (obj16 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                jsonNull7 = JsonNull.INSTANCE;
                                            } else if (obj16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (String) obj16);
                                            } else if (obj16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Number) obj16);
                                            } else if (obj16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Boolean) obj16);
                                            } else {
                                                if (!(obj16 instanceof JsonElement)) {
                                                    IllegalArgumentException illegalArgumentException7 = new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                    int iK1111117 = k();
                                                    int iN11111 = (iK1111117 * (n() + iK1111117)) % l();
                                                    int iK21113 = k();
                                                    int iN11112 = (iK21113 * (n() + iK21113)) % l();
                                                    throw illegalArgumentException7;
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                jsonNull7 = (JsonElement) obj16;
                                                int iK21114 = ((k() + n()) * k()) % l();
                                                m();
                                            }
                                            jsonObjectBuilderH7.put(str8, jsonNull7);
                                        }
                                        th16 = Result.exceptionOrNull-impl(obj16);
                                        if (th16 != null) {
                                            s0.a aVar111110 = s0.a;
                                            aVar111110.h("Collection of attribute " + str8 + " failed.", new Object[0]);
                                            aVar111110.d(th16);
                                            b0.i.k(iVar2, str8, th16);
                                        }
                                        iVar2 = iVar9;
                                    }
                                    displayInfo7 = this.u;
                                    str9 = "ydpi";
                                    dVarF8 = b0.i.f(iVar2, "ydpi", CollectionsKt.emptyList());
                                    if (dVarF8 == null) {
                                        iVar2.j().add(dVarF8);
                                        int iK21115 = ((k() + n()) * k()) % l();
                                        m();
                                        iVar11 = iVar2;
                                    } else {
                                        Result.Companion companion3111 = Result.Companion;
                                        int iK21116 = k();
                                        int iN11113 = (iK21116 * (n() + iK21116)) % l();
                                        obj18 = Result.constructor-impl(Boxing.boxFloat(displayInfo7.d().ydpi));
                                        th15 = Result.exceptionOrNull-impl(obj18);
                                        if (th15 != null) {
                                            throw th15;
                                        }
                                        i9 = 1;
                                        iVar10 = iVar2;
                                        obj17 = Result.constructor-impl(obj18);
                                        if (Result.isSuccess-impl(obj17)) {
                                            if (obj17 == null) {
                                                jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                jsonNull8 = JsonNull.INSTANCE;
                                            } else if (obj17 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (String) obj17);
                                            } else if (obj17 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Number) obj17);
                                            } else if (obj17 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Boolean) obj17);
                                            } else {
                                                if (!(obj17 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                                                }
                                                jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                jsonNull8 = (JsonElement) obj17;
                                            }
                                            jsonObjectBuilderH8.put(str9, jsonNull8);
                                        }
                                        th18 = Result.exceptionOrNull-impl(obj17);
                                        if (th18 != null) {
                                            s0.a aVar111111 = s0.a;
                                            aVar111111.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar111111.d(th18);
                                            b0.i.k(iVar2, str9, th18);
                                        }
                                        iVar11 = iVar10;
                                    }
                                    Set of7 = SetsKt.setOf(g.k.a());
                                    gVar2 = this.v;
                                    dVarF9 = b0.i.f(iVar11, "user_interface_style", of7);
                                    if (dVarF9 == null) {
                                        iVar11.j().add(dVarF9);
                                    } else {
                                        Result.Companion companion3112 = Result.Companion;
                                        i6 = g.j(gVar2).getResources().getConfiguration().uiMode & 48;
                                        if (i6 == 16) {
                                            str11 = "nightmode_disabled";
                                        } else if (i6 != 32) {
                                            str11 = "nightmode_undefined";
                                        } else {
                                            str11 = "nightmode_enabled";
                                        }
                                        obj19 = Result.constructor-impl(str11);
                                        obj20 = obj19;
                                        th17 = Result.exceptionOrNull-impl(obj20);
                                        if (th17 != null) {
                                            throw th17;
                                        }
                                        str10 = "user_interface_style";
                                        obj21 = Result.constructor-impl(obj20);
                                        if (Result.isSuccess-impl(obj21)) {
                                            if (obj21 == null) {
                                                jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                jsonNull9 = JsonNull.INSTANCE;
                                            } else if (obj21 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) obj21);
                                            } else if (obj21 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) obj21);
                                            } else if (obj21 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) obj21);
                                            } else {
                                                if (obj21 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj21);
                                                }
                                                jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                jsonNull9 = (JsonElement) obj21;
                                            }
                                            jsonObjectBuilderH9.put(str10, jsonNull9);
                                        }
                                        th19 = Result.exceptionOrNull-impl(obj21);
                                        if (th19 != null) {
                                            s0.a aVar111112 = s0.a;
                                            aVar111112.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar111112.d(th19);
                                            b0.i.k(iVar11, str10, th19);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                case OppOrderState.REFUNDED /* 7 */:
                                    i3 = this.r;
                                    Throwable th72 = (Throwable) this.q;
                                    iVar2 = (b0.i) this.p;
                                    int iK37 = ((k() + n()) * k()) % l();
                                    m();
                                    str5 = (String) this.o;
                                    iVar6 = (b0.i) this.t;
                                    try {
                                        try {
                                            ResultKt.throwOnFailure(obj);
                                            obj9 = Result.constructor-impl(obj);
                                            break;
                                        } catch (Throwable th73) {
                                            Result.Companion companion47 = Result.Companion;
                                            obj9 = Result.constructor-impl(ResultKt.createFailure(th73));
                                        }
                                        Throwable th74 = Result.exceptionOrNull-impl(obj9);
                                        if (th74 != null) {
                                            s0.a aVar33 = s0.a;
                                            aVar33.h("Fallback for attribute " + str5 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                            aVar33.d(th74);
                                            throw th72;
                                        }
                                        obj10 = Result.constructor-impl(obj9);
                                        if (Result.isSuccess-impl(obj10)) {
                                            if (obj10 == null) {
                                                jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                jsonNull5 = JsonNull.INSTANCE;
                                            } else if (obj10 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (String) obj10);
                                            } else if (obj10 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Number) obj10);
                                            } else if (obj10 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Boolean) obj10);
                                            } else {
                                                if (!(obj10 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj10);
                                                }
                                                jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                jsonNull5 = (JsonElement) obj10;
                                            }
                                            jsonObjectBuilderH5.put(str5, jsonNull5);
                                        }
                                        th10 = Result.exceptionOrNull-impl(obj10);
                                        if (th10 != null) {
                                            s0.a aVar2110 = s0.a;
                                            aVar2110.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                                            aVar2110.d(th10);
                                            b0.i.k(iVar2, str5, th10);
                                        }
                                        iVar2 = iVar6;
                                        displayInfo4 = this.u;
                                        str6 = "density_dpi";
                                        dVarF5 = b0.i.f(iVar2, "density_dpi", CollectionsKt.emptyList());
                                        if (dVarF5 == null) {
                                            iVar2.j().add(dVarF5);
                                        } else {
                                            Result.Companion companion2118 = Result.Companion;
                                            obj11 = Result.constructor-impl(Boxing.boxFloat(displayInfo4.d().density));
                                            th9 = Result.exceptionOrNull-impl(obj11);
                                            if (th9 != null) {
                                                throw th9;
                                            }
                                            i4 = 1;
                                            iVar7 = iVar2;
                                            obj12 = Result.constructor-impl(obj11);
                                            if (Result.isSuccess-impl(obj12)) {
                                                if (obj12 == null) {
                                                    jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                    jsonNull6 = JsonNull.INSTANCE;
                                                } else if (obj12 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (String) obj12);
                                                } else if (obj12 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Number) obj12);
                                                } else if (obj12 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Boolean) obj12);
                                                } else {
                                                    if (obj12 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj12);
                                                    }
                                                    jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                    jsonNull6 = (JsonElement) obj12;
                                                }
                                                jsonObjectBuilderH6.put(str6, jsonNull6);
                                            }
                                            th12 = Result.exceptionOrNull-impl(obj12);
                                            if (th12 != null) {
                                                s0.a aVar2111 = s0.a;
                                                int iK1111118 = ((k() + n()) * k()) % l();
                                                m();
                                                aVar2111.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                                aVar2111.d(th12);
                                                b0.i.k(iVar2, str6, th12);
                                            }
                                            iVar2 = iVar7;
                                        }
                                        displayInfo5 = this.u;
                                        str7 = "scaled_density";
                                        dVarF6 = b0.i.f(iVar2, "scaled_density", CollectionsKt.emptyList());
                                        if (dVarF6 == null) {
                                            iVar2.j().add(dVarF6);
                                        } else {
                                            Result.Companion companion2119 = Result.Companion;
                                            obj14 = Result.constructor-impl(Boxing.boxFloat(displayInfo5.d().scaledDensity));
                                            th11 = Result.exceptionOrNull-impl(obj14);
                                            if (th11 == null) {
                                                throw th11;
                                            }
                                            int iK1111119 = ((k() + n()) * k()) % l();
                                            m();
                                            int iK11111110 = ((k() + n()) * k()) % l();
                                            m();
                                            i9 = 1;
                                            iVar8 = iVar2;
                                            obj13 = Result.constructor-impl(obj14);
                                            if (Result.isSuccess-impl(obj13)) {
                                                if (obj13 == null) {
                                                    b0.i.h(iVar2).put(str7, JsonNull.INSTANCE);
                                                } else if (obj13 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (String) obj13);
                                                } else if (obj13 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Number) obj13);
                                                } else if (obj13 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Boolean) obj13);
                                                } else {
                                                    if (obj13 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj13);
                                                    }
                                                    b0.i.h(iVar2).put(str7, (JsonElement) obj13);
                                                    int iK11111111 = k();
                                                    int iN213 = (iK11111111 * (n() + iK11111111)) % l();
                                                }
                                            }
                                            th14 = Result.exceptionOrNull-impl(obj13);
                                            if (th14 != null) {
                                                s0.a aVar2112 = s0.a;
                                                aVar2112.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                                aVar2112.d(th14);
                                                b0.i.k(iVar2, str7, th14);
                                            }
                                            iVar2 = iVar8;
                                        }
                                        displayInfo6 = this.u;
                                        str8 = "xdpi";
                                        dVarF7 = b0.i.f(iVar2, "xdpi", CollectionsKt.emptyList());
                                        if (dVarF7 != null) {
                                            iVar2.j().add(dVarF7);
                                        } else {
                                            Result.Companion companion21110 = Result.Companion;
                                            obj15 = Result.constructor-impl(Boxing.boxFloat(displayInfo6.d().xdpi));
                                            int iK11111112 = k();
                                            int iN214 = (iK11111112 * (n() + iK11111112)) % l();
                                            th13 = Result.exceptionOrNull-impl(obj15);
                                            if (th13 == null) {
                                                throw th13;
                                            }
                                            i5 = 1;
                                            iVar9 = iVar2;
                                            obj16 = Result.constructor-impl(obj15);
                                            if (Result.isSuccess-impl(obj16)) {
                                                if (obj16 == null) {
                                                    jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                    jsonNull7 = JsonNull.INSTANCE;
                                                } else if (obj16 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (String) obj16);
                                                } else if (obj16 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Number) obj16);
                                                } else if (obj16 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Boolean) obj16);
                                                } else {
                                                    if (!(obj16 instanceof JsonElement)) {
                                                        IllegalArgumentException illegalArgumentException8 = new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                        int iK11111113 = k();
                                                        int iN11114 = (iK11111113 * (n() + iK11111113)) % l();
                                                        int iK21117 = k();
                                                        int iN11115 = (iK21117 * (n() + iK21117)) % l();
                                                        throw illegalArgumentException8;
                                                    }
                                                    jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                    jsonNull7 = (JsonElement) obj16;
                                                    int iK21118 = ((k() + n()) * k()) % l();
                                                    m();
                                                }
                                                jsonObjectBuilderH7.put(str8, jsonNull7);
                                            }
                                            th16 = Result.exceptionOrNull-impl(obj16);
                                            if (th16 != null) {
                                                s0.a aVar111113 = s0.a;
                                                aVar111113.h("Collection of attribute " + str8 + " failed.", new Object[0]);
                                                aVar111113.d(th16);
                                                b0.i.k(iVar2, str8, th16);
                                            }
                                            iVar2 = iVar9;
                                        }
                                        displayInfo7 = this.u;
                                        str9 = "ydpi";
                                        dVarF8 = b0.i.f(iVar2, "ydpi", CollectionsKt.emptyList());
                                        if (dVarF8 == null) {
                                            iVar2.j().add(dVarF8);
                                            int iK21119 = ((k() + n()) * k()) % l();
                                            m();
                                            iVar11 = iVar2;
                                        } else {
                                            Result.Companion companion3113 = Result.Companion;
                                            int iK211110 = k();
                                            int iN11116 = (iK211110 * (n() + iK211110)) % l();
                                            obj18 = Result.constructor-impl(Boxing.boxFloat(displayInfo7.d().ydpi));
                                            th15 = Result.exceptionOrNull-impl(obj18);
                                            if (th15 != null) {
                                                throw th15;
                                            }
                                            i9 = 1;
                                            iVar10 = iVar2;
                                            obj17 = Result.constructor-impl(obj18);
                                            if (Result.isSuccess-impl(obj17)) {
                                                if (obj17 == null) {
                                                    jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                    jsonNull8 = JsonNull.INSTANCE;
                                                } else if (obj17 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (String) obj17);
                                                } else if (obj17 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Number) obj17);
                                                } else if (obj17 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Boolean) obj17);
                                                } else {
                                                    if (!(obj17 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                                                    }
                                                    jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                    jsonNull8 = (JsonElement) obj17;
                                                }
                                                jsonObjectBuilderH8.put(str9, jsonNull8);
                                            }
                                            th18 = Result.exceptionOrNull-impl(obj17);
                                            if (th18 != null) {
                                                s0.a aVar111114 = s0.a;
                                                aVar111114.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                                aVar111114.d(th18);
                                                b0.i.k(iVar2, str9, th18);
                                            }
                                            iVar11 = iVar10;
                                        }
                                        Set of8 = SetsKt.setOf(g.k.a());
                                        gVar2 = this.v;
                                        dVarF9 = b0.i.f(iVar11, "user_interface_style", of8);
                                        if (dVarF9 == null) {
                                            iVar11.j().add(dVarF9);
                                        } else {
                                            Result.Companion companion3114 = Result.Companion;
                                            i6 = g.j(gVar2).getResources().getConfiguration().uiMode & 48;
                                            if (i6 == 16) {
                                                str11 = "nightmode_disabled";
                                            } else if (i6 != 32) {
                                                str11 = "nightmode_undefined";
                                            } else {
                                                str11 = "nightmode_enabled";
                                            }
                                            obj19 = Result.constructor-impl(str11);
                                            obj20 = obj19;
                                            th17 = Result.exceptionOrNull-impl(obj20);
                                            if (th17 != null) {
                                                throw th17;
                                            }
                                            str10 = "user_interface_style";
                                            obj21 = Result.constructor-impl(obj20);
                                            if (Result.isSuccess-impl(obj21)) {
                                                if (obj21 == null) {
                                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                    jsonNull9 = JsonNull.INSTANCE;
                                                } else if (obj21 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) obj21);
                                                } else if (obj21 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) obj21);
                                                } else if (obj21 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) obj21);
                                                } else {
                                                    if (obj21 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj21);
                                                    }
                                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                    jsonNull9 = (JsonElement) obj21;
                                                }
                                                jsonObjectBuilderH9.put(str10, jsonNull9);
                                            }
                                            th19 = Result.exceptionOrNull-impl(obj21);
                                            if (th19 != null) {
                                                s0.a aVar111115 = s0.a;
                                                aVar111115.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                                aVar111115.d(th19);
                                                b0.i.k(iVar11, str10, th19);
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    } catch (Throwable th75) {
                                        th = th75;
                                        Result.Companion companion220 = Result.Companion;
                                        obj10 = Result.constructor-impl(ResultKt.createFailure(th));
                                    }
                                    break;
                                case 8:
                                    i4 = this.r;
                                    Throwable th76 = (Throwable) this.q;
                                    iVar2 = (b0.i) this.p;
                                    str6 = (String) this.o;
                                    iVar7 = (b0.i) this.t;
                                    try {
                                        try {
                                            ResultKt.throwOnFailure(obj);
                                            obj11 = Result.constructor-impl(obj);
                                            break;
                                        } catch (Throwable th77) {
                                            Result.Companion companion48 = Result.Companion;
                                            obj11 = Result.constructor-impl(ResultKt.createFailure(th77));
                                        }
                                        Throwable th78 = Result.exceptionOrNull-impl(obj11);
                                        if (th78 != null) {
                                            s0.a aVar34 = s0.a;
                                            aVar34.h("Fallback for attribute " + str6 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                            aVar34.d(th78);
                                            throw th76;
                                        }
                                        obj12 = Result.constructor-impl(obj11);
                                        if (Result.isSuccess-impl(obj12)) {
                                            if (obj12 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                jsonNull6 = JsonNull.INSTANCE;
                                            } else if (obj12 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (String) obj12);
                                            } else if (obj12 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Number) obj12);
                                            } else if (obj12 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Boolean) obj12);
                                            } else {
                                                if (obj12 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj12);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                jsonNull6 = (JsonElement) obj12;
                                            }
                                            jsonObjectBuilderH6.put(str6, jsonNull6);
                                        }
                                        th12 = Result.exceptionOrNull-impl(obj12);
                                        if (th12 != null) {
                                            s0.a aVar2113 = s0.a;
                                            int iK11111114 = ((k() + n()) * k()) % l();
                                            m();
                                            aVar2113.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                            aVar2113.d(th12);
                                            b0.i.k(iVar2, str6, th12);
                                        }
                                        iVar2 = iVar7;
                                        displayInfo5 = this.u;
                                        str7 = "scaled_density";
                                        dVarF6 = b0.i.f(iVar2, "scaled_density", CollectionsKt.emptyList());
                                        if (dVarF6 == null) {
                                            iVar2.j().add(dVarF6);
                                        } else {
                                            Result.Companion companion21111 = Result.Companion;
                                            obj14 = Result.constructor-impl(Boxing.boxFloat(displayInfo5.d().scaledDensity));
                                            th11 = Result.exceptionOrNull-impl(obj14);
                                            if (th11 == null) {
                                                throw th11;
                                            }
                                            int iK11111115 = ((k() + n()) * k()) % l();
                                            m();
                                            int iK11111116 = ((k() + n()) * k()) % l();
                                            m();
                                            i9 = 1;
                                            iVar8 = iVar2;
                                            obj13 = Result.constructor-impl(obj14);
                                            if (Result.isSuccess-impl(obj13)) {
                                                if (obj13 == null) {
                                                    b0.i.h(iVar2).put(str7, JsonNull.INSTANCE);
                                                } else if (obj13 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (String) obj13);
                                                } else if (obj13 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Number) obj13);
                                                } else if (obj13 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Boolean) obj13);
                                                } else {
                                                    if (obj13 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj13);
                                                    }
                                                    b0.i.h(iVar2).put(str7, (JsonElement) obj13);
                                                    int iK11111117 = k();
                                                    int iN215 = (iK11111117 * (n() + iK11111117)) % l();
                                                }
                                            }
                                            th14 = Result.exceptionOrNull-impl(obj13);
                                            if (th14 != null) {
                                                s0.a aVar2114 = s0.a;
                                                aVar2114.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                                aVar2114.d(th14);
                                                b0.i.k(iVar2, str7, th14);
                                            }
                                            iVar2 = iVar8;
                                        }
                                        displayInfo6 = this.u;
                                        str8 = "xdpi";
                                        dVarF7 = b0.i.f(iVar2, "xdpi", CollectionsKt.emptyList());
                                        if (dVarF7 != null) {
                                            iVar2.j().add(dVarF7);
                                        } else {
                                            Result.Companion companion21112 = Result.Companion;
                                            obj15 = Result.constructor-impl(Boxing.boxFloat(displayInfo6.d().xdpi));
                                            int iK11111118 = k();
                                            int iN216 = (iK11111118 * (n() + iK11111118)) % l();
                                            th13 = Result.exceptionOrNull-impl(obj15);
                                            if (th13 == null) {
                                                throw th13;
                                            }
                                            i5 = 1;
                                            iVar9 = iVar2;
                                            obj16 = Result.constructor-impl(obj15);
                                            if (Result.isSuccess-impl(obj16)) {
                                                if (obj16 == null) {
                                                    jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                    jsonNull7 = JsonNull.INSTANCE;
                                                } else if (obj16 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (String) obj16);
                                                } else if (obj16 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Number) obj16);
                                                } else if (obj16 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Boolean) obj16);
                                                } else {
                                                    if (!(obj16 instanceof JsonElement)) {
                                                        IllegalArgumentException illegalArgumentException9 = new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                        int iK11111119 = k();
                                                        int iN11117 = (iK11111119 * (n() + iK11111119)) % l();
                                                        int iK211111 = k();
                                                        int iN11118 = (iK211111 * (n() + iK211111)) % l();
                                                        throw illegalArgumentException9;
                                                    }
                                                    jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                    jsonNull7 = (JsonElement) obj16;
                                                    int iK211112 = ((k() + n()) * k()) % l();
                                                    m();
                                                }
                                                jsonObjectBuilderH7.put(str8, jsonNull7);
                                            }
                                            th16 = Result.exceptionOrNull-impl(obj16);
                                            if (th16 != null) {
                                                s0.a aVar111116 = s0.a;
                                                aVar111116.h("Collection of attribute " + str8 + " failed.", new Object[0]);
                                                aVar111116.d(th16);
                                                b0.i.k(iVar2, str8, th16);
                                            }
                                            iVar2 = iVar9;
                                        }
                                        displayInfo7 = this.u;
                                        str9 = "ydpi";
                                        dVarF8 = b0.i.f(iVar2, "ydpi", CollectionsKt.emptyList());
                                        if (dVarF8 == null) {
                                            iVar2.j().add(dVarF8);
                                            int iK211113 = ((k() + n()) * k()) % l();
                                            m();
                                            iVar11 = iVar2;
                                        } else {
                                            Result.Companion companion3115 = Result.Companion;
                                            int iK211114 = k();
                                            int iN11119 = (iK211114 * (n() + iK211114)) % l();
                                            obj18 = Result.constructor-impl(Boxing.boxFloat(displayInfo7.d().ydpi));
                                            th15 = Result.exceptionOrNull-impl(obj18);
                                            if (th15 != null) {
                                                throw th15;
                                            }
                                            i9 = 1;
                                            iVar10 = iVar2;
                                            obj17 = Result.constructor-impl(obj18);
                                            if (Result.isSuccess-impl(obj17)) {
                                                if (obj17 == null) {
                                                    jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                    jsonNull8 = JsonNull.INSTANCE;
                                                } else if (obj17 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (String) obj17);
                                                } else if (obj17 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Number) obj17);
                                                } else if (obj17 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Boolean) obj17);
                                                } else {
                                                    if (!(obj17 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                                                    }
                                                    jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                    jsonNull8 = (JsonElement) obj17;
                                                }
                                                jsonObjectBuilderH8.put(str9, jsonNull8);
                                            }
                                            th18 = Result.exceptionOrNull-impl(obj17);
                                            if (th18 != null) {
                                                s0.a aVar111117 = s0.a;
                                                aVar111117.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                                aVar111117.d(th18);
                                                b0.i.k(iVar2, str9, th18);
                                            }
                                            iVar11 = iVar10;
                                        }
                                        Set of9 = SetsKt.setOf(g.k.a());
                                        gVar2 = this.v;
                                        dVarF9 = b0.i.f(iVar11, "user_interface_style", of9);
                                        if (dVarF9 == null) {
                                            iVar11.j().add(dVarF9);
                                        } else {
                                            Result.Companion companion3116 = Result.Companion;
                                            i6 = g.j(gVar2).getResources().getConfiguration().uiMode & 48;
                                            if (i6 == 16) {
                                                str11 = "nightmode_disabled";
                                            } else if (i6 != 32) {
                                                str11 = "nightmode_undefined";
                                            } else {
                                                str11 = "nightmode_enabled";
                                            }
                                            obj19 = Result.constructor-impl(str11);
                                            obj20 = obj19;
                                            th17 = Result.exceptionOrNull-impl(obj20);
                                            if (th17 != null) {
                                                throw th17;
                                            }
                                            str10 = "user_interface_style";
                                            obj21 = Result.constructor-impl(obj20);
                                            if (Result.isSuccess-impl(obj21)) {
                                                if (obj21 == null) {
                                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                    jsonNull9 = JsonNull.INSTANCE;
                                                } else if (obj21 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) obj21);
                                                } else if (obj21 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) obj21);
                                                } else if (obj21 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) obj21);
                                                } else {
                                                    if (obj21 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj21);
                                                    }
                                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                    jsonNull9 = (JsonElement) obj21;
                                                }
                                                jsonObjectBuilderH9.put(str10, jsonNull9);
                                            }
                                            th19 = Result.exceptionOrNull-impl(obj21);
                                            if (th19 != null) {
                                                s0.a aVar111118 = s0.a;
                                                aVar111118.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                                aVar111118.d(th19);
                                                b0.i.k(iVar11, str10, th19);
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    } catch (Throwable th79) {
                                        th = th79;
                                        Result.Companion companion221 = Result.Companion;
                                        obj12 = Result.constructor-impl(ResultKt.createFailure(th));
                                    }
                                    break;
                                case OppOrderState.REFUND_FAILED /* 9 */:
                                    i9 = this.r;
                                    Throwable th80 = (Throwable) this.q;
                                    iVar2 = (b0.i) this.p;
                                    str7 = (String) this.o;
                                    iVar8 = (b0.i) this.t;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        obj14 = Result.constructor-impl(obj);
                                        break;
                                    } catch (Throwable th81) {
                                        Result.Companion companion49 = Result.Companion;
                                        obj14 = Result.constructor-impl(ResultKt.createFailure(th81));
                                    }
                                    Throwable th82 = Result.exceptionOrNull-impl(obj14);
                                    if (th82 != null) {
                                        s0.a aVar35 = s0.a;
                                        aVar35.h("Fallback for attribute " + str7 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                        aVar35.d(th82);
                                        throw th80;
                                    }
                                    obj13 = Result.constructor-impl(obj14);
                                    if (Result.isSuccess-impl(obj13)) {
                                        if (obj13 == null) {
                                            b0.i.h(iVar2).put(str7, JsonNull.INSTANCE);
                                        } else if (obj13 instanceof String) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (String) obj13);
                                        } else if (obj13 instanceof Number) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Number) obj13);
                                        } else if (obj13 instanceof Boolean) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Boolean) obj13);
                                        } else {
                                            if (obj13 instanceof JsonElement) {
                                                throw new IllegalArgumentException("The following value is of an unsupported type: " + obj13);
                                            }
                                            b0.i.h(iVar2).put(str7, (JsonElement) obj13);
                                            int iK111111110 = k();
                                            int iN217 = (iK111111110 * (n() + iK111111110)) % l();
                                        }
                                    }
                                    th14 = Result.exceptionOrNull-impl(obj13);
                                    if (th14 != null) {
                                        s0.a aVar2115 = s0.a;
                                        aVar2115.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                        aVar2115.d(th14);
                                        b0.i.k(iVar2, str7, th14);
                                    }
                                    iVar2 = iVar8;
                                    displayInfo6 = this.u;
                                    str8 = "xdpi";
                                    dVarF7 = b0.i.f(iVar2, "xdpi", CollectionsKt.emptyList());
                                    if (dVarF7 != null) {
                                        iVar2.j().add(dVarF7);
                                    } else {
                                        Result.Companion companion21113 = Result.Companion;
                                        obj15 = Result.constructor-impl(Boxing.boxFloat(displayInfo6.d().xdpi));
                                        int iK111111111 = k();
                                        int iN218 = (iK111111111 * (n() + iK111111111)) % l();
                                        th13 = Result.exceptionOrNull-impl(obj15);
                                        if (th13 == null) {
                                            throw th13;
                                        }
                                        i5 = 1;
                                        iVar9 = iVar2;
                                        obj16 = Result.constructor-impl(obj15);
                                        if (Result.isSuccess-impl(obj16)) {
                                            if (obj16 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                jsonNull7 = JsonNull.INSTANCE;
                                            } else if (obj16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (String) obj16);
                                            } else if (obj16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Number) obj16);
                                            } else if (obj16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Boolean) obj16);
                                            } else {
                                                if (!(obj16 instanceof JsonElement)) {
                                                    IllegalArgumentException illegalArgumentException10 = new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                    int iK111111112 = k();
                                                    int iN111110 = (iK111111112 * (n() + iK111111112)) % l();
                                                    int iK211115 = k();
                                                    int iN111111 = (iK211115 * (n() + iK211115)) % l();
                                                    throw illegalArgumentException10;
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                jsonNull7 = (JsonElement) obj16;
                                                int iK211116 = ((k() + n()) * k()) % l();
                                                m();
                                            }
                                            jsonObjectBuilderH7.put(str8, jsonNull7);
                                        }
                                        th16 = Result.exceptionOrNull-impl(obj16);
                                        if (th16 != null) {
                                            s0.a aVar111119 = s0.a;
                                            aVar111119.h("Collection of attribute " + str8 + " failed.", new Object[0]);
                                            aVar111119.d(th16);
                                            b0.i.k(iVar2, str8, th16);
                                        }
                                        iVar2 = iVar9;
                                    }
                                    displayInfo7 = this.u;
                                    str9 = "ydpi";
                                    dVarF8 = b0.i.f(iVar2, "ydpi", CollectionsKt.emptyList());
                                    if (dVarF8 == null) {
                                        iVar2.j().add(dVarF8);
                                        int iK211117 = ((k() + n()) * k()) % l();
                                        m();
                                        iVar11 = iVar2;
                                    } else {
                                        Result.Companion companion3117 = Result.Companion;
                                        int iK211118 = k();
                                        int iN111112 = (iK211118 * (n() + iK211118)) % l();
                                        obj18 = Result.constructor-impl(Boxing.boxFloat(displayInfo7.d().ydpi));
                                        th15 = Result.exceptionOrNull-impl(obj18);
                                        if (th15 != null) {
                                            throw th15;
                                        }
                                        i9 = 1;
                                        iVar10 = iVar2;
                                        obj17 = Result.constructor-impl(obj18);
                                        if (Result.isSuccess-impl(obj17)) {
                                            if (obj17 == null) {
                                                jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                jsonNull8 = JsonNull.INSTANCE;
                                            } else if (obj17 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (String) obj17);
                                            } else if (obj17 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Number) obj17);
                                            } else if (obj17 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Boolean) obj17);
                                            } else {
                                                if (!(obj17 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                                                }
                                                jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                jsonNull8 = (JsonElement) obj17;
                                            }
                                            jsonObjectBuilderH8.put(str9, jsonNull8);
                                        }
                                        th18 = Result.exceptionOrNull-impl(obj17);
                                        if (th18 != null) {
                                            s0.a aVar1111110 = s0.a;
                                            aVar1111110.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar1111110.d(th18);
                                            b0.i.k(iVar2, str9, th18);
                                        }
                                        iVar11 = iVar10;
                                    }
                                    Set of10 = SetsKt.setOf(g.k.a());
                                    gVar2 = this.v;
                                    dVarF9 = b0.i.f(iVar11, "user_interface_style", of10);
                                    if (dVarF9 == null) {
                                        iVar11.j().add(dVarF9);
                                    } else {
                                        Result.Companion companion3118 = Result.Companion;
                                        i6 = g.j(gVar2).getResources().getConfiguration().uiMode & 48;
                                        if (i6 == 16) {
                                            str11 = "nightmode_disabled";
                                        } else if (i6 != 32) {
                                            str11 = "nightmode_undefined";
                                        } else {
                                            str11 = "nightmode_enabled";
                                        }
                                        obj19 = Result.constructor-impl(str11);
                                        obj20 = obj19;
                                        th17 = Result.exceptionOrNull-impl(obj20);
                                        if (th17 != null) {
                                            throw th17;
                                        }
                                        str10 = "user_interface_style";
                                        obj21 = Result.constructor-impl(obj20);
                                        if (Result.isSuccess-impl(obj21)) {
                                            if (obj21 == null) {
                                                jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                jsonNull9 = JsonNull.INSTANCE;
                                            } else if (obj21 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) obj21);
                                            } else if (obj21 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) obj21);
                                            } else if (obj21 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) obj21);
                                            } else {
                                                if (obj21 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj21);
                                                }
                                                jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                jsonNull9 = (JsonElement) obj21;
                                            }
                                            jsonObjectBuilderH9.put(str10, jsonNull9);
                                        }
                                        th19 = Result.exceptionOrNull-impl(obj21);
                                        if (th19 != null) {
                                            s0.a aVar1111111 = s0.a;
                                            aVar1111111.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar1111111.d(th19);
                                            b0.i.k(iVar11, str10, th19);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                case OppOrderState.SETTLEMENT_FAILED /* 10 */:
                                    i5 = this.r;
                                    Throwable th83 = (Throwable) this.q;
                                    iVar2 = (b0.i) this.p;
                                    str8 = (String) this.o;
                                    iVar9 = (b0.i) this.t;
                                    try {
                                        try {
                                            ResultKt.throwOnFailure(obj);
                                            obj15 = Result.constructor-impl(obj);
                                            break;
                                        } catch (Throwable th84) {
                                            Result.Companion companion50 = Result.Companion;
                                            obj15 = Result.constructor-impl(ResultKt.createFailure(th84));
                                        }
                                        Throwable th85 = Result.exceptionOrNull-impl(obj15);
                                        if (th85 != null) {
                                            s0.a aVar36 = s0.a;
                                            aVar36.h("Fallback for attribute " + str8 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                            aVar36.d(th85);
                                            throw th83;
                                        }
                                        obj16 = Result.constructor-impl(obj15);
                                        if (Result.isSuccess-impl(obj16)) {
                                            if (obj16 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                jsonNull7 = JsonNull.INSTANCE;
                                            } else if (obj16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (String) obj16);
                                            } else if (obj16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Number) obj16);
                                            } else if (obj16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Boolean) obj16);
                                            } else {
                                                if (!(obj16 instanceof JsonElement)) {
                                                    IllegalArgumentException illegalArgumentException11 = new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                    int iK111111113 = k();
                                                    int iN111113 = (iK111111113 * (n() + iK111111113)) % l();
                                                    int iK211119 = k();
                                                    int iN111114 = (iK211119 * (n() + iK211119)) % l();
                                                    throw illegalArgumentException11;
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                jsonNull7 = (JsonElement) obj16;
                                                int iK2111110 = ((k() + n()) * k()) % l();
                                                m();
                                            }
                                            jsonObjectBuilderH7.put(str8, jsonNull7);
                                        }
                                        th16 = Result.exceptionOrNull-impl(obj16);
                                        if (th16 != null) {
                                            s0.a aVar1111112 = s0.a;
                                            aVar1111112.h("Collection of attribute " + str8 + " failed.", new Object[0]);
                                            aVar1111112.d(th16);
                                            b0.i.k(iVar2, str8, th16);
                                        }
                                        iVar2 = iVar9;
                                        displayInfo7 = this.u;
                                        str9 = "ydpi";
                                        dVarF8 = b0.i.f(iVar2, "ydpi", CollectionsKt.emptyList());
                                        if (dVarF8 == null) {
                                            iVar2.j().add(dVarF8);
                                            int iK2111111 = ((k() + n()) * k()) % l();
                                            m();
                                            iVar11 = iVar2;
                                        } else {
                                            Result.Companion companion3119 = Result.Companion;
                                            int iK2111112 = k();
                                            int iN111115 = (iK2111112 * (n() + iK2111112)) % l();
                                            obj18 = Result.constructor-impl(Boxing.boxFloat(displayInfo7.d().ydpi));
                                            th15 = Result.exceptionOrNull-impl(obj18);
                                            if (th15 != null) {
                                                throw th15;
                                            }
                                            i9 = 1;
                                            iVar10 = iVar2;
                                            obj17 = Result.constructor-impl(obj18);
                                            if (Result.isSuccess-impl(obj17)) {
                                                if (obj17 == null) {
                                                    jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                    jsonNull8 = JsonNull.INSTANCE;
                                                } else if (obj17 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (String) obj17);
                                                } else if (obj17 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Number) obj17);
                                                } else if (obj17 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Boolean) obj17);
                                                } else {
                                                    if (!(obj17 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                                                    }
                                                    jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                    jsonNull8 = (JsonElement) obj17;
                                                }
                                                jsonObjectBuilderH8.put(str9, jsonNull8);
                                            }
                                            th18 = Result.exceptionOrNull-impl(obj17);
                                            if (th18 != null) {
                                                s0.a aVar1111113 = s0.a;
                                                aVar1111113.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                                aVar1111113.d(th18);
                                                b0.i.k(iVar2, str9, th18);
                                            }
                                            iVar11 = iVar10;
                                        }
                                        Set of11 = SetsKt.setOf(g.k.a());
                                        gVar2 = this.v;
                                        dVarF9 = b0.i.f(iVar11, "user_interface_style", of11);
                                        if (dVarF9 == null) {
                                            iVar11.j().add(dVarF9);
                                        } else {
                                            Result.Companion companion31110 = Result.Companion;
                                            i6 = g.j(gVar2).getResources().getConfiguration().uiMode & 48;
                                            if (i6 == 16) {
                                                str11 = "nightmode_disabled";
                                            } else if (i6 != 32) {
                                                str11 = "nightmode_undefined";
                                            } else {
                                                str11 = "nightmode_enabled";
                                            }
                                            obj19 = Result.constructor-impl(str11);
                                            obj20 = obj19;
                                            th17 = Result.exceptionOrNull-impl(obj20);
                                            if (th17 != null) {
                                                throw th17;
                                            }
                                            str10 = "user_interface_style";
                                            obj21 = Result.constructor-impl(obj20);
                                            if (Result.isSuccess-impl(obj21)) {
                                                if (obj21 == null) {
                                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                    jsonNull9 = JsonNull.INSTANCE;
                                                } else if (obj21 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) obj21);
                                                } else if (obj21 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) obj21);
                                                } else if (obj21 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) obj21);
                                                } else {
                                                    if (obj21 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj21);
                                                    }
                                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                    jsonNull9 = (JsonElement) obj21;
                                                }
                                                jsonObjectBuilderH9.put(str10, jsonNull9);
                                            }
                                            th19 = Result.exceptionOrNull-impl(obj21);
                                            if (th19 != null) {
                                                s0.a aVar1111114 = s0.a;
                                                aVar1111114.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                                aVar1111114.d(th19);
                                                b0.i.k(iVar11, str10, th19);
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    } catch (Throwable th86) {
                                        th = th86;
                                        Result.Companion companion320 = Result.Companion;
                                        obj16 = Result.constructor-impl(ResultKt.createFailure(th));
                                    }
                                    break;
                                case OppOrderState.NOT_COLLECTED /* 11 */:
                                    i9 = this.r;
                                    Throwable th87 = (Throwable) this.q;
                                    iVar2 = (b0.i) this.p;
                                    str9 = (String) this.o;
                                    iVar10 = (b0.i) this.t;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        obj18 = Result.constructor-impl(obj);
                                        break;
                                    } catch (Throwable th88) {
                                        Result.Companion companion51 = Result.Companion;
                                        obj18 = Result.constructor-impl(ResultKt.createFailure(th88));
                                    }
                                    Throwable th89 = Result.exceptionOrNull-impl(obj18);
                                    if (th89 != null) {
                                        s0.a aVar37 = s0.a;
                                        aVar37.h("Fallback for attribute " + str9 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                        aVar37.d(th89);
                                        throw th87;
                                    }
                                    obj17 = Result.constructor-impl(obj18);
                                    if (Result.isSuccess-impl(obj17)) {
                                        if (obj17 == null) {
                                            jsonObjectBuilderH8 = b0.i.h(iVar2);
                                            jsonNull8 = JsonNull.INSTANCE;
                                        } else if (obj17 instanceof String) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (String) obj17);
                                        } else if (obj17 instanceof Number) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Number) obj17);
                                        } else if (obj17 instanceof Boolean) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Boolean) obj17);
                                        } else {
                                            if (!(obj17 instanceof JsonElement)) {
                                                throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                                            }
                                            jsonObjectBuilderH8 = b0.i.h(iVar2);
                                            jsonNull8 = (JsonElement) obj17;
                                        }
                                        jsonObjectBuilderH8.put(str9, jsonNull8);
                                    }
                                    th18 = Result.exceptionOrNull-impl(obj17);
                                    if (th18 != null) {
                                        s0.a aVar1111115 = s0.a;
                                        aVar1111115.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                        aVar1111115.d(th18);
                                        b0.i.k(iVar2, str9, th18);
                                    }
                                    iVar11 = iVar10;
                                    Set of12 = SetsKt.setOf(g.k.a());
                                    gVar2 = this.v;
                                    dVarF9 = b0.i.f(iVar11, "user_interface_style", of12);
                                    if (dVarF9 == null) {
                                        iVar11.j().add(dVarF9);
                                    } else {
                                        Result.Companion companion31111 = Result.Companion;
                                        i6 = g.j(gVar2).getResources().getConfiguration().uiMode & 48;
                                        if (i6 == 16) {
                                            str11 = "nightmode_disabled";
                                        } else if (i6 != 32) {
                                            str11 = "nightmode_undefined";
                                        } else {
                                            str11 = "nightmode_enabled";
                                        }
                                        obj19 = Result.constructor-impl(str11);
                                        obj20 = obj19;
                                        th17 = Result.exceptionOrNull-impl(obj20);
                                        if (th17 != null) {
                                            throw th17;
                                        }
                                        str10 = "user_interface_style";
                                        obj21 = Result.constructor-impl(obj20);
                                        if (Result.isSuccess-impl(obj21)) {
                                            if (obj21 == null) {
                                                jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                jsonNull9 = JsonNull.INSTANCE;
                                            } else if (obj21 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) obj21);
                                            } else if (obj21 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) obj21);
                                            } else if (obj21 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) obj21);
                                            } else {
                                                if (obj21 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj21);
                                                }
                                                jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                jsonNull9 = (JsonElement) obj21;
                                            }
                                            jsonObjectBuilderH9.put(str10, jsonNull9);
                                        }
                                        th19 = Result.exceptionOrNull-impl(obj21);
                                        if (th19 != null) {
                                            s0.a aVar1111116 = s0.a;
                                            aVar1111116.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar1111116.d(th19);
                                            b0.i.k(iVar11, str10, th19);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                case 12:
                                    i11 = this.r;
                                    Throwable th90 = (Throwable) this.p;
                                    iVar11 = (b0.i) this.o;
                                    str10 = (String) this.t;
                                    try {
                                        try {
                                            ResultKt.throwOnFailure(obj);
                                            obj20 = Result.constructor-impl(obj);
                                            break;
                                        } catch (Throwable th91) {
                                            Result.Companion companion52 = Result.Companion;
                                            obj20 = Result.constructor-impl(ResultKt.createFailure(th91));
                                        }
                                        Throwable th92 = Result.exceptionOrNull-impl(obj20);
                                        if (th92 != null) {
                                            s0.a aVar38 = s0.a;
                                            aVar38.h("Fallback for attribute " + str10 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                            aVar38.d(th92);
                                            throw th90;
                                        }
                                        obj21 = Result.constructor-impl(obj20);
                                        if (Result.isSuccess-impl(obj21)) {
                                            if (obj21 == null) {
                                                jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                jsonNull9 = JsonNull.INSTANCE;
                                            } else if (obj21 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) obj21);
                                            } else if (obj21 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) obj21);
                                            } else if (obj21 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) obj21);
                                            } else {
                                                if (obj21 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj21);
                                                }
                                                jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                jsonNull9 = (JsonElement) obj21;
                                            }
                                            jsonObjectBuilderH9.put(str10, jsonNull9);
                                        }
                                        th19 = Result.exceptionOrNull-impl(obj21);
                                        if (th19 != null) {
                                            s0.a aVar1111117 = s0.a;
                                            aVar1111117.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar1111117.d(th19);
                                            b0.i.k(iVar11, str10, th19);
                                        }
                                        return Unit.INSTANCE;
                                    } catch (Throwable th93) {
                                        th = th93;
                                        Result.Companion companion321 = Result.Companion;
                                        obj21 = Result.constructor-impl(ResultKt.createFailure(th));
                                    }
                                    break;
                                default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } catch (Throwable th94) {
                            th = th94;
                        }
                    } catch (Throwable th95) {
                        th = th95;
                        Result.Companion companion322 = Result.Companion;
                        obj17 = Result.constructor-impl(ResultKt.createFailure(th));
                        if (Result.isSuccess-impl(obj17)) {
                            if (obj17 == null) {
                                jsonObjectBuilderH8 = b0.i.h(iVar2);
                                jsonNull8 = JsonNull.INSTANCE;
                            } else if (obj17 instanceof String) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (String) obj17);
                            } else if (obj17 instanceof Number) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Number) obj17);
                            } else if (obj17 instanceof Boolean) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Boolean) obj17);
                            } else {
                                if (!(obj17 instanceof JsonElement)) {
                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                                }
                                jsonObjectBuilderH8 = b0.i.h(iVar2);
                                jsonNull8 = (JsonElement) obj17;
                            }
                            jsonObjectBuilderH8.put(str9, jsonNull8);
                        }
                        th18 = Result.exceptionOrNull-impl(obj17);
                        if (th18 != null) {
                            s0.a aVar1111118 = s0.a;
                            aVar1111118.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                            aVar1111118.d(th18);
                            b0.i.k(iVar2, str9, th18);
                        }
                        iVar11 = iVar10;
                        Set of13 = SetsKt.setOf(g.k.a());
                        gVar2 = this.v;
                        dVarF9 = b0.i.f(iVar11, "user_interface_style", of13);
                        if (dVarF9 == null) {
                            iVar11.j().add(dVarF9);
                        } else {
                            Result.Companion companion31112 = Result.Companion;
                            i6 = g.j(gVar2).getResources().getConfiguration().uiMode & 48;
                            if (i6 == 16) {
                                str11 = "nightmode_disabled";
                            } else if (i6 != 32) {
                                str11 = "nightmode_undefined";
                            } else {
                                str11 = "nightmode_enabled";
                            }
                            obj19 = Result.constructor-impl(str11);
                            obj20 = obj19;
                            th17 = Result.exceptionOrNull-impl(obj20);
                            if (th17 != null) {
                                throw th17;
                            }
                            str10 = "user_interface_style";
                            obj21 = Result.constructor-impl(obj20);
                            if (Result.isSuccess-impl(obj21)) {
                                if (obj21 == null) {
                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                    jsonNull9 = JsonNull.INSTANCE;
                                } else if (obj21 instanceof String) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) obj21);
                                } else if (obj21 instanceof Number) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) obj21);
                                } else if (obj21 instanceof Boolean) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) obj21);
                                } else {
                                    if (obj21 instanceof JsonElement) {
                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj21);
                                    }
                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                    jsonNull9 = (JsonElement) obj21;
                                }
                                jsonObjectBuilderH9.put(str10, jsonNull9);
                            }
                            th19 = Result.exceptionOrNull-impl(obj21);
                            if (th19 != null) {
                                s0.a aVar1111119 = s0.a;
                                aVar1111119.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                aVar1111119.d(th19);
                                b0.i.k(iVar11, str10, th19);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                } catch (Throwable th96) {
                    th = th96;
                    Result.Companion companion122 = Result.Companion;
                    obj7 = Result.constructor-impl(ResultKt.createFailure(th));
                    if (Result.isSuccess-impl(obj7)) {
                        if (obj7 == null) {
                            jsonObjectBuilderH4 = b0.i.h(iVar2);
                            jsonNull4 = JsonNull.INSTANCE;
                        } else if (obj7 instanceof String) {
                            JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (String) obj7);
                        } else if (obj7 instanceof Number) {
                            JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Number) obj7);
                        } else if (obj7 instanceof Boolean) {
                            JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Boolean) obj7);
                        } else {
                            if (obj7 instanceof JsonElement) {
                                throw new IllegalArgumentException("The following value is of an unsupported type: " + obj7);
                            }
                            jsonObjectBuilderH4 = b0.i.h(iVar2);
                            jsonNull4 = (JsonElement) obj7;
                        }
                        jsonObjectBuilderH4.put(str4, jsonNull4);
                    }
                    th8 = Result.exceptionOrNull-impl(obj7);
                    if (th8 != null) {
                        s0.a aVar111120 = s0.a;
                        aVar111120.h("Collection of attribute " + str4 + " failed.", new Object[0]);
                        aVar111120.d(th8);
                        b0.i.k(iVar2, str4, th8);
                    }
                    iVar2 = iVar5;
                    displayInfo3 = this.u;
                    str5 = "density";
                    dVarF4 = b0.i.f(iVar2, "density", CollectionsKt.emptyList());
                    if (dVarF4 == null) {
                        iVar2.j().add(dVarF4);
                    } else {
                        Result.Companion companion1118 = Result.Companion;
                        obj9 = Result.constructor-impl(Boxing.boxInt(displayInfo3.d().densityDpi));
                        th7 = Result.exceptionOrNull-impl(obj9);
                        if (th7 == null) {
                            throw th7;
                        }
                        i3 = 1;
                        iVar6 = iVar2;
                        obj10 = Result.constructor-impl(obj9);
                        if (Result.isSuccess-impl(obj10)) {
                            if (obj10 == null) {
                                jsonObjectBuilderH5 = b0.i.h(iVar2);
                                jsonNull5 = JsonNull.INSTANCE;
                            } else if (obj10 instanceof String) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (String) obj10);
                            } else if (obj10 instanceof Number) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Number) obj10);
                            } else if (obj10 instanceof Boolean) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Boolean) obj10);
                            } else {
                                if (!(obj10 instanceof JsonElement)) {
                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj10);
                                }
                                jsonObjectBuilderH5 = b0.i.h(iVar2);
                                jsonNull5 = (JsonElement) obj10;
                            }
                            jsonObjectBuilderH5.put(str5, jsonNull5);
                        }
                        th10 = Result.exceptionOrNull-impl(obj10);
                        if (th10 != null) {
                            s0.a aVar2116 = s0.a;
                            aVar2116.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                            aVar2116.d(th10);
                            b0.i.k(iVar2, str5, th10);
                        }
                        iVar2 = iVar6;
                    }
                    displayInfo4 = this.u;
                    str6 = "density_dpi";
                    dVarF5 = b0.i.f(iVar2, "density_dpi", CollectionsKt.emptyList());
                    if (dVarF5 == null) {
                        iVar2.j().add(dVarF5);
                    } else {
                        Result.Companion companion21114 = Result.Companion;
                        obj11 = Result.constructor-impl(Boxing.boxFloat(displayInfo4.d().density));
                        th9 = Result.exceptionOrNull-impl(obj11);
                        if (th9 != null) {
                            throw th9;
                        }
                        i4 = 1;
                        iVar7 = iVar2;
                        obj12 = Result.constructor-impl(obj11);
                        if (Result.isSuccess-impl(obj12)) {
                            if (obj12 == null) {
                                jsonObjectBuilderH6 = b0.i.h(iVar2);
                                jsonNull6 = JsonNull.INSTANCE;
                            } else if (obj12 instanceof String) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (String) obj12);
                            } else if (obj12 instanceof Number) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Number) obj12);
                            } else if (obj12 instanceof Boolean) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Boolean) obj12);
                            } else {
                                if (obj12 instanceof JsonElement) {
                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj12);
                                }
                                jsonObjectBuilderH6 = b0.i.h(iVar2);
                                jsonNull6 = (JsonElement) obj12;
                            }
                            jsonObjectBuilderH6.put(str6, jsonNull6);
                        }
                        th12 = Result.exceptionOrNull-impl(obj12);
                        if (th12 != null) {
                            s0.a aVar2117 = s0.a;
                            int iK111111114 = ((k() + n()) * k()) % l();
                            m();
                            aVar2117.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                            aVar2117.d(th12);
                            b0.i.k(iVar2, str6, th12);
                        }
                        iVar2 = iVar7;
                    }
                    displayInfo5 = this.u;
                    str7 = "scaled_density";
                    dVarF6 = b0.i.f(iVar2, "scaled_density", CollectionsKt.emptyList());
                    if (dVarF6 == null) {
                        iVar2.j().add(dVarF6);
                    } else {
                        Result.Companion companion21115 = Result.Companion;
                        obj14 = Result.constructor-impl(Boxing.boxFloat(displayInfo5.d().scaledDensity));
                        th11 = Result.exceptionOrNull-impl(obj14);
                        if (th11 == null) {
                            throw th11;
                        }
                        int iK111111115 = ((k() + n()) * k()) % l();
                        m();
                        int iK111111116 = ((k() + n()) * k()) % l();
                        m();
                        i9 = 1;
                        iVar8 = iVar2;
                        obj13 = Result.constructor-impl(obj14);
                        if (Result.isSuccess-impl(obj13)) {
                            if (obj13 == null) {
                                b0.i.h(iVar2).put(str7, JsonNull.INSTANCE);
                            } else if (obj13 instanceof String) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (String) obj13);
                            } else if (obj13 instanceof Number) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Number) obj13);
                            } else if (obj13 instanceof Boolean) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Boolean) obj13);
                            } else {
                                if (obj13 instanceof JsonElement) {
                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj13);
                                }
                                b0.i.h(iVar2).put(str7, (JsonElement) obj13);
                                int iK111111117 = k();
                                int iN219 = (iK111111117 * (n() + iK111111117)) % l();
                            }
                        }
                        th14 = Result.exceptionOrNull-impl(obj13);
                        if (th14 != null) {
                            s0.a aVar2118 = s0.a;
                            aVar2118.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                            aVar2118.d(th14);
                            b0.i.k(iVar2, str7, th14);
                        }
                        iVar2 = iVar8;
                    }
                    displayInfo6 = this.u;
                    str8 = "xdpi";
                    dVarF7 = b0.i.f(iVar2, "xdpi", CollectionsKt.emptyList());
                    if (dVarF7 != null) {
                        iVar2.j().add(dVarF7);
                    } else {
                        Result.Companion companion21116 = Result.Companion;
                        obj15 = Result.constructor-impl(Boxing.boxFloat(displayInfo6.d().xdpi));
                        int iK111111118 = k();
                        int iN2110 = (iK111111118 * (n() + iK111111118)) % l();
                        th13 = Result.exceptionOrNull-impl(obj15);
                        if (th13 == null) {
                            throw th13;
                        }
                        i5 = 1;
                        iVar9 = iVar2;
                        obj16 = Result.constructor-impl(obj15);
                        if (Result.isSuccess-impl(obj16)) {
                            if (obj16 == null) {
                                jsonObjectBuilderH7 = b0.i.h(iVar2);
                                jsonNull7 = JsonNull.INSTANCE;
                            } else if (obj16 instanceof String) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (String) obj16);
                            } else if (obj16 instanceof Number) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Number) obj16);
                            } else if (obj16 instanceof Boolean) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Boolean) obj16);
                            } else {
                                if (!(obj16 instanceof JsonElement)) {
                                    IllegalArgumentException illegalArgumentException12 = new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                    int iK111111119 = k();
                                    int iN111116 = (iK111111119 * (n() + iK111111119)) % l();
                                    int iK2111113 = k();
                                    int iN111117 = (iK2111113 * (n() + iK2111113)) % l();
                                    throw illegalArgumentException12;
                                }
                                jsonObjectBuilderH7 = b0.i.h(iVar2);
                                jsonNull7 = (JsonElement) obj16;
                                int iK2111114 = ((k() + n()) * k()) % l();
                                m();
                            }
                            jsonObjectBuilderH7.put(str8, jsonNull7);
                        }
                        th16 = Result.exceptionOrNull-impl(obj16);
                        if (th16 != null) {
                            s0.a aVar11111110 = s0.a;
                            aVar11111110.h("Collection of attribute " + str8 + " failed.", new Object[0]);
                            aVar11111110.d(th16);
                            b0.i.k(iVar2, str8, th16);
                        }
                        iVar2 = iVar9;
                    }
                    displayInfo7 = this.u;
                    str9 = "ydpi";
                    dVarF8 = b0.i.f(iVar2, "ydpi", CollectionsKt.emptyList());
                    if (dVarF8 == null) {
                        iVar2.j().add(dVarF8);
                        int iK2111115 = ((k() + n()) * k()) % l();
                        m();
                        iVar11 = iVar2;
                    } else {
                        Result.Companion companion31113 = Result.Companion;
                        int iK2111116 = k();
                        int iN111118 = (iK2111116 * (n() + iK2111116)) % l();
                        obj18 = Result.constructor-impl(Boxing.boxFloat(displayInfo7.d().ydpi));
                        th15 = Result.exceptionOrNull-impl(obj18);
                        if (th15 != null) {
                            throw th15;
                        }
                        i9 = 1;
                        iVar10 = iVar2;
                        obj17 = Result.constructor-impl(obj18);
                        if (Result.isSuccess-impl(obj17)) {
                            if (obj17 == null) {
                                jsonObjectBuilderH8 = b0.i.h(iVar2);
                                jsonNull8 = JsonNull.INSTANCE;
                            } else if (obj17 instanceof String) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (String) obj17);
                            } else if (obj17 instanceof Number) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Number) obj17);
                            } else if (obj17 instanceof Boolean) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Boolean) obj17);
                            } else {
                                if (!(obj17 instanceof JsonElement)) {
                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                                }
                                jsonObjectBuilderH8 = b0.i.h(iVar2);
                                jsonNull8 = (JsonElement) obj17;
                            }
                            jsonObjectBuilderH8.put(str9, jsonNull8);
                        }
                        th18 = Result.exceptionOrNull-impl(obj17);
                        if (th18 != null) {
                            s0.a aVar11111111 = s0.a;
                            aVar11111111.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                            aVar11111111.d(th18);
                            b0.i.k(iVar2, str9, th18);
                        }
                        iVar11 = iVar10;
                    }
                    Set of14 = SetsKt.setOf(g.k.a());
                    gVar2 = this.v;
                    dVarF9 = b0.i.f(iVar11, "user_interface_style", of14);
                    if (dVarF9 == null) {
                        iVar11.j().add(dVarF9);
                    } else {
                        Result.Companion companion31114 = Result.Companion;
                        i6 = g.j(gVar2).getResources().getConfiguration().uiMode & 48;
                        if (i6 == 16) {
                            str11 = "nightmode_disabled";
                        } else if (i6 != 32) {
                            str11 = "nightmode_undefined";
                        } else {
                            str11 = "nightmode_enabled";
                        }
                        obj19 = Result.constructor-impl(str11);
                        obj20 = obj19;
                        th17 = Result.exceptionOrNull-impl(obj20);
                        if (th17 != null) {
                            throw th17;
                        }
                        str10 = "user_interface_style";
                        obj21 = Result.constructor-impl(obj20);
                        if (Result.isSuccess-impl(obj21)) {
                            if (obj21 == null) {
                                jsonObjectBuilderH9 = b0.i.h(iVar11);
                                jsonNull9 = JsonNull.INSTANCE;
                            } else if (obj21 instanceof String) {
                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) obj21);
                            } else if (obj21 instanceof Number) {
                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) obj21);
                            } else if (obj21 instanceof Boolean) {
                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) obj21);
                            } else {
                                if (obj21 instanceof JsonElement) {
                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj21);
                                }
                                jsonObjectBuilderH9 = b0.i.h(iVar11);
                                jsonNull9 = (JsonElement) obj21;
                            }
                            jsonObjectBuilderH9.put(str10, jsonNull9);
                        }
                        th19 = Result.exceptionOrNull-impl(obj21);
                        if (th19 != null) {
                            s0.a aVar11111112 = s0.a;
                            aVar11111112.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                            aVar11111112.d(th19);
                            b0.i.k(iVar11, str10, th19);
                        }
                    }
                    return Unit.INSTANCE;
                }
            } catch (Throwable th97) {
                th = th97;
                Result.Companion companion222 = Result.Companion;
                obj13 = Result.constructor-impl(ResultKt.createFailure(th));
                if (Result.isSuccess-impl(obj13)) {
                    if (obj13 == null) {
                        b0.i.h(iVar2).put(str7, JsonNull.INSTANCE);
                    } else if (obj13 instanceof String) {
                        JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (String) obj13);
                    } else if (obj13 instanceof Number) {
                        JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Number) obj13);
                    } else if (obj13 instanceof Boolean) {
                        JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Boolean) obj13);
                    } else {
                        if (obj13 instanceof JsonElement) {
                            throw new IllegalArgumentException("The following value is of an unsupported type: " + obj13);
                        }
                        b0.i.h(iVar2).put(str7, (JsonElement) obj13);
                        int iK1111111110 = k();
                        int iN2111 = (iK1111111110 * (n() + iK1111111110)) % l();
                    }
                }
                th14 = Result.exceptionOrNull-impl(obj13);
                if (th14 != null) {
                    s0.a aVar2119 = s0.a;
                    aVar2119.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                    aVar2119.d(th14);
                    b0.i.k(iVar2, str7, th14);
                }
                iVar2 = iVar8;
                displayInfo6 = this.u;
                str8 = "xdpi";
                dVarF7 = b0.i.f(iVar2, "xdpi", CollectionsKt.emptyList());
                if (dVarF7 != null) {
                    iVar2.j().add(dVarF7);
                } else {
                    Result.Companion companion21117 = Result.Companion;
                    obj15 = Result.constructor-impl(Boxing.boxFloat(displayInfo6.d().xdpi));
                    int iK1111111111 = k();
                    int iN2112 = (iK1111111111 * (n() + iK1111111111)) % l();
                    th13 = Result.exceptionOrNull-impl(obj15);
                    if (th13 == null) {
                        throw th13;
                    }
                    i5 = 1;
                    iVar9 = iVar2;
                    obj16 = Result.constructor-impl(obj15);
                    if (Result.isSuccess-impl(obj16)) {
                        if (obj16 == null) {
                            jsonObjectBuilderH7 = b0.i.h(iVar2);
                            jsonNull7 = JsonNull.INSTANCE;
                        } else if (obj16 instanceof String) {
                            JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (String) obj16);
                        } else if (obj16 instanceof Number) {
                            JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Number) obj16);
                        } else if (obj16 instanceof Boolean) {
                            JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Boolean) obj16);
                        } else {
                            if (!(obj16 instanceof JsonElement)) {
                                IllegalArgumentException illegalArgumentException13 = new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                int iK1111111112 = k();
                                int iN111119 = (iK1111111112 * (n() + iK1111111112)) % l();
                                int iK2111117 = k();
                                int iN1111110 = (iK2111117 * (n() + iK2111117)) % l();
                                throw illegalArgumentException13;
                            }
                            jsonObjectBuilderH7 = b0.i.h(iVar2);
                            jsonNull7 = (JsonElement) obj16;
                            int iK2111118 = ((k() + n()) * k()) % l();
                            m();
                        }
                        jsonObjectBuilderH7.put(str8, jsonNull7);
                    }
                    th16 = Result.exceptionOrNull-impl(obj16);
                    if (th16 != null) {
                        s0.a aVar11111113 = s0.a;
                        aVar11111113.h("Collection of attribute " + str8 + " failed.", new Object[0]);
                        aVar11111113.d(th16);
                        b0.i.k(iVar2, str8, th16);
                    }
                    iVar2 = iVar9;
                }
                displayInfo7 = this.u;
                str9 = "ydpi";
                dVarF8 = b0.i.f(iVar2, "ydpi", CollectionsKt.emptyList());
                if (dVarF8 == null) {
                    iVar2.j().add(dVarF8);
                    int iK2111119 = ((k() + n()) * k()) % l();
                    m();
                    iVar11 = iVar2;
                } else {
                    Result.Companion companion31115 = Result.Companion;
                    int iK21111110 = k();
                    int iN1111111 = (iK21111110 * (n() + iK21111110)) % l();
                    obj18 = Result.constructor-impl(Boxing.boxFloat(displayInfo7.d().ydpi));
                    th15 = Result.exceptionOrNull-impl(obj18);
                    if (th15 != null) {
                        throw th15;
                    }
                    i9 = 1;
                    iVar10 = iVar2;
                    obj17 = Result.constructor-impl(obj18);
                    if (Result.isSuccess-impl(obj17)) {
                        if (obj17 == null) {
                            jsonObjectBuilderH8 = b0.i.h(iVar2);
                            jsonNull8 = JsonNull.INSTANCE;
                        } else if (obj17 instanceof String) {
                            JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (String) obj17);
                        } else if (obj17 instanceof Number) {
                            JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Number) obj17);
                        } else if (obj17 instanceof Boolean) {
                            JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Boolean) obj17);
                        } else {
                            if (!(obj17 instanceof JsonElement)) {
                                throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                            }
                            jsonObjectBuilderH8 = b0.i.h(iVar2);
                            jsonNull8 = (JsonElement) obj17;
                        }
                        jsonObjectBuilderH8.put(str9, jsonNull8);
                    }
                    th18 = Result.exceptionOrNull-impl(obj17);
                    if (th18 != null) {
                        s0.a aVar11111114 = s0.a;
                        aVar11111114.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                        aVar11111114.d(th18);
                        b0.i.k(iVar2, str9, th18);
                    }
                    iVar11 = iVar10;
                }
                Set of15 = SetsKt.setOf(g.k.a());
                gVar2 = this.v;
                dVarF9 = b0.i.f(iVar11, "user_interface_style", of15);
                if (dVarF9 == null) {
                    iVar11.j().add(dVarF9);
                } else {
                    Result.Companion companion31116 = Result.Companion;
                    i6 = g.j(gVar2).getResources().getConfiguration().uiMode & 48;
                    if (i6 == 16) {
                        str11 = "nightmode_disabled";
                    } else if (i6 != 32) {
                        str11 = "nightmode_undefined";
                    } else {
                        str11 = "nightmode_enabled";
                    }
                    obj19 = Result.constructor-impl(str11);
                    obj20 = obj19;
                    th17 = Result.exceptionOrNull-impl(obj20);
                    if (th17 != null) {
                        throw th17;
                    }
                    str10 = "user_interface_style";
                    obj21 = Result.constructor-impl(obj20);
                    if (Result.isSuccess-impl(obj21)) {
                        if (obj21 == null) {
                            jsonObjectBuilderH9 = b0.i.h(iVar11);
                            jsonNull9 = JsonNull.INSTANCE;
                        } else if (obj21 instanceof String) {
                            JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) obj21);
                        } else if (obj21 instanceof Number) {
                            JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) obj21);
                        } else if (obj21 instanceof Boolean) {
                            JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) obj21);
                        } else {
                            if (obj21 instanceof JsonElement) {
                                throw new IllegalArgumentException("The following value is of an unsupported type: " + obj21);
                            }
                            jsonObjectBuilderH9 = b0.i.h(iVar11);
                            jsonNull9 = (JsonElement) obj21;
                        }
                        jsonObjectBuilderH9.put(str10, jsonNull9);
                    }
                    th19 = Result.exceptionOrNull-impl(obj21);
                    if (th19 != null) {
                        s0.a aVar11111115 = s0.a;
                        aVar11111115.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                        aVar11111115.d(th19);
                        b0.i.k(iVar11, str10, th19);
                    }
                }
                return Unit.INSTANCE;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/inmobile/sse/datacollection/core/ScreenLogsProvider$Companion;", "", "<init>", "()V", "Lcom/inmobile/sse/datacollection/LogBuilder$ApiLevelConstraint;", "api29Min", "Lcom/inmobile/sse/datacollection/LogBuilder$ApiLevelConstraint;", "getApi29Min", "()Lcom/inmobile/sse/datacollection/LogBuilder$ApiLevelConstraint;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {
        public static int a = 2;

        private b() {
        }

        public static int b() {
            return 1;
        }

        public static int c() {
            return 90;
        }

        @NotNull
        public final b0.j a() {
            b0.j jVarI = g.i();
            int iC = c();
            if ((iC * (b() + iC)) % a != 0) {
                a = 35;
            }
            return jVarI;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.ScreenLogsProvider", f = "ScreenLogsProvider.kt", i = {0, 1, 1, 1}, l = {28, 32}, m = "provide", n = {"this", "this", "builder$iv", "$this$provide_u24lambda_u241"}, s = {"L$0", "L$0", "L$1", "L$2"})
    public static final class c extends ContinuationImpl {
        public Object o;
        public Object p;
        public Object q;
        public Object r;
        public Object s;
        public /* synthetic */ Object t;
        public int v;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public static int k() {
            return 20;
        }

        public static int l() {
            return 1;
        }

        public static int m() {
            return 2;
        }

        public static int n() {
            return 0;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.t = obj;
            int iK = ((k() + l()) * k()) % m();
            n();
            this.v |= Integer.MIN_VALUE;
            Object objF = g.this.f(this);
            int iK2 = k();
            int iL = (iK2 * (l() + iK2)) % m();
            return objF;
        }
    }

    static {
        int iM = (m() + o) * m();
        int i = p;
        if (iM % i != n) {
            int i2 = m;
            if ((i2 * (o + i2)) % i != 0) {
                m = 5;
                n = m();
            }
            m = m();
            n = 89;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@NotNull Context context, @NotNull j jVar) {
        super(rrdmyaixwdidvtq.a.C0013a.a.h(), null, 2, null);
        Intrinsics.checkNotNullParameter(context, "appContext");
        Intrinsics.checkNotNullParameter(jVar, "dataManager");
        this.h = context;
        this.i = jVar;
        this.j = new b0(context, false);
    }

    public static final /* synthetic */ b0.j i() {
        b0.j jVar = l;
        int i = m;
        if ((i * (o + i)) % p != 0) {
            int iM = m();
            m = iM;
            n = 82;
            if (((iM + k()) * m) % p != n) {
                m = m();
                n = 86;
            }
        }
        return jVar;
    }

    public static final /* synthetic */ Context j(g gVar) {
        int i = m;
        if (((o + i) * i) % p != n) {
            if (((m() + o) * m()) % l() != n()) {
                m = m();
                n = 90;
            }
            m = m();
            n = m();
        }
        return gVar.h;
    }

    public static int k() {
        return 1;
    }

    public static int l() {
        return 2;
    }

    public static int m() {
        return 24;
    }

    public static int n() {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:30:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00dc -> B:31:0x00dd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // jq0.d
    @org.jetbrains.annotations.Nullable
    public java.lang.Object f(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlinx.serialization.json.JsonArray> r10) {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rrdmyaixwdidvtq.g.f(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
