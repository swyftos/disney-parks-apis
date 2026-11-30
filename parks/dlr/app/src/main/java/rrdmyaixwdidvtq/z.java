package rrdmyaixwdidvtq;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.opp.dine.common.DinePlanGuestStatus;
import com.disney.wdpro.opp.dine.data.services.order.OppErrorCodes;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderState;
import java.util.List;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0007\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/inmobile/sse/datacollection/core/BatteryInfoLogsProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "Lkotlinx/serialization/json/JsonArray;", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "Lcom/inmobile/sse/datacollection/LogBuilder;", "logBuilder", "Lcom/inmobile/sse/datacollection/LogBuilder;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBatteryInfoLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BatteryInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/BatteryInfoLogsProvider\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,85:1\n50#2,3:86\n53#2:90\n1#3:89\n*S KotlinDebug\n*F\n+ 1 BatteryInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/BatteryInfoLogsProvider\n*L\n80#1:86,3\n80#1:90\n*E\n"})
public final class z extends jq0.d<JsonArray> {
    public static int j = 3;
    public static int k = 1;
    public static int l = 0;
    public static int m = 2;

    @NotNull
    private final Context h;

    @NotNull
    private final b0 i;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.BatteryInfoLogsProvider", f = "BatteryInfoLogsProvider.kt", i = {}, l = {27}, m = "provide", n = {}, s = {})
    public static final class a extends ContinuationImpl {
        public /* synthetic */ Object o;
        public int q;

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

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            Object objF = z.this.f(this);
            int iN = ((n() + m()) * n()) % k();
            l();
            int iN2 = ((n() + m()) * n()) % k();
            l();
            return objF;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00060\u0002R\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "Lcom/inmobile/sse/datacollection/LogBuilder$LogBuilderSession;", "Lcom/inmobile/sse/datacollection/LogBuilder;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.BatteryInfoLogsProvider$provide$batteryLog$1$1", f = "BatteryInfoLogsProvider.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, DinePlanGuestStatus.MULTIPLE_RESERVATIONS, DinePlanGuestStatus.MULTIPLE_RESERVATIONS, DinePlanGuestStatus.MULTIPLE_RESERVATIONS, DinePlanGuestStatus.MULTIPLE_RESERVATIONS, DinePlanGuestStatus.MULTIPLE_RESERVATIONS, OppOrderState.CANCELLED, OppOrderState.CANCELLED, OppOrderState.CANCELLED, OppOrderState.CANCELLED, OppOrderState.CANCELLED, OppOrderState.REFUNDED, OppOrderState.REFUNDED, OppOrderState.REFUNDED, OppOrderState.REFUNDED, OppOrderState.REFUNDED, 8, 8, 8, 8}, l = {OppErrorCodes.DUPLICATE_ORDER, 149, 193, 237, 281, 325, 369, 413, 457}, m = "invokeSuspend", n = {"$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "$this$formJson", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv", "attribute$iv", "this_$iv$iv", "collectionErr$iv$iv", "serializeNull$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "I$0"})
    @SourceDebugExtension({"SMAP\nBatteryInfoLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BatteryInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/BatteryInfoLogsProvider$provide$batteryLog$1$1\n+ 2 LogBuilder.kt\ncom/inmobile/sse/datacollection/LogBuilder$LogBuilderSession\n*L\n1#1,85:1\n217#2,8:86\n131#2,35:94\n231#2:129\n241#2,8:130\n131#2,35:138\n255#2:173\n217#2,8:174\n131#2,35:182\n231#2:217\n265#2,8:218\n131#2,35:226\n279#2:261\n241#2,8:262\n131#2,35:270\n255#2:305\n217#2,8:306\n131#2,35:314\n231#2:349\n217#2,8:350\n131#2,35:358\n231#2:393\n241#2,8:394\n131#2,35:402\n255#2:437\n241#2,8:438\n131#2,35:446\n255#2:481\n*S KotlinDebug\n*F\n+ 1 BatteryInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/BatteryInfoLogsProvider$provide$batteryLog$1$1\n*L\n28#1:86,8\n28#1:94,35\n28#1:129\n40#1:130,8\n40#1:138,35\n40#1:173\n43#1:174,8\n43#1:182,35\n43#1:217\n53#1:218,8\n53#1:226,35\n53#1:261\n56#1:262,8\n56#1:270,35\n56#1:305\n59#1:306,8\n59#1:314,35\n59#1:349\n69#1:350,8\n69#1:358,35\n69#1:393\n72#1:394,8\n72#1:402,35\n72#1:437\n75#1:438,8\n75#1:446,35\n75#1:481\n*E\n"})
    public static final class b extends SuspendLambda implements Function2<b0.i, Continuation<? super Unit>, Object> {
        public Object o;
        public Object p;
        public Object q;
        public int r;
        public int s;
        private /* synthetic */ Object t;
        public final /* synthetic */ Bundle u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Bundle bundle, Continuation<? super b> continuation) {
            super(2, continuation);
            this.u = bundle;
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

        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull b0.i iVar, @Nullable Continuation<? super Unit> continuation) {
            int iN = ((n() + l()) * n()) % m();
            k();
            int iN2 = ((n() + l()) * n()) % m();
            k();
            return create(iVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            int iN = ((n() + l()) * n()) % m();
            k();
            b bVar = new b(this.u, continuation);
            bVar.t = obj;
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
        /* JADX WARN: Code duplicated, block: B:284:0x06ea A[Catch: all -> 0x06eb, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x06eb, blocks: (B:274:0x06c3, B:279:0x06dd, B:284:0x06ea, B:278:0x06d3, B:275:0x06c5), top: B:567:0x06c3, inners: #37 }] */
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
        /* JADX WARN: Code duplicated, block: B:314:0x0791  */
        /* JADX WARN: Code duplicated, block: B:323:0x07e1  */
        /* JADX WARN: Code duplicated, block: B:328:0x0800 A[Catch: all -> 0x0801, TRY_ENTER, TRY_LEAVE, TryCatch #23 {all -> 0x0801, blocks: (B:315:0x079c, B:321:0x07db, B:328:0x0800, B:319:0x07bb, B:316:0x079e), top: B:593:0x079c, inners: #17 }] */
        /* JADX WARN: Code duplicated, block: B:334:0x0814 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:337:0x081a  */
        /* JADX WARN: Code duplicated, block: B:339:0x0824  */
        /* JADX WARN: Code duplicated, block: B:341:0x0828  */
        /* JADX WARN: Code duplicated, block: B:342:0x0833  */
        /* JADX WARN: Code duplicated, block: B:344:0x0837  */
        /* JADX WARN: Code duplicated, block: B:345:0x0842  */
        /* JADX WARN: Code duplicated, block: B:347:0x0846  */
        /* JADX WARN: Code duplicated, block: B:348:0x0851  */
        /* JADX WARN: Code duplicated, block: B:350:0x0855  */
        /* JADX WARN: Code duplicated, block: B:351:0x085d  */
        /* JADX WARN: Code duplicated, block: B:355:0x0878  */
        /* JADX WARN: Code duplicated, block: B:359:0x08a8  */
        /* JADX WARN: Code duplicated, block: B:364:0x08cf  */
        /* JADX WARN: Code duplicated, block: B:366:0x08d2  */
        /* JADX WARN: Code duplicated, block: B:368:0x08d5  */
        /* JADX WARN: Code duplicated, block: B:370:0x08d8  */
        /* JADX WARN: Code duplicated, block: B:373:0x08dc  */
        /* JADX WARN: Code duplicated, block: B:376:0x08e1  */
        /* JADX WARN: Code duplicated, block: B:377:0x08e4  */
        /* JADX WARN: Code duplicated, block: B:378:0x08e7  */
        /* JADX WARN: Code duplicated, block: B:386:0x0900  */
        /* JADX WARN: Code duplicated, block: B:391:0x090a A[Catch: all -> 0x090b, TRY_ENTER, TRY_LEAVE, TryCatch #32 {all -> 0x090b, blocks: (B:383:0x08f0, B:384:0x08fa, B:391:0x090a), top: B:608:0x08f0 }] */
        /* JADX WARN: Code duplicated, block: B:399:0x0923 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:402:0x0929  */
        /* JADX WARN: Code duplicated, block: B:404:0x0933  */
        /* JADX WARN: Code duplicated, block: B:406:0x0937  */
        /* JADX WARN: Code duplicated, block: B:407:0x0942  */
        /* JADX WARN: Code duplicated, block: B:409:0x0946  */
        /* JADX WARN: Code duplicated, block: B:410:0x0951  */
        /* JADX WARN: Code duplicated, block: B:412:0x0955  */
        /* JADX WARN: Code duplicated, block: B:413:0x0960  */
        /* JADX WARN: Code duplicated, block: B:415:0x0964  */
        /* JADX WARN: Code duplicated, block: B:416:0x096c  */
        /* JADX WARN: Code duplicated, block: B:420:0x0987  */
        /* JADX WARN: Code duplicated, block: B:424:0x09b7  */
        /* JADX WARN: Code duplicated, block: B:433:0x09df  */
        /* JADX WARN: Code duplicated, block: B:438:0x09e8 A[Catch: all -> 0x09e9, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x09e9, blocks: (B:425:0x09c2, B:431:0x09d9, B:438:0x09e8, B:430:0x09cf, B:427:0x09c5), top: B:563:0x09c2, inners: #33 }] */
        /* JADX WARN: Code duplicated, block: B:444:0x09fc A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:447:0x0a02  */
        /* JADX WARN: Code duplicated, block: B:449:0x0a0c  */
        /* JADX WARN: Code duplicated, block: B:451:0x0a10  */
        /* JADX WARN: Code duplicated, block: B:452:0x0a1b  */
        /* JADX WARN: Code duplicated, block: B:454:0x0a1f  */
        /* JADX WARN: Code duplicated, block: B:455:0x0a2a  */
        /* JADX WARN: Code duplicated, block: B:457:0x0a2e  */
        /* JADX WARN: Code duplicated, block: B:458:0x0a39  */
        /* JADX WARN: Code duplicated, block: B:460:0x0a3d  */
        /* JADX WARN: Code duplicated, block: B:461:0x0a45  */
        /* JADX WARN: Code duplicated, block: B:465:0x0a60  */
        /* JADX WARN: Code duplicated, block: B:469:0x0a90  */
        /* JADX WARN: Code duplicated, block: B:477:0x0abb  */
        /* JADX WARN: Code duplicated, block: B:482:0x0ac4 A[Catch: all -> 0x0ac5, TRY_ENTER, TRY_LEAVE, TryCatch #27 {all -> 0x0ac5, blocks: (B:470:0x0a9b, B:475:0x0ab5, B:482:0x0ac4, B:474:0x0aab, B:471:0x0a9d), top: B:599:0x0a9b, inners: #7 }] */
        /* JADX WARN: Code duplicated, block: B:488:0x0ad8 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:491:0x0ade  */
        /* JADX WARN: Code duplicated, block: B:493:0x0ae8  */
        /* JADX WARN: Code duplicated, block: B:495:0x0aec  */
        /* JADX WARN: Code duplicated, block: B:496:0x0af7  */
        /* JADX WARN: Code duplicated, block: B:498:0x0afb  */
        /* JADX WARN: Code duplicated, block: B:499:0x0b06  */
        /* JADX WARN: Code duplicated, block: B:501:0x0b0a  */
        /* JADX WARN: Code duplicated, block: B:502:0x0b15  */
        /* JADX WARN: Code duplicated, block: B:504:0x0b19  */
        /* JADX WARN: Code duplicated, block: B:505:0x0b21  */
        /* JADX WARN: Code duplicated, block: B:509:0x0b3c  */
        /* JADX WARN: Code duplicated, block: B:513:0x0b6c  */
        /* JADX WARN: Code duplicated, block: B:521:0x0b97  */
        /* JADX WARN: Code duplicated, block: B:524:0x0b9f A[Catch: all -> 0x0ba0, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0ba0, blocks: (B:514:0x0b77, B:519:0x0b91, B:524:0x0b9f, B:518:0x0b87, B:515:0x0b79), top: B:554:0x0b77, inners: #28 }] */
        /* JADX WARN: Code duplicated, block: B:530:0x0bb4 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:533:0x0bba  */
        /* JADX WARN: Code duplicated, block: B:535:0x0bc4  */
        /* JADX WARN: Code duplicated, block: B:537:0x0bc8  */
        /* JADX WARN: Code duplicated, block: B:538:0x0bd3  */
        /* JADX WARN: Code duplicated, block: B:540:0x0bd7  */
        /* JADX WARN: Code duplicated, block: B:541:0x0be2  */
        /* JADX WARN: Code duplicated, block: B:543:0x0be6  */
        /* JADX WARN: Code duplicated, block: B:544:0x0bf1  */
        /* JADX WARN: Code duplicated, block: B:546:0x0bf5  */
        /* JADX WARN: Code duplicated, block: B:547:0x0bfd  */
        /* JADX WARN: Code duplicated, block: B:551:0x0c18  */
        /* JADX WARN: Code duplicated, block: B:554:0x0b77 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:563:0x09c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:567:0x06c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:586:0x0480 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:593:0x079c A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:599:0x0a9b A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:614:0x05ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:616:0x08c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Instruction removed from duplicated block: B:162:0x042a, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:166:0x0445, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:206:0x0552, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:210:0x057c, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:265:0x066c, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:269:0x0687, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:307:0x0747, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:311:0x0762, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:351:0x085d, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:355:0x0878, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:416:0x096c, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:420:0x0987, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:461:0x0a45, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:465:0x0a60, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:505:0x0b21, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:509:0x0b3c, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:547:0x0bfd, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:551:0x0c18, please report this as an issue */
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
        /* JADX WARN: Type inference failed for: r4v26, types: [java.lang.StringBuilder] */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            b0.i iVar;
            String str;
            b0.i iVar2;
            int i;
            Object obj2;
            b0.i iVar3;
            String str2;
            int i2;
            Object obj3;
            Bundle bundle;
            b0.d dVarF;
            Object obj4;
            Throwable th;
            Throwable th2;
            JsonObjectBuilder jsonObjectBuilderH;
            JsonNull jsonNull;
            Bundle bundle2;
            String str3;
            b0.d dVarF2;
            b0.i iVar4;
            int i3;
            Object obj5;
            Throwable th3;
            int i4;
            String str4;
            b0.i iVar5;
            Throwable th4;
            Object obj6;
            b0.i iVar6;
            String str5;
            int i5;
            Object obj7;
            Bundle bundle3;
            b0.d dVarF3;
            Object obj8;
            Throwable th5;
            Throwable th6;
            JsonObjectBuilder jsonObjectBuilderH2;
            JsonNull jsonNull2;
            Bundle bundle4;
            String str6;
            b0.d dVarF4;
            b0.i iVar7;
            int i6;
            Object obj9;
            Throwable th7;
            Throwable th8;
            JsonObjectBuilder jsonObjectBuilderH3;
            JsonNull jsonNull3;
            Object obj10;
            Bundle bundle5;
            String str7;
            b0.d dVarF5;
            int i7;
            int i8;
            b0.i iVar8;
            b0.i iVar9;
            Object obj11;
            Throwable th9;
            int i9;
            String str8;
            b0.i iVar10;
            Throwable th10;
            JsonObjectBuilder jsonObjectBuilderH4;
            JsonNull jsonNull4;
            Object obj12;
            Bundle bundle6;
            String str9;
            b0.d dVarF6;
            int i11;
            b0.i iVar11;
            Object obj13;
            Throwable th11;
            Throwable th12;
            JsonObjectBuilder jsonObjectBuilderH5;
            JsonNull jsonNull5;
            Object obj14;
            Bundle bundle7;
            String str10;
            b0.d dVarF7;
            int i12;
            b0.i iVar12;
            Object obj15;
            Throwable th13;
            Throwable th14;
            JsonObjectBuilder jsonObjectBuilderH6;
            JsonNull jsonNull6;
            Object obj16;
            int i13;
            b0.i iVar13;
            Object obj17;
            Bundle bundle8;
            b0.d dVarF8;
            Object obj18;
            Throwable th15;
            ?? r1;
            Throwable th16;
            JsonObjectBuilder jsonObjectBuilderH7;
            JsonNull jsonNull7;
            ?? r2;
            Throwable th17;
            JsonObjectBuilder jsonObjectBuilderH8;
            JsonNull jsonNull8;
            Object obj19;
            ?? r3 = this;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                    try {
                        try {
                            switch (r3.s) {
                                case 0:
                                    ResultKt.throwOnFailure(obj);
                                    iVar2 = (b0.i) r3.t;
                                    int iN = n();
                                    int iL = (iN * (l() + iN)) % m();
                                    Bundle bundle9 = r3.u;
                                    str = "health";
                                    b0.d dVarF9 = b0.i.f(iVar2, "health", CollectionsKt.emptyList());
                                    if (dVarF9 != null) {
                                        iVar2.j().add(dVarF9);
                                    } else {
                                        try {
                                            Result.Companion companion = Result.Companion;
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
                                                    case DinePlanGuestStatus.MULTIPLE_RESERVATIONS /* 5 */:
                                                        str11 = "BATTERY_HEALTH_OVER_VOLTAGE";
                                                        break;
                                                    case OppOrderState.CANCELLED /* 6 */:
                                                        str11 = "BATTERY_HEALTH_UNSPECIFIED_FAILURE";
                                                        break;
                                                    case OppOrderState.REFUNDED /* 7 */:
                                                        str11 = "BATTERY_HEALTH_COLD";
                                                        break;
                                                }
                                                obj19 = Result.constructor-impl(str11);
                                                int iN2 = ((n() + l()) * n()) % m();
                                                k();
                                            } catch (Throwable th18) {
                                                Result.Companion companion2 = Result.Companion;
                                                obj19 = Result.constructor-impl(ResultKt.createFailure(th18));
                                            }
                                            Throwable th19 = Result.exceptionOrNull-impl(obj19);
                                            if (th19 != null) {
                                                throw th19;
                                            }
                                            iVar = iVar2;
                                            i = 1;
                                            obj2 = Result.constructor-impl(obj19);
                                        } catch (Throwable th20) {
                                            th = th20;
                                            iVar = iVar2;
                                            i = 1;
                                            Result.Companion companion3 = Result.Companion;
                                            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                                        }
                                        if (Result.isSuccess-impl(obj2) && (i != 0 || obj2 != null)) {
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
                                                int iN3 = n();
                                                int iL2 = (iN3 * (l() + iN3)) % m();
                                                jsonNull = (JsonElement) obj2;
                                            }
                                            jsonObjectBuilderH.put(str, jsonNull);
                                        }
                                        th2 = Result.exceptionOrNull-impl(obj2);
                                        if (th2 != null) {
                                            s0.a aVar = s0.a;
                                            aVar.h("Collection of attribute " + str + " failed.", new Object[0]);
                                            aVar.d(th2);
                                            b0.i.k(iVar2, str, th2);
                                        }
                                        iVar2 = iVar;
                                    }
                                    bundle = r3.u;
                                    str2 = "level";
                                    dVarF = b0.i.f(iVar2, "level", CollectionsKt.emptyList());
                                    if (dVarF == null) {
                                        try {
                                            Result.Companion companion4 = Result.Companion;
                                            try {
                                                obj4 = Result.constructor-impl(Boxing.boxInt(bundle.getInt("level", 0)));
                                            } catch (Throwable th21) {
                                                Result.Companion companion5 = Result.Companion;
                                                obj4 = Result.constructor-impl(ResultKt.createFailure(th21));
                                            }
                                            th = Result.exceptionOrNull-impl(obj4);
                                            if (th == null) {
                                                int iN4 = ((n() + l()) * n()) % m();
                                                k();
                                                throw th;
                                            }
                                            iVar3 = iVar2;
                                            i2 = 1;
                                            obj3 = Result.constructor-impl(obj4);
                                        } catch (Throwable th22) {
                                            th = th22;
                                            iVar3 = iVar2;
                                            i2 = 1;
                                            Result.Companion companion6 = Result.Companion;
                                            obj3 = Result.constructor-impl(ResultKt.createFailure(th));
                                        }
                                        if (Result.isSuccess-impl(obj3) && (i2 != 0 || obj3 != null)) {
                                            if (obj3 == null) {
                                                b0.i.h(iVar2).put(str2, JsonNull.INSTANCE);
                                            } else {
                                                if (obj3 instanceof String) {
                                                    JsonObjectBuilder jsonObjectBuilderH9 = b0.i.h(iVar2);
                                                    int iN5 = n();
                                                    int iL3 = (iN5 * (l() + iN5)) % m();
                                                    JsonElementBuildersKt.put(jsonObjectBuilderH9, str2, (String) obj3);
                                                } else if (obj3 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Number) obj3);
                                                } else if (obj3 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Boolean) obj3);
                                                } else {
                                                    if (obj3 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj3);
                                                    }
                                                    b0.i.h(iVar2).put(str2, (JsonElement) obj3);
                                                }
                                                int iN6 = ((n() + l()) * n()) % m();
                                                k();
                                            }
                                            int iN7 = n();
                                            int iL4 = (iN7 * (l() + iN7)) % m();
                                        }
                                        int iN8 = n();
                                        int iL5 = (iN8 * (l() + iN8)) % m();
                                        th4 = Result.exceptionOrNull-impl(obj3);
                                        if (th4 != null) {
                                            s0.a aVar2 = s0.a;
                                            aVar2.h("Collection of attribute " + str2 + " failed.", new Object[0]);
                                            aVar2.d(th4);
                                            b0.i.k(iVar2, str2, th4);
                                            int iN9 = ((n() + l()) * n()) % m();
                                            k();
                                        }
                                        iVar2 = iVar3;
                                        break;
                                    } else {
                                        iVar2.j().add(dVarF);
                                    }
                                    bundle2 = r3.u;
                                    str3 = "plugged";
                                    dVarF2 = b0.i.f(iVar2, "plugged", CollectionsKt.emptyList());
                                    if (dVarF2 == null) {
                                        try {
                                            Result.Companion companion7 = Result.Companion;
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
                                                obj5 = Result.constructor-impl(str4);
                                            } catch (Throwable th23) {
                                                Result.Companion companion8 = Result.Companion;
                                                obj5 = Result.constructor-impl(ResultKt.createFailure(th23));
                                            }
                                            th3 = Result.exceptionOrNull-impl(obj5);
                                            if (th3 == null) {
                                                throw th3;
                                            }
                                            iVar4 = iVar2;
                                            i3 = 1;
                                            obj6 = Result.constructor-impl(obj5);
                                        } catch (Throwable th24) {
                                            th = th24;
                                            iVar4 = iVar2;
                                            i3 = 1;
                                            Result.Companion companion9 = Result.Companion;
                                            obj6 = Result.constructor-impl(ResultKt.createFailure(th));
                                        }
                                        if (Result.isSuccess-impl(obj6) && (i3 != 0 || obj6 != null)) {
                                            if (obj6 == null) {
                                                jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                jsonNull2 = JsonNull.INSTANCE;
                                            } else if (obj6 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (String) obj6);
                                            } else if (obj6 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Number) obj6);
                                            } else if (obj6 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Boolean) obj6);
                                            } else {
                                                if (!(obj6 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj6);
                                                }
                                                jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                jsonNull2 = (JsonElement) obj6;
                                            }
                                            jsonObjectBuilderH2.put(str3, jsonNull2);
                                        }
                                        th6 = Result.exceptionOrNull-impl(obj6);
                                        if (th6 != null) {
                                            s0.a aVar3 = s0.a;
                                            aVar3.h("Collection of attribute " + str3 + " failed.", new Object[0]);
                                            aVar3.d(th6);
                                            b0.i.k(iVar2, str3, th6);
                                        }
                                        iVar5 = iVar4;
                                        break;
                                    } else {
                                        iVar2.j().add(dVarF2);
                                        iVar5 = iVar2;
                                    }
                                    bundle3 = r3.u;
                                    str5 = "present";
                                    dVarF3 = b0.i.f(iVar5, "present", CollectionsKt.emptyList());
                                    if (dVarF3 == null) {
                                        try {
                                            Result.Companion companion10 = Result.Companion;
                                            try {
                                                obj8 = Result.constructor-impl(Boxing.boxBoolean(bundle3.getBoolean("present", false)));
                                            } catch (Throwable th25) {
                                                Result.Companion companion11 = Result.Companion;
                                                obj8 = Result.constructor-impl(ResultKt.createFailure(th25));
                                            }
                                            th5 = Result.exceptionOrNull-impl(obj8);
                                            if (th5 != null) {
                                                throw th5;
                                            }
                                            iVar6 = iVar5;
                                            i5 = 1;
                                            obj7 = Result.constructor-impl(obj8);
                                        } catch (Throwable th26) {
                                            th = th26;
                                            iVar6 = iVar5;
                                            i5 = 1;
                                            Result.Companion companion12 = Result.Companion;
                                            obj7 = Result.constructor-impl(ResultKt.createFailure(th));
                                        }
                                        if (Result.isSuccess-impl(obj7) && (i5 != 0 || obj7 != null)) {
                                            if (obj7 == null) {
                                                jsonObjectBuilderH3 = b0.i.h(iVar5);
                                                jsonNull3 = JsonNull.INSTANCE;
                                            } else if (obj7 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (String) obj7);
                                            } else if (obj7 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (Number) obj7);
                                            } else if (obj7 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (Boolean) obj7);
                                            } else {
                                                if (!(obj7 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj7);
                                                }
                                                jsonObjectBuilderH3 = b0.i.h(iVar5);
                                                jsonNull3 = (JsonElement) obj7;
                                            }
                                            jsonObjectBuilderH3.put(str5, jsonNull3);
                                        }
                                        th8 = Result.exceptionOrNull-impl(obj7);
                                        if (th8 != null) {
                                            s0.a aVar4 = s0.a;
                                            aVar4.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                                            aVar4.d(th8);
                                            b0.i.k(iVar5, str5, th8);
                                        }
                                        break;
                                    } else {
                                        iVar5.j().add(dVarF3);
                                        iVar6 = iVar5;
                                    }
                                    bundle4 = r3.u;
                                    str6 = "scale";
                                    dVarF4 = b0.i.f(iVar6, "scale", CollectionsKt.emptyList());
                                    if (dVarF4 == null) {
                                        try {
                                            Result.Companion companion13 = Result.Companion;
                                            try {
                                                obj9 = Result.constructor-impl(Boxing.boxInt(bundle4.getInt("scale", 0)));
                                                int iN10 = n();
                                                int iL6 = (iN10 * (l() + iN10)) % m();
                                            } catch (Throwable th27) {
                                                Result.Companion companion14 = Result.Companion;
                                                obj9 = Result.constructor-impl(ResultKt.createFailure(th27));
                                                int iN11 = ((n() + l()) * n()) % m();
                                                k();
                                            }
                                            th7 = Result.exceptionOrNull-impl(obj9);
                                            if (th7 != null) {
                                                throw th7;
                                            }
                                            int iN12 = ((n() + l()) * n()) % m();
                                            k();
                                            iVar7 = iVar6;
                                            i6 = 1;
                                            try {
                                                obj10 = Result.constructor-impl(obj9);
                                            } catch (Throwable th28) {
                                                th = th28;
                                                Result.Companion companion15 = Result.Companion;
                                                obj10 = Result.constructor-impl(ResultKt.createFailure(th));
                                            }
                                            if (Result.isSuccess-impl(obj10) && (i6 != 0 || obj10 != null)) {
                                                if (obj10 == null) {
                                                    jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                    jsonNull4 = JsonNull.INSTANCE;
                                                } else if (obj10 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) obj10);
                                                } else if (obj10 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) obj10);
                                                } else if (obj10 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) obj10);
                                                } else {
                                                    if (obj10 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj10);
                                                    }
                                                    jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                    jsonNull4 = (JsonElement) obj10;
                                                }
                                                jsonObjectBuilderH4.put(str6, jsonNull4);
                                            }
                                            th10 = Result.exceptionOrNull-impl(obj10);
                                            if (th10 != null) {
                                                s0.a aVar5 = s0.a;
                                                aVar5.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                                aVar5.d(th10);
                                                b0.i.k(iVar6, str6, th10);
                                            }
                                            iVar6 = iVar7;
                                        } catch (Throwable th29) {
                                            th = th29;
                                            iVar7 = iVar6;
                                            i6 = 1;
                                        }
                                        Result.Companion companion16 = Result.Companion;
                                        obj10 = Result.constructor-impl(ResultKt.createFailure(th));
                                        if (Result.isSuccess-impl(obj10)) {
                                            if (obj10 == null) {
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonNull4 = JsonNull.INSTANCE;
                                            } else if (obj10 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) obj10);
                                            } else if (obj10 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) obj10);
                                            } else if (obj10 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) obj10);
                                            } else {
                                                if (obj10 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj10);
                                                }
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonNull4 = (JsonElement) obj10;
                                            }
                                            jsonObjectBuilderH4.put(str6, jsonNull4);
                                        }
                                        th10 = Result.exceptionOrNull-impl(obj10);
                                        if (th10 != null) {
                                            s0.a aVar6 = s0.a;
                                            aVar6.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                            aVar6.d(th10);
                                            b0.i.k(iVar6, str6, th10);
                                        }
                                        iVar6 = iVar7;
                                        break;
                                    } else {
                                        iVar6.j().add(dVarF4);
                                    }
                                    bundle5 = r3.u;
                                    List listEmptyList = CollectionsKt.emptyList();
                                    str7 = OrionCommonAnalyticsConstants.KEY_STATUS;
                                    dVarF5 = b0.i.f(iVar6, OrionCommonAnalyticsConstants.KEY_STATUS, listEmptyList);
                                    if (dVarF5 == null) {
                                        try {
                                            Result.Companion companion17 = Result.Companion;
                                            try {
                                                i9 = bundle5.getInt(OrionCommonAnalyticsConstants.KEY_STATUS, -1);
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
                                                    obj11 = Result.constructor-impl(str8);
                                                    break;
                                                } catch (Throwable th30) {
                                                    th = th30;
                                                    try {
                                                        Result.Companion companion18 = Result.Companion;
                                                        obj11 = Result.constructor-impl(ResultKt.createFailure(th));
                                                    } catch (Throwable th31) {
                                                        th = th31;
                                                        i8 = i7;
                                                        iVar8 = iVar6;
                                                        iVar9 = iVar8;
                                                    }
                                                }
                                            } catch (Throwable th32) {
                                                th = th32;
                                                i7 = 1;
                                            }
                                            th9 = Result.exceptionOrNull-impl(obj11);
                                            if (th9 != null) {
                                                throw th9;
                                            }
                                            i8 = i7;
                                            iVar8 = iVar6;
                                            iVar9 = iVar8;
                                            try {
                                                obj12 = Result.constructor-impl(obj11);
                                            } catch (Throwable th33) {
                                                th = th33;
                                                Result.Companion companion19 = Result.Companion;
                                                obj12 = Result.constructor-impl(ResultKt.createFailure(th));
                                            }
                                            if (Result.isSuccess-impl(obj12) && (i8 != 0 || obj12 != null)) {
                                                if (obj12 == null) {
                                                    jsonObjectBuilderH5 = b0.i.h(iVar8);
                                                    jsonNull5 = JsonNull.INSTANCE;
                                                } else if (obj12 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (String) obj12);
                                                } else if (obj12 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Number) obj12);
                                                } else if (obj12 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Boolean) obj12);
                                                } else {
                                                    if (!(obj12 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj12);
                                                    }
                                                    jsonObjectBuilderH5 = b0.i.h(iVar8);
                                                    jsonNull5 = (JsonElement) obj12;
                                                }
                                                jsonObjectBuilderH5.put(str7, jsonNull5);
                                            }
                                            th12 = Result.exceptionOrNull-impl(obj12);
                                            if (th12 != null) {
                                                s0.a aVar7 = s0.a;
                                                aVar7.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                                aVar7.d(th12);
                                                b0.i.k(iVar8, str7, th12);
                                            }
                                            iVar10 = iVar9;
                                        } catch (Throwable th34) {
                                            th = th34;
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
                                    bundle6 = r3.u;
                                    str9 = "technology";
                                    dVarF6 = b0.i.f(iVar10, "technology", CollectionsKt.emptyList());
                                    if (dVarF6 == null) {
                                        try {
                                            Result.Companion companion20 = Result.Companion;
                                            try {
                                                obj13 = Result.constructor-impl(bundle6.getString("technology", null));
                                            } catch (Throwable th35) {
                                                Result.Companion companion21 = Result.Companion;
                                                obj13 = Result.constructor-impl(ResultKt.createFailure(th35));
                                            }
                                            th11 = Result.exceptionOrNull-impl(obj13);
                                            if (th11 != null) {
                                                throw th11;
                                            }
                                            i11 = i7;
                                            iVar11 = iVar10;
                                            try {
                                                obj14 = Result.constructor-impl(obj13);
                                            } catch (Throwable th36) {
                                                th = th36;
                                                Result.Companion companion22 = Result.Companion;
                                                obj14 = Result.constructor-impl(ResultKt.createFailure(th));
                                            }
                                            if (Result.isSuccess-impl(obj14) && (i11 != 0 || obj14 != null)) {
                                                if (obj14 == null) {
                                                    jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                    jsonNull6 = JsonNull.INSTANCE;
                                                } else if (obj14 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) obj14);
                                                } else if (obj14 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) obj14);
                                                } else if (obj14 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) obj14);
                                                } else {
                                                    if (obj14 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj14);
                                                    }
                                                    jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                    jsonNull6 = (JsonElement) obj14;
                                                }
                                                jsonObjectBuilderH6.put(str9, jsonNull6);
                                            }
                                            th14 = Result.exceptionOrNull-impl(obj14);
                                            if (th14 != null) {
                                                s0.a aVar8 = s0.a;
                                                aVar8.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                                aVar8.d(th14);
                                                b0.i.k(iVar10, str9, th14);
                                            }
                                            iVar10 = iVar11;
                                        } catch (Throwable th37) {
                                            th = th37;
                                            i11 = i7;
                                            iVar11 = iVar10;
                                        }
                                        Result.Companion companion23 = Result.Companion;
                                        obj14 = Result.constructor-impl(ResultKt.createFailure(th));
                                        if (Result.isSuccess-impl(obj14)) {
                                            if (obj14 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = JsonNull.INSTANCE;
                                            } else if (obj14 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) obj14);
                                            } else if (obj14 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) obj14);
                                            } else if (obj14 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) obj14);
                                            } else {
                                                if (obj14 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj14);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = (JsonElement) obj14;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonNull6);
                                        }
                                        th14 = Result.exceptionOrNull-impl(obj14);
                                        if (th14 != null) {
                                            s0.a aVar9 = s0.a;
                                            aVar9.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar9.d(th14);
                                            b0.i.k(iVar10, str9, th14);
                                        }
                                        iVar10 = iVar11;
                                        break;
                                    } else {
                                        iVar10.j().add(dVarF6);
                                    }
                                    bundle7 = r3.u;
                                    str10 = "temperature";
                                    dVarF7 = b0.i.f(iVar10, "temperature", CollectionsKt.emptyList());
                                    if (dVarF7 == null) {
                                        try {
                                            Result.Companion companion24 = Result.Companion;
                                            try {
                                                obj15 = Result.constructor-impl(Boxing.boxInt(bundle7.getInt("temperature", 0)));
                                            } catch (Throwable th38) {
                                                Result.Companion companion25 = Result.Companion;
                                                obj15 = Result.constructor-impl(ResultKt.createFailure(th38));
                                            }
                                            th13 = Result.exceptionOrNull-impl(obj15);
                                            if (th13 != null) {
                                                throw th13;
                                            }
                                            i12 = i7;
                                            iVar12 = iVar10;
                                            try {
                                                obj16 = Result.constructor-impl(obj15);
                                            } catch (Throwable th39) {
                                                th = th39;
                                                Result.Companion companion26 = Result.Companion;
                                                obj16 = Result.constructor-impl(ResultKt.createFailure(th));
                                            }
                                            if (Result.isSuccess-impl(obj16) && (i12 != 0 || obj16 != null)) {
                                                if (obj16 == null) {
                                                    jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                    jsonNull7 = JsonNull.INSTANCE;
                                                } else if (obj16 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) obj16);
                                                } else if (obj16 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) obj16);
                                                } else if (obj16 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) obj16);
                                                } else {
                                                    if (obj16 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                    }
                                                    jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                    jsonNull7 = (JsonElement) obj16;
                                                }
                                                jsonObjectBuilderH7.put(str10, jsonNull7);
                                            }
                                            th16 = Result.exceptionOrNull-impl(obj16);
                                            if (th16 != null) {
                                                s0.a aVar10 = s0.a;
                                                aVar10.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                                aVar10.d(th16);
                                                b0.i.k(iVar10, str10, th16);
                                            }
                                            iVar10 = iVar12;
                                        } catch (Throwable th40) {
                                            th = th40;
                                            i12 = i7;
                                            iVar12 = iVar10;
                                        }
                                        Result.Companion companion27 = Result.Companion;
                                        obj16 = Result.constructor-impl(ResultKt.createFailure(th));
                                        if (Result.isSuccess-impl(obj16)) {
                                            if (obj16 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = JsonNull.INSTANCE;
                                            } else if (obj16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) obj16);
                                            } else if (obj16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) obj16);
                                            } else if (obj16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) obj16);
                                            } else {
                                                if (obj16 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = (JsonElement) obj16;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonNull7);
                                        }
                                        th16 = Result.exceptionOrNull-impl(obj16);
                                        if (th16 != null) {
                                            s0.a aVar11 = s0.a;
                                            aVar11.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar11.d(th16);
                                            b0.i.k(iVar10, str10, th16);
                                        }
                                        iVar10 = iVar12;
                                        break;
                                    } else {
                                        iVar10.j().add(dVarF7);
                                    }
                                    bundle8 = r3.u;
                                    dVarF8 = b0.i.f(iVar10, "voltage", CollectionsKt.emptyList());
                                    if (dVarF8 == null) {
                                        try {
                                            Result.Companion companion28 = Result.Companion;
                                            try {
                                                obj18 = Result.constructor-impl(Boxing.boxInt(bundle8.getInt("voltage", 0)));
                                            } catch (Throwable th41) {
                                                Result.Companion companion29 = Result.Companion;
                                                obj18 = Result.constructor-impl(ResultKt.createFailure(th41));
                                            }
                                            th15 = Result.exceptionOrNull-impl(obj18);
                                            if (th15 != null) {
                                                throw th15;
                                            }
                                            r1 = "voltage";
                                            i13 = i7;
                                            iVar13 = iVar10;
                                            obj17 = Result.constructor-impl(obj18);
                                            r2 = r1;
                                        } catch (Throwable th42) {
                                            th = th42;
                                            r3 = "voltage";
                                            i13 = i7;
                                            iVar13 = iVar10;
                                            Result.Companion companion30 = Result.Companion;
                                            obj17 = Result.constructor-impl(ResultKt.createFailure(th));
                                            r2 = r3;
                                        }
                                        if (Result.isSuccess-impl(obj17) && (i13 != 0 || obj17 != null)) {
                                            if (obj17 == null) {
                                                jsonObjectBuilderH8 = b0.i.h(iVar13);
                                                jsonNull8 = JsonNull.INSTANCE;
                                            } else if (obj17 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) obj17);
                                            } else if (obj17 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) obj17);
                                            } else if (obj17 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) obj17);
                                            } else {
                                                if (!(obj17 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                                                }
                                                jsonObjectBuilderH8 = b0.i.h(iVar13);
                                                jsonNull8 = (JsonElement) obj17;
                                            }
                                            jsonObjectBuilderH8.put((String) r2, jsonNull8);
                                        }
                                        th17 = Result.exceptionOrNull-impl(obj17);
                                        if (th17 != null) {
                                            int iN14 = ((n() + l()) * n()) % m();
                                            k();
                                            s0.a aVar12 = s0.a;
                                            aVar12.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                            aVar12.d(th17);
                                            b0.i.k(iVar13, r2, th17);
                                        }
                                        break;
                                    } else {
                                        iVar10.j().add(dVarF8);
                                    }
                                    return Unit.INSTANCE;
                                case 1:
                                    i = r3.r;
                                    Throwable th43 = (Throwable) r3.q;
                                    iVar2 = (b0.i) r3.p;
                                    str = (String) r3.o;
                                    iVar = (b0.i) r3.t;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        obj19 = Result.constructor-impl(obj);
                                        break;
                                    } catch (Throwable th44) {
                                        Result.Companion companion31 = Result.Companion;
                                        obj19 = Result.constructor-impl(ResultKt.createFailure(th44));
                                    }
                                    Throwable th45 = Result.exceptionOrNull-impl(obj19);
                                    if (th45 != null) {
                                        s0.a aVar13 = s0.a;
                                        aVar13.h("Fallback for attribute " + str + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                        aVar13.d(th45);
                                        throw th43;
                                    }
                                    obj2 = Result.constructor-impl(obj19);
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
                                            int iN15 = n();
                                            int iL8 = (iN15 * (l() + iN15)) % m();
                                            jsonNull = (JsonElement) obj2;
                                        }
                                        jsonObjectBuilderH.put(str, jsonNull);
                                    }
                                    th2 = Result.exceptionOrNull-impl(obj2);
                                    if (th2 != null) {
                                        s0.a aVar14 = s0.a;
                                        aVar14.h("Collection of attribute " + str + " failed.", new Object[0]);
                                        aVar14.d(th2);
                                        b0.i.k(iVar2, str, th2);
                                    }
                                    iVar2 = iVar;
                                    bundle = r3.u;
                                    str2 = "level";
                                    dVarF = b0.i.f(iVar2, "level", CollectionsKt.emptyList());
                                    if (dVarF == null) {
                                        iVar2.j().add(dVarF);
                                    } else {
                                        Result.Companion companion32 = Result.Companion;
                                        obj4 = Result.constructor-impl(Boxing.boxInt(bundle.getInt("level", 0)));
                                        th = Result.exceptionOrNull-impl(obj4);
                                        if (th == null) {
                                            int iN16 = ((n() + l()) * n()) % m();
                                            k();
                                            throw th;
                                        }
                                        iVar3 = iVar2;
                                        i2 = 1;
                                        obj3 = Result.constructor-impl(obj4);
                                        if (Result.isSuccess-impl(obj3)) {
                                            if (obj3 == null) {
                                                b0.i.h(iVar2).put(str2, JsonNull.INSTANCE);
                                            } else {
                                                if (obj3 instanceof String) {
                                                    JsonObjectBuilder jsonObjectBuilderH10 = b0.i.h(iVar2);
                                                    int iN17 = n();
                                                    int iL9 = (iN17 * (l() + iN17)) % m();
                                                    JsonElementBuildersKt.put(jsonObjectBuilderH10, str2, (String) obj3);
                                                } else if (obj3 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Number) obj3);
                                                } else if (obj3 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Boolean) obj3);
                                                } else {
                                                    if (obj3 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj3);
                                                    }
                                                    b0.i.h(iVar2).put(str2, (JsonElement) obj3);
                                                }
                                                int iN18 = ((n() + l()) * n()) % m();
                                                k();
                                            }
                                            int iN19 = n();
                                            int iL10 = (iN19 * (l() + iN19)) % m();
                                        }
                                        int iN20 = n();
                                        int iL11 = (iN20 * (l() + iN20)) % m();
                                        th4 = Result.exceptionOrNull-impl(obj3);
                                        if (th4 != null) {
                                            s0.a aVar15 = s0.a;
                                            aVar15.h("Collection of attribute " + str2 + " failed.", new Object[0]);
                                            aVar15.d(th4);
                                            b0.i.k(iVar2, str2, th4);
                                            int iN21 = ((n() + l()) * n()) % m();
                                            k();
                                        }
                                        iVar2 = iVar3;
                                    }
                                    bundle2 = r3.u;
                                    str3 = "plugged";
                                    dVarF2 = b0.i.f(iVar2, "plugged", CollectionsKt.emptyList());
                                    if (dVarF2 == null) {
                                        iVar2.j().add(dVarF2);
                                        iVar5 = iVar2;
                                    } else {
                                        Result.Companion companion33 = Result.Companion;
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
                                        obj5 = Result.constructor-impl(str4);
                                        th3 = Result.exceptionOrNull-impl(obj5);
                                        if (th3 == null) {
                                            throw th3;
                                        }
                                        iVar4 = iVar2;
                                        i3 = 1;
                                        obj6 = Result.constructor-impl(obj5);
                                        if (Result.isSuccess-impl(obj6)) {
                                            if (obj6 == null) {
                                                jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                jsonNull2 = JsonNull.INSTANCE;
                                            } else if (obj6 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (String) obj6);
                                            } else if (obj6 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Number) obj6);
                                            } else if (obj6 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Boolean) obj6);
                                            } else {
                                                if (!(obj6 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj6);
                                                }
                                                jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                jsonNull2 = (JsonElement) obj6;
                                            }
                                            jsonObjectBuilderH2.put(str3, jsonNull2);
                                        }
                                        th6 = Result.exceptionOrNull-impl(obj6);
                                        if (th6 != null) {
                                            s0.a aVar16 = s0.a;
                                            aVar16.h("Collection of attribute " + str3 + " failed.", new Object[0]);
                                            aVar16.d(th6);
                                            b0.i.k(iVar2, str3, th6);
                                        }
                                        iVar5 = iVar4;
                                    }
                                    bundle3 = r3.u;
                                    str5 = "present";
                                    dVarF3 = b0.i.f(iVar5, "present", CollectionsKt.emptyList());
                                    if (dVarF3 == null) {
                                        iVar5.j().add(dVarF3);
                                        iVar6 = iVar5;
                                    } else {
                                        Result.Companion companion110 = Result.Companion;
                                        obj8 = Result.constructor-impl(Boxing.boxBoolean(bundle3.getBoolean("present", false)));
                                        th5 = Result.exceptionOrNull-impl(obj8);
                                        if (th5 != null) {
                                            throw th5;
                                        }
                                        iVar6 = iVar5;
                                        i5 = 1;
                                        obj7 = Result.constructor-impl(obj8);
                                        if (Result.isSuccess-impl(obj7)) {
                                            if (obj7 == null) {
                                                jsonObjectBuilderH3 = b0.i.h(iVar5);
                                                jsonNull3 = JsonNull.INSTANCE;
                                            } else if (obj7 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (String) obj7);
                                            } else if (obj7 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (Number) obj7);
                                            } else if (obj7 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (Boolean) obj7);
                                            } else {
                                                if (!(obj7 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj7);
                                                }
                                                jsonObjectBuilderH3 = b0.i.h(iVar5);
                                                jsonNull3 = (JsonElement) obj7;
                                            }
                                            jsonObjectBuilderH3.put(str5, jsonNull3);
                                        }
                                        th8 = Result.exceptionOrNull-impl(obj7);
                                        if (th8 != null) {
                                            s0.a aVar17 = s0.a;
                                            aVar17.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                                            aVar17.d(th8);
                                            b0.i.k(iVar5, str5, th8);
                                        }
                                    }
                                    bundle4 = r3.u;
                                    str6 = "scale";
                                    dVarF4 = b0.i.f(iVar6, "scale", CollectionsKt.emptyList());
                                    if (dVarF4 == null) {
                                        iVar6.j().add(dVarF4);
                                    } else {
                                        Result.Companion companion111 = Result.Companion;
                                        obj9 = Result.constructor-impl(Boxing.boxInt(bundle4.getInt("scale", 0)));
                                        int iN110 = n();
                                        int iL12 = (iN110 * (l() + iN110)) % m();
                                        th7 = Result.exceptionOrNull-impl(obj9);
                                        if (th7 != null) {
                                            throw th7;
                                        }
                                        int iN111 = ((n() + l()) * n()) % m();
                                        k();
                                        iVar7 = iVar6;
                                        i6 = 1;
                                        obj10 = Result.constructor-impl(obj9);
                                        if (Result.isSuccess-impl(obj10)) {
                                            if (obj10 == null) {
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonNull4 = JsonNull.INSTANCE;
                                            } else if (obj10 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) obj10);
                                            } else if (obj10 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) obj10);
                                            } else if (obj10 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) obj10);
                                            } else {
                                                if (obj10 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj10);
                                                }
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonNull4 = (JsonElement) obj10;
                                            }
                                            jsonObjectBuilderH4.put(str6, jsonNull4);
                                        }
                                        th10 = Result.exceptionOrNull-impl(obj10);
                                        if (th10 != null) {
                                            s0.a aVar18 = s0.a;
                                            aVar18.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                            aVar18.d(th10);
                                            b0.i.k(iVar6, str6, th10);
                                        }
                                        iVar6 = iVar7;
                                        Result.Companion companion112 = Result.Companion;
                                        obj10 = Result.constructor-impl(ResultKt.createFailure(th));
                                        if (Result.isSuccess-impl(obj10)) {
                                            if (obj10 == null) {
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonNull4 = JsonNull.INSTANCE;
                                            } else if (obj10 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) obj10);
                                            } else if (obj10 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) obj10);
                                            } else if (obj10 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) obj10);
                                            } else {
                                                if (obj10 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj10);
                                                }
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonNull4 = (JsonElement) obj10;
                                            }
                                            jsonObjectBuilderH4.put(str6, jsonNull4);
                                        }
                                        th10 = Result.exceptionOrNull-impl(obj10);
                                        if (th10 != null) {
                                            s0.a aVar19 = s0.a;
                                            aVar19.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                            aVar19.d(th10);
                                            b0.i.k(iVar6, str6, th10);
                                        }
                                        iVar6 = iVar7;
                                    }
                                    bundle5 = r3.u;
                                    List listEmptyList2 = CollectionsKt.emptyList();
                                    str7 = OrionCommonAnalyticsConstants.KEY_STATUS;
                                    dVarF5 = b0.i.f(iVar6, OrionCommonAnalyticsConstants.KEY_STATUS, listEmptyList2);
                                    if (dVarF5 == null) {
                                        iVar6.j().add(dVarF5);
                                        int iN112 = n();
                                        int iL13 = (iN112 * (l() + iN112)) % m();
                                        iVar10 = iVar6;
                                        i7 = 1;
                                    } else {
                                        Result.Companion companion113 = Result.Companion;
                                        i9 = bundle5.getInt(OrionCommonAnalyticsConstants.KEY_STATUS, -1);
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
                                        obj11 = Result.constructor-impl(str8);
                                        th9 = Result.exceptionOrNull-impl(obj11);
                                        if (th9 != null) {
                                            throw th9;
                                        }
                                        i8 = i7;
                                        iVar8 = iVar6;
                                        iVar9 = iVar8;
                                        obj12 = Result.constructor-impl(obj11);
                                        if (Result.isSuccess-impl(obj12)) {
                                            if (obj12 == null) {
                                                jsonObjectBuilderH5 = b0.i.h(iVar8);
                                                jsonNull5 = JsonNull.INSTANCE;
                                            } else if (obj12 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (String) obj12);
                                            } else if (obj12 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Number) obj12);
                                            } else if (obj12 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Boolean) obj12);
                                            } else {
                                                if (!(obj12 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj12);
                                                }
                                                jsonObjectBuilderH5 = b0.i.h(iVar8);
                                                jsonNull5 = (JsonElement) obj12;
                                            }
                                            jsonObjectBuilderH5.put(str7, jsonNull5);
                                        }
                                        th12 = Result.exceptionOrNull-impl(obj12);
                                        if (th12 != null) {
                                            s0.a aVar20 = s0.a;
                                            aVar20.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                            aVar20.d(th12);
                                            b0.i.k(iVar8, str7, th12);
                                        }
                                        iVar10 = iVar9;
                                    }
                                    bundle6 = r3.u;
                                    str9 = "technology";
                                    dVarF6 = b0.i.f(iVar10, "technology", CollectionsKt.emptyList());
                                    if (dVarF6 == null) {
                                        iVar10.j().add(dVarF6);
                                    } else {
                                        Result.Companion companion210 = Result.Companion;
                                        obj13 = Result.constructor-impl(bundle6.getString("technology", null));
                                        th11 = Result.exceptionOrNull-impl(obj13);
                                        if (th11 != null) {
                                            throw th11;
                                        }
                                        i11 = i7;
                                        iVar11 = iVar10;
                                        obj14 = Result.constructor-impl(obj13);
                                        if (Result.isSuccess-impl(obj14)) {
                                            if (obj14 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = JsonNull.INSTANCE;
                                            } else if (obj14 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) obj14);
                                            } else if (obj14 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) obj14);
                                            } else if (obj14 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) obj14);
                                            } else {
                                                if (obj14 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj14);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = (JsonElement) obj14;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonNull6);
                                        }
                                        th14 = Result.exceptionOrNull-impl(obj14);
                                        if (th14 != null) {
                                            s0.a aVar21 = s0.a;
                                            aVar21.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar21.d(th14);
                                            b0.i.k(iVar10, str9, th14);
                                        }
                                        iVar10 = iVar11;
                                        Result.Companion companion211 = Result.Companion;
                                        obj14 = Result.constructor-impl(ResultKt.createFailure(th));
                                        if (Result.isSuccess-impl(obj14)) {
                                            if (obj14 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = JsonNull.INSTANCE;
                                            } else if (obj14 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) obj14);
                                            } else if (obj14 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) obj14);
                                            } else if (obj14 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) obj14);
                                            } else {
                                                if (obj14 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj14);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = (JsonElement) obj14;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonNull6);
                                        }
                                        th14 = Result.exceptionOrNull-impl(obj14);
                                        if (th14 != null) {
                                            s0.a aVar22 = s0.a;
                                            aVar22.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar22.d(th14);
                                            b0.i.k(iVar10, str9, th14);
                                        }
                                        iVar10 = iVar11;
                                    }
                                    bundle7 = r3.u;
                                    str10 = "temperature";
                                    dVarF7 = b0.i.f(iVar10, "temperature", CollectionsKt.emptyList());
                                    if (dVarF7 == null) {
                                        iVar10.j().add(dVarF7);
                                    } else {
                                        Result.Companion companion212 = Result.Companion;
                                        obj15 = Result.constructor-impl(Boxing.boxInt(bundle7.getInt("temperature", 0)));
                                        th13 = Result.exceptionOrNull-impl(obj15);
                                        if (th13 != null) {
                                            throw th13;
                                        }
                                        i12 = i7;
                                        iVar12 = iVar10;
                                        obj16 = Result.constructor-impl(obj15);
                                        if (Result.isSuccess-impl(obj16)) {
                                            if (obj16 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = JsonNull.INSTANCE;
                                            } else if (obj16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) obj16);
                                            } else if (obj16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) obj16);
                                            } else if (obj16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) obj16);
                                            } else {
                                                if (obj16 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = (JsonElement) obj16;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonNull7);
                                        }
                                        th16 = Result.exceptionOrNull-impl(obj16);
                                        if (th16 != null) {
                                            s0.a aVar110 = s0.a;
                                            aVar110.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar110.d(th16);
                                            b0.i.k(iVar10, str10, th16);
                                        }
                                        iVar10 = iVar12;
                                        Result.Companion companion213 = Result.Companion;
                                        obj16 = Result.constructor-impl(ResultKt.createFailure(th));
                                        if (Result.isSuccess-impl(obj16)) {
                                            if (obj16 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = JsonNull.INSTANCE;
                                            } else if (obj16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) obj16);
                                            } else if (obj16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) obj16);
                                            } else if (obj16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) obj16);
                                            } else {
                                                if (obj16 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = (JsonElement) obj16;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonNull7);
                                        }
                                        th16 = Result.exceptionOrNull-impl(obj16);
                                        if (th16 != null) {
                                            s0.a aVar111 = s0.a;
                                            aVar111.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar111.d(th16);
                                            b0.i.k(iVar10, str10, th16);
                                        }
                                        iVar10 = iVar12;
                                    }
                                    bundle8 = r3.u;
                                    dVarF8 = b0.i.f(iVar10, "voltage", CollectionsKt.emptyList());
                                    if (dVarF8 == null) {
                                        iVar10.j().add(dVarF8);
                                    } else {
                                        Result.Companion companion214 = Result.Companion;
                                        obj18 = Result.constructor-impl(Boxing.boxInt(bundle8.getInt("voltage", 0)));
                                        th15 = Result.exceptionOrNull-impl(obj18);
                                        if (th15 != null) {
                                            throw th15;
                                        }
                                        r1 = "voltage";
                                        i13 = i7;
                                        iVar13 = iVar10;
                                        obj17 = Result.constructor-impl(obj18);
                                        r2 = r1;
                                        if (Result.isSuccess-impl(obj17)) {
                                            if (obj17 == null) {
                                                jsonObjectBuilderH8 = b0.i.h(iVar13);
                                                jsonNull8 = JsonNull.INSTANCE;
                                            } else if (obj17 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) obj17);
                                            } else if (obj17 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) obj17);
                                            } else if (obj17 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) obj17);
                                            } else {
                                                if (!(obj17 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                                                }
                                                jsonObjectBuilderH8 = b0.i.h(iVar13);
                                                jsonNull8 = (JsonElement) obj17;
                                            }
                                            jsonObjectBuilderH8.put((String) r2, jsonNull8);
                                        }
                                        th17 = Result.exceptionOrNull-impl(obj17);
                                        if (th17 != null) {
                                            int iN113 = ((n() + l()) * n()) % m();
                                            k();
                                            s0.a aVar112 = s0.a;
                                            aVar112.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                            aVar112.d(th17);
                                            b0.i.k(iVar13, r2, th17);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                case 2:
                                    i2 = r3.r;
                                    Throwable th46 = (Throwable) r3.q;
                                    iVar2 = (b0.i) r3.p;
                                    str2 = (String) r3.o;
                                    iVar3 = (b0.i) r3.t;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        obj4 = Result.constructor-impl(obj);
                                        break;
                                    } catch (Throwable th47) {
                                        Result.Companion companion34 = Result.Companion;
                                        obj4 = Result.constructor-impl(ResultKt.createFailure(th47));
                                    }
                                    Throwable th48 = Result.exceptionOrNull-impl(obj4);
                                    if (th48 != null) {
                                        s0.a aVar23 = s0.a;
                                        aVar23.h("Fallback for attribute " + str2 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                        aVar23.d(th48);
                                        throw th46;
                                    }
                                    obj3 = Result.constructor-impl(obj4);
                                    if (Result.isSuccess-impl(obj3)) {
                                        if (obj3 == null) {
                                            b0.i.h(iVar2).put(str2, JsonNull.INSTANCE);
                                        } else {
                                            if (obj3 instanceof String) {
                                                JsonObjectBuilder jsonObjectBuilderH11 = b0.i.h(iVar2);
                                                int iN114 = n();
                                                int iL14 = (iN114 * (l() + iN114)) % m();
                                                JsonElementBuildersKt.put(jsonObjectBuilderH11, str2, (String) obj3);
                                            } else if (obj3 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Number) obj3);
                                            } else if (obj3 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Boolean) obj3);
                                            } else {
                                                if (obj3 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj3);
                                                }
                                                b0.i.h(iVar2).put(str2, (JsonElement) obj3);
                                            }
                                            int iN115 = ((n() + l()) * n()) % m();
                                            k();
                                        }
                                        int iN116 = n();
                                        int iL15 = (iN116 * (l() + iN116)) % m();
                                    }
                                    int iN22 = n();
                                    int iL16 = (iN22 * (l() + iN22)) % m();
                                    th4 = Result.exceptionOrNull-impl(obj3);
                                    if (th4 != null) {
                                        s0.a aVar113 = s0.a;
                                        aVar113.h("Collection of attribute " + str2 + " failed.", new Object[0]);
                                        aVar113.d(th4);
                                        b0.i.k(iVar2, str2, th4);
                                        int iN23 = ((n() + l()) * n()) % m();
                                        k();
                                    }
                                    iVar2 = iVar3;
                                    bundle2 = r3.u;
                                    str3 = "plugged";
                                    dVarF2 = b0.i.f(iVar2, "plugged", CollectionsKt.emptyList());
                                    if (dVarF2 == null) {
                                        iVar2.j().add(dVarF2);
                                        iVar5 = iVar2;
                                    } else {
                                        Result.Companion companion35 = Result.Companion;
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
                                        obj5 = Result.constructor-impl(str4);
                                        th3 = Result.exceptionOrNull-impl(obj5);
                                        if (th3 == null) {
                                            throw th3;
                                        }
                                        iVar4 = iVar2;
                                        i3 = 1;
                                        obj6 = Result.constructor-impl(obj5);
                                        if (Result.isSuccess-impl(obj6)) {
                                            if (obj6 == null) {
                                                jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                jsonNull2 = JsonNull.INSTANCE;
                                            } else if (obj6 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (String) obj6);
                                            } else if (obj6 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Number) obj6);
                                            } else if (obj6 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Boolean) obj6);
                                            } else {
                                                if (!(obj6 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj6);
                                                }
                                                jsonObjectBuilderH2 = b0.i.h(iVar2);
                                                jsonNull2 = (JsonElement) obj6;
                                            }
                                            jsonObjectBuilderH2.put(str3, jsonNull2);
                                        }
                                        th6 = Result.exceptionOrNull-impl(obj6);
                                        if (th6 != null) {
                                            s0.a aVar114 = s0.a;
                                            aVar114.h("Collection of attribute " + str3 + " failed.", new Object[0]);
                                            aVar114.d(th6);
                                            b0.i.k(iVar2, str3, th6);
                                        }
                                        iVar5 = iVar4;
                                    }
                                    bundle3 = r3.u;
                                    str5 = "present";
                                    dVarF3 = b0.i.f(iVar5, "present", CollectionsKt.emptyList());
                                    if (dVarF3 == null) {
                                        iVar5.j().add(dVarF3);
                                        iVar6 = iVar5;
                                    } else {
                                        Result.Companion companion114 = Result.Companion;
                                        obj8 = Result.constructor-impl(Boxing.boxBoolean(bundle3.getBoolean("present", false)));
                                        th5 = Result.exceptionOrNull-impl(obj8);
                                        if (th5 != null) {
                                            throw th5;
                                        }
                                        iVar6 = iVar5;
                                        i5 = 1;
                                        obj7 = Result.constructor-impl(obj8);
                                        if (Result.isSuccess-impl(obj7)) {
                                            if (obj7 == null) {
                                                jsonObjectBuilderH3 = b0.i.h(iVar5);
                                                jsonNull3 = JsonNull.INSTANCE;
                                            } else if (obj7 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (String) obj7);
                                            } else if (obj7 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (Number) obj7);
                                            } else if (obj7 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (Boolean) obj7);
                                            } else {
                                                if (!(obj7 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj7);
                                                }
                                                jsonObjectBuilderH3 = b0.i.h(iVar5);
                                                jsonNull3 = (JsonElement) obj7;
                                            }
                                            jsonObjectBuilderH3.put(str5, jsonNull3);
                                        }
                                        th8 = Result.exceptionOrNull-impl(obj7);
                                        if (th8 != null) {
                                            s0.a aVar115 = s0.a;
                                            aVar115.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                                            aVar115.d(th8);
                                            b0.i.k(iVar5, str5, th8);
                                        }
                                    }
                                    bundle4 = r3.u;
                                    str6 = "scale";
                                    dVarF4 = b0.i.f(iVar6, "scale", CollectionsKt.emptyList());
                                    if (dVarF4 == null) {
                                        iVar6.j().add(dVarF4);
                                    } else {
                                        Result.Companion companion115 = Result.Companion;
                                        obj9 = Result.constructor-impl(Boxing.boxInt(bundle4.getInt("scale", 0)));
                                        int iN117 = n();
                                        int iL17 = (iN117 * (l() + iN117)) % m();
                                        th7 = Result.exceptionOrNull-impl(obj9);
                                        if (th7 != null) {
                                            throw th7;
                                        }
                                        int iN118 = ((n() + l()) * n()) % m();
                                        k();
                                        iVar7 = iVar6;
                                        i6 = 1;
                                        obj10 = Result.constructor-impl(obj9);
                                        if (Result.isSuccess-impl(obj10)) {
                                            if (obj10 == null) {
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonNull4 = JsonNull.INSTANCE;
                                            } else if (obj10 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) obj10);
                                            } else if (obj10 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) obj10);
                                            } else if (obj10 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) obj10);
                                            } else {
                                                if (obj10 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj10);
                                                }
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonNull4 = (JsonElement) obj10;
                                            }
                                            jsonObjectBuilderH4.put(str6, jsonNull4);
                                        }
                                        th10 = Result.exceptionOrNull-impl(obj10);
                                        if (th10 != null) {
                                            s0.a aVar116 = s0.a;
                                            aVar116.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                            aVar116.d(th10);
                                            b0.i.k(iVar6, str6, th10);
                                        }
                                        iVar6 = iVar7;
                                        Result.Companion companion116 = Result.Companion;
                                        obj10 = Result.constructor-impl(ResultKt.createFailure(th));
                                        if (Result.isSuccess-impl(obj10)) {
                                            if (obj10 == null) {
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonNull4 = JsonNull.INSTANCE;
                                            } else if (obj10 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) obj10);
                                            } else if (obj10 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) obj10);
                                            } else if (obj10 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) obj10);
                                            } else {
                                                if (obj10 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj10);
                                                }
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonNull4 = (JsonElement) obj10;
                                            }
                                            jsonObjectBuilderH4.put(str6, jsonNull4);
                                        }
                                        th10 = Result.exceptionOrNull-impl(obj10);
                                        if (th10 != null) {
                                            s0.a aVar117 = s0.a;
                                            aVar117.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                            aVar117.d(th10);
                                            b0.i.k(iVar6, str6, th10);
                                        }
                                        iVar6 = iVar7;
                                    }
                                    bundle5 = r3.u;
                                    List listEmptyList3 = CollectionsKt.emptyList();
                                    str7 = OrionCommonAnalyticsConstants.KEY_STATUS;
                                    dVarF5 = b0.i.f(iVar6, OrionCommonAnalyticsConstants.KEY_STATUS, listEmptyList3);
                                    if (dVarF5 == null) {
                                        iVar6.j().add(dVarF5);
                                        int iN119 = n();
                                        int iL18 = (iN119 * (l() + iN119)) % m();
                                        iVar10 = iVar6;
                                        i7 = 1;
                                    } else {
                                        Result.Companion companion117 = Result.Companion;
                                        i9 = bundle5.getInt(OrionCommonAnalyticsConstants.KEY_STATUS, -1);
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
                                        obj11 = Result.constructor-impl(str8);
                                        th9 = Result.exceptionOrNull-impl(obj11);
                                        if (th9 != null) {
                                            throw th9;
                                        }
                                        i8 = i7;
                                        iVar8 = iVar6;
                                        iVar9 = iVar8;
                                        obj12 = Result.constructor-impl(obj11);
                                        if (Result.isSuccess-impl(obj12)) {
                                            if (obj12 == null) {
                                                jsonObjectBuilderH5 = b0.i.h(iVar8);
                                                jsonNull5 = JsonNull.INSTANCE;
                                            } else if (obj12 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (String) obj12);
                                            } else if (obj12 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Number) obj12);
                                            } else if (obj12 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Boolean) obj12);
                                            } else {
                                                if (!(obj12 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj12);
                                                }
                                                jsonObjectBuilderH5 = b0.i.h(iVar8);
                                                jsonNull5 = (JsonElement) obj12;
                                            }
                                            jsonObjectBuilderH5.put(str7, jsonNull5);
                                        }
                                        th12 = Result.exceptionOrNull-impl(obj12);
                                        if (th12 != null) {
                                            s0.a aVar24 = s0.a;
                                            aVar24.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                            aVar24.d(th12);
                                            b0.i.k(iVar8, str7, th12);
                                        }
                                        iVar10 = iVar9;
                                    }
                                    bundle6 = r3.u;
                                    str9 = "technology";
                                    dVarF6 = b0.i.f(iVar10, "technology", CollectionsKt.emptyList());
                                    if (dVarF6 == null) {
                                        iVar10.j().add(dVarF6);
                                    } else {
                                        Result.Companion companion215 = Result.Companion;
                                        obj13 = Result.constructor-impl(bundle6.getString("technology", null));
                                        th11 = Result.exceptionOrNull-impl(obj13);
                                        if (th11 != null) {
                                            throw th11;
                                        }
                                        i11 = i7;
                                        iVar11 = iVar10;
                                        obj14 = Result.constructor-impl(obj13);
                                        if (Result.isSuccess-impl(obj14)) {
                                            if (obj14 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = JsonNull.INSTANCE;
                                            } else if (obj14 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) obj14);
                                            } else if (obj14 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) obj14);
                                            } else if (obj14 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) obj14);
                                            } else {
                                                if (obj14 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj14);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = (JsonElement) obj14;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonNull6);
                                        }
                                        th14 = Result.exceptionOrNull-impl(obj14);
                                        if (th14 != null) {
                                            s0.a aVar25 = s0.a;
                                            aVar25.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar25.d(th14);
                                            b0.i.k(iVar10, str9, th14);
                                        }
                                        iVar10 = iVar11;
                                        Result.Companion companion216 = Result.Companion;
                                        obj14 = Result.constructor-impl(ResultKt.createFailure(th));
                                        if (Result.isSuccess-impl(obj14)) {
                                            if (obj14 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = JsonNull.INSTANCE;
                                            } else if (obj14 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) obj14);
                                            } else if (obj14 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) obj14);
                                            } else if (obj14 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) obj14);
                                            } else {
                                                if (obj14 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj14);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = (JsonElement) obj14;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonNull6);
                                        }
                                        th14 = Result.exceptionOrNull-impl(obj14);
                                        if (th14 != null) {
                                            s0.a aVar26 = s0.a;
                                            aVar26.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar26.d(th14);
                                            b0.i.k(iVar10, str9, th14);
                                        }
                                        iVar10 = iVar11;
                                    }
                                    bundle7 = r3.u;
                                    str10 = "temperature";
                                    dVarF7 = b0.i.f(iVar10, "temperature", CollectionsKt.emptyList());
                                    if (dVarF7 == null) {
                                        iVar10.j().add(dVarF7);
                                    } else {
                                        Result.Companion companion217 = Result.Companion;
                                        obj15 = Result.constructor-impl(Boxing.boxInt(bundle7.getInt("temperature", 0)));
                                        th13 = Result.exceptionOrNull-impl(obj15);
                                        if (th13 != null) {
                                            throw th13;
                                        }
                                        i12 = i7;
                                        iVar12 = iVar10;
                                        obj16 = Result.constructor-impl(obj15);
                                        if (Result.isSuccess-impl(obj16)) {
                                            if (obj16 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = JsonNull.INSTANCE;
                                            } else if (obj16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) obj16);
                                            } else if (obj16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) obj16);
                                            } else if (obj16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) obj16);
                                            } else {
                                                if (obj16 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = (JsonElement) obj16;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonNull7);
                                        }
                                        th16 = Result.exceptionOrNull-impl(obj16);
                                        if (th16 != null) {
                                            s0.a aVar118 = s0.a;
                                            aVar118.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar118.d(th16);
                                            b0.i.k(iVar10, str10, th16);
                                        }
                                        iVar10 = iVar12;
                                        Result.Companion companion218 = Result.Companion;
                                        obj16 = Result.constructor-impl(ResultKt.createFailure(th));
                                        if (Result.isSuccess-impl(obj16)) {
                                            if (obj16 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = JsonNull.INSTANCE;
                                            } else if (obj16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) obj16);
                                            } else if (obj16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) obj16);
                                            } else if (obj16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) obj16);
                                            } else {
                                                if (obj16 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = (JsonElement) obj16;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonNull7);
                                        }
                                        th16 = Result.exceptionOrNull-impl(obj16);
                                        if (th16 != null) {
                                            s0.a aVar119 = s0.a;
                                            aVar119.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar119.d(th16);
                                            b0.i.k(iVar10, str10, th16);
                                        }
                                        iVar10 = iVar12;
                                    }
                                    bundle8 = r3.u;
                                    dVarF8 = b0.i.f(iVar10, "voltage", CollectionsKt.emptyList());
                                    if (dVarF8 == null) {
                                        iVar10.j().add(dVarF8);
                                    } else {
                                        Result.Companion companion219 = Result.Companion;
                                        obj18 = Result.constructor-impl(Boxing.boxInt(bundle8.getInt("voltage", 0)));
                                        th15 = Result.exceptionOrNull-impl(obj18);
                                        if (th15 != null) {
                                            throw th15;
                                        }
                                        r1 = "voltage";
                                        i13 = i7;
                                        iVar13 = iVar10;
                                        obj17 = Result.constructor-impl(obj18);
                                        r2 = r1;
                                        if (Result.isSuccess-impl(obj17)) {
                                            if (obj17 == null) {
                                                jsonObjectBuilderH8 = b0.i.h(iVar13);
                                                jsonNull8 = JsonNull.INSTANCE;
                                            } else if (obj17 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) obj17);
                                            } else if (obj17 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) obj17);
                                            } else if (obj17 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) obj17);
                                            } else {
                                                if (!(obj17 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                                                }
                                                jsonObjectBuilderH8 = b0.i.h(iVar13);
                                                jsonNull8 = (JsonElement) obj17;
                                            }
                                            jsonObjectBuilderH8.put((String) r2, jsonNull8);
                                        }
                                        th17 = Result.exceptionOrNull-impl(obj17);
                                        if (th17 != null) {
                                            int iN1110 = ((n() + l()) * n()) % m();
                                            k();
                                            s0.a aVar1110 = s0.a;
                                            aVar1110.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                            aVar1110.d(th17);
                                            b0.i.k(iVar13, r2, th17);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                case 3:
                                    i3 = r3.r;
                                    Throwable th49 = (Throwable) r3.q;
                                    iVar2 = (b0.i) r3.p;
                                    str3 = (String) r3.o;
                                    iVar4 = (b0.i) r3.t;
                                    try {
                                        try {
                                            ResultKt.throwOnFailure(obj);
                                            obj5 = Result.constructor-impl(obj);
                                        } catch (Throwable th50) {
                                            th = th50;
                                            Result.Companion companion36 = Result.Companion;
                                            obj6 = Result.constructor-impl(ResultKt.createFailure(th));
                                        }
                                        break;
                                    } catch (Throwable th51) {
                                        Result.Companion companion37 = Result.Companion;
                                        obj5 = Result.constructor-impl(ResultKt.createFailure(th51));
                                    }
                                    Throwable th52 = Result.exceptionOrNull-impl(obj5);
                                    if (th52 != null) {
                                        s0.a aVar27 = s0.a;
                                        aVar27.h("Fallback for attribute " + str3 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                        aVar27.d(th52);
                                        throw th49;
                                    }
                                    obj6 = Result.constructor-impl(obj5);
                                    if (Result.isSuccess-impl(obj6)) {
                                        if (obj6 == null) {
                                            jsonObjectBuilderH2 = b0.i.h(iVar2);
                                            jsonNull2 = JsonNull.INSTANCE;
                                        } else if (obj6 instanceof String) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (String) obj6);
                                        } else if (obj6 instanceof Number) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Number) obj6);
                                        } else if (obj6 instanceof Boolean) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Boolean) obj6);
                                        } else {
                                            if (!(obj6 instanceof JsonElement)) {
                                                throw new IllegalArgumentException("The following value is of an unsupported type: " + obj6);
                                            }
                                            jsonObjectBuilderH2 = b0.i.h(iVar2);
                                            jsonNull2 = (JsonElement) obj6;
                                        }
                                        jsonObjectBuilderH2.put(str3, jsonNull2);
                                    }
                                    th6 = Result.exceptionOrNull-impl(obj6);
                                    if (th6 != null) {
                                        s0.a aVar1111 = s0.a;
                                        aVar1111.h("Collection of attribute " + str3 + " failed.", new Object[0]);
                                        aVar1111.d(th6);
                                        b0.i.k(iVar2, str3, th6);
                                    }
                                    iVar5 = iVar4;
                                    bundle3 = r3.u;
                                    str5 = "present";
                                    dVarF3 = b0.i.f(iVar5, "present", CollectionsKt.emptyList());
                                    if (dVarF3 == null) {
                                        iVar5.j().add(dVarF3);
                                        iVar6 = iVar5;
                                    } else {
                                        Result.Companion companion118 = Result.Companion;
                                        obj8 = Result.constructor-impl(Boxing.boxBoolean(bundle3.getBoolean("present", false)));
                                        th5 = Result.exceptionOrNull-impl(obj8);
                                        if (th5 != null) {
                                            throw th5;
                                        }
                                        iVar6 = iVar5;
                                        i5 = 1;
                                        obj7 = Result.constructor-impl(obj8);
                                        if (Result.isSuccess-impl(obj7)) {
                                            if (obj7 == null) {
                                                jsonObjectBuilderH3 = b0.i.h(iVar5);
                                                jsonNull3 = JsonNull.INSTANCE;
                                            } else if (obj7 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (String) obj7);
                                            } else if (obj7 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (Number) obj7);
                                            } else if (obj7 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (Boolean) obj7);
                                            } else {
                                                if (!(obj7 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj7);
                                                }
                                                jsonObjectBuilderH3 = b0.i.h(iVar5);
                                                jsonNull3 = (JsonElement) obj7;
                                            }
                                            jsonObjectBuilderH3.put(str5, jsonNull3);
                                        }
                                        th8 = Result.exceptionOrNull-impl(obj7);
                                        if (th8 != null) {
                                            s0.a aVar1112 = s0.a;
                                            aVar1112.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                                            aVar1112.d(th8);
                                            b0.i.k(iVar5, str5, th8);
                                        }
                                    }
                                    bundle4 = r3.u;
                                    str6 = "scale";
                                    dVarF4 = b0.i.f(iVar6, "scale", CollectionsKt.emptyList());
                                    if (dVarF4 == null) {
                                        iVar6.j().add(dVarF4);
                                    } else {
                                        Result.Companion companion119 = Result.Companion;
                                        obj9 = Result.constructor-impl(Boxing.boxInt(bundle4.getInt("scale", 0)));
                                        int iN1111 = n();
                                        int iL19 = (iN1111 * (l() + iN1111)) % m();
                                        th7 = Result.exceptionOrNull-impl(obj9);
                                        if (th7 != null) {
                                            throw th7;
                                        }
                                        int iN1112 = ((n() + l()) * n()) % m();
                                        k();
                                        iVar7 = iVar6;
                                        i6 = 1;
                                        obj10 = Result.constructor-impl(obj9);
                                        if (Result.isSuccess-impl(obj10)) {
                                            if (obj10 == null) {
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonNull4 = JsonNull.INSTANCE;
                                            } else if (obj10 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) obj10);
                                            } else if (obj10 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) obj10);
                                            } else if (obj10 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) obj10);
                                            } else {
                                                if (obj10 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj10);
                                                }
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonNull4 = (JsonElement) obj10;
                                            }
                                            jsonObjectBuilderH4.put(str6, jsonNull4);
                                        }
                                        th10 = Result.exceptionOrNull-impl(obj10);
                                        if (th10 != null) {
                                            s0.a aVar1113 = s0.a;
                                            aVar1113.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                            aVar1113.d(th10);
                                            b0.i.k(iVar6, str6, th10);
                                        }
                                        iVar6 = iVar7;
                                        Result.Companion companion1110 = Result.Companion;
                                        obj10 = Result.constructor-impl(ResultKt.createFailure(th));
                                        if (Result.isSuccess-impl(obj10)) {
                                            if (obj10 == null) {
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonNull4 = JsonNull.INSTANCE;
                                            } else if (obj10 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) obj10);
                                            } else if (obj10 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) obj10);
                                            } else if (obj10 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) obj10);
                                            } else {
                                                if (obj10 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj10);
                                                }
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonNull4 = (JsonElement) obj10;
                                            }
                                            jsonObjectBuilderH4.put(str6, jsonNull4);
                                        }
                                        th10 = Result.exceptionOrNull-impl(obj10);
                                        if (th10 != null) {
                                            s0.a aVar1114 = s0.a;
                                            aVar1114.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                            aVar1114.d(th10);
                                            b0.i.k(iVar6, str6, th10);
                                        }
                                        iVar6 = iVar7;
                                    }
                                    bundle5 = r3.u;
                                    List listEmptyList4 = CollectionsKt.emptyList();
                                    str7 = OrionCommonAnalyticsConstants.KEY_STATUS;
                                    dVarF5 = b0.i.f(iVar6, OrionCommonAnalyticsConstants.KEY_STATUS, listEmptyList4);
                                    if (dVarF5 == null) {
                                        iVar6.j().add(dVarF5);
                                        int iN1113 = n();
                                        int iL110 = (iN1113 * (l() + iN1113)) % m();
                                        iVar10 = iVar6;
                                        i7 = 1;
                                    } else {
                                        Result.Companion companion1111 = Result.Companion;
                                        i9 = bundle5.getInt(OrionCommonAnalyticsConstants.KEY_STATUS, -1);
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
                                        obj11 = Result.constructor-impl(str8);
                                        th9 = Result.exceptionOrNull-impl(obj11);
                                        if (th9 != null) {
                                            throw th9;
                                        }
                                        i8 = i7;
                                        iVar8 = iVar6;
                                        iVar9 = iVar8;
                                        obj12 = Result.constructor-impl(obj11);
                                        if (Result.isSuccess-impl(obj12)) {
                                            if (obj12 == null) {
                                                jsonObjectBuilderH5 = b0.i.h(iVar8);
                                                jsonNull5 = JsonNull.INSTANCE;
                                            } else if (obj12 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (String) obj12);
                                            } else if (obj12 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Number) obj12);
                                            } else if (obj12 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Boolean) obj12);
                                            } else {
                                                if (!(obj12 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj12);
                                                }
                                                jsonObjectBuilderH5 = b0.i.h(iVar8);
                                                jsonNull5 = (JsonElement) obj12;
                                            }
                                            jsonObjectBuilderH5.put(str7, jsonNull5);
                                        }
                                        th12 = Result.exceptionOrNull-impl(obj12);
                                        if (th12 != null) {
                                            s0.a aVar28 = s0.a;
                                            aVar28.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                            aVar28.d(th12);
                                            b0.i.k(iVar8, str7, th12);
                                        }
                                        iVar10 = iVar9;
                                    }
                                    bundle6 = r3.u;
                                    str9 = "technology";
                                    dVarF6 = b0.i.f(iVar10, "technology", CollectionsKt.emptyList());
                                    if (dVarF6 == null) {
                                        iVar10.j().add(dVarF6);
                                    } else {
                                        Result.Companion companion2110 = Result.Companion;
                                        obj13 = Result.constructor-impl(bundle6.getString("technology", null));
                                        th11 = Result.exceptionOrNull-impl(obj13);
                                        if (th11 != null) {
                                            throw th11;
                                        }
                                        i11 = i7;
                                        iVar11 = iVar10;
                                        obj14 = Result.constructor-impl(obj13);
                                        if (Result.isSuccess-impl(obj14)) {
                                            if (obj14 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = JsonNull.INSTANCE;
                                            } else if (obj14 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) obj14);
                                            } else if (obj14 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) obj14);
                                            } else if (obj14 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) obj14);
                                            } else {
                                                if (obj14 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj14);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = (JsonElement) obj14;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonNull6);
                                        }
                                        th14 = Result.exceptionOrNull-impl(obj14);
                                        if (th14 != null) {
                                            s0.a aVar29 = s0.a;
                                            aVar29.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar29.d(th14);
                                            b0.i.k(iVar10, str9, th14);
                                        }
                                        iVar10 = iVar11;
                                        Result.Companion companion2111 = Result.Companion;
                                        obj14 = Result.constructor-impl(ResultKt.createFailure(th));
                                        if (Result.isSuccess-impl(obj14)) {
                                            if (obj14 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = JsonNull.INSTANCE;
                                            } else if (obj14 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) obj14);
                                            } else if (obj14 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) obj14);
                                            } else if (obj14 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) obj14);
                                            } else {
                                                if (obj14 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj14);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = (JsonElement) obj14;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonNull6);
                                        }
                                        th14 = Result.exceptionOrNull-impl(obj14);
                                        if (th14 != null) {
                                            s0.a aVar210 = s0.a;
                                            aVar210.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar210.d(th14);
                                            b0.i.k(iVar10, str9, th14);
                                        }
                                        iVar10 = iVar11;
                                    }
                                    bundle7 = r3.u;
                                    str10 = "temperature";
                                    dVarF7 = b0.i.f(iVar10, "temperature", CollectionsKt.emptyList());
                                    if (dVarF7 == null) {
                                        iVar10.j().add(dVarF7);
                                    } else {
                                        Result.Companion companion2112 = Result.Companion;
                                        obj15 = Result.constructor-impl(Boxing.boxInt(bundle7.getInt("temperature", 0)));
                                        th13 = Result.exceptionOrNull-impl(obj15);
                                        if (th13 != null) {
                                            throw th13;
                                        }
                                        i12 = i7;
                                        iVar12 = iVar10;
                                        obj16 = Result.constructor-impl(obj15);
                                        if (Result.isSuccess-impl(obj16)) {
                                            if (obj16 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = JsonNull.INSTANCE;
                                            } else if (obj16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) obj16);
                                            } else if (obj16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) obj16);
                                            } else if (obj16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) obj16);
                                            } else {
                                                if (obj16 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = (JsonElement) obj16;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonNull7);
                                        }
                                        th16 = Result.exceptionOrNull-impl(obj16);
                                        if (th16 != null) {
                                            s0.a aVar1115 = s0.a;
                                            aVar1115.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar1115.d(th16);
                                            b0.i.k(iVar10, str10, th16);
                                        }
                                        iVar10 = iVar12;
                                        Result.Companion companion2113 = Result.Companion;
                                        obj16 = Result.constructor-impl(ResultKt.createFailure(th));
                                        if (Result.isSuccess-impl(obj16)) {
                                            if (obj16 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = JsonNull.INSTANCE;
                                            } else if (obj16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) obj16);
                                            } else if (obj16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) obj16);
                                            } else if (obj16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) obj16);
                                            } else {
                                                if (obj16 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = (JsonElement) obj16;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonNull7);
                                        }
                                        th16 = Result.exceptionOrNull-impl(obj16);
                                        if (th16 != null) {
                                            s0.a aVar1116 = s0.a;
                                            aVar1116.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar1116.d(th16);
                                            b0.i.k(iVar10, str10, th16);
                                        }
                                        iVar10 = iVar12;
                                    }
                                    bundle8 = r3.u;
                                    dVarF8 = b0.i.f(iVar10, "voltage", CollectionsKt.emptyList());
                                    if (dVarF8 == null) {
                                        iVar10.j().add(dVarF8);
                                    } else {
                                        Result.Companion companion2114 = Result.Companion;
                                        obj18 = Result.constructor-impl(Boxing.boxInt(bundle8.getInt("voltage", 0)));
                                        th15 = Result.exceptionOrNull-impl(obj18);
                                        if (th15 != null) {
                                            throw th15;
                                        }
                                        r1 = "voltage";
                                        i13 = i7;
                                        iVar13 = iVar10;
                                        obj17 = Result.constructor-impl(obj18);
                                        r2 = r1;
                                        if (Result.isSuccess-impl(obj17)) {
                                            if (obj17 == null) {
                                                jsonObjectBuilderH8 = b0.i.h(iVar13);
                                                jsonNull8 = JsonNull.INSTANCE;
                                            } else if (obj17 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) obj17);
                                            } else if (obj17 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) obj17);
                                            } else if (obj17 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) obj17);
                                            } else {
                                                if (!(obj17 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                                                }
                                                jsonObjectBuilderH8 = b0.i.h(iVar13);
                                                jsonNull8 = (JsonElement) obj17;
                                            }
                                            jsonObjectBuilderH8.put((String) r2, jsonNull8);
                                        }
                                        th17 = Result.exceptionOrNull-impl(obj17);
                                        if (th17 != null) {
                                            int iN1114 = ((n() + l()) * n()) % m();
                                            k();
                                            s0.a aVar1117 = s0.a;
                                            aVar1117.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                            aVar1117.d(th17);
                                            b0.i.k(iVar13, r2, th17);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                case 4:
                                    i5 = r3.r;
                                    Throwable th53 = (Throwable) r3.q;
                                    iVar5 = (b0.i) r3.p;
                                    str5 = (String) r3.o;
                                    iVar6 = (b0.i) r3.t;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        obj8 = Result.constructor-impl(obj);
                                        break;
                                    } catch (Throwable th54) {
                                        Result.Companion companion38 = Result.Companion;
                                        obj8 = Result.constructor-impl(ResultKt.createFailure(th54));
                                    }
                                    Throwable th55 = Result.exceptionOrNull-impl(obj8);
                                    if (th55 != null) {
                                        s0.a aVar30 = s0.a;
                                        aVar30.h("Fallback for attribute " + str5 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                        aVar30.d(th55);
                                        throw th53;
                                    }
                                    obj7 = Result.constructor-impl(obj8);
                                    if (Result.isSuccess-impl(obj7)) {
                                        if (obj7 == null) {
                                            jsonObjectBuilderH3 = b0.i.h(iVar5);
                                            jsonNull3 = JsonNull.INSTANCE;
                                        } else if (obj7 instanceof String) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (String) obj7);
                                        } else if (obj7 instanceof Number) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (Number) obj7);
                                        } else if (obj7 instanceof Boolean) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (Boolean) obj7);
                                        } else {
                                            if (!(obj7 instanceof JsonElement)) {
                                                throw new IllegalArgumentException("The following value is of an unsupported type: " + obj7);
                                            }
                                            jsonObjectBuilderH3 = b0.i.h(iVar5);
                                            jsonNull3 = (JsonElement) obj7;
                                        }
                                        jsonObjectBuilderH3.put(str5, jsonNull3);
                                    }
                                    th8 = Result.exceptionOrNull-impl(obj7);
                                    if (th8 != null) {
                                        s0.a aVar1118 = s0.a;
                                        aVar1118.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                                        aVar1118.d(th8);
                                        b0.i.k(iVar5, str5, th8);
                                    }
                                    bundle4 = r3.u;
                                    str6 = "scale";
                                    dVarF4 = b0.i.f(iVar6, "scale", CollectionsKt.emptyList());
                                    if (dVarF4 == null) {
                                        iVar6.j().add(dVarF4);
                                    } else {
                                        Result.Companion companion1112 = Result.Companion;
                                        obj9 = Result.constructor-impl(Boxing.boxInt(bundle4.getInt("scale", 0)));
                                        int iN1115 = n();
                                        int iL111 = (iN1115 * (l() + iN1115)) % m();
                                        th7 = Result.exceptionOrNull-impl(obj9);
                                        if (th7 != null) {
                                            throw th7;
                                        }
                                        int iN1116 = ((n() + l()) * n()) % m();
                                        k();
                                        iVar7 = iVar6;
                                        i6 = 1;
                                        obj10 = Result.constructor-impl(obj9);
                                        if (Result.isSuccess-impl(obj10)) {
                                            if (obj10 == null) {
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonNull4 = JsonNull.INSTANCE;
                                            } else if (obj10 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) obj10);
                                            } else if (obj10 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) obj10);
                                            } else if (obj10 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) obj10);
                                            } else {
                                                if (obj10 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj10);
                                                }
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonNull4 = (JsonElement) obj10;
                                            }
                                            jsonObjectBuilderH4.put(str6, jsonNull4);
                                        }
                                        th10 = Result.exceptionOrNull-impl(obj10);
                                        if (th10 != null) {
                                            s0.a aVar1119 = s0.a;
                                            aVar1119.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                            aVar1119.d(th10);
                                            b0.i.k(iVar6, str6, th10);
                                        }
                                        iVar6 = iVar7;
                                        Result.Companion companion1113 = Result.Companion;
                                        obj10 = Result.constructor-impl(ResultKt.createFailure(th));
                                        if (Result.isSuccess-impl(obj10)) {
                                            if (obj10 == null) {
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonNull4 = JsonNull.INSTANCE;
                                            } else if (obj10 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) obj10);
                                            } else if (obj10 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) obj10);
                                            } else if (obj10 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) obj10);
                                            } else {
                                                if (obj10 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj10);
                                                }
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonNull4 = (JsonElement) obj10;
                                            }
                                            jsonObjectBuilderH4.put(str6, jsonNull4);
                                        }
                                        th10 = Result.exceptionOrNull-impl(obj10);
                                        if (th10 != null) {
                                            s0.a aVar11110 = s0.a;
                                            aVar11110.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                            aVar11110.d(th10);
                                            b0.i.k(iVar6, str6, th10);
                                        }
                                        iVar6 = iVar7;
                                    }
                                    bundle5 = r3.u;
                                    List listEmptyList5 = CollectionsKt.emptyList();
                                    str7 = OrionCommonAnalyticsConstants.KEY_STATUS;
                                    dVarF5 = b0.i.f(iVar6, OrionCommonAnalyticsConstants.KEY_STATUS, listEmptyList5);
                                    if (dVarF5 == null) {
                                        iVar6.j().add(dVarF5);
                                        int iN1117 = n();
                                        int iL112 = (iN1117 * (l() + iN1117)) % m();
                                        iVar10 = iVar6;
                                        i7 = 1;
                                    } else {
                                        Result.Companion companion1114 = Result.Companion;
                                        i9 = bundle5.getInt(OrionCommonAnalyticsConstants.KEY_STATUS, -1);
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
                                        obj11 = Result.constructor-impl(str8);
                                        th9 = Result.exceptionOrNull-impl(obj11);
                                        if (th9 != null) {
                                            throw th9;
                                        }
                                        i8 = i7;
                                        iVar8 = iVar6;
                                        iVar9 = iVar8;
                                        obj12 = Result.constructor-impl(obj11);
                                        if (Result.isSuccess-impl(obj12)) {
                                            if (obj12 == null) {
                                                jsonObjectBuilderH5 = b0.i.h(iVar8);
                                                jsonNull5 = JsonNull.INSTANCE;
                                            } else if (obj12 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (String) obj12);
                                            } else if (obj12 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Number) obj12);
                                            } else if (obj12 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Boolean) obj12);
                                            } else {
                                                if (!(obj12 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj12);
                                                }
                                                jsonObjectBuilderH5 = b0.i.h(iVar8);
                                                jsonNull5 = (JsonElement) obj12;
                                            }
                                            jsonObjectBuilderH5.put(str7, jsonNull5);
                                        }
                                        th12 = Result.exceptionOrNull-impl(obj12);
                                        if (th12 != null) {
                                            s0.a aVar211 = s0.a;
                                            aVar211.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                            aVar211.d(th12);
                                            b0.i.k(iVar8, str7, th12);
                                        }
                                        iVar10 = iVar9;
                                    }
                                    bundle6 = r3.u;
                                    str9 = "technology";
                                    dVarF6 = b0.i.f(iVar10, "technology", CollectionsKt.emptyList());
                                    if (dVarF6 == null) {
                                        iVar10.j().add(dVarF6);
                                    } else {
                                        Result.Companion companion2115 = Result.Companion;
                                        obj13 = Result.constructor-impl(bundle6.getString("technology", null));
                                        th11 = Result.exceptionOrNull-impl(obj13);
                                        if (th11 != null) {
                                            throw th11;
                                        }
                                        i11 = i7;
                                        iVar11 = iVar10;
                                        obj14 = Result.constructor-impl(obj13);
                                        if (Result.isSuccess-impl(obj14)) {
                                            if (obj14 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = JsonNull.INSTANCE;
                                            } else if (obj14 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) obj14);
                                            } else if (obj14 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) obj14);
                                            } else if (obj14 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) obj14);
                                            } else {
                                                if (obj14 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj14);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = (JsonElement) obj14;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonNull6);
                                        }
                                        th14 = Result.exceptionOrNull-impl(obj14);
                                        if (th14 != null) {
                                            s0.a aVar212 = s0.a;
                                            aVar212.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar212.d(th14);
                                            b0.i.k(iVar10, str9, th14);
                                        }
                                        iVar10 = iVar11;
                                        Result.Companion companion2116 = Result.Companion;
                                        obj14 = Result.constructor-impl(ResultKt.createFailure(th));
                                        if (Result.isSuccess-impl(obj14)) {
                                            if (obj14 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = JsonNull.INSTANCE;
                                            } else if (obj14 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) obj14);
                                            } else if (obj14 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) obj14);
                                            } else if (obj14 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) obj14);
                                            } else {
                                                if (obj14 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj14);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = (JsonElement) obj14;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonNull6);
                                        }
                                        th14 = Result.exceptionOrNull-impl(obj14);
                                        if (th14 != null) {
                                            s0.a aVar213 = s0.a;
                                            aVar213.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar213.d(th14);
                                            b0.i.k(iVar10, str9, th14);
                                        }
                                        iVar10 = iVar11;
                                    }
                                    bundle7 = r3.u;
                                    str10 = "temperature";
                                    dVarF7 = b0.i.f(iVar10, "temperature", CollectionsKt.emptyList());
                                    if (dVarF7 == null) {
                                        iVar10.j().add(dVarF7);
                                    } else {
                                        Result.Companion companion2117 = Result.Companion;
                                        obj15 = Result.constructor-impl(Boxing.boxInt(bundle7.getInt("temperature", 0)));
                                        th13 = Result.exceptionOrNull-impl(obj15);
                                        if (th13 != null) {
                                            throw th13;
                                        }
                                        i12 = i7;
                                        iVar12 = iVar10;
                                        obj16 = Result.constructor-impl(obj15);
                                        if (Result.isSuccess-impl(obj16)) {
                                            if (obj16 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = JsonNull.INSTANCE;
                                            } else if (obj16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) obj16);
                                            } else if (obj16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) obj16);
                                            } else if (obj16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) obj16);
                                            } else {
                                                if (obj16 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = (JsonElement) obj16;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonNull7);
                                        }
                                        th16 = Result.exceptionOrNull-impl(obj16);
                                        if (th16 != null) {
                                            s0.a aVar11111 = s0.a;
                                            aVar11111.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar11111.d(th16);
                                            b0.i.k(iVar10, str10, th16);
                                        }
                                        iVar10 = iVar12;
                                        Result.Companion companion2118 = Result.Companion;
                                        obj16 = Result.constructor-impl(ResultKt.createFailure(th));
                                        if (Result.isSuccess-impl(obj16)) {
                                            if (obj16 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = JsonNull.INSTANCE;
                                            } else if (obj16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) obj16);
                                            } else if (obj16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) obj16);
                                            } else if (obj16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) obj16);
                                            } else {
                                                if (obj16 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = (JsonElement) obj16;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonNull7);
                                        }
                                        th16 = Result.exceptionOrNull-impl(obj16);
                                        if (th16 != null) {
                                            s0.a aVar11112 = s0.a;
                                            aVar11112.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar11112.d(th16);
                                            b0.i.k(iVar10, str10, th16);
                                        }
                                        iVar10 = iVar12;
                                    }
                                    bundle8 = r3.u;
                                    dVarF8 = b0.i.f(iVar10, "voltage", CollectionsKt.emptyList());
                                    if (dVarF8 == null) {
                                        iVar10.j().add(dVarF8);
                                    } else {
                                        Result.Companion companion2119 = Result.Companion;
                                        obj18 = Result.constructor-impl(Boxing.boxInt(bundle8.getInt("voltage", 0)));
                                        th15 = Result.exceptionOrNull-impl(obj18);
                                        if (th15 != null) {
                                            throw th15;
                                        }
                                        r1 = "voltage";
                                        i13 = i7;
                                        iVar13 = iVar10;
                                        obj17 = Result.constructor-impl(obj18);
                                        r2 = r1;
                                        if (Result.isSuccess-impl(obj17)) {
                                            if (obj17 == null) {
                                                jsonObjectBuilderH8 = b0.i.h(iVar13);
                                                jsonNull8 = JsonNull.INSTANCE;
                                            } else if (obj17 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) obj17);
                                            } else if (obj17 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) obj17);
                                            } else if (obj17 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) obj17);
                                            } else {
                                                if (!(obj17 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                                                }
                                                jsonObjectBuilderH8 = b0.i.h(iVar13);
                                                jsonNull8 = (JsonElement) obj17;
                                            }
                                            jsonObjectBuilderH8.put((String) r2, jsonNull8);
                                        }
                                        th17 = Result.exceptionOrNull-impl(obj17);
                                        if (th17 != null) {
                                            int iN1118 = ((n() + l()) * n()) % m();
                                            k();
                                            s0.a aVar11113 = s0.a;
                                            aVar11113.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                            aVar11113.d(th17);
                                            b0.i.k(iVar13, r2, th17);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                case DinePlanGuestStatus.MULTIPLE_RESERVATIONS /* 5 */:
                                    i6 = r3.r;
                                    Throwable th56 = (Throwable) r3.q;
                                    iVar6 = (b0.i) r3.p;
                                    str6 = (String) r3.o;
                                    b0.i iVar14 = (b0.i) r3.t;
                                    try {
                                        try {
                                            ResultKt.throwOnFailure(obj);
                                            obj9 = Result.constructor-impl(obj);
                                            int iN24 = ((n() + l()) * n()) % m();
                                            k();
                                        } catch (Throwable th57) {
                                            Result.Companion companion39 = Result.Companion;
                                            obj9 = Result.constructor-impl(ResultKt.createFailure(th57));
                                        }
                                        Throwable th58 = Result.exceptionOrNull-impl(obj9);
                                        if (th58 != null) {
                                            s0.a aVar31 = s0.a;
                                            aVar31.h("Fallback for attribute " + str6 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                            aVar31.d(th58);
                                            throw th56;
                                        }
                                        iVar7 = iVar14;
                                        obj10 = Result.constructor-impl(obj9);
                                        if (Result.isSuccess-impl(obj10)) {
                                            if (obj10 == null) {
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonNull4 = JsonNull.INSTANCE;
                                            } else if (obj10 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) obj10);
                                            } else if (obj10 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) obj10);
                                            } else if (obj10 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) obj10);
                                            } else {
                                                if (obj10 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj10);
                                                }
                                                jsonObjectBuilderH4 = b0.i.h(iVar6);
                                                jsonNull4 = (JsonElement) obj10;
                                            }
                                            jsonObjectBuilderH4.put(str6, jsonNull4);
                                        }
                                        th10 = Result.exceptionOrNull-impl(obj10);
                                        if (th10 != null) {
                                            s0.a aVar11114 = s0.a;
                                            aVar11114.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                            aVar11114.d(th10);
                                            b0.i.k(iVar6, str6, th10);
                                        }
                                        iVar6 = iVar7;
                                        bundle5 = r3.u;
                                        List listEmptyList6 = CollectionsKt.emptyList();
                                        str7 = OrionCommonAnalyticsConstants.KEY_STATUS;
                                        dVarF5 = b0.i.f(iVar6, OrionCommonAnalyticsConstants.KEY_STATUS, listEmptyList6);
                                        if (dVarF5 == null) {
                                            iVar6.j().add(dVarF5);
                                            int iN1119 = n();
                                            int iL113 = (iN1119 * (l() + iN1119)) % m();
                                            iVar10 = iVar6;
                                            i7 = 1;
                                        } else {
                                            Result.Companion companion1115 = Result.Companion;
                                            i9 = bundle5.getInt(OrionCommonAnalyticsConstants.KEY_STATUS, -1);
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
                                            obj11 = Result.constructor-impl(str8);
                                            th9 = Result.exceptionOrNull-impl(obj11);
                                            if (th9 != null) {
                                                throw th9;
                                            }
                                            i8 = i7;
                                            iVar8 = iVar6;
                                            iVar9 = iVar8;
                                            obj12 = Result.constructor-impl(obj11);
                                            if (Result.isSuccess-impl(obj12)) {
                                                if (obj12 == null) {
                                                    jsonObjectBuilderH5 = b0.i.h(iVar8);
                                                    jsonNull5 = JsonNull.INSTANCE;
                                                } else if (obj12 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (String) obj12);
                                                } else if (obj12 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Number) obj12);
                                                } else if (obj12 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Boolean) obj12);
                                                } else {
                                                    if (!(obj12 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj12);
                                                    }
                                                    jsonObjectBuilderH5 = b0.i.h(iVar8);
                                                    jsonNull5 = (JsonElement) obj12;
                                                }
                                                jsonObjectBuilderH5.put(str7, jsonNull5);
                                            }
                                            th12 = Result.exceptionOrNull-impl(obj12);
                                            if (th12 != null) {
                                                s0.a aVar214 = s0.a;
                                                aVar214.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                                aVar214.d(th12);
                                                b0.i.k(iVar8, str7, th12);
                                            }
                                            iVar10 = iVar9;
                                        }
                                        bundle6 = r3.u;
                                        str9 = "technology";
                                        dVarF6 = b0.i.f(iVar10, "technology", CollectionsKt.emptyList());
                                        if (dVarF6 == null) {
                                            iVar10.j().add(dVarF6);
                                        } else {
                                            Result.Companion companion21110 = Result.Companion;
                                            obj13 = Result.constructor-impl(bundle6.getString("technology", null));
                                            th11 = Result.exceptionOrNull-impl(obj13);
                                            if (th11 != null) {
                                                throw th11;
                                            }
                                            i11 = i7;
                                            iVar11 = iVar10;
                                            obj14 = Result.constructor-impl(obj13);
                                            if (Result.isSuccess-impl(obj14)) {
                                                if (obj14 == null) {
                                                    jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                    jsonNull6 = JsonNull.INSTANCE;
                                                } else if (obj14 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) obj14);
                                                } else if (obj14 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) obj14);
                                                } else if (obj14 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) obj14);
                                                } else {
                                                    if (obj14 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj14);
                                                    }
                                                    jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                    jsonNull6 = (JsonElement) obj14;
                                                }
                                                jsonObjectBuilderH6.put(str9, jsonNull6);
                                            }
                                            th14 = Result.exceptionOrNull-impl(obj14);
                                            if (th14 != null) {
                                                s0.a aVar215 = s0.a;
                                                aVar215.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                                aVar215.d(th14);
                                                b0.i.k(iVar10, str9, th14);
                                            }
                                            iVar10 = iVar11;
                                            Result.Companion companion21111 = Result.Companion;
                                            obj14 = Result.constructor-impl(ResultKt.createFailure(th));
                                            if (Result.isSuccess-impl(obj14)) {
                                                if (obj14 == null) {
                                                    jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                    jsonNull6 = JsonNull.INSTANCE;
                                                } else if (obj14 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) obj14);
                                                } else if (obj14 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) obj14);
                                                } else if (obj14 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) obj14);
                                                } else {
                                                    if (obj14 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj14);
                                                    }
                                                    jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                    jsonNull6 = (JsonElement) obj14;
                                                }
                                                jsonObjectBuilderH6.put(str9, jsonNull6);
                                            }
                                            th14 = Result.exceptionOrNull-impl(obj14);
                                            if (th14 != null) {
                                                s0.a aVar216 = s0.a;
                                                aVar216.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                                aVar216.d(th14);
                                                b0.i.k(iVar10, str9, th14);
                                            }
                                            iVar10 = iVar11;
                                        }
                                        bundle7 = r3.u;
                                        str10 = "temperature";
                                        dVarF7 = b0.i.f(iVar10, "temperature", CollectionsKt.emptyList());
                                        if (dVarF7 == null) {
                                            iVar10.j().add(dVarF7);
                                        } else {
                                            Result.Companion companion21112 = Result.Companion;
                                            obj15 = Result.constructor-impl(Boxing.boxInt(bundle7.getInt("temperature", 0)));
                                            th13 = Result.exceptionOrNull-impl(obj15);
                                            if (th13 != null) {
                                                throw th13;
                                            }
                                            i12 = i7;
                                            iVar12 = iVar10;
                                            obj16 = Result.constructor-impl(obj15);
                                            if (Result.isSuccess-impl(obj16)) {
                                                if (obj16 == null) {
                                                    jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                    jsonNull7 = JsonNull.INSTANCE;
                                                } else if (obj16 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) obj16);
                                                } else if (obj16 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) obj16);
                                                } else if (obj16 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) obj16);
                                                } else {
                                                    if (obj16 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                    }
                                                    jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                    jsonNull7 = (JsonElement) obj16;
                                                }
                                                jsonObjectBuilderH7.put(str10, jsonNull7);
                                            }
                                            th16 = Result.exceptionOrNull-impl(obj16);
                                            if (th16 != null) {
                                                s0.a aVar11115 = s0.a;
                                                aVar11115.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                                aVar11115.d(th16);
                                                b0.i.k(iVar10, str10, th16);
                                            }
                                            iVar10 = iVar12;
                                            Result.Companion companion21113 = Result.Companion;
                                            obj16 = Result.constructor-impl(ResultKt.createFailure(th));
                                            if (Result.isSuccess-impl(obj16)) {
                                                if (obj16 == null) {
                                                    jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                    jsonNull7 = JsonNull.INSTANCE;
                                                } else if (obj16 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) obj16);
                                                } else if (obj16 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) obj16);
                                                } else if (obj16 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) obj16);
                                                } else {
                                                    if (obj16 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                    }
                                                    jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                    jsonNull7 = (JsonElement) obj16;
                                                }
                                                jsonObjectBuilderH7.put(str10, jsonNull7);
                                            }
                                            th16 = Result.exceptionOrNull-impl(obj16);
                                            if (th16 != null) {
                                                s0.a aVar11116 = s0.a;
                                                aVar11116.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                                aVar11116.d(th16);
                                                b0.i.k(iVar10, str10, th16);
                                            }
                                            iVar10 = iVar12;
                                        }
                                        bundle8 = r3.u;
                                        dVarF8 = b0.i.f(iVar10, "voltage", CollectionsKt.emptyList());
                                        if (dVarF8 == null) {
                                            iVar10.j().add(dVarF8);
                                        } else {
                                            Result.Companion companion21114 = Result.Companion;
                                            obj18 = Result.constructor-impl(Boxing.boxInt(bundle8.getInt("voltage", 0)));
                                            th15 = Result.exceptionOrNull-impl(obj18);
                                            if (th15 != null) {
                                                throw th15;
                                            }
                                            r1 = "voltage";
                                            i13 = i7;
                                            iVar13 = iVar10;
                                            obj17 = Result.constructor-impl(obj18);
                                            r2 = r1;
                                            if (Result.isSuccess-impl(obj17)) {
                                                if (obj17 == null) {
                                                    jsonObjectBuilderH8 = b0.i.h(iVar13);
                                                    jsonNull8 = JsonNull.INSTANCE;
                                                } else if (obj17 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) obj17);
                                                } else if (obj17 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) obj17);
                                                } else if (obj17 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) obj17);
                                                } else {
                                                    if (!(obj17 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                                                    }
                                                    jsonObjectBuilderH8 = b0.i.h(iVar13);
                                                    jsonNull8 = (JsonElement) obj17;
                                                }
                                                jsonObjectBuilderH8.put((String) r2, jsonNull8);
                                            }
                                            th17 = Result.exceptionOrNull-impl(obj17);
                                            if (th17 != null) {
                                                int iN11110 = ((n() + l()) * n()) % m();
                                                k();
                                                s0.a aVar11117 = s0.a;
                                                aVar11117.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                                aVar11117.d(th17);
                                                b0.i.k(iVar13, r2, th17);
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    } catch (Throwable th59) {
                                        th = th59;
                                        iVar7 = iVar14;
                                    }
                                    Result.Companion companion1116 = Result.Companion;
                                    obj10 = Result.constructor-impl(ResultKt.createFailure(th));
                                    if (Result.isSuccess-impl(obj10)) {
                                        if (obj10 == null) {
                                            jsonObjectBuilderH4 = b0.i.h(iVar6);
                                            jsonNull4 = JsonNull.INSTANCE;
                                        } else if (obj10 instanceof String) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) obj10);
                                        } else if (obj10 instanceof Number) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) obj10);
                                        } else if (obj10 instanceof Boolean) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) obj10);
                                        } else {
                                            if (obj10 instanceof JsonElement) {
                                                throw new IllegalArgumentException("The following value is of an unsupported type: " + obj10);
                                            }
                                            jsonObjectBuilderH4 = b0.i.h(iVar6);
                                            jsonNull4 = (JsonElement) obj10;
                                        }
                                        jsonObjectBuilderH4.put(str6, jsonNull4);
                                    }
                                    th10 = Result.exceptionOrNull-impl(obj10);
                                    if (th10 != null) {
                                        s0.a aVar11118 = s0.a;
                                        aVar11118.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                        aVar11118.d(th10);
                                        b0.i.k(iVar6, str6, th10);
                                    }
                                    iVar6 = iVar7;
                                    bundle5 = r3.u;
                                    List listEmptyList7 = CollectionsKt.emptyList();
                                    str7 = OrionCommonAnalyticsConstants.KEY_STATUS;
                                    dVarF5 = b0.i.f(iVar6, OrionCommonAnalyticsConstants.KEY_STATUS, listEmptyList7);
                                    if (dVarF5 == null) {
                                        iVar6.j().add(dVarF5);
                                        int iN11111 = n();
                                        int iL114 = (iN11111 * (l() + iN11111)) % m();
                                        iVar10 = iVar6;
                                        i7 = 1;
                                    } else {
                                        Result.Companion companion1117 = Result.Companion;
                                        i9 = bundle5.getInt(OrionCommonAnalyticsConstants.KEY_STATUS, -1);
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
                                        obj11 = Result.constructor-impl(str8);
                                        th9 = Result.exceptionOrNull-impl(obj11);
                                        if (th9 != null) {
                                            throw th9;
                                        }
                                        i8 = i7;
                                        iVar8 = iVar6;
                                        iVar9 = iVar8;
                                        obj12 = Result.constructor-impl(obj11);
                                        if (Result.isSuccess-impl(obj12)) {
                                            if (obj12 == null) {
                                                jsonObjectBuilderH5 = b0.i.h(iVar8);
                                                jsonNull5 = JsonNull.INSTANCE;
                                            } else if (obj12 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (String) obj12);
                                            } else if (obj12 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Number) obj12);
                                            } else if (obj12 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Boolean) obj12);
                                            } else {
                                                if (!(obj12 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj12);
                                                }
                                                jsonObjectBuilderH5 = b0.i.h(iVar8);
                                                jsonNull5 = (JsonElement) obj12;
                                            }
                                            jsonObjectBuilderH5.put(str7, jsonNull5);
                                        }
                                        th12 = Result.exceptionOrNull-impl(obj12);
                                        if (th12 != null) {
                                            s0.a aVar217 = s0.a;
                                            aVar217.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                            aVar217.d(th12);
                                            b0.i.k(iVar8, str7, th12);
                                        }
                                        iVar10 = iVar9;
                                    }
                                    bundle6 = r3.u;
                                    str9 = "technology";
                                    dVarF6 = b0.i.f(iVar10, "technology", CollectionsKt.emptyList());
                                    if (dVarF6 == null) {
                                        iVar10.j().add(dVarF6);
                                    } else {
                                        Result.Companion companion21115 = Result.Companion;
                                        obj13 = Result.constructor-impl(bundle6.getString("technology", null));
                                        th11 = Result.exceptionOrNull-impl(obj13);
                                        if (th11 != null) {
                                            throw th11;
                                        }
                                        i11 = i7;
                                        iVar11 = iVar10;
                                        obj14 = Result.constructor-impl(obj13);
                                        if (Result.isSuccess-impl(obj14)) {
                                            if (obj14 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = JsonNull.INSTANCE;
                                            } else if (obj14 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) obj14);
                                            } else if (obj14 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) obj14);
                                            } else if (obj14 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) obj14);
                                            } else {
                                                if (obj14 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj14);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = (JsonElement) obj14;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonNull6);
                                        }
                                        th14 = Result.exceptionOrNull-impl(obj14);
                                        if (th14 != null) {
                                            s0.a aVar218 = s0.a;
                                            aVar218.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar218.d(th14);
                                            b0.i.k(iVar10, str9, th14);
                                        }
                                        iVar10 = iVar11;
                                        Result.Companion companion21116 = Result.Companion;
                                        obj14 = Result.constructor-impl(ResultKt.createFailure(th));
                                        if (Result.isSuccess-impl(obj14)) {
                                            if (obj14 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = JsonNull.INSTANCE;
                                            } else if (obj14 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) obj14);
                                            } else if (obj14 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) obj14);
                                            } else if (obj14 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) obj14);
                                            } else {
                                                if (obj14 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj14);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = (JsonElement) obj14;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonNull6);
                                        }
                                        th14 = Result.exceptionOrNull-impl(obj14);
                                        if (th14 != null) {
                                            s0.a aVar219 = s0.a;
                                            aVar219.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar219.d(th14);
                                            b0.i.k(iVar10, str9, th14);
                                        }
                                        iVar10 = iVar11;
                                    }
                                    bundle7 = r3.u;
                                    str10 = "temperature";
                                    dVarF7 = b0.i.f(iVar10, "temperature", CollectionsKt.emptyList());
                                    if (dVarF7 == null) {
                                        iVar10.j().add(dVarF7);
                                    } else {
                                        Result.Companion companion21117 = Result.Companion;
                                        obj15 = Result.constructor-impl(Boxing.boxInt(bundle7.getInt("temperature", 0)));
                                        th13 = Result.exceptionOrNull-impl(obj15);
                                        if (th13 != null) {
                                            throw th13;
                                        }
                                        i12 = i7;
                                        iVar12 = iVar10;
                                        obj16 = Result.constructor-impl(obj15);
                                        if (Result.isSuccess-impl(obj16)) {
                                            if (obj16 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = JsonNull.INSTANCE;
                                            } else if (obj16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) obj16);
                                            } else if (obj16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) obj16);
                                            } else if (obj16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) obj16);
                                            } else {
                                                if (obj16 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = (JsonElement) obj16;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonNull7);
                                        }
                                        th16 = Result.exceptionOrNull-impl(obj16);
                                        if (th16 != null) {
                                            s0.a aVar11119 = s0.a;
                                            aVar11119.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar11119.d(th16);
                                            b0.i.k(iVar10, str10, th16);
                                        }
                                        iVar10 = iVar12;
                                        Result.Companion companion21118 = Result.Companion;
                                        obj16 = Result.constructor-impl(ResultKt.createFailure(th));
                                        if (Result.isSuccess-impl(obj16)) {
                                            if (obj16 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = JsonNull.INSTANCE;
                                            } else if (obj16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) obj16);
                                            } else if (obj16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) obj16);
                                            } else if (obj16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) obj16);
                                            } else {
                                                if (obj16 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = (JsonElement) obj16;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonNull7);
                                        }
                                        th16 = Result.exceptionOrNull-impl(obj16);
                                        if (th16 != null) {
                                            s0.a aVar111110 = s0.a;
                                            aVar111110.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar111110.d(th16);
                                            b0.i.k(iVar10, str10, th16);
                                        }
                                        iVar10 = iVar12;
                                    }
                                    bundle8 = r3.u;
                                    dVarF8 = b0.i.f(iVar10, "voltage", CollectionsKt.emptyList());
                                    if (dVarF8 == null) {
                                        iVar10.j().add(dVarF8);
                                    } else {
                                        Result.Companion companion21119 = Result.Companion;
                                        obj18 = Result.constructor-impl(Boxing.boxInt(bundle8.getInt("voltage", 0)));
                                        th15 = Result.exceptionOrNull-impl(obj18);
                                        if (th15 != null) {
                                            throw th15;
                                        }
                                        r1 = "voltage";
                                        i13 = i7;
                                        iVar13 = iVar10;
                                        obj17 = Result.constructor-impl(obj18);
                                        r2 = r1;
                                        if (Result.isSuccess-impl(obj17)) {
                                            if (obj17 == null) {
                                                jsonObjectBuilderH8 = b0.i.h(iVar13);
                                                jsonNull8 = JsonNull.INSTANCE;
                                            } else if (obj17 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) obj17);
                                            } else if (obj17 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) obj17);
                                            } else if (obj17 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) obj17);
                                            } else {
                                                if (!(obj17 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                                                }
                                                jsonObjectBuilderH8 = b0.i.h(iVar13);
                                                jsonNull8 = (JsonElement) obj17;
                                            }
                                            jsonObjectBuilderH8.put((String) r2, jsonNull8);
                                        }
                                        th17 = Result.exceptionOrNull-impl(obj17);
                                        if (th17 != null) {
                                            int iN11112 = ((n() + l()) * n()) % m();
                                            k();
                                            s0.a aVar111111 = s0.a;
                                            aVar111111.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                            aVar111111.d(th17);
                                            b0.i.k(iVar13, r2, th17);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                case OppOrderState.CANCELLED /* 6 */:
                                    i8 = r3.r;
                                    Throwable th60 = (Throwable) r3.q;
                                    iVar8 = (b0.i) r3.p;
                                    str7 = (String) r3.o;
                                    iVar9 = (b0.i) r3.t;
                                    try {
                                        try {
                                            ResultKt.throwOnFailure(obj);
                                            obj11 = Result.constructor-impl(obj);
                                        } catch (Throwable th61) {
                                            th = th61;
                                            i7 = 1;
                                        }
                                        break;
                                    } catch (Throwable th62) {
                                        Result.Companion companion40 = Result.Companion;
                                        obj11 = Result.constructor-impl(ResultKt.createFailure(th62));
                                    }
                                    Throwable th63 = Result.exceptionOrNull-impl(obj11);
                                    if (th63 != null) {
                                        s0.a aVar32 = s0.a;
                                        aVar32.h("Fallback for attribute " + str7 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                        aVar32.d(th63);
                                        throw th60;
                                    }
                                    i7 = 1;
                                    obj12 = Result.constructor-impl(obj11);
                                    if (Result.isSuccess-impl(obj12)) {
                                        if (obj12 == null) {
                                            jsonObjectBuilderH5 = b0.i.h(iVar8);
                                            jsonNull5 = JsonNull.INSTANCE;
                                        } else if (obj12 instanceof String) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (String) obj12);
                                        } else if (obj12 instanceof Number) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Number) obj12);
                                        } else if (obj12 instanceof Boolean) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Boolean) obj12);
                                        } else {
                                            if (!(obj12 instanceof JsonElement)) {
                                                throw new IllegalArgumentException("The following value is of an unsupported type: " + obj12);
                                            }
                                            jsonObjectBuilderH5 = b0.i.h(iVar8);
                                            jsonNull5 = (JsonElement) obj12;
                                        }
                                        jsonObjectBuilderH5.put(str7, jsonNull5);
                                    }
                                    th12 = Result.exceptionOrNull-impl(obj12);
                                    if (th12 != null) {
                                        s0.a aVar2110 = s0.a;
                                        aVar2110.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                        aVar2110.d(th12);
                                        b0.i.k(iVar8, str7, th12);
                                    }
                                    iVar10 = iVar9;
                                    bundle6 = r3.u;
                                    str9 = "technology";
                                    dVarF6 = b0.i.f(iVar10, "technology", CollectionsKt.emptyList());
                                    if (dVarF6 == null) {
                                        iVar10.j().add(dVarF6);
                                    } else {
                                        Result.Companion companion211110 = Result.Companion;
                                        obj13 = Result.constructor-impl(bundle6.getString("technology", null));
                                        th11 = Result.exceptionOrNull-impl(obj13);
                                        if (th11 != null) {
                                            throw th11;
                                        }
                                        i11 = i7;
                                        iVar11 = iVar10;
                                        obj14 = Result.constructor-impl(obj13);
                                        if (Result.isSuccess-impl(obj14)) {
                                            if (obj14 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = JsonNull.INSTANCE;
                                            } else if (obj14 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) obj14);
                                            } else if (obj14 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) obj14);
                                            } else if (obj14 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) obj14);
                                            } else {
                                                if (obj14 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj14);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = (JsonElement) obj14;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonNull6);
                                        }
                                        th14 = Result.exceptionOrNull-impl(obj14);
                                        if (th14 != null) {
                                            s0.a aVar2111 = s0.a;
                                            aVar2111.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar2111.d(th14);
                                            b0.i.k(iVar10, str9, th14);
                                        }
                                        iVar10 = iVar11;
                                        Result.Companion companion211111 = Result.Companion;
                                        obj14 = Result.constructor-impl(ResultKt.createFailure(th));
                                        if (Result.isSuccess-impl(obj14)) {
                                            if (obj14 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = JsonNull.INSTANCE;
                                            } else if (obj14 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) obj14);
                                            } else if (obj14 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) obj14);
                                            } else if (obj14 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) obj14);
                                            } else {
                                                if (obj14 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj14);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = (JsonElement) obj14;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonNull6);
                                        }
                                        th14 = Result.exceptionOrNull-impl(obj14);
                                        if (th14 != null) {
                                            s0.a aVar2112 = s0.a;
                                            aVar2112.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar2112.d(th14);
                                            b0.i.k(iVar10, str9, th14);
                                        }
                                        iVar10 = iVar11;
                                    }
                                    bundle7 = r3.u;
                                    str10 = "temperature";
                                    dVarF7 = b0.i.f(iVar10, "temperature", CollectionsKt.emptyList());
                                    if (dVarF7 == null) {
                                        iVar10.j().add(dVarF7);
                                    } else {
                                        Result.Companion companion211112 = Result.Companion;
                                        obj15 = Result.constructor-impl(Boxing.boxInt(bundle7.getInt("temperature", 0)));
                                        th13 = Result.exceptionOrNull-impl(obj15);
                                        if (th13 != null) {
                                            throw th13;
                                        }
                                        i12 = i7;
                                        iVar12 = iVar10;
                                        obj16 = Result.constructor-impl(obj15);
                                        if (Result.isSuccess-impl(obj16)) {
                                            if (obj16 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = JsonNull.INSTANCE;
                                            } else if (obj16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) obj16);
                                            } else if (obj16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) obj16);
                                            } else if (obj16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) obj16);
                                            } else {
                                                if (obj16 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = (JsonElement) obj16;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonNull7);
                                        }
                                        th16 = Result.exceptionOrNull-impl(obj16);
                                        if (th16 != null) {
                                            s0.a aVar111112 = s0.a;
                                            aVar111112.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar111112.d(th16);
                                            b0.i.k(iVar10, str10, th16);
                                        }
                                        iVar10 = iVar12;
                                        Result.Companion companion211113 = Result.Companion;
                                        obj16 = Result.constructor-impl(ResultKt.createFailure(th));
                                        if (Result.isSuccess-impl(obj16)) {
                                            if (obj16 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = JsonNull.INSTANCE;
                                            } else if (obj16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) obj16);
                                            } else if (obj16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) obj16);
                                            } else if (obj16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) obj16);
                                            } else {
                                                if (obj16 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = (JsonElement) obj16;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonNull7);
                                        }
                                        th16 = Result.exceptionOrNull-impl(obj16);
                                        if (th16 != null) {
                                            s0.a aVar111113 = s0.a;
                                            aVar111113.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar111113.d(th16);
                                            b0.i.k(iVar10, str10, th16);
                                        }
                                        iVar10 = iVar12;
                                    }
                                    bundle8 = r3.u;
                                    dVarF8 = b0.i.f(iVar10, "voltage", CollectionsKt.emptyList());
                                    if (dVarF8 == null) {
                                        iVar10.j().add(dVarF8);
                                    } else {
                                        Result.Companion companion211114 = Result.Companion;
                                        obj18 = Result.constructor-impl(Boxing.boxInt(bundle8.getInt("voltage", 0)));
                                        th15 = Result.exceptionOrNull-impl(obj18);
                                        if (th15 != null) {
                                            throw th15;
                                        }
                                        r1 = "voltage";
                                        i13 = i7;
                                        iVar13 = iVar10;
                                        obj17 = Result.constructor-impl(obj18);
                                        r2 = r1;
                                        if (Result.isSuccess-impl(obj17)) {
                                            if (obj17 == null) {
                                                jsonObjectBuilderH8 = b0.i.h(iVar13);
                                                jsonNull8 = JsonNull.INSTANCE;
                                            } else if (obj17 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) obj17);
                                            } else if (obj17 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) obj17);
                                            } else if (obj17 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) obj17);
                                            } else {
                                                if (!(obj17 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                                                }
                                                jsonObjectBuilderH8 = b0.i.h(iVar13);
                                                jsonNull8 = (JsonElement) obj17;
                                            }
                                            jsonObjectBuilderH8.put((String) r2, jsonNull8);
                                        }
                                        th17 = Result.exceptionOrNull-impl(obj17);
                                        if (th17 != null) {
                                            int iN11113 = ((n() + l()) * n()) % m();
                                            k();
                                            s0.a aVar111114 = s0.a;
                                            aVar111114.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                            aVar111114.d(th17);
                                            b0.i.k(iVar13, r2, th17);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                    Result.Companion companion120 = Result.Companion;
                                    obj12 = Result.constructor-impl(ResultKt.createFailure(th));
                                    if (Result.isSuccess-impl(obj12)) {
                                        if (obj12 == null) {
                                            jsonObjectBuilderH5 = b0.i.h(iVar8);
                                            jsonNull5 = JsonNull.INSTANCE;
                                        } else if (obj12 instanceof String) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (String) obj12);
                                        } else if (obj12 instanceof Number) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Number) obj12);
                                        } else if (obj12 instanceof Boolean) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Boolean) obj12);
                                        } else {
                                            if (!(obj12 instanceof JsonElement)) {
                                                throw new IllegalArgumentException("The following value is of an unsupported type: " + obj12);
                                            }
                                            jsonObjectBuilderH5 = b0.i.h(iVar8);
                                            jsonNull5 = (JsonElement) obj12;
                                        }
                                        jsonObjectBuilderH5.put(str7, jsonNull5);
                                    }
                                    th12 = Result.exceptionOrNull-impl(obj12);
                                    if (th12 != null) {
                                        s0.a aVar2113 = s0.a;
                                        aVar2113.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                        aVar2113.d(th12);
                                        b0.i.k(iVar8, str7, th12);
                                    }
                                    iVar10 = iVar9;
                                    bundle6 = r3.u;
                                    str9 = "technology";
                                    dVarF6 = b0.i.f(iVar10, "technology", CollectionsKt.emptyList());
                                    if (dVarF6 == null) {
                                        iVar10.j().add(dVarF6);
                                    } else {
                                        Result.Companion companion211115 = Result.Companion;
                                        obj13 = Result.constructor-impl(bundle6.getString("technology", null));
                                        th11 = Result.exceptionOrNull-impl(obj13);
                                        if (th11 != null) {
                                            throw th11;
                                        }
                                        i11 = i7;
                                        iVar11 = iVar10;
                                        obj14 = Result.constructor-impl(obj13);
                                        if (Result.isSuccess-impl(obj14)) {
                                            if (obj14 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = JsonNull.INSTANCE;
                                            } else if (obj14 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) obj14);
                                            } else if (obj14 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) obj14);
                                            } else if (obj14 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) obj14);
                                            } else {
                                                if (obj14 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj14);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = (JsonElement) obj14;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonNull6);
                                        }
                                        th14 = Result.exceptionOrNull-impl(obj14);
                                        if (th14 != null) {
                                            s0.a aVar2114 = s0.a;
                                            aVar2114.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar2114.d(th14);
                                            b0.i.k(iVar10, str9, th14);
                                        }
                                        iVar10 = iVar11;
                                        Result.Companion companion211116 = Result.Companion;
                                        obj14 = Result.constructor-impl(ResultKt.createFailure(th));
                                        if (Result.isSuccess-impl(obj14)) {
                                            if (obj14 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = JsonNull.INSTANCE;
                                            } else if (obj14 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) obj14);
                                            } else if (obj14 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) obj14);
                                            } else if (obj14 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) obj14);
                                            } else {
                                                if (obj14 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj14);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = (JsonElement) obj14;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonNull6);
                                        }
                                        th14 = Result.exceptionOrNull-impl(obj14);
                                        if (th14 != null) {
                                            s0.a aVar2115 = s0.a;
                                            aVar2115.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar2115.d(th14);
                                            b0.i.k(iVar10, str9, th14);
                                        }
                                        iVar10 = iVar11;
                                    }
                                    bundle7 = r3.u;
                                    str10 = "temperature";
                                    dVarF7 = b0.i.f(iVar10, "temperature", CollectionsKt.emptyList());
                                    if (dVarF7 == null) {
                                        iVar10.j().add(dVarF7);
                                    } else {
                                        Result.Companion companion211117 = Result.Companion;
                                        obj15 = Result.constructor-impl(Boxing.boxInt(bundle7.getInt("temperature", 0)));
                                        th13 = Result.exceptionOrNull-impl(obj15);
                                        if (th13 != null) {
                                            throw th13;
                                        }
                                        i12 = i7;
                                        iVar12 = iVar10;
                                        obj16 = Result.constructor-impl(obj15);
                                        if (Result.isSuccess-impl(obj16)) {
                                            if (obj16 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = JsonNull.INSTANCE;
                                            } else if (obj16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) obj16);
                                            } else if (obj16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) obj16);
                                            } else if (obj16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) obj16);
                                            } else {
                                                if (obj16 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = (JsonElement) obj16;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonNull7);
                                        }
                                        th16 = Result.exceptionOrNull-impl(obj16);
                                        if (th16 != null) {
                                            s0.a aVar111115 = s0.a;
                                            aVar111115.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar111115.d(th16);
                                            b0.i.k(iVar10, str10, th16);
                                        }
                                        iVar10 = iVar12;
                                        Result.Companion companion211118 = Result.Companion;
                                        obj16 = Result.constructor-impl(ResultKt.createFailure(th));
                                        if (Result.isSuccess-impl(obj16)) {
                                            if (obj16 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = JsonNull.INSTANCE;
                                            } else if (obj16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) obj16);
                                            } else if (obj16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) obj16);
                                            } else if (obj16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) obj16);
                                            } else {
                                                if (obj16 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = (JsonElement) obj16;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonNull7);
                                        }
                                        th16 = Result.exceptionOrNull-impl(obj16);
                                        if (th16 != null) {
                                            s0.a aVar111116 = s0.a;
                                            aVar111116.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar111116.d(th16);
                                            b0.i.k(iVar10, str10, th16);
                                        }
                                        iVar10 = iVar12;
                                    }
                                    bundle8 = r3.u;
                                    dVarF8 = b0.i.f(iVar10, "voltage", CollectionsKt.emptyList());
                                    if (dVarF8 == null) {
                                        iVar10.j().add(dVarF8);
                                    } else {
                                        Result.Companion companion211119 = Result.Companion;
                                        obj18 = Result.constructor-impl(Boxing.boxInt(bundle8.getInt("voltage", 0)));
                                        th15 = Result.exceptionOrNull-impl(obj18);
                                        if (th15 != null) {
                                            throw th15;
                                        }
                                        r1 = "voltage";
                                        i13 = i7;
                                        iVar13 = iVar10;
                                        obj17 = Result.constructor-impl(obj18);
                                        r2 = r1;
                                        if (Result.isSuccess-impl(obj17)) {
                                            if (obj17 == null) {
                                                jsonObjectBuilderH8 = b0.i.h(iVar13);
                                                jsonNull8 = JsonNull.INSTANCE;
                                            } else if (obj17 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) obj17);
                                            } else if (obj17 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) obj17);
                                            } else if (obj17 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) obj17);
                                            } else {
                                                if (!(obj17 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                                                }
                                                jsonObjectBuilderH8 = b0.i.h(iVar13);
                                                jsonNull8 = (JsonElement) obj17;
                                            }
                                            jsonObjectBuilderH8.put((String) r2, jsonNull8);
                                        }
                                        th17 = Result.exceptionOrNull-impl(obj17);
                                        if (th17 != null) {
                                            int iN11114 = ((n() + l()) * n()) % m();
                                            k();
                                            s0.a aVar111117 = s0.a;
                                            aVar111117.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                            aVar111117.d(th17);
                                            b0.i.k(iVar13, r2, th17);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                case OppOrderState.REFUNDED /* 7 */:
                                    i11 = r3.r;
                                    Throwable th64 = (Throwable) r3.q;
                                    iVar10 = (b0.i) r3.p;
                                    str9 = (String) r3.o;
                                    int iN25 = ((n() + l()) * n()) % m();
                                    k();
                                    iVar11 = (b0.i) r3.t;
                                    try {
                                        try {
                                            ResultKt.throwOnFailure(obj);
                                            obj13 = Result.constructor-impl(obj);
                                            break;
                                        } catch (Throwable th65) {
                                            Result.Companion companion41 = Result.Companion;
                                            obj13 = Result.constructor-impl(ResultKt.createFailure(th65));
                                        }
                                        int iN26 = n();
                                        int iL20 = (iN26 * (l() + iN26)) % m();
                                        Throwable th66 = Result.exceptionOrNull-impl(obj13);
                                        if (th66 != null) {
                                            s0.a aVar33 = s0.a;
                                            aVar33.h("Fallback for attribute " + str9 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                            aVar33.d(th66);
                                            throw th64;
                                        }
                                        i7 = 1;
                                        obj14 = Result.constructor-impl(obj13);
                                        if (Result.isSuccess-impl(obj14)) {
                                            if (obj14 == null) {
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = JsonNull.INSTANCE;
                                            } else if (obj14 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) obj14);
                                            } else if (obj14 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) obj14);
                                            } else if (obj14 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) obj14);
                                            } else {
                                                if (obj14 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj14);
                                                }
                                                jsonObjectBuilderH6 = b0.i.h(iVar10);
                                                jsonNull6 = (JsonElement) obj14;
                                            }
                                            jsonObjectBuilderH6.put(str9, jsonNull6);
                                        }
                                        th14 = Result.exceptionOrNull-impl(obj14);
                                        if (th14 != null) {
                                            s0.a aVar2116 = s0.a;
                                            aVar2116.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                            aVar2116.d(th14);
                                            b0.i.k(iVar10, str9, th14);
                                        }
                                        iVar10 = iVar11;
                                        bundle7 = r3.u;
                                        str10 = "temperature";
                                        dVarF7 = b0.i.f(iVar10, "temperature", CollectionsKt.emptyList());
                                        if (dVarF7 == null) {
                                            iVar10.j().add(dVarF7);
                                        } else {
                                            Result.Companion companion2111110 = Result.Companion;
                                            obj15 = Result.constructor-impl(Boxing.boxInt(bundle7.getInt("temperature", 0)));
                                            th13 = Result.exceptionOrNull-impl(obj15);
                                            if (th13 != null) {
                                                throw th13;
                                            }
                                            i12 = i7;
                                            iVar12 = iVar10;
                                            obj16 = Result.constructor-impl(obj15);
                                            if (Result.isSuccess-impl(obj16)) {
                                                if (obj16 == null) {
                                                    jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                    jsonNull7 = JsonNull.INSTANCE;
                                                } else if (obj16 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) obj16);
                                                } else if (obj16 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) obj16);
                                                } else if (obj16 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) obj16);
                                                } else {
                                                    if (obj16 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                    }
                                                    jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                    jsonNull7 = (JsonElement) obj16;
                                                }
                                                jsonObjectBuilderH7.put(str10, jsonNull7);
                                            }
                                            th16 = Result.exceptionOrNull-impl(obj16);
                                            if (th16 != null) {
                                                s0.a aVar111118 = s0.a;
                                                aVar111118.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                                aVar111118.d(th16);
                                                b0.i.k(iVar10, str10, th16);
                                            }
                                            iVar10 = iVar12;
                                            Result.Companion companion2111111 = Result.Companion;
                                            obj16 = Result.constructor-impl(ResultKt.createFailure(th));
                                            if (Result.isSuccess-impl(obj16)) {
                                                if (obj16 == null) {
                                                    jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                    jsonNull7 = JsonNull.INSTANCE;
                                                } else if (obj16 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) obj16);
                                                } else if (obj16 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) obj16);
                                                } else if (obj16 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) obj16);
                                                } else {
                                                    if (obj16 instanceof JsonElement) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                    }
                                                    jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                    jsonNull7 = (JsonElement) obj16;
                                                }
                                                jsonObjectBuilderH7.put(str10, jsonNull7);
                                            }
                                            th16 = Result.exceptionOrNull-impl(obj16);
                                            if (th16 != null) {
                                                s0.a aVar111119 = s0.a;
                                                aVar111119.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                                aVar111119.d(th16);
                                                b0.i.k(iVar10, str10, th16);
                                            }
                                            iVar10 = iVar12;
                                        }
                                        bundle8 = r3.u;
                                        dVarF8 = b0.i.f(iVar10, "voltage", CollectionsKt.emptyList());
                                        if (dVarF8 == null) {
                                            iVar10.j().add(dVarF8);
                                        } else {
                                            Result.Companion companion2111112 = Result.Companion;
                                            obj18 = Result.constructor-impl(Boxing.boxInt(bundle8.getInt("voltage", 0)));
                                            th15 = Result.exceptionOrNull-impl(obj18);
                                            if (th15 != null) {
                                                throw th15;
                                            }
                                            r1 = "voltage";
                                            i13 = i7;
                                            iVar13 = iVar10;
                                            obj17 = Result.constructor-impl(obj18);
                                            r2 = r1;
                                            if (Result.isSuccess-impl(obj17)) {
                                                if (obj17 == null) {
                                                    jsonObjectBuilderH8 = b0.i.h(iVar13);
                                                    jsonNull8 = JsonNull.INSTANCE;
                                                } else if (obj17 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) obj17);
                                                } else if (obj17 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) obj17);
                                                } else if (obj17 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) obj17);
                                                } else {
                                                    if (!(obj17 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                                                    }
                                                    jsonObjectBuilderH8 = b0.i.h(iVar13);
                                                    jsonNull8 = (JsonElement) obj17;
                                                }
                                                jsonObjectBuilderH8.put((String) r2, jsonNull8);
                                            }
                                            th17 = Result.exceptionOrNull-impl(obj17);
                                            if (th17 != null) {
                                                int iN11115 = ((n() + l()) * n()) % m();
                                                k();
                                                s0.a aVar1111110 = s0.a;
                                                aVar1111110.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                                aVar1111110.d(th17);
                                                b0.i.k(iVar13, r2, th17);
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    } catch (Throwable th67) {
                                        th = th67;
                                        i7 = 1;
                                    }
                                    Result.Companion companion2111113 = Result.Companion;
                                    obj14 = Result.constructor-impl(ResultKt.createFailure(th));
                                    if (Result.isSuccess-impl(obj14)) {
                                        if (obj14 == null) {
                                            jsonObjectBuilderH6 = b0.i.h(iVar10);
                                            jsonNull6 = JsonNull.INSTANCE;
                                        } else if (obj14 instanceof String) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) obj14);
                                        } else if (obj14 instanceof Number) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) obj14);
                                        } else if (obj14 instanceof Boolean) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) obj14);
                                        } else {
                                            if (obj14 instanceof JsonElement) {
                                                throw new IllegalArgumentException("The following value is of an unsupported type: " + obj14);
                                            }
                                            jsonObjectBuilderH6 = b0.i.h(iVar10);
                                            jsonNull6 = (JsonElement) obj14;
                                        }
                                        jsonObjectBuilderH6.put(str9, jsonNull6);
                                    }
                                    th14 = Result.exceptionOrNull-impl(obj14);
                                    if (th14 != null) {
                                        s0.a aVar2117 = s0.a;
                                        aVar2117.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                        aVar2117.d(th14);
                                        b0.i.k(iVar10, str9, th14);
                                    }
                                    iVar10 = iVar11;
                                    bundle7 = r3.u;
                                    str10 = "temperature";
                                    dVarF7 = b0.i.f(iVar10, "temperature", CollectionsKt.emptyList());
                                    if (dVarF7 == null) {
                                        iVar10.j().add(dVarF7);
                                    } else {
                                        Result.Companion companion2111114 = Result.Companion;
                                        obj15 = Result.constructor-impl(Boxing.boxInt(bundle7.getInt("temperature", 0)));
                                        th13 = Result.exceptionOrNull-impl(obj15);
                                        if (th13 != null) {
                                            throw th13;
                                        }
                                        i12 = i7;
                                        iVar12 = iVar10;
                                        obj16 = Result.constructor-impl(obj15);
                                        if (Result.isSuccess-impl(obj16)) {
                                            if (obj16 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = JsonNull.INSTANCE;
                                            } else if (obj16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) obj16);
                                            } else if (obj16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) obj16);
                                            } else if (obj16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) obj16);
                                            } else {
                                                if (obj16 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = (JsonElement) obj16;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonNull7);
                                        }
                                        th16 = Result.exceptionOrNull-impl(obj16);
                                        if (th16 != null) {
                                            s0.a aVar1111111 = s0.a;
                                            aVar1111111.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar1111111.d(th16);
                                            b0.i.k(iVar10, str10, th16);
                                        }
                                        iVar10 = iVar12;
                                        Result.Companion companion2111115 = Result.Companion;
                                        obj16 = Result.constructor-impl(ResultKt.createFailure(th));
                                        if (Result.isSuccess-impl(obj16)) {
                                            if (obj16 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = JsonNull.INSTANCE;
                                            } else if (obj16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) obj16);
                                            } else if (obj16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) obj16);
                                            } else if (obj16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) obj16);
                                            } else {
                                                if (obj16 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = (JsonElement) obj16;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonNull7);
                                        }
                                        th16 = Result.exceptionOrNull-impl(obj16);
                                        if (th16 != null) {
                                            s0.a aVar1111112 = s0.a;
                                            aVar1111112.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar1111112.d(th16);
                                            b0.i.k(iVar10, str10, th16);
                                        }
                                        iVar10 = iVar12;
                                    }
                                    bundle8 = r3.u;
                                    dVarF8 = b0.i.f(iVar10, "voltage", CollectionsKt.emptyList());
                                    if (dVarF8 == null) {
                                        iVar10.j().add(dVarF8);
                                    } else {
                                        Result.Companion companion2111116 = Result.Companion;
                                        obj18 = Result.constructor-impl(Boxing.boxInt(bundle8.getInt("voltage", 0)));
                                        th15 = Result.exceptionOrNull-impl(obj18);
                                        if (th15 != null) {
                                            throw th15;
                                        }
                                        r1 = "voltage";
                                        i13 = i7;
                                        iVar13 = iVar10;
                                        obj17 = Result.constructor-impl(obj18);
                                        r2 = r1;
                                        if (Result.isSuccess-impl(obj17)) {
                                            if (obj17 == null) {
                                                jsonObjectBuilderH8 = b0.i.h(iVar13);
                                                jsonNull8 = JsonNull.INSTANCE;
                                            } else if (obj17 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) obj17);
                                            } else if (obj17 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) obj17);
                                            } else if (obj17 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) obj17);
                                            } else {
                                                if (!(obj17 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                                                }
                                                jsonObjectBuilderH8 = b0.i.h(iVar13);
                                                jsonNull8 = (JsonElement) obj17;
                                            }
                                            jsonObjectBuilderH8.put((String) r2, jsonNull8);
                                        }
                                        th17 = Result.exceptionOrNull-impl(obj17);
                                        if (th17 != null) {
                                            int iN11116 = ((n() + l()) * n()) % m();
                                            k();
                                            s0.a aVar1111113 = s0.a;
                                            aVar1111113.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                            aVar1111113.d(th17);
                                            b0.i.k(iVar13, r2, th17);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                case 8:
                                    i12 = r3.r;
                                    Throwable th68 = (Throwable) r3.q;
                                    iVar10 = (b0.i) r3.p;
                                    str10 = (String) r3.o;
                                    iVar12 = (b0.i) r3.t;
                                    try {
                                        try {
                                            ResultKt.throwOnFailure(obj);
                                            obj15 = Result.constructor-impl(obj);
                                            break;
                                        } catch (Throwable th69) {
                                            Result.Companion companion42 = Result.Companion;
                                            obj15 = Result.constructor-impl(ResultKt.createFailure(th69));
                                        }
                                        Throwable th70 = Result.exceptionOrNull-impl(obj15);
                                        if (th70 != null) {
                                            s0.a aVar34 = s0.a;
                                            aVar34.h("Fallback for attribute " + str10 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                            aVar34.d(th70);
                                            throw th68;
                                        }
                                        i7 = 1;
                                        obj16 = Result.constructor-impl(obj15);
                                        if (Result.isSuccess-impl(obj16)) {
                                            if (obj16 == null) {
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = JsonNull.INSTANCE;
                                            } else if (obj16 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) obj16);
                                            } else if (obj16 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) obj16);
                                            } else if (obj16 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) obj16);
                                            } else {
                                                if (obj16 instanceof JsonElement) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                                }
                                                jsonObjectBuilderH7 = b0.i.h(iVar10);
                                                jsonNull7 = (JsonElement) obj16;
                                            }
                                            jsonObjectBuilderH7.put(str10, jsonNull7);
                                        }
                                        th16 = Result.exceptionOrNull-impl(obj16);
                                        if (th16 != null) {
                                            s0.a aVar1111114 = s0.a;
                                            aVar1111114.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                            aVar1111114.d(th16);
                                            b0.i.k(iVar10, str10, th16);
                                        }
                                        iVar10 = iVar12;
                                        bundle8 = r3.u;
                                        dVarF8 = b0.i.f(iVar10, "voltage", CollectionsKt.emptyList());
                                        if (dVarF8 == null) {
                                            iVar10.j().add(dVarF8);
                                        } else {
                                            Result.Companion companion2111117 = Result.Companion;
                                            obj18 = Result.constructor-impl(Boxing.boxInt(bundle8.getInt("voltage", 0)));
                                            th15 = Result.exceptionOrNull-impl(obj18);
                                            if (th15 != null) {
                                                throw th15;
                                            }
                                            r1 = "voltage";
                                            i13 = i7;
                                            iVar13 = iVar10;
                                            obj17 = Result.constructor-impl(obj18);
                                            r2 = r1;
                                            if (Result.isSuccess-impl(obj17)) {
                                                if (obj17 == null) {
                                                    jsonObjectBuilderH8 = b0.i.h(iVar13);
                                                    jsonNull8 = JsonNull.INSTANCE;
                                                } else if (obj17 instanceof String) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) obj17);
                                                } else if (obj17 instanceof Number) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) obj17);
                                                } else if (obj17 instanceof Boolean) {
                                                    JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) obj17);
                                                } else {
                                                    if (!(obj17 instanceof JsonElement)) {
                                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                                                    }
                                                    jsonObjectBuilderH8 = b0.i.h(iVar13);
                                                    jsonNull8 = (JsonElement) obj17;
                                                }
                                                jsonObjectBuilderH8.put((String) r2, jsonNull8);
                                            }
                                            th17 = Result.exceptionOrNull-impl(obj17);
                                            if (th17 != null) {
                                                int iN11117 = ((n() + l()) * n()) % m();
                                                k();
                                                s0.a aVar1111115 = s0.a;
                                                aVar1111115.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                                aVar1111115.d(th17);
                                                b0.i.k(iVar13, r2, th17);
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    } catch (Throwable th71) {
                                        th = th71;
                                        i7 = 1;
                                    }
                                    Result.Companion companion2111118 = Result.Companion;
                                    obj16 = Result.constructor-impl(ResultKt.createFailure(th));
                                    if (Result.isSuccess-impl(obj16)) {
                                        if (obj16 == null) {
                                            jsonObjectBuilderH7 = b0.i.h(iVar10);
                                            jsonNull7 = JsonNull.INSTANCE;
                                        } else if (obj16 instanceof String) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) obj16);
                                        } else if (obj16 instanceof Number) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) obj16);
                                        } else if (obj16 instanceof Boolean) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) obj16);
                                        } else {
                                            if (obj16 instanceof JsonElement) {
                                                throw new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                            }
                                            jsonObjectBuilderH7 = b0.i.h(iVar10);
                                            jsonNull7 = (JsonElement) obj16;
                                        }
                                        jsonObjectBuilderH7.put(str10, jsonNull7);
                                    }
                                    th16 = Result.exceptionOrNull-impl(obj16);
                                    if (th16 != null) {
                                        s0.a aVar1111116 = s0.a;
                                        aVar1111116.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                        aVar1111116.d(th16);
                                        b0.i.k(iVar10, str10, th16);
                                    }
                                    iVar10 = iVar12;
                                    bundle8 = r3.u;
                                    dVarF8 = b0.i.f(iVar10, "voltage", CollectionsKt.emptyList());
                                    if (dVarF8 == null) {
                                        iVar10.j().add(dVarF8);
                                    } else {
                                        Result.Companion companion2111119 = Result.Companion;
                                        obj18 = Result.constructor-impl(Boxing.boxInt(bundle8.getInt("voltage", 0)));
                                        th15 = Result.exceptionOrNull-impl(obj18);
                                        if (th15 != null) {
                                            throw th15;
                                        }
                                        r1 = "voltage";
                                        i13 = i7;
                                        iVar13 = iVar10;
                                        obj17 = Result.constructor-impl(obj18);
                                        r2 = r1;
                                        if (Result.isSuccess-impl(obj17)) {
                                            if (obj17 == null) {
                                                jsonObjectBuilderH8 = b0.i.h(iVar13);
                                                jsonNull8 = JsonNull.INSTANCE;
                                            } else if (obj17 instanceof String) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) obj17);
                                            } else if (obj17 instanceof Number) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) obj17);
                                            } else if (obj17 instanceof Boolean) {
                                                JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) obj17);
                                            } else {
                                                if (!(obj17 instanceof JsonElement)) {
                                                    throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                                                }
                                                jsonObjectBuilderH8 = b0.i.h(iVar13);
                                                jsonNull8 = (JsonElement) obj17;
                                            }
                                            jsonObjectBuilderH8.put((String) r2, jsonNull8);
                                        }
                                        th17 = Result.exceptionOrNull-impl(obj17);
                                        if (th17 != null) {
                                            int iN11118 = ((n() + l()) * n()) % m();
                                            k();
                                            s0.a aVar1111117 = s0.a;
                                            aVar1111117.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                            aVar1111117.d(th17);
                                            b0.i.k(iVar13, r2, th17);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                case OppOrderState.REFUND_FAILED /* 9 */:
                                    i13 = r3.r;
                                    Throwable th72 = (Throwable) r3.p;
                                    iVar13 = (b0.i) r3.o;
                                    r3 = (String) r3.t;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        obj18 = Result.constructor-impl(obj);
                                        break;
                                    } catch (Throwable th73) {
                                        Result.Companion companion43 = Result.Companion;
                                        obj18 = Result.constructor-impl(ResultKt.createFailure(th73));
                                    }
                                    Throwable th74 = Result.exceptionOrNull-impl(obj18);
                                    if (th74 != null) {
                                        s0.a aVar35 = s0.a;
                                        aVar35.h("Fallback for attribute " + r3 + " failed. Original collection error will be raised. Fallback error follows.", new Object[0]);
                                        aVar35.d(th74);
                                        throw th72;
                                    }
                                    r1 = r3;
                                    obj17 = Result.constructor-impl(obj18);
                                    r2 = r1;
                                    if (Result.isSuccess-impl(obj17)) {
                                        if (obj17 == null) {
                                            jsonObjectBuilderH8 = b0.i.h(iVar13);
                                            jsonNull8 = JsonNull.INSTANCE;
                                        } else if (obj17 instanceof String) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) obj17);
                                        } else if (obj17 instanceof Number) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) obj17);
                                        } else if (obj17 instanceof Boolean) {
                                            JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) obj17);
                                        } else {
                                            if (!(obj17 instanceof JsonElement)) {
                                                throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                                            }
                                            jsonObjectBuilderH8 = b0.i.h(iVar13);
                                            jsonNull8 = (JsonElement) obj17;
                                        }
                                        jsonObjectBuilderH8.put((String) r2, jsonNull8);
                                    }
                                    th17 = Result.exceptionOrNull-impl(obj17);
                                    if (th17 != null) {
                                        int iN11119 = ((n() + l()) * n()) % m();
                                        k();
                                        s0.a aVar1111118 = s0.a;
                                        aVar1111118.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                        aVar1111118.d(th17);
                                        b0.i.k(iVar13, r2, th17);
                                    }
                                    return Unit.INSTANCE;
                                default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } catch (Throwable th75) {
                            th = th75;
                            Result.Companion companion121 = Result.Companion;
                            obj7 = Result.constructor-impl(ResultKt.createFailure(th));
                            if (Result.isSuccess-impl(obj7)) {
                                if (obj7 == null) {
                                    jsonObjectBuilderH3 = b0.i.h(iVar5);
                                    jsonNull3 = JsonNull.INSTANCE;
                                } else if (obj7 instanceof String) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (String) obj7);
                                } else if (obj7 instanceof Number) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (Number) obj7);
                                } else if (obj7 instanceof Boolean) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (Boolean) obj7);
                                } else {
                                    if (!(obj7 instanceof JsonElement)) {
                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj7);
                                    }
                                    jsonObjectBuilderH3 = b0.i.h(iVar5);
                                    jsonNull3 = (JsonElement) obj7;
                                }
                                jsonObjectBuilderH3.put(str5, jsonNull3);
                            }
                            th8 = Result.exceptionOrNull-impl(obj7);
                            if (th8 != null) {
                                s0.a aVar11120 = s0.a;
                                aVar11120.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                                aVar11120.d(th8);
                                b0.i.k(iVar5, str5, th8);
                            }
                            bundle4 = r3.u;
                            str6 = "scale";
                            dVarF4 = b0.i.f(iVar6, "scale", CollectionsKt.emptyList());
                            if (dVarF4 == null) {
                                iVar6.j().add(dVarF4);
                            } else {
                                Result.Companion companion1118 = Result.Companion;
                                obj9 = Result.constructor-impl(Boxing.boxInt(bundle4.getInt("scale", 0)));
                                int iN11120 = n();
                                int iL115 = (iN11120 * (l() + iN11120)) % m();
                                th7 = Result.exceptionOrNull-impl(obj9);
                                if (th7 != null) {
                                    throw th7;
                                }
                                int iN11121 = ((n() + l()) * n()) % m();
                                k();
                                iVar7 = iVar6;
                                i6 = 1;
                                obj10 = Result.constructor-impl(obj9);
                                if (Result.isSuccess-impl(obj10)) {
                                    if (obj10 == null) {
                                        jsonObjectBuilderH4 = b0.i.h(iVar6);
                                        jsonNull4 = JsonNull.INSTANCE;
                                    } else if (obj10 instanceof String) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) obj10);
                                    } else if (obj10 instanceof Number) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) obj10);
                                    } else if (obj10 instanceof Boolean) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) obj10);
                                    } else {
                                        if (obj10 instanceof JsonElement) {
                                            throw new IllegalArgumentException("The following value is of an unsupported type: " + obj10);
                                        }
                                        jsonObjectBuilderH4 = b0.i.h(iVar6);
                                        jsonNull4 = (JsonElement) obj10;
                                    }
                                    jsonObjectBuilderH4.put(str6, jsonNull4);
                                }
                                th10 = Result.exceptionOrNull-impl(obj10);
                                if (th10 != null) {
                                    s0.a aVar111120 = s0.a;
                                    aVar111120.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                    aVar111120.d(th10);
                                    b0.i.k(iVar6, str6, th10);
                                }
                                iVar6 = iVar7;
                                Result.Companion companion1119 = Result.Companion;
                                obj10 = Result.constructor-impl(ResultKt.createFailure(th));
                                if (Result.isSuccess-impl(obj10)) {
                                    if (obj10 == null) {
                                        jsonObjectBuilderH4 = b0.i.h(iVar6);
                                        jsonNull4 = JsonNull.INSTANCE;
                                    } else if (obj10 instanceof String) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) obj10);
                                    } else if (obj10 instanceof Number) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) obj10);
                                    } else if (obj10 instanceof Boolean) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) obj10);
                                    } else {
                                        if (obj10 instanceof JsonElement) {
                                            throw new IllegalArgumentException("The following value is of an unsupported type: " + obj10);
                                        }
                                        jsonObjectBuilderH4 = b0.i.h(iVar6);
                                        jsonNull4 = (JsonElement) obj10;
                                    }
                                    jsonObjectBuilderH4.put(str6, jsonNull4);
                                }
                                th10 = Result.exceptionOrNull-impl(obj10);
                                if (th10 != null) {
                                    s0.a aVar111121 = s0.a;
                                    aVar111121.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                    aVar111121.d(th10);
                                    b0.i.k(iVar6, str6, th10);
                                }
                                iVar6 = iVar7;
                            }
                            bundle5 = r3.u;
                            List listEmptyList8 = CollectionsKt.emptyList();
                            str7 = OrionCommonAnalyticsConstants.KEY_STATUS;
                            dVarF5 = b0.i.f(iVar6, OrionCommonAnalyticsConstants.KEY_STATUS, listEmptyList8);
                            if (dVarF5 == null) {
                                iVar6.j().add(dVarF5);
                                int iN111110 = n();
                                int iL116 = (iN111110 * (l() + iN111110)) % m();
                                iVar10 = iVar6;
                                i7 = 1;
                            } else {
                                Result.Companion companion11110 = Result.Companion;
                                i9 = bundle5.getInt(OrionCommonAnalyticsConstants.KEY_STATUS, -1);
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
                                obj11 = Result.constructor-impl(str8);
                                th9 = Result.exceptionOrNull-impl(obj11);
                                if (th9 != null) {
                                    throw th9;
                                }
                                i8 = i7;
                                iVar8 = iVar6;
                                iVar9 = iVar8;
                                obj12 = Result.constructor-impl(obj11);
                                if (Result.isSuccess-impl(obj12)) {
                                    if (obj12 == null) {
                                        jsonObjectBuilderH5 = b0.i.h(iVar8);
                                        jsonNull5 = JsonNull.INSTANCE;
                                    } else if (obj12 instanceof String) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (String) obj12);
                                    } else if (obj12 instanceof Number) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Number) obj12);
                                    } else if (obj12 instanceof Boolean) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Boolean) obj12);
                                    } else {
                                        if (!(obj12 instanceof JsonElement)) {
                                            throw new IllegalArgumentException("The following value is of an unsupported type: " + obj12);
                                        }
                                        jsonObjectBuilderH5 = b0.i.h(iVar8);
                                        jsonNull5 = (JsonElement) obj12;
                                    }
                                    jsonObjectBuilderH5.put(str7, jsonNull5);
                                }
                                th12 = Result.exceptionOrNull-impl(obj12);
                                if (th12 != null) {
                                    s0.a aVar2118 = s0.a;
                                    aVar2118.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                    aVar2118.d(th12);
                                    b0.i.k(iVar8, str7, th12);
                                }
                                iVar10 = iVar9;
                            }
                            bundle6 = r3.u;
                            str9 = "technology";
                            dVarF6 = b0.i.f(iVar10, "technology", CollectionsKt.emptyList());
                            if (dVarF6 == null) {
                                iVar10.j().add(dVarF6);
                            } else {
                                Result.Companion companion2111120 = Result.Companion;
                                obj13 = Result.constructor-impl(bundle6.getString("technology", null));
                                th11 = Result.exceptionOrNull-impl(obj13);
                                if (th11 != null) {
                                    throw th11;
                                }
                                i11 = i7;
                                iVar11 = iVar10;
                                obj14 = Result.constructor-impl(obj13);
                                if (Result.isSuccess-impl(obj14)) {
                                    if (obj14 == null) {
                                        jsonObjectBuilderH6 = b0.i.h(iVar10);
                                        jsonNull6 = JsonNull.INSTANCE;
                                    } else if (obj14 instanceof String) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) obj14);
                                    } else if (obj14 instanceof Number) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) obj14);
                                    } else if (obj14 instanceof Boolean) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) obj14);
                                    } else {
                                        if (obj14 instanceof JsonElement) {
                                            throw new IllegalArgumentException("The following value is of an unsupported type: " + obj14);
                                        }
                                        jsonObjectBuilderH6 = b0.i.h(iVar10);
                                        jsonNull6 = (JsonElement) obj14;
                                    }
                                    jsonObjectBuilderH6.put(str9, jsonNull6);
                                }
                                th14 = Result.exceptionOrNull-impl(obj14);
                                if (th14 != null) {
                                    s0.a aVar2119 = s0.a;
                                    aVar2119.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                    aVar2119.d(th14);
                                    b0.i.k(iVar10, str9, th14);
                                }
                                iVar10 = iVar11;
                                Result.Companion companion21111110 = Result.Companion;
                                obj14 = Result.constructor-impl(ResultKt.createFailure(th));
                                if (Result.isSuccess-impl(obj14)) {
                                    if (obj14 == null) {
                                        jsonObjectBuilderH6 = b0.i.h(iVar10);
                                        jsonNull6 = JsonNull.INSTANCE;
                                    } else if (obj14 instanceof String) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) obj14);
                                    } else if (obj14 instanceof Number) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) obj14);
                                    } else if (obj14 instanceof Boolean) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) obj14);
                                    } else {
                                        if (obj14 instanceof JsonElement) {
                                            throw new IllegalArgumentException("The following value is of an unsupported type: " + obj14);
                                        }
                                        jsonObjectBuilderH6 = b0.i.h(iVar10);
                                        jsonNull6 = (JsonElement) obj14;
                                    }
                                    jsonObjectBuilderH6.put(str9, jsonNull6);
                                }
                                th14 = Result.exceptionOrNull-impl(obj14);
                                if (th14 != null) {
                                    s0.a aVar21110 = s0.a;
                                    aVar21110.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                    aVar21110.d(th14);
                                    b0.i.k(iVar10, str9, th14);
                                }
                                iVar10 = iVar11;
                            }
                            bundle7 = r3.u;
                            str10 = "temperature";
                            dVarF7 = b0.i.f(iVar10, "temperature", CollectionsKt.emptyList());
                            if (dVarF7 == null) {
                                iVar10.j().add(dVarF7);
                            } else {
                                Result.Companion companion21111111 = Result.Companion;
                                obj15 = Result.constructor-impl(Boxing.boxInt(bundle7.getInt("temperature", 0)));
                                th13 = Result.exceptionOrNull-impl(obj15);
                                if (th13 != null) {
                                    throw th13;
                                }
                                i12 = i7;
                                iVar12 = iVar10;
                                obj16 = Result.constructor-impl(obj15);
                                if (Result.isSuccess-impl(obj16)) {
                                    if (obj16 == null) {
                                        jsonObjectBuilderH7 = b0.i.h(iVar10);
                                        jsonNull7 = JsonNull.INSTANCE;
                                    } else if (obj16 instanceof String) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) obj16);
                                    } else if (obj16 instanceof Number) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) obj16);
                                    } else if (obj16 instanceof Boolean) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) obj16);
                                    } else {
                                        if (obj16 instanceof JsonElement) {
                                            throw new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                        }
                                        jsonObjectBuilderH7 = b0.i.h(iVar10);
                                        jsonNull7 = (JsonElement) obj16;
                                    }
                                    jsonObjectBuilderH7.put(str10, jsonNull7);
                                }
                                th16 = Result.exceptionOrNull-impl(obj16);
                                if (th16 != null) {
                                    s0.a aVar1111119 = s0.a;
                                    aVar1111119.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                    aVar1111119.d(th16);
                                    b0.i.k(iVar10, str10, th16);
                                }
                                iVar10 = iVar12;
                                Result.Companion companion21111112 = Result.Companion;
                                obj16 = Result.constructor-impl(ResultKt.createFailure(th));
                                if (Result.isSuccess-impl(obj16)) {
                                    if (obj16 == null) {
                                        jsonObjectBuilderH7 = b0.i.h(iVar10);
                                        jsonNull7 = JsonNull.INSTANCE;
                                    } else if (obj16 instanceof String) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) obj16);
                                    } else if (obj16 instanceof Number) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) obj16);
                                    } else if (obj16 instanceof Boolean) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) obj16);
                                    } else {
                                        if (obj16 instanceof JsonElement) {
                                            throw new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                        }
                                        jsonObjectBuilderH7 = b0.i.h(iVar10);
                                        jsonNull7 = (JsonElement) obj16;
                                    }
                                    jsonObjectBuilderH7.put(str10, jsonNull7);
                                }
                                th16 = Result.exceptionOrNull-impl(obj16);
                                if (th16 != null) {
                                    s0.a aVar11111110 = s0.a;
                                    aVar11111110.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                    aVar11111110.d(th16);
                                    b0.i.k(iVar10, str10, th16);
                                }
                                iVar10 = iVar12;
                            }
                            bundle8 = r3.u;
                            dVarF8 = b0.i.f(iVar10, "voltage", CollectionsKt.emptyList());
                            if (dVarF8 == null) {
                                iVar10.j().add(dVarF8);
                            } else {
                                Result.Companion companion21111113 = Result.Companion;
                                obj18 = Result.constructor-impl(Boxing.boxInt(bundle8.getInt("voltage", 0)));
                                th15 = Result.exceptionOrNull-impl(obj18);
                                if (th15 != null) {
                                    throw th15;
                                }
                                r1 = "voltage";
                                i13 = i7;
                                iVar13 = iVar10;
                                obj17 = Result.constructor-impl(obj18);
                                r2 = r1;
                                if (Result.isSuccess-impl(obj17)) {
                                    if (obj17 == null) {
                                        jsonObjectBuilderH8 = b0.i.h(iVar13);
                                        jsonNull8 = JsonNull.INSTANCE;
                                    } else if (obj17 instanceof String) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) obj17);
                                    } else if (obj17 instanceof Number) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) obj17);
                                    } else if (obj17 instanceof Boolean) {
                                        JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) obj17);
                                    } else {
                                        if (!(obj17 instanceof JsonElement)) {
                                            throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                                        }
                                        jsonObjectBuilderH8 = b0.i.h(iVar13);
                                        jsonNull8 = (JsonElement) obj17;
                                    }
                                    jsonObjectBuilderH8.put((String) r2, jsonNull8);
                                }
                                th17 = Result.exceptionOrNull-impl(obj17);
                                if (th17 != null) {
                                    int iN111111 = ((n() + l()) * n()) % m();
                                    k();
                                    s0.a aVar11111111 = s0.a;
                                    aVar11111111.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                    aVar11111111.d(th17);
                                    b0.i.k(iVar13, r2, th17);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    } catch (Throwable th76) {
                        th = th76;
                        Result.Companion companion44 = Result.Companion;
                        obj3 = Result.constructor-impl(ResultKt.createFailure(th));
                        if (Result.isSuccess-impl(obj3)) {
                            if (obj3 == null) {
                                b0.i.h(iVar2).put(str2, JsonNull.INSTANCE);
                            } else {
                                if (obj3 instanceof String) {
                                    JsonObjectBuilder jsonObjectBuilderH12 = b0.i.h(iVar2);
                                    int iN1120 = n();
                                    int iL117 = (iN1120 * (l() + iN1120)) % m();
                                    JsonElementBuildersKt.put(jsonObjectBuilderH12, str2, (String) obj3);
                                } else if (obj3 instanceof Number) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Number) obj3);
                                } else if (obj3 instanceof Boolean) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str2, (Boolean) obj3);
                                } else {
                                    if (obj3 instanceof JsonElement) {
                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj3);
                                    }
                                    b0.i.h(iVar2).put(str2, (JsonElement) obj3);
                                }
                                int iN1121 = ((n() + l()) * n()) % m();
                                k();
                            }
                            int iN1122 = n();
                            int iL118 = (iN1122 * (l() + iN1122)) % m();
                        }
                        int iN27 = n();
                        int iL119 = (iN27 * (l() + iN27)) % m();
                        th4 = Result.exceptionOrNull-impl(obj3);
                        if (th4 != null) {
                            s0.a aVar1120 = s0.a;
                            aVar1120.h("Collection of attribute " + str2 + " failed.", new Object[0]);
                            aVar1120.d(th4);
                            b0.i.k(iVar2, str2, th4);
                            int iN28 = ((n() + l()) * n()) % m();
                            k();
                        }
                        iVar2 = iVar3;
                        bundle2 = r3.u;
                        str3 = "plugged";
                        dVarF2 = b0.i.f(iVar2, "plugged", CollectionsKt.emptyList());
                        if (dVarF2 == null) {
                            iVar2.j().add(dVarF2);
                            iVar5 = iVar2;
                        } else {
                            Result.Companion companion310 = Result.Companion;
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
                            obj5 = Result.constructor-impl(str4);
                            th3 = Result.exceptionOrNull-impl(obj5);
                            if (th3 == null) {
                                throw th3;
                            }
                            iVar4 = iVar2;
                            i3 = 1;
                            obj6 = Result.constructor-impl(obj5);
                            if (Result.isSuccess-impl(obj6)) {
                                if (obj6 == null) {
                                    jsonObjectBuilderH2 = b0.i.h(iVar2);
                                    jsonNull2 = JsonNull.INSTANCE;
                                } else if (obj6 instanceof String) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (String) obj6);
                                } else if (obj6 instanceof Number) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Number) obj6);
                                } else if (obj6 instanceof Boolean) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar2), str3, (Boolean) obj6);
                                } else {
                                    if (!(obj6 instanceof JsonElement)) {
                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj6);
                                    }
                                    jsonObjectBuilderH2 = b0.i.h(iVar2);
                                    jsonNull2 = (JsonElement) obj6;
                                }
                                jsonObjectBuilderH2.put(str3, jsonNull2);
                            }
                            th6 = Result.exceptionOrNull-impl(obj6);
                            if (th6 != null) {
                                s0.a aVar11121 = s0.a;
                                aVar11121.h("Collection of attribute " + str3 + " failed.", new Object[0]);
                                aVar11121.d(th6);
                                b0.i.k(iVar2, str3, th6);
                            }
                            iVar5 = iVar4;
                        }
                        bundle3 = r3.u;
                        str5 = "present";
                        dVarF3 = b0.i.f(iVar5, "present", CollectionsKt.emptyList());
                        if (dVarF3 == null) {
                            iVar5.j().add(dVarF3);
                            iVar6 = iVar5;
                        } else {
                            Result.Companion companion1120 = Result.Companion;
                            obj8 = Result.constructor-impl(Boxing.boxBoolean(bundle3.getBoolean("present", false)));
                            th5 = Result.exceptionOrNull-impl(obj8);
                            if (th5 != null) {
                                throw th5;
                            }
                            iVar6 = iVar5;
                            i5 = 1;
                            obj7 = Result.constructor-impl(obj8);
                            if (Result.isSuccess-impl(obj7)) {
                                if (obj7 == null) {
                                    jsonObjectBuilderH3 = b0.i.h(iVar5);
                                    jsonNull3 = JsonNull.INSTANCE;
                                } else if (obj7 instanceof String) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (String) obj7);
                                } else if (obj7 instanceof Number) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (Number) obj7);
                                } else if (obj7 instanceof Boolean) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar5), str5, (Boolean) obj7);
                                } else {
                                    if (!(obj7 instanceof JsonElement)) {
                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj7);
                                    }
                                    jsonObjectBuilderH3 = b0.i.h(iVar5);
                                    jsonNull3 = (JsonElement) obj7;
                                }
                                jsonObjectBuilderH3.put(str5, jsonNull3);
                            }
                            th8 = Result.exceptionOrNull-impl(obj7);
                            if (th8 != null) {
                                s0.a aVar11122 = s0.a;
                                aVar11122.h("Collection of attribute " + str5 + " failed.", new Object[0]);
                                aVar11122.d(th8);
                                b0.i.k(iVar5, str5, th8);
                            }
                        }
                        bundle4 = r3.u;
                        str6 = "scale";
                        dVarF4 = b0.i.f(iVar6, "scale", CollectionsKt.emptyList());
                        if (dVarF4 == null) {
                            iVar6.j().add(dVarF4);
                        } else {
                            Result.Companion companion11111 = Result.Companion;
                            obj9 = Result.constructor-impl(Boxing.boxInt(bundle4.getInt("scale", 0)));
                            int iN11122 = n();
                            int iL1110 = (iN11122 * (l() + iN11122)) % m();
                            th7 = Result.exceptionOrNull-impl(obj9);
                            if (th7 != null) {
                                throw th7;
                            }
                            int iN11123 = ((n() + l()) * n()) % m();
                            k();
                            iVar7 = iVar6;
                            i6 = 1;
                            obj10 = Result.constructor-impl(obj9);
                            if (Result.isSuccess-impl(obj10)) {
                                if (obj10 == null) {
                                    jsonObjectBuilderH4 = b0.i.h(iVar6);
                                    jsonNull4 = JsonNull.INSTANCE;
                                } else if (obj10 instanceof String) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) obj10);
                                } else if (obj10 instanceof Number) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) obj10);
                                } else if (obj10 instanceof Boolean) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) obj10);
                                } else {
                                    if (obj10 instanceof JsonElement) {
                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj10);
                                    }
                                    jsonObjectBuilderH4 = b0.i.h(iVar6);
                                    jsonNull4 = (JsonElement) obj10;
                                }
                                jsonObjectBuilderH4.put(str6, jsonNull4);
                            }
                            th10 = Result.exceptionOrNull-impl(obj10);
                            if (th10 != null) {
                                s0.a aVar111122 = s0.a;
                                aVar111122.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                aVar111122.d(th10);
                                b0.i.k(iVar6, str6, th10);
                            }
                            iVar6 = iVar7;
                            Result.Companion companion11112 = Result.Companion;
                            obj10 = Result.constructor-impl(ResultKt.createFailure(th));
                            if (Result.isSuccess-impl(obj10)) {
                                if (obj10 == null) {
                                    jsonObjectBuilderH4 = b0.i.h(iVar6);
                                    jsonNull4 = JsonNull.INSTANCE;
                                } else if (obj10 instanceof String) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (String) obj10);
                                } else if (obj10 instanceof Number) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Number) obj10);
                                } else if (obj10 instanceof Boolean) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar6), str6, (Boolean) obj10);
                                } else {
                                    if (obj10 instanceof JsonElement) {
                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj10);
                                    }
                                    jsonObjectBuilderH4 = b0.i.h(iVar6);
                                    jsonNull4 = (JsonElement) obj10;
                                }
                                jsonObjectBuilderH4.put(str6, jsonNull4);
                            }
                            th10 = Result.exceptionOrNull-impl(obj10);
                            if (th10 != null) {
                                s0.a aVar111123 = s0.a;
                                aVar111123.h("Collection of attribute " + str6 + " failed.", new Object[0]);
                                aVar111123.d(th10);
                                b0.i.k(iVar6, str6, th10);
                            }
                            iVar6 = iVar7;
                        }
                        bundle5 = r3.u;
                        List listEmptyList9 = CollectionsKt.emptyList();
                        str7 = OrionCommonAnalyticsConstants.KEY_STATUS;
                        dVarF5 = b0.i.f(iVar6, OrionCommonAnalyticsConstants.KEY_STATUS, listEmptyList9);
                        if (dVarF5 == null) {
                            iVar6.j().add(dVarF5);
                            int iN111112 = n();
                            int iL1111 = (iN111112 * (l() + iN111112)) % m();
                            iVar10 = iVar6;
                            i7 = 1;
                        } else {
                            Result.Companion companion11113 = Result.Companion;
                            i9 = bundle5.getInt(OrionCommonAnalyticsConstants.KEY_STATUS, -1);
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
                            obj11 = Result.constructor-impl(str8);
                            th9 = Result.exceptionOrNull-impl(obj11);
                            if (th9 != null) {
                                throw th9;
                            }
                            i8 = i7;
                            iVar8 = iVar6;
                            iVar9 = iVar8;
                            obj12 = Result.constructor-impl(obj11);
                            if (Result.isSuccess-impl(obj12)) {
                                if (obj12 == null) {
                                    jsonObjectBuilderH5 = b0.i.h(iVar8);
                                    jsonNull5 = JsonNull.INSTANCE;
                                } else if (obj12 instanceof String) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (String) obj12);
                                } else if (obj12 instanceof Number) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Number) obj12);
                                } else if (obj12 instanceof Boolean) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar8), str7, (Boolean) obj12);
                                } else {
                                    if (!(obj12 instanceof JsonElement)) {
                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj12);
                                    }
                                    jsonObjectBuilderH5 = b0.i.h(iVar8);
                                    jsonNull5 = (JsonElement) obj12;
                                }
                                jsonObjectBuilderH5.put(str7, jsonNull5);
                            }
                            th12 = Result.exceptionOrNull-impl(obj12);
                            if (th12 != null) {
                                s0.a aVar21111 = s0.a;
                                aVar21111.h("Collection of attribute " + str7 + " failed.", new Object[0]);
                                aVar21111.d(th12);
                                b0.i.k(iVar8, str7, th12);
                            }
                            iVar10 = iVar9;
                        }
                        bundle6 = r3.u;
                        str9 = "technology";
                        dVarF6 = b0.i.f(iVar10, "technology", CollectionsKt.emptyList());
                        if (dVarF6 == null) {
                            iVar10.j().add(dVarF6);
                        } else {
                            Result.Companion companion2111121 = Result.Companion;
                            obj13 = Result.constructor-impl(bundle6.getString("technology", null));
                            th11 = Result.exceptionOrNull-impl(obj13);
                            if (th11 != null) {
                                throw th11;
                            }
                            i11 = i7;
                            iVar11 = iVar10;
                            obj14 = Result.constructor-impl(obj13);
                            if (Result.isSuccess-impl(obj14)) {
                                if (obj14 == null) {
                                    jsonObjectBuilderH6 = b0.i.h(iVar10);
                                    jsonNull6 = JsonNull.INSTANCE;
                                } else if (obj14 instanceof String) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) obj14);
                                } else if (obj14 instanceof Number) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) obj14);
                                } else if (obj14 instanceof Boolean) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) obj14);
                                } else {
                                    if (obj14 instanceof JsonElement) {
                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj14);
                                    }
                                    jsonObjectBuilderH6 = b0.i.h(iVar10);
                                    jsonNull6 = (JsonElement) obj14;
                                }
                                jsonObjectBuilderH6.put(str9, jsonNull6);
                            }
                            th14 = Result.exceptionOrNull-impl(obj14);
                            if (th14 != null) {
                                s0.a aVar21112 = s0.a;
                                aVar21112.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                aVar21112.d(th14);
                                b0.i.k(iVar10, str9, th14);
                            }
                            iVar10 = iVar11;
                            Result.Companion companion21111114 = Result.Companion;
                            obj14 = Result.constructor-impl(ResultKt.createFailure(th));
                            if (Result.isSuccess-impl(obj14)) {
                                if (obj14 == null) {
                                    jsonObjectBuilderH6 = b0.i.h(iVar10);
                                    jsonNull6 = JsonNull.INSTANCE;
                                } else if (obj14 instanceof String) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (String) obj14);
                                } else if (obj14 instanceof Number) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Number) obj14);
                                } else if (obj14 instanceof Boolean) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str9, (Boolean) obj14);
                                } else {
                                    if (obj14 instanceof JsonElement) {
                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj14);
                                    }
                                    jsonObjectBuilderH6 = b0.i.h(iVar10);
                                    jsonNull6 = (JsonElement) obj14;
                                }
                                jsonObjectBuilderH6.put(str9, jsonNull6);
                            }
                            th14 = Result.exceptionOrNull-impl(obj14);
                            if (th14 != null) {
                                s0.a aVar21113 = s0.a;
                                aVar21113.h("Collection of attribute " + str9 + " failed.", new Object[0]);
                                aVar21113.d(th14);
                                b0.i.k(iVar10, str9, th14);
                            }
                            iVar10 = iVar11;
                        }
                        bundle7 = r3.u;
                        str10 = "temperature";
                        dVarF7 = b0.i.f(iVar10, "temperature", CollectionsKt.emptyList());
                        if (dVarF7 == null) {
                            iVar10.j().add(dVarF7);
                        } else {
                            Result.Companion companion21111115 = Result.Companion;
                            obj15 = Result.constructor-impl(Boxing.boxInt(bundle7.getInt("temperature", 0)));
                            th13 = Result.exceptionOrNull-impl(obj15);
                            if (th13 != null) {
                                throw th13;
                            }
                            i12 = i7;
                            iVar12 = iVar10;
                            obj16 = Result.constructor-impl(obj15);
                            if (Result.isSuccess-impl(obj16)) {
                                if (obj16 == null) {
                                    jsonObjectBuilderH7 = b0.i.h(iVar10);
                                    jsonNull7 = JsonNull.INSTANCE;
                                } else if (obj16 instanceof String) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) obj16);
                                } else if (obj16 instanceof Number) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) obj16);
                                } else if (obj16 instanceof Boolean) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) obj16);
                                } else {
                                    if (obj16 instanceof JsonElement) {
                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                    }
                                    jsonObjectBuilderH7 = b0.i.h(iVar10);
                                    jsonNull7 = (JsonElement) obj16;
                                }
                                jsonObjectBuilderH7.put(str10, jsonNull7);
                            }
                            th16 = Result.exceptionOrNull-impl(obj16);
                            if (th16 != null) {
                                s0.a aVar11111112 = s0.a;
                                aVar11111112.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                aVar11111112.d(th16);
                                b0.i.k(iVar10, str10, th16);
                            }
                            iVar10 = iVar12;
                            Result.Companion companion21111116 = Result.Companion;
                            obj16 = Result.constructor-impl(ResultKt.createFailure(th));
                            if (Result.isSuccess-impl(obj16)) {
                                if (obj16 == null) {
                                    jsonObjectBuilderH7 = b0.i.h(iVar10);
                                    jsonNull7 = JsonNull.INSTANCE;
                                } else if (obj16 instanceof String) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (String) obj16);
                                } else if (obj16 instanceof Number) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Number) obj16);
                                } else if (obj16 instanceof Boolean) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar10), str10, (Boolean) obj16);
                                } else {
                                    if (obj16 instanceof JsonElement) {
                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj16);
                                    }
                                    jsonObjectBuilderH7 = b0.i.h(iVar10);
                                    jsonNull7 = (JsonElement) obj16;
                                }
                                jsonObjectBuilderH7.put(str10, jsonNull7);
                            }
                            th16 = Result.exceptionOrNull-impl(obj16);
                            if (th16 != null) {
                                s0.a aVar11111113 = s0.a;
                                aVar11111113.h("Collection of attribute " + str10 + " failed.", new Object[0]);
                                aVar11111113.d(th16);
                                b0.i.k(iVar10, str10, th16);
                            }
                            iVar10 = iVar12;
                        }
                        bundle8 = r3.u;
                        dVarF8 = b0.i.f(iVar10, "voltage", CollectionsKt.emptyList());
                        if (dVarF8 == null) {
                            iVar10.j().add(dVarF8);
                        } else {
                            Result.Companion companion21111117 = Result.Companion;
                            obj18 = Result.constructor-impl(Boxing.boxInt(bundle8.getInt("voltage", 0)));
                            th15 = Result.exceptionOrNull-impl(obj18);
                            if (th15 != null) {
                                throw th15;
                            }
                            r1 = "voltage";
                            i13 = i7;
                            iVar13 = iVar10;
                            obj17 = Result.constructor-impl(obj18);
                            r2 = r1;
                            if (Result.isSuccess-impl(obj17)) {
                                if (obj17 == null) {
                                    jsonObjectBuilderH8 = b0.i.h(iVar13);
                                    jsonNull8 = JsonNull.INSTANCE;
                                } else if (obj17 instanceof String) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) obj17);
                                } else if (obj17 instanceof Number) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) obj17);
                                } else if (obj17 instanceof Boolean) {
                                    JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) obj17);
                                } else {
                                    if (!(obj17 instanceof JsonElement)) {
                                        throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                                    }
                                    jsonObjectBuilderH8 = b0.i.h(iVar13);
                                    jsonNull8 = (JsonElement) obj17;
                                }
                                jsonObjectBuilderH8.put((String) r2, jsonNull8);
                            }
                            th17 = Result.exceptionOrNull-impl(obj17);
                            if (th17 != null) {
                                int iN111113 = ((n() + l()) * n()) % m();
                                k();
                                s0.a aVar11111114 = s0.a;
                                aVar11111114.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                                aVar11111114.d(th17);
                                b0.i.k(iVar13, r2, th17);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                } catch (Throwable th77) {
                    th = th77;
                    Result.Companion companion311 = Result.Companion;
                    obj17 = Result.constructor-impl(ResultKt.createFailure(th));
                    r2 = r3;
                    if (Result.isSuccess-impl(obj17)) {
                        if (obj17 == null) {
                            jsonObjectBuilderH8 = b0.i.h(iVar13);
                            jsonNull8 = JsonNull.INSTANCE;
                        } else if (obj17 instanceof String) {
                            JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (String) obj17);
                        } else if (obj17 instanceof Number) {
                            JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Number) obj17);
                        } else if (obj17 instanceof Boolean) {
                            JsonElementBuildersKt.put(b0.i.h(iVar13), (String) r2, (Boolean) obj17);
                        } else {
                            if (!(obj17 instanceof JsonElement)) {
                                throw new IllegalArgumentException("The following value is of an unsupported type: " + obj17);
                            }
                            jsonObjectBuilderH8 = b0.i.h(iVar13);
                            jsonNull8 = (JsonElement) obj17;
                        }
                        jsonObjectBuilderH8.put((String) r2, jsonNull8);
                    }
                    th17 = Result.exceptionOrNull-impl(obj17);
                    if (th17 != null) {
                        int iN111114 = ((n() + l()) * n()) % m();
                        k();
                        s0.a aVar11111115 = s0.a;
                        aVar11111115.h("Collection of attribute " + r2 + " failed.", new Object[0]);
                        aVar11111115.d(th17);
                        b0.i.k(iVar13, r2, th17);
                    }
                    return Unit.INSTANCE;
                }
            } catch (Throwable th78) {
                th = th78;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(@NotNull Context context) {
        super(rrdmyaixwdidvtq.a.C0013a.a.q(), null, 2, null);
        Intrinsics.checkNotNullParameter(context, "appContext");
        this.h = context;
        this.i = new b0(context, false);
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
    @Override // jq0.d
    @Nullable
    public Object f(@NotNull Continuation<? super JsonArray> continuation) {
        a aVar;
        JsonObject jsonObject;
        Bundle extras;
        int i;
        JsonArrayBuilder jsonArrayBuilder;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i2 = aVar.q;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.q = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objC = aVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = aVar.q;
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
                aVar.q = 1;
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
