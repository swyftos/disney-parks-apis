package rrdmyaixwdidvtq;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import io.flutter.Build;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0007\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/inmobile/sse/datacollection/core/BatteryInfoLogsProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "Lkotlinx/serialization/json/JsonArray;", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "Lcom/inmobile/sse/datacollection/LogBuilder;", "logBuilder", "Lcom/inmobile/sse/datacollection/LogBuilder;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBatteryInfoLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BatteryInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/BatteryInfoLogsProvider\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,85:1\n50#2,3:86\n53#2:90\n1#3:89\n*S KotlinDebug\n*F\n+ 1 BatteryInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/BatteryInfoLogsProvider\n*L\n80#1:86,3\n80#1:90\n*E\n"})
public final class z extends gq0.d<JsonArray> {
    public static int j = 3;
    public static int k = 1;
    public static int l = 0;
    public static int m = 2;
    private final Context h;
    private final b0 i;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.BatteryInfoLogsProvider", f = "BatteryInfoLogsProvider.kt", i = {}, l = {Build.API_LEVELS.API_27}, m = "provide", n = {}, s = {})
    public static final class a extends ContinuationImpl {
        public /* synthetic */ Object j;
        public int l;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public static int k() {
            return 2;
        }

        public static int l() {
            return 0;
        }

        public static int m() {
            return 1;
        }

        public static int n() {
            return 74;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.j = obj;
            this.l |= IntCompanionObject.MIN_VALUE;
            Object objF = z.this.f(this);
            int iN = ((n() + m()) * n()) % k();
            l();
            int iN2 = ((n() + m()) * n()) % k();
            l();
            return objF;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00060\u0002R\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "Lcom/inmobile/sse/datacollection/LogBuilder$LogBuilderSession;", "Lcom/inmobile/sse/datacollection/LogBuilder;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.BatteryInfoLogsProvider$provide$batteryLog$1$1", f = "BatteryInfoLogsProvider.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 8, 8, 8, 8}, l = {105, 149, 193, 237, 281, 325, 369, 413, 457}, m = "invokeSuspend", n = {"$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "I$0"})
    @SourceDebugExtension({"SMAP\nBatteryInfoLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BatteryInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/BatteryInfoLogsProvider$provide$batteryLog$1$1\n+ 2 LogBuilder.kt\ncom/inmobile/sse/datacollection/LogBuilder$LogBuilderSession\n*L\n1#1,85:1\n217#2,8:86\n131#2,35:94\n231#2:129\n241#2,8:130\n131#2,35:138\n255#2:173\n217#2,8:174\n131#2,35:182\n231#2:217\n265#2,8:218\n131#2,35:226\n279#2:261\n241#2,8:262\n131#2,35:270\n255#2:305\n217#2,8:306\n131#2,35:314\n231#2:349\n217#2,8:350\n131#2,35:358\n231#2:393\n241#2,8:394\n131#2,35:402\n255#2:437\n241#2,8:438\n131#2,35:446\n255#2:481\n*S KotlinDebug\n*F\n+ 1 BatteryInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/BatteryInfoLogsProvider$provide$batteryLog$1$1\n*L\n28#1:86,8\n28#1:94,35\n28#1:129\n40#1:130,8\n40#1:138,35\n40#1:173\n43#1:174,8\n43#1:182,35\n43#1:217\n53#1:218,8\n53#1:226,35\n53#1:261\n56#1:262,8\n56#1:270,35\n56#1:305\n59#1:306,8\n59#1:314,35\n59#1:349\n69#1:350,8\n69#1:358,35\n69#1:393\n72#1:394,8\n72#1:402,35\n72#1:437\n75#1:438,8\n75#1:446,35\n75#1:481\n*E\n"})
    public static final class b extends SuspendLambda implements Function2<b0.i, Continuation<? super Unit>, Object> {
        public Object j;
        public Object k;
        public Object l;
        public int m;
        public int n;
        private /* synthetic */ Object o;
        public final /* synthetic */ Bundle p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Bundle bundle, Continuation<? super b> continuation) {
            super(2, continuation);
            this.p = bundle;
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 1;
        }

        public static int m() {
            return 2;
        }

