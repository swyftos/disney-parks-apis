package rrdmyaixwdidvtq;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import gq0.DisplayInfo;
import io.flutter.Build;
import java.util.Set;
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
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"Lcom/inmobile/sse/datacollection/core/ScreenLogsProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "Lkotlinx/serialization/json/JsonArray;", "Landroid/content/Context;", "appContext", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "dataManager", "<init>", "(Landroid/content/Context;Lcom/inmobile/sse/datacollection/providers/DataManager;)V", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "Lcom/inmobile/sse/datacollection/LogBuilder;", "logBuilder", "Lcom/inmobile/sse/datacollection/LogBuilder;", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScreenLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenLogsProvider.kt\ncom/inmobile/sse/datacollection/core/ScreenLogsProvider\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,87:1\n50#2,3:88\n53#2:93\n1855#3,2:91\n*S KotlinDebug\n*F\n+ 1 ScreenLogsProvider.kt\ncom/inmobile/sse/datacollection/core/ScreenLogsProvider\n*L\n30#1:88,3\n30#1:93\n31#1:91,2\n*E\n"})
public final class g extends gq0.d<JsonArray> {
    public static final b k = new b(null);
    private static final b0.j l = new b0.j(29, null, 2, null);
    public static int m = 72;
    public static int n = 0;
    public static int o = 1;
    public static int p = 2;
    private final Context h;
    private final j i;
    private final b0 j;

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00060\u0002R\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "Lcom/inmobile/sse/datacollection/LogBuilder$LogBuilderSession;", "Lcom/inmobile/sse/datacollection/LogBuilder;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.ScreenLogsProvider$provide$2$1$1", f = "ScreenLogsProvider.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 11, 11, 11, 11}, l = {107, 151, 195, 239, 283, 327, 371, 415, 459, 503, 547, 591}, m = "invokeSuspend", n = {"$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "I$0"})
    @SourceDebugExtension({"SMAP\nScreenLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenLogsProvider.kt\ncom/inmobile/sse/datacollection/core/ScreenLogsProvider$provide$2$1$1\n+ 2 LogBuilder.kt\ncom/inmobile/sse/datacollection/LogBuilder$LogBuilderSession\n*L\n1#1,87:1\n217#2,8:88\n131#2,35:96\n231#2:131\n241#2,8:132\n131#2,35:140\n255#2:175\n241#2,8:176\n131#2,35:184\n255#2:219\n241#2,8:220\n131#2,35:228\n255#2:263\n241#2,8:264\n131#2,35:272\n255#2:307\n241#2,8:308\n131#2,35:316\n255#2:351\n241#2,8:352\n131#2,35:360\n255#2:395\n241#2,8:396\n131#2,35:404\n255#2:439\n241#2,8:440\n131#2,35:448\n255#2:483\n241#2,8:484\n131#2,35:492\n255#2:527\n241#2,8:528\n131#2,35:536\n255#2:571\n217#2,8:572\n131#2,35:580\n231#2:615\n*S KotlinDebug\n*F\n+ 1 ScreenLogsProvider.kt\ncom/inmobile/sse/datacollection/core/ScreenLogsProvider$provide$2$1$1\n*L\n33#1:88,8\n33#1:96,35\n33#1:131\n42#1:132,8\n42#1:140,35\n42#1:175\n43#1:176,8\n43#1:184,35\n43#1:219\n44#1:220,8\n44#1:228,35\n44#1:263\n64#1:264,8\n64#1:272,35\n64#1:307\n65#1:308,8\n65#1:316,35\n65#1:351\n70#1:352,8\n70#1:360,35\n70#1:395\n71#1:396,8\n71#1:404,35\n71#1:439\n72#1:440,8\n72#1:448,35\n72#1:483\n73#1:484,8\n73#1:492,35\n73#1:527\n74#1:528,8\n74#1:536,35\n74#1:571\n75#1:572,8\n75#1:580,35\n75#1:615\n*E\n"})
    public static final class a extends SuspendLambda implements Function2<b0.i, Continuation<? super Unit>, Object> {
        public Object j;
        public Object k;
        public Object l;
        public int m;
        public int n;
        private /* synthetic */ Object o;
        public final /* synthetic */ DisplayInfo p;
        public final /* synthetic */ g q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(DisplayInfo displayInfo, g gVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.p = displayInfo;
            this.q = gVar;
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

        public final Object a(b0.i iVar, Continuation<? super Unit> continuation) {
            a aVar = (a) create(iVar, continuation);
            int iK = ((k() + n()) * k()) % l();
            m();
            return aVar.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            if (((k() + n()) * k()) % l() != m()) {
                int iK = ((k() + n()) * k()) % l();
                m();
            }
            a aVar = new a(this.p, this.q, continuation);
            aVar.o = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(b0.i iVar, Continuation<? super Unit> continuation) {
            int iK = ((k() + n()) * k()) % l();
            m();
            return a(iVar, continuation);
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
        /* JADX WARN: Code duplicated, block: B:224:0x0548 A[Catch: all -> 0x0549, TRY_ENTER, TRY_LEAVE, TryCatch #16 {all -> 0x0549, blocks: (B:212:0x0509, B:219:0x053b, B:224:0x0548, B:218:0x0531, B:213:0x050b, B:215:0x052b), top: B:722:0x0509, inners: #4 }] */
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
        /* JADX WARN: Code duplicated, block: B:269:0x06d2 A[Catch: all -> 0x06d3, TRY_ENTER, TRY_LEAVE, TryCatch #23 {all -> 0x06d3, blocks: (B:259:0x06a9, B:264:0x06c5, B:269:0x06d2, B:263:0x06bb, B:260:0x06ab), top: B:734:0x06a9, inners: #9 }] */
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
        /* JADX WARN: Code duplicated, block: B:300:0x078c  */
        /* JADX WARN: Code duplicated, block: B:308:0x07b2 A[Catch: all -> 0x07be, TryCatch #11 {all -> 0x07be, blocks: (B:303:0x079c, B:306:0x07ad, B:308:0x07b2, B:312:0x07ca, B:311:0x07c0, B:314:0x07d0, B:315:0x07d3, B:305:0x07a9), top: B:715:0x079c, outer: #31, inners: #21 }] */
        /* JADX WARN: Code duplicated, block: B:311:0x07c0 A[Catch: all -> 0x07be, TryCatch #11 {all -> 0x07be, blocks: (B:303:0x079c, B:306:0x07ad, B:308:0x07b2, B:312:0x07ca, B:311:0x07c0, B:314:0x07d0, B:315:0x07d3, B:305:0x07a9), top: B:715:0x079c, outer: #31, inners: #21 }] */
        /* JADX WARN: Code duplicated, block: B:319:0x07e4  */
        /* JADX WARN: Code duplicated, block: B:322:0x07eb A[Catch: all -> 0x07ec, TRY_ENTER, TRY_LEAVE, TryCatch #31 {all -> 0x07ec, blocks: (B:301:0x0797, B:317:0x07de, B:322:0x07eb, B:316:0x07d4, B:303:0x079c, B:306:0x07ad, B:308:0x07b2, B:312:0x07ca, B:311:0x07c0, B:314:0x07d0, B:315:0x07d3, B:305:0x07a9), top: B:744:0x0797, inners: #11 }] */
        /* JADX WARN: Code duplicated, block: B:328:0x07ff A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:331:0x0805  */
        /* JADX WARN: Code duplicated, block: B:333:0x080f  */
        /* JADX WARN: Code duplicated, block: B:335:0x0813  */
        /* JADX WARN: Code duplicated, block: B:336:0x081e  */
        /* JADX WARN: Code duplicated, block: B:338:0x0822  */
        /* JADX WARN: Code duplicated, block: B:339:0x082d  */
        /* JADX WARN: Code duplicated, block: B:341:0x0831  */
        /* JADX WARN: Code duplicated, block: B:342:0x083c  */
        /* JADX WARN: Code duplicated, block: B:344:0x0840  */
        /* JADX WARN: Code duplicated, block: B:345:0x0848  */
        /* JADX WARN: Code duplicated, block: B:349:0x0863  */
        /* JADX WARN: Code duplicated, block: B:353:0x0894  */
        /* JADX WARN: Code duplicated, block: B:361:0x08c1  */
        /* JADX WARN: Code duplicated, block: B:364:0x08c8 A[Catch: all -> 0x08c9, TRY_ENTER, TRY_LEAVE, TryCatch #17 {all -> 0x08c9, blocks: (B:354:0x089f, B:359:0x08bb, B:364:0x08c8, B:358:0x08b1, B:355:0x08a1), top: B:724:0x089f, inners: #5 }] */
        /* JADX WARN: Code duplicated, block: B:370:0x08dc A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:373:0x08e2  */
        /* JADX WARN: Code duplicated, block: B:375:0x08ec  */
        /* JADX WARN: Code duplicated, block: B:377:0x08f0  */
        /* JADX WARN: Code duplicated, block: B:378:0x08fb  */
        /* JADX WARN: Code duplicated, block: B:380:0x08ff  */
        /* JADX WARN: Code duplicated, block: B:381:0x0920  */
        /* JADX WARN: Code duplicated, block: B:383:0x0924  */
        /* JADX WARN: Code duplicated, block: B:384:0x092f  */
        /* JADX WARN: Code duplicated, block: B:386:0x0933  */
        /* JADX WARN: Code duplicated, block: B:387:0x093b  */
        /* JADX WARN: Code duplicated, block: B:391:0x0956  */
        /* JADX WARN: Code duplicated, block: B:395:0x0984  */
        /* JADX WARN: Code duplicated, block: B:403:0x09ab  */
        /* JADX WARN: Code duplicated, block: B:406:0x09b2 A[Catch: all -> 0x09b3, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x09b3, blocks: (B:396:0x098f, B:401:0x09a5, B:406:0x09b2, B:400:0x099b, B:397:0x0991), top: B:709:0x098f, inners: #47 }] */
        /* JADX WARN: Code duplicated, block: B:412:0x09c6 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:415:0x09cc  */
        /* JADX WARN: Code duplicated, block: B:417:0x09d6  */
        /* JADX WARN: Code duplicated, block: B:419:0x09da  */
        /* JADX WARN: Code duplicated, block: B:420:0x09e5  */
        /* JADX WARN: Code duplicated, block: B:422:0x09e9  */
        /* JADX WARN: Code duplicated, block: B:423:0x09f4  */
        /* JADX WARN: Code duplicated, block: B:425:0x09f8  */
        /* JADX WARN: Code duplicated, block: B:426:0x0a03  */
        /* JADX WARN: Code duplicated, block: B:428:0x0a07  */
        /* JADX WARN: Code duplicated, block: B:429:0x0a0f  */
        /* JADX WARN: Code duplicated, block: B:433:0x0a2a  */
        /* JADX WARN: Code duplicated, block: B:437:0x0a5a  */
        /* JADX WARN: Code duplicated, block: B:445:0x0a87  */
        /* JADX WARN: Code duplicated, block: B:448:0x0a8e A[Catch: all -> 0x0a8f, TRY_ENTER, TRY_LEAVE, TryCatch #41 {all -> 0x0a8f, blocks: (B:438:0x0a65, B:443:0x0a81, B:448:0x0a8e, B:442:0x0a77, B:439:0x0a67), top: B:757:0x0a65, inners: #33 }] */
        /* JADX WARN: Code duplicated, block: B:454:0x0aa2 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:457:0x0aa8  */
        /* JADX WARN: Code duplicated, block: B:459:0x0ab2  */
        /* JADX WARN: Code duplicated, block: B:461:0x0ab6  */
        /* JADX WARN: Code duplicated, block: B:462:0x0ac1  */
        /* JADX WARN: Code duplicated, block: B:464:0x0ac5  */
        /* JADX WARN: Code duplicated, block: B:465:0x0ad0  */
        /* JADX WARN: Code duplicated, block: B:467:0x0ad4  */
        /* JADX WARN: Code duplicated, block: B:468:0x0adf  */
        /* JADX WARN: Code duplicated, block: B:470:0x0ae3  */
        /* JADX WARN: Code duplicated, block: B:471:0x0aeb  */
        /* JADX WARN: Code duplicated, block: B:475:0x0b06  */
        /* JADX WARN: Code duplicated, block: B:479:0x0b36  */
        /* JADX WARN: Code duplicated, block: B:487:0x0b63  */
        /* JADX WARN: Code duplicated, block: B:490:0x0b6a A[Catch: all -> 0x0b6b, TRY_ENTER, TRY_LEAVE, TryCatch #30 {all -> 0x0b6b, blocks: (B:480:0x0b41, B:485:0x0b5d, B:490:0x0b6a, B:484:0x0b53, B:481:0x0b43), top: B:742:0x0b41, inners: #22 }] */
        /* JADX WARN: Code duplicated, block: B:496:0x0b7e A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:499:0x0b84  */
        /* JADX WARN: Code duplicated, block: B:501:0x0b8e  */
        /* JADX WARN: Code duplicated, block: B:503:0x0b92  */
        /* JADX WARN: Code duplicated, block: B:504:0x0b9d  */
        /* JADX WARN: Code duplicated, block: B:506:0x0ba1  */
        /* JADX WARN: Code duplicated, block: B:507:0x0bac  */
        /* JADX WARN: Code duplicated, block: B:509:0x0bb0  */
        /* JADX WARN: Code duplicated, block: B:510:0x0bbb  */
        /* JADX WARN: Code duplicated, block: B:512:0x0bbf  */
        /* JADX WARN: Code duplicated, block: B:513:0x0bc7  */
        /* JADX WARN: Code duplicated, block: B:517:0x0be2  */
        /* JADX WARN: Code duplicated, block: B:521:0x0c29  */
        /* JADX WARN: Code duplicated, block: B:529:0x0c56  */
        /* JADX WARN: Code duplicated, block: B:532:0x0c89 A[Catch: all -> 0x0c8a, TRY_ENTER, TRY_LEAVE, TryCatch #40 {all -> 0x0c8a, blocks: (B:522:0x0c34, B:527:0x0c50, B:532:0x0c89, B:526:0x0c46, B:523:0x0c36), top: B:755:0x0c34, inners: #13 }] */
        /* JADX WARN: Code duplicated, block: B:538:0x0c9d A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:541:0x0ca3  */
        /* JADX WARN: Code duplicated, block: B:542:0x0cad  */
        /* JADX WARN: Code duplicated, block: B:544:0x0cb1  */
        /* JADX WARN: Code duplicated, block: B:545:0x0cbc  */
        /* JADX WARN: Code duplicated, block: B:547:0x0cc0  */
        /* JADX WARN: Code duplicated, block: B:548:0x0ccb  */
        /* JADX WARN: Code duplicated, block: B:550:0x0ccf  */
        /* JADX WARN: Code duplicated, block: B:551:0x0cda  */
        /* JADX WARN: Code duplicated, block: B:553:0x0cde  */
        /* JADX WARN: Code duplicated, block: B:554:0x0cf8  */
        /* JADX WARN: Code duplicated, block: B:558:0x0d13  */
        /* JADX WARN: Code duplicated, block: B:562:0x0d44  */
        /* JADX WARN: Code duplicated, block: B:570:0x0d80  */
        /* JADX WARN: Code duplicated, block: B:573:0x0d87 A[Catch: all -> 0x0d88, TRY_ENTER, TRY_LEAVE, TryCatch #38 {all -> 0x0d88, blocks: (B:563:0x0d4f, B:568:0x0d7a, B:573:0x0d87, B:567:0x0d70, B:564:0x0d51), top: B:753:0x0d4f, inners: #32 }] */
        /* JADX WARN: Code duplicated, block: B:579:0x0d9b A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:582:0x0da1  */
        /* JADX WARN: Code duplicated, block: B:584:0x0dac  */
        /* JADX WARN: Code duplicated, block: B:586:0x0db0  */
        /* JADX WARN: Code duplicated, block: B:587:0x0dbb  */
        /* JADX WARN: Code duplicated, block: B:589:0x0dbf  */
        /* JADX WARN: Code duplicated, block: B:590:0x0dca  */
        /* JADX WARN: Code duplicated, block: B:592:0x0dce  */
        /* JADX WARN: Code duplicated, block: B:593:0x0dd9  */
        /* JADX WARN: Code duplicated, block: B:595:0x0ddd  */
        /* JADX WARN: Code duplicated, block: B:596:0x0dfb  */
        /* JADX WARN: Code duplicated, block: B:600:0x0e34  */
        /* JADX WARN: Code duplicated, block: B:604:0x0e65  */
        /* JADX WARN: Code duplicated, block: B:613:0x0eb8  */
        /* JADX WARN: Code duplicated, block: B:616:0x0ebf A[Catch: all -> 0x0ec0, TRY_ENTER, TRY_LEAVE, TryCatch #12 {all -> 0x0ec0, blocks: (B:605:0x0e87, B:611:0x0eb2, B:616:0x0ebf, B:610:0x0ea8, B:607:0x0e98), top: B:716:0x0e87, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:622:0x0ed3 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:625:0x0ed9  */
        /* JADX WARN: Code duplicated, block: B:627:0x0ee3  */
        /* JADX WARN: Code duplicated, block: B:629:0x0ee7  */
        /* JADX WARN: Code duplicated, block: B:630:0x0ef2  */
        /* JADX WARN: Code duplicated, block: B:632:0x0ef6  */
        /* JADX WARN: Code duplicated, block: B:633:0x0f01  */
        /* JADX WARN: Code duplicated, block: B:635:0x0f05  */
        /* JADX WARN: Code duplicated, block: B:636:0x0f10  */
        /* JADX WARN: Code duplicated, block: B:638:0x0f14  */
        /* JADX WARN: Code duplicated, block: B:639:0x0f1c  */
        /* JADX WARN: Code duplicated, block: B:643:0x0f37  */
        /* JADX WARN: Code duplicated, block: B:647:0x0f6e  */
        /* JADX WARN: Code duplicated, block: B:651:0x0f8f  */
        /* JADX WARN: Code duplicated, block: B:653:0x0f93  */
        /* JADX WARN: Code duplicated, block: B:656:0x0f98  */
        /* JADX WARN: Code duplicated, block: B:657:0x0f9b  */
        /* JADX WARN: Code duplicated, block: B:663:0x0fb4  */
        /* JADX WARN: Code duplicated, block: B:666:0x0fba A[Catch: all -> 0x0fbb, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x0fbb, blocks: (B:648:0x0f79, B:661:0x0fae, B:666:0x0fba, B:660:0x0fa3, B:649:0x0f7b, B:658:0x0f9d), top: B:713:0x0f79, inners: #45 }] */
        /* JADX WARN: Code duplicated, block: B:672:0x0fcd A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:675:0x0fd3  */
        /* JADX WARN: Code duplicated, block: B:677:0x0fdd  */
        /* JADX WARN: Code duplicated, block: B:679:0x0fe1  */
        /* JADX WARN: Code duplicated, block: B:680:0x0fec  */
        /* JADX WARN: Code duplicated, block: B:682:0x0ff0  */
        /* JADX WARN: Code duplicated, block: B:683:0x0ffb  */
        /* JADX WARN: Code duplicated, block: B:685:0x0fff  */
        /* JADX WARN: Code duplicated, block: B:686:0x100a  */
        /* JADX WARN: Code duplicated, block: B:688:0x100e  */
        /* JADX WARN: Code duplicated, block: B:689:0x1016  */
        /* JADX WARN: Code duplicated, block: B:693:0x1031  */
        /* JADX WARN: Code duplicated, block: B:709:0x098f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:713:0x0f79 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:716:0x0e87 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:724:0x089f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:734:0x06a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:742:0x0b41 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:744:0x0797 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:753:0x0d4f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:755:0x0c34 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:757:0x0a65 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Instruction removed from duplicated block: B:202:0x04a4, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:206:0x04bf, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:247:0x05da, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:251:0x05f5, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:292:0x072f, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:296:0x074a, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:345:0x0848, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:349:0x0863, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:387:0x093b, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:391:0x0956, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:429:0x0a0f, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:433:0x0a2a, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:471:0x0aeb, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:475:0x0b06, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:513:0x0bc7, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:517:0x0be2, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:554:0x0cf8, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:558:0x0d13, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:596:0x0dfb, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:600:0x0e34, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:639:0x0f1c, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:643:0x0f37, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:689:0x1016, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:693:0x1031, please report this as an issue */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            b0.i iVar;
            String str;
            b0.i iVar2;
            Object objM21constructorimpl;
            g gVar;
            DisplayInfo displayInfo;
            String str2;
            b0.d dVarF;
            int i;
            b0.i iVar3;
            Object objM21constructorimpl2;
            Throwable thM24exceptionOrNullimpl;
            TypedArray typedArrayObtainStyledAttributes;
            int dimensionPixelSize;
            Integer numBoxInt;
            Throwable thM24exceptionOrNullimpl2;
            JsonObjectBuilder jsonObjectBuilderH;
            JsonElement jsonElement;
            Object objM21constructorimpl3;
            DisplayInfo displayInfo2;
            String str3;
            b0.d dVarF2;
            int i2;
            b0.i iVar4;
            Object objM21constructorimpl4;
            Throwable thM24exceptionOrNullimpl3;
            Throwable thM24exceptionOrNullimpl4;
            JsonObjectBuilder jsonObjectBuilderH2;
            JsonElement jsonElement2;
            Object objM21constructorimpl5;
            b0.i iVar5;
            String str4;
            Object objM21constructorimpl6;
            b0.d dVarF3;
            Object objM21constructorimpl7;
            Throwable thM24exceptionOrNullimpl5;
            Throwable thM24exceptionOrNullimpl6;
            JsonObjectBuilder jsonObjectBuilderH3;
            JsonElement jsonElement3;
            DisplayInfo displayInfo3;
            String str5;
            b0.d dVarF4;
            int i3;
            b0.i iVar6;
            Object objM21constructorimpl8;
            Throwable thM24exceptionOrNullimpl7;
            Throwable thM24exceptionOrNullimpl8;
            JsonObjectBuilder jsonObjectBuilderH4;
            JsonElement jsonElement4;
            Object objM21constructorimpl9;
            DisplayInfo displayInfo4;
            String str6;
            b0.d dVarF5;
            int i4;
            b0.i iVar7;
            Object objM21constructorimpl10;
            Throwable thM24exceptionOrNullimpl9;
            Throwable thM24exceptionOrNullimpl10;
            JsonObjectBuilder jsonObjectBuilderH5;
            JsonElement jsonElement5;
            Object objM21constructorimpl11;
            b0.i iVar8;
            String str7;
            Object objM21constructorimpl12;
            DisplayInfo displayInfo5;
            b0.d dVarF6;
            Object objM21constructorimpl13;
            Throwable thM24exceptionOrNullimpl11;
            Throwable thM24exceptionOrNullimpl12;
            JsonObjectBuilder jsonObjectBuilderH6;
            JsonElement jsonElement6;
            DisplayInfo displayInfo6;
            String str8;
            b0.d dVarF7;
            int i5;
            b0.i iVar9;
            Object objM21constructorimpl14;
            Throwable thM24exceptionOrNullimpl13;
            Throwable thM24exceptionOrNullimpl14;
            Object objM21constructorimpl15;
            b0.i iVar10;
            String str9;
            Object objM21constructorimpl16;
            DisplayInfo displayInfo7;
            b0.d dVarF8;
            Object objM21constructorimpl17;
            Throwable thM24exceptionOrNullimpl15;
            b0.i iVar11;
            Throwable thM24exceptionOrNullimpl16;
            JsonObjectBuilder jsonObjectBuilderH7;
            JsonElement jsonElement7;
            g gVar2;
            b0.d dVarF9;
            String str10;
            Object objM21constructorimpl18;
            Object objM21constructorimpl19;
            Throwable thM24exceptionOrNullimpl17;
            int i6;
            String str11;
            Throwable thM24exceptionOrNullimpl18;
            JsonObjectBuilder jsonObjectBuilderH8;
            JsonElement jsonElement8;
            Object objM21constructorimpl20;
            Throwable thM24exceptionOrNullimpl19;
            JsonObjectBuilder jsonObjectBuilderH9;
            JsonElement jsonElement9;
            String str12;
            int i7;
            b0.i iVar12;
            Object objM21constructorimpl21;
            String str13;
            Object objM21constructorimpl22;
            DisplayInfo displayInfo8;
            String str14;
            b0.d dVarF10;
            int i8;
            b0.i iVar13;
            Object objM21constructorimpl23;
            Throwable thM24exceptionOrNullimpl20;
            Throwable thM24exceptionOrNullimpl21;
            JsonObjectBuilder jsonObjectBuilderH10;
            JsonElement jsonElement10;
            Object objM21constructorimpl24;
            DisplayInfo displayInfo9;
            b0.d dVarF11;
            Object objM21constructorimpl25;
            Throwable thM24exceptionOrNullimpl22;
            Throwable thM24exceptionOrNullimpl23;
            int iK;
            int iN;
            JsonObjectBuilder jsonObjectBuilderH11;
            JsonElement jsonElement11;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i9 = this.n;
            int i10 = 1;
            try {
                try {
                    try {
                        try {
                            switch (i9) {
                                case 0:
                                    ResultKt.throwOnFailure(obj);
                                    iVar2 = (b0.i) this.o;
                                    DisplayInfo displayInfo10 = this.p;
                                    str12 = "orientation";
                                    b0.d dVarF12 = b0.i.f(iVar2, "orientation", CollectionsKt.emptyList());
                                    if (dVarF12 == null) {
                                        try {
                                            Result.Companion companion = Result.INSTANCE;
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
                                                objM21constructorimpl21 = Result.m21constructorimpl(str13);
                                            } catch (Throwable th) {
                                                Result.Companion companion2 = Result.INSTANCE;
                                                objM21constructorimpl21 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                            }
                                            Throwable thM24exceptionOrNullimpl24 = Result.m24exceptionOrNullimpl(objM21constructorimpl21);
                                            if (thM24exceptionOrNullimpl24 != null) {
                                                throw thM24exceptionOrNullimpl24;
                                            }
                                            i7 = 1;
                                            iVar12 = iVar2;
                                            objM21constructorimpl22 = Result.m21constructorimpl(objM21constructorimpl21);
                                        } catch (Throwable th2) {
                                            th = th2;
                                            i7 = 1;
                                            iVar12 = iVar2;
                                            Result.Companion companion3 = Result.INSTANCE;
                                            objM21constructorimpl22 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        }
                                        if (Result.m28isSuccessimpl(objM21constructorimpl22) && (i7 != 0 || objM21constructorimpl22 != null)) {
                                            if (objM21constructorimpl22 == null) {
                                                jsonObjectBuilderH10 = b0.i.h(iVar2);
                                                jsonElement10 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl22 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str12, (String) objM21constructorimpl22);
                                            } else if (objM21constructorimpl22 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str12, (Number) objM21constructorimpl22);
                                            } else if (objM21constructorimpl22 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str12, (Boolean) objM21constructorimpl22);
                                            } else {
                                                if (objM21constructorimpl22 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl22);
                                                }
                                                jsonObjectBuilderH10 = b0.i.h(iVar2);
                                                jsonElement10 = (JsonElement) objM21constructorimpl22;
                                            }
                                            jsonObjectBuilderH10.put(str12, jsonElement10);
                                        }
                                        thM24exceptionOrNullimpl21 = Result.m24exceptionOrNullimpl(objM21constructorimpl22);
                                        if (thM24exceptionOrNullimpl21 != null) {
                                            s0.a aVar = s0.a;
                                            aVar.h("Collection of attribute " + str12 + " failed.", new Object[0]);
                                            aVar.d(thM24exceptionOrNullimpl21);
                                            b0.i.k(iVar2, str12, thM24exceptionOrNullimpl21);
                                        }
                                        iVar2 = iVar12;
                                        break;
                                    } else {
                                        iVar2.j().add(dVarF12);
                                    }
                                    displayInfo8 = this.p;
                                    str14 = "bounds_height";
                                    dVarF10 = b0.i.f(iVar2, "bounds_height", CollectionsKt.emptyList());
                                    if (dVarF10 == null) {
                                        int iK2 = k();
                                        int iN2 = (iK2 * (n() + iK2)) % l();
                                        try {
                                            Result.Companion companion4 = Result.INSTANCE;
                                            try {
                                                Integer numBoxInt2 = Boxing.boxInt(displayInfo8.d().widthPixels);
                                                int iK3 = ((k() + n()) * k()) % l();
                                                m();
                                                objM21constructorimpl23 = Result.m21constructorimpl(numBoxInt2);
                                            } catch (Throwable th3) {
                                                Result.Companion companion5 = Result.INSTANCE;
                                                objM21constructorimpl23 = Result.m21constructorimpl(ResultKt.createFailure(th3));
                                            }
                                            thM24exceptionOrNullimpl20 = Result.m24exceptionOrNullimpl(objM21constructorimpl23);
                                            if (thM24exceptionOrNullimpl20 == null) {
                                                throw thM24exceptionOrNullimpl20;
                                            }
                                            i8 = 1;
                                            iVar13 = iVar2;
                                            objM21constructorimpl24 = Result.m21constructorimpl(objM21constructorimpl23);
                                        } catch (Throwable th4) {
                                            th = th4;
                                            i8 = 1;
                                            iVar13 = iVar2;
                                            Result.Companion companion6 = Result.INSTANCE;
                                            objM21constructorimpl24 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        }
                                        if (Result.m28isSuccessimpl(objM21constructorimpl24) && (i8 != 0 || objM21constructorimpl24 != null)) {
                                            if (objM21constructorimpl24 == null) {
                                                jsonObjectBuilderH11 = b0.i.h(iVar2);
                                                jsonElement11 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl24 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str14, (String) objM21constructorimpl24);
                                            } else if (objM21constructorimpl24 instanceof Number) {
                                                JsonObjectBuilder jsonObjectBuilderH12 = b0.i.h(iVar2);
                                                int iK4 = k();
                                                int iN3 = (iK4 * (n() + iK4)) % l();
                                                int iK5 = k();
                                                int iN4 = (iK5 * (n() + iK5)) % l();
                                                JsonElementBuildersKt.put(jsonObjectBuilderH12, str14, (Number) objM21constructorimpl24);
                                                int iK6 = ((k() + n()) * k()) % l();
                                                m();
                                            } else if (objM21constructorimpl24 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str14, (Boolean) objM21constructorimpl24);
                                            } else {
                                                if (!(objM21constructorimpl24 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl24);
                                                }
                                                jsonObjectBuilderH11 = b0.i.h(iVar2);
                                                jsonElement11 = (JsonElement) objM21constructorimpl24;
                                            }
                                            jsonObjectBuilderH11.put(str14, jsonElement11);
                                        }
                                        thM24exceptionOrNullimpl23 = Result.m24exceptionOrNullimpl(objM21constructorimpl24);
                                        if (thM24exceptionOrNullimpl23 != null) {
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
                                            aVar2.d(thM24exceptionOrNullimpl23);
                                            b0.i.k(iVar2, str14, thM24exceptionOrNullimpl23);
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
                                    displayInfo9 = this.p;
                                    str = "bounds_width";
                                    dVarF11 = b0.i.f(iVar2, "bounds_width", CollectionsKt.emptyList());
                                    if (dVarF11 == null) {
                                        try {
                                            Result.Companion companion7 = Result.INSTANCE;
                                            try {
                                                objM21constructorimpl25 = Result.m21constructorimpl(Boxing.boxInt(displayInfo9.d().heightPixels));
                                            } catch (Throwable th5) {
                                                Result.Companion companion8 = Result.INSTANCE;
                                                objM21constructorimpl25 = Result.m21constructorimpl(ResultKt.createFailure(th5));
                                            }
                                            thM24exceptionOrNullimpl22 = Result.m24exceptionOrNullimpl(objM21constructorimpl25);
                                            if (thM24exceptionOrNullimpl22 != null) {
                                                throw thM24exceptionOrNullimpl22;
                                            }
                                            i9 = 1;
                                            iVar = iVar2;
                                            objM21constructorimpl = Result.m21constructorimpl(objM21constructorimpl25);
                                        } catch (Throwable th6) {
                                            th = th6;
                                            i9 = 1;
                                            iVar = iVar2;
                                            Result.Companion companion9 = Result.INSTANCE;
                                            objM21constructorimpl = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        }
                                        if (Result.m28isSuccessimpl(objM21constructorimpl) && (i9 != 0 || objM21constructorimpl != null)) {
                                            if (objM21constructorimpl == null) {
                                                jsonObjectBuilderH = b0.i.h(iVar2);
                                                jsonElement = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str, (String) objM21constructorimpl);
                                            } else if (objM21constructorimpl instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str, (Number) objM21constructorimpl);
                                            } else if (objM21constructorimpl instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str, (Boolean) objM21constructorimpl);
                                            } else {
                                                if (objM21constructorimpl instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl);
                                                }
                                                jsonObjectBuilderH = b0.i.h(iVar2);
                                                jsonElement = (JsonElement) objM21constructorimpl;
                                            }
                                            jsonObjectBuilderH.put(str, jsonElement);
                                        }
                                        thM24exceptionOrNullimpl2 = Result.m24exceptionOrNullimpl(objM21constructorimpl);
                                        if (thM24exceptionOrNullimpl2 != null) {
                                            s0.a aVar3 = s0.a;
                                            aVar3.h("Collection of attribute " + str + " failed.", new Object[0]);
                                            aVar3.d(thM24exceptionOrNullimpl2);
                                            b0.i.k(iVar2, str, thM24exceptionOrNullimpl2);
                                        }
                                        iVar2 = iVar;
                                        break;
                                    } else {
                                        iVar2.j().add(dVarF11);
                                    }
                                    int iK12 = k();
                                    int iN7 = (iK12 * (n() + iK12)) % l();
                                    gVar = this.q;
                                    displayInfo = this.p;
                                    str2 = "size_height";
                                    dVarF = b0.i.f(iVar2, "size_height", CollectionsKt.emptyList());
                                    if (dVarF != null) {
                                        iVar2.j().add(dVarF);
                                    } else {
                                        try {
                                            Result.Companion companion10 = Result.INSTANCE;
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
                                                    objM21constructorimpl2 = Result.m21constructorimpl(numBoxInt);
                                                    thM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl2);
                                                    if (thM24exceptionOrNullimpl == null) {
                                                        throw thM24exceptionOrNullimpl;
                                                    }
                                                    i = 1;
                                                    iVar3 = iVar2;
                                                    objM21constructorimpl3 = Result.m21constructorimpl(objM21constructorimpl2);
                                                    if (Result.m28isSuccessimpl(objM21constructorimpl3) && (i != 0 || objM21constructorimpl3 != null)) {
                                                        if (objM21constructorimpl3 == null) {
                                                            jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                            jsonElement2 = JsonNull.INSTANCE;
                                                        } else if (objM21constructorimpl3 instanceof String) {
                                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (String) objM21constructorimpl3);
                                                        } else if (objM21constructorimpl3 instanceof Number) {
                                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Number) objM21constructorimpl3);
                                                        } else if (objM21constructorimpl3 instanceof Boolean) {
                                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Boolean) objM21constructorimpl3);
                                                        } else {
                                                            if (!(objM21constructorimpl3 instanceof JsonElement)) {
                                                                throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl3);
                                                            }
                                                            jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                            jsonElement2 = (JsonElement) objM21constructorimpl3;
                                                        }
                                                        jsonObjectBuilderH2.put(str2, jsonElement2);
                                                    }
                                                    thM24exceptionOrNullimpl4 = Result.m24exceptionOrNullimpl(objM21constructorimpl3);
                                                    if (thM24exceptionOrNullimpl4 != null) {
                                                        s0.a aVar4 = s0.a;
                                                        aVar4.h("Collection of attribute " + str2 + " failed.", new Object[0]);
                                                        aVar4.d(thM24exceptionOrNullimpl4);
                                                        b0.i.k(iVar2, str2, thM24exceptionOrNullimpl4);
                                                    }
                                                    iVar2 = iVar3;
                                                } catch (Throwable th7) {
                                                    typedArrayObtainStyledAttributes.recycle();
                                                    throw th7;
                                                }
                                            } catch (Throwable th8) {
                                                Result.Companion companion11 = Result.INSTANCE;
                                                objM21constructorimpl2 = Result.m21constructorimpl(ResultKt.createFailure(th8));
                                            }
                                        } catch (Throwable th9) {
                                            th = th9;
                                            i = 1;
                                            iVar3 = iVar2;
                                            Result.Companion companion12 = Result.INSTANCE;
                                            objM21constructorimpl3 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        }
                                    }
                                    displayInfo2 = this.p;
                                    str3 = "size_width";
                                    dVarF2 = b0.i.f(iVar2, "size_width", CollectionsKt.emptyList());
                                    if (dVarF2 == null) {
                                        try {
                                            Result.Companion companion13 = Result.INSTANCE;
                                            try {
                                                objM21constructorimpl4 = Result.m21constructorimpl(Boxing.boxInt(displayInfo2.d().widthPixels));
                                            } catch (Throwable th10) {
                                                Result.Companion companion14 = Result.INSTANCE;
                                                objM21constructorimpl4 = Result.m21constructorimpl(ResultKt.createFailure(th10));
                                            }
                                            thM24exceptionOrNullimpl3 = Result.m24exceptionOrNullimpl(objM21constructorimpl4);
                                            if (thM24exceptionOrNullimpl3 != null) {
                                                throw thM24exceptionOrNullimpl3;
                                            }
                                            i2 = 1;
                                            iVar4 = iVar2;
                                            objM21constructorimpl5 = Result.m21constructorimpl(objM21constructorimpl4);
                                        } catch (Throwable th11) {
                                            th = th11;
                                            i2 = 1;
                                            iVar4 = iVar2;
                                            Result.Companion companion15 = Result.INSTANCE;
                                            objM21constructorimpl5 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        }
                                        if (Result.m28isSuccessimpl(objM21constructorimpl5) && (i2 != 0 || objM21constructorimpl5 != null)) {
                                            if (objM21constructorimpl5 == null) {
                                                jsonObjectBuilderH3 = b0.i.h(iVar2);
                                                jsonElement3 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl5 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (String) objM21constructorimpl5);
                                            } else if (objM21constructorimpl5 instanceof Number) {
                                                JsonObjectBuilder jsonObjectBuilderH13 = b0.i.h(iVar2);
                                                int iK13 = ((k() + n()) * k()) % l();
                                                m();
                                                JsonElementBuildersKt.put(jsonObjectBuilderH13, str3, (Number) objM21constructorimpl5);
                                            } else if (objM21constructorimpl5 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Boolean) objM21constructorimpl5);
                                            } else {
                                                if (objM21constructorimpl5 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl5);
                                                }
                                                jsonObjectBuilderH3 = b0.i.h(iVar2);
                                                jsonElement3 = (JsonElement) objM21constructorimpl5;
                                            }
                                            jsonObjectBuilderH3.put(str3, jsonElement3);
                                        }
                                        thM24exceptionOrNullimpl6 = Result.m24exceptionOrNullimpl(objM21constructorimpl5);
                                        if (thM24exceptionOrNullimpl6 != null) {
                                            s0.a aVar5 = s0.a;
                                            aVar5.h("Collection of attribute " + str3 + " failed.", new Object[0]);
                                            aVar5.d(thM24exceptionOrNullimpl6);
                                            b0.i.k(iVar2, str3, thM24exceptionOrNullimpl6);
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
                                            Result.Companion companion16 = Result.INSTANCE;
                                            try {
                                                objM21constructorimpl7 = Result.m21constructorimpl(Boxing.boxInt(1));
                                            } catch (Throwable th12) {
                                                Result.Companion companion17 = Result.INSTANCE;
                                                objM21constructorimpl7 = Result.m21constructorimpl(ResultKt.createFailure(th12));
                                            }
                                            thM24exceptionOrNullimpl5 = Result.m24exceptionOrNullimpl(objM21constructorimpl7);
                                            if (thM24exceptionOrNullimpl5 == null) {
                                                throw thM24exceptionOrNullimpl5;
                                            }
                                            i9 = 1;
                                            iVar5 = iVar2;
                                            objM21constructorimpl6 = Result.m21constructorimpl(objM21constructorimpl7);
                                        } catch (Throwable th13) {
                                            th = th13;
                                            i9 = 1;
                                            iVar5 = iVar2;
                                            Result.Companion companion18 = Result.INSTANCE;
                                            objM21constructorimpl6 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        }
                                        if (Result.m28isSuccessimpl(objM21constructorimpl6) && (i9 != 0 || objM21constructorimpl6 != null)) {
                                            if (objM21constructorimpl6 == null) {
                                                jsonObjectBuilderH4 = b0.i.h(iVar2);
                                                jsonElement4 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl6 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (String) objM21constructorimpl6);
                                            } else if (objM21constructorimpl6 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Number) objM21constructorimpl6);
                                            } else if (objM21constructorimpl6 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Boolean) objM21constructorimpl6);
                                            } else {
                                                if (objM21constructorimpl6 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl6);
                                                }
                                                jsonObjectBuilderH4 = b0.i.h(iVar2);
                                                jsonElement4 = (JsonElement) objM21constructorimpl6;
                                            }
                                            jsonObjectBuilderH4.put(str4, jsonElement4);
                                        }
                                        thM24exceptionOrNullimpl8 = Result.m24exceptionOrNullimpl(objM21constructorimpl6);
                                        if (thM24exceptionOrNullimpl8 != null) {
                                            s0.a aVar6 = s0.a;
                                            aVar6.h("Collection of attribute " + str4 + " failed.", new Object[0]);
                                            aVar6.d(thM24exceptionOrNullimpl8);
                                            b0.i.k(iVar2, str4, thM24exceptionOrNullimpl8);
                                        }
                                        iVar2 = iVar5;
                                        break;
                                    } else {
                                        iVar2.j().add(dVarF3);
                                    }
                                    displayInfo3 = this.p;
                                    str5 = "density";
                                    dVarF4 = b0.i.f(iVar2, "density", CollectionsKt.emptyList());
                                    if (dVarF4 == null) {
                                        try {
                                            Result.Companion companion19 = Result.INSTANCE;
                                            try {
                                                objM21constructorimpl8 = Result.m21constructorimpl(Boxing.boxInt(displayInfo3.d().densityDpi));
                                            } catch (Throwable th14) {
                                                Result.Companion companion20 = Result.INSTANCE;
                                                objM21constructorimpl8 = Result.m21constructorimpl(ResultKt.createFailure(th14));
                                            }
                                            thM24exceptionOrNullimpl7 = Result.m24exceptionOrNullimpl(objM21constructorimpl8);
                                            if (thM24exceptionOrNullimpl7 == null) {
                                                throw thM24exceptionOrNullimpl7;
                                            }
                                            i3 = 1;
                                            iVar6 = iVar2;
                                            objM21constructorimpl9 = Result.m21constructorimpl(objM21constructorimpl8);
                                        } catch (Throwable th15) {
                                            th = th15;
                                            i3 = 1;
                                            iVar6 = iVar2;
                                            Result.Companion companion21 = Result.INSTANCE;
                                            objM21constructorimpl9 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        }
                                        if (Result.m28isSuccessimpl(objM21constructorimpl9) && (i3 != 0 || objM21constructorimpl9 != null)) {
                                            if (objM21constructorimpl9 == null) {
                                                jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                jsonElement5 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl9 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (String) objM21constructorimpl9);
                                            } else if (objM21constructorimpl9 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Number) objM21constructorimpl9);
                                            } else if (objM21constructorimpl9 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Boolean) objM21constructorimpl9);
                                            } else {
                                                if (!(objM21constructorimpl9 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl9);
                                                }
                                                jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                jsonElement5 = (JsonElement) objM21constructorimpl9;
                                            }
                                            jsonObjectBuilderH5.put(str5, jsonElement5);
                                        }
                                        thM24exceptionOrNullimpl10 = Result.m24exceptionOrNullimpl(objM21constructorimpl9);
                                        if (thM24exceptionOrNullimpl10 != null) {
                                            s0.a aVar7 = s0.a;
                                            aVar7.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                                            aVar7.d(thM24exceptionOrNullimpl10);
                                            b0.i.k(iVar2, str5, thM24exceptionOrNullimpl10);
                                        }
                                        iVar2 = iVar6;
                                        break;
                                    } else {
                                        iVar2.j().add(dVarF4);
                                    }
                                    displayInfo4 = this.p;
                                    str6 = "density_dpi";
                                    dVarF5 = b0.i.f(iVar2, "density_dpi", CollectionsKt.emptyList());
                                    if (dVarF5 == null) {
                                        try {
                                            Result.Companion companion22 = Result.INSTANCE;
                                            try {
                                                objM21constructorimpl10 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo4.d().density));
                                            } catch (Throwable th16) {
                                                Result.Companion companion23 = Result.INSTANCE;
                                                objM21constructorimpl10 = Result.m21constructorimpl(ResultKt.createFailure(th16));
                                            }
                                            thM24exceptionOrNullimpl9 = Result.m24exceptionOrNullimpl(objM21constructorimpl10);
                                            if (thM24exceptionOrNullimpl9 != null) {
                                                throw thM24exceptionOrNullimpl9;
                                            }
                                            i4 = 1;
                                            iVar7 = iVar2;
                                            objM21constructorimpl11 = Result.m21constructorimpl(objM21constructorimpl10);
                                        } catch (Throwable th17) {
                                            th = th17;
                                            i4 = 1;
                                            iVar7 = iVar2;
                                            Result.Companion companion24 = Result.INSTANCE;
                                            objM21constructorimpl11 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        }
                                        if (Result.m28isSuccessimpl(objM21constructorimpl11) && (i4 != 0 || objM21constructorimpl11 != null)) {
                                            if (objM21constructorimpl11 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                jsonElement6 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl11 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (String) objM21constructorimpl11);
                                            } else if (objM21constructorimpl11 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Number) objM21constructorimpl11);
                                            } else if (objM21constructorimpl11 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Boolean) objM21constructorimpl11);
                                            } else {
                                                if (objM21constructorimpl11 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl11);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                jsonElement6 = (JsonElement) objM21constructorimpl11;
                                            }
                                            jsonObjectBuilderH6.put(str6, jsonElement6);
                                        }
                                        thM24exceptionOrNullimpl12 = Result.m24exceptionOrNullimpl(objM21constructorimpl11);
                                        if (thM24exceptionOrNullimpl12 != null) {
                                            s0.a aVar8 = s0.a;
                                            int iK14 = ((k() + n()) * k()) % l();
                                            m();
                                            aVar8.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                            aVar8.d(thM24exceptionOrNullimpl12);
                                            b0.i.k(iVar2, str6, thM24exceptionOrNullimpl12);
                                        }
                                        iVar2 = iVar7;
                                        break;
                                    } else {
                                        iVar2.j().add(dVarF5);
                                    }
                                    displayInfo5 = this.p;
                                    str7 = "scaled_density";
                                    dVarF6 = b0.i.f(iVar2, "scaled_density", CollectionsKt.emptyList());
                                    if (dVarF6 == null) {
                                        try {
                                            Result.Companion companion25 = Result.INSTANCE;
                                            try {
                                                objM21constructorimpl13 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo5.d().scaledDensity));
                                            } catch (Throwable th18) {
                                                Result.Companion companion26 = Result.INSTANCE;
                                                objM21constructorimpl13 = Result.m21constructorimpl(ResultKt.createFailure(th18));
                                            }
                                            thM24exceptionOrNullimpl11 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                            if (thM24exceptionOrNullimpl11 == null) {
                                                throw thM24exceptionOrNullimpl11;
                                            }
                                            int iK15 = ((k() + n()) * k()) % l();
                                            m();
                                            int iK16 = ((k() + n()) * k()) % l();
                                            m();
                                            i9 = 1;
                                            iVar8 = iVar2;
                                            objM21constructorimpl12 = Result.m21constructorimpl(objM21constructorimpl13);
                                        } catch (Throwable th19) {
                                            th = th19;
                                            i9 = 1;
                                            iVar8 = iVar2;
                                            Result.Companion companion27 = Result.INSTANCE;
                                            objM21constructorimpl12 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        }
                                        if (Result.m28isSuccessimpl(objM21constructorimpl12) && (i9 != 0 || objM21constructorimpl12 != null)) {
                                            if (objM21constructorimpl12 == null) {
                                                b0.i.h(iVar2).put(str7, JsonNull.INSTANCE);
                                            } else if (objM21constructorimpl12 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (String) objM21constructorimpl12);
                                            } else if (objM21constructorimpl12 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Number) objM21constructorimpl12);
                                            } else if (objM21constructorimpl12 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Boolean) objM21constructorimpl12);
                                            } else {
                                                if (objM21constructorimpl12 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl12);
                                                }
                                                b0.i.h(iVar2).put(str7, (JsonElement) objM21constructorimpl12);
                                                int iK17 = k();
                                                int iN8 = (iK17 * (n() + iK17)) % l();
                                            }
                                        }
                                        thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl12);
                                        if (thM24exceptionOrNullimpl14 != null) {
                                            s0.a aVar9 = s0.a;
                                            aVar9.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                            aVar9.d(thM24exceptionOrNullimpl14);
                                            b0.i.k(iVar2, str7, thM24exceptionOrNullimpl14);
                                        }
                                        iVar2 = iVar8;
                                        break;
                                    } else {
                                        iVar2.j().add(dVarF6);
                                    }
                                    displayInfo6 = this.p;
                                    str8 = "xdpi";
                                    dVarF7 = b0.i.f(iVar2, "xdpi", CollectionsKt.emptyList());
                                    if (dVarF7 != null) {
                                        iVar2.j().add(dVarF7);
                                    } else {
                                        try {
                                            Result.Companion companion28 = Result.INSTANCE;
                                            try {
                                                objM21constructorimpl14 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo6.d().xdpi));
                                                int iK18 = k();
                                                int iN9 = (iK18 * (n() + iK18)) % l();
                                            } catch (Throwable th20) {
                                                Result.Companion companion29 = Result.INSTANCE;
                                                objM21constructorimpl14 = Result.m21constructorimpl(ResultKt.createFailure(th20));
                                            }
                                            thM24exceptionOrNullimpl13 = Result.m24exceptionOrNullimpl(objM21constructorimpl14);
                                            if (thM24exceptionOrNullimpl13 == null) {
                                                throw thM24exceptionOrNullimpl13;
                                            }
                                            i5 = 1;
                                            iVar9 = iVar2;
                                            objM21constructorimpl15 = Result.m21constructorimpl(objM21constructorimpl14);
                                        } catch (Throwable th21) {
                                            th = th21;
                                            i5 = 1;
                                            iVar9 = iVar2;
                                            Result.Companion companion30 = Result.INSTANCE;
                                            objM21constructorimpl15 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        }
                                        if (Result.m28isSuccessimpl(objM21constructorimpl15) && (i5 != 0 || objM21constructorimpl15 != null)) {
                                            if (objM21constructorimpl15 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                jsonElement7 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl15 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (String) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Number) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Boolean) objM21constructorimpl15);
                                            } else {
                                                if (!(objM21constructorimpl15 instanceof JsonElement)) {
                                                    IllegalArgumentException illegalArgumentException = new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                    int iK19 = k();
                                                    int iN10 = (iK19 * (n() + iK19)) % l();
                                                    int iK20 = k();
                                                    int iN11 = (iK20 * (n() + iK20)) % l();
                                                    throw illegalArgumentException;
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                jsonElement7 = (JsonElement) objM21constructorimpl15;
                                                int iK21 = ((k() + n()) * k()) % l();
                                                m();
                                            }
                                            jsonObjectBuilderH7.put(str8, jsonElement7);
                                        }
                                        thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                        if (thM24exceptionOrNullimpl16 != null) {
                                            s0.a aVar10 = s0.a;
                                            aVar10.h("Collection of attribute " + str8 + " failed.", new Object[0]);
                                            aVar10.d(thM24exceptionOrNullimpl16);
                                            b0.i.k(iVar2, str8, thM24exceptionOrNullimpl16);
                                        }
                                        iVar2 = iVar9;
                                    }
                                    displayInfo7 = this.p;
                                    str9 = "ydpi";
                                    dVarF8 = b0.i.f(iVar2, "ydpi", CollectionsKt.emptyList());
                                    if (dVarF8 == null) {
                                        try {
                                            Result.Companion companion31 = Result.INSTANCE;
                                            int iK22 = k();
                                            int iN12 = (iK22 * (n() + iK22)) % l();
                                            try {
                                                objM21constructorimpl17 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo7.d().ydpi));
                                            } catch (Throwable th22) {
                                                Result.Companion companion32 = Result.INSTANCE;
                                                objM21constructorimpl17 = Result.m21constructorimpl(ResultKt.createFailure(th22));
                                            }
                                            thM24exceptionOrNullimpl15 = Result.m24exceptionOrNullimpl(objM21constructorimpl17);
                                            if (thM24exceptionOrNullimpl15 != null) {
                                                throw thM24exceptionOrNullimpl15;
                                            }
                                            i9 = 1;
                                            iVar10 = iVar2;
                                            objM21constructorimpl16 = Result.m21constructorimpl(objM21constructorimpl17);
                                        } catch (Throwable th23) {
                                            th = th23;
                                            i9 = 1;
                                            iVar10 = iVar2;
                                            Result.Companion companion33 = Result.INSTANCE;
                                            objM21constructorimpl16 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        }
                                        if (Result.m28isSuccessimpl(objM21constructorimpl16) && (i9 != 0 || objM21constructorimpl16 != null)) {
                                            if (objM21constructorimpl16 == null) {
                                                jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                jsonElement8 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (String) objM21constructorimpl16);
                                            } else if (objM21constructorimpl16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Number) objM21constructorimpl16);
                                            } else if (objM21constructorimpl16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Boolean) objM21constructorimpl16);
                                            } else {
                                                if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                                                }
                                                jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                jsonElement8 = (JsonElement) objM21constructorimpl16;
                                            }
                                            jsonObjectBuilderH8.put(str9, jsonElement8);
                                        }
                                        thM24exceptionOrNullimpl18 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                                        if (thM24exceptionOrNullimpl18 != null) {
                                            s0.a aVar11 = s0.a;
                                            aVar11.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar11.d(thM24exceptionOrNullimpl18);
                                            b0.i.k(iVar2, str9, thM24exceptionOrNullimpl18);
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
                                    gVar2 = this.q;
                                    dVarF9 = b0.i.f(iVar11, "user_interface_style", of);
                                    if (dVarF9 == null) {
                                        try {
                                            Result.Companion companion34 = Result.INSTANCE;
                                            try {
                                                i6 = g.j(gVar2).getResources().getConfiguration().uiMode & 48;
                                                if (i6 == 16) {
                                                    str11 = "nightmode_disabled";
                                                } else if (i6 != 32) {
                                                    str11 = "nightmode_undefined";
                                                } else {
                                                    str11 = "nightmode_enabled";
                                                }
                                                objM21constructorimpl18 = Result.m21constructorimpl(str11);
                                            } catch (Throwable th24) {
                                                Result.Companion companion35 = Result.INSTANCE;
                                                objM21constructorimpl18 = Result.m21constructorimpl(ResultKt.createFailure(th24));
                                            }
                                            objM21constructorimpl19 = objM21constructorimpl18;
                                            thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl19);
                                            if (thM24exceptionOrNullimpl17 != null) {
                                                throw thM24exceptionOrNullimpl17;
                                            }
                                            str10 = "user_interface_style";
                                            objM21constructorimpl20 = Result.m21constructorimpl(objM21constructorimpl19);
                                        } catch (Throwable th25) {
                                            th = th25;
                                            str10 = "user_interface_style";
                                            Result.Companion companion36 = Result.INSTANCE;
                                            objM21constructorimpl20 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        }
                                        if (Result.m28isSuccessimpl(objM21constructorimpl20) && (i10 != 0 || objM21constructorimpl20 != null)) {
                                            if (objM21constructorimpl20 == null) {
                                                jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                jsonElement9 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl20 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) objM21constructorimpl20);
                                            } else if (objM21constructorimpl20 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) objM21constructorimpl20);
                                            } else if (objM21constructorimpl20 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) objM21constructorimpl20);
                                            } else {
                                                if (objM21constructorimpl20 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl20);
                                                }
                                                jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                jsonElement9 = (JsonElement) objM21constructorimpl20;
                                            }
                                            jsonObjectBuilderH9.put(str10, jsonElement9);
                                        }
                                        thM24exceptionOrNullimpl19 = Result.m24exceptionOrNullimpl(objM21constructorimpl20);
                                        if (thM24exceptionOrNullimpl19 != null) {
                                            s0.a aVar12 = s0.a;
                                            aVar12.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar12.d(thM24exceptionOrNullimpl19);
                                            b0.i.k(iVar11, str10, thM24exceptionOrNullimpl19);
                                        }
                                        break;
                                    } else {
                                        iVar11.j().add(dVarF9);
                                    }
                                    return Unit.INSTANCE;
                                case 1:
                                    i7 = this.m;
                                    Throwable th26 = (Throwable) this.l;
                                    iVar2 = (b0.i) this.k;
                                    str12 = (String) this.j;
                                    iVar12 = (b0.i) this.o;
                                    try {
                                        try {
                                            ResultKt.throwOnFailure(obj);
                                            objM21constructorimpl21 = Result.m21constructorimpl(obj);
                                            break;
                                        } catch (Throwable th27) {
                                            Result.Companion companion37 = Result.INSTANCE;
                                            objM21constructorimpl21 = Result.m21constructorimpl(ResultKt.createFailure(th27));
                                        }
                                        int iK24 = k();
                                        int iN13 = (iK24 * (n() + iK24)) % l();
                                        Throwable thM24exceptionOrNullimpl25 = Result.m24exceptionOrNullimpl(objM21constructorimpl21);
                                        if (thM24exceptionOrNullimpl25 != null) {
                                            s0.a aVar13 = s0.a;
                                            aVar13.h("Fallback for attribute " + str12 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                            aVar13.d(thM24exceptionOrNullimpl25);
                                            throw th26;
                                        }
                                        objM21constructorimpl22 = Result.m21constructorimpl(objM21constructorimpl21);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl22)) {
                                            if (objM21constructorimpl22 == null) {
                                                jsonObjectBuilderH10 = b0.i.h(iVar2);
                                                jsonElement10 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl22 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str12, (String) objM21constructorimpl22);
                                            } else if (objM21constructorimpl22 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str12, (Number) objM21constructorimpl22);
                                            } else if (objM21constructorimpl22 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str12, (Boolean) objM21constructorimpl22);
                                            } else {
                                                if (objM21constructorimpl22 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl22);
                                                }
                                                jsonObjectBuilderH10 = b0.i.h(iVar2);
                                                jsonElement10 = (JsonElement) objM21constructorimpl22;
                                            }
                                            jsonObjectBuilderH10.put(str12, jsonElement10);
                                        }
                                        thM24exceptionOrNullimpl21 = Result.m24exceptionOrNullimpl(objM21constructorimpl22);
                                        if (thM24exceptionOrNullimpl21 != null) {
                                            s0.a aVar14 = s0.a;
                                            aVar14.h("Collection of attribute " + str12 + " failed.", new Object[0]);
                                            aVar14.d(thM24exceptionOrNullimpl21);
                                            b0.i.k(iVar2, str12, thM24exceptionOrNullimpl21);
                                        }
                                        iVar2 = iVar12;
                                        displayInfo8 = this.p;
                                        str14 = "bounds_height";
                                        dVarF10 = b0.i.f(iVar2, "bounds_height", CollectionsKt.emptyList());
                                        if (dVarF10 == null) {
                                            iVar2.j().add(dVarF10);
                                        } else {
                                            int iK25 = k();
                                            int iN14 = (iK25 * (n() + iK25)) % l();
                                            Result.Companion companion38 = Result.INSTANCE;
                                            Integer numBoxInt3 = Boxing.boxInt(displayInfo8.d().widthPixels);
                                            int iK26 = ((k() + n()) * k()) % l();
                                            m();
                                            objM21constructorimpl23 = Result.m21constructorimpl(numBoxInt3);
                                            thM24exceptionOrNullimpl20 = Result.m24exceptionOrNullimpl(objM21constructorimpl23);
                                            if (thM24exceptionOrNullimpl20 == null) {
                                                throw thM24exceptionOrNullimpl20;
                                            }
                                            i8 = 1;
                                            iVar13 = iVar2;
                                            objM21constructorimpl24 = Result.m21constructorimpl(objM21constructorimpl23);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl24)) {
                                                if (objM21constructorimpl24 == null) {
                                                    jsonObjectBuilderH11 = b0.i.h(iVar2);
                                                    jsonElement11 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl24 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str14, (String) objM21constructorimpl24);
                                                } else if (objM21constructorimpl24 instanceof Number) {
                                                    JsonObjectBuilder jsonObjectBuilderH14 = b0.i.h(iVar2);
                                                    int iK27 = k();
                                                    int iN15 = (iK27 * (n() + iK27)) % l();
                                                    int iK28 = k();
                                                    int iN16 = (iK28 * (n() + iK28)) % l();
                                                    JsonElementBuildersKt.put(jsonObjectBuilderH14, str14, (Number) objM21constructorimpl24);
                                                    int iK29 = ((k() + n()) * k()) % l();
                                                    m();
                                                } else if (objM21constructorimpl24 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str14, (Boolean) objM21constructorimpl24);
                                                } else {
                                                    if (!(objM21constructorimpl24 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl24);
                                                    }
                                                    jsonObjectBuilderH11 = b0.i.h(iVar2);
                                                    jsonElement11 = (JsonElement) objM21constructorimpl24;
                                                }
                                                jsonObjectBuilderH11.put(str14, jsonElement11);
                                            }
                                            thM24exceptionOrNullimpl23 = Result.m24exceptionOrNullimpl(objM21constructorimpl24);
                                            if (thM24exceptionOrNullimpl23 != null) {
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
                                                aVar15.d(thM24exceptionOrNullimpl23);
                                                b0.i.k(iVar2, str14, thM24exceptionOrNullimpl23);
                                                int iK110 = k();
                                                int iK111 = ((k() + n()) * k()) % l();
                                                m();
                                                int iN18 = (iK110 * (n() + iK110)) % l();
                                            }
                                            iVar2 = iVar13;
                                        }
                                        displayInfo9 = this.p;
                                        str = "bounds_width";
                                        dVarF11 = b0.i.f(iVar2, "bounds_width", CollectionsKt.emptyList());
                                        if (dVarF11 == null) {
                                            iVar2.j().add(dVarF11);
                                        } else {
                                            Result.Companion companion39 = Result.INSTANCE;
                                            objM21constructorimpl25 = Result.m21constructorimpl(Boxing.boxInt(displayInfo9.d().heightPixels));
                                            thM24exceptionOrNullimpl22 = Result.m24exceptionOrNullimpl(objM21constructorimpl25);
                                            if (thM24exceptionOrNullimpl22 != null) {
                                                throw thM24exceptionOrNullimpl22;
                                            }
                                            i9 = 1;
                                            iVar = iVar2;
                                            objM21constructorimpl = Result.m21constructorimpl(objM21constructorimpl25);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl)) {
                                                if (objM21constructorimpl == null) {
                                                    jsonObjectBuilderH = b0.i.h(iVar2);
                                                    jsonElement = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str, (String) objM21constructorimpl);
                                                } else if (objM21constructorimpl instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str, (Number) objM21constructorimpl);
                                                } else if (objM21constructorimpl instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str, (Boolean) objM21constructorimpl);
                                                } else {
                                                    if (objM21constructorimpl instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl);
                                                    }
                                                    jsonObjectBuilderH = b0.i.h(iVar2);
                                                    jsonElement = (JsonElement) objM21constructorimpl;
                                                }
                                                jsonObjectBuilderH.put(str, jsonElement);
                                            }
                                            thM24exceptionOrNullimpl2 = Result.m24exceptionOrNullimpl(objM21constructorimpl);
                                            if (thM24exceptionOrNullimpl2 != null) {
                                                s0.a aVar16 = s0.a;
                                                aVar16.h("Collection of attribute " + str + " failed.", new Object[0]);
                                                aVar16.d(thM24exceptionOrNullimpl2);
                                                b0.i.k(iVar2, str, thM24exceptionOrNullimpl2);
                                            }
                                            iVar2 = iVar;
                                        }
                                        int iK112 = k();
                                        int iN19 = (iK112 * (n() + iK112)) % l();
                                        gVar = this.q;
                                        displayInfo = this.p;
                                        str2 = "size_height";
                                        dVarF = b0.i.f(iVar2, "size_height", CollectionsKt.emptyList());
                                        if (dVarF != null) {
                                            iVar2.j().add(dVarF);
                                        } else {
                                            Result.Companion companion110 = Result.INSTANCE;
                                            typedArrayObtainStyledAttributes = g.j(gVar).obtainStyledAttributes(new int[]{R.attr.actionBarSize});
                                            dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
                                            typedArrayObtainStyledAttributes.recycle();
                                            if (dimensionPixelSize > 0) {
                                                numBoxInt = Boxing.boxInt(displayInfo.d().heightPixels - dimensionPixelSize);
                                            } else {
                                                numBoxInt = Boxing.boxInt(displayInfo.d().heightPixels);
                                            }
                                            objM21constructorimpl2 = Result.m21constructorimpl(numBoxInt);
                                            thM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl2);
                                            if (thM24exceptionOrNullimpl == null) {
                                                throw thM24exceptionOrNullimpl;
                                            }
                                            i = 1;
                                            iVar3 = iVar2;
                                            objM21constructorimpl3 = Result.m21constructorimpl(objM21constructorimpl2);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl3)) {
                                                if (objM21constructorimpl3 == null) {
                                                    jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                    jsonElement2 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl3 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (String) objM21constructorimpl3);
                                                } else if (objM21constructorimpl3 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Number) objM21constructorimpl3);
                                                } else if (objM21constructorimpl3 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Boolean) objM21constructorimpl3);
                                                } else {
                                                    if (!(objM21constructorimpl3 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl3);
                                                    }
                                                    jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                    jsonElement2 = (JsonElement) objM21constructorimpl3;
                                                }
                                                jsonObjectBuilderH2.put(str2, jsonElement2);
                                            }
                                            thM24exceptionOrNullimpl4 = Result.m24exceptionOrNullimpl(objM21constructorimpl3);
                                            if (thM24exceptionOrNullimpl4 != null) {
                                                s0.a aVar17 = s0.a;
                                                aVar17.h("Collection of attribute " + str2 + " failed.", new Object[0]);
                                                aVar17.d(thM24exceptionOrNullimpl4);
                                                b0.i.k(iVar2, str2, thM24exceptionOrNullimpl4);
                                            }
                                            iVar2 = iVar3;
                                        }
                                        displayInfo2 = this.p;
                                        str3 = "size_width";
                                        dVarF2 = b0.i.f(iVar2, "size_width", CollectionsKt.emptyList());
                                        if (dVarF2 == null) {
                                            iVar2.j().add(dVarF2);
                                        } else {
                                            Result.Companion companion111 = Result.INSTANCE;
                                            objM21constructorimpl4 = Result.m21constructorimpl(Boxing.boxInt(displayInfo2.d().widthPixels));
                                            thM24exceptionOrNullimpl3 = Result.m24exceptionOrNullimpl(objM21constructorimpl4);
                                            if (thM24exceptionOrNullimpl3 != null) {
                                                throw thM24exceptionOrNullimpl3;
                                            }
                                            i2 = 1;
                                            iVar4 = iVar2;
                                            objM21constructorimpl5 = Result.m21constructorimpl(objM21constructorimpl4);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl5)) {
                                                if (objM21constructorimpl5 == null) {
                                                    jsonObjectBuilderH3 = b0.i.h(iVar2);
                                                    jsonElement3 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl5 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (String) objM21constructorimpl5);
                                                } else if (objM21constructorimpl5 instanceof Number) {
                                                    JsonObjectBuilder jsonObjectBuilderH15 = b0.i.h(iVar2);
                                                    int iK113 = ((k() + n()) * k()) % l();
                                                    m();
                                                    JsonElementBuildersKt.put(jsonObjectBuilderH15, str3, (Number) objM21constructorimpl5);
                                                } else if (objM21constructorimpl5 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Boolean) objM21constructorimpl5);
                                                } else {
                                                    if (objM21constructorimpl5 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl5);
                                                    }
                                                    jsonObjectBuilderH3 = b0.i.h(iVar2);
                                                    jsonElement3 = (JsonElement) objM21constructorimpl5;
                                                }
                                                jsonObjectBuilderH3.put(str3, jsonElement3);
                                            }
                                            thM24exceptionOrNullimpl6 = Result.m24exceptionOrNullimpl(objM21constructorimpl5);
                                            if (thM24exceptionOrNullimpl6 != null) {
                                                s0.a aVar18 = s0.a;
                                                aVar18.h("Collection of attribute " + str3 + " failed.", new Object[0]);
                                                aVar18.d(thM24exceptionOrNullimpl6);
                                                b0.i.k(iVar2, str3, thM24exceptionOrNullimpl6);
                                            }
                                            iVar2 = iVar4;
                                        }
                                        str4 = "color_depth";
                                        dVarF3 = b0.i.f(iVar2, "color_depth", CollectionsKt.emptyList());
                                        if (dVarF3 == null) {
                                            iVar2.j().add(dVarF3);
                                        } else {
                                            Result.Companion companion112 = Result.INSTANCE;
                                            objM21constructorimpl7 = Result.m21constructorimpl(Boxing.boxInt(1));
                                            thM24exceptionOrNullimpl5 = Result.m24exceptionOrNullimpl(objM21constructorimpl7);
                                            if (thM24exceptionOrNullimpl5 == null) {
                                                throw thM24exceptionOrNullimpl5;
                                            }
                                            i9 = 1;
                                            iVar5 = iVar2;
                                            objM21constructorimpl6 = Result.m21constructorimpl(objM21constructorimpl7);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl6)) {
                                                if (objM21constructorimpl6 == null) {
                                                    jsonObjectBuilderH4 = b0.i.h(iVar2);
                                                    jsonElement4 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl6 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (String) objM21constructorimpl6);
                                                } else if (objM21constructorimpl6 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Number) objM21constructorimpl6);
                                                } else if (objM21constructorimpl6 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Boolean) objM21constructorimpl6);
                                                } else {
                                                    if (objM21constructorimpl6 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl6);
                                                    }
                                                    jsonObjectBuilderH4 = b0.i.h(iVar2);
                                                    jsonElement4 = (JsonElement) objM21constructorimpl6;
                                                }
                                                jsonObjectBuilderH4.put(str4, jsonElement4);
                                            }
                                            thM24exceptionOrNullimpl8 = Result.m24exceptionOrNullimpl(objM21constructorimpl6);
                                            if (thM24exceptionOrNullimpl8 != null) {
                                                s0.a aVar19 = s0.a;
                                                aVar19.h("Collection of attribute " + str4 + " failed.", new Object[0]);
                                                aVar19.d(thM24exceptionOrNullimpl8);
                                                b0.i.k(iVar2, str4, thM24exceptionOrNullimpl8);
                                            }
                                            iVar2 = iVar5;
                                        }
                                        displayInfo3 = this.p;
                                        str5 = "density";
                                        dVarF4 = b0.i.f(iVar2, "density", CollectionsKt.emptyList());
                                        if (dVarF4 == null) {
                                            iVar2.j().add(dVarF4);
                                        } else {
                                            Result.Companion companion113 = Result.INSTANCE;
                                            objM21constructorimpl8 = Result.m21constructorimpl(Boxing.boxInt(displayInfo3.d().densityDpi));
                                            thM24exceptionOrNullimpl7 = Result.m24exceptionOrNullimpl(objM21constructorimpl8);
                                            if (thM24exceptionOrNullimpl7 == null) {
                                                throw thM24exceptionOrNullimpl7;
                                            }
                                            i3 = 1;
                                            iVar6 = iVar2;
                                            objM21constructorimpl9 = Result.m21constructorimpl(objM21constructorimpl8);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl9)) {
                                                if (objM21constructorimpl9 == null) {
                                                    jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                    jsonElement5 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl9 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (String) objM21constructorimpl9);
                                                } else if (objM21constructorimpl9 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Number) objM21constructorimpl9);
                                                } else if (objM21constructorimpl9 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Boolean) objM21constructorimpl9);
                                                } else {
                                                    if (!(objM21constructorimpl9 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl9);
                                                    }
                                                    jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                    jsonElement5 = (JsonElement) objM21constructorimpl9;
                                                }
                                                jsonObjectBuilderH5.put(str5, jsonElement5);
                                            }
                                            thM24exceptionOrNullimpl10 = Result.m24exceptionOrNullimpl(objM21constructorimpl9);
                                            if (thM24exceptionOrNullimpl10 != null) {
                                                s0.a aVar20 = s0.a;
                                                aVar20.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                                                aVar20.d(thM24exceptionOrNullimpl10);
                                                b0.i.k(iVar2, str5, thM24exceptionOrNullimpl10);
                                            }
                                            iVar2 = iVar6;
                                        }
                                        displayInfo4 = this.p;
                                        str6 = "density_dpi";
                                        dVarF5 = b0.i.f(iVar2, "density_dpi", CollectionsKt.emptyList());
                                        if (dVarF5 == null) {
                                            iVar2.j().add(dVarF5);
                                        } else {
                                            Result.Companion companion210 = Result.INSTANCE;
                                            objM21constructorimpl10 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo4.d().density));
                                            thM24exceptionOrNullimpl9 = Result.m24exceptionOrNullimpl(objM21constructorimpl10);
                                            if (thM24exceptionOrNullimpl9 != null) {
                                                throw thM24exceptionOrNullimpl9;
                                            }
                                            i4 = 1;
                                            iVar7 = iVar2;
                                            objM21constructorimpl11 = Result.m21constructorimpl(objM21constructorimpl10);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl11)) {
                                                if (objM21constructorimpl11 == null) {
                                                    jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                    jsonElement6 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl11 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (String) objM21constructorimpl11);
                                                } else if (objM21constructorimpl11 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Number) objM21constructorimpl11);
                                                } else if (objM21constructorimpl11 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Boolean) objM21constructorimpl11);
                                                } else {
                                                    if (objM21constructorimpl11 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl11);
                                                    }
                                                    jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                    jsonElement6 = (JsonElement) objM21constructorimpl11;
                                                }
                                                jsonObjectBuilderH6.put(str6, jsonElement6);
                                            }
                                            thM24exceptionOrNullimpl12 = Result.m24exceptionOrNullimpl(objM21constructorimpl11);
                                            if (thM24exceptionOrNullimpl12 != null) {
                                                s0.a aVar21 = s0.a;
                                                int iK114 = ((k() + n()) * k()) % l();
                                                m();
                                                aVar21.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                                aVar21.d(thM24exceptionOrNullimpl12);
                                                b0.i.k(iVar2, str6, thM24exceptionOrNullimpl12);
                                            }
                                            iVar2 = iVar7;
                                        }
                                        displayInfo5 = this.p;
                                        str7 = "scaled_density";
                                        dVarF6 = b0.i.f(iVar2, "scaled_density", CollectionsKt.emptyList());
                                        if (dVarF6 == null) {
                                            iVar2.j().add(dVarF6);
                                        } else {
                                            Result.Companion companion211 = Result.INSTANCE;
                                            objM21constructorimpl13 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo5.d().scaledDensity));
                                            thM24exceptionOrNullimpl11 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                            if (thM24exceptionOrNullimpl11 == null) {
                                                throw thM24exceptionOrNullimpl11;
                                            }
                                            int iK115 = ((k() + n()) * k()) % l();
                                            m();
                                            int iK116 = ((k() + n()) * k()) % l();
                                            m();
                                            i9 = 1;
                                            iVar8 = iVar2;
                                            objM21constructorimpl12 = Result.m21constructorimpl(objM21constructorimpl13);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl12)) {
                                                if (objM21constructorimpl12 == null) {
                                                    b0.i.h(iVar2).put(str7, JsonNull.INSTANCE);
                                                } else if (objM21constructorimpl12 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (String) objM21constructorimpl12);
                                                } else if (objM21constructorimpl12 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Number) objM21constructorimpl12);
                                                } else if (objM21constructorimpl12 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Boolean) objM21constructorimpl12);
                                                } else {
                                                    if (objM21constructorimpl12 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl12);
                                                    }
                                                    b0.i.h(iVar2).put(str7, (JsonElement) objM21constructorimpl12);
                                                    int iK117 = k();
                                                    int iN20 = (iK117 * (n() + iK117)) % l();
                                                }
                                            }
                                            thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl12);
                                            if (thM24exceptionOrNullimpl14 != null) {
                                                s0.a aVar22 = s0.a;
                                                aVar22.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                                aVar22.d(thM24exceptionOrNullimpl14);
                                                b0.i.k(iVar2, str7, thM24exceptionOrNullimpl14);
                                            }
                                            iVar2 = iVar8;
                                        }
                                        displayInfo6 = this.p;
                                        str8 = "xdpi";
                                        dVarF7 = b0.i.f(iVar2, "xdpi", CollectionsKt.emptyList());
                                        if (dVarF7 != null) {
                                            iVar2.j().add(dVarF7);
                                        } else {
                                            Result.Companion companion212 = Result.INSTANCE;
                                            objM21constructorimpl14 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo6.d().xdpi));
                                            int iK118 = k();
                                            int iN21 = (iK118 * (n() + iK118)) % l();
                                            thM24exceptionOrNullimpl13 = Result.m24exceptionOrNullimpl(objM21constructorimpl14);
                                            if (thM24exceptionOrNullimpl13 == null) {
                                                throw thM24exceptionOrNullimpl13;
                                            }
                                            i5 = 1;
                                            iVar9 = iVar2;
                                            objM21constructorimpl15 = Result.m21constructorimpl(objM21constructorimpl14);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                                if (objM21constructorimpl15 == null) {
                                                    jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                    jsonElement7 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl15 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (String) objM21constructorimpl15);
                                                } else if (objM21constructorimpl15 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Number) objM21constructorimpl15);
                                                } else if (objM21constructorimpl15 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Boolean) objM21constructorimpl15);
                                                } else {
                                                    if (!(objM21constructorimpl15 instanceof JsonElement)) {
                                                        IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                        int iK119 = k();
                                                        int iN110 = (iK119 * (n() + iK119)) % l();
                                                        int iK210 = k();
                                                        int iN111 = (iK210 * (n() + iK210)) % l();
                                                        throw illegalArgumentException2;
                                                    }
                                                    jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                    jsonElement7 = (JsonElement) objM21constructorimpl15;
                                                    int iK211 = ((k() + n()) * k()) % l();
                                                    m();
                                                }
                                                jsonObjectBuilderH7.put(str8, jsonElement7);
                                            }
                                            thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                            if (thM24exceptionOrNullimpl16 != null) {
                                                s0.a aVar110 = s0.a;
                                                aVar110.h("Collection of attribute " + str8 + " failed.", new Object[0]);
                                                aVar110.d(thM24exceptionOrNullimpl16);
                                                b0.i.k(iVar2, str8, thM24exceptionOrNullimpl16);
                                            }
                                            iVar2 = iVar9;
                                        }
                                        displayInfo7 = this.p;
                                        str9 = "ydpi";
                                        dVarF8 = b0.i.f(iVar2, "ydpi", CollectionsKt.emptyList());
                                        if (dVarF8 == null) {
                                            iVar2.j().add(dVarF8);
                                            int iK212 = ((k() + n()) * k()) % l();
                                            m();
                                            iVar11 = iVar2;
                                        } else {
                                            Result.Companion companion310 = Result.INSTANCE;
                                            int iK213 = k();
                                            int iN112 = (iK213 * (n() + iK213)) % l();
                                            objM21constructorimpl17 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo7.d().ydpi));
                                            thM24exceptionOrNullimpl15 = Result.m24exceptionOrNullimpl(objM21constructorimpl17);
                                            if (thM24exceptionOrNullimpl15 != null) {
                                                throw thM24exceptionOrNullimpl15;
                                            }
                                            i9 = 1;
                                            iVar10 = iVar2;
                                            objM21constructorimpl16 = Result.m21constructorimpl(objM21constructorimpl17);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl16)) {
                                                if (objM21constructorimpl16 == null) {
                                                    jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                    jsonElement8 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl16 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (String) objM21constructorimpl16);
                                                } else if (objM21constructorimpl16 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Number) objM21constructorimpl16);
                                                } else if (objM21constructorimpl16 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Boolean) objM21constructorimpl16);
                                                } else {
                                                    if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                                                    }
                                                    jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                    jsonElement8 = (JsonElement) objM21constructorimpl16;
                                                }
                                                jsonObjectBuilderH8.put(str9, jsonElement8);
                                            }
                                            thM24exceptionOrNullimpl18 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                                            if (thM24exceptionOrNullimpl18 != null) {
                                                s0.a aVar111 = s0.a;
                                                aVar111.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                                aVar111.d(thM24exceptionOrNullimpl18);
                                                b0.i.k(iVar2, str9, thM24exceptionOrNullimpl18);
                                            }
                                            iVar11 = iVar10;
                                        }
                                        Set of2 = SetsKt.setOf(g.k.a());
                                        gVar2 = this.q;
                                        dVarF9 = b0.i.f(iVar11, "user_interface_style", of2);
                                        if (dVarF9 == null) {
                                            iVar11.j().add(dVarF9);
                                        } else {
                                            Result.Companion companion311 = Result.INSTANCE;
                                            i6 = g.j(gVar2).getResources().getConfiguration().uiMode & 48;
                                            if (i6 == 16) {
                                                str11 = "nightmode_disabled";
                                            } else if (i6 != 32) {
                                                str11 = "nightmode_undefined";
                                            } else {
                                                str11 = "nightmode_enabled";
                                            }
                                            objM21constructorimpl18 = Result.m21constructorimpl(str11);
                                            objM21constructorimpl19 = objM21constructorimpl18;
                                            thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl19);
                                            if (thM24exceptionOrNullimpl17 != null) {
                                                throw thM24exceptionOrNullimpl17;
                                            }
                                            str10 = "user_interface_style";
                                            objM21constructorimpl20 = Result.m21constructorimpl(objM21constructorimpl19);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl20)) {
                                                if (objM21constructorimpl20 == null) {
                                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                    jsonElement9 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl20 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) objM21constructorimpl20);
                                                } else if (objM21constructorimpl20 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) objM21constructorimpl20);
                                                } else if (objM21constructorimpl20 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) objM21constructorimpl20);
                                                } else {
                                                    if (objM21constructorimpl20 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl20);
                                                    }
                                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                    jsonElement9 = (JsonElement) objM21constructorimpl20;
                                                }
                                                jsonObjectBuilderH9.put(str10, jsonElement9);
                                            }
                                            thM24exceptionOrNullimpl19 = Result.m24exceptionOrNullimpl(objM21constructorimpl20);
                                            if (thM24exceptionOrNullimpl19 != null) {
                                                s0.a aVar112 = s0.a;
                                                aVar112.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                                aVar112.d(thM24exceptionOrNullimpl19);
                                                b0.i.k(iVar11, str10, thM24exceptionOrNullimpl19);
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    } catch (Throwable th28) {
                                        th = th28;
                                        Result.Companion companion40 = Result.INSTANCE;
                                        objM21constructorimpl22 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                    }
                                    break;
                                case 2:
                                    i8 = this.m;
                                    Throwable th29 = (Throwable) this.l;
                                    iVar2 = (b0.i) this.k;
                                    str14 = (String) this.j;
                                    iVar13 = (b0.i) this.o;
                                    try {
                                        try {
                                            ResultKt.throwOnFailure(obj);
                                            int iK33 = k();
                                            int iN22 = (iK33 * (n() + iK33)) % l();
                                            objM21constructorimpl23 = Result.m21constructorimpl(obj);
                                            break;
                                        } catch (Throwable th30) {
                                            Result.Companion companion41 = Result.INSTANCE;
                                            objM21constructorimpl23 = Result.m21constructorimpl(ResultKt.createFailure(th30));
                                        }
                                        Throwable thM24exceptionOrNullimpl26 = Result.m24exceptionOrNullimpl(objM21constructorimpl23);
                                        if (thM24exceptionOrNullimpl26 != null) {
                                            s0.a aVar23 = s0.a;
                                            aVar23.h("Fallback for attribute " + str14 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                            aVar23.d(thM24exceptionOrNullimpl26);
                                            throw th29;
                                        }
                                        objM21constructorimpl24 = Result.m21constructorimpl(objM21constructorimpl23);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl24)) {
                                            if (objM21constructorimpl24 == null) {
                                                jsonObjectBuilderH11 = b0.i.h(iVar2);
                                                jsonElement11 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl24 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str14, (String) objM21constructorimpl24);
                                            } else if (objM21constructorimpl24 instanceof Number) {
                                                JsonObjectBuilder jsonObjectBuilderH16 = b0.i.h(iVar2);
                                                int iK214 = k();
                                                int iN113 = (iK214 * (n() + iK214)) % l();
                                                int iK215 = k();
                                                int iN114 = (iK215 * (n() + iK215)) % l();
                                                JsonElementBuildersKt.put(jsonObjectBuilderH16, str14, (Number) objM21constructorimpl24);
                                                int iK216 = ((k() + n()) * k()) % l();
                                                m();
                                            } else if (objM21constructorimpl24 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str14, (Boolean) objM21constructorimpl24);
                                            } else {
                                                if (!(objM21constructorimpl24 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl24);
                                                }
                                                jsonObjectBuilderH11 = b0.i.h(iVar2);
                                                jsonElement11 = (JsonElement) objM21constructorimpl24;
                                            }
                                            jsonObjectBuilderH11.put(str14, jsonElement11);
                                        }
                                        thM24exceptionOrNullimpl23 = Result.m24exceptionOrNullimpl(objM21constructorimpl24);
                                        if (thM24exceptionOrNullimpl23 != null) {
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
                                            aVar113.d(thM24exceptionOrNullimpl23);
                                            b0.i.k(iVar2, str14, thM24exceptionOrNullimpl23);
                                            int iK1110 = k();
                                            int iK1111 = ((k() + n()) * k()) % l();
                                            m();
                                            int iN116 = (iK1110 * (n() + iK1110)) % l();
                                        }
                                        iVar2 = iVar13;
                                        displayInfo9 = this.p;
                                        str = "bounds_width";
                                        dVarF11 = b0.i.f(iVar2, "bounds_width", CollectionsKt.emptyList());
                                        if (dVarF11 == null) {
                                            iVar2.j().add(dVarF11);
                                        } else {
                                            Result.Companion companion312 = Result.INSTANCE;
                                            objM21constructorimpl25 = Result.m21constructorimpl(Boxing.boxInt(displayInfo9.d().heightPixels));
                                            thM24exceptionOrNullimpl22 = Result.m24exceptionOrNullimpl(objM21constructorimpl25);
                                            if (thM24exceptionOrNullimpl22 != null) {
                                                throw thM24exceptionOrNullimpl22;
                                            }
                                            i9 = 1;
                                            iVar = iVar2;
                                            objM21constructorimpl = Result.m21constructorimpl(objM21constructorimpl25);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl)) {
                                                if (objM21constructorimpl == null) {
                                                    jsonObjectBuilderH = b0.i.h(iVar2);
                                                    jsonElement = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str, (String) objM21constructorimpl);
                                                } else if (objM21constructorimpl instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str, (Number) objM21constructorimpl);
                                                } else if (objM21constructorimpl instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str, (Boolean) objM21constructorimpl);
                                                } else {
                                                    if (objM21constructorimpl instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl);
                                                    }
                                                    jsonObjectBuilderH = b0.i.h(iVar2);
                                                    jsonElement = (JsonElement) objM21constructorimpl;
                                                }
                                                jsonObjectBuilderH.put(str, jsonElement);
                                            }
                                            thM24exceptionOrNullimpl2 = Result.m24exceptionOrNullimpl(objM21constructorimpl);
                                            if (thM24exceptionOrNullimpl2 != null) {
                                                s0.a aVar114 = s0.a;
                                                aVar114.h("Collection of attribute " + str + " failed.", new Object[0]);
                                                aVar114.d(thM24exceptionOrNullimpl2);
                                                b0.i.k(iVar2, str, thM24exceptionOrNullimpl2);
                                            }
                                            iVar2 = iVar;
                                        }
                                        int iK1112 = k();
                                        int iN117 = (iK1112 * (n() + iK1112)) % l();
                                        gVar = this.q;
                                        displayInfo = this.p;
                                        str2 = "size_height";
                                        dVarF = b0.i.f(iVar2, "size_height", CollectionsKt.emptyList());
                                        if (dVarF != null) {
                                            iVar2.j().add(dVarF);
                                        } else {
                                            Result.Companion companion114 = Result.INSTANCE;
                                            typedArrayObtainStyledAttributes = g.j(gVar).obtainStyledAttributes(new int[]{R.attr.actionBarSize});
                                            dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
                                            typedArrayObtainStyledAttributes.recycle();
                                            if (dimensionPixelSize > 0) {
                                                numBoxInt = Boxing.boxInt(displayInfo.d().heightPixels - dimensionPixelSize);
                                            } else {
                                                numBoxInt = Boxing.boxInt(displayInfo.d().heightPixels);
                                            }
                                            objM21constructorimpl2 = Result.m21constructorimpl(numBoxInt);
                                            thM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl2);
                                            if (thM24exceptionOrNullimpl == null) {
                                                throw thM24exceptionOrNullimpl;
                                            }
                                            i = 1;
                                            iVar3 = iVar2;
                                            objM21constructorimpl3 = Result.m21constructorimpl(objM21constructorimpl2);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl3)) {
                                                if (objM21constructorimpl3 == null) {
                                                    jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                    jsonElement2 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl3 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (String) objM21constructorimpl3);
                                                } else if (objM21constructorimpl3 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Number) objM21constructorimpl3);
                                                } else if (objM21constructorimpl3 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Boolean) objM21constructorimpl3);
                                                } else {
                                                    if (!(objM21constructorimpl3 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl3);
                                                    }
                                                    jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                    jsonElement2 = (JsonElement) objM21constructorimpl3;
                                                }
                                                jsonObjectBuilderH2.put(str2, jsonElement2);
                                            }
                                            thM24exceptionOrNullimpl4 = Result.m24exceptionOrNullimpl(objM21constructorimpl3);
                                            if (thM24exceptionOrNullimpl4 != null) {
                                                s0.a aVar115 = s0.a;
                                                aVar115.h("Collection of attribute " + str2 + " failed.", new Object[0]);
                                                aVar115.d(thM24exceptionOrNullimpl4);
                                                b0.i.k(iVar2, str2, thM24exceptionOrNullimpl4);
                                            }
                                            iVar2 = iVar3;
                                        }
                                        displayInfo2 = this.p;
                                        str3 = "size_width";
                                        dVarF2 = b0.i.f(iVar2, "size_width", CollectionsKt.emptyList());
                                        if (dVarF2 == null) {
                                            iVar2.j().add(dVarF2);
                                        } else {
                                            Result.Companion companion115 = Result.INSTANCE;
                                            objM21constructorimpl4 = Result.m21constructorimpl(Boxing.boxInt(displayInfo2.d().widthPixels));
                                            thM24exceptionOrNullimpl3 = Result.m24exceptionOrNullimpl(objM21constructorimpl4);
                                            if (thM24exceptionOrNullimpl3 != null) {
                                                throw thM24exceptionOrNullimpl3;
                                            }
                                            i2 = 1;
                                            iVar4 = iVar2;
                                            objM21constructorimpl5 = Result.m21constructorimpl(objM21constructorimpl4);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl5)) {
                                                if (objM21constructorimpl5 == null) {
                                                    jsonObjectBuilderH3 = b0.i.h(iVar2);
                                                    jsonElement3 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl5 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (String) objM21constructorimpl5);
                                                } else if (objM21constructorimpl5 instanceof Number) {
                                                    JsonObjectBuilder jsonObjectBuilderH17 = b0.i.h(iVar2);
                                                    int iK1113 = ((k() + n()) * k()) % l();
                                                    m();
                                                    JsonElementBuildersKt.put(jsonObjectBuilderH17, str3, (Number) objM21constructorimpl5);
                                                } else if (objM21constructorimpl5 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Boolean) objM21constructorimpl5);
                                                } else {
                                                    if (objM21constructorimpl5 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl5);
                                                    }
                                                    jsonObjectBuilderH3 = b0.i.h(iVar2);
                                                    jsonElement3 = (JsonElement) objM21constructorimpl5;
                                                }
                                                jsonObjectBuilderH3.put(str3, jsonElement3);
                                            }
                                            thM24exceptionOrNullimpl6 = Result.m24exceptionOrNullimpl(objM21constructorimpl5);
                                            if (thM24exceptionOrNullimpl6 != null) {
                                                s0.a aVar116 = s0.a;
                                                aVar116.h("Collection of attribute " + str3 + " failed.", new Object[0]);
                                                aVar116.d(thM24exceptionOrNullimpl6);
                                                b0.i.k(iVar2, str3, thM24exceptionOrNullimpl6);
                                            }
                                            iVar2 = iVar4;
                                        }
                                        str4 = "color_depth";
                                        dVarF3 = b0.i.f(iVar2, "color_depth", CollectionsKt.emptyList());
                                        if (dVarF3 == null) {
                                            iVar2.j().add(dVarF3);
                                        } else {
                                            Result.Companion companion116 = Result.INSTANCE;
                                            objM21constructorimpl7 = Result.m21constructorimpl(Boxing.boxInt(1));
                                            thM24exceptionOrNullimpl5 = Result.m24exceptionOrNullimpl(objM21constructorimpl7);
                                            if (thM24exceptionOrNullimpl5 == null) {
                                                throw thM24exceptionOrNullimpl5;
                                            }
                                            i9 = 1;
                                            iVar5 = iVar2;
                                            objM21constructorimpl6 = Result.m21constructorimpl(objM21constructorimpl7);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl6)) {
                                                if (objM21constructorimpl6 == null) {
                                                    jsonObjectBuilderH4 = b0.i.h(iVar2);
                                                    jsonElement4 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl6 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (String) objM21constructorimpl6);
                                                } else if (objM21constructorimpl6 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Number) objM21constructorimpl6);
                                                } else if (objM21constructorimpl6 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Boolean) objM21constructorimpl6);
                                                } else {
                                                    if (objM21constructorimpl6 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl6);
                                                    }
                                                    jsonObjectBuilderH4 = b0.i.h(iVar2);
                                                    jsonElement4 = (JsonElement) objM21constructorimpl6;
                                                }
                                                jsonObjectBuilderH4.put(str4, jsonElement4);
                                            }
                                            thM24exceptionOrNullimpl8 = Result.m24exceptionOrNullimpl(objM21constructorimpl6);
                                            if (thM24exceptionOrNullimpl8 != null) {
                                                s0.a aVar117 = s0.a;
                                                aVar117.h("Collection of attribute " + str4 + " failed.", new Object[0]);
                                                aVar117.d(thM24exceptionOrNullimpl8);
                                                b0.i.k(iVar2, str4, thM24exceptionOrNullimpl8);
                                            }
                                            iVar2 = iVar5;
                                        }
                                        displayInfo3 = this.p;
                                        str5 = "density";
                                        dVarF4 = b0.i.f(iVar2, "density", CollectionsKt.emptyList());
                                        if (dVarF4 == null) {
                                            iVar2.j().add(dVarF4);
                                        } else {
                                            Result.Companion companion117 = Result.INSTANCE;
                                            objM21constructorimpl8 = Result.m21constructorimpl(Boxing.boxInt(displayInfo3.d().densityDpi));
                                            thM24exceptionOrNullimpl7 = Result.m24exceptionOrNullimpl(objM21constructorimpl8);
                                            if (thM24exceptionOrNullimpl7 == null) {
                                                throw thM24exceptionOrNullimpl7;
                                            }
                                            i3 = 1;
                                            iVar6 = iVar2;
                                            objM21constructorimpl9 = Result.m21constructorimpl(objM21constructorimpl8);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl9)) {
                                                if (objM21constructorimpl9 == null) {
                                                    jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                    jsonElement5 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl9 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (String) objM21constructorimpl9);
                                                } else if (objM21constructorimpl9 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Number) objM21constructorimpl9);
                                                } else if (objM21constructorimpl9 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Boolean) objM21constructorimpl9);
                                                } else {
                                                    if (!(objM21constructorimpl9 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl9);
                                                    }
                                                    jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                    jsonElement5 = (JsonElement) objM21constructorimpl9;
                                                }
                                                jsonObjectBuilderH5.put(str5, jsonElement5);
                                            }
                                            thM24exceptionOrNullimpl10 = Result.m24exceptionOrNullimpl(objM21constructorimpl9);
                                            if (thM24exceptionOrNullimpl10 != null) {
                                                s0.a aVar24 = s0.a;
                                                aVar24.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                                                aVar24.d(thM24exceptionOrNullimpl10);
                                                b0.i.k(iVar2, str5, thM24exceptionOrNullimpl10);
                                            }
                                            iVar2 = iVar6;
                                        }
                                        displayInfo4 = this.p;
                                        str6 = "density_dpi";
                                        dVarF5 = b0.i.f(iVar2, "density_dpi", CollectionsKt.emptyList());
                                        if (dVarF5 == null) {
                                            iVar2.j().add(dVarF5);
                                        } else {
                                            Result.Companion companion213 = Result.INSTANCE;
                                            objM21constructorimpl10 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo4.d().density));
                                            thM24exceptionOrNullimpl9 = Result.m24exceptionOrNullimpl(objM21constructorimpl10);
                                            if (thM24exceptionOrNullimpl9 != null) {
                                                throw thM24exceptionOrNullimpl9;
                                            }
                                            i4 = 1;
                                            iVar7 = iVar2;
                                            objM21constructorimpl11 = Result.m21constructorimpl(objM21constructorimpl10);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl11)) {
                                                if (objM21constructorimpl11 == null) {
                                                    jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                    jsonElement6 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl11 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (String) objM21constructorimpl11);
                                                } else if (objM21constructorimpl11 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Number) objM21constructorimpl11);
                                                } else if (objM21constructorimpl11 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Boolean) objM21constructorimpl11);
                                                } else {
                                                    if (objM21constructorimpl11 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl11);
                                                    }
                                                    jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                    jsonElement6 = (JsonElement) objM21constructorimpl11;
                                                }
                                                jsonObjectBuilderH6.put(str6, jsonElement6);
                                            }
                                            thM24exceptionOrNullimpl12 = Result.m24exceptionOrNullimpl(objM21constructorimpl11);
                                            if (thM24exceptionOrNullimpl12 != null) {
                                                s0.a aVar25 = s0.a;
                                                int iK1114 = ((k() + n()) * k()) % l();
                                                m();
                                                aVar25.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                                aVar25.d(thM24exceptionOrNullimpl12);
                                                b0.i.k(iVar2, str6, thM24exceptionOrNullimpl12);
                                            }
                                            iVar2 = iVar7;
                                        }
                                        displayInfo5 = this.p;
                                        str7 = "scaled_density";
                                        dVarF6 = b0.i.f(iVar2, "scaled_density", CollectionsKt.emptyList());
                                        if (dVarF6 == null) {
                                            iVar2.j().add(dVarF6);
                                        } else {
                                            Result.Companion companion214 = Result.INSTANCE;
                                            objM21constructorimpl13 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo5.d().scaledDensity));
                                            thM24exceptionOrNullimpl11 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                            if (thM24exceptionOrNullimpl11 == null) {
                                                throw thM24exceptionOrNullimpl11;
                                            }
                                            int iK1115 = ((k() + n()) * k()) % l();
                                            m();
                                            int iK1116 = ((k() + n()) * k()) % l();
                                            m();
                                            i9 = 1;
                                            iVar8 = iVar2;
                                            objM21constructorimpl12 = Result.m21constructorimpl(objM21constructorimpl13);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl12)) {
                                                if (objM21constructorimpl12 == null) {
                                                    b0.i.h(iVar2).put(str7, JsonNull.INSTANCE);
                                                } else if (objM21constructorimpl12 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (String) objM21constructorimpl12);
                                                } else if (objM21constructorimpl12 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Number) objM21constructorimpl12);
                                                } else if (objM21constructorimpl12 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Boolean) objM21constructorimpl12);
                                                } else {
                                                    if (objM21constructorimpl12 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl12);
                                                    }
                                                    b0.i.h(iVar2).put(str7, (JsonElement) objM21constructorimpl12);
                                                    int iK1117 = k();
                                                    int iN23 = (iK1117 * (n() + iK1117)) % l();
                                                }
                                            }
                                            thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl12);
                                            if (thM24exceptionOrNullimpl14 != null) {
                                                s0.a aVar26 = s0.a;
                                                aVar26.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                                aVar26.d(thM24exceptionOrNullimpl14);
                                                b0.i.k(iVar2, str7, thM24exceptionOrNullimpl14);
                                            }
                                            iVar2 = iVar8;
                                        }
                                        displayInfo6 = this.p;
                                        str8 = "xdpi";
                                        dVarF7 = b0.i.f(iVar2, "xdpi", CollectionsKt.emptyList());
                                        if (dVarF7 != null) {
                                            iVar2.j().add(dVarF7);
                                        } else {
                                            Result.Companion companion215 = Result.INSTANCE;
                                            objM21constructorimpl14 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo6.d().xdpi));
                                            int iK1118 = k();
                                            int iN24 = (iK1118 * (n() + iK1118)) % l();
                                            thM24exceptionOrNullimpl13 = Result.m24exceptionOrNullimpl(objM21constructorimpl14);
                                            if (thM24exceptionOrNullimpl13 == null) {
                                                throw thM24exceptionOrNullimpl13;
                                            }
                                            i5 = 1;
                                            iVar9 = iVar2;
                                            objM21constructorimpl15 = Result.m21constructorimpl(objM21constructorimpl14);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                                if (objM21constructorimpl15 == null) {
                                                    jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                    jsonElement7 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl15 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (String) objM21constructorimpl15);
                                                } else if (objM21constructorimpl15 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Number) objM21constructorimpl15);
                                                } else if (objM21constructorimpl15 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Boolean) objM21constructorimpl15);
                                                } else {
                                                    if (!(objM21constructorimpl15 instanceof JsonElement)) {
                                                        IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                        int iK1119 = k();
                                                        int iN118 = (iK1119 * (n() + iK1119)) % l();
                                                        int iK217 = k();
                                                        int iN119 = (iK217 * (n() + iK217)) % l();
                                                        throw illegalArgumentException3;
                                                    }
                                                    jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                    jsonElement7 = (JsonElement) objM21constructorimpl15;
                                                    int iK218 = ((k() + n()) * k()) % l();
                                                    m();
                                                }
                                                jsonObjectBuilderH7.put(str8, jsonElement7);
                                            }
                                            thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                            if (thM24exceptionOrNullimpl16 != null) {
                                                s0.a aVar118 = s0.a;
                                                aVar118.h("Collection of attribute " + str8 + " failed.", new Object[0]);
                                                aVar118.d(thM24exceptionOrNullimpl16);
                                                b0.i.k(iVar2, str8, thM24exceptionOrNullimpl16);
                                            }
                                            iVar2 = iVar9;
                                        }
                                        displayInfo7 = this.p;
                                        str9 = "ydpi";
                                        dVarF8 = b0.i.f(iVar2, "ydpi", CollectionsKt.emptyList());
                                        if (dVarF8 == null) {
                                            iVar2.j().add(dVarF8);
                                            int iK219 = ((k() + n()) * k()) % l();
                                            m();
                                            iVar11 = iVar2;
                                        } else {
                                            Result.Companion companion313 = Result.INSTANCE;
                                            int iK2110 = k();
                                            int iN1110 = (iK2110 * (n() + iK2110)) % l();
                                            objM21constructorimpl17 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo7.d().ydpi));
                                            thM24exceptionOrNullimpl15 = Result.m24exceptionOrNullimpl(objM21constructorimpl17);
                                            if (thM24exceptionOrNullimpl15 != null) {
                                                throw thM24exceptionOrNullimpl15;
                                            }
                                            i9 = 1;
                                            iVar10 = iVar2;
                                            objM21constructorimpl16 = Result.m21constructorimpl(objM21constructorimpl17);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl16)) {
                                                if (objM21constructorimpl16 == null) {
                                                    jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                    jsonElement8 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl16 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (String) objM21constructorimpl16);
                                                } else if (objM21constructorimpl16 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Number) objM21constructorimpl16);
                                                } else if (objM21constructorimpl16 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Boolean) objM21constructorimpl16);
                                                } else {
                                                    if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                                                    }
                                                    jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                    jsonElement8 = (JsonElement) objM21constructorimpl16;
                                                }
                                                jsonObjectBuilderH8.put(str9, jsonElement8);
                                            }
                                            thM24exceptionOrNullimpl18 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                                            if (thM24exceptionOrNullimpl18 != null) {
                                                s0.a aVar119 = s0.a;
                                                aVar119.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                                aVar119.d(thM24exceptionOrNullimpl18);
                                                b0.i.k(iVar2, str9, thM24exceptionOrNullimpl18);
                                            }
                                            iVar11 = iVar10;
                                        }
                                        Set of3 = SetsKt.setOf(g.k.a());
                                        gVar2 = this.q;
                                        dVarF9 = b0.i.f(iVar11, "user_interface_style", of3);
                                        if (dVarF9 == null) {
                                            iVar11.j().add(dVarF9);
                                        } else {
                                            Result.Companion companion314 = Result.INSTANCE;
                                            i6 = g.j(gVar2).getResources().getConfiguration().uiMode & 48;
                                            if (i6 == 16) {
                                                str11 = "nightmode_disabled";
                                            } else if (i6 != 32) {
                                                str11 = "nightmode_undefined";
                                            } else {
                                                str11 = "nightmode_enabled";
                                            }
                                            objM21constructorimpl18 = Result.m21constructorimpl(str11);
                                            objM21constructorimpl19 = objM21constructorimpl18;
                                            thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl19);
                                            if (thM24exceptionOrNullimpl17 != null) {
                                                throw thM24exceptionOrNullimpl17;
                                            }
                                            str10 = "user_interface_style";
                                            objM21constructorimpl20 = Result.m21constructorimpl(objM21constructorimpl19);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl20)) {
                                                if (objM21constructorimpl20 == null) {
                                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                    jsonElement9 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl20 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) objM21constructorimpl20);
                                                } else if (objM21constructorimpl20 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) objM21constructorimpl20);
                                                } else if (objM21constructorimpl20 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) objM21constructorimpl20);
                                                } else {
                                                    if (objM21constructorimpl20 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl20);
                                                    }
                                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                    jsonElement9 = (JsonElement) objM21constructorimpl20;
                                                }
                                                jsonObjectBuilderH9.put(str10, jsonElement9);
                                            }
                                            thM24exceptionOrNullimpl19 = Result.m24exceptionOrNullimpl(objM21constructorimpl20);
                                            if (thM24exceptionOrNullimpl19 != null) {
                                                s0.a aVar1110 = s0.a;
                                                aVar1110.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                                aVar1110.d(thM24exceptionOrNullimpl19);
                                                b0.i.k(iVar11, str10, thM24exceptionOrNullimpl19);
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    } catch (Throwable th31) {
                                        th = th31;
                                        Result.Companion companion42 = Result.INSTANCE;
                                        objM21constructorimpl24 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                    }
                                    break;
                                case 3:
                                    i9 = this.m;
                                    Throwable th32 = (Throwable) this.l;
                                    iVar2 = (b0.i) this.k;
                                    str = (String) this.j;
                                    iVar = (b0.i) this.o;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        objM21constructorimpl25 = Result.m21constructorimpl(obj);
                                        break;
                                    } catch (Throwable th33) {
                                        Result.Companion companion43 = Result.INSTANCE;
                                        objM21constructorimpl25 = Result.m21constructorimpl(ResultKt.createFailure(th33));
                                    }
                                    Throwable thM24exceptionOrNullimpl27 = Result.m24exceptionOrNullimpl(objM21constructorimpl25);
                                    if (thM24exceptionOrNullimpl27 != null) {
                                        s0.a aVar27 = s0.a;
                                        aVar27.h("Fallback for attribute " + str + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                        aVar27.d(thM24exceptionOrNullimpl27);
                                        throw th32;
                                    }
                                    objM21constructorimpl = Result.m21constructorimpl(objM21constructorimpl25);
                                    if (Result.m28isSuccessimpl(objM21constructorimpl)) {
                                        if (objM21constructorimpl == null) {
                                            jsonObjectBuilderH = b0.i.h(iVar2);
                                            jsonElement = JsonNull.INSTANCE;
                                        } else if (objM21constructorimpl instanceof String) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str, (String) objM21constructorimpl);
                                        } else if (objM21constructorimpl instanceof Number) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str, (Number) objM21constructorimpl);
                                        } else if (objM21constructorimpl instanceof Boolean) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str, (Boolean) objM21constructorimpl);
                                        } else {
                                            if (objM21constructorimpl instanceof JsonElement) {
                                                throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl);
                                            }
                                            jsonObjectBuilderH = b0.i.h(iVar2);
                                            jsonElement = (JsonElement) objM21constructorimpl;
                                        }
                                        jsonObjectBuilderH.put(str, jsonElement);
                                    }
                                    thM24exceptionOrNullimpl2 = Result.m24exceptionOrNullimpl(objM21constructorimpl);
                                    if (thM24exceptionOrNullimpl2 != null) {
                                        s0.a aVar1111 = s0.a;
                                        aVar1111.h("Collection of attribute " + str + " failed.", new Object[0]);
                                        aVar1111.d(thM24exceptionOrNullimpl2);
                                        b0.i.k(iVar2, str, thM24exceptionOrNullimpl2);
                                    }
                                    iVar2 = iVar;
                                    int iK11110 = k();
                                    int iN1111 = (iK11110 * (n() + iK11110)) % l();
                                    gVar = this.q;
                                    displayInfo = this.p;
                                    str2 = "size_height";
                                    dVarF = b0.i.f(iVar2, "size_height", CollectionsKt.emptyList());
                                    if (dVarF != null) {
                                        iVar2.j().add(dVarF);
                                    } else {
                                        Result.Companion companion118 = Result.INSTANCE;
                                        typedArrayObtainStyledAttributes = g.j(gVar).obtainStyledAttributes(new int[]{R.attr.actionBarSize});
                                        dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
                                        typedArrayObtainStyledAttributes.recycle();
                                        if (dimensionPixelSize > 0) {
                                            numBoxInt = Boxing.boxInt(displayInfo.d().heightPixels - dimensionPixelSize);
                                        } else {
                                            numBoxInt = Boxing.boxInt(displayInfo.d().heightPixels);
                                        }
                                        objM21constructorimpl2 = Result.m21constructorimpl(numBoxInt);
                                        thM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl2);
                                        if (thM24exceptionOrNullimpl == null) {
                                            throw thM24exceptionOrNullimpl;
                                        }
                                        i = 1;
                                        iVar3 = iVar2;
                                        objM21constructorimpl3 = Result.m21constructorimpl(objM21constructorimpl2);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl3)) {
                                            if (objM21constructorimpl3 == null) {
                                                jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                jsonElement2 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl3 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (String) objM21constructorimpl3);
                                            } else if (objM21constructorimpl3 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Number) objM21constructorimpl3);
                                            } else if (objM21constructorimpl3 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Boolean) objM21constructorimpl3);
                                            } else {
                                                if (!(objM21constructorimpl3 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl3);
                                                }
                                                jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                jsonElement2 = (JsonElement) objM21constructorimpl3;
                                            }
                                            jsonObjectBuilderH2.put(str2, jsonElement2);
                                        }
                                        thM24exceptionOrNullimpl4 = Result.m24exceptionOrNullimpl(objM21constructorimpl3);
                                        if (thM24exceptionOrNullimpl4 != null) {
                                            s0.a aVar1112 = s0.a;
                                            aVar1112.h("Collection of attribute " + str2 + " failed.", new Object[0]);
                                            aVar1112.d(thM24exceptionOrNullimpl4);
                                            b0.i.k(iVar2, str2, thM24exceptionOrNullimpl4);
                                        }
                                        iVar2 = iVar3;
                                    }
                                    displayInfo2 = this.p;
                                    str3 = "size_width";
                                    dVarF2 = b0.i.f(iVar2, "size_width", CollectionsKt.emptyList());
                                    if (dVarF2 == null) {
                                        iVar2.j().add(dVarF2);
                                    } else {
                                        Result.Companion companion119 = Result.INSTANCE;
                                        objM21constructorimpl4 = Result.m21constructorimpl(Boxing.boxInt(displayInfo2.d().widthPixels));
                                        thM24exceptionOrNullimpl3 = Result.m24exceptionOrNullimpl(objM21constructorimpl4);
                                        if (thM24exceptionOrNullimpl3 != null) {
                                            throw thM24exceptionOrNullimpl3;
                                        }
                                        i2 = 1;
                                        iVar4 = iVar2;
                                        objM21constructorimpl5 = Result.m21constructorimpl(objM21constructorimpl4);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl5)) {
                                            if (objM21constructorimpl5 == null) {
                                                jsonObjectBuilderH3 = b0.i.h(iVar2);
                                                jsonElement3 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl5 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (String) objM21constructorimpl5);
                                            } else if (objM21constructorimpl5 instanceof Number) {
                                                JsonObjectBuilder jsonObjectBuilderH18 = b0.i.h(iVar2);
                                                int iK11111 = ((k() + n()) * k()) % l();
                                                m();
                                                JsonElementBuildersKt.put(jsonObjectBuilderH18, str3, (Number) objM21constructorimpl5);
                                            } else if (objM21constructorimpl5 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Boolean) objM21constructorimpl5);
                                            } else {
                                                if (objM21constructorimpl5 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl5);
                                                }
                                                jsonObjectBuilderH3 = b0.i.h(iVar2);
                                                jsonElement3 = (JsonElement) objM21constructorimpl5;
                                            }
                                            jsonObjectBuilderH3.put(str3, jsonElement3);
                                        }
                                        thM24exceptionOrNullimpl6 = Result.m24exceptionOrNullimpl(objM21constructorimpl5);
                                        if (thM24exceptionOrNullimpl6 != null) {
                                            s0.a aVar1113 = s0.a;
                                            aVar1113.h("Collection of attribute " + str3 + " failed.", new Object[0]);
                                            aVar1113.d(thM24exceptionOrNullimpl6);
                                            b0.i.k(iVar2, str3, thM24exceptionOrNullimpl6);
                                        }
                                        iVar2 = iVar4;
                                    }
                                    str4 = "color_depth";
                                    dVarF3 = b0.i.f(iVar2, "color_depth", CollectionsKt.emptyList());
                                    if (dVarF3 == null) {
                                        iVar2.j().add(dVarF3);
                                    } else {
                                        Result.Companion companion1110 = Result.INSTANCE;
                                        objM21constructorimpl7 = Result.m21constructorimpl(Boxing.boxInt(1));
                                        thM24exceptionOrNullimpl5 = Result.m24exceptionOrNullimpl(objM21constructorimpl7);
                                        if (thM24exceptionOrNullimpl5 == null) {
                                            throw thM24exceptionOrNullimpl5;
                                        }
                                        i9 = 1;
                                        iVar5 = iVar2;
                                        objM21constructorimpl6 = Result.m21constructorimpl(objM21constructorimpl7);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl6)) {
                                            if (objM21constructorimpl6 == null) {
                                                jsonObjectBuilderH4 = b0.i.h(iVar2);
                                                jsonElement4 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl6 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (String) objM21constructorimpl6);
                                            } else if (objM21constructorimpl6 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Number) objM21constructorimpl6);
                                            } else if (objM21constructorimpl6 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Boolean) objM21constructorimpl6);
                                            } else {
                                                if (objM21constructorimpl6 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl6);
                                                }
                                                jsonObjectBuilderH4 = b0.i.h(iVar2);
                                                jsonElement4 = (JsonElement) objM21constructorimpl6;
                                            }
                                            jsonObjectBuilderH4.put(str4, jsonElement4);
                                        }
                                        thM24exceptionOrNullimpl8 = Result.m24exceptionOrNullimpl(objM21constructorimpl6);
                                        if (thM24exceptionOrNullimpl8 != null) {
                                            s0.a aVar1114 = s0.a;
                                            aVar1114.h("Collection of attribute " + str4 + " failed.", new Object[0]);
                                            aVar1114.d(thM24exceptionOrNullimpl8);
                                            b0.i.k(iVar2, str4, thM24exceptionOrNullimpl8);
                                        }
                                        iVar2 = iVar5;
                                    }
                                    displayInfo3 = this.p;
                                    str5 = "density";
                                    dVarF4 = b0.i.f(iVar2, "density", CollectionsKt.emptyList());
                                    if (dVarF4 == null) {
                                        iVar2.j().add(dVarF4);
                                    } else {
                                        Result.Companion companion1111 = Result.INSTANCE;
                                        objM21constructorimpl8 = Result.m21constructorimpl(Boxing.boxInt(displayInfo3.d().densityDpi));
                                        thM24exceptionOrNullimpl7 = Result.m24exceptionOrNullimpl(objM21constructorimpl8);
                                        if (thM24exceptionOrNullimpl7 == null) {
                                            throw thM24exceptionOrNullimpl7;
                                        }
                                        i3 = 1;
                                        iVar6 = iVar2;
                                        objM21constructorimpl9 = Result.m21constructorimpl(objM21constructorimpl8);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl9)) {
                                            if (objM21constructorimpl9 == null) {
                                                jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                jsonElement5 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl9 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (String) objM21constructorimpl9);
                                            } else if (objM21constructorimpl9 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Number) objM21constructorimpl9);
                                            } else if (objM21constructorimpl9 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Boolean) objM21constructorimpl9);
                                            } else {
                                                if (!(objM21constructorimpl9 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl9);
                                                }
                                                jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                jsonElement5 = (JsonElement) objM21constructorimpl9;
                                            }
                                            jsonObjectBuilderH5.put(str5, jsonElement5);
                                        }
                                        thM24exceptionOrNullimpl10 = Result.m24exceptionOrNullimpl(objM21constructorimpl9);
                                        if (thM24exceptionOrNullimpl10 != null) {
                                            s0.a aVar28 = s0.a;
                                            aVar28.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                                            aVar28.d(thM24exceptionOrNullimpl10);
                                            b0.i.k(iVar2, str5, thM24exceptionOrNullimpl10);
                                        }
                                        iVar2 = iVar6;
                                    }
                                    displayInfo4 = this.p;
                                    str6 = "density_dpi";
                                    dVarF5 = b0.i.f(iVar2, "density_dpi", CollectionsKt.emptyList());
                                    if (dVarF5 == null) {
                                        iVar2.j().add(dVarF5);
                                    } else {
                                        Result.Companion companion216 = Result.INSTANCE;
                                        objM21constructorimpl10 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo4.d().density));
                                        thM24exceptionOrNullimpl9 = Result.m24exceptionOrNullimpl(objM21constructorimpl10);
                                        if (thM24exceptionOrNullimpl9 != null) {
                                            throw thM24exceptionOrNullimpl9;
                                        }
                                        i4 = 1;
                                        iVar7 = iVar2;
                                        objM21constructorimpl11 = Result.m21constructorimpl(objM21constructorimpl10);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl11)) {
                                            if (objM21constructorimpl11 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                jsonElement6 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl11 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (String) objM21constructorimpl11);
                                            } else if (objM21constructorimpl11 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Number) objM21constructorimpl11);
                                            } else if (objM21constructorimpl11 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Boolean) objM21constructorimpl11);
                                            } else {
                                                if (objM21constructorimpl11 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl11);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                jsonElement6 = (JsonElement) objM21constructorimpl11;
                                            }
                                            jsonObjectBuilderH6.put(str6, jsonElement6);
                                        }
                                        thM24exceptionOrNullimpl12 = Result.m24exceptionOrNullimpl(objM21constructorimpl11);
                                        if (thM24exceptionOrNullimpl12 != null) {
                                            s0.a aVar29 = s0.a;
                                            int iK11112 = ((k() + n()) * k()) % l();
                                            m();
                                            aVar29.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                            aVar29.d(thM24exceptionOrNullimpl12);
                                            b0.i.k(iVar2, str6, thM24exceptionOrNullimpl12);
                                        }
                                        iVar2 = iVar7;
                                    }
                                    displayInfo5 = this.p;
                                    str7 = "scaled_density";
                                    dVarF6 = b0.i.f(iVar2, "scaled_density", CollectionsKt.emptyList());
                                    if (dVarF6 == null) {
                                        iVar2.j().add(dVarF6);
                                    } else {
                                        Result.Companion companion217 = Result.INSTANCE;
                                        objM21constructorimpl13 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo5.d().scaledDensity));
                                        thM24exceptionOrNullimpl11 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                        if (thM24exceptionOrNullimpl11 == null) {
                                            throw thM24exceptionOrNullimpl11;
                                        }
                                        int iK11113 = ((k() + n()) * k()) % l();
                                        m();
                                        int iK11114 = ((k() + n()) * k()) % l();
                                        m();
                                        i9 = 1;
                                        iVar8 = iVar2;
                                        objM21constructorimpl12 = Result.m21constructorimpl(objM21constructorimpl13);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl12)) {
                                            if (objM21constructorimpl12 == null) {
                                                b0.i.h(iVar2).put(str7, JsonNull.INSTANCE);
                                            } else if (objM21constructorimpl12 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (String) objM21constructorimpl12);
                                            } else if (objM21constructorimpl12 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Number) objM21constructorimpl12);
                                            } else if (objM21constructorimpl12 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Boolean) objM21constructorimpl12);
                                            } else {
                                                if (objM21constructorimpl12 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl12);
                                                }
                                                b0.i.h(iVar2).put(str7, (JsonElement) objM21constructorimpl12);
                                                int iK11115 = k();
                                                int iN25 = (iK11115 * (n() + iK11115)) % l();
                                            }
                                        }
                                        thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl12);
                                        if (thM24exceptionOrNullimpl14 != null) {
                                            s0.a aVar210 = s0.a;
                                            aVar210.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                            aVar210.d(thM24exceptionOrNullimpl14);
                                            b0.i.k(iVar2, str7, thM24exceptionOrNullimpl14);
                                        }
                                        iVar2 = iVar8;
                                    }
                                    displayInfo6 = this.p;
                                    str8 = "xdpi";
                                    dVarF7 = b0.i.f(iVar2, "xdpi", CollectionsKt.emptyList());
                                    if (dVarF7 != null) {
                                        iVar2.j().add(dVarF7);
                                    } else {
                                        Result.Companion companion218 = Result.INSTANCE;
                                        objM21constructorimpl14 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo6.d().xdpi));
                                        int iK11116 = k();
                                        int iN26 = (iK11116 * (n() + iK11116)) % l();
                                        thM24exceptionOrNullimpl13 = Result.m24exceptionOrNullimpl(objM21constructorimpl14);
                                        if (thM24exceptionOrNullimpl13 == null) {
                                            throw thM24exceptionOrNullimpl13;
                                        }
                                        i5 = 1;
                                        iVar9 = iVar2;
                                        objM21constructorimpl15 = Result.m21constructorimpl(objM21constructorimpl14);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                            if (objM21constructorimpl15 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                jsonElement7 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl15 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (String) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Number) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Boolean) objM21constructorimpl15);
                                            } else {
                                                if (!(objM21constructorimpl15 instanceof JsonElement)) {
                                                    IllegalArgumentException illegalArgumentException4 = new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                    int iK11117 = k();
                                                    int iN1112 = (iK11117 * (n() + iK11117)) % l();
                                                    int iK2111 = k();
                                                    int iN1113 = (iK2111 * (n() + iK2111)) % l();
                                                    throw illegalArgumentException4;
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                jsonElement7 = (JsonElement) objM21constructorimpl15;
                                                int iK2112 = ((k() + n()) * k()) % l();
                                                m();
                                            }
                                            jsonObjectBuilderH7.put(str8, jsonElement7);
                                        }
                                        thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                        if (thM24exceptionOrNullimpl16 != null) {
                                            s0.a aVar1115 = s0.a;
                                            aVar1115.h("Collection of attribute " + str8 + " failed.", new Object[0]);
                                            aVar1115.d(thM24exceptionOrNullimpl16);
                                            b0.i.k(iVar2, str8, thM24exceptionOrNullimpl16);
                                        }
                                        iVar2 = iVar9;
                                    }
                                    displayInfo7 = this.p;
                                    str9 = "ydpi";
                                    dVarF8 = b0.i.f(iVar2, "ydpi", CollectionsKt.emptyList());
                                    if (dVarF8 == null) {
                                        iVar2.j().add(dVarF8);
                                        int iK2113 = ((k() + n()) * k()) % l();
                                        m();
                                        iVar11 = iVar2;
                                    } else {
                                        Result.Companion companion315 = Result.INSTANCE;
                                        int iK2114 = k();
                                        int iN1114 = (iK2114 * (n() + iK2114)) % l();
                                        objM21constructorimpl17 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo7.d().ydpi));
                                        thM24exceptionOrNullimpl15 = Result.m24exceptionOrNullimpl(objM21constructorimpl17);
                                        if (thM24exceptionOrNullimpl15 != null) {
                                            throw thM24exceptionOrNullimpl15;
                                        }
                                        i9 = 1;
                                        iVar10 = iVar2;
                                        objM21constructorimpl16 = Result.m21constructorimpl(objM21constructorimpl17);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl16)) {
                                            if (objM21constructorimpl16 == null) {
                                                jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                jsonElement8 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (String) objM21constructorimpl16);
                                            } else if (objM21constructorimpl16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Number) objM21constructorimpl16);
                                            } else if (objM21constructorimpl16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Boolean) objM21constructorimpl16);
                                            } else {
                                                if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                                                }
                                                jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                jsonElement8 = (JsonElement) objM21constructorimpl16;
                                            }
                                            jsonObjectBuilderH8.put(str9, jsonElement8);
                                        }
                                        thM24exceptionOrNullimpl18 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                                        if (thM24exceptionOrNullimpl18 != null) {
                                            s0.a aVar1116 = s0.a;
                                            aVar1116.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar1116.d(thM24exceptionOrNullimpl18);
                                            b0.i.k(iVar2, str9, thM24exceptionOrNullimpl18);
                                        }
                                        iVar11 = iVar10;
                                    }
                                    Set of4 = SetsKt.setOf(g.k.a());
                                    gVar2 = this.q;
                                    dVarF9 = b0.i.f(iVar11, "user_interface_style", of4);
                                    if (dVarF9 == null) {
                                        iVar11.j().add(dVarF9);
                                    } else {
                                        Result.Companion companion316 = Result.INSTANCE;
                                        i6 = g.j(gVar2).getResources().getConfiguration().uiMode & 48;
                                        if (i6 == 16) {
                                            str11 = "nightmode_disabled";
                                        } else if (i6 != 32) {
                                            str11 = "nightmode_undefined";
                                        } else {
                                            str11 = "nightmode_enabled";
                                        }
                                        objM21constructorimpl18 = Result.m21constructorimpl(str11);
                                        objM21constructorimpl19 = objM21constructorimpl18;
                                        thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl19);
                                        if (thM24exceptionOrNullimpl17 != null) {
                                            throw thM24exceptionOrNullimpl17;
                                        }
                                        str10 = "user_interface_style";
                                        objM21constructorimpl20 = Result.m21constructorimpl(objM21constructorimpl19);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl20)) {
                                            if (objM21constructorimpl20 == null) {
                                                jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                jsonElement9 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl20 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) objM21constructorimpl20);
                                            } else if (objM21constructorimpl20 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) objM21constructorimpl20);
                                            } else if (objM21constructorimpl20 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) objM21constructorimpl20);
                                            } else {
                                                if (objM21constructorimpl20 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl20);
                                                }
                                                jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                jsonElement9 = (JsonElement) objM21constructorimpl20;
                                            }
                                            jsonObjectBuilderH9.put(str10, jsonElement9);
                                        }
                                        thM24exceptionOrNullimpl19 = Result.m24exceptionOrNullimpl(objM21constructorimpl20);
                                        if (thM24exceptionOrNullimpl19 != null) {
                                            s0.a aVar1117 = s0.a;
                                            aVar1117.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar1117.d(thM24exceptionOrNullimpl19);
                                            b0.i.k(iVar11, str10, thM24exceptionOrNullimpl19);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                case 4:
                                    i = this.m;
                                    Throwable th34 = (Throwable) this.l;
                                    iVar2 = (b0.i) this.k;
                                    str2 = (String) this.j;
                                    iVar3 = (b0.i) this.o;
                                    try {
                                        try {
                                            ResultKt.throwOnFailure(obj);
                                            objM21constructorimpl2 = Result.m21constructorimpl(obj);
                                            break;
                                        } catch (Throwable th35) {
                                            Result.Companion companion44 = Result.INSTANCE;
                                            objM21constructorimpl2 = Result.m21constructorimpl(ResultKt.createFailure(th35));
                                        }
                                        Throwable thM24exceptionOrNullimpl28 = Result.m24exceptionOrNullimpl(objM21constructorimpl2);
                                        if (thM24exceptionOrNullimpl28 != null) {
                                            s0.a aVar30 = s0.a;
                                            aVar30.h("Fallback for attribute " + str2 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                            aVar30.d(thM24exceptionOrNullimpl28);
                                            throw th34;
                                        }
                                        objM21constructorimpl3 = Result.m21constructorimpl(objM21constructorimpl2);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl3)) {
                                            if (objM21constructorimpl3 == null) {
                                                jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                jsonElement2 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl3 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (String) objM21constructorimpl3);
                                            } else if (objM21constructorimpl3 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Number) objM21constructorimpl3);
                                            } else if (objM21constructorimpl3 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Boolean) objM21constructorimpl3);
                                            } else {
                                                if (!(objM21constructorimpl3 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl3);
                                                }
                                                jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                jsonElement2 = (JsonElement) objM21constructorimpl3;
                                            }
                                            jsonObjectBuilderH2.put(str2, jsonElement2);
                                        }
                                        thM24exceptionOrNullimpl4 = Result.m24exceptionOrNullimpl(objM21constructorimpl3);
                                        if (thM24exceptionOrNullimpl4 != null) {
                                            s0.a aVar1118 = s0.a;
                                            aVar1118.h("Collection of attribute " + str2 + " failed.", new Object[0]);
                                            aVar1118.d(thM24exceptionOrNullimpl4);
                                            b0.i.k(iVar2, str2, thM24exceptionOrNullimpl4);
                                        }
                                        iVar2 = iVar3;
                                        displayInfo2 = this.p;
                                        str3 = "size_width";
                                        dVarF2 = b0.i.f(iVar2, "size_width", CollectionsKt.emptyList());
                                        if (dVarF2 == null) {
                                            iVar2.j().add(dVarF2);
                                        } else {
                                            Result.Companion companion1112 = Result.INSTANCE;
                                            objM21constructorimpl4 = Result.m21constructorimpl(Boxing.boxInt(displayInfo2.d().widthPixels));
                                            thM24exceptionOrNullimpl3 = Result.m24exceptionOrNullimpl(objM21constructorimpl4);
                                            if (thM24exceptionOrNullimpl3 != null) {
                                                throw thM24exceptionOrNullimpl3;
                                            }
                                            i2 = 1;
                                            iVar4 = iVar2;
                                            objM21constructorimpl5 = Result.m21constructorimpl(objM21constructorimpl4);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl5)) {
                                                if (objM21constructorimpl5 == null) {
                                                    jsonObjectBuilderH3 = b0.i.h(iVar2);
                                                    jsonElement3 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl5 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (String) objM21constructorimpl5);
                                                } else if (objM21constructorimpl5 instanceof Number) {
                                                    JsonObjectBuilder jsonObjectBuilderH19 = b0.i.h(iVar2);
                                                    int iK11118 = ((k() + n()) * k()) % l();
                                                    m();
                                                    JsonElementBuildersKt.put(jsonObjectBuilderH19, str3, (Number) objM21constructorimpl5);
                                                } else if (objM21constructorimpl5 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Boolean) objM21constructorimpl5);
                                                } else {
                                                    if (objM21constructorimpl5 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl5);
                                                    }
                                                    jsonObjectBuilderH3 = b0.i.h(iVar2);
                                                    jsonElement3 = (JsonElement) objM21constructorimpl5;
                                                }
                                                jsonObjectBuilderH3.put(str3, jsonElement3);
                                            }
                                            thM24exceptionOrNullimpl6 = Result.m24exceptionOrNullimpl(objM21constructorimpl5);
                                            if (thM24exceptionOrNullimpl6 != null) {
                                                s0.a aVar1119 = s0.a;
                                                aVar1119.h("Collection of attribute " + str3 + " failed.", new Object[0]);
                                                aVar1119.d(thM24exceptionOrNullimpl6);
                                                b0.i.k(iVar2, str3, thM24exceptionOrNullimpl6);
                                            }
                                            iVar2 = iVar4;
                                        }
                                        str4 = "color_depth";
                                        dVarF3 = b0.i.f(iVar2, "color_depth", CollectionsKt.emptyList());
                                        if (dVarF3 == null) {
                                            iVar2.j().add(dVarF3);
                                        } else {
                                            Result.Companion companion1113 = Result.INSTANCE;
                                            objM21constructorimpl7 = Result.m21constructorimpl(Boxing.boxInt(1));
                                            thM24exceptionOrNullimpl5 = Result.m24exceptionOrNullimpl(objM21constructorimpl7);
                                            if (thM24exceptionOrNullimpl5 == null) {
                                                throw thM24exceptionOrNullimpl5;
                                            }
                                            i9 = 1;
                                            iVar5 = iVar2;
                                            objM21constructorimpl6 = Result.m21constructorimpl(objM21constructorimpl7);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl6)) {
                                                if (objM21constructorimpl6 == null) {
                                                    jsonObjectBuilderH4 = b0.i.h(iVar2);
                                                    jsonElement4 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl6 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (String) objM21constructorimpl6);
                                                } else if (objM21constructorimpl6 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Number) objM21constructorimpl6);
                                                } else if (objM21constructorimpl6 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Boolean) objM21constructorimpl6);
                                                } else {
                                                    if (objM21constructorimpl6 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl6);
                                                    }
                                                    jsonObjectBuilderH4 = b0.i.h(iVar2);
                                                    jsonElement4 = (JsonElement) objM21constructorimpl6;
                                                }
                                                jsonObjectBuilderH4.put(str4, jsonElement4);
                                            }
                                            thM24exceptionOrNullimpl8 = Result.m24exceptionOrNullimpl(objM21constructorimpl6);
                                            if (thM24exceptionOrNullimpl8 != null) {
                                                s0.a aVar11110 = s0.a;
                                                aVar11110.h("Collection of attribute " + str4 + " failed.", new Object[0]);
                                                aVar11110.d(thM24exceptionOrNullimpl8);
                                                b0.i.k(iVar2, str4, thM24exceptionOrNullimpl8);
                                            }
                                            iVar2 = iVar5;
                                        }
                                        displayInfo3 = this.p;
                                        str5 = "density";
                                        dVarF4 = b0.i.f(iVar2, "density", CollectionsKt.emptyList());
                                        if (dVarF4 == null) {
                                            iVar2.j().add(dVarF4);
                                        } else {
                                            Result.Companion companion1114 = Result.INSTANCE;
                                            objM21constructorimpl8 = Result.m21constructorimpl(Boxing.boxInt(displayInfo3.d().densityDpi));
                                            thM24exceptionOrNullimpl7 = Result.m24exceptionOrNullimpl(objM21constructorimpl8);
                                            if (thM24exceptionOrNullimpl7 == null) {
                                                throw thM24exceptionOrNullimpl7;
                                            }
                                            i3 = 1;
                                            iVar6 = iVar2;
                                            objM21constructorimpl9 = Result.m21constructorimpl(objM21constructorimpl8);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl9)) {
                                                if (objM21constructorimpl9 == null) {
                                                    jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                    jsonElement5 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl9 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (String) objM21constructorimpl9);
                                                } else if (objM21constructorimpl9 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Number) objM21constructorimpl9);
                                                } else if (objM21constructorimpl9 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Boolean) objM21constructorimpl9);
                                                } else {
                                                    if (!(objM21constructorimpl9 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl9);
                                                    }
                                                    jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                    jsonElement5 = (JsonElement) objM21constructorimpl9;
                                                }
                                                jsonObjectBuilderH5.put(str5, jsonElement5);
                                            }
                                            thM24exceptionOrNullimpl10 = Result.m24exceptionOrNullimpl(objM21constructorimpl9);
                                            if (thM24exceptionOrNullimpl10 != null) {
                                                s0.a aVar211 = s0.a;
                                                aVar211.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                                                aVar211.d(thM24exceptionOrNullimpl10);
                                                b0.i.k(iVar2, str5, thM24exceptionOrNullimpl10);
                                            }
                                            iVar2 = iVar6;
                                        }
                                        displayInfo4 = this.p;
                                        str6 = "density_dpi";
                                        dVarF5 = b0.i.f(iVar2, "density_dpi", CollectionsKt.emptyList());
                                        if (dVarF5 == null) {
                                            iVar2.j().add(dVarF5);
                                        } else {
                                            Result.Companion companion219 = Result.INSTANCE;
                                            objM21constructorimpl10 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo4.d().density));
                                            thM24exceptionOrNullimpl9 = Result.m24exceptionOrNullimpl(objM21constructorimpl10);
                                            if (thM24exceptionOrNullimpl9 != null) {
                                                throw thM24exceptionOrNullimpl9;
                                            }
                                            i4 = 1;
                                            iVar7 = iVar2;
                                            objM21constructorimpl11 = Result.m21constructorimpl(objM21constructorimpl10);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl11)) {
                                                if (objM21constructorimpl11 == null) {
                                                    jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                    jsonElement6 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl11 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (String) objM21constructorimpl11);
                                                } else if (objM21constructorimpl11 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Number) objM21constructorimpl11);
                                                } else if (objM21constructorimpl11 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Boolean) objM21constructorimpl11);
                                                } else {
                                                    if (objM21constructorimpl11 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl11);
                                                    }
                                                    jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                    jsonElement6 = (JsonElement) objM21constructorimpl11;
                                                }
                                                jsonObjectBuilderH6.put(str6, jsonElement6);
                                            }
                                            thM24exceptionOrNullimpl12 = Result.m24exceptionOrNullimpl(objM21constructorimpl11);
                                            if (thM24exceptionOrNullimpl12 != null) {
                                                s0.a aVar212 = s0.a;
                                                int iK11119 = ((k() + n()) * k()) % l();
                                                m();
                                                aVar212.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                                aVar212.d(thM24exceptionOrNullimpl12);
                                                b0.i.k(iVar2, str6, thM24exceptionOrNullimpl12);
                                            }
                                            iVar2 = iVar7;
                                        }
                                        displayInfo5 = this.p;
                                        str7 = "scaled_density";
                                        dVarF6 = b0.i.f(iVar2, "scaled_density", CollectionsKt.emptyList());
                                        if (dVarF6 == null) {
                                            iVar2.j().add(dVarF6);
                                        } else {
                                            Result.Companion companion2110 = Result.INSTANCE;
                                            objM21constructorimpl13 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo5.d().scaledDensity));
                                            thM24exceptionOrNullimpl11 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                            if (thM24exceptionOrNullimpl11 == null) {
                                                throw thM24exceptionOrNullimpl11;
                                            }
                                            int iK111110 = ((k() + n()) * k()) % l();
                                            m();
                                            int iK111111 = ((k() + n()) * k()) % l();
                                            m();
                                            i9 = 1;
                                            iVar8 = iVar2;
                                            objM21constructorimpl12 = Result.m21constructorimpl(objM21constructorimpl13);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl12)) {
                                                if (objM21constructorimpl12 == null) {
                                                    b0.i.h(iVar2).put(str7, JsonNull.INSTANCE);
                                                } else if (objM21constructorimpl12 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (String) objM21constructorimpl12);
                                                } else if (objM21constructorimpl12 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Number) objM21constructorimpl12);
                                                } else if (objM21constructorimpl12 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Boolean) objM21constructorimpl12);
                                                } else {
                                                    if (objM21constructorimpl12 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl12);
                                                    }
                                                    b0.i.h(iVar2).put(str7, (JsonElement) objM21constructorimpl12);
                                                    int iK111112 = k();
                                                    int iN27 = (iK111112 * (n() + iK111112)) % l();
                                                }
                                            }
                                            thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl12);
                                            if (thM24exceptionOrNullimpl14 != null) {
                                                s0.a aVar213 = s0.a;
                                                aVar213.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                                aVar213.d(thM24exceptionOrNullimpl14);
                                                b0.i.k(iVar2, str7, thM24exceptionOrNullimpl14);
                                            }
                                            iVar2 = iVar8;
                                        }
                                        displayInfo6 = this.p;
                                        str8 = "xdpi";
                                        dVarF7 = b0.i.f(iVar2, "xdpi", CollectionsKt.emptyList());
                                        if (dVarF7 != null) {
                                            iVar2.j().add(dVarF7);
                                        } else {
                                            Result.Companion companion2111 = Result.INSTANCE;
                                            objM21constructorimpl14 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo6.d().xdpi));
                                            int iK111113 = k();
                                            int iN28 = (iK111113 * (n() + iK111113)) % l();
                                            thM24exceptionOrNullimpl13 = Result.m24exceptionOrNullimpl(objM21constructorimpl14);
                                            if (thM24exceptionOrNullimpl13 == null) {
                                                throw thM24exceptionOrNullimpl13;
                                            }
                                            i5 = 1;
                                            iVar9 = iVar2;
                                            objM21constructorimpl15 = Result.m21constructorimpl(objM21constructorimpl14);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                                if (objM21constructorimpl15 == null) {
                                                    jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                    jsonElement7 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl15 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (String) objM21constructorimpl15);
                                                } else if (objM21constructorimpl15 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Number) objM21constructorimpl15);
                                                } else if (objM21constructorimpl15 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Boolean) objM21constructorimpl15);
                                                } else {
                                                    if (!(objM21constructorimpl15 instanceof JsonElement)) {
                                                        IllegalArgumentException illegalArgumentException5 = new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                        int iK111114 = k();
                                                        int iN1115 = (iK111114 * (n() + iK111114)) % l();
                                                        int iK2115 = k();
                                                        int iN1116 = (iK2115 * (n() + iK2115)) % l();
                                                        throw illegalArgumentException5;
                                                    }
                                                    jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                    jsonElement7 = (JsonElement) objM21constructorimpl15;
                                                    int iK2116 = ((k() + n()) * k()) % l();
                                                    m();
                                                }
                                                jsonObjectBuilderH7.put(str8, jsonElement7);
                                            }
                                            thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                            if (thM24exceptionOrNullimpl16 != null) {
                                                s0.a aVar11111 = s0.a;
                                                aVar11111.h("Collection of attribute " + str8 + " failed.", new Object[0]);
                                                aVar11111.d(thM24exceptionOrNullimpl16);
                                                b0.i.k(iVar2, str8, thM24exceptionOrNullimpl16);
                                            }
                                            iVar2 = iVar9;
                                        }
                                        displayInfo7 = this.p;
                                        str9 = "ydpi";
                                        dVarF8 = b0.i.f(iVar2, "ydpi", CollectionsKt.emptyList());
                                        if (dVarF8 == null) {
                                            iVar2.j().add(dVarF8);
                                            int iK2117 = ((k() + n()) * k()) % l();
                                            m();
                                            iVar11 = iVar2;
                                        } else {
                                            Result.Companion companion317 = Result.INSTANCE;
                                            int iK2118 = k();
                                            int iN1117 = (iK2118 * (n() + iK2118)) % l();
                                            objM21constructorimpl17 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo7.d().ydpi));
                                            thM24exceptionOrNullimpl15 = Result.m24exceptionOrNullimpl(objM21constructorimpl17);
                                            if (thM24exceptionOrNullimpl15 != null) {
                                                throw thM24exceptionOrNullimpl15;
                                            }
                                            i9 = 1;
                                            iVar10 = iVar2;
                                            objM21constructorimpl16 = Result.m21constructorimpl(objM21constructorimpl17);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl16)) {
                                                if (objM21constructorimpl16 == null) {
                                                    jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                    jsonElement8 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl16 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (String) objM21constructorimpl16);
                                                } else if (objM21constructorimpl16 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Number) objM21constructorimpl16);
                                                } else if (objM21constructorimpl16 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Boolean) objM21constructorimpl16);
                                                } else {
                                                    if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                                                    }
                                                    jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                    jsonElement8 = (JsonElement) objM21constructorimpl16;
                                                }
                                                jsonObjectBuilderH8.put(str9, jsonElement8);
                                            }
                                            thM24exceptionOrNullimpl18 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                                            if (thM24exceptionOrNullimpl18 != null) {
                                                s0.a aVar11112 = s0.a;
                                                aVar11112.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                                aVar11112.d(thM24exceptionOrNullimpl18);
                                                b0.i.k(iVar2, str9, thM24exceptionOrNullimpl18);
                                            }
                                            iVar11 = iVar10;
                                        }
                                        Set of5 = SetsKt.setOf(g.k.a());
                                        gVar2 = this.q;
                                        dVarF9 = b0.i.f(iVar11, "user_interface_style", of5);
                                        if (dVarF9 == null) {
                                            iVar11.j().add(dVarF9);
                                        } else {
                                            Result.Companion companion318 = Result.INSTANCE;
                                            i6 = g.j(gVar2).getResources().getConfiguration().uiMode & 48;
                                            if (i6 == 16) {
                                                str11 = "nightmode_disabled";
                                            } else if (i6 != 32) {
                                                str11 = "nightmode_undefined";
                                            } else {
                                                str11 = "nightmode_enabled";
                                            }
                                            objM21constructorimpl18 = Result.m21constructorimpl(str11);
                                            objM21constructorimpl19 = objM21constructorimpl18;
                                            thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl19);
                                            if (thM24exceptionOrNullimpl17 != null) {
                                                throw thM24exceptionOrNullimpl17;
                                            }
                                            str10 = "user_interface_style";
                                            objM21constructorimpl20 = Result.m21constructorimpl(objM21constructorimpl19);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl20)) {
                                                if (objM21constructorimpl20 == null) {
                                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                    jsonElement9 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl20 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) objM21constructorimpl20);
                                                } else if (objM21constructorimpl20 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) objM21constructorimpl20);
                                                } else if (objM21constructorimpl20 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) objM21constructorimpl20);
                                                } else {
                                                    if (objM21constructorimpl20 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl20);
                                                    }
                                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                    jsonElement9 = (JsonElement) objM21constructorimpl20;
                                                }
                                                jsonObjectBuilderH9.put(str10, jsonElement9);
                                            }
                                            thM24exceptionOrNullimpl19 = Result.m24exceptionOrNullimpl(objM21constructorimpl20);
                                            if (thM24exceptionOrNullimpl19 != null) {
                                                s0.a aVar11113 = s0.a;
                                                aVar11113.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                                aVar11113.d(thM24exceptionOrNullimpl19);
                                                b0.i.k(iVar11, str10, thM24exceptionOrNullimpl19);
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    } catch (Throwable th36) {
                                        th = th36;
                                        Result.Companion companion120 = Result.INSTANCE;
                                        objM21constructorimpl3 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                    }
                                    break;
                                case 5:
                                    i2 = this.m;
                                    Throwable th37 = (Throwable) this.l;
                                    iVar2 = (b0.i) this.k;
                                    str3 = (String) this.j;
                                    iVar4 = (b0.i) this.o;
                                    try {
                                        try {
                                            ResultKt.throwOnFailure(obj);
                                            objM21constructorimpl4 = Result.m21constructorimpl(obj);
                                            break;
                                        } catch (Throwable th38) {
                                            Result.Companion companion45 = Result.INSTANCE;
                                            objM21constructorimpl4 = Result.m21constructorimpl(ResultKt.createFailure(th38));
                                        }
                                        Throwable thM24exceptionOrNullimpl29 = Result.m24exceptionOrNullimpl(objM21constructorimpl4);
                                        if (thM24exceptionOrNullimpl29 != null) {
                                            s0.a aVar31 = s0.a;
                                            aVar31.h("Fallback for attribute " + str3 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                            aVar31.d(thM24exceptionOrNullimpl29);
                                            throw th37;
                                        }
                                        objM21constructorimpl5 = Result.m21constructorimpl(objM21constructorimpl4);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl5)) {
                                            if (objM21constructorimpl5 == null) {
                                                jsonObjectBuilderH3 = b0.i.h(iVar2);
                                                jsonElement3 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl5 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (String) objM21constructorimpl5);
                                            } else if (objM21constructorimpl5 instanceof Number) {
                                                JsonObjectBuilder jsonObjectBuilderH110 = b0.i.h(iVar2);
                                                int iK111115 = ((k() + n()) * k()) % l();
                                                m();
                                                JsonElementBuildersKt.put(jsonObjectBuilderH110, str3, (Number) objM21constructorimpl5);
                                            } else if (objM21constructorimpl5 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Boolean) objM21constructorimpl5);
                                            } else {
                                                if (objM21constructorimpl5 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl5);
                                                }
                                                jsonObjectBuilderH3 = b0.i.h(iVar2);
                                                jsonElement3 = (JsonElement) objM21constructorimpl5;
                                            }
                                            jsonObjectBuilderH3.put(str3, jsonElement3);
                                        }
                                        thM24exceptionOrNullimpl6 = Result.m24exceptionOrNullimpl(objM21constructorimpl5);
                                        if (thM24exceptionOrNullimpl6 != null) {
                                            s0.a aVar11114 = s0.a;
                                            aVar11114.h("Collection of attribute " + str3 + " failed.", new Object[0]);
                                            aVar11114.d(thM24exceptionOrNullimpl6);
                                            b0.i.k(iVar2, str3, thM24exceptionOrNullimpl6);
                                        }
                                        iVar2 = iVar4;
                                        str4 = "color_depth";
                                        dVarF3 = b0.i.f(iVar2, "color_depth", CollectionsKt.emptyList());
                                        if (dVarF3 == null) {
                                            iVar2.j().add(dVarF3);
                                        } else {
                                            Result.Companion companion1115 = Result.INSTANCE;
                                            objM21constructorimpl7 = Result.m21constructorimpl(Boxing.boxInt(1));
                                            thM24exceptionOrNullimpl5 = Result.m24exceptionOrNullimpl(objM21constructorimpl7);
                                            if (thM24exceptionOrNullimpl5 == null) {
                                                throw thM24exceptionOrNullimpl5;
                                            }
                                            i9 = 1;
                                            iVar5 = iVar2;
                                            objM21constructorimpl6 = Result.m21constructorimpl(objM21constructorimpl7);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl6)) {
                                                if (objM21constructorimpl6 == null) {
                                                    jsonObjectBuilderH4 = b0.i.h(iVar2);
                                                    jsonElement4 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl6 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (String) objM21constructorimpl6);
                                                } else if (objM21constructorimpl6 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Number) objM21constructorimpl6);
                                                } else if (objM21constructorimpl6 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Boolean) objM21constructorimpl6);
                                                } else {
                                                    if (objM21constructorimpl6 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl6);
                                                    }
                                                    jsonObjectBuilderH4 = b0.i.h(iVar2);
                                                    jsonElement4 = (JsonElement) objM21constructorimpl6;
                                                }
                                                jsonObjectBuilderH4.put(str4, jsonElement4);
                                            }
                                            thM24exceptionOrNullimpl8 = Result.m24exceptionOrNullimpl(objM21constructorimpl6);
                                            if (thM24exceptionOrNullimpl8 != null) {
                                                s0.a aVar11115 = s0.a;
                                                aVar11115.h("Collection of attribute " + str4 + " failed.", new Object[0]);
                                                aVar11115.d(thM24exceptionOrNullimpl8);
                                                b0.i.k(iVar2, str4, thM24exceptionOrNullimpl8);
                                            }
                                            iVar2 = iVar5;
                                        }
                                        displayInfo3 = this.p;
                                        str5 = "density";
                                        dVarF4 = b0.i.f(iVar2, "density", CollectionsKt.emptyList());
                                        if (dVarF4 == null) {
                                            iVar2.j().add(dVarF4);
                                        } else {
                                            Result.Companion companion1116 = Result.INSTANCE;
                                            objM21constructorimpl8 = Result.m21constructorimpl(Boxing.boxInt(displayInfo3.d().densityDpi));
                                            thM24exceptionOrNullimpl7 = Result.m24exceptionOrNullimpl(objM21constructorimpl8);
                                            if (thM24exceptionOrNullimpl7 == null) {
                                                throw thM24exceptionOrNullimpl7;
                                            }
                                            i3 = 1;
                                            iVar6 = iVar2;
                                            objM21constructorimpl9 = Result.m21constructorimpl(objM21constructorimpl8);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl9)) {
                                                if (objM21constructorimpl9 == null) {
                                                    jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                    jsonElement5 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl9 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (String) objM21constructorimpl9);
                                                } else if (objM21constructorimpl9 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Number) objM21constructorimpl9);
                                                } else if (objM21constructorimpl9 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Boolean) objM21constructorimpl9);
                                                } else {
                                                    if (!(objM21constructorimpl9 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl9);
                                                    }
                                                    jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                    jsonElement5 = (JsonElement) objM21constructorimpl9;
                                                }
                                                jsonObjectBuilderH5.put(str5, jsonElement5);
                                            }
                                            thM24exceptionOrNullimpl10 = Result.m24exceptionOrNullimpl(objM21constructorimpl9);
                                            if (thM24exceptionOrNullimpl10 != null) {
                                                s0.a aVar214 = s0.a;
                                                aVar214.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                                                aVar214.d(thM24exceptionOrNullimpl10);
                                                b0.i.k(iVar2, str5, thM24exceptionOrNullimpl10);
                                            }
                                            iVar2 = iVar6;
                                        }
                                        displayInfo4 = this.p;
                                        str6 = "density_dpi";
                                        dVarF5 = b0.i.f(iVar2, "density_dpi", CollectionsKt.emptyList());
                                        if (dVarF5 == null) {
                                            iVar2.j().add(dVarF5);
                                        } else {
                                            Result.Companion companion2112 = Result.INSTANCE;
                                            objM21constructorimpl10 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo4.d().density));
                                            thM24exceptionOrNullimpl9 = Result.m24exceptionOrNullimpl(objM21constructorimpl10);
                                            if (thM24exceptionOrNullimpl9 != null) {
                                                throw thM24exceptionOrNullimpl9;
                                            }
                                            i4 = 1;
                                            iVar7 = iVar2;
                                            objM21constructorimpl11 = Result.m21constructorimpl(objM21constructorimpl10);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl11)) {
                                                if (objM21constructorimpl11 == null) {
                                                    jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                    jsonElement6 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl11 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (String) objM21constructorimpl11);
                                                } else if (objM21constructorimpl11 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Number) objM21constructorimpl11);
                                                } else if (objM21constructorimpl11 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Boolean) objM21constructorimpl11);
                                                } else {
                                                    if (objM21constructorimpl11 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl11);
                                                    }
                                                    jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                    jsonElement6 = (JsonElement) objM21constructorimpl11;
                                                }
                                                jsonObjectBuilderH6.put(str6, jsonElement6);
                                            }
                                            thM24exceptionOrNullimpl12 = Result.m24exceptionOrNullimpl(objM21constructorimpl11);
                                            if (thM24exceptionOrNullimpl12 != null) {
                                                s0.a aVar215 = s0.a;
                                                int iK111116 = ((k() + n()) * k()) % l();
                                                m();
                                                aVar215.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                                aVar215.d(thM24exceptionOrNullimpl12);
                                                b0.i.k(iVar2, str6, thM24exceptionOrNullimpl12);
                                            }
                                            iVar2 = iVar7;
                                        }
                                        displayInfo5 = this.p;
                                        str7 = "scaled_density";
                                        dVarF6 = b0.i.f(iVar2, "scaled_density", CollectionsKt.emptyList());
                                        if (dVarF6 == null) {
                                            iVar2.j().add(dVarF6);
                                        } else {
                                            Result.Companion companion2113 = Result.INSTANCE;
                                            objM21constructorimpl13 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo5.d().scaledDensity));
                                            thM24exceptionOrNullimpl11 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                            if (thM24exceptionOrNullimpl11 == null) {
                                                throw thM24exceptionOrNullimpl11;
                                            }
                                            int iK111117 = ((k() + n()) * k()) % l();
                                            m();
                                            int iK111118 = ((k() + n()) * k()) % l();
                                            m();
                                            i9 = 1;
                                            iVar8 = iVar2;
                                            objM21constructorimpl12 = Result.m21constructorimpl(objM21constructorimpl13);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl12)) {
                                                if (objM21constructorimpl12 == null) {
                                                    b0.i.h(iVar2).put(str7, JsonNull.INSTANCE);
                                                } else if (objM21constructorimpl12 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (String) objM21constructorimpl12);
                                                } else if (objM21constructorimpl12 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Number) objM21constructorimpl12);
                                                } else if (objM21constructorimpl12 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Boolean) objM21constructorimpl12);
                                                } else {
                                                    if (objM21constructorimpl12 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl12);
                                                    }
                                                    b0.i.h(iVar2).put(str7, (JsonElement) objM21constructorimpl12);
                                                    int iK111119 = k();
                                                    int iN29 = (iK111119 * (n() + iK111119)) % l();
                                                }
                                            }
                                            thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl12);
                                            if (thM24exceptionOrNullimpl14 != null) {
                                                s0.a aVar216 = s0.a;
                                                aVar216.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                                aVar216.d(thM24exceptionOrNullimpl14);
                                                b0.i.k(iVar2, str7, thM24exceptionOrNullimpl14);
                                            }
                                            iVar2 = iVar8;
                                        }
                                        displayInfo6 = this.p;
                                        str8 = "xdpi";
                                        dVarF7 = b0.i.f(iVar2, "xdpi", CollectionsKt.emptyList());
                                        if (dVarF7 != null) {
                                            iVar2.j().add(dVarF7);
                                        } else {
                                            Result.Companion companion2114 = Result.INSTANCE;
                                            objM21constructorimpl14 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo6.d().xdpi));
                                            int iK1111110 = k();
                                            int iN210 = (iK1111110 * (n() + iK1111110)) % l();
                                            thM24exceptionOrNullimpl13 = Result.m24exceptionOrNullimpl(objM21constructorimpl14);
                                            if (thM24exceptionOrNullimpl13 == null) {
                                                throw thM24exceptionOrNullimpl13;
                                            }
                                            i5 = 1;
                                            iVar9 = iVar2;
                                            objM21constructorimpl15 = Result.m21constructorimpl(objM21constructorimpl14);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                                if (objM21constructorimpl15 == null) {
                                                    jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                    jsonElement7 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl15 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (String) objM21constructorimpl15);
                                                } else if (objM21constructorimpl15 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Number) objM21constructorimpl15);
                                                } else if (objM21constructorimpl15 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Boolean) objM21constructorimpl15);
                                                } else {
                                                    if (!(objM21constructorimpl15 instanceof JsonElement)) {
                                                        IllegalArgumentException illegalArgumentException6 = new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                        int iK1111111 = k();
                                                        int iN1118 = (iK1111111 * (n() + iK1111111)) % l();
                                                        int iK2119 = k();
                                                        int iN1119 = (iK2119 * (n() + iK2119)) % l();
                                                        throw illegalArgumentException6;
                                                    }
                                                    jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                    jsonElement7 = (JsonElement) objM21constructorimpl15;
                                                    int iK21110 = ((k() + n()) * k()) % l();
                                                    m();
                                                }
                                                jsonObjectBuilderH7.put(str8, jsonElement7);
                                            }
                                            thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                            if (thM24exceptionOrNullimpl16 != null) {
                                                s0.a aVar11116 = s0.a;
                                                aVar11116.h("Collection of attribute " + str8 + " failed.", new Object[0]);
                                                aVar11116.d(thM24exceptionOrNullimpl16);
                                                b0.i.k(iVar2, str8, thM24exceptionOrNullimpl16);
                                            }
                                            iVar2 = iVar9;
                                        }
                                        displayInfo7 = this.p;
                                        str9 = "ydpi";
                                        dVarF8 = b0.i.f(iVar2, "ydpi", CollectionsKt.emptyList());
                                        if (dVarF8 == null) {
                                            iVar2.j().add(dVarF8);
                                            int iK21111 = ((k() + n()) * k()) % l();
                                            m();
                                            iVar11 = iVar2;
                                        } else {
                                            Result.Companion companion319 = Result.INSTANCE;
                                            int iK21112 = k();
                                            int iN11110 = (iK21112 * (n() + iK21112)) % l();
                                            objM21constructorimpl17 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo7.d().ydpi));
                                            thM24exceptionOrNullimpl15 = Result.m24exceptionOrNullimpl(objM21constructorimpl17);
                                            if (thM24exceptionOrNullimpl15 != null) {
                                                throw thM24exceptionOrNullimpl15;
                                            }
                                            i9 = 1;
                                            iVar10 = iVar2;
                                            objM21constructorimpl16 = Result.m21constructorimpl(objM21constructorimpl17);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl16)) {
                                                if (objM21constructorimpl16 == null) {
                                                    jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                    jsonElement8 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl16 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (String) objM21constructorimpl16);
                                                } else if (objM21constructorimpl16 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Number) objM21constructorimpl16);
                                                } else if (objM21constructorimpl16 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Boolean) objM21constructorimpl16);
                                                } else {
                                                    if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                                                    }
                                                    jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                    jsonElement8 = (JsonElement) objM21constructorimpl16;
                                                }
                                                jsonObjectBuilderH8.put(str9, jsonElement8);
                                            }
                                            thM24exceptionOrNullimpl18 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                                            if (thM24exceptionOrNullimpl18 != null) {
                                                s0.a aVar11117 = s0.a;
                                                aVar11117.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                                aVar11117.d(thM24exceptionOrNullimpl18);
                                                b0.i.k(iVar2, str9, thM24exceptionOrNullimpl18);
                                            }
                                            iVar11 = iVar10;
                                        }
                                        Set of6 = SetsKt.setOf(g.k.a());
                                        gVar2 = this.q;
                                        dVarF9 = b0.i.f(iVar11, "user_interface_style", of6);
                                        if (dVarF9 == null) {
                                            iVar11.j().add(dVarF9);
                                        } else {
                                            Result.Companion companion3110 = Result.INSTANCE;
                                            i6 = g.j(gVar2).getResources().getConfiguration().uiMode & 48;
                                            if (i6 == 16) {
                                                str11 = "nightmode_disabled";
                                            } else if (i6 != 32) {
                                                str11 = "nightmode_undefined";
                                            } else {
                                                str11 = "nightmode_enabled";
                                            }
                                            objM21constructorimpl18 = Result.m21constructorimpl(str11);
                                            objM21constructorimpl19 = objM21constructorimpl18;
                                            thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl19);
                                            if (thM24exceptionOrNullimpl17 != null) {
                                                throw thM24exceptionOrNullimpl17;
                                            }
                                            str10 = "user_interface_style";
                                            objM21constructorimpl20 = Result.m21constructorimpl(objM21constructorimpl19);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl20)) {
                                                if (objM21constructorimpl20 == null) {
                                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                    jsonElement9 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl20 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) objM21constructorimpl20);
                                                } else if (objM21constructorimpl20 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) objM21constructorimpl20);
                                                } else if (objM21constructorimpl20 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) objM21constructorimpl20);
                                                } else {
                                                    if (objM21constructorimpl20 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl20);
                                                    }
                                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                    jsonElement9 = (JsonElement) objM21constructorimpl20;
                                                }
                                                jsonObjectBuilderH9.put(str10, jsonElement9);
                                            }
                                            thM24exceptionOrNullimpl19 = Result.m24exceptionOrNullimpl(objM21constructorimpl20);
                                            if (thM24exceptionOrNullimpl19 != null) {
                                                s0.a aVar11118 = s0.a;
                                                aVar11118.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                                aVar11118.d(thM24exceptionOrNullimpl19);
                                                b0.i.k(iVar11, str10, thM24exceptionOrNullimpl19);
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    } catch (Throwable th39) {
                                        th = th39;
                                        Result.Companion companion121 = Result.INSTANCE;
                                        objM21constructorimpl5 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                    }
                                    break;
                                case 6:
                                    i9 = this.m;
                                    Throwable th40 = (Throwable) this.l;
                                    iVar2 = (b0.i) this.k;
                                    str4 = (String) this.j;
                                    iVar5 = (b0.i) this.o;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        objM21constructorimpl7 = Result.m21constructorimpl(obj);
                                        break;
                                    } catch (Throwable th41) {
                                        Result.Companion companion46 = Result.INSTANCE;
                                        objM21constructorimpl7 = Result.m21constructorimpl(ResultKt.createFailure(th41));
                                    }
                                    Throwable thM24exceptionOrNullimpl30 = Result.m24exceptionOrNullimpl(objM21constructorimpl7);
                                    if (thM24exceptionOrNullimpl30 != null) {
                                        s0.a aVar32 = s0.a;
                                        aVar32.h("Fallback for attribute " + str4 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                        aVar32.d(thM24exceptionOrNullimpl30);
                                        throw th40;
                                    }
                                    objM21constructorimpl6 = Result.m21constructorimpl(objM21constructorimpl7);
                                    if (Result.m28isSuccessimpl(objM21constructorimpl6)) {
                                        if (objM21constructorimpl6 == null) {
                                            jsonObjectBuilderH4 = b0.i.h(iVar2);
                                            jsonElement4 = JsonNull.INSTANCE;
                                        } else if (objM21constructorimpl6 instanceof String) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (String) objM21constructorimpl6);
                                        } else if (objM21constructorimpl6 instanceof Number) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Number) objM21constructorimpl6);
                                        } else if (objM21constructorimpl6 instanceof Boolean) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Boolean) objM21constructorimpl6);
                                        } else {
                                            if (objM21constructorimpl6 instanceof JsonElement) {
                                                throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl6);
                                            }
                                            jsonObjectBuilderH4 = b0.i.h(iVar2);
                                            jsonElement4 = (JsonElement) objM21constructorimpl6;
                                        }
                                        jsonObjectBuilderH4.put(str4, jsonElement4);
                                    }
                                    thM24exceptionOrNullimpl8 = Result.m24exceptionOrNullimpl(objM21constructorimpl6);
                                    if (thM24exceptionOrNullimpl8 != null) {
                                        s0.a aVar11119 = s0.a;
                                        aVar11119.h("Collection of attribute " + str4 + " failed.", new Object[0]);
                                        aVar11119.d(thM24exceptionOrNullimpl8);
                                        b0.i.k(iVar2, str4, thM24exceptionOrNullimpl8);
                                    }
                                    iVar2 = iVar5;
                                    displayInfo3 = this.p;
                                    str5 = "density";
                                    dVarF4 = b0.i.f(iVar2, "density", CollectionsKt.emptyList());
                                    if (dVarF4 == null) {
                                        iVar2.j().add(dVarF4);
                                    } else {
                                        Result.Companion companion1117 = Result.INSTANCE;
                                        objM21constructorimpl8 = Result.m21constructorimpl(Boxing.boxInt(displayInfo3.d().densityDpi));
                                        thM24exceptionOrNullimpl7 = Result.m24exceptionOrNullimpl(objM21constructorimpl8);
                                        if (thM24exceptionOrNullimpl7 == null) {
                                            throw thM24exceptionOrNullimpl7;
                                        }
                                        i3 = 1;
                                        iVar6 = iVar2;
                                        objM21constructorimpl9 = Result.m21constructorimpl(objM21constructorimpl8);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl9)) {
                                            if (objM21constructorimpl9 == null) {
                                                jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                jsonElement5 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl9 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (String) objM21constructorimpl9);
                                            } else if (objM21constructorimpl9 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Number) objM21constructorimpl9);
                                            } else if (objM21constructorimpl9 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Boolean) objM21constructorimpl9);
                                            } else {
                                                if (!(objM21constructorimpl9 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl9);
                                                }
                                                jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                jsonElement5 = (JsonElement) objM21constructorimpl9;
                                            }
                                            jsonObjectBuilderH5.put(str5, jsonElement5);
                                        }
                                        thM24exceptionOrNullimpl10 = Result.m24exceptionOrNullimpl(objM21constructorimpl9);
                                        if (thM24exceptionOrNullimpl10 != null) {
                                            s0.a aVar217 = s0.a;
                                            aVar217.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                                            aVar217.d(thM24exceptionOrNullimpl10);
                                            b0.i.k(iVar2, str5, thM24exceptionOrNullimpl10);
                                        }
                                        iVar2 = iVar6;
                                    }
                                    displayInfo4 = this.p;
                                    str6 = "density_dpi";
                                    dVarF5 = b0.i.f(iVar2, "density_dpi", CollectionsKt.emptyList());
                                    if (dVarF5 == null) {
                                        iVar2.j().add(dVarF5);
                                    } else {
                                        Result.Companion companion2115 = Result.INSTANCE;
                                        objM21constructorimpl10 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo4.d().density));
                                        thM24exceptionOrNullimpl9 = Result.m24exceptionOrNullimpl(objM21constructorimpl10);
                                        if (thM24exceptionOrNullimpl9 != null) {
                                            throw thM24exceptionOrNullimpl9;
                                        }
                                        i4 = 1;
                                        iVar7 = iVar2;
                                        objM21constructorimpl11 = Result.m21constructorimpl(objM21constructorimpl10);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl11)) {
                                            if (objM21constructorimpl11 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                jsonElement6 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl11 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (String) objM21constructorimpl11);
                                            } else if (objM21constructorimpl11 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Number) objM21constructorimpl11);
                                            } else if (objM21constructorimpl11 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Boolean) objM21constructorimpl11);
                                            } else {
                                                if (objM21constructorimpl11 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl11);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                jsonElement6 = (JsonElement) objM21constructorimpl11;
                                            }
                                            jsonObjectBuilderH6.put(str6, jsonElement6);
                                        }
                                        thM24exceptionOrNullimpl12 = Result.m24exceptionOrNullimpl(objM21constructorimpl11);
                                        if (thM24exceptionOrNullimpl12 != null) {
                                            s0.a aVar218 = s0.a;
                                            int iK1111112 = ((k() + n()) * k()) % l();
                                            m();
                                            aVar218.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                            aVar218.d(thM24exceptionOrNullimpl12);
                                            b0.i.k(iVar2, str6, thM24exceptionOrNullimpl12);
                                        }
                                        iVar2 = iVar7;
                                    }
                                    displayInfo5 = this.p;
                                    str7 = "scaled_density";
                                    dVarF6 = b0.i.f(iVar2, "scaled_density", CollectionsKt.emptyList());
                                    if (dVarF6 == null) {
                                        iVar2.j().add(dVarF6);
                                    } else {
                                        Result.Companion companion2116 = Result.INSTANCE;
                                        objM21constructorimpl13 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo5.d().scaledDensity));
                                        thM24exceptionOrNullimpl11 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                        if (thM24exceptionOrNullimpl11 == null) {
                                            throw thM24exceptionOrNullimpl11;
                                        }
                                        int iK1111113 = ((k() + n()) * k()) % l();
                                        m();
                                        int iK1111114 = ((k() + n()) * k()) % l();
                                        m();
                                        i9 = 1;
                                        iVar8 = iVar2;
                                        objM21constructorimpl12 = Result.m21constructorimpl(objM21constructorimpl13);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl12)) {
                                            if (objM21constructorimpl12 == null) {
                                                b0.i.h(iVar2).put(str7, JsonNull.INSTANCE);
                                            } else if (objM21constructorimpl12 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (String) objM21constructorimpl12);
                                            } else if (objM21constructorimpl12 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Number) objM21constructorimpl12);
                                            } else if (objM21constructorimpl12 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Boolean) objM21constructorimpl12);
                                            } else {
                                                if (objM21constructorimpl12 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl12);
                                                }
                                                b0.i.h(iVar2).put(str7, (JsonElement) objM21constructorimpl12);
                                                int iK1111115 = k();
                                                int iN211 = (iK1111115 * (n() + iK1111115)) % l();
                                            }
                                        }
                                        thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl12);
                                        if (thM24exceptionOrNullimpl14 != null) {
                                            s0.a aVar219 = s0.a;
                                            aVar219.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                            aVar219.d(thM24exceptionOrNullimpl14);
                                            b0.i.k(iVar2, str7, thM24exceptionOrNullimpl14);
                                        }
                                        iVar2 = iVar8;
                                    }
                                    displayInfo6 = this.p;
                                    str8 = "xdpi";
                                    dVarF7 = b0.i.f(iVar2, "xdpi", CollectionsKt.emptyList());
                                    if (dVarF7 != null) {
                                        iVar2.j().add(dVarF7);
                                    } else {
                                        Result.Companion companion2117 = Result.INSTANCE;
                                        objM21constructorimpl14 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo6.d().xdpi));
                                        int iK1111116 = k();
                                        int iN212 = (iK1111116 * (n() + iK1111116)) % l();
                                        thM24exceptionOrNullimpl13 = Result.m24exceptionOrNullimpl(objM21constructorimpl14);
                                        if (thM24exceptionOrNullimpl13 == null) {
                                            throw thM24exceptionOrNullimpl13;
                                        }
                                        i5 = 1;
                                        iVar9 = iVar2;
                                        objM21constructorimpl15 = Result.m21constructorimpl(objM21constructorimpl14);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                            if (objM21constructorimpl15 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                jsonElement7 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl15 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (String) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Number) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Boolean) objM21constructorimpl15);
                                            } else {
                                                if (!(objM21constructorimpl15 instanceof JsonElement)) {
                                                    IllegalArgumentException illegalArgumentException7 = new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                    int iK1111117 = k();
                                                    int iN11111 = (iK1111117 * (n() + iK1111117)) % l();
                                                    int iK21113 = k();
                                                    int iN11112 = (iK21113 * (n() + iK21113)) % l();
                                                    throw illegalArgumentException7;
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                jsonElement7 = (JsonElement) objM21constructorimpl15;
                                                int iK21114 = ((k() + n()) * k()) % l();
                                                m();
                                            }
                                            jsonObjectBuilderH7.put(str8, jsonElement7);
                                        }
                                        thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                        if (thM24exceptionOrNullimpl16 != null) {
                                            s0.a aVar111110 = s0.a;
                                            aVar111110.h("Collection of attribute " + str8 + " failed.", new Object[0]);
                                            aVar111110.d(thM24exceptionOrNullimpl16);
                                            b0.i.k(iVar2, str8, thM24exceptionOrNullimpl16);
                                        }
                                        iVar2 = iVar9;
                                    }
                                    displayInfo7 = this.p;
                                    str9 = "ydpi";
                                    dVarF8 = b0.i.f(iVar2, "ydpi", CollectionsKt.emptyList());
                                    if (dVarF8 == null) {
                                        iVar2.j().add(dVarF8);
                                        int iK21115 = ((k() + n()) * k()) % l();
                                        m();
                                        iVar11 = iVar2;
                                    } else {
                                        Result.Companion companion3111 = Result.INSTANCE;
                                        int iK21116 = k();
                                        int iN11113 = (iK21116 * (n() + iK21116)) % l();
                                        objM21constructorimpl17 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo7.d().ydpi));
                                        thM24exceptionOrNullimpl15 = Result.m24exceptionOrNullimpl(objM21constructorimpl17);
                                        if (thM24exceptionOrNullimpl15 != null) {
                                            throw thM24exceptionOrNullimpl15;
                                        }
                                        i9 = 1;
                                        iVar10 = iVar2;
                                        objM21constructorimpl16 = Result.m21constructorimpl(objM21constructorimpl17);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl16)) {
                                            if (objM21constructorimpl16 == null) {
                                                jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                jsonElement8 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (String) objM21constructorimpl16);
                                            } else if (objM21constructorimpl16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Number) objM21constructorimpl16);
                                            } else if (objM21constructorimpl16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Boolean) objM21constructorimpl16);
                                            } else {
                                                if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                                                }
                                                jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                jsonElement8 = (JsonElement) objM21constructorimpl16;
                                            }
                                            jsonObjectBuilderH8.put(str9, jsonElement8);
                                        }
                                        thM24exceptionOrNullimpl18 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                                        if (thM24exceptionOrNullimpl18 != null) {
                                            s0.a aVar111111 = s0.a;
                                            aVar111111.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar111111.d(thM24exceptionOrNullimpl18);
                                            b0.i.k(iVar2, str9, thM24exceptionOrNullimpl18);
                                        }
                                        iVar11 = iVar10;
                                    }
                                    Set of7 = SetsKt.setOf(g.k.a());
                                    gVar2 = this.q;
                                    dVarF9 = b0.i.f(iVar11, "user_interface_style", of7);
                                    if (dVarF9 == null) {
                                        iVar11.j().add(dVarF9);
                                    } else {
                                        Result.Companion companion3112 = Result.INSTANCE;
                                        i6 = g.j(gVar2).getResources().getConfiguration().uiMode & 48;
                                        if (i6 == 16) {
                                            str11 = "nightmode_disabled";
                                        } else if (i6 != 32) {
                                            str11 = "nightmode_undefined";
                                        } else {
                                            str11 = "nightmode_enabled";
                                        }
                                        objM21constructorimpl18 = Result.m21constructorimpl(str11);
                                        objM21constructorimpl19 = objM21constructorimpl18;
                                        thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl19);
                                        if (thM24exceptionOrNullimpl17 != null) {
                                            throw thM24exceptionOrNullimpl17;
                                        }
                                        str10 = "user_interface_style";
                                        objM21constructorimpl20 = Result.m21constructorimpl(objM21constructorimpl19);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl20)) {
                                            if (objM21constructorimpl20 == null) {
                                                jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                jsonElement9 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl20 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) objM21constructorimpl20);
                                            } else if (objM21constructorimpl20 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) objM21constructorimpl20);
                                            } else if (objM21constructorimpl20 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) objM21constructorimpl20);
                                            } else {
                                                if (objM21constructorimpl20 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl20);
                                                }
                                                jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                jsonElement9 = (JsonElement) objM21constructorimpl20;
                                            }
                                            jsonObjectBuilderH9.put(str10, jsonElement9);
                                        }
                                        thM24exceptionOrNullimpl19 = Result.m24exceptionOrNullimpl(objM21constructorimpl20);
                                        if (thM24exceptionOrNullimpl19 != null) {
                                            s0.a aVar111112 = s0.a;
                                            aVar111112.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar111112.d(thM24exceptionOrNullimpl19);
                                            b0.i.k(iVar11, str10, thM24exceptionOrNullimpl19);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                case 7:
                                    i3 = this.m;
                                    Throwable th42 = (Throwable) this.l;
                                    iVar2 = (b0.i) this.k;
                                    int iK37 = ((k() + n()) * k()) % l();
                                    m();
                                    str5 = (String) this.j;
                                    iVar6 = (b0.i) this.o;
                                    try {
                                        try {
                                            ResultKt.throwOnFailure(obj);
                                            objM21constructorimpl8 = Result.m21constructorimpl(obj);
                                            break;
                                        } catch (Throwable th43) {
                                            Result.Companion companion47 = Result.INSTANCE;
                                            objM21constructorimpl8 = Result.m21constructorimpl(ResultKt.createFailure(th43));
                                        }
                                        Throwable thM24exceptionOrNullimpl31 = Result.m24exceptionOrNullimpl(objM21constructorimpl8);
                                        if (thM24exceptionOrNullimpl31 != null) {
                                            s0.a aVar33 = s0.a;
                                            aVar33.h("Fallback for attribute " + str5 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                            aVar33.d(thM24exceptionOrNullimpl31);
                                            throw th42;
                                        }
                                        objM21constructorimpl9 = Result.m21constructorimpl(objM21constructorimpl8);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl9)) {
                                            if (objM21constructorimpl9 == null) {
                                                jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                jsonElement5 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl9 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (String) objM21constructorimpl9);
                                            } else if (objM21constructorimpl9 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Number) objM21constructorimpl9);
                                            } else if (objM21constructorimpl9 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Boolean) objM21constructorimpl9);
                                            } else {
                                                if (!(objM21constructorimpl9 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl9);
                                                }
                                                jsonObjectBuilderH5 = b0.i.h(iVar2);
                                                jsonElement5 = (JsonElement) objM21constructorimpl9;
                                            }
                                            jsonObjectBuilderH5.put(str5, jsonElement5);
                                        }
                                        thM24exceptionOrNullimpl10 = Result.m24exceptionOrNullimpl(objM21constructorimpl9);
                                        if (thM24exceptionOrNullimpl10 != null) {
                                            s0.a aVar2110 = s0.a;
                                            aVar2110.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                                            aVar2110.d(thM24exceptionOrNullimpl10);
                                            b0.i.k(iVar2, str5, thM24exceptionOrNullimpl10);
                                        }
                                        iVar2 = iVar6;
                                        displayInfo4 = this.p;
                                        str6 = "density_dpi";
                                        dVarF5 = b0.i.f(iVar2, "density_dpi", CollectionsKt.emptyList());
                                        if (dVarF5 == null) {
                                            iVar2.j().add(dVarF5);
                                        } else {
                                            Result.Companion companion2118 = Result.INSTANCE;
                                            objM21constructorimpl10 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo4.d().density));
                                            thM24exceptionOrNullimpl9 = Result.m24exceptionOrNullimpl(objM21constructorimpl10);
                                            if (thM24exceptionOrNullimpl9 != null) {
                                                throw thM24exceptionOrNullimpl9;
                                            }
                                            i4 = 1;
                                            iVar7 = iVar2;
                                            objM21constructorimpl11 = Result.m21constructorimpl(objM21constructorimpl10);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl11)) {
                                                if (objM21constructorimpl11 == null) {
                                                    jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                    jsonElement6 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl11 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (String) objM21constructorimpl11);
                                                } else if (objM21constructorimpl11 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Number) objM21constructorimpl11);
                                                } else if (objM21constructorimpl11 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Boolean) objM21constructorimpl11);
                                                } else {
                                                    if (objM21constructorimpl11 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl11);
                                                    }
                                                    jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                    jsonElement6 = (JsonElement) objM21constructorimpl11;
                                                }
                                                jsonObjectBuilderH6.put(str6, jsonElement6);
                                            }
                                            thM24exceptionOrNullimpl12 = Result.m24exceptionOrNullimpl(objM21constructorimpl11);
                                            if (thM24exceptionOrNullimpl12 != null) {
                                                s0.a aVar2111 = s0.a;
                                                int iK1111118 = ((k() + n()) * k()) % l();
                                                m();
                                                aVar2111.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                                aVar2111.d(thM24exceptionOrNullimpl12);
                                                b0.i.k(iVar2, str6, thM24exceptionOrNullimpl12);
                                            }
                                            iVar2 = iVar7;
                                        }
                                        displayInfo5 = this.p;
                                        str7 = "scaled_density";
                                        dVarF6 = b0.i.f(iVar2, "scaled_density", CollectionsKt.emptyList());
                                        if (dVarF6 == null) {
                                            iVar2.j().add(dVarF6);
                                        } else {
                                            Result.Companion companion2119 = Result.INSTANCE;
                                            objM21constructorimpl13 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo5.d().scaledDensity));
                                            thM24exceptionOrNullimpl11 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                            if (thM24exceptionOrNullimpl11 == null) {
                                                throw thM24exceptionOrNullimpl11;
                                            }
                                            int iK1111119 = ((k() + n()) * k()) % l();
                                            m();
                                            int iK11111110 = ((k() + n()) * k()) % l();
                                            m();
                                            i9 = 1;
                                            iVar8 = iVar2;
                                            objM21constructorimpl12 = Result.m21constructorimpl(objM21constructorimpl13);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl12)) {
                                                if (objM21constructorimpl12 == null) {
                                                    b0.i.h(iVar2).put(str7, JsonNull.INSTANCE);
                                                } else if (objM21constructorimpl12 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (String) objM21constructorimpl12);
                                                } else if (objM21constructorimpl12 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Number) objM21constructorimpl12);
                                                } else if (objM21constructorimpl12 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Boolean) objM21constructorimpl12);
                                                } else {
                                                    if (objM21constructorimpl12 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl12);
                                                    }
                                                    b0.i.h(iVar2).put(str7, (JsonElement) objM21constructorimpl12);
                                                    int iK11111111 = k();
                                                    int iN213 = (iK11111111 * (n() + iK11111111)) % l();
                                                }
                                            }
                                            thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl12);
                                            if (thM24exceptionOrNullimpl14 != null) {
                                                s0.a aVar2112 = s0.a;
                                                aVar2112.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                                aVar2112.d(thM24exceptionOrNullimpl14);
                                                b0.i.k(iVar2, str7, thM24exceptionOrNullimpl14);
                                            }
                                            iVar2 = iVar8;
                                        }
                                        displayInfo6 = this.p;
                                        str8 = "xdpi";
                                        dVarF7 = b0.i.f(iVar2, "xdpi", CollectionsKt.emptyList());
                                        if (dVarF7 != null) {
                                            iVar2.j().add(dVarF7);
                                        } else {
                                            Result.Companion companion21110 = Result.INSTANCE;
                                            objM21constructorimpl14 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo6.d().xdpi));
                                            int iK11111112 = k();
                                            int iN214 = (iK11111112 * (n() + iK11111112)) % l();
                                            thM24exceptionOrNullimpl13 = Result.m24exceptionOrNullimpl(objM21constructorimpl14);
                                            if (thM24exceptionOrNullimpl13 == null) {
                                                throw thM24exceptionOrNullimpl13;
                                            }
                                            i5 = 1;
                                            iVar9 = iVar2;
                                            objM21constructorimpl15 = Result.m21constructorimpl(objM21constructorimpl14);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                                if (objM21constructorimpl15 == null) {
                                                    jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                    jsonElement7 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl15 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (String) objM21constructorimpl15);
                                                } else if (objM21constructorimpl15 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Number) objM21constructorimpl15);
                                                } else if (objM21constructorimpl15 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Boolean) objM21constructorimpl15);
                                                } else {
                                                    if (!(objM21constructorimpl15 instanceof JsonElement)) {
                                                        IllegalArgumentException illegalArgumentException8 = new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                        int iK11111113 = k();
                                                        int iN11114 = (iK11111113 * (n() + iK11111113)) % l();
                                                        int iK21117 = k();
                                                        int iN11115 = (iK21117 * (n() + iK21117)) % l();
                                                        throw illegalArgumentException8;
                                                    }
                                                    jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                    jsonElement7 = (JsonElement) objM21constructorimpl15;
                                                    int iK21118 = ((k() + n()) * k()) % l();
                                                    m();
                                                }
                                                jsonObjectBuilderH7.put(str8, jsonElement7);
                                            }
                                            thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                            if (thM24exceptionOrNullimpl16 != null) {
                                                s0.a aVar111113 = s0.a;
                                                aVar111113.h("Collection of attribute " + str8 + " failed.", new Object[0]);
                                                aVar111113.d(thM24exceptionOrNullimpl16);
                                                b0.i.k(iVar2, str8, thM24exceptionOrNullimpl16);
                                            }
                                            iVar2 = iVar9;
                                        }
                                        displayInfo7 = this.p;
                                        str9 = "ydpi";
                                        dVarF8 = b0.i.f(iVar2, "ydpi", CollectionsKt.emptyList());
                                        if (dVarF8 == null) {
                                            iVar2.j().add(dVarF8);
                                            int iK21119 = ((k() + n()) * k()) % l();
                                            m();
                                            iVar11 = iVar2;
                                        } else {
                                            Result.Companion companion3113 = Result.INSTANCE;
                                            int iK211110 = k();
                                            int iN11116 = (iK211110 * (n() + iK211110)) % l();
                                            objM21constructorimpl17 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo7.d().ydpi));
                                            thM24exceptionOrNullimpl15 = Result.m24exceptionOrNullimpl(objM21constructorimpl17);
                                            if (thM24exceptionOrNullimpl15 != null) {
                                                throw thM24exceptionOrNullimpl15;
                                            }
                                            i9 = 1;
                                            iVar10 = iVar2;
                                            objM21constructorimpl16 = Result.m21constructorimpl(objM21constructorimpl17);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl16)) {
                                                if (objM21constructorimpl16 == null) {
                                                    jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                    jsonElement8 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl16 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (String) objM21constructorimpl16);
                                                } else if (objM21constructorimpl16 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Number) objM21constructorimpl16);
                                                } else if (objM21constructorimpl16 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Boolean) objM21constructorimpl16);
                                                } else {
                                                    if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                                                    }
                                                    jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                    jsonElement8 = (JsonElement) objM21constructorimpl16;
                                                }
                                                jsonObjectBuilderH8.put(str9, jsonElement8);
                                            }
                                            thM24exceptionOrNullimpl18 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                                            if (thM24exceptionOrNullimpl18 != null) {
                                                s0.a aVar111114 = s0.a;
                                                aVar111114.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                                aVar111114.d(thM24exceptionOrNullimpl18);
                                                b0.i.k(iVar2, str9, thM24exceptionOrNullimpl18);
                                            }
                                            iVar11 = iVar10;
                                        }
                                        Set of8 = SetsKt.setOf(g.k.a());
                                        gVar2 = this.q;
                                        dVarF9 = b0.i.f(iVar11, "user_interface_style", of8);
                                        if (dVarF9 == null) {
                                            iVar11.j().add(dVarF9);
                                        } else {
                                            Result.Companion companion3114 = Result.INSTANCE;
                                            i6 = g.j(gVar2).getResources().getConfiguration().uiMode & 48;
                                            if (i6 == 16) {
                                                str11 = "nightmode_disabled";
                                            } else if (i6 != 32) {
                                                str11 = "nightmode_undefined";
                                            } else {
                                                str11 = "nightmode_enabled";
                                            }
                                            objM21constructorimpl18 = Result.m21constructorimpl(str11);
                                            objM21constructorimpl19 = objM21constructorimpl18;
                                            thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl19);
                                            if (thM24exceptionOrNullimpl17 != null) {
                                                throw thM24exceptionOrNullimpl17;
                                            }
                                            str10 = "user_interface_style";
                                            objM21constructorimpl20 = Result.m21constructorimpl(objM21constructorimpl19);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl20)) {
                                                if (objM21constructorimpl20 == null) {
                                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                    jsonElement9 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl20 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) objM21constructorimpl20);
                                                } else if (objM21constructorimpl20 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) objM21constructorimpl20);
                                                } else if (objM21constructorimpl20 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) objM21constructorimpl20);
                                                } else {
                                                    if (objM21constructorimpl20 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl20);
                                                    }
                                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                    jsonElement9 = (JsonElement) objM21constructorimpl20;
                                                }
                                                jsonObjectBuilderH9.put(str10, jsonElement9);
                                            }
                                            thM24exceptionOrNullimpl19 = Result.m24exceptionOrNullimpl(objM21constructorimpl20);
                                            if (thM24exceptionOrNullimpl19 != null) {
                                                s0.a aVar111115 = s0.a;
                                                aVar111115.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                                aVar111115.d(thM24exceptionOrNullimpl19);
                                                b0.i.k(iVar11, str10, thM24exceptionOrNullimpl19);
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    } catch (Throwable th44) {
                                        th = th44;
                                        Result.Companion companion220 = Result.INSTANCE;
                                        objM21constructorimpl9 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                    }
                                    break;
                                case 8:
                                    i4 = this.m;
                                    Throwable th45 = (Throwable) this.l;
                                    iVar2 = (b0.i) this.k;
                                    str6 = (String) this.j;
                                    iVar7 = (b0.i) this.o;
                                    try {
                                        try {
                                            ResultKt.throwOnFailure(obj);
                                            objM21constructorimpl10 = Result.m21constructorimpl(obj);
                                            break;
                                        } catch (Throwable th46) {
                                            Result.Companion companion48 = Result.INSTANCE;
                                            objM21constructorimpl10 = Result.m21constructorimpl(ResultKt.createFailure(th46));
                                        }
                                        Throwable thM24exceptionOrNullimpl32 = Result.m24exceptionOrNullimpl(objM21constructorimpl10);
                                        if (thM24exceptionOrNullimpl32 != null) {
                                            s0.a aVar34 = s0.a;
                                            aVar34.h("Fallback for attribute " + str6 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                            aVar34.d(thM24exceptionOrNullimpl32);
                                            throw th45;
                                        }
                                        objM21constructorimpl11 = Result.m21constructorimpl(objM21constructorimpl10);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl11)) {
                                            if (objM21constructorimpl11 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                jsonElement6 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl11 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (String) objM21constructorimpl11);
                                            } else if (objM21constructorimpl11 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Number) objM21constructorimpl11);
                                            } else if (objM21constructorimpl11 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Boolean) objM21constructorimpl11);
                                            } else {
                                                if (objM21constructorimpl11 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl11);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar2);
                                                jsonElement6 = (JsonElement) objM21constructorimpl11;
                                            }
                                            jsonObjectBuilderH6.put(str6, jsonElement6);
                                        }
                                        thM24exceptionOrNullimpl12 = Result.m24exceptionOrNullimpl(objM21constructorimpl11);
                                        if (thM24exceptionOrNullimpl12 != null) {
                                            s0.a aVar2113 = s0.a;
                                            int iK11111114 = ((k() + n()) * k()) % l();
                                            m();
                                            aVar2113.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                            aVar2113.d(thM24exceptionOrNullimpl12);
                                            b0.i.k(iVar2, str6, thM24exceptionOrNullimpl12);
                                        }
                                        iVar2 = iVar7;
                                        displayInfo5 = this.p;
                                        str7 = "scaled_density";
                                        dVarF6 = b0.i.f(iVar2, "scaled_density", CollectionsKt.emptyList());
                                        if (dVarF6 == null) {
                                            iVar2.j().add(dVarF6);
                                        } else {
                                            Result.Companion companion21111 = Result.INSTANCE;
                                            objM21constructorimpl13 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo5.d().scaledDensity));
                                            thM24exceptionOrNullimpl11 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                            if (thM24exceptionOrNullimpl11 == null) {
                                                throw thM24exceptionOrNullimpl11;
                                            }
                                            int iK11111115 = ((k() + n()) * k()) % l();
                                            m();
                                            int iK11111116 = ((k() + n()) * k()) % l();
                                            m();
                                            i9 = 1;
                                            iVar8 = iVar2;
                                            objM21constructorimpl12 = Result.m21constructorimpl(objM21constructorimpl13);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl12)) {
                                                if (objM21constructorimpl12 == null) {
                                                    b0.i.h(iVar2).put(str7, JsonNull.INSTANCE);
                                                } else if (objM21constructorimpl12 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (String) objM21constructorimpl12);
                                                } else if (objM21constructorimpl12 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Number) objM21constructorimpl12);
                                                } else if (objM21constructorimpl12 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Boolean) objM21constructorimpl12);
                                                } else {
                                                    if (objM21constructorimpl12 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl12);
                                                    }
                                                    b0.i.h(iVar2).put(str7, (JsonElement) objM21constructorimpl12);
                                                    int iK11111117 = k();
                                                    int iN215 = (iK11111117 * (n() + iK11111117)) % l();
                                                }
                                            }
                                            thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl12);
                                            if (thM24exceptionOrNullimpl14 != null) {
                                                s0.a aVar2114 = s0.a;
                                                aVar2114.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                                aVar2114.d(thM24exceptionOrNullimpl14);
                                                b0.i.k(iVar2, str7, thM24exceptionOrNullimpl14);
                                            }
                                            iVar2 = iVar8;
                                        }
                                        displayInfo6 = this.p;
                                        str8 = "xdpi";
                                        dVarF7 = b0.i.f(iVar2, "xdpi", CollectionsKt.emptyList());
                                        if (dVarF7 != null) {
                                            iVar2.j().add(dVarF7);
                                        } else {
                                            Result.Companion companion21112 = Result.INSTANCE;
                                            objM21constructorimpl14 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo6.d().xdpi));
                                            int iK11111118 = k();
                                            int iN216 = (iK11111118 * (n() + iK11111118)) % l();
                                            thM24exceptionOrNullimpl13 = Result.m24exceptionOrNullimpl(objM21constructorimpl14);
                                            if (thM24exceptionOrNullimpl13 == null) {
                                                throw thM24exceptionOrNullimpl13;
                                            }
                                            i5 = 1;
                                            iVar9 = iVar2;
                                            objM21constructorimpl15 = Result.m21constructorimpl(objM21constructorimpl14);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                                if (objM21constructorimpl15 == null) {
                                                    jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                    jsonElement7 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl15 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (String) objM21constructorimpl15);
                                                } else if (objM21constructorimpl15 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Number) objM21constructorimpl15);
                                                } else if (objM21constructorimpl15 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Boolean) objM21constructorimpl15);
                                                } else {
                                                    if (!(objM21constructorimpl15 instanceof JsonElement)) {
                                                        IllegalArgumentException illegalArgumentException9 = new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                        int iK11111119 = k();
                                                        int iN11117 = (iK11111119 * (n() + iK11111119)) % l();
                                                        int iK211111 = k();
                                                        int iN11118 = (iK211111 * (n() + iK211111)) % l();
                                                        throw illegalArgumentException9;
                                                    }
                                                    jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                    jsonElement7 = (JsonElement) objM21constructorimpl15;
                                                    int iK211112 = ((k() + n()) * k()) % l();
                                                    m();
                                                }
                                                jsonObjectBuilderH7.put(str8, jsonElement7);
                                            }
                                            thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                            if (thM24exceptionOrNullimpl16 != null) {
                                                s0.a aVar111116 = s0.a;
                                                aVar111116.h("Collection of attribute " + str8 + " failed.", new Object[0]);
                                                aVar111116.d(thM24exceptionOrNullimpl16);
                                                b0.i.k(iVar2, str8, thM24exceptionOrNullimpl16);
                                            }
                                            iVar2 = iVar9;
                                        }
                                        displayInfo7 = this.p;
                                        str9 = "ydpi";
                                        dVarF8 = b0.i.f(iVar2, "ydpi", CollectionsKt.emptyList());
                                        if (dVarF8 == null) {
                                            iVar2.j().add(dVarF8);
                                            int iK211113 = ((k() + n()) * k()) % l();
                                            m();
                                            iVar11 = iVar2;
                                        } else {
                                            Result.Companion companion3115 = Result.INSTANCE;
                                            int iK211114 = k();
                                            int iN11119 = (iK211114 * (n() + iK211114)) % l();
                                            objM21constructorimpl17 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo7.d().ydpi));
                                            thM24exceptionOrNullimpl15 = Result.m24exceptionOrNullimpl(objM21constructorimpl17);
                                            if (thM24exceptionOrNullimpl15 != null) {
                                                throw thM24exceptionOrNullimpl15;
                                            }
                                            i9 = 1;
                                            iVar10 = iVar2;
                                            objM21constructorimpl16 = Result.m21constructorimpl(objM21constructorimpl17);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl16)) {
                                                if (objM21constructorimpl16 == null) {
                                                    jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                    jsonElement8 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl16 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (String) objM21constructorimpl16);
                                                } else if (objM21constructorimpl16 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Number) objM21constructorimpl16);
                                                } else if (objM21constructorimpl16 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Boolean) objM21constructorimpl16);
                                                } else {
                                                    if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                                                    }
                                                    jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                    jsonElement8 = (JsonElement) objM21constructorimpl16;
                                                }
                                                jsonObjectBuilderH8.put(str9, jsonElement8);
                                            }
                                            thM24exceptionOrNullimpl18 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                                            if (thM24exceptionOrNullimpl18 != null) {
                                                s0.a aVar111117 = s0.a;
                                                aVar111117.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                                aVar111117.d(thM24exceptionOrNullimpl18);
                                                b0.i.k(iVar2, str9, thM24exceptionOrNullimpl18);
                                            }
                                            iVar11 = iVar10;
                                        }
                                        Set of9 = SetsKt.setOf(g.k.a());
                                        gVar2 = this.q;
                                        dVarF9 = b0.i.f(iVar11, "user_interface_style", of9);
                                        if (dVarF9 == null) {
                                            iVar11.j().add(dVarF9);
                                        } else {
                                            Result.Companion companion3116 = Result.INSTANCE;
                                            i6 = g.j(gVar2).getResources().getConfiguration().uiMode & 48;
                                            if (i6 == 16) {
                                                str11 = "nightmode_disabled";
                                            } else if (i6 != 32) {
                                                str11 = "nightmode_undefined";
                                            } else {
                                                str11 = "nightmode_enabled";
                                            }
                                            objM21constructorimpl18 = Result.m21constructorimpl(str11);
                                            objM21constructorimpl19 = objM21constructorimpl18;
                                            thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl19);
                                            if (thM24exceptionOrNullimpl17 != null) {
                                                throw thM24exceptionOrNullimpl17;
                                            }
                                            str10 = "user_interface_style";
                                            objM21constructorimpl20 = Result.m21constructorimpl(objM21constructorimpl19);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl20)) {
                                                if (objM21constructorimpl20 == null) {
                                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                    jsonElement9 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl20 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) objM21constructorimpl20);
                                                } else if (objM21constructorimpl20 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) objM21constructorimpl20);
                                                } else if (objM21constructorimpl20 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) objM21constructorimpl20);
                                                } else {
                                                    if (objM21constructorimpl20 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl20);
                                                    }
                                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                    jsonElement9 = (JsonElement) objM21constructorimpl20;
                                                }
                                                jsonObjectBuilderH9.put(str10, jsonElement9);
                                            }
                                            thM24exceptionOrNullimpl19 = Result.m24exceptionOrNullimpl(objM21constructorimpl20);
                                            if (thM24exceptionOrNullimpl19 != null) {
                                                s0.a aVar111118 = s0.a;
                                                aVar111118.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                                aVar111118.d(thM24exceptionOrNullimpl19);
                                                b0.i.k(iVar11, str10, thM24exceptionOrNullimpl19);
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    } catch (Throwable th47) {
                                        th = th47;
                                        Result.Companion companion221 = Result.INSTANCE;
                                        objM21constructorimpl11 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                    }
                                    break;
                                case 9:
                                    i9 = this.m;
                                    Throwable th48 = (Throwable) this.l;
                                    iVar2 = (b0.i) this.k;
                                    str7 = (String) this.j;
                                    iVar8 = (b0.i) this.o;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        objM21constructorimpl13 = Result.m21constructorimpl(obj);
                                        break;
                                    } catch (Throwable th49) {
                                        Result.Companion companion49 = Result.INSTANCE;
                                        objM21constructorimpl13 = Result.m21constructorimpl(ResultKt.createFailure(th49));
                                    }
                                    Throwable thM24exceptionOrNullimpl33 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                    if (thM24exceptionOrNullimpl33 != null) {
                                        s0.a aVar35 = s0.a;
                                        aVar35.h("Fallback for attribute " + str7 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                        aVar35.d(thM24exceptionOrNullimpl33);
                                        throw th48;
                                    }
                                    objM21constructorimpl12 = Result.m21constructorimpl(objM21constructorimpl13);
                                    if (Result.m28isSuccessimpl(objM21constructorimpl12)) {
                                        if (objM21constructorimpl12 == null) {
                                            b0.i.h(iVar2).put(str7, JsonNull.INSTANCE);
                                        } else if (objM21constructorimpl12 instanceof String) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (String) objM21constructorimpl12);
                                        } else if (objM21constructorimpl12 instanceof Number) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Number) objM21constructorimpl12);
                                        } else if (objM21constructorimpl12 instanceof Boolean) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Boolean) objM21constructorimpl12);
                                        } else {
                                            if (objM21constructorimpl12 instanceof JsonElement) {
                                                throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl12);
                                            }
                                            b0.i.h(iVar2).put(str7, (JsonElement) objM21constructorimpl12);
                                            int iK111111110 = k();
                                            int iN217 = (iK111111110 * (n() + iK111111110)) % l();
                                        }
                                    }
                                    thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl12);
                                    if (thM24exceptionOrNullimpl14 != null) {
                                        s0.a aVar2115 = s0.a;
                                        aVar2115.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                        aVar2115.d(thM24exceptionOrNullimpl14);
                                        b0.i.k(iVar2, str7, thM24exceptionOrNullimpl14);
                                    }
                                    iVar2 = iVar8;
                                    displayInfo6 = this.p;
                                    str8 = "xdpi";
                                    dVarF7 = b0.i.f(iVar2, "xdpi", CollectionsKt.emptyList());
                                    if (dVarF7 != null) {
                                        iVar2.j().add(dVarF7);
                                    } else {
                                        Result.Companion companion21113 = Result.INSTANCE;
                                        objM21constructorimpl14 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo6.d().xdpi));
                                        int iK111111111 = k();
                                        int iN218 = (iK111111111 * (n() + iK111111111)) % l();
                                        thM24exceptionOrNullimpl13 = Result.m24exceptionOrNullimpl(objM21constructorimpl14);
                                        if (thM24exceptionOrNullimpl13 == null) {
                                            throw thM24exceptionOrNullimpl13;
                                        }
                                        i5 = 1;
                                        iVar9 = iVar2;
                                        objM21constructorimpl15 = Result.m21constructorimpl(objM21constructorimpl14);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                            if (objM21constructorimpl15 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                jsonElement7 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl15 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (String) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Number) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Boolean) objM21constructorimpl15);
                                            } else {
                                                if (!(objM21constructorimpl15 instanceof JsonElement)) {
                                                    IllegalArgumentException illegalArgumentException10 = new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                    int iK111111112 = k();
                                                    int iN111110 = (iK111111112 * (n() + iK111111112)) % l();
                                                    int iK211115 = k();
                                                    int iN111111 = (iK211115 * (n() + iK211115)) % l();
                                                    throw illegalArgumentException10;
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                jsonElement7 = (JsonElement) objM21constructorimpl15;
                                                int iK211116 = ((k() + n()) * k()) % l();
                                                m();
                                            }
                                            jsonObjectBuilderH7.put(str8, jsonElement7);
                                        }
                                        thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                        if (thM24exceptionOrNullimpl16 != null) {
                                            s0.a aVar111119 = s0.a;
                                            aVar111119.h("Collection of attribute " + str8 + " failed.", new Object[0]);
                                            aVar111119.d(thM24exceptionOrNullimpl16);
                                            b0.i.k(iVar2, str8, thM24exceptionOrNullimpl16);
                                        }
                                        iVar2 = iVar9;
                                    }
                                    displayInfo7 = this.p;
                                    str9 = "ydpi";
                                    dVarF8 = b0.i.f(iVar2, "ydpi", CollectionsKt.emptyList());
                                    if (dVarF8 == null) {
                                        iVar2.j().add(dVarF8);
                                        int iK211117 = ((k() + n()) * k()) % l();
                                        m();
                                        iVar11 = iVar2;
                                    } else {
                                        Result.Companion companion3117 = Result.INSTANCE;
                                        int iK211118 = k();
                                        int iN111112 = (iK211118 * (n() + iK211118)) % l();
                                        objM21constructorimpl17 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo7.d().ydpi));
                                        thM24exceptionOrNullimpl15 = Result.m24exceptionOrNullimpl(objM21constructorimpl17);
                                        if (thM24exceptionOrNullimpl15 != null) {
                                            throw thM24exceptionOrNullimpl15;
                                        }
                                        i9 = 1;
                                        iVar10 = iVar2;
                                        objM21constructorimpl16 = Result.m21constructorimpl(objM21constructorimpl17);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl16)) {
                                            if (objM21constructorimpl16 == null) {
                                                jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                jsonElement8 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (String) objM21constructorimpl16);
                                            } else if (objM21constructorimpl16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Number) objM21constructorimpl16);
                                            } else if (objM21constructorimpl16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Boolean) objM21constructorimpl16);
                                            } else {
                                                if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                                                }
                                                jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                jsonElement8 = (JsonElement) objM21constructorimpl16;
                                            }
                                            jsonObjectBuilderH8.put(str9, jsonElement8);
                                        }
                                        thM24exceptionOrNullimpl18 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                                        if (thM24exceptionOrNullimpl18 != null) {
                                            s0.a aVar1111110 = s0.a;
                                            aVar1111110.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar1111110.d(thM24exceptionOrNullimpl18);
                                            b0.i.k(iVar2, str9, thM24exceptionOrNullimpl18);
                                        }
                                        iVar11 = iVar10;
                                    }
                                    Set of10 = SetsKt.setOf(g.k.a());
                                    gVar2 = this.q;
                                    dVarF9 = b0.i.f(iVar11, "user_interface_style", of10);
                                    if (dVarF9 == null) {
                                        iVar11.j().add(dVarF9);
                                    } else {
                                        Result.Companion companion3118 = Result.INSTANCE;
                                        i6 = g.j(gVar2).getResources().getConfiguration().uiMode & 48;
                                        if (i6 == 16) {
                                            str11 = "nightmode_disabled";
                                        } else if (i6 != 32) {
                                            str11 = "nightmode_undefined";
                                        } else {
                                            str11 = "nightmode_enabled";
                                        }
                                        objM21constructorimpl18 = Result.m21constructorimpl(str11);
                                        objM21constructorimpl19 = objM21constructorimpl18;
                                        thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl19);
                                        if (thM24exceptionOrNullimpl17 != null) {
                                            throw thM24exceptionOrNullimpl17;
                                        }
                                        str10 = "user_interface_style";
                                        objM21constructorimpl20 = Result.m21constructorimpl(objM21constructorimpl19);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl20)) {
                                            if (objM21constructorimpl20 == null) {
                                                jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                jsonElement9 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl20 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) objM21constructorimpl20);
                                            } else if (objM21constructorimpl20 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) objM21constructorimpl20);
                                            } else if (objM21constructorimpl20 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) objM21constructorimpl20);
                                            } else {
                                                if (objM21constructorimpl20 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl20);
                                                }
                                                jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                jsonElement9 = (JsonElement) objM21constructorimpl20;
                                            }
                                            jsonObjectBuilderH9.put(str10, jsonElement9);
                                        }
                                        thM24exceptionOrNullimpl19 = Result.m24exceptionOrNullimpl(objM21constructorimpl20);
                                        if (thM24exceptionOrNullimpl19 != null) {
                                            s0.a aVar1111111 = s0.a;
                                            aVar1111111.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar1111111.d(thM24exceptionOrNullimpl19);
                                            b0.i.k(iVar11, str10, thM24exceptionOrNullimpl19);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                case 10:
                                    i5 = this.m;
                                    Throwable th50 = (Throwable) this.l;
                                    iVar2 = (b0.i) this.k;
                                    str8 = (String) this.j;
                                    iVar9 = (b0.i) this.o;
                                    try {
                                        try {
                                            ResultKt.throwOnFailure(obj);
                                            objM21constructorimpl14 = Result.m21constructorimpl(obj);
                                            break;
                                        } catch (Throwable th51) {
                                            Result.Companion companion50 = Result.INSTANCE;
                                            objM21constructorimpl14 = Result.m21constructorimpl(ResultKt.createFailure(th51));
                                        }
                                        Throwable thM24exceptionOrNullimpl34 = Result.m24exceptionOrNullimpl(objM21constructorimpl14);
                                        if (thM24exceptionOrNullimpl34 != null) {
                                            s0.a aVar36 = s0.a;
                                            aVar36.h("Fallback for attribute " + str8 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                            aVar36.d(thM24exceptionOrNullimpl34);
                                            throw th50;
                                        }
                                        objM21constructorimpl15 = Result.m21constructorimpl(objM21constructorimpl14);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                            if (objM21constructorimpl15 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                jsonElement7 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl15 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (String) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Number) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Boolean) objM21constructorimpl15);
                                            } else {
                                                if (!(objM21constructorimpl15 instanceof JsonElement)) {
                                                    IllegalArgumentException illegalArgumentException11 = new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                    int iK111111113 = k();
                                                    int iN111113 = (iK111111113 * (n() + iK111111113)) % l();
                                                    int iK211119 = k();
                                                    int iN111114 = (iK211119 * (n() + iK211119)) % l();
                                                    throw illegalArgumentException11;
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar2);
                                                jsonElement7 = (JsonElement) objM21constructorimpl15;
                                                int iK2111110 = ((k() + n()) * k()) % l();
                                                m();
                                            }
                                            jsonObjectBuilderH7.put(str8, jsonElement7);
                                        }
                                        thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                        if (thM24exceptionOrNullimpl16 != null) {
                                            s0.a aVar1111112 = s0.a;
                                            aVar1111112.h("Collection of attribute " + str8 + " failed.", new Object[0]);
                                            aVar1111112.d(thM24exceptionOrNullimpl16);
                                            b0.i.k(iVar2, str8, thM24exceptionOrNullimpl16);
                                        }
                                        iVar2 = iVar9;
                                        displayInfo7 = this.p;
                                        str9 = "ydpi";
                                        dVarF8 = b0.i.f(iVar2, "ydpi", CollectionsKt.emptyList());
                                        if (dVarF8 == null) {
                                            iVar2.j().add(dVarF8);
                                            int iK2111111 = ((k() + n()) * k()) % l();
                                            m();
                                            iVar11 = iVar2;
                                        } else {
                                            Result.Companion companion3119 = Result.INSTANCE;
                                            int iK2111112 = k();
                                            int iN111115 = (iK2111112 * (n() + iK2111112)) % l();
                                            objM21constructorimpl17 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo7.d().ydpi));
                                            thM24exceptionOrNullimpl15 = Result.m24exceptionOrNullimpl(objM21constructorimpl17);
                                            if (thM24exceptionOrNullimpl15 != null) {
                                                throw thM24exceptionOrNullimpl15;
                                            }
                                            i9 = 1;
                                            iVar10 = iVar2;
                                            objM21constructorimpl16 = Result.m21constructorimpl(objM21constructorimpl17);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl16)) {
                                                if (objM21constructorimpl16 == null) {
                                                    jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                    jsonElement8 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl16 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (String) objM21constructorimpl16);
                                                } else if (objM21constructorimpl16 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Number) objM21constructorimpl16);
                                                } else if (objM21constructorimpl16 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Boolean) objM21constructorimpl16);
                                                } else {
                                                    if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                                                    }
                                                    jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                    jsonElement8 = (JsonElement) objM21constructorimpl16;
                                                }
                                                jsonObjectBuilderH8.put(str9, jsonElement8);
                                            }
                                            thM24exceptionOrNullimpl18 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                                            if (thM24exceptionOrNullimpl18 != null) {
                                                s0.a aVar1111113 = s0.a;
                                                aVar1111113.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                                aVar1111113.d(thM24exceptionOrNullimpl18);
                                                b0.i.k(iVar2, str9, thM24exceptionOrNullimpl18);
                                            }
                                            iVar11 = iVar10;
                                        }
                                        Set of11 = SetsKt.setOf(g.k.a());
                                        gVar2 = this.q;
                                        dVarF9 = b0.i.f(iVar11, "user_interface_style", of11);
                                        if (dVarF9 == null) {
                                            iVar11.j().add(dVarF9);
                                        } else {
                                            Result.Companion companion31110 = Result.INSTANCE;
                                            i6 = g.j(gVar2).getResources().getConfiguration().uiMode & 48;
                                            if (i6 == 16) {
                                                str11 = "nightmode_disabled";
                                            } else if (i6 != 32) {
                                                str11 = "nightmode_undefined";
                                            } else {
                                                str11 = "nightmode_enabled";
                                            }
                                            objM21constructorimpl18 = Result.m21constructorimpl(str11);
                                            objM21constructorimpl19 = objM21constructorimpl18;
                                            thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl19);
                                            if (thM24exceptionOrNullimpl17 != null) {
                                                throw thM24exceptionOrNullimpl17;
                                            }
                                            str10 = "user_interface_style";
                                            objM21constructorimpl20 = Result.m21constructorimpl(objM21constructorimpl19);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl20)) {
                                                if (objM21constructorimpl20 == null) {
                                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                    jsonElement9 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl20 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) objM21constructorimpl20);
                                                } else if (objM21constructorimpl20 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) objM21constructorimpl20);
                                                } else if (objM21constructorimpl20 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) objM21constructorimpl20);
                                                } else {
                                                    if (objM21constructorimpl20 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl20);
                                                    }
                                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                    jsonElement9 = (JsonElement) objM21constructorimpl20;
                                                }
                                                jsonObjectBuilderH9.put(str10, jsonElement9);
                                            }
                                            thM24exceptionOrNullimpl19 = Result.m24exceptionOrNullimpl(objM21constructorimpl20);
                                            if (thM24exceptionOrNullimpl19 != null) {
                                                s0.a aVar1111114 = s0.a;
                                                aVar1111114.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                                aVar1111114.d(thM24exceptionOrNullimpl19);
                                                b0.i.k(iVar11, str10, thM24exceptionOrNullimpl19);
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    } catch (Throwable th52) {
                                        th = th52;
                                        Result.Companion companion320 = Result.INSTANCE;
                                        objM21constructorimpl15 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                    }
                                    break;
                                case 11:
                                    i9 = this.m;
                                    Throwable th53 = (Throwable) this.l;
                                    iVar2 = (b0.i) this.k;
                                    str9 = (String) this.j;
                                    iVar10 = (b0.i) this.o;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        objM21constructorimpl17 = Result.m21constructorimpl(obj);
                                        break;
                                    } catch (Throwable th54) {
                                        Result.Companion companion51 = Result.INSTANCE;
                                        objM21constructorimpl17 = Result.m21constructorimpl(ResultKt.createFailure(th54));
                                    }
                                    Throwable thM24exceptionOrNullimpl35 = Result.m24exceptionOrNullimpl(objM21constructorimpl17);
                                    if (thM24exceptionOrNullimpl35 != null) {
                                        s0.a aVar37 = s0.a;
                                        aVar37.h("Fallback for attribute " + str9 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                        aVar37.d(thM24exceptionOrNullimpl35);
                                        throw th53;
                                    }
                                    objM21constructorimpl16 = Result.m21constructorimpl(objM21constructorimpl17);
                                    if (Result.m28isSuccessimpl(objM21constructorimpl16)) {
                                        if (objM21constructorimpl16 == null) {
                                            jsonObjectBuilderH8 = b0.i.h(iVar2);
                                            jsonElement8 = JsonNull.INSTANCE;
                                        } else if (objM21constructorimpl16 instanceof String) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (String) objM21constructorimpl16);
                                        } else if (objM21constructorimpl16 instanceof Number) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Number) objM21constructorimpl16);
                                        } else if (objM21constructorimpl16 instanceof Boolean) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Boolean) objM21constructorimpl16);
                                        } else {
                                            if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                                throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                                            }
                                            jsonObjectBuilderH8 = b0.i.h(iVar2);
                                            jsonElement8 = (JsonElement) objM21constructorimpl16;
                                        }
                                        jsonObjectBuilderH8.put(str9, jsonElement8);
                                    }
                                    thM24exceptionOrNullimpl18 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                                    if (thM24exceptionOrNullimpl18 != null) {
                                        s0.a aVar1111115 = s0.a;
                                        aVar1111115.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                        aVar1111115.d(thM24exceptionOrNullimpl18);
                                        b0.i.k(iVar2, str9, thM24exceptionOrNullimpl18);
                                    }
                                    iVar11 = iVar10;
                                    Set of12 = SetsKt.setOf(g.k.a());
                                    gVar2 = this.q;
                                    dVarF9 = b0.i.f(iVar11, "user_interface_style", of12);
                                    if (dVarF9 == null) {
                                        iVar11.j().add(dVarF9);
                                    } else {
                                        Result.Companion companion31111 = Result.INSTANCE;
                                        i6 = g.j(gVar2).getResources().getConfiguration().uiMode & 48;
                                        if (i6 == 16) {
                                            str11 = "nightmode_disabled";
                                        } else if (i6 != 32) {
                                            str11 = "nightmode_undefined";
                                        } else {
                                            str11 = "nightmode_enabled";
                                        }
                                        objM21constructorimpl18 = Result.m21constructorimpl(str11);
                                        objM21constructorimpl19 = objM21constructorimpl18;
                                        thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl19);
                                        if (thM24exceptionOrNullimpl17 != null) {
                                            throw thM24exceptionOrNullimpl17;
                                        }
                                        str10 = "user_interface_style";
                                        objM21constructorimpl20 = Result.m21constructorimpl(objM21constructorimpl19);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl20)) {
                                            if (objM21constructorimpl20 == null) {
                                                jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                jsonElement9 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl20 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) objM21constructorimpl20);
                                            } else if (objM21constructorimpl20 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) objM21constructorimpl20);
                                            } else if (objM21constructorimpl20 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) objM21constructorimpl20);
                                            } else {
                                                if (objM21constructorimpl20 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl20);
                                                }
                                                jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                jsonElement9 = (JsonElement) objM21constructorimpl20;
                                            }
                                            jsonObjectBuilderH9.put(str10, jsonElement9);
                                        }
                                        thM24exceptionOrNullimpl19 = Result.m24exceptionOrNullimpl(objM21constructorimpl20);
                                        if (thM24exceptionOrNullimpl19 != null) {
                                            s0.a aVar1111116 = s0.a;
                                            aVar1111116.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar1111116.d(thM24exceptionOrNullimpl19);
                                            b0.i.k(iVar11, str10, thM24exceptionOrNullimpl19);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                case 12:
                                    i10 = this.m;
                                    Throwable th55 = (Throwable) this.k;
                                    iVar11 = (b0.i) this.j;
                                    str10 = (String) this.o;
                                    try {
                                        try {
                                            ResultKt.throwOnFailure(obj);
                                            objM21constructorimpl19 = Result.m21constructorimpl(obj);
                                            break;
                                        } catch (Throwable th56) {
                                            Result.Companion companion52 = Result.INSTANCE;
                                            objM21constructorimpl19 = Result.m21constructorimpl(ResultKt.createFailure(th56));
                                        }
                                        Throwable thM24exceptionOrNullimpl36 = Result.m24exceptionOrNullimpl(objM21constructorimpl19);
                                        if (thM24exceptionOrNullimpl36 != null) {
                                            s0.a aVar38 = s0.a;
                                            aVar38.h("Fallback for attribute " + str10 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                            aVar38.d(thM24exceptionOrNullimpl36);
                                            throw th55;
                                        }
                                        objM21constructorimpl20 = Result.m21constructorimpl(objM21constructorimpl19);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl20)) {
                                            if (objM21constructorimpl20 == null) {
                                                jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                jsonElement9 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl20 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) objM21constructorimpl20);
                                            } else if (objM21constructorimpl20 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) objM21constructorimpl20);
                                            } else if (objM21constructorimpl20 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) objM21constructorimpl20);
                                            } else {
                                                if (objM21constructorimpl20 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl20);
                                                }
                                                jsonObjectBuilderH9 = b0.i.h(iVar11);
                                                jsonElement9 = (JsonElement) objM21constructorimpl20;
                                            }
                                            jsonObjectBuilderH9.put(str10, jsonElement9);
                                        }
                                        thM24exceptionOrNullimpl19 = Result.m24exceptionOrNullimpl(objM21constructorimpl20);
                                        if (thM24exceptionOrNullimpl19 != null) {
                                            s0.a aVar1111117 = s0.a;
                                            aVar1111117.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar1111117.d(thM24exceptionOrNullimpl19);
                                            b0.i.k(iVar11, str10, thM24exceptionOrNullimpl19);
                                        }
                                        return Unit.INSTANCE;
                                    } catch (Throwable th57) {
                                        th = th57;
                                        Result.Companion companion321 = Result.INSTANCE;
                                        objM21constructorimpl20 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                    }
                                    break;
                                default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } catch (Throwable th58) {
                            th = th58;
                        }
                    } catch (Throwable th59) {
                        th = th59;
                        Result.Companion companion322 = Result.INSTANCE;
                        objM21constructorimpl16 = Result.m21constructorimpl(ResultKt.createFailure(th));
                        if (Result.m28isSuccessimpl(objM21constructorimpl16)) {
                            if (objM21constructorimpl16 == null) {
                                jsonObjectBuilderH8 = b0.i.h(iVar2);
                                jsonElement8 = JsonNull.INSTANCE;
                            } else if (objM21constructorimpl16 instanceof String) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (String) objM21constructorimpl16);
                            } else if (objM21constructorimpl16 instanceof Number) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Number) objM21constructorimpl16);
                            } else if (objM21constructorimpl16 instanceof Boolean) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Boolean) objM21constructorimpl16);
                            } else {
                                if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                                }
                                jsonObjectBuilderH8 = b0.i.h(iVar2);
                                jsonElement8 = (JsonElement) objM21constructorimpl16;
                            }
                            jsonObjectBuilderH8.put(str9, jsonElement8);
                        }
                        thM24exceptionOrNullimpl18 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                        if (thM24exceptionOrNullimpl18 != null) {
                            s0.a aVar1111118 = s0.a;
                            aVar1111118.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                            aVar1111118.d(thM24exceptionOrNullimpl18);
                            b0.i.k(iVar2, str9, thM24exceptionOrNullimpl18);
                        }
                        iVar11 = iVar10;
                        Set of13 = SetsKt.setOf(g.k.a());
                        gVar2 = this.q;
                        dVarF9 = b0.i.f(iVar11, "user_interface_style", of13);
                        if (dVarF9 == null) {
                            iVar11.j().add(dVarF9);
                        } else {
                            Result.Companion companion31112 = Result.INSTANCE;
                            i6 = g.j(gVar2).getResources().getConfiguration().uiMode & 48;
                            if (i6 == 16) {
                                str11 = "nightmode_disabled";
                            } else if (i6 != 32) {
                                str11 = "nightmode_undefined";
                            } else {
                                str11 = "nightmode_enabled";
                            }
                            objM21constructorimpl18 = Result.m21constructorimpl(str11);
                            objM21constructorimpl19 = objM21constructorimpl18;
                            thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl19);
                            if (thM24exceptionOrNullimpl17 != null) {
                                throw thM24exceptionOrNullimpl17;
                            }
                            str10 = "user_interface_style";
                            objM21constructorimpl20 = Result.m21constructorimpl(objM21constructorimpl19);
                            if (Result.m28isSuccessimpl(objM21constructorimpl20)) {
                                if (objM21constructorimpl20 == null) {
                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                    jsonElement9 = JsonNull.INSTANCE;
                                } else if (objM21constructorimpl20 instanceof String) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) objM21constructorimpl20);
                                } else if (objM21constructorimpl20 instanceof Number) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) objM21constructorimpl20);
                                } else if (objM21constructorimpl20 instanceof Boolean) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) objM21constructorimpl20);
                                } else {
                                    if (objM21constructorimpl20 instanceof JsonElement) {
                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl20);
                                    }
                                    jsonObjectBuilderH9 = b0.i.h(iVar11);
                                    jsonElement9 = (JsonElement) objM21constructorimpl20;
                                }
                                jsonObjectBuilderH9.put(str10, jsonElement9);
                            }
                            thM24exceptionOrNullimpl19 = Result.m24exceptionOrNullimpl(objM21constructorimpl20);
                            if (thM24exceptionOrNullimpl19 != null) {
                                s0.a aVar1111119 = s0.a;
                                aVar1111119.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                aVar1111119.d(thM24exceptionOrNullimpl19);
                                b0.i.k(iVar11, str10, thM24exceptionOrNullimpl19);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                } catch (Throwable th60) {
                    th = th60;
                    Result.Companion companion122 = Result.INSTANCE;
                    objM21constructorimpl6 = Result.m21constructorimpl(ResultKt.createFailure(th));
                    if (Result.m28isSuccessimpl(objM21constructorimpl6)) {
                        if (objM21constructorimpl6 == null) {
                            jsonObjectBuilderH4 = b0.i.h(iVar2);
                            jsonElement4 = JsonNull.INSTANCE;
                        } else if (objM21constructorimpl6 instanceof String) {
                            JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (String) objM21constructorimpl6);
                        } else if (objM21constructorimpl6 instanceof Number) {
                            JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Number) objM21constructorimpl6);
                        } else if (objM21constructorimpl6 instanceof Boolean) {
                            JsonElementBuildersKt.put(b0.i.h(iVar2), str4, (Boolean) objM21constructorimpl6);
                        } else {
                            if (objM21constructorimpl6 instanceof JsonElement) {
                                throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl6);
                            }
                            jsonObjectBuilderH4 = b0.i.h(iVar2);
                            jsonElement4 = (JsonElement) objM21constructorimpl6;
                        }
                        jsonObjectBuilderH4.put(str4, jsonElement4);
                    }
                    thM24exceptionOrNullimpl8 = Result.m24exceptionOrNullimpl(objM21constructorimpl6);
                    if (thM24exceptionOrNullimpl8 != null) {
                        s0.a aVar111120 = s0.a;
                        aVar111120.h("Collection of attribute " + str4 + " failed.", new Object[0]);
                        aVar111120.d(thM24exceptionOrNullimpl8);
                        b0.i.k(iVar2, str4, thM24exceptionOrNullimpl8);
                    }
                    iVar2 = iVar5;
                    displayInfo3 = this.p;
                    str5 = "density";
                    dVarF4 = b0.i.f(iVar2, "density", CollectionsKt.emptyList());
                    if (dVarF4 == null) {
                        iVar2.j().add(dVarF4);
                    } else {
                        Result.Companion companion1118 = Result.INSTANCE;
                        objM21constructorimpl8 = Result.m21constructorimpl(Boxing.boxInt(displayInfo3.d().densityDpi));
                        thM24exceptionOrNullimpl7 = Result.m24exceptionOrNullimpl(objM21constructorimpl8);
                        if (thM24exceptionOrNullimpl7 == null) {
                            throw thM24exceptionOrNullimpl7;
                        }
                        i3 = 1;
                        iVar6 = iVar2;
                        objM21constructorimpl9 = Result.m21constructorimpl(objM21constructorimpl8);
                        if (Result.m28isSuccessimpl(objM21constructorimpl9)) {
                            if (objM21constructorimpl9 == null) {
                                jsonObjectBuilderH5 = b0.i.h(iVar2);
                                jsonElement5 = JsonNull.INSTANCE;
                            } else if (objM21constructorimpl9 instanceof String) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (String) objM21constructorimpl9);
                            } else if (objM21constructorimpl9 instanceof Number) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Number) objM21constructorimpl9);
                            } else if (objM21constructorimpl9 instanceof Boolean) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str5, (Boolean) objM21constructorimpl9);
                            } else {
                                if (!(objM21constructorimpl9 instanceof JsonElement)) {
                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl9);
                                }
                                jsonObjectBuilderH5 = b0.i.h(iVar2);
                                jsonElement5 = (JsonElement) objM21constructorimpl9;
                            }
                            jsonObjectBuilderH5.put(str5, jsonElement5);
                        }
                        thM24exceptionOrNullimpl10 = Result.m24exceptionOrNullimpl(objM21constructorimpl9);
                        if (thM24exceptionOrNullimpl10 != null) {
                            s0.a aVar2116 = s0.a;
                            aVar2116.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                            aVar2116.d(thM24exceptionOrNullimpl10);
                            b0.i.k(iVar2, str5, thM24exceptionOrNullimpl10);
                        }
                        iVar2 = iVar6;
                    }
                    displayInfo4 = this.p;
                    str6 = "density_dpi";
                    dVarF5 = b0.i.f(iVar2, "density_dpi", CollectionsKt.emptyList());
                    if (dVarF5 == null) {
                        iVar2.j().add(dVarF5);
                    } else {
                        Result.Companion companion21114 = Result.INSTANCE;
                        objM21constructorimpl10 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo4.d().density));
                        thM24exceptionOrNullimpl9 = Result.m24exceptionOrNullimpl(objM21constructorimpl10);
                        if (thM24exceptionOrNullimpl9 != null) {
                            throw thM24exceptionOrNullimpl9;
                        }
                        i4 = 1;
                        iVar7 = iVar2;
                        objM21constructorimpl11 = Result.m21constructorimpl(objM21constructorimpl10);
                        if (Result.m28isSuccessimpl(objM21constructorimpl11)) {
                            if (objM21constructorimpl11 == null) {
                                jsonObjectBuilderH6 = b0.i.h(iVar2);
                                jsonElement6 = JsonNull.INSTANCE;
                            } else if (objM21constructorimpl11 instanceof String) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (String) objM21constructorimpl11);
                            } else if (objM21constructorimpl11 instanceof Number) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Number) objM21constructorimpl11);
                            } else if (objM21constructorimpl11 instanceof Boolean) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str6, (Boolean) objM21constructorimpl11);
                            } else {
                                if (objM21constructorimpl11 instanceof JsonElement) {
                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl11);
                                }
                                jsonObjectBuilderH6 = b0.i.h(iVar2);
                                jsonElement6 = (JsonElement) objM21constructorimpl11;
                            }
                            jsonObjectBuilderH6.put(str6, jsonElement6);
                        }
                        thM24exceptionOrNullimpl12 = Result.m24exceptionOrNullimpl(objM21constructorimpl11);
                        if (thM24exceptionOrNullimpl12 != null) {
                            s0.a aVar2117 = s0.a;
                            int iK111111114 = ((k() + n()) * k()) % l();
                            m();
                            aVar2117.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                            aVar2117.d(thM24exceptionOrNullimpl12);
                            b0.i.k(iVar2, str6, thM24exceptionOrNullimpl12);
                        }
                        iVar2 = iVar7;
                    }
                    displayInfo5 = this.p;
                    str7 = "scaled_density";
                    dVarF6 = b0.i.f(iVar2, "scaled_density", CollectionsKt.emptyList());
                    if (dVarF6 == null) {
                        iVar2.j().add(dVarF6);
                    } else {
                        Result.Companion companion21115 = Result.INSTANCE;
                        objM21constructorimpl13 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo5.d().scaledDensity));
                        thM24exceptionOrNullimpl11 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                        if (thM24exceptionOrNullimpl11 == null) {
                            throw thM24exceptionOrNullimpl11;
                        }
                        int iK111111115 = ((k() + n()) * k()) % l();
                        m();
                        int iK111111116 = ((k() + n()) * k()) % l();
                        m();
                        i9 = 1;
                        iVar8 = iVar2;
                        objM21constructorimpl12 = Result.m21constructorimpl(objM21constructorimpl13);
                        if (Result.m28isSuccessimpl(objM21constructorimpl12)) {
                            if (objM21constructorimpl12 == null) {
                                b0.i.h(iVar2).put(str7, JsonNull.INSTANCE);
                            } else if (objM21constructorimpl12 instanceof String) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (String) objM21constructorimpl12);
                            } else if (objM21constructorimpl12 instanceof Number) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Number) objM21constructorimpl12);
                            } else if (objM21constructorimpl12 instanceof Boolean) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Boolean) objM21constructorimpl12);
                            } else {
                                if (objM21constructorimpl12 instanceof JsonElement) {
                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl12);
                                }
                                b0.i.h(iVar2).put(str7, (JsonElement) objM21constructorimpl12);
                                int iK111111117 = k();
                                int iN219 = (iK111111117 * (n() + iK111111117)) % l();
                            }
                        }
                        thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl12);
                        if (thM24exceptionOrNullimpl14 != null) {
                            s0.a aVar2118 = s0.a;
                            aVar2118.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                            aVar2118.d(thM24exceptionOrNullimpl14);
                            b0.i.k(iVar2, str7, thM24exceptionOrNullimpl14);
                        }
                        iVar2 = iVar8;
                    }
                    displayInfo6 = this.p;
                    str8 = "xdpi";
                    dVarF7 = b0.i.f(iVar2, "xdpi", CollectionsKt.emptyList());
                    if (dVarF7 != null) {
                        iVar2.j().add(dVarF7);
                    } else {
                        Result.Companion companion21116 = Result.INSTANCE;
                        objM21constructorimpl14 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo6.d().xdpi));
                        int iK111111118 = k();
                        int iN2110 = (iK111111118 * (n() + iK111111118)) % l();
                        thM24exceptionOrNullimpl13 = Result.m24exceptionOrNullimpl(objM21constructorimpl14);
                        if (thM24exceptionOrNullimpl13 == null) {
                            throw thM24exceptionOrNullimpl13;
                        }
                        i5 = 1;
                        iVar9 = iVar2;
                        objM21constructorimpl15 = Result.m21constructorimpl(objM21constructorimpl14);
                        if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                            if (objM21constructorimpl15 == null) {
                                jsonObjectBuilderH7 = b0.i.h(iVar2);
                                jsonElement7 = JsonNull.INSTANCE;
                            } else if (objM21constructorimpl15 instanceof String) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (String) objM21constructorimpl15);
                            } else if (objM21constructorimpl15 instanceof Number) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Number) objM21constructorimpl15);
                            } else if (objM21constructorimpl15 instanceof Boolean) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Boolean) objM21constructorimpl15);
                            } else {
                                if (!(objM21constructorimpl15 instanceof JsonElement)) {
                                    IllegalArgumentException illegalArgumentException12 = new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                    int iK111111119 = k();
                                    int iN111116 = (iK111111119 * (n() + iK111111119)) % l();
                                    int iK2111113 = k();
                                    int iN111117 = (iK2111113 * (n() + iK2111113)) % l();
                                    throw illegalArgumentException12;
                                }
                                jsonObjectBuilderH7 = b0.i.h(iVar2);
                                jsonElement7 = (JsonElement) objM21constructorimpl15;
                                int iK2111114 = ((k() + n()) * k()) % l();
                                m();
                            }
                            jsonObjectBuilderH7.put(str8, jsonElement7);
                        }
                        thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                        if (thM24exceptionOrNullimpl16 != null) {
                            s0.a aVar11111110 = s0.a;
                            aVar11111110.h("Collection of attribute " + str8 + " failed.", new Object[0]);
                            aVar11111110.d(thM24exceptionOrNullimpl16);
                            b0.i.k(iVar2, str8, thM24exceptionOrNullimpl16);
                        }
                        iVar2 = iVar9;
                    }
                    displayInfo7 = this.p;
                    str9 = "ydpi";
                    dVarF8 = b0.i.f(iVar2, "ydpi", CollectionsKt.emptyList());
                    if (dVarF8 == null) {
                        iVar2.j().add(dVarF8);
                        int iK2111115 = ((k() + n()) * k()) % l();
                        m();
                        iVar11 = iVar2;
                    } else {
                        Result.Companion companion31113 = Result.INSTANCE;
                        int iK2111116 = k();
                        int iN111118 = (iK2111116 * (n() + iK2111116)) % l();
                        objM21constructorimpl17 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo7.d().ydpi));
                        thM24exceptionOrNullimpl15 = Result.m24exceptionOrNullimpl(objM21constructorimpl17);
                        if (thM24exceptionOrNullimpl15 != null) {
                            throw thM24exceptionOrNullimpl15;
                        }
                        i9 = 1;
                        iVar10 = iVar2;
                        objM21constructorimpl16 = Result.m21constructorimpl(objM21constructorimpl17);
                        if (Result.m28isSuccessimpl(objM21constructorimpl16)) {
                            if (objM21constructorimpl16 == null) {
                                jsonObjectBuilderH8 = b0.i.h(iVar2);
                                jsonElement8 = JsonNull.INSTANCE;
                            } else if (objM21constructorimpl16 instanceof String) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (String) objM21constructorimpl16);
                            } else if (objM21constructorimpl16 instanceof Number) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Number) objM21constructorimpl16);
                            } else if (objM21constructorimpl16 instanceof Boolean) {
                                JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Boolean) objM21constructorimpl16);
                            } else {
                                if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                                }
                                jsonObjectBuilderH8 = b0.i.h(iVar2);
                                jsonElement8 = (JsonElement) objM21constructorimpl16;
                            }
                            jsonObjectBuilderH8.put(str9, jsonElement8);
                        }
                        thM24exceptionOrNullimpl18 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                        if (thM24exceptionOrNullimpl18 != null) {
                            s0.a aVar11111111 = s0.a;
                            aVar11111111.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                            aVar11111111.d(thM24exceptionOrNullimpl18);
                            b0.i.k(iVar2, str9, thM24exceptionOrNullimpl18);
                        }
                        iVar11 = iVar10;
                    }
                    Set of14 = SetsKt.setOf(g.k.a());
                    gVar2 = this.q;
                    dVarF9 = b0.i.f(iVar11, "user_interface_style", of14);
                    if (dVarF9 == null) {
                        iVar11.j().add(dVarF9);
                    } else {
                        Result.Companion companion31114 = Result.INSTANCE;
                        i6 = g.j(gVar2).getResources().getConfiguration().uiMode & 48;
                        if (i6 == 16) {
                            str11 = "nightmode_disabled";
                        } else if (i6 != 32) {
                            str11 = "nightmode_undefined";
                        } else {
                            str11 = "nightmode_enabled";
                        }
                        objM21constructorimpl18 = Result.m21constructorimpl(str11);
                        objM21constructorimpl19 = objM21constructorimpl18;
                        thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl19);
                        if (thM24exceptionOrNullimpl17 != null) {
                            throw thM24exceptionOrNullimpl17;
                        }
                        str10 = "user_interface_style";
                        objM21constructorimpl20 = Result.m21constructorimpl(objM21constructorimpl19);
                        if (Result.m28isSuccessimpl(objM21constructorimpl20)) {
                            if (objM21constructorimpl20 == null) {
                                jsonObjectBuilderH9 = b0.i.h(iVar11);
                                jsonElement9 = JsonNull.INSTANCE;
                            } else if (objM21constructorimpl20 instanceof String) {
                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) objM21constructorimpl20);
                            } else if (objM21constructorimpl20 instanceof Number) {
                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) objM21constructorimpl20);
                            } else if (objM21constructorimpl20 instanceof Boolean) {
                                JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) objM21constructorimpl20);
                            } else {
                                if (objM21constructorimpl20 instanceof JsonElement) {
                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl20);
                                }
                                jsonObjectBuilderH9 = b0.i.h(iVar11);
                                jsonElement9 = (JsonElement) objM21constructorimpl20;
                            }
                            jsonObjectBuilderH9.put(str10, jsonElement9);
                        }
                        thM24exceptionOrNullimpl19 = Result.m24exceptionOrNullimpl(objM21constructorimpl20);
                        if (thM24exceptionOrNullimpl19 != null) {
                            s0.a aVar11111112 = s0.a;
                            aVar11111112.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                            aVar11111112.d(thM24exceptionOrNullimpl19);
                            b0.i.k(iVar11, str10, thM24exceptionOrNullimpl19);
                        }
                    }
                    return Unit.INSTANCE;
                }
            } catch (Throwable th61) {
                th = th61;
                Result.Companion companion222 = Result.INSTANCE;
                objM21constructorimpl12 = Result.m21constructorimpl(ResultKt.createFailure(th));
                if (Result.m28isSuccessimpl(objM21constructorimpl12)) {
                    if (objM21constructorimpl12 == null) {
                        b0.i.h(iVar2).put(str7, JsonNull.INSTANCE);
                    } else if (objM21constructorimpl12 instanceof String) {
                        JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (String) objM21constructorimpl12);
                    } else if (objM21constructorimpl12 instanceof Number) {
                        JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Number) objM21constructorimpl12);
                    } else if (objM21constructorimpl12 instanceof Boolean) {
                        JsonElementBuildersKt.put(b0.i.h(iVar2), str7, (Boolean) objM21constructorimpl12);
                    } else {
                        if (objM21constructorimpl12 instanceof JsonElement) {
                            throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl12);
                        }
                        b0.i.h(iVar2).put(str7, (JsonElement) objM21constructorimpl12);
                        int iK1111111110 = k();
                        int iN2111 = (iK1111111110 * (n() + iK1111111110)) % l();
                    }
                }
                thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl12);
                if (thM24exceptionOrNullimpl14 != null) {
                    s0.a aVar2119 = s0.a;
                    aVar2119.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                    aVar2119.d(thM24exceptionOrNullimpl14);
                    b0.i.k(iVar2, str7, thM24exceptionOrNullimpl14);
                }
                iVar2 = iVar8;
                displayInfo6 = this.p;
                str8 = "xdpi";
                dVarF7 = b0.i.f(iVar2, "xdpi", CollectionsKt.emptyList());
                if (dVarF7 != null) {
                    iVar2.j().add(dVarF7);
                } else {
                    Result.Companion companion21117 = Result.INSTANCE;
                    objM21constructorimpl14 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo6.d().xdpi));
                    int iK1111111111 = k();
                    int iN2112 = (iK1111111111 * (n() + iK1111111111)) % l();
                    thM24exceptionOrNullimpl13 = Result.m24exceptionOrNullimpl(objM21constructorimpl14);
                    if (thM24exceptionOrNullimpl13 == null) {
                        throw thM24exceptionOrNullimpl13;
                    }
                    i5 = 1;
                    iVar9 = iVar2;
                    objM21constructorimpl15 = Result.m21constructorimpl(objM21constructorimpl14);
                    if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                        if (objM21constructorimpl15 == null) {
                            jsonObjectBuilderH7 = b0.i.h(iVar2);
                            jsonElement7 = JsonNull.INSTANCE;
                        } else if (objM21constructorimpl15 instanceof String) {
                            JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (String) objM21constructorimpl15);
                        } else if (objM21constructorimpl15 instanceof Number) {
                            JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Number) objM21constructorimpl15);
                        } else if (objM21constructorimpl15 instanceof Boolean) {
                            JsonElementBuildersKt.put(b0.i.h(iVar2), str8, (Boolean) objM21constructorimpl15);
                        } else {
                            if (!(objM21constructorimpl15 instanceof JsonElement)) {
                                IllegalArgumentException illegalArgumentException13 = new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                int iK1111111112 = k();
                                int iN111119 = (iK1111111112 * (n() + iK1111111112)) % l();
                                int iK2111117 = k();
                                int iN1111110 = (iK2111117 * (n() + iK2111117)) % l();
                                throw illegalArgumentException13;
                            }
                            jsonObjectBuilderH7 = b0.i.h(iVar2);
                            jsonElement7 = (JsonElement) objM21constructorimpl15;
                            int iK2111118 = ((k() + n()) * k()) % l();
                            m();
                        }
                        jsonObjectBuilderH7.put(str8, jsonElement7);
                    }
                    thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                    if (thM24exceptionOrNullimpl16 != null) {
                        s0.a aVar11111113 = s0.a;
                        aVar11111113.h("Collection of attribute " + str8 + " failed.", new Object[0]);
                        aVar11111113.d(thM24exceptionOrNullimpl16);
                        b0.i.k(iVar2, str8, thM24exceptionOrNullimpl16);
                    }
                    iVar2 = iVar9;
                }
                displayInfo7 = this.p;
                str9 = "ydpi";
                dVarF8 = b0.i.f(iVar2, "ydpi", CollectionsKt.emptyList());
                if (dVarF8 == null) {
                    iVar2.j().add(dVarF8);
                    int iK2111119 = ((k() + n()) * k()) % l();
                    m();
                    iVar11 = iVar2;
                } else {
                    Result.Companion companion31115 = Result.INSTANCE;
                    int iK21111110 = k();
                    int iN1111111 = (iK21111110 * (n() + iK21111110)) % l();
                    objM21constructorimpl17 = Result.m21constructorimpl(Boxing.boxFloat(displayInfo7.d().ydpi));
                    thM24exceptionOrNullimpl15 = Result.m24exceptionOrNullimpl(objM21constructorimpl17);
                    if (thM24exceptionOrNullimpl15 != null) {
                        throw thM24exceptionOrNullimpl15;
                    }
                    i9 = 1;
                    iVar10 = iVar2;
                    objM21constructorimpl16 = Result.m21constructorimpl(objM21constructorimpl17);
                    if (Result.m28isSuccessimpl(objM21constructorimpl16)) {
                        if (objM21constructorimpl16 == null) {
                            jsonObjectBuilderH8 = b0.i.h(iVar2);
                            jsonElement8 = JsonNull.INSTANCE;
                        } else if (objM21constructorimpl16 instanceof String) {
                            JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (String) objM21constructorimpl16);
                        } else if (objM21constructorimpl16 instanceof Number) {
                            JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Number) objM21constructorimpl16);
                        } else if (objM21constructorimpl16 instanceof Boolean) {
                            JsonElementBuildersKt.put(b0.i.h(iVar2), str9, (Boolean) objM21constructorimpl16);
                        } else {
                            if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                            }
                            jsonObjectBuilderH8 = b0.i.h(iVar2);
                            jsonElement8 = (JsonElement) objM21constructorimpl16;
                        }
                        jsonObjectBuilderH8.put(str9, jsonElement8);
                    }
                    thM24exceptionOrNullimpl18 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                    if (thM24exceptionOrNullimpl18 != null) {
                        s0.a aVar11111114 = s0.a;
                        aVar11111114.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                        aVar11111114.d(thM24exceptionOrNullimpl18);
                        b0.i.k(iVar2, str9, thM24exceptionOrNullimpl18);
                    }
                    iVar11 = iVar10;
                }
                Set of15 = SetsKt.setOf(g.k.a());
                gVar2 = this.q;
                dVarF9 = b0.i.f(iVar11, "user_interface_style", of15);
                if (dVarF9 == null) {
                    iVar11.j().add(dVarF9);
                } else {
                    Result.Companion companion31116 = Result.INSTANCE;
                    i6 = g.j(gVar2).getResources().getConfiguration().uiMode & 48;
                    if (i6 == 16) {
                        str11 = "nightmode_disabled";
                    } else if (i6 != 32) {
                        str11 = "nightmode_undefined";
                    } else {
                        str11 = "nightmode_enabled";
                    }
                    objM21constructorimpl18 = Result.m21constructorimpl(str11);
                    objM21constructorimpl19 = objM21constructorimpl18;
                    thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl19);
                    if (thM24exceptionOrNullimpl17 != null) {
                        throw thM24exceptionOrNullimpl17;
                    }
                    str10 = "user_interface_style";
                    objM21constructorimpl20 = Result.m21constructorimpl(objM21constructorimpl19);
                    if (Result.m28isSuccessimpl(objM21constructorimpl20)) {
                        if (objM21constructorimpl20 == null) {
                            jsonObjectBuilderH9 = b0.i.h(iVar11);
                            jsonElement9 = JsonNull.INSTANCE;
                        } else if (objM21constructorimpl20 instanceof String) {
                            JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (String) objM21constructorimpl20);
                        } else if (objM21constructorimpl20 instanceof Number) {
                            JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Number) objM21constructorimpl20);
                        } else if (objM21constructorimpl20 instanceof Boolean) {
                            JsonElementBuildersKt.put(b0.i.h(iVar11), str10, (Boolean) objM21constructorimpl20);
                        } else {
                            if (objM21constructorimpl20 instanceof JsonElement) {
                                throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl20);
                            }
                            jsonObjectBuilderH9 = b0.i.h(iVar11);
                            jsonElement9 = (JsonElement) objM21constructorimpl20;
                        }
                        jsonObjectBuilderH9.put(str10, jsonElement9);
                    }
                    thM24exceptionOrNullimpl19 = Result.m24exceptionOrNullimpl(objM21constructorimpl20);
                    if (thM24exceptionOrNullimpl19 != null) {
                        s0.a aVar11111115 = s0.a;
                        aVar11111115.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                        aVar11111115.d(thM24exceptionOrNullimpl19);
                        b0.i.k(iVar11, str10, thM24exceptionOrNullimpl19);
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
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.ScreenLogsProvider", f = "ScreenLogsProvider.kt", i = {0, 1, 1, 1}, l = {Build.API_LEVELS.API_28, 32}, m = "provide", n = {"this", "this", "builder$iv", "$this$provide_u24lambda_u241"}, s = {"L$0", "L$0", "L$1", "L$2"})
    public static final class c extends ContinuationImpl {
        public Object j;
        public Object k;
        public Object l;
        public Object m;
        public Object n;
        public /* synthetic */ Object o;
        public int q;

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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.o = obj;
            int iK = ((k() + l()) * k()) % m();
            n();
            this.q |= IntCompanionObject.MIN_VALUE;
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
    public g(Context appContext, j dataManager) {
        super(rrdmyaixwdidvtq.a.C0100a.a.h(), null, 2, null);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        this.h = appContext;
        this.i = dataManager;
        this.j = new b0(appContext, false);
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
    @Override // gq0.d
    public java.lang.Object f(kotlin.coroutines.Continuation<? super kotlinx.serialization.json.JsonArray> r10) {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rrdmyaixwdidvtq.g.f(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