        public static int n() {
            return 80;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(b0.i iVar, Continuation<? super Unit> continuation) {
            int iN = ((n() + l()) * n()) % m();
            k();
            int iN2 = ((n() + l()) * n()) % m();
            k();
            return ((b) create(iVar, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            int iN = ((n() + l()) * n()) % m();
            k();
            b bVar = new b(this.p, continuation);
            bVar.o = obj;
            int iN2 = ((n() + l()) * n()) % m();
            k();
            return bVar;
        }

        /* JADX WARN: Code duplicated, block: B:148:0x03d8  */
        /* JADX WARN: Code duplicated, block: B:150:0x03e2  */
        /* JADX WARN: Code duplicated, block: B:152:0x03e6  */
        /* JADX WARN: Code duplicated, block: B:153:0x03f1  */
        /* JADX WARN: Code duplicated, block: B:155:0x03f5  */
        /* JADX WARN: Code duplicated, block: B:156:0x0400  */
        /* JADX WARN: Code duplicated, block: B:158:0x0404  */
        /* JADX WARN: Code duplicated, block: B:159:0x040f  */
        /* JADX WARN: Code duplicated, block: B:161:0x0413  */
        /* JADX WARN: Code duplicated, block: B:162:0x042a  */
        /* JADX WARN: Code duplicated, block: B:166:0x0445  */
        /* JADX WARN: Code duplicated, block: B:170:0x0475  */
        /* JADX WARN: Code duplicated, block: B:178:0x04a0  */
        /* JADX WARN: Code duplicated, block: B:181:0x04a7  */
        /* JADX WARN: Code duplicated, block: B:188:0x04d1 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:191:0x04d7  */
        /* JADX WARN: Code duplicated, block: B:193:0x04f1  */
        /* JADX WARN: Code duplicated, block: B:195:0x04f5  */
        /* JADX WARN: Code duplicated, block: B:197:0x0525  */
        /* JADX WARN: Code duplicated, block: B:199:0x0529  */
        /* JADX WARN: Code duplicated, block: B:200:0x0534  */
        /* JADX WARN: Code duplicated, block: B:202:0x0538  */
        /* JADX WARN: Code duplicated, block: B:203:0x0543  */
        /* JADX WARN: Code duplicated, block: B:205:0x0547  */
        /* JADX WARN: Code duplicated, block: B:206:0x0552  */
        /* JADX WARN: Code duplicated, block: B:210:0x057c  */
        /* JADX WARN: Code duplicated, block: B:214:0x05c2  */
        /* JADX WARN: Code duplicated, block: B:219:0x05d8  */
        /* JADX WARN: Code duplicated, block: B:221:0x05db  */
        /* JADX WARN: Code duplicated, block: B:223:0x05de  */
        /* JADX WARN: Code duplicated, block: B:225:0x05e1  */
        /* JADX WARN: Code duplicated, block: B:228:0x05e6  */
        /* JADX WARN: Code duplicated, block: B:231:0x05eb  */
        /* JADX WARN: Code duplicated, block: B:232:0x05ee  */
        /* JADX WARN: Code duplicated, block: B:233:0x05f1  */
        /* JADX WARN: Code duplicated, block: B:239:0x0608  */
        /* JADX WARN: Code duplicated, block: B:242:0x060f A[Catch: all -> 0x0610, TRY_ENTER, TRY_LEAVE, TryCatch #35 {all -> 0x0610, blocks: (B:215:0x05ce, B:237:0x0602, B:242:0x060f, B:236:0x05f8, B:216:0x05d0, B:234:0x05f3), top: B:614:0x05ce, inners: #5 }] */
        /* JADX WARN: Code duplicated, block: B:248:0x0623 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:251:0x0629  */
        /* JADX WARN: Code duplicated, block: B:253:0x0633  */
        /* JADX WARN: Code duplicated, block: B:255:0x0637  */
        /* JADX WARN: Code duplicated, block: B:256:0x0642  */
        /* JADX WARN: Code duplicated, block: B:258:0x0646  */
        /* JADX WARN: Code duplicated, block: B:259:0x0651  */
        /* JADX WARN: Code duplicated, block: B:261:0x0655  */
        /* JADX WARN: Code duplicated, block: B:262:0x0660  */
        /* JADX WARN: Code duplicated, block: B:264:0x0664  */
        /* JADX WARN: Code duplicated, block: B:265:0x066c  */
        /* JADX WARN: Code duplicated, block: B:269:0x0687  */
        /* JADX WARN: Code duplicated, block: B:273:0x06b7  */
        /* JADX WARN: Code duplicated, block: B:281:0x06e3  */
        /* JADX WARN: Code duplicated, block: B:284:0x06ea A[Catch: all -> 0x06eb, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x06eb, blocks: (B:274:0x06c3, B:279:0x06dd, B:284:0x06ea, B:278:0x06d3, B:275:0x06c5), top: B:565:0x06c3, inners: #37 }] */
        /* JADX WARN: Code duplicated, block: B:290:0x06fe A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:293:0x0704  */
        /* JADX WARN: Code duplicated, block: B:295:0x070e  */
        /* JADX WARN: Code duplicated, block: B:297:0x0712  */
        /* JADX WARN: Code duplicated, block: B:298:0x071d  */
        /* JADX WARN: Code duplicated, block: B:300:0x0721  */
        /* JADX WARN: Code duplicated, block: B:301:0x072c  */
        /* JADX WARN: Code duplicated, block: B:303:0x0730  */
        /* JADX WARN: Code duplicated, block: B:304:0x073b  */
        /* JADX WARN: Code duplicated, block: B:306:0x073f  */
        /* JADX WARN: Code duplicated, block: B:307:0x0747  */
        /* JADX WARN: Code duplicated, block: B:311:0x0762  */
        /* JADX WARN: Code duplicated, block: B:314:0x0792  */
        /* JADX WARN: Code duplicated, block: B:323:0x07e2  */
        /* JADX WARN: Code duplicated, block: B:328:0x0801 A[Catch: all -> 0x0802, TRY_ENTER, TRY_LEAVE, TryCatch #24 {all -> 0x0802, blocks: (B:315:0x079d, B:321:0x07dc, B:328:0x0801, B:319:0x07bc, B:316:0x079f), top: B:595:0x079d, inners: #18 }] */
        /* JADX WARN: Code duplicated, block: B:334:0x0815 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:337:0x081b  */
        /* JADX WARN: Code duplicated, block: B:339:0x0825  */
        /* JADX WARN: Code duplicated, block: B:341:0x0829  */
        /* JADX WARN: Code duplicated, block: B:342:0x0834  */
        /* JADX WARN: Code duplicated, block: B:344:0x0838  */
        /* JADX WARN: Code duplicated, block: B:345:0x0843  */
        /* JADX WARN: Code duplicated, block: B:347:0x0847  */
        /* JADX WARN: Code duplicated, block: B:348:0x0852  */
        /* JADX WARN: Code duplicated, block: B:350:0x0856  */
        /* JADX WARN: Code duplicated, block: B:351:0x085e  */
        /* JADX WARN: Code duplicated, block: B:355:0x0879  */
        /* JADX WARN: Code duplicated, block: B:359:0x08aa  */
        /* JADX WARN: Code duplicated, block: B:364:0x08d1  */
        /* JADX WARN: Code duplicated, block: B:366:0x08d4  */
        /* JADX WARN: Code duplicated, block: B:368:0x08d7  */
        /* JADX WARN: Code duplicated, block: B:370:0x08da  */
        /* JADX WARN: Code duplicated, block: B:373:0x08de  */
        /* JADX WARN: Code duplicated, block: B:376:0x08e3  */
        /* JADX WARN: Code duplicated, block: B:377:0x08e6  */
        /* JADX WARN: Code duplicated, block: B:378:0x08e9  */
        /* JADX WARN: Code duplicated, block: B:386:0x0902  */
        /* JADX WARN: Code duplicated, block: B:391:0x090c A[Catch: all -> 0x090d, TRY_ENTER, TRY_LEAVE, TryCatch #33 {all -> 0x090d, blocks: (B:383:0x08f2, B:384:0x08fc, B:391:0x090c), top: B:610:0x08f2 }] */
        /* JADX WARN: Code duplicated, block: B:399:0x0925 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:402:0x092b  */
        /* JADX WARN: Code duplicated, block: B:404:0x0935  */
        /* JADX WARN: Code duplicated, block: B:406:0x0939  */
        /* JADX WARN: Code duplicated, block: B:407:0x0944  */
        /* JADX WARN: Code duplicated, block: B:409:0x0948  */
        /* JADX WARN: Code duplicated, block: B:410:0x0953  */
        /* JADX WARN: Code duplicated, block: B:412:0x0957  */
        /* JADX WARN: Code duplicated, block: B:413:0x0962  */
        /* JADX WARN: Code duplicated, block: B:415:0x0966  */
        /* JADX WARN: Code duplicated, block: B:416:0x096e  */
        /* JADX WARN: Code duplicated, block: B:420:0x0989  */
        /* JADX WARN: Code duplicated, block: B:424:0x09ba  */
        /* JADX WARN: Code duplicated, block: B:433:0x09e2  */
        /* JADX WARN: Code duplicated, block: B:438:0x09eb A[Catch: all -> 0x09ec, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x09ec, blocks: (B:425:0x09c5, B:431:0x09dc, B:438:0x09eb, B:430:0x09d2, B:427:0x09c8), top: B:567:0x09c5, inners: #36 }] */
        /* JADX WARN: Code duplicated, block: B:444:0x09ff A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:447:0x0a05  */
        /* JADX WARN: Code duplicated, block: B:449:0x0a0f  */
        /* JADX WARN: Code duplicated, block: B:451:0x0a13  */
        /* JADX WARN: Code duplicated, block: B:452:0x0a1e  */
        /* JADX WARN: Code duplicated, block: B:454:0x0a22  */
        /* JADX WARN: Code duplicated, block: B:455:0x0a2d  */
        /* JADX WARN: Code duplicated, block: B:457:0x0a31  */
        /* JADX WARN: Code duplicated, block: B:458:0x0a3c  */
        /* JADX WARN: Code duplicated, block: B:460:0x0a40  */
        /* JADX WARN: Code duplicated, block: B:461:0x0a48  */
        /* JADX WARN: Code duplicated, block: B:465:0x0a63  */
        /* JADX WARN: Code duplicated, block: B:469:0x0a94  */
        /* JADX WARN: Code duplicated, block: B:477:0x0abf  */
        /* JADX WARN: Code duplicated, block: B:482:0x0ac8 A[Catch: all -> 0x0ac9, TRY_ENTER, TRY_LEAVE, TryCatch #30 {all -> 0x0ac9, blocks: (B:470:0x0a9f, B:475:0x0ab9, B:482:0x0ac8, B:474:0x0aaf, B:471:0x0aa1), top: B:604:0x0a9f, inners: #9 }] */
        /* JADX WARN: Code duplicated, block: B:488:0x0adc A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:491:0x0ae2  */
        /* JADX WARN: Code duplicated, block: B:493:0x0aec  */
        /* JADX WARN: Code duplicated, block: B:495:0x0af0  */
        /* JADX WARN: Code duplicated, block: B:496:0x0afb  */
        /* JADX WARN: Code duplicated, block: B:498:0x0aff  */
        /* JADX WARN: Code duplicated, block: B:499:0x0b0a  */
        /* JADX WARN: Code duplicated, block: B:501:0x0b0e  */
        /* JADX WARN: Code duplicated, block: B:502:0x0b19  */
        /* JADX WARN: Code duplicated, block: B:504:0x0b1d  */
        /* JADX WARN: Code duplicated, block: B:505:0x0b25  */
        /* JADX WARN: Code duplicated, block: B:509:0x0b40  */
        /* JADX WARN: Code duplicated, block: B:513:0x0b71  */
        /* JADX WARN: Code duplicated, block: B:521:0x0b9c  */
        /* JADX WARN: Code duplicated, block: B:524:0x0ba4 A[Catch: all -> 0x0ba5, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0ba5, blocks: (B:514:0x0b7c, B:519:0x0b96, B:524:0x0ba4, B:518:0x0b8c, B:515:0x0b7e), top: B:556:0x0b7c, inners: #32 }] */
        /* JADX WARN: Code duplicated, block: B:530:0x0bb9 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:533:0x0bbf  */
        /* JADX WARN: Code duplicated, block: B:535:0x0bc9  */
        /* JADX WARN: Code duplicated, block: B:537:0x0bcd  */
        /* JADX WARN: Code duplicated, block: B:538:0x0bd8  */
        /* JADX WARN: Code duplicated, block: B:540:0x0bdc  */
        /* JADX WARN: Code duplicated, block: B:541:0x0be7  */
        /* JADX WARN: Code duplicated, block: B:543:0x0beb  */
        /* JADX WARN: Code duplicated, block: B:544:0x0bf6  */
        /* JADX WARN: Code duplicated, block: B:546:0x0bfa  */
        /* JADX WARN: Code duplicated, block: B:547:0x0c02  */
        /* JADX WARN: Code duplicated, block: B:551:0x0c1d  */
        /* JADX WARN: Code duplicated, block: B:556:0x0b7c A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:565:0x06c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:567:0x09c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:588:0x0480 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:595:0x079d A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:604:0x0a9f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:614:0x05ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:620:0x08c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Instruction removed from duplicated block: B:162:0x042a, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:166:0x0445, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:206:0x0552, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:210:0x057c, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:265:0x066c, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:269:0x0687, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:307:0x0747, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:311:0x0762, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:351:0x085e, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:355:0x0879, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:416:0x096e, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:420:0x0989, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:461:0x0a48, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:465:0x0a63, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:505:0x0b25, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:509:0x0b40, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:547:0x0c02, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:551:0x0c1d, please report this as an issue */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v53, types: [java.lang.StringBuilder] */
        /* JADX WARN: Type inference failed for: r1v0, types: [rrdmyaixwdidvtq.z$b] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v17 */
        /* JADX WARN: Type inference failed for: r1v19, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v21 */
        /* JADX WARN: Type inference failed for: r1v23, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v24 */
        /* JADX WARN: Type inference failed for: r1v25 */
        /* JADX WARN: Type inference failed for: r1v26 */
        /* JADX WARN: Type inference failed for: r1v9 */
        /* JADX WARN: Type inference failed for: r2v223, types: [kotlinx.serialization.json.JsonObjectBuilder] */
        /* JADX WARN: Type inference failed for: r2v261 */
        /* JADX WARN: Type inference failed for: r2v262 */
        /* JADX WARN: Type inference failed for: r4v26, types: [java.lang.StringBuilder] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            b0.i iVar;
            String str;
            b0.i iVar2;
            int i;
            Object objM21constructorimpl;
            b0.i iVar3;
            String str2;
            int i2;
            Object objM21constructorimpl2;
            Bundle bundle;
            b0.d dVarF;
            Object objM21constructorimpl3;
            Throwable thM24exceptionOrNullimpl;
            Throwable thM24exceptionOrNullimpl2;
            JsonObjectBuilder jsonObjectBuilderH;
            JsonElement jsonElement;
            Bundle bundle2;
            String str3;
            b0.d dVarF2;
            b0.i iVar4;
            int i3;
            Object objM21constructorimpl4;
            Throwable thM24exceptionOrNullimpl3;
            int i4;
            String str4;
            b0.i iVar5;
            Throwable thM24exceptionOrNullimpl4;
            Object objM21constructorimpl5;
            b0.i iVar6;
            String str5;
            int i5;
            Object objM21constructorimpl6;
            Bundle bundle3;
            b0.d dVarF3;
            Object objM21constructorimpl7;
            Throwable thM24exceptionOrNullimpl5;
            Throwable thM24exceptionOrNullimpl6;
            JsonObjectBuilder jsonObjectBuilderH2;
            JsonElement jsonElement2;
            Bundle bundle4;
            String str6;
            b0.d dVarF4;
            b0.i iVar7;
            int i6;
            Object objM21constructorimpl8;
            Throwable thM24exceptionOrNullimpl7;
            Throwable thM24exceptionOrNullimpl8;
            JsonObjectBuilder jsonObjectBuilderH3;
            JsonElement jsonElement3;
            Object objM21constructorimpl9;
            Bundle bundle5;
            String str7;
            b0.d dVarF5;
            int i7;
            int i8;
            b0.i iVar8;
            b0.i iVar9;
            Object objM21constructorimpl10;
            Throwable thM24exceptionOrNullimpl9;
            int i9;
            String str8;
            b0.i iVar10;
            Throwable thM24exceptionOrNullimpl10;
            JsonObjectBuilder jsonObjectBuilderH4;
            JsonElement jsonElement4;
            Object objM21constructorimpl11;
            Bundle bundle6;
            String str9;
            b0.d dVarF6;
            int i10;
            b0.i iVar11;
            Object objM21constructorimpl12;
            Throwable thM24exceptionOrNullimpl11;
            Throwable thM24exceptionOrNullimpl12;
            JsonObjectBuilder jsonObjectBuilderH5;
            JsonElement jsonElement5;
            Object objM21constructorimpl13;
            Bundle bundle7;
            String str10;
            b0.d dVarF7;
            int i11;
            b0.i iVar12;
            Object objM21constructorimpl14;
            Throwable thM24exceptionOrNullimpl13;
            Throwable thM24exceptionOrNullimpl14;
            JsonObjectBuilder jsonObjectBuilderH6;
            JsonElement jsonElement6;
            Object objM21constructorimpl15;
            int i12;
            b0.i iVar13;
            Object objM21constructorimpl16;
            Bundle bundle8;
            b0.d dVarF8;
            Object objM21constructorimpl17;
            Throwable thM24exceptionOrNullimpl15;
            ?? r1;
            Throwable thM24exceptionOrNullimpl16;
            JsonObjectBuilder jsonObjectBuilderH7;
            JsonElement jsonElement7;
            ?? r2;
            Throwable thM24exceptionOrNullimpl17;
            JsonElement jsonElement8;
            ?? H;
            Object objM21constructorimpl18;
            ?? r3 = this;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                    try {
                        try {
                            switch (r3.n) {
                                case 0:
                                    ResultKt.throwOnFailure(obj);
                                    iVar2 = (b0.i) r3.o;
                                    int iN = n();
                                    int iL = (iN * (l() + iN)) % m();
                                    Bundle bundle9 = r3.p;
                                    str = "health";
                                    b0.d dVarF9 = b0.i.f(iVar2, "health", CollectionsKt.emptyList());
                                    if (dVarF9 != null) {
                                        iVar2.j().add(dVarF9);
                                    } else {
                                        try {
                                            Result.Companion companion = Result.INSTANCE;
                                            try {
                                                String str11 = "BATTERY_HEALTH_UNKNOWN";
                                                switch (bundle9.getInt("health", -1)) {
                                                    case 2:
                                                        str11 = "BATTERY_HEALTH_GOOD";
                                                        break;
                                                    case 3:
                                                        str11 = "BATTERY_HEALTH_OVERHEAT";
                                                        break;
                                                    case 4:
                                                        str11 = "BATTERY_HEALTH_DEAD";
                                                        break;
                                                    case 5:
                                                        str11 = "BATTERY_HEALTH_OVER_VOLTAGE";
                                                        break;
                                                    case 6:
                                                        str11 = "BATTERY_HEALTH_UNSPECIFIED_FAILURE";
                                                        break;
                                                    case 7:
                                                        str11 = "BATTERY_HEALTH_COLD";
                                                        break;
                                                }
                                                objM21constructorimpl18 = Result.m21constructorimpl(str11);
                                                int iN2 = ((n() + l()) * n()) % m();
                                                k();
                                            } catch (Throwable th) {
                                                Result.Companion companion2 = Result.INSTANCE;
                                                objM21constructorimpl18 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                            }
                                            Throwable thM24exceptionOrNullimpl18 = Result.m24exceptionOrNullimpl(objM21constructorimpl18);
                                            if (thM24exceptionOrNullimpl18 != null) {
                                                throw thM24exceptionOrNullimpl18;
                                            }
                                            iVar = iVar2;
                                            i = 1;
                                            objM21constructorimpl = Result.m21constructorimpl(objM21constructorimpl18);
                                        } catch (Throwable th2) {
                                            th = th2;
                                            iVar = iVar2;
                                            i = 1;
                                            Result.Companion companion3 = Result.INSTANCE;
                                            objM21constructorimpl = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        }
                                        if (Result.m28isSuccessimpl(objM21constructorimpl) && (i != 0 || objM21constructorimpl != null)) {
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
                                                int iN3 = n();
                                                int iL2 = (iN3 * (l() + iN3)) % m();
                                                jsonElement = (JsonElement) objM21constructorimpl;
                                            }
                                            jsonObjectBuilderH.put(str, jsonElement);
                                        }
                                        thM24exceptionOrNullimpl2 = Result.m24exceptionOrNullimpl(objM21constructorimpl);
                                        if (thM24exceptionOrNullimpl2 != null) {
                                            s0.a aVar = s0.a;
                                            aVar.h("Collection of attribute " + str + " failed.", new Object[0]);
                                            aVar.d(thM24exceptionOrNullimpl2);
                                            b0.i.k(iVar2, str, thM24exceptionOrNullimpl2);
                                        }
                                        iVar2 = iVar;
                                    }
                                    bundle = r3.p;
                                    str2 = "level";
                                    dVarF = b0.i.f(iVar2, "level", CollectionsKt.emptyList());
                                    if (dVarF == null) {
                                        try {
                                            Result.Companion companion4 = Result.INSTANCE;
                                            try {
                                                objM21constructorimpl3 = Result.m21constructorimpl(Boxing.boxInt(bundle.getInt("level", 0)));
                                            } catch (Throwable th3) {
                                                Result.Companion companion5 = Result.INSTANCE;
                                                objM21constructorimpl3 = Result.m21constructorimpl(ResultKt.createFailure(th3));
                                            }
                                            thM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl3);
                                            if (thM24exceptionOrNullimpl == null) {
                                                int iN4 = ((n() + l()) * n()) % m();
                                                k();
                                                throw thM24exceptionOrNullimpl;
                                            }
                                            iVar3 = iVar2;
                                            i2 = 1;
                                            objM21constructorimpl2 = Result.m21constructorimpl(objM21constructorimpl3);
                                        } catch (Throwable th4) {
                                            th = th4;
                                            iVar3 = iVar2;
                                            i2 = 1;
                                            Result.Companion companion6 = Result.INSTANCE;
                                            objM21constructorimpl2 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        }
                                        if (Result.m28isSuccessimpl(objM21constructorimpl2) && (i2 != 0 || objM21constructorimpl2 != null)) {
                                            if (objM21constructorimpl2 == null) {
                                                b0.i.h(iVar2).put(str2, JsonNull.INSTANCE);
                                            } else {
                                                if (objM21constructorimpl2 instanceof String) {
                                                    JsonObjectBuilder jsonObjectBuilderH8 = b0.i.h(iVar2);
                                                    int iN5 = n();
                                                    int iL3 = (iN5 * (l() + iN5)) % m();
                                                    JsonElementBuildersKt.put(jsonObjectBuilderH8, str2, (String) objM21constructorimpl2);
                                                } else if (objM21constructorimpl2 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Number) objM21constructorimpl2);
                                                } else if (objM21constructorimpl2 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Boolean) objM21constructorimpl2);
                                                } else {
                                                    if (objM21constructorimpl2 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl2);
                                                    }
                                                    b0.i.h(iVar2).put(str2, (JsonElement) objM21constructorimpl2);
                                                }
                                                int iN6 = ((n() + l()) * n()) % m();
                                                k();
                                            }
                                            int iN7 = n();
                                            int iL4 = (iN7 * (l() + iN7)) % m();
                                        }
                                        int iN8 = n();
                                        int iL5 = (iN8 * (l() + iN8)) % m();
                                        thM24exceptionOrNullimpl4 = Result.m24exceptionOrNullimpl(objM21constructorimpl2);
                                        if (thM24exceptionOrNullimpl4 != null) {
                                            s0.a aVar2 = s0.a;
                                            aVar2.h("Collection of attribute " + str2 + " failed.", new Object[0]);
                                            aVar2.d(thM24exceptionOrNullimpl4);
                                            b0.i.k(iVar2, str2, thM24exceptionOrNullimpl4);
                                            int iN9 = ((n() + l()) * n()) % m();
                                            k();
                                        }
                                        iVar2 = iVar3;
                                        break;
                                    } else {
                                        iVar2.j().add(dVarF);
                                    }
                                    bundle2 = r3.p;
                                    str3 = "plugged";
                                    dVarF2 = b0.i.f(iVar2, "plugged", CollectionsKt.emptyList());
                                    if (dVarF2 == null) {
                                        try {
                                            Result.Companion companion7 = Result.INSTANCE;
                                            try {
                                                i4 = bundle2.getInt("plugged", -1);
                                                str4 = "BATTERY_NOT_PLUGGED";
                                                if (i4 != 0) {
                                                    if (i4 != 1) {
                                                        str4 = "BATTERY_PLUGGED_AC";
                                                    } else if (i4 != 2) {
                                                        str4 = "BATTERY_PLUGGED_USB";
                                                    } else if (i4 != 4) {
                                                        str4 = "BATTERY_PLUGGED_WIRELESS";
                                                    } else if (i4 == 8) {
                                                        str4 = "BATTERY_PLUGGED_DOCK";
                                                    }
                                                }
                                                objM21constructorimpl4 = Result.m21constructorimpl(str4);
                                            } catch (Throwable th5) {
                                                Result.Companion companion8 = Result.INSTANCE;
                                                objM21constructorimpl4 = Result.m21constructorimpl(ResultKt.createFailure(th5));
                                            }
                                            thM24exceptionOrNullimpl3 = Result.m24exceptionOrNullimpl(objM21constructorimpl4);
                                            if (thM24exceptionOrNullimpl3 == null) {
                                                throw thM24exceptionOrNullimpl3;
                                            }
                                            iVar4 = iVar2;
                                            i3 = 1;
                                            objM21constructorimpl5 = Result.m21constructorimpl(objM21constructorimpl4);
                                        } catch (Throwable th6) {
                                            th = th6;
                                            iVar4 = iVar2;
                                            i3 = 1;
                                            Result.Companion companion9 = Result.INSTANCE;
                                            objM21constructorimpl5 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        }
                                        if (Result.m28isSuccessimpl(objM21constructorimpl5) && (i3 != 0 || objM21constructorimpl5 != null)) {
                                            if (objM21constructorimpl5 == null) {
                                                jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                jsonElement2 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl5 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (String) objM21constructorimpl5);
                                            } else if (objM21constructorimpl5 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Number) objM21constructorimpl5);
                                            } else if (objM21constructorimpl5 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Boolean) objM21constructorimpl5);
                                            } else {
                                                if (!(objM21constructorimpl5 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl5);
                                                }
                                                jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                jsonElement2 = (JsonElement) objM21constructorimpl5;
                                            }
                                            jsonObjectBuilderH2.put(str3, jsonElement2);
                                        }
                                        thM24exceptionOrNullimpl6 = Result.m24exceptionOrNullimpl(objM21constructorimpl5);
                                        if (thM24exceptionOrNullimpl6 != null) {
                                            s0.a aVar3 = s0.a;
                                            aVar3.h("Collection of attribute " + str3 + " failed.", new Object[0]);
                                            aVar3.d(thM24exceptionOrNullimpl6);
                                            b0.i.k(iVar2, str3, thM24exceptionOrNullimpl6);
                                        }
                                        iVar5 = iVar4;
                                        break;
                                    } else {
                                        iVar2.j().add(dVarF2);
                                        iVar5 = iVar2;
                                    }
                                    bundle3 = r3.p;
                                    str5 = "present";
                                    dVarF3 = b0.i.f(iVar5, "present", CollectionsKt.emptyList());
                                    if (dVarF3 == null) {
                                        try {
                                            Result.Companion companion10 = Result.INSTANCE;
                                            try {
                                                objM21constructorimpl7 = Result.m21constructorimpl(Boxing.boxBoolean(bundle3.getBoolean("present", false)));
                                            } catch (Throwable th7) {
                                                Result.Companion companion11 = Result.INSTANCE;
                                                objM21constructorimpl7 = Result.m21constructorimpl(ResultKt.createFailure(th7));
                                            }
                                            thM24exceptionOrNullimpl5 = Result.m24exceptionOrNullimpl(objM21constructorimpl7);
                                            if (thM24exceptionOrNullimpl5 != null) {
                                                throw thM24exceptionOrNullimpl5;
                                            }
                                            iVar6 = iVar5;
                                            i5 = 1;
                                            objM21constructorimpl6 = Result.m21constructorimpl(objM21constructorimpl7);
                                        } catch (Throwable th8) {
                                            th = th8;
                                            iVar6 = iVar5;
                                            i5 = 1;
                                            Result.Companion companion12 = Result.INSTANCE;
                                            objM21constructorimpl6 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        }
                                        if (Result.m28isSuccessimpl(objM21constructorimpl6) && (i5 != 0 || objM21constructorimpl6 != null)) {
                                            if (objM21constructorimpl6 == null) {
                                                jsonObjectBuilderH3 = b0.i.h(iVar5);
                                                jsonElement3 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl6 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (String) objM21constructorimpl6);
                                            } else if (objM21constructorimpl6 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (Number) objM21constructorimpl6);
                                            } else if (objM21constructorimpl6 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (Boolean) objM21constructorimpl6);
                                            } else {
                                                if (!(objM21constructorimpl6 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl6);
                                                }
                                                jsonObjectBuilderH3 = b0.i.h(iVar5);
                                                jsonElement3 = (JsonElement) objM21constructorimpl6;
                                            }
                                            jsonObjectBuilderH3.put(str5, jsonElement3);
                                        }
                                        thM24exceptionOrNullimpl8 = Result.m24exceptionOrNullimpl(objM21constructorimpl6);
                                        if (thM24exceptionOrNullimpl8 != null) {
                                            s0.a aVar4 = s0.a;
                                            aVar4.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                                            aVar4.d(thM24exceptionOrNullimpl8);
                                            b0.i.k(iVar5, str5, thM24exceptionOrNullimpl8);
                                        }
                                        break;
                                    } else {
                                        iVar5.j().add(dVarF3);
                                        iVar6 = iVar5;
                                    }
                                    bundle4 = r3.p;
                                    str6 = "scale";
                                    dVarF4 = b0.i.f(iVar6, "scale", CollectionsKt.emptyList());
                                    if (dVarF4 == null) {
                                        try {
                                            Result.Companion companion13 = Result.INSTANCE;
                                            try {
                                                objM21constructorimpl8 = Result.m21constructorimpl(Boxing.boxInt(bundle4.getInt("scale", 0)));
                                                int iN10 = n();
                                                int iL6 = (iN10 * (l() + iN10)) % m();
                                            } catch (Throwable th9) {
                                                Result.Companion companion14 = Result.INSTANCE;
                                                objM21constructorimpl8 = Result.m21constructorimpl(ResultKt.createFailure(th9));
                                                int iN11 = ((n() + l()) * n()) % m();
                                                k();
                                            }
                                            thM24exceptionOrNullimpl7 = Result.m24exceptionOrNullimpl(objM21constructorimpl8);
                                            if (thM24exceptionOrNullimpl7 != null) {
                                                throw thM24exceptionOrNullimpl7;
                                            }
                                            int iN12 = ((n() + l()) * n()) % m();
                                            k();
                                            iVar7 = iVar6;
                                            i6 = 1;
                                            try {
                                                objM21constructorimpl9 = Result.m21constructorimpl(objM21constructorimpl8);
                                            } catch (Throwable th10) {
                                                th = th10;
                                                Result.Companion companion15 = Result.INSTANCE;
                                                objM21constructorimpl9 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                            }
                                            if (Result.m28isSuccessimpl(objM21constructorimpl9) && (i6 != 0 || objM21constructorimpl9 != null)) {
                                                if (objM21constructorimpl9 == null) {
                                                    jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                    jsonElement4 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl9 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) objM21constructorimpl9);
                                                } else if (objM21constructorimpl9 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) objM21constructorimpl9);
                                                } else if (objM21constructorimpl9 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) objM21constructorimpl9);
                                                } else {
                                                    if (objM21constructorimpl9 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl9);
                                                    }
                                                    jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                    jsonElement4 = (JsonElement) objM21constructorimpl9;
                                                }
                                                jsonObjectBuilderH4.put(str6, jsonElement4);
                                            }
                                            thM24exceptionOrNullimpl10 = Result.m24exceptionOrNullimpl(objM21constructorimpl9);
                                            if (thM24exceptionOrNullimpl10 != null) {
                                                s0.a aVar5 = s0.a;
                                                aVar5.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                                aVar5.d(thM24exceptionOrNullimpl10);
                                                b0.i.k(iVar6, str6, thM24exceptionOrNullimpl10);
                                            }
                                            iVar6 = iVar7;
                                        } catch (Throwable th11) {
                                            th = th11;
                                            iVar7 = iVar6;
                                            i6 = 1;
                                        }
                                        Result.Companion companion16 = Result.INSTANCE;
                                        objM21constructorimpl9 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        if (Result.m28isSuccessimpl(objM21constructorimpl9)) {
                                            if (objM21constructorimpl9 == null) {
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonElement4 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl9 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) objM21constructorimpl9);
                                            } else if (objM21constructorimpl9 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) objM21constructorimpl9);
                                            } else if (objM21constructorimpl9 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) objM21constructorimpl9);
                                            } else {
                                                if (objM21constructorimpl9 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl9);
                                                }
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonElement4 = (JsonElement) objM21constructorimpl9;
                                            }
                                            jsonObjectBuilderH4.put(str6, jsonElement4);
                                        }
                                        thM24exceptionOrNullimpl10 = Result.m24exceptionOrNullimpl(objM21constructorimpl9);
                                        if (thM24exceptionOrNullimpl10 != null) {
                                            s0.a aVar6 = s0.a;
                                            aVar6.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                            aVar6.d(thM24exceptionOrNullimpl10);
                                            b0.i.k(iVar6, str6, thM24exceptionOrNullimpl10);
                                        }
                                        iVar6 = iVar7;
                                        break;
                                    } else {
                                        iVar6.j().add(dVarF4);
                                    }
                                    bundle5 = r3.p;
                                    str7 = "status";
                                    dVarF5 = b0.i.f(iVar6, "status", CollectionsKt.emptyList());
                                    if (dVarF5 == null) {
                                        try {
                                            Result.Companion companion17 = Result.INSTANCE;
                                            try {
                                                i9 = bundle5.getInt("status", -1);
                                                str8 = "BATTERY_STATUS_UNKNOWN";
                                                i7 = 1;
                                                if (i9 != 1) {
                                                    if (i9 == 2) {
                                                        str8 = "BATTERY_STATUS_CHARGING";
                                                    } else if (i9 == 3) {
                                                        str8 = "BATTERY_STATUS_DISCHARGING";
                                                    } else if (i9 == 4) {
                                                        str8 = "BATTERY_STATUS_NOT_CHARGING";
                                                    } else if (i9 == 5) {
                                                        str8 = "BATTERY_STATUS_FULL";
                                                    }
                                                }
                                                try {
                                                    objM21constructorimpl10 = Result.m21constructorimpl(str8);
                                                    break;
                                                } catch (Throwable th12) {
                                                    th = th12;
                                                    try {
                                                        Result.Companion companion18 = Result.INSTANCE;
                                                        objM21constructorimpl10 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                                    } catch (Throwable th13) {
                                                        th = th13;
                                                        i8 = i7;
                                                        iVar8 = iVar6;
                                                        iVar9 = iVar8;
                                                    }
                                                }
                                            } catch (Throwable th14) {
                                                th = th14;
                                                i7 = 1;
                                            }
                                            thM24exceptionOrNullimpl9 = Result.m24exceptionOrNullimpl(objM21constructorimpl10);
                                            if (thM24exceptionOrNullimpl9 != null) {
                                                throw thM24exceptionOrNullimpl9;
                                            }
                                            i8 = i7;
                                            iVar8 = iVar6;
                                            iVar9 = iVar8;
                                            try {
                                                objM21constructorimpl11 = Result.m21constructorimpl(objM21constructorimpl10);
                                            } catch (Throwable th15) {
                                                th = th15;
                                                Result.Companion companion19 = Result.INSTANCE;
                                                objM21constructorimpl11 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                            }
                                            if (Result.m28isSuccessimpl(objM21constructorimpl11) && (i8 != 0 || objM21constructorimpl11 != null)) {
                                                if (objM21constructorimpl11 == null) {
                                                    jsonObjectBuilderH5 = b0.i.h(iVar8);
                                                    jsonElement5 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl11 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (String) objM21constructorimpl11);
                                                } else if (objM21constructorimpl11 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Number) objM21constructorimpl11);
                                                } else if (objM21constructorimpl11 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Boolean) objM21constructorimpl11);
                                                } else {
                                                    if (!(objM21constructorimpl11 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl11);
                                                    }
                                                    jsonObjectBuilderH5 = b0.i.h(iVar8);
                                                    jsonElement5 = (JsonElement) objM21constructorimpl11;
                                                }
                                                jsonObjectBuilderH5.put(str7, jsonElement5);
                                            }
                                            thM24exceptionOrNullimpl12 = Result.m24exceptionOrNullimpl(objM21constructorimpl11);
                                            if (thM24exceptionOrNullimpl12 != null) {
                                                s0.a aVar7 = s0.a;
                                                aVar7.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                                aVar7.d(thM24exceptionOrNullimpl12);
                                                b0.i.k(iVar8, str7, thM24exceptionOrNullimpl12);
                                            }
                                            iVar10 = iVar9;
                                        } catch (Throwable th16) {
                                            th = th16;
                                            i7 = 1;
                                        }
                                        break;
                                    } else {
                                        iVar6.j().add(dVarF5);
                                        int iN13 = n();
                                        int iL7 = (iN13 * (l() + iN13)) % m();
                                        iVar10 = iVar6;
                                        i7 = 1;
                                    }
                                    bundle6 = r3.p;
                                    str9 = "technology";
                                    dVarF6 = b0.i.f(iVar10, "technology", CollectionsKt.emptyList());
                                    if (dVarF6 == null) {
                                        try {
                                            Result.Companion companion20 = Result.INSTANCE;
                                            try {
                                                objM21constructorimpl12 = Result.m21constructorimpl(bundle6.getString("technology", null));
                                            } catch (Throwable th17) {
                                                Result.Companion companion21 = Result.INSTANCE;
                                                objM21constructorimpl12 = Result.m21constructorimpl(ResultKt.createFailure(th17));
                                            }
                                            thM24exceptionOrNullimpl11 = Result.m24exceptionOrNullimpl(objM21constructorimpl12);
                                            if (thM24exceptionOrNullimpl11 != null) {
                                                throw thM24exceptionOrNullimpl11;
                                            }
                                            i10 = i7;
                                            iVar11 = iVar10;
                                            try {
                                                objM21constructorimpl13 = Result.m21constructorimpl(objM21constructorimpl12);
                                            } catch (Throwable th18) {
                                                th = th18;
                                                Result.Companion companion22 = Result.INSTANCE;
                                                objM21constructorimpl13 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                            }
                                            if (Result.m28isSuccessimpl(objM21constructorimpl13) && (i10 != 0 || objM21constructorimpl13 != null)) {
                                                if (objM21constructorimpl13 == null) {
                                                    jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                    jsonElement6 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl13 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) objM21constructorimpl13);
                                                } else if (objM21constructorimpl13 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) objM21constructorimpl13);
                                                } else if (objM21constructorimpl13 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) objM21constructorimpl13);
                                                } else {
                                                    if (objM21constructorimpl13 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl13);
                                                    }
                                                    jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                    jsonElement6 = (JsonElement) objM21constructorimpl13;
                                                }
                                                jsonObjectBuilderH6.put(str9, jsonElement6);
                                            }
                                            thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                            if (thM24exceptionOrNullimpl14 != null) {
                                                s0.a aVar8 = s0.a;
                                                aVar8.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                                aVar8.d(thM24exceptionOrNullimpl14);
                                                b0.i.k(iVar10, str9, thM24exceptionOrNullimpl14);
                                            }
                                            iVar10 = iVar11;
                                        } catch (Throwable th19) {
                                            th = th19;
                                            i10 = i7;
                                            iVar11 = iVar10;
                                        }
                                        Result.Companion companion23 = Result.INSTANCE;
                                        objM21constructorimpl13 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        if (Result.m28isSuccessimpl(objM21constructorimpl13)) {
                                            if (objM21constructorimpl13 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl13 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) objM21constructorimpl13);
                                            } else {
                                                if (objM21constructorimpl13 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl13);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = (JsonElement) objM21constructorimpl13;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonElement6);
                                        }
                                        thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                        if (thM24exceptionOrNullimpl14 != null) {
                                            s0.a aVar9 = s0.a;
                                            aVar9.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar9.d(thM24exceptionOrNullimpl14);
                                            b0.i.k(iVar10, str9, thM24exceptionOrNullimpl14);
                                        }
                                        iVar10 = iVar11;
                                        break;
                                    } else {
                                        iVar10.j().add(dVarF6);
                                    }
                                    bundle7 = r3.p;
                                    str10 = "temperature";
                                    dVarF7 = b0.i.f(iVar10, "temperature", CollectionsKt.emptyList());
                                    if (dVarF7 == null) {
                                        try {
                                            Result.Companion companion24 = Result.INSTANCE;
                                            try {
                                                objM21constructorimpl14 = Result.m21constructorimpl(Boxing.boxInt(bundle7.getInt("temperature", 0)));
                                            } catch (Throwable th20) {
                                                Result.Companion companion25 = Result.INSTANCE;
                                                objM21constructorimpl14 = Result.m21constructorimpl(ResultKt.createFailure(th20));
                                            }
                                            thM24exceptionOrNullimpl13 = Result.m24exceptionOrNullimpl(objM21constructorimpl14);
                                            if (thM24exceptionOrNullimpl13 != null) {
                                                throw thM24exceptionOrNullimpl13;
                                            }
                                            i11 = i7;
                                            iVar12 = iVar10;
                                            try {
                                                objM21constructorimpl15 = Result.m21constructorimpl(objM21constructorimpl14);
                                            } catch (Throwable th21) {
                                                th = th21;
                                                Result.Companion companion26 = Result.INSTANCE;
                                                objM21constructorimpl15 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                            }
                                            if (Result.m28isSuccessimpl(objM21constructorimpl15) && (i11 != 0 || objM21constructorimpl15 != null)) {
                                                if (objM21constructorimpl15 == null) {
                                                    jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                    jsonElement7 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl15 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) objM21constructorimpl15);
                                                } else if (objM21constructorimpl15 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) objM21constructorimpl15);
                                                } else if (objM21constructorimpl15 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) objM21constructorimpl15);
                                                } else {
                                                    if (objM21constructorimpl15 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                    }
                                                    jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                    jsonElement7 = (JsonElement) objM21constructorimpl15;
                                                }
                                                jsonObjectBuilderH7.put(str10, jsonElement7);
                                            }
                                            thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                            if (thM24exceptionOrNullimpl16 != null) {
                                                s0.a aVar10 = s0.a;
                                                aVar10.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                                aVar10.d(thM24exceptionOrNullimpl16);
                                                b0.i.k(iVar10, str10, thM24exceptionOrNullimpl16);
                                            }
                                            iVar10 = iVar12;
                                        } catch (Throwable th22) {
                                            th = th22;
                                            i11 = i7;
                                            iVar12 = iVar10;
                                        }
                                        Result.Companion companion27 = Result.INSTANCE;
                                        objM21constructorimpl15 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                            if (objM21constructorimpl15 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl15 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) objM21constructorimpl15);
                                            } else {
                                                if (objM21constructorimpl15 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = (JsonElement) objM21constructorimpl15;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonElement7);
                                        }
                                        thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                        if (thM24exceptionOrNullimpl16 != null) {
                                            s0.a aVar11 = s0.a;
                                            aVar11.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar11.d(thM24exceptionOrNullimpl16);
                                            b0.i.k(iVar10, str10, thM24exceptionOrNullimpl16);
                                        }
                                        iVar10 = iVar12;
                                        break;
                                    } else {
                                        iVar10.j().add(dVarF7);
                                    }
                                    bundle8 = r3.p;
                                    dVarF8 = b0.i.f(iVar10, "voltage", CollectionsKt.emptyList());
                                    if (dVarF8 == null) {
                                        try {
                                            Result.Companion companion28 = Result.INSTANCE;
                                            try {
                                                objM21constructorimpl17 = Result.m21constructorimpl(Boxing.boxInt(bundle8.getInt("voltage", 0)));
                                            } catch (Throwable th23) {
                                                Result.Companion companion29 = Result.INSTANCE;
                                                objM21constructorimpl17 = Result.m21constructorimpl(ResultKt.createFailure(th23));
                                            }
                                            thM24exceptionOrNullimpl15 = Result.m24exceptionOrNullimpl(objM21constructorimpl17);
                                            if (thM24exceptionOrNullimpl15 != null) {
                                                throw thM24exceptionOrNullimpl15;
                                            }
                                            r1 = "voltage";
                                            i12 = i7;
                                            iVar13 = iVar10;
                                            objM21constructorimpl16 = Result.m21constructorimpl(objM21constructorimpl17);
                                            r2 = r1;
                                        } catch (Throwable th24) {
                                            th = th24;
                                            r3 = "voltage";
                                            i12 = i7;
                                            iVar13 = iVar10;
                                            Result.Companion companion30 = Result.INSTANCE;
                                            objM21constructorimpl16 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                            r2 = r3;
                                        }
                                        if (Result.m28isSuccessimpl(objM21constructorimpl16) && (i12 != 0 || objM21constructorimpl16 != null)) {
                                            if (objM21constructorimpl16 == null) {
                                                JsonObjectBuilder jsonObjectBuilderH9 = b0.i.h(iVar13);
                                                jsonElement8 = JsonNull.INSTANCE;
                                                H = jsonObjectBuilderH9;
                                            } else if (objM21constructorimpl16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) objM21constructorimpl16);
                                            } else if (objM21constructorimpl16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) objM21constructorimpl16);
                                            } else if (objM21constructorimpl16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) objM21constructorimpl16);
                                            } else {
                                                if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                                                }
                                                jsonElement8 = (JsonElement) objM21constructorimpl16;
                                                H = b0.i.h(iVar13);
                                            }
                                            H.put(r2, jsonElement8);
                                        }
                                        thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                                        if (thM24exceptionOrNullimpl17 != null) {
                                            int iN14 = ((n() + l()) * n()) % m();
                                            k();
                                            s0.a aVar12 = s0.a;
                                            aVar12.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                            aVar12.d(thM24exceptionOrNullimpl17);
                                            b0.i.k(iVar13, r2, thM24exceptionOrNullimpl17);
                                        }
                                        break;
                                    } else {
                                        iVar10.j().add(dVarF8);
                                    }
                                    return Unit.INSTANCE;
                                case 1:
                                    i = r3.m;
                                    Throwable th25 = (Throwable) r3.l;
                                    iVar2 = (b0.i) r3.k;
                                    str = (String) r3.j;
                                    iVar = (b0.i) r3.o;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        objM21constructorimpl18 = Result.m21constructorimpl(obj);
                                        break;
                                    } catch (Throwable th26) {
                                        Result.Companion companion31 = Result.INSTANCE;
                                        objM21constructorimpl18 = Result.m21constructorimpl(ResultKt.createFailure(th26));
                                    }
                                    Throwable thM24exceptionOrNullimpl19 = Result.m24exceptionOrNullimpl(objM21constructorimpl18);
                                    if (thM24exceptionOrNullimpl19 != null) {
                                        s0.a aVar13 = s0.a;
                                        aVar13.h("Fallback for attribute " + str + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                        aVar13.d(thM24exceptionOrNullimpl19);
                                        throw th25;
                                    }
                                    objM21constructorimpl = Result.m21constructorimpl(objM21constructorimpl18);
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
                                            int iN15 = n();
                                            int iL8 = (iN15 * (l() + iN15)) % m();
                                            jsonElement = (JsonElement) objM21constructorimpl;
                                        }
                                        jsonObjectBuilderH.put(str, jsonElement);
                                    }
                                    thM24exceptionOrNullimpl2 = Result.m24exceptionOrNullimpl(objM21constructorimpl);
                                    if (thM24exceptionOrNullimpl2 != null) {
                                        s0.a aVar14 = s0.a;
                                        aVar14.h("Collection of attribute " + str + " failed.", new Object[0]);
                                        aVar14.d(thM24exceptionOrNullimpl2);
                                        b0.i.k(iVar2, str, thM24exceptionOrNullimpl2);
                                    }
                                    iVar2 = iVar;
                                    bundle = r3.p;
                                    str2 = "level";
                                    dVarF = b0.i.f(iVar2, "level", CollectionsKt.emptyList());
                                    if (dVarF == null) {
                                        iVar2.j().add(dVarF);
                                    } else {
                                        Result.Companion companion32 = Result.INSTANCE;
                                        objM21constructorimpl3 = Result.m21constructorimpl(Boxing.boxInt(bundle.getInt("level", 0)));
                                        thM24exceptionOrNullimpl = Result.m24exceptionOrNullimpl(objM21constructorimpl3);
                                        if (thM24exceptionOrNullimpl == null) {
                                            int iN16 = ((n() + l()) * n()) % m();
                                            k();
                                            throw thM24exceptionOrNullimpl;
                                        }
                                        iVar3 = iVar2;
                                        i2 = 1;
                                        objM21constructorimpl2 = Result.m21constructorimpl(objM21constructorimpl3);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl2)) {
                                            if (objM21constructorimpl2 == null) {
                                                b0.i.h(iVar2).put(str2, JsonNull.INSTANCE);
                                            } else {
                                                if (objM21constructorimpl2 instanceof String) {
                                                    JsonObjectBuilder jsonObjectBuilderH10 = b0.i.h(iVar2);
                                                    int iN17 = n();
                                                    int iL9 = (iN17 * (l() + iN17)) % m();
                                                    JsonElementBuildersKt.put(jsonObjectBuilderH10, str2, (String) objM21constructorimpl2);
                                                } else if (objM21constructorimpl2 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Number) objM21constructorimpl2);
                                                } else if (objM21constructorimpl2 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Boolean) objM21constructorimpl2);
                                                } else {
                                                    if (objM21constructorimpl2 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl2);
                                                    }
                                                    b0.i.h(iVar2).put(str2, (JsonElement) objM21constructorimpl2);
                                                }
                                                int iN18 = ((n() + l()) * n()) % m();
                                                k();
                                            }
                                            int iN19 = n();
                                            int iL10 = (iN19 * (l() + iN19)) % m();
                                        }
                                        int iN20 = n();
                                        int iL11 = (iN20 * (l() + iN20)) % m();
                                        thM24exceptionOrNullimpl4 = Result.m24exceptionOrNullimpl(objM21constructorimpl2);
                                        if (thM24exceptionOrNullimpl4 != null) {
                                            s0.a aVar15 = s0.a;
                                            aVar15.h("Collection of attribute " + str2 + " failed.", new Object[0]);
                                            aVar15.d(thM24exceptionOrNullimpl4);
                                            b0.i.k(iVar2, str2, thM24exceptionOrNullimpl4);
                                            int iN21 = ((n() + l()) * n()) % m();
                                            k();
                                        }
                                        iVar2 = iVar3;
                                    }
                                    bundle2 = r3.p;
                                    str3 = "plugged";
                                    dVarF2 = b0.i.f(iVar2, "plugged", CollectionsKt.emptyList());
                                    if (dVarF2 == null) {
                                        iVar2.j().add(dVarF2);
                                        iVar5 = iVar2;
                                    } else {
                                        Result.Companion companion33 = Result.INSTANCE;
                                        i4 = bundle2.getInt("plugged", -1);
                                        str4 = "BATTERY_NOT_PLUGGED";
                                        if (i4 != 0) {
                                            if (i4 != 1) {
                                                str4 = "BATTERY_PLUGGED_AC";
                                            } else if (i4 != 2) {
                                                str4 = "BATTERY_PLUGGED_USB";
                                            } else if (i4 != 4) {
                                                str4 = "BATTERY_PLUGGED_WIRELESS";
                                            } else if (i4 == 8) {
                                                str4 = "BATTERY_PLUGGED_DOCK";
                                            }
                                        }
                                        objM21constructorimpl4 = Result.m21constructorimpl(str4);
                                        thM24exceptionOrNullimpl3 = Result.m24exceptionOrNullimpl(objM21constructorimpl4);
                                        if (thM24exceptionOrNullimpl3 == null) {
                                            throw thM24exceptionOrNullimpl3;
                                        }
                                        iVar4 = iVar2;
                                        i3 = 1;
                                        objM21constructorimpl5 = Result.m21constructorimpl(objM21constructorimpl4);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl5)) {
                                            if (objM21constructorimpl5 == null) {
                                                jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                jsonElement2 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl5 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (String) objM21constructorimpl5);
                                            } else if (objM21constructorimpl5 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Number) objM21constructorimpl5);
                                            } else if (objM21constructorimpl5 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Boolean) objM21constructorimpl5);
                                            } else {
                                                if (!(objM21constructorimpl5 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl5);
                                                }
                                                jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                jsonElement2 = (JsonElement) objM21constructorimpl5;
                                            }
                                            jsonObjectBuilderH2.put(str3, jsonElement2);
                                        }
                                        thM24exceptionOrNullimpl6 = Result.m24exceptionOrNullimpl(objM21constructorimpl5);
                                        if (thM24exceptionOrNullimpl6 != null) {
                                            s0.a aVar16 = s0.a;
                                            aVar16.h("Collection of attribute " + str3 + " failed.", new Object[0]);
                                            aVar16.d(thM24exceptionOrNullimpl6);
                                            b0.i.k(iVar2, str3, thM24exceptionOrNullimpl6);
                                        }
                                        iVar5 = iVar4;
                                    }
                                    bundle3 = r3.p;
                                    str5 = "present";
                                    dVarF3 = b0.i.f(iVar5, "present", CollectionsKt.emptyList());
                                    if (dVarF3 == null) {
                                        iVar5.j().add(dVarF3);
                                        iVar6 = iVar5;
                                    } else {
                                        Result.Companion companion110 = Result.INSTANCE;
                                        objM21constructorimpl7 = Result.m21constructorimpl(Boxing.boxBoolean(bundle3.getBoolean("present", false)));
                                        thM24exceptionOrNullimpl5 = Result.m24exceptionOrNullimpl(objM21constructorimpl7);
                                        if (thM24exceptionOrNullimpl5 != null) {
                                            throw thM24exceptionOrNullimpl5;
                                        }
                                        iVar6 = iVar5;
                                        i5 = 1;
                                        objM21constructorimpl6 = Result.m21constructorimpl(objM21constructorimpl7);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl6)) {
                                            if (objM21constructorimpl6 == null) {
                                                jsonObjectBuilderH3 = b0.i.h(iVar5);
                                                jsonElement3 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl6 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (String) objM21constructorimpl6);
                                            } else if (objM21constructorimpl6 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (Number) objM21constructorimpl6);
                                            } else if (objM21constructorimpl6 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (Boolean) objM21constructorimpl6);
                                            } else {
                                                if (!(objM21constructorimpl6 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl6);
                                                }
                                                jsonObjectBuilderH3 = b0.i.h(iVar5);
                                                jsonElement3 = (JsonElement) objM21constructorimpl6;
                                            }
                                            jsonObjectBuilderH3.put(str5, jsonElement3);
                                        }
                                        thM24exceptionOrNullimpl8 = Result.m24exceptionOrNullimpl(objM21constructorimpl6);
                                        if (thM24exceptionOrNullimpl8 != null) {
                                            s0.a aVar17 = s0.a;
                                            aVar17.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                                            aVar17.d(thM24exceptionOrNullimpl8);
                                            b0.i.k(iVar5, str5, thM24exceptionOrNullimpl8);
                                        }
                                    }
                                    bundle4 = r3.p;
                                    str6 = "scale";
                                    dVarF4 = b0.i.f(iVar6, "scale", CollectionsKt.emptyList());
                                    if (dVarF4 == null) {
                                        iVar6.j().add(dVarF4);
                                    } else {
                                        Result.Companion companion111 = Result.INSTANCE;
                                        objM21constructorimpl8 = Result.m21constructorimpl(Boxing.boxInt(bundle4.getInt("scale", 0)));
                                        int iN110 = n();
                                        int iL12 = (iN110 * (l() + iN110)) % m();
                                        thM24exceptionOrNullimpl7 = Result.m24exceptionOrNullimpl(objM21constructorimpl8);
                                        if (thM24exceptionOrNullimpl7 != null) {
                                            throw thM24exceptionOrNullimpl7;
                                        }
                                        int iN111 = ((n() + l()) * n()) % m();
                                        k();
                                        iVar7 = iVar6;
                                        i6 = 1;
                                        objM21constructorimpl9 = Result.m21constructorimpl(objM21constructorimpl8);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl9)) {
                                            if (objM21constructorimpl9 == null) {
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonElement4 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl9 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) objM21constructorimpl9);
                                            } else if (objM21constructorimpl9 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) objM21constructorimpl9);
                                            } else if (objM21constructorimpl9 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) objM21constructorimpl9);
                                            } else {
                                                if (objM21constructorimpl9 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl9);
                                                }
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonElement4 = (JsonElement) objM21constructorimpl9;
                                            }
                                            jsonObjectBuilderH4.put(str6, jsonElement4);
                                        }
                                        thM24exceptionOrNullimpl10 = Result.m24exceptionOrNullimpl(objM21constructorimpl9);
                                        if (thM24exceptionOrNullimpl10 != null) {
                                            s0.a aVar18 = s0.a;
                                            aVar18.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                            aVar18.d(thM24exceptionOrNullimpl10);
                                            b0.i.k(iVar6, str6, thM24exceptionOrNullimpl10);
                                        }
                                        iVar6 = iVar7;
                                        Result.Companion companion112 = Result.INSTANCE;
                                        objM21constructorimpl9 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        if (Result.m28isSuccessimpl(objM21constructorimpl9)) {
                                            if (objM21constructorimpl9 == null) {
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonElement4 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl9 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) objM21constructorimpl9);
                                            } else if (objM21constructorimpl9 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) objM21constructorimpl9);
                                            } else if (objM21constructorimpl9 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) objM21constructorimpl9);
                                            } else {
                                                if (objM21constructorimpl9 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl9);
                                                }
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonElement4 = (JsonElement) objM21constructorimpl9;
                                            }
                                            jsonObjectBuilderH4.put(str6, jsonElement4);
                                        }
                                        thM24exceptionOrNullimpl10 = Result.m24exceptionOrNullimpl(objM21constructorimpl9);
                                        if (thM24exceptionOrNullimpl10 != null) {
                                            s0.a aVar19 = s0.a;
                                            aVar19.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                            aVar19.d(thM24exceptionOrNullimpl10);
                                            b0.i.k(iVar6, str6, thM24exceptionOrNullimpl10);
                                        }
                                        iVar6 = iVar7;
                                    }
                                    bundle5 = r3.p;
                                    str7 = "status";
                                    dVarF5 = b0.i.f(iVar6, "status", CollectionsKt.emptyList());
                                    if (dVarF5 == null) {
                                        iVar6.j().add(dVarF5);
                                        int iN112 = n();
                                        int iL13 = (iN112 * (l() + iN112)) % m();
                                        iVar10 = iVar6;
                                        i7 = 1;
                                    } else {
                                        Result.Companion companion113 = Result.INSTANCE;
                                        i9 = bundle5.getInt("status", -1);
                                        str8 = "BATTERY_STATUS_UNKNOWN";
                                        i7 = 1;
                                        if (i9 != 1) {
                                            if (i9 == 2) {
                                                str8 = "BATTERY_STATUS_CHARGING";
                                            } else if (i9 == 3) {
                                                str8 = "BATTERY_STATUS_DISCHARGING";
                                            } else if (i9 == 4) {
                                                str8 = "BATTERY_STATUS_NOT_CHARGING";
                                            } else if (i9 == 5) {
                                                str8 = "BATTERY_STATUS_FULL";
                                            }
                                        }
                                        objM21constructorimpl10 = Result.m21constructorimpl(str8);
                                        thM24exceptionOrNullimpl9 = Result.m24exceptionOrNullimpl(objM21constructorimpl10);
                                        if (thM24exceptionOrNullimpl9 != null) {
                                            throw thM24exceptionOrNullimpl9;
                                        }
                                        i8 = i7;
                                        iVar8 = iVar6;
                                        iVar9 = iVar8;
                                        objM21constructorimpl11 = Result.m21constructorimpl(objM21constructorimpl10);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl11)) {
                                            if (objM21constructorimpl11 == null) {
                                                jsonObjectBuilderH5 = b0.i.h(iVar8);
                                                jsonElement5 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl11 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (String) objM21constructorimpl11);
                                            } else if (objM21constructorimpl11 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Number) objM21constructorimpl11);
                                            } else if (objM21constructorimpl11 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Boolean) objM21constructorimpl11);
                                            } else {
                                                if (!(objM21constructorimpl11 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl11);
                                                }
                                                jsonObjectBuilderH5 = b0.i.h(iVar8);
                                                jsonElement5 = (JsonElement) objM21constructorimpl11;
                                            }
                                            jsonObjectBuilderH5.put(str7, jsonElement5);
                                        }
                                        thM24exceptionOrNullimpl12 = Result.m24exceptionOrNullimpl(objM21constructorimpl11);
                                        if (thM24exceptionOrNullimpl12 != null) {
                                            s0.a aVar20 = s0.a;
                                            aVar20.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                            aVar20.d(thM24exceptionOrNullimpl12);
                                            b0.i.k(iVar8, str7, thM24exceptionOrNullimpl12);
                                        }
                                        iVar10 = iVar9;
                                    }
                                    bundle6 = r3.p;
                                    str9 = "technology";
                                    dVarF6 = b0.i.f(iVar10, "technology", CollectionsKt.emptyList());
                                    if (dVarF6 == null) {
                                        iVar10.j().add(dVarF6);
                                    } else {
                                        Result.Companion companion210 = Result.INSTANCE;
                                        objM21constructorimpl12 = Result.m21constructorimpl(bundle6.getString("technology", null));
                                        thM24exceptionOrNullimpl11 = Result.m24exceptionOrNullimpl(objM21constructorimpl12);
                                        if (thM24exceptionOrNullimpl11 != null) {
                                            throw thM24exceptionOrNullimpl11;
                                        }
                                        i10 = i7;
                                        iVar11 = iVar10;
                                        objM21constructorimpl13 = Result.m21constructorimpl(objM21constructorimpl12);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl13)) {
                                            if (objM21constructorimpl13 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl13 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) objM21constructorimpl13);
                                            } else {
                                                if (objM21constructorimpl13 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl13);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = (JsonElement) objM21constructorimpl13;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonElement6);
                                        }
                                        thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                        if (thM24exceptionOrNullimpl14 != null) {
                                            s0.a aVar21 = s0.a;
                                            aVar21.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar21.d(thM24exceptionOrNullimpl14);
                                            b0.i.k(iVar10, str9, thM24exceptionOrNullimpl14);
                                        }
                                        iVar10 = iVar11;
                                        Result.Companion companion211 = Result.INSTANCE;
                                        objM21constructorimpl13 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        if (Result.m28isSuccessimpl(objM21constructorimpl13)) {
                                            if (objM21constructorimpl13 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl13 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) objM21constructorimpl13);
                                            } else {
                                                if (objM21constructorimpl13 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl13);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = (JsonElement) objM21constructorimpl13;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonElement6);
                                        }
                                        thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                        if (thM24exceptionOrNullimpl14 != null) {
                                            s0.a aVar22 = s0.a;
                                            aVar22.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar22.d(thM24exceptionOrNullimpl14);
                                            b0.i.k(iVar10, str9, thM24exceptionOrNullimpl14);
                                        }
                                        iVar10 = iVar11;
                                    }
                                    bundle7 = r3.p;
                                    str10 = "temperature";
                                    dVarF7 = b0.i.f(iVar10, "temperature", CollectionsKt.emptyList());
                                    if (dVarF7 == null) {
                                        iVar10.j().add(dVarF7);
                                    } else {
                                        Result.Companion companion212 = Result.INSTANCE;
                                        objM21constructorimpl14 = Result.m21constructorimpl(Boxing.boxInt(bundle7.getInt("temperature", 0)));
                                        thM24exceptionOrNullimpl13 = Result.m24exceptionOrNullimpl(objM21constructorimpl14);
                                        if (thM24exceptionOrNullimpl13 != null) {
                                            throw thM24exceptionOrNullimpl13;
                                        }
                                        i11 = i7;
                                        iVar12 = iVar10;
                                        objM21constructorimpl15 = Result.m21constructorimpl(objM21constructorimpl14);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                            if (objM21constructorimpl15 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl15 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) objM21constructorimpl15);
                                            } else {
                                                if (objM21constructorimpl15 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = (JsonElement) objM21constructorimpl15;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonElement7);
                                        }
                                        thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                        if (thM24exceptionOrNullimpl16 != null) {
                                            s0.a aVar110 = s0.a;
                                            aVar110.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar110.d(thM24exceptionOrNullimpl16);
                                            b0.i.k(iVar10, str10, thM24exceptionOrNullimpl16);
                                        }
                                        iVar10 = iVar12;
                                        Result.Companion companion213 = Result.INSTANCE;
                                        objM21constructorimpl15 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                            if (objM21constructorimpl15 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl15 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) objM21constructorimpl15);
                                            } else {
                                                if (objM21constructorimpl15 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = (JsonElement) objM21constructorimpl15;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonElement7);
                                        }
                                        thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                        if (thM24exceptionOrNullimpl16 != null) {
                                            s0.a aVar111 = s0.a;
                                            aVar111.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar111.d(thM24exceptionOrNullimpl16);
                                            b0.i.k(iVar10, str10, thM24exceptionOrNullimpl16);
                                        }
                                        iVar10 = iVar12;
                                    }
                                    bundle8 = r3.p;
                                    dVarF8 = b0.i.f(iVar10, "voltage", CollectionsKt.emptyList());
                                    if (dVarF8 == null) {
                                        iVar10.j().add(dVarF8);
                                    } else {
                                        Result.Companion companion214 = Result.INSTANCE;
                                        objM21constructorimpl17 = Result.m21constructorimpl(Boxing.boxInt(bundle8.getInt("voltage", 0)));
                                        thM24exceptionOrNullimpl15 = Result.m24exceptionOrNullimpl(objM21constructorimpl17);
                                        if (thM24exceptionOrNullimpl15 != null) {
                                            throw thM24exceptionOrNullimpl15;
                                        }
                                        r1 = "voltage";
                                        i12 = i7;
                                        iVar13 = iVar10;
                                        objM21constructorimpl16 = Result.m21constructorimpl(objM21constructorimpl17);
                                        r2 = r1;
                                        if (Result.m28isSuccessimpl(objM21constructorimpl16)) {
                                            if (objM21constructorimpl16 == null) {
                                                JsonObjectBuilder jsonObjectBuilderH11 = b0.i.h(iVar13);
                                                jsonElement8 = JsonNull.INSTANCE;
                                                H = jsonObjectBuilderH11;
                                            } else if (objM21constructorimpl16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) objM21constructorimpl16);
                                            } else if (objM21constructorimpl16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) objM21constructorimpl16);
                                            } else if (objM21constructorimpl16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) objM21constructorimpl16);
                                            } else {
                                                if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                                                }
                                                jsonElement8 = (JsonElement) objM21constructorimpl16;
                                                H = b0.i.h(iVar13);
                                            }
                                            H.put(r2, jsonElement8);
                                        }
                                        thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                                        if (thM24exceptionOrNullimpl17 != null) {
                                            int iN113 = ((n() + l()) * n()) % m();
                                            k();
                                            s0.a aVar112 = s0.a;
                                            aVar112.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                            aVar112.d(thM24exceptionOrNullimpl17);
                                            b0.i.k(iVar13, r2, thM24exceptionOrNullimpl17);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                case 2:
                                    i2 = r3.m;
                                    Throwable th27 = (Throwable) r3.l;
                                    iVar2 = (b0.i) r3.k;
                                    str2 = (String) r3.j;
                                    iVar3 = (b0.i) r3.o;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        objM21constructorimpl3 = Result.m21constructorimpl(obj);
                                        break;
                                    } catch (Throwable th28) {
                                        Result.Companion companion34 = Result.INSTANCE;
                                        objM21constructorimpl3 = Result.m21constructorimpl(ResultKt.createFailure(th28));
                                    }
                                    Throwable thM24exceptionOrNullimpl20 = Result.m24exceptionOrNullimpl(objM21constructorimpl3);
                                    if (thM24exceptionOrNullimpl20 != null) {
                                        s0.a aVar23 = s0.a;
                                        aVar23.h("Fallback for attribute " + str2 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                        aVar23.d(thM24exceptionOrNullimpl20);
                                        throw th27;
                                    }
                                    objM21constructorimpl2 = Result.m21constructorimpl(objM21constructorimpl3);
                                    if (Result.m28isSuccessimpl(objM21constructorimpl2)) {
                                        if (objM21constructorimpl2 == null) {
                                            b0.i.h(iVar2).put(str2, JsonNull.INSTANCE);
                                        } else {
                                            if (objM21constructorimpl2 instanceof String) {
                                                JsonObjectBuilder jsonObjectBuilderH12 = b0.i.h(iVar2);
                                                int iN114 = n();
                                                int iL14 = (iN114 * (l() + iN114)) % m();
                                                JsonElementBuildersKt.put(jsonObjectBuilderH12, str2, (String) objM21constructorimpl2);
                                            } else if (objM21constructorimpl2 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Number) objM21constructorimpl2);
                                            } else if (objM21constructorimpl2 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Boolean) objM21constructorimpl2);
                                            } else {
                                                if (objM21constructorimpl2 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl2);
                                                }
                                                b0.i.h(iVar2).put(str2, (JsonElement) objM21constructorimpl2);
                                            }
                                            int iN115 = ((n() + l()) * n()) % m();
                                            k();
                                        }
                                        int iN116 = n();
                                        int iL15 = (iN116 * (l() + iN116)) % m();
                                    }
                                    int iN22 = n();
                                    int iL16 = (iN22 * (l() + iN22)) % m();
                                    thM24exceptionOrNullimpl4 = Result.m24exceptionOrNullimpl(objM21constructorimpl2);
                                    if (thM24exceptionOrNullimpl4 != null) {
                                        s0.a aVar113 = s0.a;
                                        aVar113.h("Collection of attribute " + str2 + " failed.", new Object[0]);
                                        aVar113.d(thM24exceptionOrNullimpl4);
                                        b0.i.k(iVar2, str2, thM24exceptionOrNullimpl4);
                                        int iN23 = ((n() + l()) * n()) % m();
                                        k();
                                    }
                                    iVar2 = iVar3;
                                    bundle2 = r3.p;
                                    str3 = "plugged";
                                    dVarF2 = b0.i.f(iVar2, "plugged", CollectionsKt.emptyList());
                                    if (dVarF2 == null) {
                                        iVar2.j().add(dVarF2);
                                        iVar5 = iVar2;
                                    } else {
                                        Result.Companion companion35 = Result.INSTANCE;
                                        i4 = bundle2.getInt("plugged", -1);
                                        str4 = "BATTERY_NOT_PLUGGED";
                                        if (i4 != 0) {
                                            if (i4 != 1) {
                                                str4 = "BATTERY_PLUGGED_AC";
                                            } else if (i4 != 2) {
                                                str4 = "BATTERY_PLUGGED_USB";
                                            } else if (i4 != 4) {
                                                str4 = "BATTERY_PLUGGED_WIRELESS";
                                            } else if (i4 == 8) {
                                                str4 = "BATTERY_PLUGGED_DOCK";
                                            }
                                        }
                                        objM21constructorimpl4 = Result.m21constructorimpl(str4);
                                        thM24exceptionOrNullimpl3 = Result.m24exceptionOrNullimpl(objM21constructorimpl4);
                                        if (thM24exceptionOrNullimpl3 == null) {
                                            throw thM24exceptionOrNullimpl3;
                                        }
                                        iVar4 = iVar2;
                                        i3 = 1;
                                        objM21constructorimpl5 = Result.m21constructorimpl(objM21constructorimpl4);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl5)) {
                                            if (objM21constructorimpl5 == null) {
                                                jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                jsonElement2 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl5 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (String) objM21constructorimpl5);
                                            } else if (objM21constructorimpl5 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Number) objM21constructorimpl5);
                                            } else if (objM21constructorimpl5 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Boolean) objM21constructorimpl5);
                                            } else {
                                                if (!(objM21constructorimpl5 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl5);
                                                }
                                                jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                jsonElement2 = (JsonElement) objM21constructorimpl5;
                                            }
                                            jsonObjectBuilderH2.put(str3, jsonElement2);
                                        }
                                        thM24exceptionOrNullimpl6 = Result.m24exceptionOrNullimpl(objM21constructorimpl5);
                                        if (thM24exceptionOrNullimpl6 != null) {
                                            s0.a aVar114 = s0.a;
                                            aVar114.h("Collection of attribute " + str3 + " failed.", new Object[0]);
                                            aVar114.d(thM24exceptionOrNullimpl6);
                                            b0.i.k(iVar2, str3, thM24exceptionOrNullimpl6);
                                        }
                                        iVar5 = iVar4;
                                    }
                                    bundle3 = r3.p;
                                    str5 = "present";
                                    dVarF3 = b0.i.f(iVar5, "present", CollectionsKt.emptyList());
                                    if (dVarF3 == null) {
                                        iVar5.j().add(dVarF3);
                                        iVar6 = iVar5;
                                    } else {
                                        Result.Companion companion114 = Result.INSTANCE;
                                        objM21constructorimpl7 = Result.m21constructorimpl(Boxing.boxBoolean(bundle3.getBoolean("present", false)));
                                        thM24exceptionOrNullimpl5 = Result.m24exceptionOrNullimpl(objM21constructorimpl7);
                                        if (thM24exceptionOrNullimpl5 != null) {
                                            throw thM24exceptionOrNullimpl5;
                                        }
                                        iVar6 = iVar5;
                                        i5 = 1;
                                        objM21constructorimpl6 = Result.m21constructorimpl(objM21constructorimpl7);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl6)) {
                                            if (objM21constructorimpl6 == null) {
                                                jsonObjectBuilderH3 = b0.i.h(iVar5);
                                                jsonElement3 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl6 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (String) objM21constructorimpl6);
                                            } else if (objM21constructorimpl6 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (Number) objM21constructorimpl6);
                                            } else if (objM21constructorimpl6 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (Boolean) objM21constructorimpl6);
                                            } else {
                                                if (!(objM21constructorimpl6 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl6);
                                                }
                                                jsonObjectBuilderH3 = b0.i.h(iVar5);
                                                jsonElement3 = (JsonElement) objM21constructorimpl6;
                                            }
                                            jsonObjectBuilderH3.put(str5, jsonElement3);
                                        }
                                        thM24exceptionOrNullimpl8 = Result.m24exceptionOrNullimpl(objM21constructorimpl6);
                                        if (thM24exceptionOrNullimpl8 != null) {
                                            s0.a aVar115 = s0.a;
                                            aVar115.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                                            aVar115.d(thM24exceptionOrNullimpl8);
                                            b0.i.k(iVar5, str5, thM24exceptionOrNullimpl8);
                                        }
                                    }
                                    bundle4 = r3.p;
                                    str6 = "scale";
                                    dVarF4 = b0.i.f(iVar6, "scale", CollectionsKt.emptyList());
                                    if (dVarF4 == null) {
                                        iVar6.j().add(dVarF4);
                                    } else {
                                        Result.Companion companion115 = Result.INSTANCE;
                                        objM21constructorimpl8 = Result.m21constructorimpl(Boxing.boxInt(bundle4.getInt("scale", 0)));
                                        int iN117 = n();
                                        int iL17 = (iN117 * (l() + iN117)) % m();
                                        thM24exceptionOrNullimpl7 = Result.m24exceptionOrNullimpl(objM21constructorimpl8);
                                        if (thM24exceptionOrNullimpl7 != null) {
                                            throw thM24exceptionOrNullimpl7;
                                        }
                                        int iN118 = ((n() + l()) * n()) % m();
                                        k();
                                        iVar7 = iVar6;
                                        i6 = 1;
                                        objM21constructorimpl9 = Result.m21constructorimpl(objM21constructorimpl8);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl9)) {
                                            if (objM21constructorimpl9 == null) {
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonElement4 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl9 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) objM21constructorimpl9);
                                            } else if (objM21constructorimpl9 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) objM21constructorimpl9);
                                            } else if (objM21constructorimpl9 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) objM21constructorimpl9);
                                            } else {
                                                if (objM21constructorimpl9 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl9);
                                                }
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonElement4 = (JsonElement) objM21constructorimpl9;
                                            }
                                            jsonObjectBuilderH4.put(str6, jsonElement4);
                                        }
                                        thM24exceptionOrNullimpl10 = Result.m24exceptionOrNullimpl(objM21constructorimpl9);
                                        if (thM24exceptionOrNullimpl10 != null) {
                                            s0.a aVar116 = s0.a;
                                            aVar116.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                            aVar116.d(thM24exceptionOrNullimpl10);
                                            b0.i.k(iVar6, str6, thM24exceptionOrNullimpl10);
                                        }
                                        iVar6 = iVar7;
                                        Result.Companion companion116 = Result.INSTANCE;
                                        objM21constructorimpl9 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        if (Result.m28isSuccessimpl(objM21constructorimpl9)) {
                                            if (objM21constructorimpl9 == null) {
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonElement4 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl9 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) objM21constructorimpl9);
                                            } else if (objM21constructorimpl9 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) objM21constructorimpl9);
                                            } else if (objM21constructorimpl9 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) objM21constructorimpl9);
                                            } else {
                                                if (objM21constructorimpl9 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl9);
                                                }
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonElement4 = (JsonElement) objM21constructorimpl9;
                                            }
                                            jsonObjectBuilderH4.put(str6, jsonElement4);
                                        }
                                        thM24exceptionOrNullimpl10 = Result.m24exceptionOrNullimpl(objM21constructorimpl9);
                                        if (thM24exceptionOrNullimpl10 != null) {
                                            s0.a aVar117 = s0.a;
                                            aVar117.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                            aVar117.d(thM24exceptionOrNullimpl10);
                                            b0.i.k(iVar6, str6, thM24exceptionOrNullimpl10);
                                        }
                                        iVar6 = iVar7;
                                    }
                                    bundle5 = r3.p;
                                    str7 = "status";
                                    dVarF5 = b0.i.f(iVar6, "status", CollectionsKt.emptyList());
                                    if (dVarF5 == null) {
                                        iVar6.j().add(dVarF5);
                                        int iN119 = n();
                                        int iL18 = (iN119 * (l() + iN119)) % m();
                                        iVar10 = iVar6;
                                        i7 = 1;
                                    } else {
                                        Result.Companion companion117 = Result.INSTANCE;
                                        i9 = bundle5.getInt("status", -1);
                                        str8 = "BATTERY_STATUS_UNKNOWN";
                                        i7 = 1;
                                        if (i9 != 1) {
                                            if (i9 == 2) {
                                                str8 = "BATTERY_STATUS_CHARGING";
                                            } else if (i9 == 3) {
                                                str8 = "BATTERY_STATUS_DISCHARGING";
                                            } else if (i9 == 4) {
                                                str8 = "BATTERY_STATUS_NOT_CHARGING";
                                            } else if (i9 == 5) {
                                                str8 = "BATTERY_STATUS_FULL";
                                            }
                                        }
                                        objM21constructorimpl10 = Result.m21constructorimpl(str8);
                                        thM24exceptionOrNullimpl9 = Result.m24exceptionOrNullimpl(objM21constructorimpl10);
                                        if (thM24exceptionOrNullimpl9 != null) {
                                            throw thM24exceptionOrNullimpl9;
                                        }
                                        i8 = i7;
                                        iVar8 = iVar6;
                                        iVar9 = iVar8;
                                        objM21constructorimpl11 = Result.m21constructorimpl(objM21constructorimpl10);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl11)) {
                                            if (objM21constructorimpl11 == null) {
                                                jsonObjectBuilderH5 = b0.i.h(iVar8);
                                                jsonElement5 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl11 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (String) objM21constructorimpl11);
                                            } else if (objM21constructorimpl11 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Number) objM21constructorimpl11);
                                            } else if (objM21constructorimpl11 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Boolean) objM21constructorimpl11);
                                            } else {
                                                if (!(objM21constructorimpl11 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl11);
                                                }
                                                jsonObjectBuilderH5 = b0.i.h(iVar8);
                                                jsonElement5 = (JsonElement) objM21constructorimpl11;
                                            }
                                            jsonObjectBuilderH5.put(str7, jsonElement5);
                                        }
                                        thM24exceptionOrNullimpl12 = Result.m24exceptionOrNullimpl(objM21constructorimpl11);
                                        if (thM24exceptionOrNullimpl12 != null) {
                                            s0.a aVar24 = s0.a;
                                            aVar24.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                            aVar24.d(thM24exceptionOrNullimpl12);
                                            b0.i.k(iVar8, str7, thM24exceptionOrNullimpl12);
                                        }
                                        iVar10 = iVar9;
                                    }
                                    bundle6 = r3.p;
                                    str9 = "technology";
                                    dVarF6 = b0.i.f(iVar10, "technology", CollectionsKt.emptyList());
                                    if (dVarF6 == null) {
                                        iVar10.j().add(dVarF6);
                                    } else {
                                        Result.Companion companion215 = Result.INSTANCE;
                                        objM21constructorimpl12 = Result.m21constructorimpl(bundle6.getString("technology", null));
                                        thM24exceptionOrNullimpl11 = Result.m24exceptionOrNullimpl(objM21constructorimpl12);
                                        if (thM24exceptionOrNullimpl11 != null) {
                                            throw thM24exceptionOrNullimpl11;
                                        }
                                        i10 = i7;
                                        iVar11 = iVar10;
                                        objM21constructorimpl13 = Result.m21constructorimpl(objM21constructorimpl12);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl13)) {
                                            if (objM21constructorimpl13 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl13 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) objM21constructorimpl13);
                                            } else {
                                                if (objM21constructorimpl13 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl13);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = (JsonElement) objM21constructorimpl13;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonElement6);
                                        }
                                        thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                        if (thM24exceptionOrNullimpl14 != null) {
                                            s0.a aVar25 = s0.a;
                                            aVar25.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar25.d(thM24exceptionOrNullimpl14);
                                            b0.i.k(iVar10, str9, thM24exceptionOrNullimpl14);
                                        }
                                        iVar10 = iVar11;
                                        Result.Companion companion216 = Result.INSTANCE;
                                        objM21constructorimpl13 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        if (Result.m28isSuccessimpl(objM21constructorimpl13)) {
                                            if (objM21constructorimpl13 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl13 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) objM21constructorimpl13);
                                            } else {
                                                if (objM21constructorimpl13 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl13);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = (JsonElement) objM21constructorimpl13;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonElement6);
                                        }
                                        thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                        if (thM24exceptionOrNullimpl14 != null) {
                                            s0.a aVar26 = s0.a;
                                            aVar26.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar26.d(thM24exceptionOrNullimpl14);
                                            b0.i.k(iVar10, str9, thM24exceptionOrNullimpl14);
                                        }
                                        iVar10 = iVar11;
                                    }
                                    bundle7 = r3.p;
                                    str10 = "temperature";
                                    dVarF7 = b0.i.f(iVar10, "temperature", CollectionsKt.emptyList());
                                    if (dVarF7 == null) {
                                        iVar10.j().add(dVarF7);
                                    } else {
                                        Result.Companion companion217 = Result.INSTANCE;
                                        objM21constructorimpl14 = Result.m21constructorimpl(Boxing.boxInt(bundle7.getInt("temperature", 0)));
                                        thM24exceptionOrNullimpl13 = Result.m24exceptionOrNullimpl(objM21constructorimpl14);
                                        if (thM24exceptionOrNullimpl13 != null) {
                                            throw thM24exceptionOrNullimpl13;
                                        }
                                        i11 = i7;
                                        iVar12 = iVar10;
                                        objM21constructorimpl15 = Result.m21constructorimpl(objM21constructorimpl14);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                            if (objM21constructorimpl15 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl15 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) objM21constructorimpl15);
                                            } else {
                                                if (objM21constructorimpl15 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = (JsonElement) objM21constructorimpl15;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonElement7);
                                        }
                                        thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                        if (thM24exceptionOrNullimpl16 != null) {
                                            s0.a aVar118 = s0.a;
                                            aVar118.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar118.d(thM24exceptionOrNullimpl16);
                                            b0.i.k(iVar10, str10, thM24exceptionOrNullimpl16);
                                        }
                                        iVar10 = iVar12;
                                        Result.Companion companion218 = Result.INSTANCE;
                                        objM21constructorimpl15 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                            if (objM21constructorimpl15 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl15 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) objM21constructorimpl15);
                                            } else {
                                                if (objM21constructorimpl15 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = (JsonElement) objM21constructorimpl15;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonElement7);
                                        }
                                        thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                        if (thM24exceptionOrNullimpl16 != null) {
                                            s0.a aVar119 = s0.a;
                                            aVar119.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar119.d(thM24exceptionOrNullimpl16);
                                            b0.i.k(iVar10, str10, thM24exceptionOrNullimpl16);
                                        }
                                        iVar10 = iVar12;
                                    }
                                    bundle8 = r3.p;
                                    dVarF8 = b0.i.f(iVar10, "voltage", CollectionsKt.emptyList());
                                    if (dVarF8 == null) {
                                        iVar10.j().add(dVarF8);
                                    } else {
                                        Result.Companion companion219 = Result.INSTANCE;
                                        objM21constructorimpl17 = Result.m21constructorimpl(Boxing.boxInt(bundle8.getInt("voltage", 0)));
                                        thM24exceptionOrNullimpl15 = Result.m24exceptionOrNullimpl(objM21constructorimpl17);
                                        if (thM24exceptionOrNullimpl15 != null) {
                                            throw thM24exceptionOrNullimpl15;
                                        }
                                        r1 = "voltage";
                                        i12 = i7;
                                        iVar13 = iVar10;
                                        objM21constructorimpl16 = Result.m21constructorimpl(objM21constructorimpl17);
                                        r2 = r1;
                                        if (Result.m28isSuccessimpl(objM21constructorimpl16)) {
                                            if (objM21constructorimpl16 == null) {
                                                JsonObjectBuilder jsonObjectBuilderH13 = b0.i.h(iVar13);
                                                jsonElement8 = JsonNull.INSTANCE;
                                                H = jsonObjectBuilderH13;
                                            } else if (objM21constructorimpl16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) objM21constructorimpl16);
                                            } else if (objM21constructorimpl16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) objM21constructorimpl16);
                                            } else if (objM21constructorimpl16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) objM21constructorimpl16);
                                            } else {
                                                if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                                                }
                                                jsonElement8 = (JsonElement) objM21constructorimpl16;
                                                H = b0.i.h(iVar13);
                                            }
                                            H.put(r2, jsonElement8);
                                        }
                                        thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                                        if (thM24exceptionOrNullimpl17 != null) {
                                            int iN1110 = ((n() + l()) * n()) % m();
                                            k();
                                            s0.a aVar1110 = s0.a;
                                            aVar1110.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                            aVar1110.d(thM24exceptionOrNullimpl17);
                                            b0.i.k(iVar13, r2, thM24exceptionOrNullimpl17);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                case 3:
                                    i3 = r3.m;
                                    Throwable th29 = (Throwable) r3.l;
                                    iVar2 = (b0.i) r3.k;
                                    str3 = (String) r3.j;
                                    iVar4 = (b0.i) r3.o;
                                    try {
                                        try {
                                            ResultKt.throwOnFailure(obj);
                                            objM21constructorimpl4 = Result.m21constructorimpl(obj);
                                        } catch (Throwable th30) {
                                            th = th30;
                                            Result.Companion companion36 = Result.INSTANCE;
                                            objM21constructorimpl5 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        }
                                        break;
                                    } catch (Throwable th31) {
                                        Result.Companion companion37 = Result.INSTANCE;
                                        objM21constructorimpl4 = Result.m21constructorimpl(ResultKt.createFailure(th31));
                                    }
                                    Throwable thM24exceptionOrNullimpl21 = Result.m24exceptionOrNullimpl(objM21constructorimpl4);
                                    if (thM24exceptionOrNullimpl21 != null) {
                                        s0.a aVar27 = s0.a;
                                        aVar27.h("Fallback for attribute " + str3 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                        aVar27.d(thM24exceptionOrNullimpl21);
                                        throw th29;
                                    }
                                    objM21constructorimpl5 = Result.m21constructorimpl(objM21constructorimpl4);
                                    if (Result.m28isSuccessimpl(objM21constructorimpl5)) {
                                        if (objM21constructorimpl5 == null) {
                                            jsonObjectBuilderH2 = b0.i.h(iVar2);
                                            jsonElement2 = JsonNull.INSTANCE;
                                        } else if (objM21constructorimpl5 instanceof String) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (String) objM21constructorimpl5);
                                        } else if (objM21constructorimpl5 instanceof Number) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Number) objM21constructorimpl5);
                                        } else if (objM21constructorimpl5 instanceof Boolean) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Boolean) objM21constructorimpl5);
                                        } else {
                                            if (!(objM21constructorimpl5 instanceof JsonElement)) {
                                                throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl5);
                                            }
                                            jsonObjectBuilderH2 = b0.i.h(iVar2);
                                            jsonElement2 = (JsonElement) objM21constructorimpl5;
                                        }
                                        jsonObjectBuilderH2.put(str3, jsonElement2);
                                    }
                                    thM24exceptionOrNullimpl6 = Result.m24exceptionOrNullimpl(objM21constructorimpl5);
                                    if (thM24exceptionOrNullimpl6 != null) {
                                        s0.a aVar1111 = s0.a;
                                        aVar1111.h("Collection of attribute " + str3 + " failed.", new Object[0]);
                                        aVar1111.d(thM24exceptionOrNullimpl6);
                                        b0.i.k(iVar2, str3, thM24exceptionOrNullimpl6);
                                    }
                                    iVar5 = iVar4;
                                    bundle3 = r3.p;
                                    str5 = "present";
                                    dVarF3 = b0.i.f(iVar5, "present", CollectionsKt.emptyList());
                                    if (dVarF3 == null) {
                                        iVar5.j().add(dVarF3);
                                        iVar6 = iVar5;
                                    } else {
                                        Result.Companion companion118 = Result.INSTANCE;
                                        objM21constructorimpl7 = Result.m21constructorimpl(Boxing.boxBoolean(bundle3.getBoolean("present", false)));
                                        thM24exceptionOrNullimpl5 = Result.m24exceptionOrNullimpl(objM21constructorimpl7);
                                        if (thM24exceptionOrNullimpl5 != null) {
                                            throw thM24exceptionOrNullimpl5;
                                        }
                                        iVar6 = iVar5;
                                        i5 = 1;
                                        objM21constructorimpl6 = Result.m21constructorimpl(objM21constructorimpl7);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl6)) {
                                            if (objM21constructorimpl6 == null) {
                                                jsonObjectBuilderH3 = b0.i.h(iVar5);
                                                jsonElement3 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl6 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (String) objM21constructorimpl6);
                                            } else if (objM21constructorimpl6 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (Number) objM21constructorimpl6);
                                            } else if (objM21constructorimpl6 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (Boolean) objM21constructorimpl6);
                                            } else {
                                                if (!(objM21constructorimpl6 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl6);
                                                }
                                                jsonObjectBuilderH3 = b0.i.h(iVar5);
                                                jsonElement3 = (JsonElement) objM21constructorimpl6;
                                            }
                                            jsonObjectBuilderH3.put(str5, jsonElement3);
                                        }
                                        thM24exceptionOrNullimpl8 = Result.m24exceptionOrNullimpl(objM21constructorimpl6);
                                        if (thM24exceptionOrNullimpl8 != null) {
                                            s0.a aVar1112 = s0.a;
                                            aVar1112.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                                            aVar1112.d(thM24exceptionOrNullimpl8);
                                            b0.i.k(iVar5, str5, thM24exceptionOrNullimpl8);
                                        }
                                    }
                                    bundle4 = r3.p;
                                    str6 = "scale";
                                    dVarF4 = b0.i.f(iVar6, "scale", CollectionsKt.emptyList());
                                    if (dVarF4 == null) {
                                        iVar6.j().add(dVarF4);
                                    } else {
                                        Result.Companion companion119 = Result.INSTANCE;
                                        objM21constructorimpl8 = Result.m21constructorimpl(Boxing.boxInt(bundle4.getInt("scale", 0)));
                                        int iN1111 = n();
                                        int iL19 = (iN1111 * (l() + iN1111)) % m();
                                        thM24exceptionOrNullimpl7 = Result.m24exceptionOrNullimpl(objM21constructorimpl8);
                                        if (thM24exceptionOrNullimpl7 != null) {
                                            throw thM24exceptionOrNullimpl7;
                                        }
                                        int iN1112 = ((n() + l()) * n()) % m();
                                        k();
                                        iVar7 = iVar6;
                                        i6 = 1;
                                        objM21constructorimpl9 = Result.m21constructorimpl(objM21constructorimpl8);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl9)) {
                                            if (objM21constructorimpl9 == null) {
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonElement4 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl9 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) objM21constructorimpl9);
                                            } else if (objM21constructorimpl9 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) objM21constructorimpl9);
                                            } else if (objM21constructorimpl9 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) objM21constructorimpl9);
                                            } else {
                                                if (objM21constructorimpl9 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl9);
                                                }
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonElement4 = (JsonElement) objM21constructorimpl9;
                                            }
                                            jsonObjectBuilderH4.put(str6, jsonElement4);
                                        }
                                        thM24exceptionOrNullimpl10 = Result.m24exceptionOrNullimpl(objM21constructorimpl9);
                                        if (thM24exceptionOrNullimpl10 != null) {
                                            s0.a aVar1113 = s0.a;
                                            aVar1113.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                            aVar1113.d(thM24exceptionOrNullimpl10);
                                            b0.i.k(iVar6, str6, thM24exceptionOrNullimpl10);
                                        }
                                        iVar6 = iVar7;
                                        Result.Companion companion1110 = Result.INSTANCE;
                                        objM21constructorimpl9 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        if (Result.m28isSuccessimpl(objM21constructorimpl9)) {
                                            if (objM21constructorimpl9 == null) {
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonElement4 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl9 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) objM21constructorimpl9);
                                            } else if (objM21constructorimpl9 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) objM21constructorimpl9);
                                            } else if (objM21constructorimpl9 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) objM21constructorimpl9);
                                            } else {
                                                if (objM21constructorimpl9 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl9);
                                                }
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonElement4 = (JsonElement) objM21constructorimpl9;
                                            }
                                            jsonObjectBuilderH4.put(str6, jsonElement4);
                                        }
                                        thM24exceptionOrNullimpl10 = Result.m24exceptionOrNullimpl(objM21constructorimpl9);
                                        if (thM24exceptionOrNullimpl10 != null) {
                                            s0.a aVar1114 = s0.a;
                                            aVar1114.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                            aVar1114.d(thM24exceptionOrNullimpl10);
                                            b0.i.k(iVar6, str6, thM24exceptionOrNullimpl10);
                                        }
                                        iVar6 = iVar7;
                                    }
                                    bundle5 = r3.p;
                                    str7 = "status";
                                    dVarF5 = b0.i.f(iVar6, "status", CollectionsKt.emptyList());
                                    if (dVarF5 == null) {
                                        iVar6.j().add(dVarF5);
                                        int iN1113 = n();
                                        int iL110 = (iN1113 * (l() + iN1113)) % m();
                                        iVar10 = iVar6;
                                        i7 = 1;
                                    } else {
                                        Result.Companion companion1111 = Result.INSTANCE;
                                        i9 = bundle5.getInt("status", -1);
                                        str8 = "BATTERY_STATUS_UNKNOWN";
                                        i7 = 1;
                                        if (i9 != 1) {
                                            if (i9 == 2) {
                                                str8 = "BATTERY_STATUS_CHARGING";
                                            } else if (i9 == 3) {
                                                str8 = "BATTERY_STATUS_DISCHARGING";
                                            } else if (i9 == 4) {
                                                str8 = "BATTERY_STATUS_NOT_CHARGING";
                                            } else if (i9 == 5) {
                                                str8 = "BATTERY_STATUS_FULL";
                                            }
                                        }
                                        objM21constructorimpl10 = Result.m21constructorimpl(str8);
                                        thM24exceptionOrNullimpl9 = Result.m24exceptionOrNullimpl(objM21constructorimpl10);
                                        if (thM24exceptionOrNullimpl9 != null) {
                                            throw thM24exceptionOrNullimpl9;
                                        }
                                        i8 = i7;
                                        iVar8 = iVar6;
                                        iVar9 = iVar8;
                                        objM21constructorimpl11 = Result.m21constructorimpl(objM21constructorimpl10);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl11)) {
                                            if (objM21constructorimpl11 == null) {
                                                jsonObjectBuilderH5 = b0.i.h(iVar8);
                                                jsonElement5 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl11 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (String) objM21constructorimpl11);
                                            } else if (objM21constructorimpl11 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Number) objM21constructorimpl11);
                                            } else if (objM21constructorimpl11 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Boolean) objM21constructorimpl11);
                                            } else {
                                                if (!(objM21constructorimpl11 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl11);
                                                }
                                                jsonObjectBuilderH5 = b0.i.h(iVar8);
                                                jsonElement5 = (JsonElement) objM21constructorimpl11;
                                            }
                                            jsonObjectBuilderH5.put(str7, jsonElement5);
                                        }
                                        thM24exceptionOrNullimpl12 = Result.m24exceptionOrNullimpl(objM21constructorimpl11);
                                        if (thM24exceptionOrNullimpl12 != null) {
                                            s0.a aVar28 = s0.a;
                                            aVar28.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                            aVar28.d(thM24exceptionOrNullimpl12);
                                            b0.i.k(iVar8, str7, thM24exceptionOrNullimpl12);
                                        }
                                        iVar10 = iVar9;
                                    }
                                    bundle6 = r3.p;
                                    str9 = "technology";
                                    dVarF6 = b0.i.f(iVar10, "technology", CollectionsKt.emptyList());
                                    if (dVarF6 == null) {
                                        iVar10.j().add(dVarF6);
                                    } else {
                                        Result.Companion companion2110 = Result.INSTANCE;
                                        objM21constructorimpl12 = Result.m21constructorimpl(bundle6.getString("technology", null));
                                        thM24exceptionOrNullimpl11 = Result.m24exceptionOrNullimpl(objM21constructorimpl12);
                                        if (thM24exceptionOrNullimpl11 != null) {
                                            throw thM24exceptionOrNullimpl11;
                                        }
                                        i10 = i7;
                                        iVar11 = iVar10;
                                        objM21constructorimpl13 = Result.m21constructorimpl(objM21constructorimpl12);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl13)) {
                                            if (objM21constructorimpl13 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl13 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) objM21constructorimpl13);
                                            } else {
                                                if (objM21constructorimpl13 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl13);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = (JsonElement) objM21constructorimpl13;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonElement6);
                                        }
                                        thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                        if (thM24exceptionOrNullimpl14 != null) {
                                            s0.a aVar29 = s0.a;
                                            aVar29.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar29.d(thM24exceptionOrNullimpl14);
                                            b0.i.k(iVar10, str9, thM24exceptionOrNullimpl14);
                                        }
                                        iVar10 = iVar11;
                                        Result.Companion companion2111 = Result.INSTANCE;
                                        objM21constructorimpl13 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        if (Result.m28isSuccessimpl(objM21constructorimpl13)) {
                                            if (objM21constructorimpl13 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl13 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) objM21constructorimpl13);
                                            } else {
                                                if (objM21constructorimpl13 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl13);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = (JsonElement) objM21constructorimpl13;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonElement6);
                                        }
                                        thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                        if (thM24exceptionOrNullimpl14 != null) {
                                            s0.a aVar210 = s0.a;
                                            aVar210.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar210.d(thM24exceptionOrNullimpl14);
                                            b0.i.k(iVar10, str9, thM24exceptionOrNullimpl14);
                                        }
                                        iVar10 = iVar11;
                                    }
                                    bundle7 = r3.p;
                                    str10 = "temperature";
                                    dVarF7 = b0.i.f(iVar10, "temperature", CollectionsKt.emptyList());
                                    if (dVarF7 == null) {
                                        iVar10.j().add(dVarF7);
                                    } else {
                                        Result.Companion companion2112 = Result.INSTANCE;
                                        objM21constructorimpl14 = Result.m21constructorimpl(Boxing.boxInt(bundle7.getInt("temperature", 0)));
                                        thM24exceptionOrNullimpl13 = Result.m24exceptionOrNullimpl(objM21constructorimpl14);
                                        if (thM24exceptionOrNullimpl13 != null) {
                                            throw thM24exceptionOrNullimpl13;
                                        }
                                        i11 = i7;
                                        iVar12 = iVar10;
                                        objM21constructorimpl15 = Result.m21constructorimpl(objM21constructorimpl14);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                            if (objM21constructorimpl15 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl15 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) objM21constructorimpl15);
                                            } else {
                                                if (objM21constructorimpl15 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = (JsonElement) objM21constructorimpl15;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonElement7);
                                        }
                                        thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                        if (thM24exceptionOrNullimpl16 != null) {
                                            s0.a aVar1115 = s0.a;
                                            aVar1115.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar1115.d(thM24exceptionOrNullimpl16);
                                            b0.i.k(iVar10, str10, thM24exceptionOrNullimpl16);
                                        }
                                        iVar10 = iVar12;
                                        Result.Companion companion2113 = Result.INSTANCE;
                                        objM21constructorimpl15 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                            if (objM21constructorimpl15 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl15 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) objM21constructorimpl15);
                                            } else {
                                                if (objM21constructorimpl15 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = (JsonElement) objM21constructorimpl15;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonElement7);
                                        }
                                        thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                        if (thM24exceptionOrNullimpl16 != null) {
                                            s0.a aVar1116 = s0.a;
                                            aVar1116.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar1116.d(thM24exceptionOrNullimpl16);
                                            b0.i.k(iVar10, str10, thM24exceptionOrNullimpl16);
                                        }
                                        iVar10 = iVar12;
                                    }
                                    bundle8 = r3.p;
                                    dVarF8 = b0.i.f(iVar10, "voltage", CollectionsKt.emptyList());
                                    if (dVarF8 == null) {
                                        iVar10.j().add(dVarF8);
                                    } else {
                                        Result.Companion companion2114 = Result.INSTANCE;
                                        objM21constructorimpl17 = Result.m21constructorimpl(Boxing.boxInt(bundle8.getInt("voltage", 0)));
                                        thM24exceptionOrNullimpl15 = Result.m24exceptionOrNullimpl(objM21constructorimpl17);
                                        if (thM24exceptionOrNullimpl15 != null) {
                                            throw thM24exceptionOrNullimpl15;
                                        }
                                        r1 = "voltage";
                                        i12 = i7;
                                        iVar13 = iVar10;
                                        objM21constructorimpl16 = Result.m21constructorimpl(objM21constructorimpl17);
                                        r2 = r1;
                                        if (Result.m28isSuccessimpl(objM21constructorimpl16)) {
                                            if (objM21constructorimpl16 == null) {
                                                JsonObjectBuilder jsonObjectBuilderH14 = b0.i.h(iVar13);
                                                jsonElement8 = JsonNull.INSTANCE;
                                                H = jsonObjectBuilderH14;
                                            } else if (objM21constructorimpl16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) objM21constructorimpl16);
                                            } else if (objM21constructorimpl16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) objM21constructorimpl16);
                                            } else if (objM21constructorimpl16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) objM21constructorimpl16);
                                            } else {
                                                if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                                                }
                                                jsonElement8 = (JsonElement) objM21constructorimpl16;
                                                H = b0.i.h(iVar13);
                                            }
                                            H.put(r2, jsonElement8);
                                        }
                                        thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                                        if (thM24exceptionOrNullimpl17 != null) {
                                            int iN1114 = ((n() + l()) * n()) % m();
                                            k();
                                            s0.a aVar1117 = s0.a;
                                            aVar1117.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                            aVar1117.d(thM24exceptionOrNullimpl17);
                                            b0.i.k(iVar13, r2, thM24exceptionOrNullimpl17);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                case 4:
                                    i5 = r3.m;
                                    Throwable th32 = (Throwable) r3.l;
                                    iVar5 = (b0.i) r3.k;
                                    str5 = (String) r3.j;
                                    iVar6 = (b0.i) r3.o;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        objM21constructorimpl7 = Result.m21constructorimpl(obj);
                                        break;
                                    } catch (Throwable th33) {
                                        Result.Companion companion38 = Result.INSTANCE;
                                        objM21constructorimpl7 = Result.m21constructorimpl(ResultKt.createFailure(th33));
                                    }
                                    Throwable thM24exceptionOrNullimpl22 = Result.m24exceptionOrNullimpl(objM21constructorimpl7);
                                    if (thM24exceptionOrNullimpl22 != null) {
                                        s0.a aVar30 = s0.a;
                                        aVar30.h("Fallback for attribute " + str5 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                        aVar30.d(thM24exceptionOrNullimpl22);
                                        throw th32;
                                    }
                                    objM21constructorimpl6 = Result.m21constructorimpl(objM21constructorimpl7);
                                    if (Result.m28isSuccessimpl(objM21constructorimpl6)) {
                                        if (objM21constructorimpl6 == null) {
                                            jsonObjectBuilderH3 = b0.i.h(iVar5);
                                            jsonElement3 = JsonNull.INSTANCE;
                                        } else if (objM21constructorimpl6 instanceof String) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (String) objM21constructorimpl6);
                                        } else if (objM21constructorimpl6 instanceof Number) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (Number) objM21constructorimpl6);
                                        } else if (objM21constructorimpl6 instanceof Boolean) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (Boolean) objM21constructorimpl6);
                                        } else {
                                            if (!(objM21constructorimpl6 instanceof JsonElement)) {
                                                throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl6);
                                            }
                                            jsonObjectBuilderH3 = b0.i.h(iVar5);
                                            jsonElement3 = (JsonElement) objM21constructorimpl6;
                                        }
                                        jsonObjectBuilderH3.put(str5, jsonElement3);
                                    }
                                    thM24exceptionOrNullimpl8 = Result.m24exceptionOrNullimpl(objM21constructorimpl6);
                                    if (thM24exceptionOrNullimpl8 != null) {
                                        s0.a aVar1118 = s0.a;
                                        aVar1118.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                                        aVar1118.d(thM24exceptionOrNullimpl8);
                                        b0.i.k(iVar5, str5, thM24exceptionOrNullimpl8);
                                    }
                                    bundle4 = r3.p;
                                    str6 = "scale";
                                    dVarF4 = b0.i.f(iVar6, "scale", CollectionsKt.emptyList());
                                    if (dVarF4 == null) {
                                        iVar6.j().add(dVarF4);
                                    } else {
                                        Result.Companion companion1112 = Result.INSTANCE;
                                        objM21constructorimpl8 = Result.m21constructorimpl(Boxing.boxInt(bundle4.getInt("scale", 0)));
                                        int iN1115 = n();
                                        int iL111 = (iN1115 * (l() + iN1115)) % m();
                                        thM24exceptionOrNullimpl7 = Result.m24exceptionOrNullimpl(objM21constructorimpl8);
                                        if (thM24exceptionOrNullimpl7 != null) {
                                            throw thM24exceptionOrNullimpl7;
                                        }
                                        int iN1116 = ((n() + l()) * n()) % m();
                                        k();
                                        iVar7 = iVar6;
                                        i6 = 1;
                                        objM21constructorimpl9 = Result.m21constructorimpl(objM21constructorimpl8);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl9)) {
                                            if (objM21constructorimpl9 == null) {
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonElement4 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl9 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) objM21constructorimpl9);
                                            } else if (objM21constructorimpl9 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) objM21constructorimpl9);
                                            } else if (objM21constructorimpl9 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) objM21constructorimpl9);
                                            } else {
                                                if (objM21constructorimpl9 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl9);
                                                }
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonElement4 = (JsonElement) objM21constructorimpl9;
                                            }
                                            jsonObjectBuilderH4.put(str6, jsonElement4);
                                        }
                                        thM24exceptionOrNullimpl10 = Result.m24exceptionOrNullimpl(objM21constructorimpl9);
                                        if (thM24exceptionOrNullimpl10 != null) {
                                            s0.a aVar1119 = s0.a;
                                            aVar1119.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                            aVar1119.d(thM24exceptionOrNullimpl10);
                                            b0.i.k(iVar6, str6, thM24exceptionOrNullimpl10);
                                        }
                                        iVar6 = iVar7;
                                        Result.Companion companion1113 = Result.INSTANCE;
                                        objM21constructorimpl9 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        if (Result.m28isSuccessimpl(objM21constructorimpl9)) {
                                            if (objM21constructorimpl9 == null) {
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonElement4 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl9 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) objM21constructorimpl9);
                                            } else if (objM21constructorimpl9 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) objM21constructorimpl9);
                                            } else if (objM21constructorimpl9 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) objM21constructorimpl9);
                                            } else {
                                                if (objM21constructorimpl9 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl9);
                                                }
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonElement4 = (JsonElement) objM21constructorimpl9;
                                            }
                                            jsonObjectBuilderH4.put(str6, jsonElement4);
                                        }
                                        thM24exceptionOrNullimpl10 = Result.m24exceptionOrNullimpl(objM21constructorimpl9);
                                        if (thM24exceptionOrNullimpl10 != null) {
                                            s0.a aVar11110 = s0.a;
                                            aVar11110.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                            aVar11110.d(thM24exceptionOrNullimpl10);
                                            b0.i.k(iVar6, str6, thM24exceptionOrNullimpl10);
                                        }
                                        iVar6 = iVar7;
                                    }
                                    bundle5 = r3.p;
                                    str7 = "status";
                                    dVarF5 = b0.i.f(iVar6, "status", CollectionsKt.emptyList());
                                    if (dVarF5 == null) {
                                        iVar6.j().add(dVarF5);
                                        int iN1117 = n();
                                        int iL112 = (iN1117 * (l() + iN1117)) % m();
                                        iVar10 = iVar6;
                                        i7 = 1;
                                    } else {
                                        Result.Companion companion1114 = Result.INSTANCE;
                                        i9 = bundle5.getInt("status", -1);
                                        str8 = "BATTERY_STATUS_UNKNOWN";
                                        i7 = 1;
                                        if (i9 != 1) {
                                            if (i9 == 2) {
                                                str8 = "BATTERY_STATUS_CHARGING";
                                            } else if (i9 == 3) {
                                                str8 = "BATTERY_STATUS_DISCHARGING";
                                            } else if (i9 == 4) {
                                                str8 = "BATTERY_STATUS_NOT_CHARGING";
                                            } else if (i9 == 5) {
                                                str8 = "BATTERY_STATUS_FULL";
                                            }
                                        }
                                        objM21constructorimpl10 = Result.m21constructorimpl(str8);
                                        thM24exceptionOrNullimpl9 = Result.m24exceptionOrNullimpl(objM21constructorimpl10);
                                        if (thM24exceptionOrNullimpl9 != null) {
                                            throw thM24exceptionOrNullimpl9;
                                        }
                                        i8 = i7;
                                        iVar8 = iVar6;
                                        iVar9 = iVar8;
                                        objM21constructorimpl11 = Result.m21constructorimpl(objM21constructorimpl10);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl11)) {
                                            if (objM21constructorimpl11 == null) {
                                                jsonObjectBuilderH5 = b0.i.h(iVar8);
                                                jsonElement5 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl11 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (String) objM21constructorimpl11);
                                            } else if (objM21constructorimpl11 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Number) objM21constructorimpl11);
                                            } else if (objM21constructorimpl11 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Boolean) objM21constructorimpl11);
                                            } else {
                                                if (!(objM21constructorimpl11 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl11);
                                                }
                                                jsonObjectBuilderH5 = b0.i.h(iVar8);
                                                jsonElement5 = (JsonElement) objM21constructorimpl11;
                                            }
                                            jsonObjectBuilderH5.put(str7, jsonElement5);
                                        }
                                        thM24exceptionOrNullimpl12 = Result.m24exceptionOrNullimpl(objM21constructorimpl11);
                                        if (thM24exceptionOrNullimpl12 != null) {
                                            s0.a aVar211 = s0.a;
                                            aVar211.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                            aVar211.d(thM24exceptionOrNullimpl12);
                                            b0.i.k(iVar8, str7, thM24exceptionOrNullimpl12);
                                        }
                                        iVar10 = iVar9;
                                    }
                                    bundle6 = r3.p;
                                    str9 = "technology";
                                    dVarF6 = b0.i.f(iVar10, "technology", CollectionsKt.emptyList());
                                    if (dVarF6 == null) {
                                        iVar10.j().add(dVarF6);
                                    } else {
                                        Result.Companion companion2115 = Result.INSTANCE;
                                        objM21constructorimpl12 = Result.m21constructorimpl(bundle6.getString("technology", null));
                                        thM24exceptionOrNullimpl11 = Result.m24exceptionOrNullimpl(objM21constructorimpl12);
                                        if (thM24exceptionOrNullimpl11 != null) {
                                            throw thM24exceptionOrNullimpl11;
                                        }
                                        i10 = i7;
                                        iVar11 = iVar10;
                                        objM21constructorimpl13 = Result.m21constructorimpl(objM21constructorimpl12);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl13)) {
                                            if (objM21constructorimpl13 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl13 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) objM21constructorimpl13);
                                            } else {
                                                if (objM21constructorimpl13 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl13);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = (JsonElement) objM21constructorimpl13;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonElement6);
                                        }
                                        thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                        if (thM24exceptionOrNullimpl14 != null) {
                                            s0.a aVar212 = s0.a;
                                            aVar212.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar212.d(thM24exceptionOrNullimpl14);
                                            b0.i.k(iVar10, str9, thM24exceptionOrNullimpl14);
                                        }
                                        iVar10 = iVar11;
                                        Result.Companion companion2116 = Result.INSTANCE;
                                        objM21constructorimpl13 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        if (Result.m28isSuccessimpl(objM21constructorimpl13)) {
                                            if (objM21constructorimpl13 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl13 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) objM21constructorimpl13);
                                            } else {
                                                if (objM21constructorimpl13 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl13);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = (JsonElement) objM21constructorimpl13;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonElement6);
                                        }
                                        thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                        if (thM24exceptionOrNullimpl14 != null) {
                                            s0.a aVar213 = s0.a;
                                            aVar213.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar213.d(thM24exceptionOrNullimpl14);
                                            b0.i.k(iVar10, str9, thM24exceptionOrNullimpl14);
                                        }
                                        iVar10 = iVar11;
                                    }
                                    bundle7 = r3.p;
                                    str10 = "temperature";
                                    dVarF7 = b0.i.f(iVar10, "temperature", CollectionsKt.emptyList());
                                    if (dVarF7 == null) {
                                        iVar10.j().add(dVarF7);
                                    } else {
                                        Result.Companion companion2117 = Result.INSTANCE;
                                        objM21constructorimpl14 = Result.m21constructorimpl(Boxing.boxInt(bundle7.getInt("temperature", 0)));
                                        thM24exceptionOrNullimpl13 = Result.m24exceptionOrNullimpl(objM21constructorimpl14);
                                        if (thM24exceptionOrNullimpl13 != null) {
                                            throw thM24exceptionOrNullimpl13;
                                        }
                                        i11 = i7;
                                        iVar12 = iVar10;
                                        objM21constructorimpl15 = Result.m21constructorimpl(objM21constructorimpl14);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                            if (objM21constructorimpl15 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl15 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) objM21constructorimpl15);
                                            } else {
                                                if (objM21constructorimpl15 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = (JsonElement) objM21constructorimpl15;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonElement7);
                                        }
                                        thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                        if (thM24exceptionOrNullimpl16 != null) {
                                            s0.a aVar11111 = s0.a;
                                            aVar11111.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar11111.d(thM24exceptionOrNullimpl16);
                                            b0.i.k(iVar10, str10, thM24exceptionOrNullimpl16);
                                        }
                                        iVar10 = iVar12;
                                        Result.Companion companion2118 = Result.INSTANCE;
                                        objM21constructorimpl15 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                            if (objM21constructorimpl15 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl15 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) objM21constructorimpl15);
                                            } else {
                                                if (objM21constructorimpl15 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = (JsonElement) objM21constructorimpl15;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonElement7);
                                        }
                                        thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                        if (thM24exceptionOrNullimpl16 != null) {
                                            s0.a aVar11112 = s0.a;
                                            aVar11112.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar11112.d(thM24exceptionOrNullimpl16);
                                            b0.i.k(iVar10, str10, thM24exceptionOrNullimpl16);
                                        }
                                        iVar10 = iVar12;
                                    }
                                    bundle8 = r3.p;
                                    dVarF8 = b0.i.f(iVar10, "voltage", CollectionsKt.emptyList());
                                    if (dVarF8 == null) {
                                        iVar10.j().add(dVarF8);
                                    } else {
                                        Result.Companion companion2119 = Result.INSTANCE;
                                        objM21constructorimpl17 = Result.m21constructorimpl(Boxing.boxInt(bundle8.getInt("voltage", 0)));
                                        thM24exceptionOrNullimpl15 = Result.m24exceptionOrNullimpl(objM21constructorimpl17);
                                        if (thM24exceptionOrNullimpl15 != null) {
                                            throw thM24exceptionOrNullimpl15;
                                        }
                                        r1 = "voltage";
                                        i12 = i7;
                                        iVar13 = iVar10;
                                        objM21constructorimpl16 = Result.m21constructorimpl(objM21constructorimpl17);
                                        r2 = r1;
                                        if (Result.m28isSuccessimpl(objM21constructorimpl16)) {
                                            if (objM21constructorimpl16 == null) {
                                                JsonObjectBuilder jsonObjectBuilderH15 = b0.i.h(iVar13);
                                                jsonElement8 = JsonNull.INSTANCE;
                                                H = jsonObjectBuilderH15;
                                            } else if (objM21constructorimpl16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) objM21constructorimpl16);
                                            } else if (objM21constructorimpl16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) objM21constructorimpl16);
                                            } else if (objM21constructorimpl16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) objM21constructorimpl16);
                                            } else {
                                                if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                                                }
                                                jsonElement8 = (JsonElement) objM21constructorimpl16;
                                                H = b0.i.h(iVar13);
                                            }
                                            H.put(r2, jsonElement8);
                                        }
                                        thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                                        if (thM24exceptionOrNullimpl17 != null) {
                                            int iN1118 = ((n() + l()) * n()) % m();
                                            k();
                                            s0.a aVar11113 = s0.a;
                                            aVar11113.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                            aVar11113.d(thM24exceptionOrNullimpl17);
                                            b0.i.k(iVar13, r2, thM24exceptionOrNullimpl17);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                case 5:
                                    i6 = r3.m;
                                    Throwable th34 = (Throwable) r3.l;
                                    iVar6 = (b0.i) r3.k;
                                    str6 = (String) r3.j;
                                    b0.i iVar14 = (b0.i) r3.o;
                                    try {
                                        try {
                                            ResultKt.throwOnFailure(obj);
                                            objM21constructorimpl8 = Result.m21constructorimpl(obj);
                                            int iN24 = ((n() + l()) * n()) % m();
                                            k();
                                        } catch (Throwable th35) {
                                            Result.Companion companion39 = Result.INSTANCE;
                                            objM21constructorimpl8 = Result.m21constructorimpl(ResultKt.createFailure(th35));
                                        }
                                        Throwable thM24exceptionOrNullimpl23 = Result.m24exceptionOrNullimpl(objM21constructorimpl8);
                                        if (thM24exceptionOrNullimpl23 != null) {
                                            s0.a aVar31 = s0.a;
                                            aVar31.h("Fallback for attribute " + str6 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                            aVar31.d(thM24exceptionOrNullimpl23);
                                            throw th34;
                                        }
                                        iVar7 = iVar14;
                                        objM21constructorimpl9 = Result.m21constructorimpl(objM21constructorimpl8);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl9)) {
                                            if (objM21constructorimpl9 == null) {
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonElement4 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl9 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) objM21constructorimpl9);
                                            } else if (objM21constructorimpl9 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) objM21constructorimpl9);
                                            } else if (objM21constructorimpl9 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) objM21constructorimpl9);
                                            } else {
                                                if (objM21constructorimpl9 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl9);
                                                }
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonElement4 = (JsonElement) objM21constructorimpl9;
                                            }
                                            jsonObjectBuilderH4.put(str6, jsonElement4);
                                        }
                                        thM24exceptionOrNullimpl10 = Result.m24exceptionOrNullimpl(objM21constructorimpl9);
                                        if (thM24exceptionOrNullimpl10 != null) {
                                            s0.a aVar11114 = s0.a;
                                            aVar11114.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                            aVar11114.d(thM24exceptionOrNullimpl10);
                                            b0.i.k(iVar6, str6, thM24exceptionOrNullimpl10);
                                        }
                                        iVar6 = iVar7;
                                        bundle5 = r3.p;
                                        str7 = "status";
                                        dVarF5 = b0.i.f(iVar6, "status", CollectionsKt.emptyList());
                                        if (dVarF5 == null) {
                                            iVar6.j().add(dVarF5);
                                            int iN1119 = n();
                                            int iL113 = (iN1119 * (l() + iN1119)) % m();
                                            iVar10 = iVar6;
                                            i7 = 1;
                                        } else {
                                            Result.Companion companion1115 = Result.INSTANCE;
                                            i9 = bundle5.getInt("status", -1);
                                            str8 = "BATTERY_STATUS_UNKNOWN";
                                            i7 = 1;
                                            if (i9 != 1) {
                                                if (i9 == 2) {
                                                    str8 = "BATTERY_STATUS_CHARGING";
                                                } else if (i9 == 3) {
                                                    str8 = "BATTERY_STATUS_DISCHARGING";
                                                } else if (i9 == 4) {
                                                    str8 = "BATTERY_STATUS_NOT_CHARGING";
                                                } else if (i9 == 5) {
                                                    str8 = "BATTERY_STATUS_FULL";
                                                }
                                            }
                                            objM21constructorimpl10 = Result.m21constructorimpl(str8);
                                            thM24exceptionOrNullimpl9 = Result.m24exceptionOrNullimpl(objM21constructorimpl10);
                                            if (thM24exceptionOrNullimpl9 != null) {
                                                throw thM24exceptionOrNullimpl9;
                                            }
                                            i8 = i7;
                                            iVar8 = iVar6;
                                            iVar9 = iVar8;
                                            objM21constructorimpl11 = Result.m21constructorimpl(objM21constructorimpl10);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl11)) {
                                                if (objM21constructorimpl11 == null) {
                                                    jsonObjectBuilderH5 = b0.i.h(iVar8);
                                                    jsonElement5 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl11 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (String) objM21constructorimpl11);
                                                } else if (objM21constructorimpl11 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Number) objM21constructorimpl11);
                                                } else if (objM21constructorimpl11 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Boolean) objM21constructorimpl11);
                                                } else {
                                                    if (!(objM21constructorimpl11 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl11);
                                                    }
                                                    jsonObjectBuilderH5 = b0.i.h(iVar8);
                                                    jsonElement5 = (JsonElement) objM21constructorimpl11;
                                                }
                                                jsonObjectBuilderH5.put(str7, jsonElement5);
                                            }
                                            thM24exceptionOrNullimpl12 = Result.m24exceptionOrNullimpl(objM21constructorimpl11);
                                            if (thM24exceptionOrNullimpl12 != null) {
                                                s0.a aVar214 = s0.a;
                                                aVar214.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                                aVar214.d(thM24exceptionOrNullimpl12);
                                                b0.i.k(iVar8, str7, thM24exceptionOrNullimpl12);
                                            }
                                            iVar10 = iVar9;
                                        }
                                        bundle6 = r3.p;
                                        str9 = "technology";
                                        dVarF6 = b0.i.f(iVar10, "technology", CollectionsKt.emptyList());
                                        if (dVarF6 == null) {
                                            iVar10.j().add(dVarF6);
                                        } else {
                                            Result.Companion companion21110 = Result.INSTANCE;
                                            objM21constructorimpl12 = Result.m21constructorimpl(bundle6.getString("technology", null));
                                            thM24exceptionOrNullimpl11 = Result.m24exceptionOrNullimpl(objM21constructorimpl12);
                                            if (thM24exceptionOrNullimpl11 != null) {
                                                throw thM24exceptionOrNullimpl11;
                                            }
                                            i10 = i7;
                                            iVar11 = iVar10;
                                            objM21constructorimpl13 = Result.m21constructorimpl(objM21constructorimpl12);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl13)) {
                                                if (objM21constructorimpl13 == null) {
                                                    jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                    jsonElement6 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl13 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) objM21constructorimpl13);
                                                } else if (objM21constructorimpl13 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) objM21constructorimpl13);
                                                } else if (objM21constructorimpl13 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) objM21constructorimpl13);
                                                } else {
                                                    if (objM21constructorimpl13 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl13);
                                                    }
                                                    jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                    jsonElement6 = (JsonElement) objM21constructorimpl13;
                                                }
                                                jsonObjectBuilderH6.put(str9, jsonElement6);
                                            }
                                            thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                            if (thM24exceptionOrNullimpl14 != null) {
                                                s0.a aVar215 = s0.a;
                                                aVar215.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                                aVar215.d(thM24exceptionOrNullimpl14);
                                                b0.i.k(iVar10, str9, thM24exceptionOrNullimpl14);
                                            }
                                            iVar10 = iVar11;
                                            Result.Companion companion21111 = Result.INSTANCE;
                                            objM21constructorimpl13 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                            if (Result.m28isSuccessimpl(objM21constructorimpl13)) {
                                                if (objM21constructorimpl13 == null) {
                                                    jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                    jsonElement6 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl13 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) objM21constructorimpl13);
                                                } else if (objM21constructorimpl13 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) objM21constructorimpl13);
                                                } else if (objM21constructorimpl13 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) objM21constructorimpl13);
                                                } else {
                                                    if (objM21constructorimpl13 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl13);
                                                    }
                                                    jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                    jsonElement6 = (JsonElement) objM21constructorimpl13;
                                                }
                                                jsonObjectBuilderH6.put(str9, jsonElement6);
                                            }
                                            thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                            if (thM24exceptionOrNullimpl14 != null) {
                                                s0.a aVar216 = s0.a;
                                                aVar216.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                                aVar216.d(thM24exceptionOrNullimpl14);
                                                b0.i.k(iVar10, str9, thM24exceptionOrNullimpl14);
                                            }
                                            iVar10 = iVar11;
                                        }
                                        bundle7 = r3.p;
                                        str10 = "temperature";
                                        dVarF7 = b0.i.f(iVar10, "temperature", CollectionsKt.emptyList());
                                        if (dVarF7 == null) {
                                            iVar10.j().add(dVarF7);
                                        } else {
                                            Result.Companion companion21112 = Result.INSTANCE;
                                            objM21constructorimpl14 = Result.m21constructorimpl(Boxing.boxInt(bundle7.getInt("temperature", 0)));
                                            thM24exceptionOrNullimpl13 = Result.m24exceptionOrNullimpl(objM21constructorimpl14);
                                            if (thM24exceptionOrNullimpl13 != null) {
                                                throw thM24exceptionOrNullimpl13;
                                            }
                                            i11 = i7;
                                            iVar12 = iVar10;
                                            objM21constructorimpl15 = Result.m21constructorimpl(objM21constructorimpl14);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                                if (objM21constructorimpl15 == null) {
                                                    jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                    jsonElement7 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl15 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) objM21constructorimpl15);
                                                } else if (objM21constructorimpl15 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) objM21constructorimpl15);
                                                } else if (objM21constructorimpl15 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) objM21constructorimpl15);
                                                } else {
                                                    if (objM21constructorimpl15 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                    }
                                                    jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                    jsonElement7 = (JsonElement) objM21constructorimpl15;
                                                }
                                                jsonObjectBuilderH7.put(str10, jsonElement7);
                                            }
                                            thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                            if (thM24exceptionOrNullimpl16 != null) {
                                                s0.a aVar11115 = s0.a;
                                                aVar11115.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                                aVar11115.d(thM24exceptionOrNullimpl16);
                                                b0.i.k(iVar10, str10, thM24exceptionOrNullimpl16);
                                            }
                                            iVar10 = iVar12;
                                            Result.Companion companion21113 = Result.INSTANCE;
                                            objM21constructorimpl15 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                            if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                                if (objM21constructorimpl15 == null) {
                                                    jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                    jsonElement7 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl15 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) objM21constructorimpl15);
                                                } else if (objM21constructorimpl15 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) objM21constructorimpl15);
                                                } else if (objM21constructorimpl15 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) objM21constructorimpl15);
                                                } else {
                                                    if (objM21constructorimpl15 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                    }
                                                    jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                    jsonElement7 = (JsonElement) objM21constructorimpl15;
                                                }
                                                jsonObjectBuilderH7.put(str10, jsonElement7);
                                            }
                                            thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                            if (thM24exceptionOrNullimpl16 != null) {
                                                s0.a aVar11116 = s0.a;
                                                aVar11116.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                                aVar11116.d(thM24exceptionOrNullimpl16);
                                                b0.i.k(iVar10, str10, thM24exceptionOrNullimpl16);
                                            }
                                            iVar10 = iVar12;
                                        }
                                        bundle8 = r3.p;
                                        dVarF8 = b0.i.f(iVar10, "voltage", CollectionsKt.emptyList());
                                        if (dVarF8 == null) {
                                            iVar10.j().add(dVarF8);
                                        } else {
                                            Result.Companion companion21114 = Result.INSTANCE;
                                            objM21constructorimpl17 = Result.m21constructorimpl(Boxing.boxInt(bundle8.getInt("voltage", 0)));
                                            thM24exceptionOrNullimpl15 = Result.m24exceptionOrNullimpl(objM21constructorimpl17);
                                            if (thM24exceptionOrNullimpl15 != null) {
                                                throw thM24exceptionOrNullimpl15;
                                            }
                                            r1 = "voltage";
                                            i12 = i7;
                                            iVar13 = iVar10;
                                            objM21constructorimpl16 = Result.m21constructorimpl(objM21constructorimpl17);
                                            r2 = r1;
                                            if (Result.m28isSuccessimpl(objM21constructorimpl16)) {
                                                if (objM21constructorimpl16 == null) {
                                                    JsonObjectBuilder jsonObjectBuilderH16 = b0.i.h(iVar13);
                                                    jsonElement8 = JsonNull.INSTANCE;
                                                    H = jsonObjectBuilderH16;
                                                } else if (objM21constructorimpl16 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) objM21constructorimpl16);
                                                } else if (objM21constructorimpl16 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) objM21constructorimpl16);
                                                } else if (objM21constructorimpl16 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) objM21constructorimpl16);
                                                } else {
                                                    if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                                                    }
                                                    jsonElement8 = (JsonElement) objM21constructorimpl16;
                                                    H = b0.i.h(iVar13);
                                                }
                                                H.put(r2, jsonElement8);
                                            }
                                            thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                                            if (thM24exceptionOrNullimpl17 != null) {
                                                int iN11110 = ((n() + l()) * n()) % m();
                                                k();
                                                s0.a aVar11117 = s0.a;
                                                aVar11117.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                                aVar11117.d(thM24exceptionOrNullimpl17);
                                                b0.i.k(iVar13, r2, thM24exceptionOrNullimpl17);
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    } catch (Throwable th36) {
                                        th = th36;
                                        iVar7 = iVar14;
                                    }
                                    Result.Companion companion1116 = Result.INSTANCE;
                                    objM21constructorimpl9 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                    if (Result.m28isSuccessimpl(objM21constructorimpl9)) {
                                        if (objM21constructorimpl9 == null) {
                                            jsonObjectBuilderH4 = b0.i.h(iVar6);
                                            jsonElement4 = JsonNull.INSTANCE;
                                        } else if (objM21constructorimpl9 instanceof String) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) objM21constructorimpl9);
                                        } else if (objM21constructorimpl9 instanceof Number) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) objM21constructorimpl9);
                                        } else if (objM21constructorimpl9 instanceof Boolean) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) objM21constructorimpl9);
                                        } else {
                                            if (objM21constructorimpl9 instanceof JsonElement) {
                                                throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl9);
                                            }
                                            jsonObjectBuilderH4 = b0.i.h(iVar6);
                                            jsonElement4 = (JsonElement) objM21constructorimpl9;
                                        }
                                        jsonObjectBuilderH4.put(str6, jsonElement4);
                                    }
                                    thM24exceptionOrNullimpl10 = Result.m24exceptionOrNullimpl(objM21constructorimpl9);
                                    if (thM24exceptionOrNullimpl10 != null) {
                                        s0.a aVar11118 = s0.a;
                                        aVar11118.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                        aVar11118.d(thM24exceptionOrNullimpl10);
                                        b0.i.k(iVar6, str6, thM24exceptionOrNullimpl10);
                                    }
                                    iVar6 = iVar7;
                                    bundle5 = r3.p;
                                    str7 = "status";
                                    dVarF5 = b0.i.f(iVar6, "status", CollectionsKt.emptyList());
                                    if (dVarF5 == null) {
                                        iVar6.j().add(dVarF5);
                                        int iN11111 = n();
                                        int iL114 = (iN11111 * (l() + iN11111)) % m();
                                        iVar10 = iVar6;
                                        i7 = 1;
                                    } else {
                                        Result.Companion companion1117 = Result.INSTANCE;
                                        i9 = bundle5.getInt("status", -1);
                                        str8 = "BATTERY_STATUS_UNKNOWN";
                                        i7 = 1;
                                        if (i9 != 1) {
                                            if (i9 == 2) {
                                                str8 = "BATTERY_STATUS_CHARGING";
                                            } else if (i9 == 3) {
                                                str8 = "BATTERY_STATUS_DISCHARGING";
                                            } else if (i9 == 4) {
                                                str8 = "BATTERY_STATUS_NOT_CHARGING";
                                            } else if (i9 == 5) {
                                                str8 = "BATTERY_STATUS_FULL";
                                            }
                                        }
                                        objM21constructorimpl10 = Result.m21constructorimpl(str8);
                                        thM24exceptionOrNullimpl9 = Result.m24exceptionOrNullimpl(objM21constructorimpl10);
                                        if (thM24exceptionOrNullimpl9 != null) {
                                            throw thM24exceptionOrNullimpl9;
                                        }
                                        i8 = i7;
                                        iVar8 = iVar6;
                                        iVar9 = iVar8;
                                        objM21constructorimpl11 = Result.m21constructorimpl(objM21constructorimpl10);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl11)) {
                                            if (objM21constructorimpl11 == null) {
                                                jsonObjectBuilderH5 = b0.i.h(iVar8);
                                                jsonElement5 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl11 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (String) objM21constructorimpl11);
                                            } else if (objM21constructorimpl11 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Number) objM21constructorimpl11);
                                            } else if (objM21constructorimpl11 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Boolean) objM21constructorimpl11);
                                            } else {
                                                if (!(objM21constructorimpl11 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl11);
                                                }
                                                jsonObjectBuilderH5 = b0.i.h(iVar8);
                                                jsonElement5 = (JsonElement) objM21constructorimpl11;
                                            }
                                            jsonObjectBuilderH5.put(str7, jsonElement5);
                                        }
                                        thM24exceptionOrNullimpl12 = Result.m24exceptionOrNullimpl(objM21constructorimpl11);
                                        if (thM24exceptionOrNullimpl12 != null) {
                                            s0.a aVar217 = s0.a;
                                            aVar217.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                            aVar217.d(thM24exceptionOrNullimpl12);
                                            b0.i.k(iVar8, str7, thM24exceptionOrNullimpl12);
                                        }
                                        iVar10 = iVar9;
                                    }
                                    bundle6 = r3.p;
                                    str9 = "technology";
                                    dVarF6 = b0.i.f(iVar10, "technology", CollectionsKt.emptyList());
                                    if (dVarF6 == null) {
                                        iVar10.j().add(dVarF6);
                                    } else {
                                        Result.Companion companion21115 = Result.INSTANCE;
                                        objM21constructorimpl12 = Result.m21constructorimpl(bundle6.getString("technology", null));
                                        thM24exceptionOrNullimpl11 = Result.m24exceptionOrNullimpl(objM21constructorimpl12);
                                        if (thM24exceptionOrNullimpl11 != null) {
                                            throw thM24exceptionOrNullimpl11;
                                        }
                                        i10 = i7;
                                        iVar11 = iVar10;
                                        objM21constructorimpl13 = Result.m21constructorimpl(objM21constructorimpl12);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl13)) {
                                            if (objM21constructorimpl13 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl13 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) objM21constructorimpl13);
                                            } else {
                                                if (objM21constructorimpl13 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl13);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = (JsonElement) objM21constructorimpl13;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonElement6);
                                        }
                                        thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                        if (thM24exceptionOrNullimpl14 != null) {
                                            s0.a aVar218 = s0.a;
                                            aVar218.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar218.d(thM24exceptionOrNullimpl14);
                                            b0.i.k(iVar10, str9, thM24exceptionOrNullimpl14);
                                        }
                                        iVar10 = iVar11;
                                        Result.Companion companion21116 = Result.INSTANCE;
                                        objM21constructorimpl13 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        if (Result.m28isSuccessimpl(objM21constructorimpl13)) {
                                            if (objM21constructorimpl13 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl13 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) objM21constructorimpl13);
                                            } else {
                                                if (objM21constructorimpl13 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl13);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = (JsonElement) objM21constructorimpl13;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonElement6);
                                        }
                                        thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                        if (thM24exceptionOrNullimpl14 != null) {
                                            s0.a aVar219 = s0.a;
                                            aVar219.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar219.d(thM24exceptionOrNullimpl14);
                                            b0.i.k(iVar10, str9, thM24exceptionOrNullimpl14);
                                        }
                                        iVar10 = iVar11;
                                    }
                                    bundle7 = r3.p;
                                    str10 = "temperature";
                                    dVarF7 = b0.i.f(iVar10, "temperature", CollectionsKt.emptyList());
                                    if (dVarF7 == null) {
                                        iVar10.j().add(dVarF7);
                                    } else {
                                        Result.Companion companion21117 = Result.INSTANCE;
                                        objM21constructorimpl14 = Result.m21constructorimpl(Boxing.boxInt(bundle7.getInt("temperature", 0)));
                                        thM24exceptionOrNullimpl13 = Result.m24exceptionOrNullimpl(objM21constructorimpl14);
                                        if (thM24exceptionOrNullimpl13 != null) {
                                            throw thM24exceptionOrNullimpl13;
                                        }
                                        i11 = i7;
                                        iVar12 = iVar10;
                                        objM21constructorimpl15 = Result.m21constructorimpl(objM21constructorimpl14);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                            if (objM21constructorimpl15 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl15 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) objM21constructorimpl15);
                                            } else {
                                                if (objM21constructorimpl15 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = (JsonElement) objM21constructorimpl15;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonElement7);
                                        }
                                        thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                        if (thM24exceptionOrNullimpl16 != null) {
                                            s0.a aVar11119 = s0.a;
                                            aVar11119.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar11119.d(thM24exceptionOrNullimpl16);
                                            b0.i.k(iVar10, str10, thM24exceptionOrNullimpl16);
                                        }
                                        iVar10 = iVar12;
                                        Result.Companion companion21118 = Result.INSTANCE;
                                        objM21constructorimpl15 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                            if (objM21constructorimpl15 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl15 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) objM21constructorimpl15);
                                            } else {
                                                if (objM21constructorimpl15 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = (JsonElement) objM21constructorimpl15;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonElement7);
                                        }
                                        thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                        if (thM24exceptionOrNullimpl16 != null) {
                                            s0.a aVar111110 = s0.a;
                                            aVar111110.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar111110.d(thM24exceptionOrNullimpl16);
                                            b0.i.k(iVar10, str10, thM24exceptionOrNullimpl16);
                                        }
                                        iVar10 = iVar12;
                                    }
                                    bundle8 = r3.p;
                                    dVarF8 = b0.i.f(iVar10, "voltage", CollectionsKt.emptyList());
                                    if (dVarF8 == null) {
                                        iVar10.j().add(dVarF8);
                                    } else {
                                        Result.Companion companion21119 = Result.INSTANCE;
                                        objM21constructorimpl17 = Result.m21constructorimpl(Boxing.boxInt(bundle8.getInt("voltage", 0)));
                                        thM24exceptionOrNullimpl15 = Result.m24exceptionOrNullimpl(objM21constructorimpl17);
                                        if (thM24exceptionOrNullimpl15 != null) {
                                            throw thM24exceptionOrNullimpl15;
                                        }
                                        r1 = "voltage";
                                        i12 = i7;
                                        iVar13 = iVar10;
                                        objM21constructorimpl16 = Result.m21constructorimpl(objM21constructorimpl17);
                                        r2 = r1;
                                        if (Result.m28isSuccessimpl(objM21constructorimpl16)) {
                                            if (objM21constructorimpl16 == null) {
                                                JsonObjectBuilder jsonObjectBuilderH17 = b0.i.h(iVar13);
                                                jsonElement8 = JsonNull.INSTANCE;
                                                H = jsonObjectBuilderH17;
                                            } else if (objM21constructorimpl16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) objM21constructorimpl16);
                                            } else if (objM21constructorimpl16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) objM21constructorimpl16);
                                            } else if (objM21constructorimpl16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) objM21constructorimpl16);
                                            } else {
                                                if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                                                }
                                                jsonElement8 = (JsonElement) objM21constructorimpl16;
                                                H = b0.i.h(iVar13);
                                            }
                                            H.put(r2, jsonElement8);
                                        }
                                        thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                                        if (thM24exceptionOrNullimpl17 != null) {
                                            int iN11112 = ((n() + l()) * n()) % m();
                                            k();
                                            s0.a aVar111111 = s0.a;
                                            aVar111111.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                            aVar111111.d(thM24exceptionOrNullimpl17);
                                            b0.i.k(iVar13, r2, thM24exceptionOrNullimpl17);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                case 6:
                                    i8 = r3.m;
                                    Throwable th37 = (Throwable) r3.l;
                                    iVar8 = (b0.i) r3.k;
                                    str7 = (String) r3.j;
                                    iVar9 = (b0.i) r3.o;
                                    try {
                                        try {
                                            ResultKt.throwOnFailure(obj);
                                            objM21constructorimpl10 = Result.m21constructorimpl(obj);
                                        } catch (Throwable th38) {
                                            th = th38;
                                            i7 = 1;
                                        }
                                        break;
                                    } catch (Throwable th39) {
                                        Result.Companion companion40 = Result.INSTANCE;
                                        objM21constructorimpl10 = Result.m21constructorimpl(ResultKt.createFailure(th39));
                                    }
                                    Throwable thM24exceptionOrNullimpl24 = Result.m24exceptionOrNullimpl(objM21constructorimpl10);
                                    if (thM24exceptionOrNullimpl24 != null) {
                                        s0.a aVar32 = s0.a;
                                        aVar32.h("Fallback for attribute " + str7 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                        aVar32.d(thM24exceptionOrNullimpl24);
                                        throw th37;
                                    }
                                    i7 = 1;
                                    objM21constructorimpl11 = Result.m21constructorimpl(objM21constructorimpl10);
                                    if (Result.m28isSuccessimpl(objM21constructorimpl11)) {
                                        if (objM21constructorimpl11 == null) {
                                            jsonObjectBuilderH5 = b0.i.h(iVar8);
                                            jsonElement5 = JsonNull.INSTANCE;
                                        } else if (objM21constructorimpl11 instanceof String) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (String) objM21constructorimpl11);
                                        } else if (objM21constructorimpl11 instanceof Number) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Number) objM21constructorimpl11);
                                        } else if (objM21constructorimpl11 instanceof Boolean) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Boolean) objM21constructorimpl11);
                                        } else {
                                            if (!(objM21constructorimpl11 instanceof JsonElement)) {
                                                throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl11);
                                            }
                                            jsonObjectBuilderH5 = b0.i.h(iVar8);
                                            jsonElement5 = (JsonElement) objM21constructorimpl11;
                                        }
                                        jsonObjectBuilderH5.put(str7, jsonElement5);
                                    }
                                    thM24exceptionOrNullimpl12 = Result.m24exceptionOrNullimpl(objM21constructorimpl11);
                                    if (thM24exceptionOrNullimpl12 != null) {
                                        s0.a aVar2110 = s0.a;
                                        aVar2110.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                        aVar2110.d(thM24exceptionOrNullimpl12);
                                        b0.i.k(iVar8, str7, thM24exceptionOrNullimpl12);
                                    }
                                    iVar10 = iVar9;
                                    bundle6 = r3.p;
                                    str9 = "technology";
                                    dVarF6 = b0.i.f(iVar10, "technology", CollectionsKt.emptyList());
                                    if (dVarF6 == null) {
                                        iVar10.j().add(dVarF6);
                                    } else {
                                        Result.Companion companion211110 = Result.INSTANCE;
                                        objM21constructorimpl12 = Result.m21constructorimpl(bundle6.getString("technology", null));
                                        thM24exceptionOrNullimpl11 = Result.m24exceptionOrNullimpl(objM21constructorimpl12);
                                        if (thM24exceptionOrNullimpl11 != null) {
                                            throw thM24exceptionOrNullimpl11;
                                        }
                                        i10 = i7;
                                        iVar11 = iVar10;
                                        objM21constructorimpl13 = Result.m21constructorimpl(objM21constructorimpl12);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl13)) {
                                            if (objM21constructorimpl13 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl13 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) objM21constructorimpl13);
                                            } else {
                                                if (objM21constructorimpl13 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl13);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = (JsonElement) objM21constructorimpl13;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonElement6);
                                        }
                                        thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                        if (thM24exceptionOrNullimpl14 != null) {
                                            s0.a aVar2111 = s0.a;
                                            aVar2111.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar2111.d(thM24exceptionOrNullimpl14);
                                            b0.i.k(iVar10, str9, thM24exceptionOrNullimpl14);
                                        }
                                        iVar10 = iVar11;
                                        Result.Companion companion211111 = Result.INSTANCE;
                                        objM21constructorimpl13 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        if (Result.m28isSuccessimpl(objM21constructorimpl13)) {
                                            if (objM21constructorimpl13 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl13 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) objM21constructorimpl13);
                                            } else {
                                                if (objM21constructorimpl13 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl13);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = (JsonElement) objM21constructorimpl13;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonElement6);
                                        }
                                        thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                        if (thM24exceptionOrNullimpl14 != null) {
                                            s0.a aVar2112 = s0.a;
                                            aVar2112.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar2112.d(thM24exceptionOrNullimpl14);
                                            b0.i.k(iVar10, str9, thM24exceptionOrNullimpl14);
                                        }
                                        iVar10 = iVar11;
                                    }
                                    bundle7 = r3.p;
                                    str10 = "temperature";
                                    dVarF7 = b0.i.f(iVar10, "temperature", CollectionsKt.emptyList());
                                    if (dVarF7 == null) {
                                        iVar10.j().add(dVarF7);
                                    } else {
                                        Result.Companion companion211112 = Result.INSTANCE;
                                        objM21constructorimpl14 = Result.m21constructorimpl(Boxing.boxInt(bundle7.getInt("temperature", 0)));
                                        thM24exceptionOrNullimpl13 = Result.m24exceptionOrNullimpl(objM21constructorimpl14);
                                        if (thM24exceptionOrNullimpl13 != null) {
                                            throw thM24exceptionOrNullimpl13;
                                        }
                                        i11 = i7;
                                        iVar12 = iVar10;
                                        objM21constructorimpl15 = Result.m21constructorimpl(objM21constructorimpl14);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                            if (objM21constructorimpl15 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl15 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) objM21constructorimpl15);
                                            } else {
                                                if (objM21constructorimpl15 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = (JsonElement) objM21constructorimpl15;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonElement7);
                                        }
                                        thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                        if (thM24exceptionOrNullimpl16 != null) {
                                            s0.a aVar111112 = s0.a;
                                            aVar111112.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar111112.d(thM24exceptionOrNullimpl16);
                                            b0.i.k(iVar10, str10, thM24exceptionOrNullimpl16);
                                        }
                                        iVar10 = iVar12;
                                        Result.Companion companion211113 = Result.INSTANCE;
                                        objM21constructorimpl15 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                            if (objM21constructorimpl15 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl15 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) objM21constructorimpl15);
                                            } else {
                                                if (objM21constructorimpl15 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = (JsonElement) objM21constructorimpl15;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonElement7);
                                        }
                                        thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                        if (thM24exceptionOrNullimpl16 != null) {
                                            s0.a aVar111113 = s0.a;
                                            aVar111113.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar111113.d(thM24exceptionOrNullimpl16);
                                            b0.i.k(iVar10, str10, thM24exceptionOrNullimpl16);
                                        }
                                        iVar10 = iVar12;
                                    }
                                    bundle8 = r3.p;
                                    dVarF8 = b0.i.f(iVar10, "voltage", CollectionsKt.emptyList());
                                    if (dVarF8 == null) {
                                        iVar10.j().add(dVarF8);
                                    } else {
                                        Result.Companion companion211114 = Result.INSTANCE;
                                        objM21constructorimpl17 = Result.m21constructorimpl(Boxing.boxInt(bundle8.getInt("voltage", 0)));
                                        thM24exceptionOrNullimpl15 = Result.m24exceptionOrNullimpl(objM21constructorimpl17);
                                        if (thM24exceptionOrNullimpl15 != null) {
                                            throw thM24exceptionOrNullimpl15;
                                        }
                                        r1 = "voltage";
                                        i12 = i7;
                                        iVar13 = iVar10;
                                        objM21constructorimpl16 = Result.m21constructorimpl(objM21constructorimpl17);
                                        r2 = r1;
                                        if (Result.m28isSuccessimpl(objM21constructorimpl16)) {
                                            if (objM21constructorimpl16 == null) {
                                                JsonObjectBuilder jsonObjectBuilderH18 = b0.i.h(iVar13);
                                                jsonElement8 = JsonNull.INSTANCE;
                                                H = jsonObjectBuilderH18;
                                            } else if (objM21constructorimpl16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) objM21constructorimpl16);
                                            } else if (objM21constructorimpl16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) objM21constructorimpl16);
                                            } else if (objM21constructorimpl16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) objM21constructorimpl16);
                                            } else {
                                                if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                                                }
                                                jsonElement8 = (JsonElement) objM21constructorimpl16;
                                                H = b0.i.h(iVar13);
                                            }
                                            H.put(r2, jsonElement8);
                                        }
                                        thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                                        if (thM24exceptionOrNullimpl17 != null) {
                                            int iN11113 = ((n() + l()) * n()) % m();
                                            k();
                                            s0.a aVar111114 = s0.a;
                                            aVar111114.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                            aVar111114.d(thM24exceptionOrNullimpl17);
                                            b0.i.k(iVar13, r2, thM24exceptionOrNullimpl17);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                    Result.Companion companion120 = Result.INSTANCE;
                                    objM21constructorimpl11 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                    if (Result.m28isSuccessimpl(objM21constructorimpl11)) {
                                        if (objM21constructorimpl11 == null) {
                                            jsonObjectBuilderH5 = b0.i.h(iVar8);
                                            jsonElement5 = JsonNull.INSTANCE;
                                        } else if (objM21constructorimpl11 instanceof String) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (String) objM21constructorimpl11);
                                        } else if (objM21constructorimpl11 instanceof Number) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Number) objM21constructorimpl11);
                                        } else if (objM21constructorimpl11 instanceof Boolean) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Boolean) objM21constructorimpl11);
                                        } else {
                                            if (!(objM21constructorimpl11 instanceof JsonElement)) {
                                                throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl11);
                                            }
                                            jsonObjectBuilderH5 = b0.i.h(iVar8);
                                            jsonElement5 = (JsonElement) objM21constructorimpl11;
                                        }
                                        jsonObjectBuilderH5.put(str7, jsonElement5);
                                    }
                                    thM24exceptionOrNullimpl12 = Result.m24exceptionOrNullimpl(objM21constructorimpl11);
                                    if (thM24exceptionOrNullimpl12 != null) {
                                        s0.a aVar2113 = s0.a;
                                        aVar2113.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                        aVar2113.d(thM24exceptionOrNullimpl12);
                                        b0.i.k(iVar8, str7, thM24exceptionOrNullimpl12);
                                    }
                                    iVar10 = iVar9;
                                    bundle6 = r3.p;
                                    str9 = "technology";
                                    dVarF6 = b0.i.f(iVar10, "technology", CollectionsKt.emptyList());
                                    if (dVarF6 == null) {
                                        iVar10.j().add(dVarF6);
                                    } else {
                                        Result.Companion companion211115 = Result.INSTANCE;
                                        objM21constructorimpl12 = Result.m21constructorimpl(bundle6.getString("technology", null));
                                        thM24exceptionOrNullimpl11 = Result.m24exceptionOrNullimpl(objM21constructorimpl12);
                                        if (thM24exceptionOrNullimpl11 != null) {
                                            throw thM24exceptionOrNullimpl11;
                                        }
                                        i10 = i7;
                                        iVar11 = iVar10;
                                        objM21constructorimpl13 = Result.m21constructorimpl(objM21constructorimpl12);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl13)) {
                                            if (objM21constructorimpl13 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl13 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) objM21constructorimpl13);
                                            } else {
                                                if (objM21constructorimpl13 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl13);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = (JsonElement) objM21constructorimpl13;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonElement6);
                                        }
                                        thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                        if (thM24exceptionOrNullimpl14 != null) {
                                            s0.a aVar2114 = s0.a;
                                            aVar2114.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar2114.d(thM24exceptionOrNullimpl14);
                                            b0.i.k(iVar10, str9, thM24exceptionOrNullimpl14);
                                        }
                                        iVar10 = iVar11;
                                        Result.Companion companion211116 = Result.INSTANCE;
                                        objM21constructorimpl13 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        if (Result.m28isSuccessimpl(objM21constructorimpl13)) {
                                            if (objM21constructorimpl13 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl13 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) objM21constructorimpl13);
                                            } else {
                                                if (objM21constructorimpl13 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl13);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = (JsonElement) objM21constructorimpl13;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonElement6);
                                        }
                                        thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                        if (thM24exceptionOrNullimpl14 != null) {
                                            s0.a aVar2115 = s0.a;
                                            aVar2115.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar2115.d(thM24exceptionOrNullimpl14);
                                            b0.i.k(iVar10, str9, thM24exceptionOrNullimpl14);
                                        }
                                        iVar10 = iVar11;
                                    }
                                    bundle7 = r3.p;
                                    str10 = "temperature";
                                    dVarF7 = b0.i.f(iVar10, "temperature", CollectionsKt.emptyList());
                                    if (dVarF7 == null) {
                                        iVar10.j().add(dVarF7);
                                    } else {
                                        Result.Companion companion211117 = Result.INSTANCE;
                                        objM21constructorimpl14 = Result.m21constructorimpl(Boxing.boxInt(bundle7.getInt("temperature", 0)));
                                        thM24exceptionOrNullimpl13 = Result.m24exceptionOrNullimpl(objM21constructorimpl14);
                                        if (thM24exceptionOrNullimpl13 != null) {
                                            throw thM24exceptionOrNullimpl13;
                                        }
                                        i11 = i7;
                                        iVar12 = iVar10;
                                        objM21constructorimpl15 = Result.m21constructorimpl(objM21constructorimpl14);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                            if (objM21constructorimpl15 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl15 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) objM21constructorimpl15);
                                            } else {
                                                if (objM21constructorimpl15 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = (JsonElement) objM21constructorimpl15;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonElement7);
                                        }
                                        thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                        if (thM24exceptionOrNullimpl16 != null) {
                                            s0.a aVar111115 = s0.a;
                                            aVar111115.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar111115.d(thM24exceptionOrNullimpl16);
                                            b0.i.k(iVar10, str10, thM24exceptionOrNullimpl16);
                                        }
                                        iVar10 = iVar12;
                                        Result.Companion companion211118 = Result.INSTANCE;
                                        objM21constructorimpl15 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                            if (objM21constructorimpl15 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl15 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) objM21constructorimpl15);
                                            } else {
                                                if (objM21constructorimpl15 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = (JsonElement) objM21constructorimpl15;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonElement7);
                                        }
                                        thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                        if (thM24exceptionOrNullimpl16 != null) {
                                            s0.a aVar111116 = s0.a;
                                            aVar111116.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar111116.d(thM24exceptionOrNullimpl16);
                                            b0.i.k(iVar10, str10, thM24exceptionOrNullimpl16);
                                        }
                                        iVar10 = iVar12;
                                    }
                                    bundle8 = r3.p;
                                    dVarF8 = b0.i.f(iVar10, "voltage", CollectionsKt.emptyList());
                                    if (dVarF8 == null) {
                                        iVar10.j().add(dVarF8);
                                    } else {
                                        Result.Companion companion211119 = Result.INSTANCE;
                                        objM21constructorimpl17 = Result.m21constructorimpl(Boxing.boxInt(bundle8.getInt("voltage", 0)));
                                        thM24exceptionOrNullimpl15 = Result.m24exceptionOrNullimpl(objM21constructorimpl17);
                                        if (thM24exceptionOrNullimpl15 != null) {
                                            throw thM24exceptionOrNullimpl15;
                                        }
                                        r1 = "voltage";
                                        i12 = i7;
                                        iVar13 = iVar10;
                                        objM21constructorimpl16 = Result.m21constructorimpl(objM21constructorimpl17);
                                        r2 = r1;
                                        if (Result.m28isSuccessimpl(objM21constructorimpl16)) {
                                            if (objM21constructorimpl16 == null) {
                                                JsonObjectBuilder jsonObjectBuilderH19 = b0.i.h(iVar13);
                                                jsonElement8 = JsonNull.INSTANCE;
                                                H = jsonObjectBuilderH19;
                                            } else if (objM21constructorimpl16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) objM21constructorimpl16);
                                            } else if (objM21constructorimpl16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) objM21constructorimpl16);
                                            } else if (objM21constructorimpl16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) objM21constructorimpl16);
                                            } else {
                                                if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                                                }
                                                jsonElement8 = (JsonElement) objM21constructorimpl16;
                                                H = b0.i.h(iVar13);
                                            }
                                            H.put(r2, jsonElement8);
                                        }
                                        thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                                        if (thM24exceptionOrNullimpl17 != null) {
                                            int iN11114 = ((n() + l()) * n()) % m();
                                            k();
                                            s0.a aVar111117 = s0.a;
                                            aVar111117.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                            aVar111117.d(thM24exceptionOrNullimpl17);
                                            b0.i.k(iVar13, r2, thM24exceptionOrNullimpl17);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                case 7:
                                    i10 = r3.m;
                                    Throwable th40 = (Throwable) r3.l;
                                    iVar10 = (b0.i) r3.k;
                                    str9 = (String) r3.j;
                                    int iN25 = ((n() + l()) * n()) % m();
                                    k();
                                    iVar11 = (b0.i) r3.o;
                                    try {
                                        try {
                                            ResultKt.throwOnFailure(obj);
                                            objM21constructorimpl12 = Result.m21constructorimpl(obj);
                                            break;
                                        } catch (Throwable th41) {
                                            Result.Companion companion41 = Result.INSTANCE;
                                            objM21constructorimpl12 = Result.m21constructorimpl(ResultKt.createFailure(th41));
                                        }
                                        int iN26 = n();
                                        int iL20 = (iN26 * (l() + iN26)) % m();
                                        Throwable thM24exceptionOrNullimpl25 = Result.m24exceptionOrNullimpl(objM21constructorimpl12);
                                        if (thM24exceptionOrNullimpl25 != null) {
                                            s0.a aVar33 = s0.a;
                                            aVar33.h("Fallback for attribute " + str9 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                            aVar33.d(thM24exceptionOrNullimpl25);
                                            throw th40;
                                        }
                                        i7 = 1;
                                        objM21constructorimpl13 = Result.m21constructorimpl(objM21constructorimpl12);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl13)) {
                                            if (objM21constructorimpl13 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl13 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) objM21constructorimpl13);
                                            } else if (objM21constructorimpl13 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) objM21constructorimpl13);
                                            } else {
                                                if (objM21constructorimpl13 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl13);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonElement6 = (JsonElement) objM21constructorimpl13;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonElement6);
                                        }
                                        thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                        if (thM24exceptionOrNullimpl14 != null) {
                                            s0.a aVar2116 = s0.a;
                                            aVar2116.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar2116.d(thM24exceptionOrNullimpl14);
                                            b0.i.k(iVar10, str9, thM24exceptionOrNullimpl14);
                                        }
                                        iVar10 = iVar11;
                                        bundle7 = r3.p;
                                        str10 = "temperature";
                                        dVarF7 = b0.i.f(iVar10, "temperature", CollectionsKt.emptyList());
                                        if (dVarF7 == null) {
                                            iVar10.j().add(dVarF7);
                                        } else {
                                            Result.Companion companion2111110 = Result.INSTANCE;
                                            objM21constructorimpl14 = Result.m21constructorimpl(Boxing.boxInt(bundle7.getInt("temperature", 0)));
                                            thM24exceptionOrNullimpl13 = Result.m24exceptionOrNullimpl(objM21constructorimpl14);
                                            if (thM24exceptionOrNullimpl13 != null) {
                                                throw thM24exceptionOrNullimpl13;
                                            }
                                            i11 = i7;
                                            iVar12 = iVar10;
                                            objM21constructorimpl15 = Result.m21constructorimpl(objM21constructorimpl14);
                                            if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                                if (objM21constructorimpl15 == null) {
                                                    jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                    jsonElement7 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl15 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) objM21constructorimpl15);
                                                } else if (objM21constructorimpl15 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) objM21constructorimpl15);
                                                } else if (objM21constructorimpl15 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) objM21constructorimpl15);
                                                } else {
                                                    if (objM21constructorimpl15 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                    }
                                                    jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                    jsonElement7 = (JsonElement) objM21constructorimpl15;
                                                }
                                                jsonObjectBuilderH7.put(str10, jsonElement7);
                                            }
                                            thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                            if (thM24exceptionOrNullimpl16 != null) {
                                                s0.a aVar111118 = s0.a;
                                                aVar111118.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                                aVar111118.d(thM24exceptionOrNullimpl16);
                                                b0.i.k(iVar10, str10, thM24exceptionOrNullimpl16);
                                            }
                                            iVar10 = iVar12;
                                            Result.Companion companion2111111 = Result.INSTANCE;
                                            objM21constructorimpl15 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                            if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                                if (objM21constructorimpl15 == null) {
                                                    jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                    jsonElement7 = JsonNull.INSTANCE;
                                                } else if (objM21constructorimpl15 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) objM21constructorimpl15);
                                                } else if (objM21constructorimpl15 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) objM21constructorimpl15);
                                                } else if (objM21constructorimpl15 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) objM21constructorimpl15);
                                                } else {
                                                    if (objM21constructorimpl15 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                    }
                                                    jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                    jsonElement7 = (JsonElement) objM21constructorimpl15;
                                                }
                                                jsonObjectBuilderH7.put(str10, jsonElement7);
                                            }
                                            thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                            if (thM24exceptionOrNullimpl16 != null) {
                                                s0.a aVar111119 = s0.a;
                                                aVar111119.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                                aVar111119.d(thM24exceptionOrNullimpl16);
                                                b0.i.k(iVar10, str10, thM24exceptionOrNullimpl16);
                                            }
                                            iVar10 = iVar12;
                                        }
                                        bundle8 = r3.p;
                                        dVarF8 = b0.i.f(iVar10, "voltage", CollectionsKt.emptyList());
                                        if (dVarF8 == null) {
                                            iVar10.j().add(dVarF8);
                                        } else {
                                            Result.Companion companion2111112 = Result.INSTANCE;
                                            objM21constructorimpl17 = Result.m21constructorimpl(Boxing.boxInt(bundle8.getInt("voltage", 0)));
                                            thM24exceptionOrNullimpl15 = Result.m24exceptionOrNullimpl(objM21constructorimpl17);
                                            if (thM24exceptionOrNullimpl15 != null) {
                                                throw thM24exceptionOrNullimpl15;
                                            }
                                            r1 = "voltage";
                                            i12 = i7;
                                            iVar13 = iVar10;
                                            objM21constructorimpl16 = Result.m21constructorimpl(objM21constructorimpl17);
                                            r2 = r1;
                                            if (Result.m28isSuccessimpl(objM21constructorimpl16)) {
                                                if (objM21constructorimpl16 == null) {
                                                    JsonObjectBuilder jsonObjectBuilderH110 = b0.i.h(iVar13);
                                                    jsonElement8 = JsonNull.INSTANCE;
                                                    H = jsonObjectBuilderH110;
                                                } else if (objM21constructorimpl16 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) objM21constructorimpl16);
                                                } else if (objM21constructorimpl16 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) objM21constructorimpl16);
                                                } else if (objM21constructorimpl16 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) objM21constructorimpl16);
                                                } else {
                                                    if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                                                    }
                                                    jsonElement8 = (JsonElement) objM21constructorimpl16;
                                                    H = b0.i.h(iVar13);
                                                }
                                                H.put(r2, jsonElement8);
                                            }
                                            thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                                            if (thM24exceptionOrNullimpl17 != null) {
                                                int iN11115 = ((n() + l()) * n()) % m();
                                                k();
                                                s0.a aVar1111110 = s0.a;
                                                aVar1111110.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                                aVar1111110.d(thM24exceptionOrNullimpl17);
                                                b0.i.k(iVar13, r2, thM24exceptionOrNullimpl17);
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    } catch (Throwable th42) {
                                        th = th42;
                                        i7 = 1;
                                    }
                                    Result.Companion companion2111113 = Result.INSTANCE;
                                    objM21constructorimpl13 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                    if (Result.m28isSuccessimpl(objM21constructorimpl13)) {
                                        if (objM21constructorimpl13 == null) {
                                            jsonObjectBuilderH6 = b0.i.h(iVar10);
                                            jsonElement6 = JsonNull.INSTANCE;
                                        } else if (objM21constructorimpl13 instanceof String) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) objM21constructorimpl13);
                                        } else if (objM21constructorimpl13 instanceof Number) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) objM21constructorimpl13);
                                        } else if (objM21constructorimpl13 instanceof Boolean) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) objM21constructorimpl13);
                                        } else {
                                            if (objM21constructorimpl13 instanceof JsonElement) {
                                                throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl13);
                                            }
                                            jsonObjectBuilderH6 = b0.i.h(iVar10);
                                            jsonElement6 = (JsonElement) objM21constructorimpl13;
                                        }
                                        jsonObjectBuilderH6.put(str9, jsonElement6);
                                    }
                                    thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                    if (thM24exceptionOrNullimpl14 != null) {
                                        s0.a aVar2117 = s0.a;
                                        aVar2117.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                        aVar2117.d(thM24exceptionOrNullimpl14);
                                        b0.i.k(iVar10, str9, thM24exceptionOrNullimpl14);
                                    }
                                    iVar10 = iVar11;
                                    bundle7 = r3.p;
                                    str10 = "temperature";
                                    dVarF7 = b0.i.f(iVar10, "temperature", CollectionsKt.emptyList());
                                    if (dVarF7 == null) {
                                        iVar10.j().add(dVarF7);
                                    } else {
                                        Result.Companion companion2111114 = Result.INSTANCE;
                                        objM21constructorimpl14 = Result.m21constructorimpl(Boxing.boxInt(bundle7.getInt("temperature", 0)));
                                        thM24exceptionOrNullimpl13 = Result.m24exceptionOrNullimpl(objM21constructorimpl14);
                                        if (thM24exceptionOrNullimpl13 != null) {
                                            throw thM24exceptionOrNullimpl13;
                                        }
                                        i11 = i7;
                                        iVar12 = iVar10;
                                        objM21constructorimpl15 = Result.m21constructorimpl(objM21constructorimpl14);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                            if (objM21constructorimpl15 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl15 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) objM21constructorimpl15);
                                            } else {
                                                if (objM21constructorimpl15 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = (JsonElement) objM21constructorimpl15;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonElement7);
                                        }
                                        thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                        if (thM24exceptionOrNullimpl16 != null) {
                                            s0.a aVar1111111 = s0.a;
                                            aVar1111111.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar1111111.d(thM24exceptionOrNullimpl16);
                                            b0.i.k(iVar10, str10, thM24exceptionOrNullimpl16);
                                        }
                                        iVar10 = iVar12;
                                        Result.Companion companion2111115 = Result.INSTANCE;
                                        objM21constructorimpl15 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                        if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                            if (objM21constructorimpl15 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl15 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) objM21constructorimpl15);
                                            } else {
                                                if (objM21constructorimpl15 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = (JsonElement) objM21constructorimpl15;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonElement7);
                                        }
                                        thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                        if (thM24exceptionOrNullimpl16 != null) {
                                            s0.a aVar1111112 = s0.a;
                                            aVar1111112.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar1111112.d(thM24exceptionOrNullimpl16);
                                            b0.i.k(iVar10, str10, thM24exceptionOrNullimpl16);
                                        }
                                        iVar10 = iVar12;
                                    }
                                    bundle8 = r3.p;
                                    dVarF8 = b0.i.f(iVar10, "voltage", CollectionsKt.emptyList());
                                    if (dVarF8 == null) {
                                        iVar10.j().add(dVarF8);
                                    } else {
                                        Result.Companion companion2111116 = Result.INSTANCE;
                                        objM21constructorimpl17 = Result.m21constructorimpl(Boxing.boxInt(bundle8.getInt("voltage", 0)));
                                        thM24exceptionOrNullimpl15 = Result.m24exceptionOrNullimpl(objM21constructorimpl17);
                                        if (thM24exceptionOrNullimpl15 != null) {
                                            throw thM24exceptionOrNullimpl15;
                                        }
                                        r1 = "voltage";
                                        i12 = i7;
                                        iVar13 = iVar10;
                                        objM21constructorimpl16 = Result.m21constructorimpl(objM21constructorimpl17);
                                        r2 = r1;
                                        if (Result.m28isSuccessimpl(objM21constructorimpl16)) {
                                            if (objM21constructorimpl16 == null) {
                                                JsonObjectBuilder jsonObjectBuilderH111 = b0.i.h(iVar13);
                                                jsonElement8 = JsonNull.INSTANCE;
                                                H = jsonObjectBuilderH111;
                                            } else if (objM21constructorimpl16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) objM21constructorimpl16);
                                            } else if (objM21constructorimpl16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) objM21constructorimpl16);
                                            } else if (objM21constructorimpl16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) objM21constructorimpl16);
                                            } else {
                                                if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                                                }
                                                jsonElement8 = (JsonElement) objM21constructorimpl16;
                                                H = b0.i.h(iVar13);
                                            }
                                            H.put(r2, jsonElement8);
                                        }
                                        thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                                        if (thM24exceptionOrNullimpl17 != null) {
                                            int iN11116 = ((n() + l()) * n()) % m();
                                            k();
                                            s0.a aVar1111113 = s0.a;
                                            aVar1111113.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                            aVar1111113.d(thM24exceptionOrNullimpl17);
                                            b0.i.k(iVar13, r2, thM24exceptionOrNullimpl17);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                case 8:
                                    i11 = r3.m;
                                    Throwable th43 = (Throwable) r3.l;
                                    iVar10 = (b0.i) r3.k;
                                    str10 = (String) r3.j;
                                    iVar12 = (b0.i) r3.o;
                                    try {
                                        try {
                                            ResultKt.throwOnFailure(obj);
                                            objM21constructorimpl14 = Result.m21constructorimpl(obj);
                                            break;
                                        } catch (Throwable th44) {
                                            Result.Companion companion42 = Result.INSTANCE;
                                            objM21constructorimpl14 = Result.m21constructorimpl(ResultKt.createFailure(th44));
                                        }
                                        Throwable thM24exceptionOrNullimpl26 = Result.m24exceptionOrNullimpl(objM21constructorimpl14);
                                        if (thM24exceptionOrNullimpl26 != null) {
                                            s0.a aVar34 = s0.a;
                                            aVar34.h("Fallback for attribute " + str10 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                            aVar34.d(thM24exceptionOrNullimpl26);
                                            throw th43;
                                        }
                                        i7 = 1;
                                        objM21constructorimpl15 = Result.m21constructorimpl(objM21constructorimpl14);
                                        if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                            if (objM21constructorimpl15 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = JsonNull.INSTANCE;
                                            } else if (objM21constructorimpl15 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) objM21constructorimpl15);
                                            } else if (objM21constructorimpl15 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) objM21constructorimpl15);
                                            } else {
                                                if (objM21constructorimpl15 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonElement7 = (JsonElement) objM21constructorimpl15;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonElement7);
                                        }
                                        thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                        if (thM24exceptionOrNullimpl16 != null) {
                                            s0.a aVar1111114 = s0.a;
                                            aVar1111114.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar1111114.d(thM24exceptionOrNullimpl16);
                                            b0.i.k(iVar10, str10, thM24exceptionOrNullimpl16);
                                        }
                                        iVar10 = iVar12;
                                        bundle8 = r3.p;
                                        dVarF8 = b0.i.f(iVar10, "voltage", CollectionsKt.emptyList());
                                        if (dVarF8 == null) {
                                            iVar10.j().add(dVarF8);
                                        } else {
                                            Result.Companion companion2111117 = Result.INSTANCE;
                                            objM21constructorimpl17 = Result.m21constructorimpl(Boxing.boxInt(bundle8.getInt("voltage", 0)));
                                            thM24exceptionOrNullimpl15 = Result.m24exceptionOrNullimpl(objM21constructorimpl17);
                                            if (thM24exceptionOrNullimpl15 != null) {
                                                throw thM24exceptionOrNullimpl15;
                                            }
                                            r1 = "voltage";
                                            i12 = i7;
                                            iVar13 = iVar10;
                                            objM21constructorimpl16 = Result.m21constructorimpl(objM21constructorimpl17);
                                            r2 = r1;
                                            if (Result.m28isSuccessimpl(objM21constructorimpl16)) {
                                                if (objM21constructorimpl16 == null) {
                                                    JsonObjectBuilder jsonObjectBuilderH112 = b0.i.h(iVar13);
                                                    jsonElement8 = JsonNull.INSTANCE;
                                                    H = jsonObjectBuilderH112;
                                                } else if (objM21constructorimpl16 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) objM21constructorimpl16);
                                                } else if (objM21constructorimpl16 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) objM21constructorimpl16);
                                                } else if (objM21constructorimpl16 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) objM21constructorimpl16);
                                                } else {
                                                    if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                                                    }
                                                    jsonElement8 = (JsonElement) objM21constructorimpl16;
                                                    H = b0.i.h(iVar13);
                                                }
                                                H.put(r2, jsonElement8);
                                            }
                                            thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                                            if (thM24exceptionOrNullimpl17 != null) {
                                                int iN11117 = ((n() + l()) * n()) % m();
                                                k();
                                                s0.a aVar1111115 = s0.a;
                                                aVar1111115.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                                aVar1111115.d(thM24exceptionOrNullimpl17);
                                                b0.i.k(iVar13, r2, thM24exceptionOrNullimpl17);
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    } catch (Throwable th45) {
                                        th = th45;
                                        i7 = 1;
                                    }
                                    Result.Companion companion2111118 = Result.INSTANCE;
                                    objM21constructorimpl15 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                    if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                        if (objM21constructorimpl15 == null) {
                                            jsonObjectBuilderH7 = b0.i.h(iVar10);
                                            jsonElement7 = JsonNull.INSTANCE;
                                        } else if (objM21constructorimpl15 instanceof String) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) objM21constructorimpl15);
                                        } else if (objM21constructorimpl15 instanceof Number) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) objM21constructorimpl15);
                                        } else if (objM21constructorimpl15 instanceof Boolean) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) objM21constructorimpl15);
                                        } else {
                                            if (objM21constructorimpl15 instanceof JsonElement) {
                                                throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                            }
                                            jsonObjectBuilderH7 = b0.i.h(iVar10);
                                            jsonElement7 = (JsonElement) objM21constructorimpl15;
                                        }
                                        jsonObjectBuilderH7.put(str10, jsonElement7);
                                    }
                                    thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                    if (thM24exceptionOrNullimpl16 != null) {
                                        s0.a aVar1111116 = s0.a;
                                        aVar1111116.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                        aVar1111116.d(thM24exceptionOrNullimpl16);
                                        b0.i.k(iVar10, str10, thM24exceptionOrNullimpl16);
                                    }
                                    iVar10 = iVar12;
                                    bundle8 = r3.p;
                                    dVarF8 = b0.i.f(iVar10, "voltage", CollectionsKt.emptyList());
                                    if (dVarF8 == null) {
                                        iVar10.j().add(dVarF8);
                                    } else {
                                        Result.Companion companion2111119 = Result.INSTANCE;
                                        objM21constructorimpl17 = Result.m21constructorimpl(Boxing.boxInt(bundle8.getInt("voltage", 0)));
                                        thM24exceptionOrNullimpl15 = Result.m24exceptionOrNullimpl(objM21constructorimpl17);
                                        if (thM24exceptionOrNullimpl15 != null) {
                                            throw thM24exceptionOrNullimpl15;
                                        }
                                        r1 = "voltage";
                                        i12 = i7;
                                        iVar13 = iVar10;
                                        objM21constructorimpl16 = Result.m21constructorimpl(objM21constructorimpl17);
                                        r2 = r1;
                                        if (Result.m28isSuccessimpl(objM21constructorimpl16)) {
                                            if (objM21constructorimpl16 == null) {
                                                JsonObjectBuilder jsonObjectBuilderH113 = b0.i.h(iVar13);
                                                jsonElement8 = JsonNull.INSTANCE;
                                                H = jsonObjectBuilderH113;
                                            } else if (objM21constructorimpl16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) objM21constructorimpl16);
                                            } else if (objM21constructorimpl16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) objM21constructorimpl16);
                                            } else if (objM21constructorimpl16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) objM21constructorimpl16);
                                            } else {
                                                if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                                                }
                                                jsonElement8 = (JsonElement) objM21constructorimpl16;
                                                H = b0.i.h(iVar13);
                                            }
                                            H.put(r2, jsonElement8);
                                        }
                                        thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                                        if (thM24exceptionOrNullimpl17 != null) {
                                            int iN11118 = ((n() + l()) * n()) % m();
                                            k();
                                            s0.a aVar1111117 = s0.a;
                                            aVar1111117.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                            aVar1111117.d(thM24exceptionOrNullimpl17);
                                            b0.i.k(iVar13, r2, thM24exceptionOrNullimpl17);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                case 9:
                                    i12 = r3.m;
                                    Throwable th46 = (Throwable) r3.k;
                                    iVar13 = (b0.i) r3.j;
                                    r3 = (String) r3.o;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        objM21constructorimpl17 = Result.m21constructorimpl(obj);
                                        break;
                                    } catch (Throwable th47) {
                                        Result.Companion companion43 = Result.INSTANCE;
                                        objM21constructorimpl17 = Result.m21constructorimpl(ResultKt.createFailure(th47));
                                    }
                                    Throwable thM24exceptionOrNullimpl27 = Result.m24exceptionOrNullimpl(objM21constructorimpl17);
                                    if (thM24exceptionOrNullimpl27 != null) {
                                        s0.a aVar35 = s0.a;
                                        aVar35.h("Fallback for attribute " + r3 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                        aVar35.d(thM24exceptionOrNullimpl27);
                                        throw th46;
                                    }
                                    r1 = r3;
                                    objM21constructorimpl16 = Result.m21constructorimpl(objM21constructorimpl17);
                                    r2 = r1;
                                    if (Result.m28isSuccessimpl(objM21constructorimpl16)) {
                                        if (objM21constructorimpl16 == null) {
                                            JsonObjectBuilder jsonObjectBuilderH114 = b0.i.h(iVar13);
                                            jsonElement8 = JsonNull.INSTANCE;
                                            H = jsonObjectBuilderH114;
                                        } else if (objM21constructorimpl16 instanceof String) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) objM21constructorimpl16);
                                        } else if (objM21constructorimpl16 instanceof Number) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) objM21constructorimpl16);
                                        } else if (objM21constructorimpl16 instanceof Boolean) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) objM21constructorimpl16);
                                        } else {
                                            if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                                throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                                            }
                                            jsonElement8 = (JsonElement) objM21constructorimpl16;
                                            H = b0.i.h(iVar13);
                                        }
                                        H.put(r2, jsonElement8);
                                    }
                                    thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                                    if (thM24exceptionOrNullimpl17 != null) {
                                        int iN11119 = ((n() + l()) * n()) % m();
                                        k();
                                        s0.a aVar1111118 = s0.a;
                                        aVar1111118.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                        aVar1111118.d(thM24exceptionOrNullimpl17);
                                        b0.i.k(iVar13, r2, thM24exceptionOrNullimpl17);
                                    }
                                    return Unit.INSTANCE;
                                default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } catch (Throwable th48) {
                            th = th48;
                            Result.Companion companion121 = Result.INSTANCE;
                            objM21constructorimpl6 = Result.m21constructorimpl(ResultKt.createFailure(th));
                            if (Result.m28isSuccessimpl(objM21constructorimpl6)) {
                                if (objM21constructorimpl6 == null) {
                                    jsonObjectBuilderH3 = b0.i.h(iVar5);
                                    jsonElement3 = JsonNull.INSTANCE;
                                } else if (objM21constructorimpl6 instanceof String) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (String) objM21constructorimpl6);
                                } else if (objM21constructorimpl6 instanceof Number) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (Number) objM21constructorimpl6);
                                } else if (objM21constructorimpl6 instanceof Boolean) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (Boolean) objM21constructorimpl6);
                                } else {
                                    if (!(objM21constructorimpl6 instanceof JsonElement)) {
                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl6);
                                    }
                                    jsonObjectBuilderH3 = b0.i.h(iVar5);
                                    jsonElement3 = (JsonElement) objM21constructorimpl6;
                                }
                                jsonObjectBuilderH3.put(str5, jsonElement3);
                            }
                            thM24exceptionOrNullimpl8 = Result.m24exceptionOrNullimpl(objM21constructorimpl6);
                            if (thM24exceptionOrNullimpl8 != null) {
                                s0.a aVar11120 = s0.a;
                                aVar11120.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                                aVar11120.d(thM24exceptionOrNullimpl8);
                                b0.i.k(iVar5, str5, thM24exceptionOrNullimpl8);
                            }
                            bundle4 = r3.p;
                            str6 = "scale";
                            dVarF4 = b0.i.f(iVar6, "scale", CollectionsKt.emptyList());
                            if (dVarF4 == null) {
                                iVar6.j().add(dVarF4);
                            } else {
                                Result.Companion companion1118 = Result.INSTANCE;
                                objM21constructorimpl8 = Result.m21constructorimpl(Boxing.boxInt(bundle4.getInt("scale", 0)));
                                int iN11120 = n();
                                int iL115 = (iN11120 * (l() + iN11120)) % m();
                                thM24exceptionOrNullimpl7 = Result.m24exceptionOrNullimpl(objM21constructorimpl8);
                                if (thM24exceptionOrNullimpl7 != null) {
                                    throw thM24exceptionOrNullimpl7;
                                }
                                int iN11121 = ((n() + l()) * n()) % m();
                                k();
                                iVar7 = iVar6;
                                i6 = 1;
                                objM21constructorimpl9 = Result.m21constructorimpl(objM21constructorimpl8);
                                if (Result.m28isSuccessimpl(objM21constructorimpl9)) {
                                    if (objM21constructorimpl9 == null) {
                                        jsonObjectBuilderH4 = b0.i.h(iVar6);
                                        jsonElement4 = JsonNull.INSTANCE;
                                    } else if (objM21constructorimpl9 instanceof String) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) objM21constructorimpl9);
                                    } else if (objM21constructorimpl9 instanceof Number) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) objM21constructorimpl9);
                                    } else if (objM21constructorimpl9 instanceof Boolean) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) objM21constructorimpl9);
                                    } else {
                                        if (objM21constructorimpl9 instanceof JsonElement) {
                                            throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl9);
                                        }
                                        jsonObjectBuilderH4 = b0.i.h(iVar6);
                                        jsonElement4 = (JsonElement) objM21constructorimpl9;
                                    }
                                    jsonObjectBuilderH4.put(str6, jsonElement4);
                                }
                                thM24exceptionOrNullimpl10 = Result.m24exceptionOrNullimpl(objM21constructorimpl9);
                                if (thM24exceptionOrNullimpl10 != null) {
                                    s0.a aVar111120 = s0.a;
                                    aVar111120.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                    aVar111120.d(thM24exceptionOrNullimpl10);
                                    b0.i.k(iVar6, str6, thM24exceptionOrNullimpl10);
                                }
                                iVar6 = iVar7;
                                Result.Companion companion1119 = Result.INSTANCE;
                                objM21constructorimpl9 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                if (Result.m28isSuccessimpl(objM21constructorimpl9)) {
                                    if (objM21constructorimpl9 == null) {
                                        jsonObjectBuilderH4 = b0.i.h(iVar6);
                                        jsonElement4 = JsonNull.INSTANCE;
                                    } else if (objM21constructorimpl9 instanceof String) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) objM21constructorimpl9);
                                    } else if (objM21constructorimpl9 instanceof Number) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) objM21constructorimpl9);
                                    } else if (objM21constructorimpl9 instanceof Boolean) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) objM21constructorimpl9);
                                    } else {
                                        if (objM21constructorimpl9 instanceof JsonElement) {
                                            throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl9);
                                        }
                                        jsonObjectBuilderH4 = b0.i.h(iVar6);
                                        jsonElement4 = (JsonElement) objM21constructorimpl9;
                                    }
                                    jsonObjectBuilderH4.put(str6, jsonElement4);
                                }
                                thM24exceptionOrNullimpl10 = Result.m24exceptionOrNullimpl(objM21constructorimpl9);
                                if (thM24exceptionOrNullimpl10 != null) {
                                    s0.a aVar111121 = s0.a;
                                    aVar111121.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                    aVar111121.d(thM24exceptionOrNullimpl10);
                                    b0.i.k(iVar6, str6, thM24exceptionOrNullimpl10);
                                }
                                iVar6 = iVar7;
                            }
                            bundle5 = r3.p;
                            str7 = "status";
                            dVarF5 = b0.i.f(iVar6, "status", CollectionsKt.emptyList());
                            if (dVarF5 == null) {
                                iVar6.j().add(dVarF5);
                                int iN111110 = n();
                                int iL116 = (iN111110 * (l() + iN111110)) % m();
                                iVar10 = iVar6;
                                i7 = 1;
                            } else {
                                Result.Companion companion11110 = Result.INSTANCE;
                                i9 = bundle5.getInt("status", -1);
                                str8 = "BATTERY_STATUS_UNKNOWN";
                                i7 = 1;
                                if (i9 != 1) {
                                    if (i9 == 2) {
                                        str8 = "BATTERY_STATUS_CHARGING";
                                    } else if (i9 == 3) {
                                        str8 = "BATTERY_STATUS_DISCHARGING";
                                    } else if (i9 == 4) {
                                        str8 = "BATTERY_STATUS_NOT_CHARGING";
                                    } else if (i9 == 5) {
                                        str8 = "BATTERY_STATUS_FULL";
                                    }
                                }
                                objM21constructorimpl10 = Result.m21constructorimpl(str8);
                                thM24exceptionOrNullimpl9 = Result.m24exceptionOrNullimpl(objM21constructorimpl10);
                                if (thM24exceptionOrNullimpl9 != null) {
                                    throw thM24exceptionOrNullimpl9;
                                }
                                i8 = i7;
                                iVar8 = iVar6;
                                iVar9 = iVar8;
                                objM21constructorimpl11 = Result.m21constructorimpl(objM21constructorimpl10);
                                if (Result.m28isSuccessimpl(objM21constructorimpl11)) {
                                    if (objM21constructorimpl11 == null) {
                                        jsonObjectBuilderH5 = b0.i.h(iVar8);
                                        jsonElement5 = JsonNull.INSTANCE;
                                    } else if (objM21constructorimpl11 instanceof String) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (String) objM21constructorimpl11);
                                    } else if (objM21constructorimpl11 instanceof Number) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Number) objM21constructorimpl11);
                                    } else if (objM21constructorimpl11 instanceof Boolean) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Boolean) objM21constructorimpl11);
                                    } else {
                                        if (!(objM21constructorimpl11 instanceof JsonElement)) {
                                            throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl11);
                                        }
                                        jsonObjectBuilderH5 = b0.i.h(iVar8);
                                        jsonElement5 = (JsonElement) objM21constructorimpl11;
                                    }
                                    jsonObjectBuilderH5.put(str7, jsonElement5);
                                }
                                thM24exceptionOrNullimpl12 = Result.m24exceptionOrNullimpl(objM21constructorimpl11);
                                if (thM24exceptionOrNullimpl12 != null) {
                                    s0.a aVar2118 = s0.a;
                                    aVar2118.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                    aVar2118.d(thM24exceptionOrNullimpl12);
                                    b0.i.k(iVar8, str7, thM24exceptionOrNullimpl12);
                                }
                                iVar10 = iVar9;
                            }
                            bundle6 = r3.p;
                            str9 = "technology";
                            dVarF6 = b0.i.f(iVar10, "technology", CollectionsKt.emptyList());
                            if (dVarF6 == null) {
                                iVar10.j().add(dVarF6);
                            } else {
                                Result.Companion companion2111120 = Result.INSTANCE;
                                objM21constructorimpl12 = Result.m21constructorimpl(bundle6.getString("technology", null));
                                thM24exceptionOrNullimpl11 = Result.m24exceptionOrNullimpl(objM21constructorimpl12);
                                if (thM24exceptionOrNullimpl11 != null) {
                                    throw thM24exceptionOrNullimpl11;
                                }
                                i10 = i7;
                                iVar11 = iVar10;
                                objM21constructorimpl13 = Result.m21constructorimpl(objM21constructorimpl12);
                                if (Result.m28isSuccessimpl(objM21constructorimpl13)) {
                                    if (objM21constructorimpl13 == null) {
                                        jsonObjectBuilderH6 = b0.i.h(iVar10);
                                        jsonElement6 = JsonNull.INSTANCE;
                                    } else if (objM21constructorimpl13 instanceof String) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) objM21constructorimpl13);
                                    } else if (objM21constructorimpl13 instanceof Number) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) objM21constructorimpl13);
                                    } else if (objM21constructorimpl13 instanceof Boolean) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) objM21constructorimpl13);
                                    } else {
                                        if (objM21constructorimpl13 instanceof JsonElement) {
                                            throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl13);
                                        }
                                        jsonObjectBuilderH6 = b0.i.h(iVar10);
                                        jsonElement6 = (JsonElement) objM21constructorimpl13;
                                    }
                                    jsonObjectBuilderH6.put(str9, jsonElement6);
                                }
                                thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                if (thM24exceptionOrNullimpl14 != null) {
                                    s0.a aVar2119 = s0.a;
                                    aVar2119.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                    aVar2119.d(thM24exceptionOrNullimpl14);
                                    b0.i.k(iVar10, str9, thM24exceptionOrNullimpl14);
                                }
                                iVar10 = iVar11;
                                Result.Companion companion21111110 = Result.INSTANCE;
                                objM21constructorimpl13 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                if (Result.m28isSuccessimpl(objM21constructorimpl13)) {
                                    if (objM21constructorimpl13 == null) {
                                        jsonObjectBuilderH6 = b0.i.h(iVar10);
                                        jsonElement6 = JsonNull.INSTANCE;
                                    } else if (objM21constructorimpl13 instanceof String) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) objM21constructorimpl13);
                                    } else if (objM21constructorimpl13 instanceof Number) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) objM21constructorimpl13);
                                    } else if (objM21constructorimpl13 instanceof Boolean) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) objM21constructorimpl13);
                                    } else {
                                        if (objM21constructorimpl13 instanceof JsonElement) {
                                            throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl13);
                                        }
                                        jsonObjectBuilderH6 = b0.i.h(iVar10);
                                        jsonElement6 = (JsonElement) objM21constructorimpl13;
                                    }
                                    jsonObjectBuilderH6.put(str9, jsonElement6);
                                }
                                thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                                if (thM24exceptionOrNullimpl14 != null) {
                                    s0.a aVar21110 = s0.a;
                                    aVar21110.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                    aVar21110.d(thM24exceptionOrNullimpl14);
                                    b0.i.k(iVar10, str9, thM24exceptionOrNullimpl14);
                                }
                                iVar10 = iVar11;
                            }
                            bundle7 = r3.p;
                            str10 = "temperature";
                            dVarF7 = b0.i.f(iVar10, "temperature", CollectionsKt.emptyList());
                            if (dVarF7 == null) {
                                iVar10.j().add(dVarF7);
                            } else {
                                Result.Companion companion21111111 = Result.INSTANCE;
                                objM21constructorimpl14 = Result.m21constructorimpl(Boxing.boxInt(bundle7.getInt("temperature", 0)));
                                thM24exceptionOrNullimpl13 = Result.m24exceptionOrNullimpl(objM21constructorimpl14);
                                if (thM24exceptionOrNullimpl13 != null) {
                                    throw thM24exceptionOrNullimpl13;
                                }
                                i11 = i7;
                                iVar12 = iVar10;
                                objM21constructorimpl15 = Result.m21constructorimpl(objM21constructorimpl14);
                                if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                    if (objM21constructorimpl15 == null) {
                                        jsonObjectBuilderH7 = b0.i.h(iVar10);
                                        jsonElement7 = JsonNull.INSTANCE;
                                    } else if (objM21constructorimpl15 instanceof String) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) objM21constructorimpl15);
                                    } else if (objM21constructorimpl15 instanceof Number) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) objM21constructorimpl15);
                                    } else if (objM21constructorimpl15 instanceof Boolean) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) objM21constructorimpl15);
                                    } else {
                                        if (objM21constructorimpl15 instanceof JsonElement) {
                                            throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                        }
                                        jsonObjectBuilderH7 = b0.i.h(iVar10);
                                        jsonElement7 = (JsonElement) objM21constructorimpl15;
                                    }
                                    jsonObjectBuilderH7.put(str10, jsonElement7);
                                }
                                thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                if (thM24exceptionOrNullimpl16 != null) {
                                    s0.a aVar1111119 = s0.a;
                                    aVar1111119.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                    aVar1111119.d(thM24exceptionOrNullimpl16);
                                    b0.i.k(iVar10, str10, thM24exceptionOrNullimpl16);
                                }
                                iVar10 = iVar12;
                                Result.Companion companion21111112 = Result.INSTANCE;
                                objM21constructorimpl15 = Result.m21constructorimpl(ResultKt.createFailure(th));
                                if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                    if (objM21constructorimpl15 == null) {
                                        jsonObjectBuilderH7 = b0.i.h(iVar10);
                                        jsonElement7 = JsonNull.INSTANCE;
                                    } else if (objM21constructorimpl15 instanceof String) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) objM21constructorimpl15);
                                    } else if (objM21constructorimpl15 instanceof Number) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) objM21constructorimpl15);
                                    } else if (objM21constructorimpl15 instanceof Boolean) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) objM21constructorimpl15);
                                    } else {
                                        if (objM21constructorimpl15 instanceof JsonElement) {
                                            throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                        }
                                        jsonObjectBuilderH7 = b0.i.h(iVar10);
                                        jsonElement7 = (JsonElement) objM21constructorimpl15;
                                    }
                                    jsonObjectBuilderH7.put(str10, jsonElement7);
                                }
                                thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                                if (thM24exceptionOrNullimpl16 != null) {
                                    s0.a aVar11111110 = s0.a;
                                    aVar11111110.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                    aVar11111110.d(thM24exceptionOrNullimpl16);
                                    b0.i.k(iVar10, str10, thM24exceptionOrNullimpl16);
                                }
                                iVar10 = iVar12;
                            }
                            bundle8 = r3.p;
                            dVarF8 = b0.i.f(iVar10, "voltage", CollectionsKt.emptyList());
                            if (dVarF8 == null) {
                                iVar10.j().add(dVarF8);
                            } else {
                                Result.Companion companion21111113 = Result.INSTANCE;
                                objM21constructorimpl17 = Result.m21constructorimpl(Boxing.boxInt(bundle8.getInt("voltage", 0)));
                                thM24exceptionOrNullimpl15 = Result.m24exceptionOrNullimpl(objM21constructorimpl17);
                                if (thM24exceptionOrNullimpl15 != null) {
                                    throw thM24exceptionOrNullimpl15;
                                }
                                r1 = "voltage";
                                i12 = i7;
                                iVar13 = iVar10;
                                objM21constructorimpl16 = Result.m21constructorimpl(objM21constructorimpl17);
                                r2 = r1;
                                if (Result.m28isSuccessimpl(objM21constructorimpl16)) {
                                    if (objM21constructorimpl16 == null) {
                                        JsonObjectBuilder jsonObjectBuilderH115 = b0.i.h(iVar13);
                                        jsonElement8 = JsonNull.INSTANCE;
                                        H = jsonObjectBuilderH115;
                                    } else if (objM21constructorimpl16 instanceof String) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) objM21constructorimpl16);
                                    } else if (objM21constructorimpl16 instanceof Number) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) objM21constructorimpl16);
                                    } else if (objM21constructorimpl16 instanceof Boolean) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) objM21constructorimpl16);
                                    } else {
                                        if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                            throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                                        }
                                        jsonElement8 = (JsonElement) objM21constructorimpl16;
                                        H = b0.i.h(iVar13);
                                    }
                                    H.put(r2, jsonElement8);
                                }
                                thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                                if (thM24exceptionOrNullimpl17 != null) {
                                    int iN111111 = ((n() + l()) * n()) % m();
                                    k();
                                    s0.a aVar11111111 = s0.a;
                                    aVar11111111.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                    aVar11111111.d(thM24exceptionOrNullimpl17);
                                    b0.i.k(iVar13, r2, thM24exceptionOrNullimpl17);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    } catch (Throwable th49) {
                        th = th49;
                        Result.Companion companion44 = Result.INSTANCE;
                        objM21constructorimpl2 = Result.m21constructorimpl(ResultKt.createFailure(th));
                        if (Result.m28isSuccessimpl(objM21constructorimpl2)) {
                            if (objM21constructorimpl2 == null) {
                                b0.i.h(iVar2).put(str2, JsonNull.INSTANCE);
                            } else {
                                if (objM21constructorimpl2 instanceof String) {
                                    JsonObjectBuilder jsonObjectBuilderH116 = b0.i.h(iVar2);
                                    int iN1120 = n();
                                    int iL117 = (iN1120 * (l() + iN1120)) % m();
                                    JsonElementBuildersKt.put(jsonObjectBuilderH116, str2, (String) objM21constructorimpl2);
                                } else if (objM21constructorimpl2 instanceof Number) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Number) objM21constructorimpl2);
                                } else if (objM21constructorimpl2 instanceof Boolean) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Boolean) objM21constructorimpl2);
                                } else {
                                    if (objM21constructorimpl2 instanceof JsonElement) {
                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl2);
                                    }
                                    b0.i.h(iVar2).put(str2, (JsonElement) objM21constructorimpl2);
                                }
                                int iN1121 = ((n() + l()) * n()) % m();
                                k();
                            }
                            int iN1122 = n();
                            int iL118 = (iN1122 * (l() + iN1122)) % m();
                        }
                        int iN27 = n();
                        int iL119 = (iN27 * (l() + iN27)) % m();
                        thM24exceptionOrNullimpl4 = Result.m24exceptionOrNullimpl(objM21constructorimpl2);
                        if (thM24exceptionOrNullimpl4 != null) {
                            s0.a aVar1120 = s0.a;
                            aVar1120.h("Collection of attribute " + str2 + " failed.", new Object[0]);
                            aVar1120.d(thM24exceptionOrNullimpl4);
                            b0.i.k(iVar2, str2, thM24exceptionOrNullimpl4);
                            int iN28 = ((n() + l()) * n()) % m();
                            k();
                        }
                        iVar2 = iVar3;
                        bundle2 = r3.p;
                        str3 = "plugged";
                        dVarF2 = b0.i.f(iVar2, "plugged", CollectionsKt.emptyList());
                        if (dVarF2 == null) {
                            iVar2.j().add(dVarF2);
                            iVar5 = iVar2;
                        } else {
                            Result.Companion companion310 = Result.INSTANCE;
                            i4 = bundle2.getInt("plugged", -1);
                            str4 = "BATTERY_NOT_PLUGGED";
                            if (i4 != 0) {
                                if (i4 != 1) {
                                    str4 = "BATTERY_PLUGGED_AC";
                                } else if (i4 != 2) {
                                    str4 = "BATTERY_PLUGGED_USB";
                                } else if (i4 != 4) {
                                    str4 = "BATTERY_PLUGGED_WIRELESS";
                                } else if (i4 == 8) {
                                    str4 = "BATTERY_PLUGGED_DOCK";
                                }
                            }
                            objM21constructorimpl4 = Result.m21constructorimpl(str4);
                            thM24exceptionOrNullimpl3 = Result.m24exceptionOrNullimpl(objM21constructorimpl4);
                            if (thM24exceptionOrNullimpl3 == null) {
                                throw thM24exceptionOrNullimpl3;
                            }
                            iVar4 = iVar2;
                            i3 = 1;
                            objM21constructorimpl5 = Result.m21constructorimpl(objM21constructorimpl4);
                            if (Result.m28isSuccessimpl(objM21constructorimpl5)) {
                                if (objM21constructorimpl5 == null) {
                                    jsonObjectBuilderH2 = b0.i.h(iVar2);
                                    jsonElement2 = JsonNull.INSTANCE;
                                } else if (objM21constructorimpl5 instanceof String) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (String) objM21constructorimpl5);
                                } else if (objM21constructorimpl5 instanceof Number) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Number) objM21constructorimpl5);
                                } else if (objM21constructorimpl5 instanceof Boolean) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Boolean) objM21constructorimpl5);
                                } else {
                                    if (!(objM21constructorimpl5 instanceof JsonElement)) {
                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl5);
                                    }
                                    jsonObjectBuilderH2 = b0.i.h(iVar2);
                                    jsonElement2 = (JsonElement) objM21constructorimpl5;
                                }
                                jsonObjectBuilderH2.put(str3, jsonElement2);
                            }
                            thM24exceptionOrNullimpl6 = Result.m24exceptionOrNullimpl(objM21constructorimpl5);
                            if (thM24exceptionOrNullimpl6 != null) {
                                s0.a aVar11121 = s0.a;
                                aVar11121.h("Collection of attribute " + str3 + " failed.", new Object[0]);
                                aVar11121.d(thM24exceptionOrNullimpl6);
                                b0.i.k(iVar2, str3, thM24exceptionOrNullimpl6);
                            }
                            iVar5 = iVar4;
                        }
                        bundle3 = r3.p;
                        str5 = "present";
                        dVarF3 = b0.i.f(iVar5, "present", CollectionsKt.emptyList());
                        if (dVarF3 == null) {
                            iVar5.j().add(dVarF3);
                            iVar6 = iVar5;
                        } else {
                            Result.Companion companion1120 = Result.INSTANCE;
                            objM21constructorimpl7 = Result.m21constructorimpl(Boxing.boxBoolean(bundle3.getBoolean("present", false)));
                            thM24exceptionOrNullimpl5 = Result.m24exceptionOrNullimpl(objM21constructorimpl7);
                            if (thM24exceptionOrNullimpl5 != null) {
                                throw thM24exceptionOrNullimpl5;
                            }
                            iVar6 = iVar5;
                            i5 = 1;
                            objM21constructorimpl6 = Result.m21constructorimpl(objM21constructorimpl7);
                            if (Result.m28isSuccessimpl(objM21constructorimpl6)) {
                                if (objM21constructorimpl6 == null) {
                                    jsonObjectBuilderH3 = b0.i.h(iVar5);
                                    jsonElement3 = JsonNull.INSTANCE;
                                } else if (objM21constructorimpl6 instanceof String) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (String) objM21constructorimpl6);
                                } else if (objM21constructorimpl6 instanceof Number) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (Number) objM21constructorimpl6);
                                } else if (objM21constructorimpl6 instanceof Boolean) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (Boolean) objM21constructorimpl6);
                                } else {
                                    if (!(objM21constructorimpl6 instanceof JsonElement)) {
                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl6);
                                    }
                                    jsonObjectBuilderH3 = b0.i.h(iVar5);
                                    jsonElement3 = (JsonElement) objM21constructorimpl6;
                                }
                                jsonObjectBuilderH3.put(str5, jsonElement3);
                            }
                            thM24exceptionOrNullimpl8 = Result.m24exceptionOrNullimpl(objM21constructorimpl6);
                            if (thM24exceptionOrNullimpl8 != null) {
                                s0.a aVar11122 = s0.a;
                                aVar11122.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                                aVar11122.d(thM24exceptionOrNullimpl8);
                                b0.i.k(iVar5, str5, thM24exceptionOrNullimpl8);
                            }
                        }
                        bundle4 = r3.p;
                        str6 = "scale";
                        dVarF4 = b0.i.f(iVar6, "scale", CollectionsKt.emptyList());
                        if (dVarF4 == null) {
                            iVar6.j().add(dVarF4);
                        } else {
                            Result.Companion companion11111 = Result.INSTANCE;
                            objM21constructorimpl8 = Result.m21constructorimpl(Boxing.boxInt(bundle4.getInt("scale", 0)));
                            int iN11122 = n();
                            int iL1110 = (iN11122 * (l() + iN11122)) % m();
                            thM24exceptionOrNullimpl7 = Result.m24exceptionOrNullimpl(objM21constructorimpl8);
                            if (thM24exceptionOrNullimpl7 != null) {
                                throw thM24exceptionOrNullimpl7;
                            }
                            int iN11123 = ((n() + l()) * n()) % m();
                            k();
                            iVar7 = iVar6;
                            i6 = 1;
                            objM21constructorimpl9 = Result.m21constructorimpl(objM21constructorimpl8);
                            if (Result.m28isSuccessimpl(objM21constructorimpl9)) {
                                if (objM21constructorimpl9 == null) {
                                    jsonObjectBuilderH4 = b0.i.h(iVar6);
                                    jsonElement4 = JsonNull.INSTANCE;
                                } else if (objM21constructorimpl9 instanceof String) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) objM21constructorimpl9);
                                } else if (objM21constructorimpl9 instanceof Number) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) objM21constructorimpl9);
                                } else if (objM21constructorimpl9 instanceof Boolean) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) objM21constructorimpl9);
                                } else {
                                    if (objM21constructorimpl9 instanceof JsonElement) {
                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl9);
                                    }
                                    jsonObjectBuilderH4 = b0.i.h(iVar6);
                                    jsonElement4 = (JsonElement) objM21constructorimpl9;
                                }
                                jsonObjectBuilderH4.put(str6, jsonElement4);
                            }
                            thM24exceptionOrNullimpl10 = Result.m24exceptionOrNullimpl(objM21constructorimpl9);
                            if (thM24exceptionOrNullimpl10 != null) {
                                s0.a aVar111122 = s0.a;
                                aVar111122.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                aVar111122.d(thM24exceptionOrNullimpl10);
                                b0.i.k(iVar6, str6, thM24exceptionOrNullimpl10);
                            }
                            iVar6 = iVar7;
                            Result.Companion companion11112 = Result.INSTANCE;
                            objM21constructorimpl9 = Result.m21constructorimpl(ResultKt.createFailure(th));
                            if (Result.m28isSuccessimpl(objM21constructorimpl9)) {
                                if (objM21constructorimpl9 == null) {
                                    jsonObjectBuilderH4 = b0.i.h(iVar6);
                                    jsonElement4 = JsonNull.INSTANCE;
                                } else if (objM21constructorimpl9 instanceof String) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) objM21constructorimpl9);
                                } else if (objM21constructorimpl9 instanceof Number) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) objM21constructorimpl9);
                                } else if (objM21constructorimpl9 instanceof Boolean) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) objM21constructorimpl9);
                                } else {
                                    if (objM21constructorimpl9 instanceof JsonElement) {
                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl9);
                                    }
                                    jsonObjectBuilderH4 = b0.i.h(iVar6);
                                    jsonElement4 = (JsonElement) objM21constructorimpl9;
                                }
                                jsonObjectBuilderH4.put(str6, jsonElement4);
                            }
                            thM24exceptionOrNullimpl10 = Result.m24exceptionOrNullimpl(objM21constructorimpl9);
                            if (thM24exceptionOrNullimpl10 != null) {
                                s0.a aVar111123 = s0.a;
                                aVar111123.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                aVar111123.d(thM24exceptionOrNullimpl10);
                                b0.i.k(iVar6, str6, thM24exceptionOrNullimpl10);
                            }
                            iVar6 = iVar7;
                        }
                        bundle5 = r3.p;
                        str7 = "status";
                        dVarF5 = b0.i.f(iVar6, "status", CollectionsKt.emptyList());
                        if (dVarF5 == null) {
                            iVar6.j().add(dVarF5);
                            int iN111112 = n();
                            int iL1111 = (iN111112 * (l() + iN111112)) % m();
                            iVar10 = iVar6;
                            i7 = 1;
                        } else {
                            Result.Companion companion11113 = Result.INSTANCE;
                            i9 = bundle5.getInt("status", -1);
                            str8 = "BATTERY_STATUS_UNKNOWN";
                            i7 = 1;
                            if (i9 != 1) {
                                if (i9 == 2) {
                                    str8 = "BATTERY_STATUS_CHARGING";
                                } else if (i9 == 3) {
                                    str8 = "BATTERY_STATUS_DISCHARGING";
                                } else if (i9 == 4) {
                                    str8 = "BATTERY_STATUS_NOT_CHARGING";
                                } else if (i9 == 5) {
                                    str8 = "BATTERY_STATUS_FULL";
                                }
                            }
                            objM21constructorimpl10 = Result.m21constructorimpl(str8);
                            thM24exceptionOrNullimpl9 = Result.m24exceptionOrNullimpl(objM21constructorimpl10);
                            if (thM24exceptionOrNullimpl9 != null) {
                                throw thM24exceptionOrNullimpl9;
                            }
                            i8 = i7;
                            iVar8 = iVar6;
                            iVar9 = iVar8;
                            objM21constructorimpl11 = Result.m21constructorimpl(objM21constructorimpl10);
                            if (Result.m28isSuccessimpl(objM21constructorimpl11)) {
                                if (objM21constructorimpl11 == null) {
                                    jsonObjectBuilderH5 = b0.i.h(iVar8);
                                    jsonElement5 = JsonNull.INSTANCE;
                                } else if (objM21constructorimpl11 instanceof String) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (String) objM21constructorimpl11);
                                } else if (objM21constructorimpl11 instanceof Number) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Number) objM21constructorimpl11);
                                } else if (objM21constructorimpl11 instanceof Boolean) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Boolean) objM21constructorimpl11);
                                } else {
                                    if (!(objM21constructorimpl11 instanceof JsonElement)) {
                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl11);
                                    }
                                    jsonObjectBuilderH5 = b0.i.h(iVar8);
                                    jsonElement5 = (JsonElement) objM21constructorimpl11;
                                }
                                jsonObjectBuilderH5.put(str7, jsonElement5);
                            }
                            thM24exceptionOrNullimpl12 = Result.m24exceptionOrNullimpl(objM21constructorimpl11);
                            if (thM24exceptionOrNullimpl12 != null) {
                                s0.a aVar21111 = s0.a;
                                aVar21111.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                aVar21111.d(thM24exceptionOrNullimpl12);
                                b0.i.k(iVar8, str7, thM24exceptionOrNullimpl12);
                            }
                            iVar10 = iVar9;
                        }
                        bundle6 = r3.p;
                        str9 = "technology";
                        dVarF6 = b0.i.f(iVar10, "technology", CollectionsKt.emptyList());
                        if (dVarF6 == null) {
                            iVar10.j().add(dVarF6);
                        } else {
                            Result.Companion companion2111121 = Result.INSTANCE;
                            objM21constructorimpl12 = Result.m21constructorimpl(bundle6.getString("technology", null));
                            thM24exceptionOrNullimpl11 = Result.m24exceptionOrNullimpl(objM21constructorimpl12);
                            if (thM24exceptionOrNullimpl11 != null) {
                                throw thM24exceptionOrNullimpl11;
                            }
                            i10 = i7;
                            iVar11 = iVar10;
                            objM21constructorimpl13 = Result.m21constructorimpl(objM21constructorimpl12);
                            if (Result.m28isSuccessimpl(objM21constructorimpl13)) {
                                if (objM21constructorimpl13 == null) {
                                    jsonObjectBuilderH6 = b0.i.h(iVar10);
                                    jsonElement6 = JsonNull.INSTANCE;
                                } else if (objM21constructorimpl13 instanceof String) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) objM21constructorimpl13);
                                } else if (objM21constructorimpl13 instanceof Number) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) objM21constructorimpl13);
                                } else if (objM21constructorimpl13 instanceof Boolean) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) objM21constructorimpl13);
                                } else {
                                    if (objM21constructorimpl13 instanceof JsonElement) {
                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl13);
                                    }
                                    jsonObjectBuilderH6 = b0.i.h(iVar10);
                                    jsonElement6 = (JsonElement) objM21constructorimpl13;
                                }
                                jsonObjectBuilderH6.put(str9, jsonElement6);
                            }
                            thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                            if (thM24exceptionOrNullimpl14 != null) {
                                s0.a aVar21112 = s0.a;
                                aVar21112.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                aVar21112.d(thM24exceptionOrNullimpl14);
                                b0.i.k(iVar10, str9, thM24exceptionOrNullimpl14);
                            }
                            iVar10 = iVar11;
                            Result.Companion companion21111114 = Result.INSTANCE;
                            objM21constructorimpl13 = Result.m21constructorimpl(ResultKt.createFailure(th));
                            if (Result.m28isSuccessimpl(objM21constructorimpl13)) {
                                if (objM21constructorimpl13 == null) {
                                    jsonObjectBuilderH6 = b0.i.h(iVar10);
                                    jsonElement6 = JsonNull.INSTANCE;
                                } else if (objM21constructorimpl13 instanceof String) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) objM21constructorimpl13);
                                } else if (objM21constructorimpl13 instanceof Number) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) objM21constructorimpl13);
                                } else if (objM21constructorimpl13 instanceof Boolean) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) objM21constructorimpl13);
                                } else {
                                    if (objM21constructorimpl13 instanceof JsonElement) {
                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl13);
                                    }
                                    jsonObjectBuilderH6 = b0.i.h(iVar10);
                                    jsonElement6 = (JsonElement) objM21constructorimpl13;
                                }
                                jsonObjectBuilderH6.put(str9, jsonElement6);
                            }
                            thM24exceptionOrNullimpl14 = Result.m24exceptionOrNullimpl(objM21constructorimpl13);
                            if (thM24exceptionOrNullimpl14 != null) {
                                s0.a aVar21113 = s0.a;
                                aVar21113.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                aVar21113.d(thM24exceptionOrNullimpl14);
                                b0.i.k(iVar10, str9, thM24exceptionOrNullimpl14);
                            }
                            iVar10 = iVar11;
                        }
                        bundle7 = r3.p;
                        str10 = "temperature";
                        dVarF7 = b0.i.f(iVar10, "temperature", CollectionsKt.emptyList());
                        if (dVarF7 == null) {
                            iVar10.j().add(dVarF7);
                        } else {
                            Result.Companion companion21111115 = Result.INSTANCE;
                            objM21constructorimpl14 = Result.m21constructorimpl(Boxing.boxInt(bundle7.getInt("temperature", 0)));
                            thM24exceptionOrNullimpl13 = Result.m24exceptionOrNullimpl(objM21constructorimpl14);
                            if (thM24exceptionOrNullimpl13 != null) {
                                throw thM24exceptionOrNullimpl13;
                            }
                            i11 = i7;
                            iVar12 = iVar10;
                            objM21constructorimpl15 = Result.m21constructorimpl(objM21constructorimpl14);
                            if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                if (objM21constructorimpl15 == null) {
                                    jsonObjectBuilderH7 = b0.i.h(iVar10);
                                    jsonElement7 = JsonNull.INSTANCE;
                                } else if (objM21constructorimpl15 instanceof String) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) objM21constructorimpl15);
                                } else if (objM21constructorimpl15 instanceof Number) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) objM21constructorimpl15);
                                } else if (objM21constructorimpl15 instanceof Boolean) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) objM21constructorimpl15);
                                } else {
                                    if (objM21constructorimpl15 instanceof JsonElement) {
                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                    }
                                    jsonObjectBuilderH7 = b0.i.h(iVar10);
                                    jsonElement7 = (JsonElement) objM21constructorimpl15;
                                }
                                jsonObjectBuilderH7.put(str10, jsonElement7);
                            }
                            thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                            if (thM24exceptionOrNullimpl16 != null) {
                                s0.a aVar11111112 = s0.a;
                                aVar11111112.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                aVar11111112.d(thM24exceptionOrNullimpl16);
                                b0.i.k(iVar10, str10, thM24exceptionOrNullimpl16);
                            }
                            iVar10 = iVar12;
                            Result.Companion companion21111116 = Result.INSTANCE;
                            objM21constructorimpl15 = Result.m21constructorimpl(ResultKt.createFailure(th));
                            if (Result.m28isSuccessimpl(objM21constructorimpl15)) {
                                if (objM21constructorimpl15 == null) {
                                    jsonObjectBuilderH7 = b0.i.h(iVar10);
                                    jsonElement7 = JsonNull.INSTANCE;
                                } else if (objM21constructorimpl15 instanceof String) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) objM21constructorimpl15);
                                } else if (objM21constructorimpl15 instanceof Number) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) objM21constructorimpl15);
                                } else if (objM21constructorimpl15 instanceof Boolean) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) objM21constructorimpl15);
                                } else {
                                    if (objM21constructorimpl15 instanceof JsonElement) {
                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl15);
                                    }
                                    jsonObjectBuilderH7 = b0.i.h(iVar10);
                                    jsonElement7 = (JsonElement) objM21constructorimpl15;
                                }
                                jsonObjectBuilderH7.put(str10, jsonElement7);
                            }
                            thM24exceptionOrNullimpl16 = Result.m24exceptionOrNullimpl(objM21constructorimpl15);
                            if (thM24exceptionOrNullimpl16 != null) {
                                s0.a aVar11111113 = s0.a;
                                aVar11111113.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                aVar11111113.d(thM24exceptionOrNullimpl16);
                                b0.i.k(iVar10, str10, thM24exceptionOrNullimpl16);
                            }
                            iVar10 = iVar12;
                        }
                        bundle8 = r3.p;
                        dVarF8 = b0.i.f(iVar10, "voltage", CollectionsKt.emptyList());
                        if (dVarF8 == null) {
                            iVar10.j().add(dVarF8);
                        } else {
                            Result.Companion companion21111117 = Result.INSTANCE;
                            objM21constructorimpl17 = Result.m21constructorimpl(Boxing.boxInt(bundle8.getInt("voltage", 0)));
                            thM24exceptionOrNullimpl15 = Result.m24exceptionOrNullimpl(objM21constructorimpl17);
                            if (thM24exceptionOrNullimpl15 != null) {
                                throw thM24exceptionOrNullimpl15;
                            }
                            r1 = "voltage";
                            i12 = i7;
                            iVar13 = iVar10;
                            objM21constructorimpl16 = Result.m21constructorimpl(objM21constructorimpl17);
                            r2 = r1;
                            if (Result.m28isSuccessimpl(objM21constructorimpl16)) {
                                if (objM21constructorimpl16 == null) {
                                    JsonObjectBuilder jsonObjectBuilderH117 = b0.i.h(iVar13);
                                    jsonElement8 = JsonNull.INSTANCE;
                                    H = jsonObjectBuilderH117;
                                } else if (objM21constructorimpl16 instanceof String) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) objM21constructorimpl16);
                                } else if (objM21constructorimpl16 instanceof Number) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) objM21constructorimpl16);
                                } else if (objM21constructorimpl16 instanceof Boolean) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) objM21constructorimpl16);
                                } else {
                                    if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                                    }
                                    jsonElement8 = (JsonElement) objM21constructorimpl16;
                                    H = b0.i.h(iVar13);
                                }
                                H.put(r2, jsonElement8);
                            }
                            thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                            if (thM24exceptionOrNullimpl17 != null) {
                                int iN111113 = ((n() + l()) * n()) % m();
                                k();
                                s0.a aVar11111114 = s0.a;
                                aVar11111114.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                aVar11111114.d(thM24exceptionOrNullimpl17);
                                b0.i.k(iVar13, r2, thM24exceptionOrNullimpl17);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                } catch (Throwable th50) {
                    th = th50;
                    Result.Companion companion311 = Result.INSTANCE;
                    objM21constructorimpl16 = Result.m21constructorimpl(ResultKt.createFailure(th));
                    r2 = r3;
                    if (Result.m28isSuccessimpl(objM21constructorimpl16)) {
                        if (objM21constructorimpl16 == null) {
                            JsonObjectBuilder jsonObjectBuilderH118 = b0.i.h(iVar13);
                            jsonElement8 = JsonNull.INSTANCE;
                            H = jsonObjectBuilderH118;
                        } else if (objM21constructorimpl16 instanceof String) {
                            JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) objM21constructorimpl16);
                        } else if (objM21constructorimpl16 instanceof Number) {
                            JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) objM21constructorimpl16);
                        } else if (objM21constructorimpl16 instanceof Boolean) {
                            JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) objM21constructorimpl16);
                        } else {
                            if (!(objM21constructorimpl16 instanceof JsonElement)) {
                                throw new IllegalArgumentException("The following value is of an unsupported type: " + objM21constructorimpl16);
                            }
                            jsonElement8 = (JsonElement) objM21constructorimpl16;
                            H = b0.i.h(iVar13);
                        }
                        H.put(r2, jsonElement8);
                    }
                    thM24exceptionOrNullimpl17 = Result.m24exceptionOrNullimpl(objM21constructorimpl16);
                    if (thM24exceptionOrNullimpl17 != null) {
                        int iN111114 = ((n() + l()) * n()) % m();
                        k();
                        s0.a aVar11111115 = s0.a;
                        aVar11111115.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                        aVar11111115.d(thM24exceptionOrNullimpl17);
                        b0.i.k(iVar13, r2, thM24exceptionOrNullimpl17);
                    }
                    return Unit.INSTANCE;
                }
            } catch (Throwable th51) {
                th = th51;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(Context appContext) {
        super(rrdmyaixwdidvtq.a.C0100a.a.q(), null, 2, null);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.h = appContext;
        this.i = new b0(appContext, false);
    }

    public static int i() {
        return 18;
    }

    public static int j() {
        return 2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0083  */
    /* JADX WARN: Code duplicated, block: B:30:0x0096  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // gq0.d
    public Object f(Continuation<? super JsonArray> continuation) {
        a aVar;
        JsonObject jsonObject;
        Bundle extras;
        int i;
        JsonArrayBuilder jsonArrayBuilder;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i2 = aVar.l;
            if ((i2 & IntCompanionObject.MIN_VALUE) != 0) {
                aVar.l = i2 - IntCompanionObject.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objC = aVar.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = aVar.l;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objC);
            jsonObject = null;
            Intent intentRegisterReceiver = this.h.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                extras = intentRegisterReceiver.getExtras();
                int i4 = j;
                if (((k + i4) * i4) % m != l) {
                    j = i();
                    l = 94;
                }
            } else {
                extras = null;
            }
            if (extras != null) {
                b0 b0Var = this.i;
                b bVar = new b(extras, null);
                aVar.l = 1;
                objC = b0Var.c(bVar, aVar);
                if (objC == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            i = j;
            if ((i * (k + i)) % j() != 0) {
                j = i();
                k = i();
            }
            jsonArrayBuilder = new JsonArrayBuilder();
            if (jsonObject != null) {
                jsonArrayBuilder.add(jsonObject);
            }
            return jsonArrayBuilder.build();
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objC);
        jsonObject = (JsonObject) objC;
        i = j;
        if ((i * (k + i)) % j() != 0) {
            j = i();
            k = i();
        }
        jsonArrayBuilder = new JsonArrayBuilder();
        if (jsonObject != null) {
            jsonArrayBuilder.add(jsonObject);
        }
        return jsonArrayBuilder.build();
    }
}
