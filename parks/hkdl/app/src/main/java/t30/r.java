package t30;

import android.content.Context;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.inmobile.MMEConstants;
import com.inmobile.MMEController;
import com.inmobile.MMEControllerSuspendable;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.InputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000f\u0018\u0000 72\u00020\u0001:\u000389:B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u001f\u0010\f\u001a\n \u000b*\u0004\u0018\u00010\u00040\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0012\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\"\u0010\u0014\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u000f\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u001f\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001f\u0010\r\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\u0017R\"\u0010\"\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\"\u0010\r\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010\u0017R\"\u0010&\u001a\u00020%8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010.R\u0011\u00102\u001a\u00020,8F¢\u0006\u0006\u001a\u0004\b0\u00101R\u0011\u00104\u001a\u00020,8F¢\u0006\u0006\u001a\u0004\b3\u00101R\u0011\u00106\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b5\u0010\u000f¨\u0006;"}, d2 = {"Lt30/r;", "", "<init>", "()V", "", "sessionId", "", "Lcom/disney/wdpro/payments/models/g;", "additionalParameters", "i", "(Ljava/lang/String;[Lcom/disney/wdpro/payments/models/g;)[Lcom/disney/wdpro/payments/models/g;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "r", "()Ljava/lang/String;", "SUCCESS_TAG", "o", "ERROR_TAG", "k", "tId", "s", "x", "(Ljava/lang/String;)V", "Lcom/inmobile/MMEControllerSuspendable;", "mmeController", "Lcom/inmobile/MMEControllerSuspendable;", "n", "()Lcom/inmobile/MMEControllerSuspendable;", "v", "(Lcom/inmobile/MMEControllerSuspendable;)V", "serverUrl", "q", "w", "accountGuid", "j", "t", "Lt30/s;", "logger", "Lt30/s;", "getLogger", "()Lt30/s;", "u", "(Lt30/s;)V", "", "_failedToLoad", "Z", "_sentLogs", "l", "()Z", "failedToLoad", "p", "sentLogs", "m", "getFraudTransactionId", "Companion", "a", "c", "b", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class r {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int initAttempts;
    private static int logAttempts;
    private static int updateAttempts;
    private boolean _failedToLoad;
    private boolean _sentLogs;
    public String accountGuid;
    public s logger;
    public MMEControllerSuspendable mmeController;
    public String serverUrl;
    public String tId;
    private final String TAG = r.class.getName();
    private final String SUCCESS_TAG = "device-id-data-collected";
    private final String ERROR_TAG = "device-id-error";

    /* JADX INFO: renamed from: t30.r$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J6\u0010\u000f\u001a\u00020\u000e*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J$\u0010\u0013\u001a\u00020\u000e*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J\u001c\u0010\u0015\u001a\u00020\u000e*\u00020\u00072\u0006\u0010\r\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J6\u0010\u0019\u001a\u00020\u000e*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ$\u0010\u001b\u001a\u00020\u000e*\u00020\u00172\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\u001c\u0010\u001d\u001a\u00020\u000e*\u00020\u00172\u0006\u0010\r\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u001d\u0010\u001eJ \u0010#\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0086@¢\u0006\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010'R\u0016\u0010)\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'¨\u0006*"}, d2 = {"Lt30/r$a;", "", "<init>", "()V", "", "d", "(J)J", "Lcom/inmobile/MMEControllerSuspendable;", "", "accountGuid", "", "serverKeysMessage", "applicationID", "serverUrl", "", "e", "(Lcom/inmobile/MMEControllerSuspendable;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "serverURL", "logSelectionList", "h", "(Lcom/inmobile/MMEControllerSuspendable;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "(Lcom/inmobile/MMEControllerSuspendable;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lt30/r;", "accountGUID", "f", "(Lt30/r;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "(Lt30/r;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "(Lt30/r;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "context", "Lt30/s;", "logger", "g", "(Landroid/content/Context;Lt30/s;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "updateAttempts", "I", "logAttempts", "initAttempts", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @Instrumented
    public static final class Companion {

        /* JADX INFO: renamed from: t30.r$a$a, reason: collision with other inner class name */
        @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.paymentsui.utils.DpayDeviceIdHelper$Companion", f = "DpayDeviceIdHelper.kt", i = {0, 0, 0, 0, 0, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE}, l = {74, 77}, m = "init", n = {"$this$init", "accountGUID", "serverKeysMessage", "applicationID", "serverUrl", "$this$init", "accountGUID", "serverKeysMessage", "applicationID", "serverUrl", "e"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        static final class C0074a extends ContinuationImpl {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int label;
            /* synthetic */ Object result;

            C0074a(Continuation<? super C0074a> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return Companion.this.f(null, null, null, null, null, this);
            }
        }

        /* JADX INFO: renamed from: t30.r$a$b */
        @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.paymentsui.utils.DpayDeviceIdHelper$Companion", f = "DpayDeviceIdHelper.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, 2, 2, 2, 2, 2, 2, 2, 2}, l = {127, 136, 150}, m = "newInstance", n = {"context", "logger", "instance", "metrics", "$this$newInstance_u24lambda_u240", "serverKeysMessage", "startTime", "$i$a$-apply-DpayDeviceIdHelper$Companion$newInstance$2", "context", "logger", "instance", "metrics", "$this$newInstance_u24lambda_u240", "serverKeysMessage", "startTime", "$i$a$-apply-DpayDeviceIdHelper$Companion$newInstance$2", "context", "logger", "instance", "metrics", "$this$newInstance_u24lambda_u240", "serverKeysMessage", "startTime", "$i$a$-apply-DpayDeviceIdHelper$Companion$newInstance$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "J$0", "I$0"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        static final class b extends ContinuationImpl {
            int I$0;
            long J$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            int label;
            /* synthetic */ Object result;

            b(Continuation<? super b> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return Companion.this.g(null, null, this);
            }
        }

        /* JADX INFO: renamed from: t30.r$a$c */
        @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.paymentsui.utils.DpayDeviceIdHelper$Companion", f = "DpayDeviceIdHelper.kt", i = {0, 0, 0, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE}, l = {86, 89}, m = "sendLogs", n = {"$this$sendLogs", "serverURL", "logSelectionList", "$this$sendLogs", "serverURL", "logSelectionList", "e"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        static final class c extends ContinuationImpl {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            /* synthetic */ Object result;

            c(Continuation<? super c> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return Companion.this.i(null, null, null, this);
            }
        }

        /* JADX INFO: renamed from: t30.r$a$d */
        @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.paymentsui.utils.DpayDeviceIdHelper$Companion", f = "DpayDeviceIdHelper.kt", i = {0, 0, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE}, l = {98, 101}, m = "updateList", n = {"$this$updateList", "serverUrl", "$this$updateList", "serverUrl", "e"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        static final class d extends ContinuationImpl {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            /* synthetic */ Object result;

            d(Continuation<? super d> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return Companion.this.k(null, null, this);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final long d(long j) {
            return System.currentTimeMillis() - j;
        }

        private final Object e(MMEControllerSuspendable mMEControllerSuspendable, String str, byte[] bArr, String str2, String str3, Continuation<? super Unit> continuation) {
            Object objInitiate$default = MMEControllerSuspendable.DefaultImpls.initiate$default(mMEControllerSuspendable, str, (String) null, str2, (Map) null, (String) null, bArr, str3, continuation, 26, (Object) null);
            return objInitiate$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInitiate$default : Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:29:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:34:0x00d8  */
        /* JADX WARN: Code duplicated, block: B:8:0x0016  */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0097, code lost:
        
            if (e(r0, r12, r13, r14, r15, r8) == r1) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00d2, code lost:
        
            if (f(r3, r4, r5, r6, r7, r8) == r1) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00d4, code lost:
        
            return r1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object f(r rVar, String str, byte[] bArr, String str2, String str3, Continuation<? super Unit> continuation) throws Exception {
            C0074a c0074a;
            r rVar2;
            String str4;
            byte[] bArr2;
            String str5;
            String str6;
            if (continuation instanceof C0074a) {
                c0074a = (C0074a) continuation;
                int i = c0074a.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0074a.label = i - Integer.MIN_VALUE;
                } else {
                    c0074a = new C0074a(continuation);
                }
            } else {
                c0074a = new C0074a(continuation);
            }
            C0074a c0074a2 = c0074a;
            Object obj = c0074a2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = c0074a2.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    r.initAttempts++;
                    MMEControllerSuspendable mMEControllerSuspendableN = rVar.n();
                    c0074a2.L$0 = rVar;
                    c0074a2.L$1 = str;
                    c0074a2.L$2 = bArr;
                    c0074a2.L$3 = str2;
                    c0074a2.L$4 = str3;
                    c0074a2.label = 1;
                } catch (Exception e) {
                    e = e;
                    rVar2 = rVar;
                    str4 = str;
                    bArr2 = bArr;
                    str5 = str2;
                    str6 = str3;
                    if (r.initAttempts <= 3) {
                        throw e;
                    }
                    c0074a2.L$0 = SpillingKt.nullOutSpilledVariable(rVar2);
                    c0074a2.L$1 = SpillingKt.nullOutSpilledVariable(str4);
                    c0074a2.L$2 = SpillingKt.nullOutSpilledVariable(bArr2);
                    c0074a2.L$3 = SpillingKt.nullOutSpilledVariable(str5);
                    c0074a2.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                    c0074a2.L$5 = SpillingKt.nullOutSpilledVariable(e);
                    c0074a2.label = 2;
                }
            } else if (i2 == 1) {
                String str7 = (String) c0074a2.L$4;
                String str8 = (String) c0074a2.L$3;
                byte[] bArr3 = (byte[]) c0074a2.L$2;
                String str9 = (String) c0074a2.L$1;
                r rVar3 = (r) c0074a2.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e2) {
                    e = e2;
                    str4 = str9;
                    rVar2 = rVar3;
                    str6 = str7;
                    str5 = str8;
                    bArr2 = bArr3;
                    if (r.initAttempts <= 3) {
                        throw e;
                    }
                    c0074a2.L$0 = SpillingKt.nullOutSpilledVariable(rVar2);
                    c0074a2.L$1 = SpillingKt.nullOutSpilledVariable(str4);
                    c0074a2.L$2 = SpillingKt.nullOutSpilledVariable(bArr2);
                    c0074a2.L$3 = SpillingKt.nullOutSpilledVariable(str5);
                    c0074a2.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                    c0074a2.L$5 = SpillingKt.nullOutSpilledVariable(e);
                    c0074a2.label = 2;
                }
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        private final Object h(MMEControllerSuspendable mMEControllerSuspendable, String str, String str2, Continuation<? super Unit> continuation) {
            Object objSendLogs$default = MMEControllerSuspendable.DefaultImpls.sendLogs$default(mMEControllerSuspendable, str, (List) null, (Map) null, str2, (Map) null, (MMEConstants.MLEventType) null, continuation, 54, (Object) null);
            return objSendLogs$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSendLogs$default : Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x007b, code lost:
        
            if (r6 == r1) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x00ab, code lost:
        
            if (r6.i(r7, r2, r4, r0) == r1) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x00ad, code lost:
        
            return r1;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v16 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object i(r rVar, String str, String str2, Continuation<? super Unit> continuation) throws Exception {
            c cVar;
            if (continuation instanceof c) {
                cVar = (c) continuation;
                int i = cVar.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    cVar.label = i - Integer.MIN_VALUE;
                } else {
                    cVar = new c(continuation);
                }
            } else {
                cVar = new c(continuation);
            }
            Object obj = cVar.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = cVar.label;
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        str2 = (String) cVar.L$2;
                        str = (String) cVar.L$1;
                        rVar = (r) cVar.L$0;
                        ResultKt.throwOnFailure(obj);
                        this = this;
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                r.logAttempts++;
                MMEControllerSuspendable mMEControllerSuspendableN = rVar.n();
                cVar.L$0 = rVar;
                cVar.L$1 = SpillingKt.nullOutSpilledVariable(str);
                cVar.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                cVar.label = 1;
                Object objH = h(mMEControllerSuspendableN, str, str2, cVar);
                this = objH;
            } catch (Exception e) {
                if (r.logAttempts > 3) {
                    throw e;
                }
                String strQ = rVar.q();
                String strM = rVar.m();
                cVar.L$0 = SpillingKt.nullOutSpilledVariable(rVar);
                cVar.L$1 = SpillingKt.nullOutSpilledVariable(str);
                cVar.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                cVar.L$3 = SpillingKt.nullOutSpilledVariable(e);
                cVar.label = 2;
            }
            return Unit.INSTANCE;
        }

        private final Object j(MMEControllerSuspendable mMEControllerSuspendable, String str, Continuation<? super Unit> continuation) {
            Object objRequestListUpdate$default = MMEControllerSuspendable.DefaultImpls.requestListUpdate$default(mMEControllerSuspendable, str, CollectionsKt.listOf(new String[]{"ROOT_SIG", "LOG_CONFIG", "MW_SIG"}), (String) null, continuation, 4, (Object) null);
            return objRequestListUpdate$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRequestListUpdate$default : Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0068, code lost:
        
            if (r5 == r1) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x008a, code lost:
        
            if (r5.k(r6, r7, r0) == r1) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x008c, code lost:
        
            return r1;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v14 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object k(r rVar, String str, Continuation<? super Unit> continuation) throws Exception {
            d dVar;
            if (continuation instanceof d) {
                dVar = (d) continuation;
                int i = dVar.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    dVar.label = i - Integer.MIN_VALUE;
                } else {
                    dVar = new d(continuation);
                }
            } else {
                dVar = new d(continuation);
            }
            Object obj = dVar.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = dVar.label;
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        str = (String) dVar.L$1;
                        rVar = (r) dVar.L$0;
                        ResultKt.throwOnFailure(obj);
                        this = this;
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                r.updateAttempts++;
                MMEControllerSuspendable mMEControllerSuspendableN = rVar.n();
                dVar.L$0 = rVar;
                dVar.L$1 = str;
                dVar.label = 1;
                Object objJ = j(mMEControllerSuspendableN, str, dVar);
                this = objJ;
            } catch (Exception e) {
                if (r.updateAttempts > 3) {
                    throw e;
                }
                dVar.L$0 = SpillingKt.nullOutSpilledVariable(rVar);
                dVar.L$1 = SpillingKt.nullOutSpilledVariable(str);
                dVar.L$2 = SpillingKt.nullOutSpilledVariable(e);
                dVar.label = 2;
            }
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:54:0x01cf  */
        /* JADX WARN: Code duplicated, block: B:77:0x029e  */
        /* JADX WARN: Code duplicated, block: B:8:0x001c  */
        public final Object g(Context context, s sVar, Continuation<? super r> continuation) {
            b bVar;
            s sVar2;
            r rVar;
            Context context2;
            DpayDeviceIdPerfMetric dpayDeviceIdPerfMetric;
            r rVar2;
            byte[] bArr;
            r rVar3;
            long j;
            int i;
            String str;
            Companion companion;
            Context context3;
            String str2;
            Context context4;
            String strQ;
            long j2;
            int i2;
            r rVar4;
            DpayDeviceIdPerfMetric dpayDeviceIdPerfMetric2;
            long j3;
            Companion companion2;
            String strQ2;
            String strM;
            long j4;
            int i3;
            if (continuation instanceof b) {
                bVar = (b) continuation;
                int i4 = bVar.label;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    bVar.label = i4 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(continuation);
                }
            } else {
                bVar = new b(continuation);
            }
            b bVar2 = bVar;
            Object obj = bVar2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i5 = bVar2.label;
            String str3 = ", ";
            if (i5 == 0) {
                ResultKt.throwOnFailure(obj);
                r rVar5 = new r();
                DpayDeviceIdPerfMetric dpayDeviceIdPerfMetric3 = new DpayDeviceIdPerfMetric(0L, 0L, 0L, 7, null);
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    rVar5.u(sVar);
                    context2 = context;
                    rVar5.v(MMEController.Companion.getInstanceSuspendable(context2));
                    e eVar = e.INSTANCE;
                    String strH = eVar.x().h();
                    String str4 = "";
                    if (strH == null) {
                        strH = "";
                    }
                    rVar5.t(strH);
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    rVar5.x(string);
                    String strJ = eVar.x().j();
                    if (strJ != null) {
                        str4 = strJ;
                    }
                    rVar5.w(str4);
                    InputStream inputStreamOpenRawResource = context2.getResources().openRawResource(pm.i.server_keys_message_hosted);
                    try {
                        Intrinsics.checkNotNull(inputStreamOpenRawResource);
                        byte[] bytes = ByteStreamsKt.readBytes(inputStreamOpenRawResource);
                        CloseableKt.closeFinally(inputStreamOpenRawResource, (Throwable) null);
                        LogInstrumentation.d(rVar5.getTAG(), "Initializing, Transaction Id = " + rVar5.m());
                        Companion companion3 = r.INSTANCE;
                        String strJ2 = rVar5.j();
                        String strI = eVar.x().i();
                        String strQ3 = rVar5.q();
                        bVar2.L$0 = SpillingKt.nullOutSpilledVariable(context2);
                        bVar2.L$1 = sVar;
                        bVar2.L$2 = rVar5;
                        bVar2.L$3 = dpayDeviceIdPerfMetric3;
                        bVar2.L$4 = rVar5;
                        bVar2.L$5 = rVar5;
                        bVar2.L$6 = SpillingKt.nullOutSpilledVariable(bytes);
                        bVar2.J$0 = jCurrentTimeMillis;
                        bVar2.I$0 = 0;
                        bVar2.label = 1;
                        if (companion3.f(rVar5, strJ2, bytes, strI, strQ3, bVar2) != coroutine_suspended) {
                            dpayDeviceIdPerfMetric = dpayDeviceIdPerfMetric3;
                            rVar2 = rVar5;
                            bArr = bytes;
                            rVar3 = rVar2;
                            j = jCurrentTimeMillis;
                            sVar2 = sVar;
                            rVar = rVar3;
                            i = 0;
                            companion = r.INSTANCE;
                            context3 = context2;
                            str2 = ", ";
                            dpayDeviceIdPerfMetric.a(companion.d(j));
                            strQ = rVar3.q();
                            bVar2.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                            bVar2.L$1 = sVar2;
                            bVar2.L$2 = rVar;
                            bVar2.L$3 = dpayDeviceIdPerfMetric;
                            bVar2.L$4 = rVar2;
                            bVar2.L$5 = rVar3;
                            bVar2.L$6 = SpillingKt.nullOutSpilledVariable(bArr);
                            bVar2.J$0 = j;
                            bVar2.I$0 = i;
                            bVar2.label = 2;
                            if (companion.k(rVar3, strQ, bVar2) != coroutine_suspended) {
                                context4 = context3;
                                String tag = rVar3.getTAG();
                                String strM2 = rVar3.m();
                                i3 = i;
                                StringBuilder sb = new StringBuilder();
                                j2 = j;
                                sb.append("List Updated, Transaction Id = ");
                                sb.append(strM2);
                                LogInstrumentation.d(tag, sb.toString());
                                i2 = i3;
                                str = str2;
                                byte[] bArr2 = bArr;
                                rVar4 = rVar3;
                                dpayDeviceIdPerfMetric2 = dpayDeviceIdPerfMetric;
                                j3 = j2;
                                companion2 = r.INSTANCE;
                                Context context5 = context4;
                                dpayDeviceIdPerfMetric2.c(companion2.d(j3));
                                strQ2 = rVar4.q();
                                strM = rVar4.m();
                                bVar2.L$0 = SpillingKt.nullOutSpilledVariable(context5);
                                bVar2.L$1 = sVar2;
                                bVar2.L$2 = rVar;
                                bVar2.L$3 = dpayDeviceIdPerfMetric2;
                                bVar2.L$4 = rVar2;
                                bVar2.L$5 = rVar4;
                                bVar2.L$6 = SpillingKt.nullOutSpilledVariable(bArr2);
                                bVar2.J$0 = j3;
                                bVar2.I$0 = i2;
                                bVar2.label = 3;
                                if (companion2.i(rVar4, strQ2, strM, bVar2) != coroutine_suspended) {
                                    j4 = j3;
                                    dpayDeviceIdPerfMetric2.b(r.INSTANCE.d(j4));
                                    rVar4._sentLogs = true;
                                    sVar2.y(rVar4.getSUCCESS_TAG(), 4, new DpayLogMessage(null, rVar4.m(), dpayDeviceIdPerfMetric2, null, 9, null));
                                    return rVar;
                                }
                            }
                        }
                        return coroutine_suspended;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            try {
                                CloseableKt.closeFinally(inputStreamOpenRawResource, th);
                                throw th2;
                            } catch (Exception e) {
                                e = e;
                                sVar2 = sVar;
                                rVar = rVar5;
                                rVar._failedToLoad = true;
                                LogInstrumentation.e(rVar.getTAG(), "General Exception, error = " + e.getMessage() + str3 + e.getCause());
                                sVar2.o(rVar.getERROR_TAG(), 2, "General Exception, error = " + e.getMessage() + str3 + e.getCause());
                                return rVar;
                            }
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } else {
                if (i5 == 1) {
                    i = bVar2.I$0;
                    j = bVar2.J$0;
                    bArr = (byte[]) bVar2.L$6;
                    rVar3 = (r) bVar2.L$5;
                    rVar2 = (r) bVar2.L$4;
                    dpayDeviceIdPerfMetric = (DpayDeviceIdPerfMetric) bVar2.L$3;
                    rVar = (r) bVar2.L$2;
                    sVar2 = (s) bVar2.L$1;
                    context2 = (Context) bVar2.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        try {
                            companion = r.INSTANCE;
                            context3 = context2;
                            str2 = ", ";
                            try {
                                dpayDeviceIdPerfMetric.a(companion.d(j));
                                try {
                                    strQ = rVar3.q();
                                    bVar2.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                                    bVar2.L$1 = sVar2;
                                    bVar2.L$2 = rVar;
                                    bVar2.L$3 = dpayDeviceIdPerfMetric;
                                    bVar2.L$4 = rVar2;
                                    bVar2.L$5 = rVar3;
                                    bVar2.L$6 = SpillingKt.nullOutSpilledVariable(bArr);
                                    bVar2.J$0 = j;
                                    bVar2.I$0 = i;
                                    bVar2.label = 2;
                                    if (companion.k(rVar3, strQ, bVar2) != coroutine_suspended) {
                                        context4 = context3;
                                        String tag2 = rVar3.getTAG();
                                        String strM3 = rVar3.m();
                                        i3 = i;
                                        StringBuilder sb2 = new StringBuilder();
                                        j2 = j;
                                        sb2.append("List Updated, Transaction Id = ");
                                        sb2.append(strM3);
                                        LogInstrumentation.d(tag2, sb2.toString());
                                        i2 = i3;
                                        str = str2;
                                        byte[] bArr3 = bArr;
                                        rVar4 = rVar3;
                                        dpayDeviceIdPerfMetric2 = dpayDeviceIdPerfMetric;
                                        j3 = j2;
                                        companion2 = r.INSTANCE;
                                        Context context6 = context4;
                                        dpayDeviceIdPerfMetric2.c(companion2.d(j3));
                                        strQ2 = rVar4.q();
                                        strM = rVar4.m();
                                        bVar2.L$0 = SpillingKt.nullOutSpilledVariable(context6);
                                        bVar2.L$1 = sVar2;
                                        bVar2.L$2 = rVar;
                                        bVar2.L$3 = dpayDeviceIdPerfMetric2;
                                        bVar2.L$4 = rVar2;
                                        bVar2.L$5 = rVar4;
                                        bVar2.L$6 = SpillingKt.nullOutSpilledVariable(bArr3);
                                        bVar2.J$0 = j3;
                                        bVar2.I$0 = i2;
                                        bVar2.label = 3;
                                        if (companion2.i(rVar4, strQ2, strM, bVar2) != coroutine_suspended) {
                                            j4 = j3;
                                            dpayDeviceIdPerfMetric2.b(r.INSTANCE.d(j4));
                                            rVar4._sentLogs = true;
                                            sVar2.y(rVar4.getSUCCESS_TAG(), 4, new DpayLogMessage(null, rVar4.m(), dpayDeviceIdPerfMetric2, null, 9, null));
                                            return rVar;
                                        }
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    context4 = context3;
                                    String tag3 = rVar3.getTAG();
                                    Exception exc = e;
                                    String message = exc.getMessage();
                                    int i6 = i;
                                    Throwable cause = exc.getCause();
                                    j2 = j;
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append("Update List Exception, error = ");
                                    sb3.append(message);
                                    str = str2;
                                    sb3.append(str);
                                    sb3.append(cause);
                                    LogInstrumentation.d(tag3, sb3.toString());
                                    sVar2.o(rVar.getERROR_TAG(), 2, "Update List Exception, error = " + exc.getMessage() + str + exc.getCause());
                                    i2 = i6;
                                    byte[] bArr4 = bArr;
                                    rVar4 = rVar3;
                                    dpayDeviceIdPerfMetric2 = dpayDeviceIdPerfMetric;
                                    j3 = j2;
                                    companion2 = r.INSTANCE;
                                    Context context7 = context4;
                                    dpayDeviceIdPerfMetric2.c(companion2.d(j3));
                                    strQ2 = rVar4.q();
                                    strM = rVar4.m();
                                    bVar2.L$0 = SpillingKt.nullOutSpilledVariable(context7);
                                    bVar2.L$1 = sVar2;
                                    bVar2.L$2 = rVar;
                                    bVar2.L$3 = dpayDeviceIdPerfMetric2;
                                    bVar2.L$4 = rVar2;
                                    bVar2.L$5 = rVar4;
                                    bVar2.L$6 = SpillingKt.nullOutSpilledVariable(bArr4);
                                    bVar2.J$0 = j3;
                                    bVar2.I$0 = i2;
                                    bVar2.label = 3;
                                    if (companion2.i(rVar4, strQ2, strM, bVar2) != coroutine_suspended) {
                                        j4 = j3;
                                        dpayDeviceIdPerfMetric2.b(r.INSTANCE.d(j4));
                                        rVar4._sentLogs = true;
                                        sVar2.y(rVar4.getSUCCESS_TAG(), 4, new DpayLogMessage(null, rVar4.m(), dpayDeviceIdPerfMetric2, null, 9, null));
                                        return rVar;
                                    }
                                    return coroutine_suspended;
                                }
                                return coroutine_suspended;
                            } catch (Exception e4) {
                                e = e4;
                                str = str2;
                                str3 = str;
                                rVar._failedToLoad = true;
                                LogInstrumentation.e(rVar.getTAG(), "General Exception, error = " + e.getMessage() + str3 + e.getCause());
                                sVar2.o(rVar.getERROR_TAG(), 2, "General Exception, error = " + e.getMessage() + str3 + e.getCause());
                                return rVar;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            str = ", ";
                            str3 = str;
                            rVar._failedToLoad = true;
                            LogInstrumentation.e(rVar.getTAG(), "General Exception, error = " + e.getMessage() + str3 + e.getCause());
                            sVar2.o(rVar.getERROR_TAG(), 2, "General Exception, error = " + e.getMessage() + str3 + e.getCause());
                            return rVar;
                        }
                    } catch (Exception e6) {
                        e = e6;
                        str3 = ", ";
                        rVar._failedToLoad = true;
                        LogInstrumentation.e(rVar.getTAG(), "General Exception, error = " + e.getMessage() + str3 + e.getCause());
                        sVar2.o(rVar.getERROR_TAG(), 2, "General Exception, error = " + e.getMessage() + str3 + e.getCause());
                        return rVar;
                    }
                }
                if (i5 != 2) {
                    if (i5 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j4 = bVar2.J$0;
                    rVar4 = (r) bVar2.L$5;
                    dpayDeviceIdPerfMetric2 = (DpayDeviceIdPerfMetric) bVar2.L$3;
                    r rVar6 = (r) bVar2.L$2;
                    s sVar3 = (s) bVar2.L$1;
                    try {
                        ResultKt.throwOnFailure(obj);
                        rVar = rVar6;
                        sVar2 = sVar3;
                        dpayDeviceIdPerfMetric2.b(r.INSTANCE.d(j4));
                        rVar4._sentLogs = true;
                        sVar2.y(rVar4.getSUCCESS_TAG(), 4, new DpayLogMessage(null, rVar4.m(), dpayDeviceIdPerfMetric2, null, 9, null));
                        return rVar;
                    } catch (Exception e7) {
                        e = e7;
                        rVar = rVar6;
                        sVar2 = sVar3;
                        str = ", ";
                        LogInstrumentation.d(rVar4.getTAG(), "Send Longs Exception, error = " + e.getMessage() + str + e.getCause());
                        sVar2.o(rVar.getERROR_TAG(), 2, "Send Longs Exception, error = " + e.getMessage() + str + e.getCause());
                        rVar._failedToLoad = true;
                        return rVar;
                    }
                }
                i = bVar2.I$0;
                j = bVar2.J$0;
                bArr = (byte[]) bVar2.L$6;
                rVar3 = (r) bVar2.L$5;
                rVar2 = (r) bVar2.L$4;
                dpayDeviceIdPerfMetric = (DpayDeviceIdPerfMetric) bVar2.L$3;
                rVar = (r) bVar2.L$2;
                sVar2 = (s) bVar2.L$1;
                context4 = (Context) bVar2.L$0;
                try {
                    try {
                        ResultKt.throwOnFailure(obj);
                        str2 = ", ";
                        try {
                            String tag4 = rVar3.getTAG();
                            String strM4 = rVar3.m();
                            i3 = i;
                            try {
                                StringBuilder sb4 = new StringBuilder();
                                j2 = j;
                                try {
                                    sb4.append("List Updated, Transaction Id = ");
                                    sb4.append(strM4);
                                    LogInstrumentation.d(tag4, sb4.toString());
                                    i2 = i3;
                                    str = str2;
                                } catch (Exception e8) {
                                    e = e8;
                                    i = i3;
                                    j = j2;
                                    String tag5 = rVar3.getTAG();
                                    Exception exc2 = e;
                                    String message2 = exc2.getMessage();
                                    int i7 = i;
                                    Throwable cause2 = exc2.getCause();
                                    j2 = j;
                                    StringBuilder sb5 = new StringBuilder();
                                    sb5.append("Update List Exception, error = ");
                                    sb5.append(message2);
                                    str = str2;
                                    try {
                                        sb5.append(str);
                                        sb5.append(cause2);
                                        LogInstrumentation.d(tag5, sb5.toString());
                                        sVar2.o(rVar.getERROR_TAG(), 2, "Update List Exception, error = " + exc2.getMessage() + str + exc2.getCause());
                                        i2 = i7;
                                    } catch (Exception e9) {
                                        e = e9;
                                        str3 = str;
                                        rVar._failedToLoad = true;
                                        LogInstrumentation.e(rVar.getTAG(), "General Exception, error = " + e.getMessage() + str3 + e.getCause());
                                        sVar2.o(rVar.getERROR_TAG(), 2, "General Exception, error = " + e.getMessage() + str3 + e.getCause());
                                        return rVar;
                                    }
                                }
                            } catch (Exception e11) {
                                e = e11;
                                i = i3;
                            }
                        } catch (Exception e12) {
                            e = e12;
                        }
                    } catch (Exception e13) {
                        e = e13;
                        str2 = ", ";
                        String tag6 = rVar3.getTAG();
                        Exception exc3 = e;
                        String message3 = exc3.getMessage();
                        int i8 = i;
                        Throwable cause3 = exc3.getCause();
                        j2 = j;
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append("Update List Exception, error = ");
                        sb6.append(message3);
                        str = str2;
                        sb6.append(str);
                        sb6.append(cause3);
                        LogInstrumentation.d(tag6, sb6.toString());
                        sVar2.o(rVar.getERROR_TAG(), 2, "Update List Exception, error = " + exc3.getMessage() + str + exc3.getCause());
                        i2 = i8;
                        byte[] bArr5 = bArr;
                        rVar4 = rVar3;
                        dpayDeviceIdPerfMetric2 = dpayDeviceIdPerfMetric;
                        j3 = j2;
                        companion2 = r.INSTANCE;
                        Context context8 = context4;
                        dpayDeviceIdPerfMetric2.c(companion2.d(j3));
                        strQ2 = rVar4.q();
                        strM = rVar4.m();
                        bVar2.L$0 = SpillingKt.nullOutSpilledVariable(context8);
                        bVar2.L$1 = sVar2;
                        bVar2.L$2 = rVar;
                        bVar2.L$3 = dpayDeviceIdPerfMetric2;
                        bVar2.L$4 = rVar2;
                        bVar2.L$5 = rVar4;
                        bVar2.L$6 = SpillingKt.nullOutSpilledVariable(bArr5);
                        bVar2.J$0 = j3;
                        bVar2.I$0 = i2;
                        bVar2.label = 3;
                        if (companion2.i(rVar4, strQ2, strM, bVar2) != coroutine_suspended) {
                            j4 = j3;
                            dpayDeviceIdPerfMetric2.b(r.INSTANCE.d(j4));
                            rVar4._sentLogs = true;
                            sVar2.y(rVar4.getSUCCESS_TAG(), 4, new DpayLogMessage(null, rVar4.m(), dpayDeviceIdPerfMetric2, null, 9, null));
                            return rVar;
                        }
                        return coroutine_suspended;
                    }
                    strQ2 = rVar4.q();
                    strM = rVar4.m();
                    bVar2.L$0 = SpillingKt.nullOutSpilledVariable(context8);
                    bVar2.L$1 = sVar2;
                    bVar2.L$2 = rVar;
                    bVar2.L$3 = dpayDeviceIdPerfMetric2;
                    bVar2.L$4 = rVar2;
                    bVar2.L$5 = rVar4;
                    bVar2.L$6 = SpillingKt.nullOutSpilledVariable(bArr5);
                    bVar2.J$0 = j3;
                    bVar2.I$0 = i2;
                    bVar2.label = 3;
                    if (companion2.i(rVar4, strQ2, strM, bVar2) != coroutine_suspended) {
                        j4 = j3;
                        dpayDeviceIdPerfMetric2.b(r.INSTANCE.d(j4));
                        rVar4._sentLogs = true;
                        sVar2.y(rVar4.getSUCCESS_TAG(), 4, new DpayLogMessage(null, rVar4.m(), dpayDeviceIdPerfMetric2, null, 9, null));
                        return rVar;
                    }
                    return coroutine_suspended;
                } catch (Exception e14) {
                    e = e14;
                    LogInstrumentation.d(rVar4.getTAG(), "Send Longs Exception, error = " + e.getMessage() + str + e.getCause());
                    sVar2.o(rVar.getERROR_TAG(), 2, "Send Longs Exception, error = " + e.getMessage() + str + e.getCause());
                    rVar._failedToLoad = true;
                    return rVar;
                }
                byte[] bArr6 = bArr;
                rVar4 = rVar3;
                dpayDeviceIdPerfMetric2 = dpayDeviceIdPerfMetric;
                j3 = j2;
                companion2 = r.INSTANCE;
                Context context9 = context4;
                dpayDeviceIdPerfMetric2.c(companion2.d(j3));
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: t30.r$b, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017¨\u0006\u001c"}, d2 = {"Lt30/r$b;", "Ljava/io/Serializable;", "", "ready", "sent", "update", "<init>", "(JJJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getReady", "()J", "a", "(J)V", "getSent", "b", "getUpdate", "c", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DpayDeviceIdPerfMetric implements Serializable {
        private long ready;
        private long sent;
        private long update;

        public DpayDeviceIdPerfMetric() {
            this(0L, 0L, 0L, 7, null);
        }

        public final void a(long j) {
            this.ready = j;
        }

        public final void b(long j) {
            this.sent = j;
        }

        public final void c(long j) {
            this.update = j;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DpayDeviceIdPerfMetric)) {
                return false;
            }
            DpayDeviceIdPerfMetric dpayDeviceIdPerfMetric = (DpayDeviceIdPerfMetric) other;
            return this.ready == dpayDeviceIdPerfMetric.ready && this.sent == dpayDeviceIdPerfMetric.sent && this.update == dpayDeviceIdPerfMetric.update;
        }

        public int hashCode() {
            return (((Long.hashCode(this.ready) * 31) + Long.hashCode(this.sent)) * 31) + Long.hashCode(this.update);
        }

        public String toString() {
            return "DpayDeviceIdPerfMetric(ready=" + this.ready + ", sent=" + this.sent + ", update=" + this.update + ")";
        }

        public DpayDeviceIdPerfMetric(long j, long j2, long j3) {
            this.ready = j;
            this.sent = j2;
            this.update = j3;
        }

        public /* synthetic */ DpayDeviceIdPerfMetric(long j, long j2, long j3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? 0L : j2, (i & 4) != 0 ? 0L : j3);
        }
    }

    public final com.disney.wdpro.payments.models.g[] i(String sessionId, com.disney.wdpro.payments.models.g[] additionalParameters) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(additionalParameters, "additionalParameters");
        LogInstrumentation.d(this.TAG, "Creating Fraud Group, Transaction Id = " + m());
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(new com.disney.wdpro.payments.models.g("device_intelligence_info", MapsKt.mapOf(new Pair[]{new Pair("device_transaction_id", m()), new Pair("session_id", sessionId)})));
        spreadBuilder.addSpread(additionalParameters);
        return (com.disney.wdpro.payments.models.g[]) spreadBuilder.toArray(new com.disney.wdpro.payments.models.g[spreadBuilder.size()]);
    }

    public final String j() {
        String str = this.accountGuid;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("accountGuid");
        return null;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getERROR_TAG() {
        return this.ERROR_TAG;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean get_failedToLoad() {
        return this._failedToLoad;
    }

    public final String m() {
        return s();
    }

    public final MMEControllerSuspendable n() {
        MMEControllerSuspendable mMEControllerSuspendable = this.mmeController;
        if (mMEControllerSuspendable != null) {
            return mMEControllerSuspendable;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mmeController");
        return null;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getSUCCESS_TAG() {
        return this.SUCCESS_TAG;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean get_sentLogs() {
        return this._sentLogs;
    }

    public final String q() {
        String str = this.serverUrl;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("serverUrl");
        return null;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getTAG() {
        return this.TAG;
    }

    public final String s() {
        String str = this.tId;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tId");
        return null;
    }

    public final void t(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accountGuid = str;
    }

    public final void u(s sVar) {
        Intrinsics.checkNotNullParameter(sVar, "<set-?>");
        this.logger = sVar;
    }

    public final void v(MMEControllerSuspendable mMEControllerSuspendable) {
        Intrinsics.checkNotNullParameter(mMEControllerSuspendable, "<set-?>");
        this.mmeController = mMEControllerSuspendable;
    }

    public final void w(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.serverUrl = str;
    }

    public final void x(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tId = str;
    }

    /* JADX INFO: renamed from: t30.r$c, reason: from toString */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u0018R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u0018R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lt30/r$c;", "Ljava/io/Serializable;", "", "error", "deviceTid", "Lt30/r$b;", "perfMs", "", "providedFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lt30/r$b;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getError", "setError", "(Ljava/lang/String;)V", "getDeviceTid", "setDeviceTid", "Lt30/r$b;", "getPerfMs", "()Lt30/r$b;", "setPerfMs", "(Lt30/r$b;)V", "Ljava/util/List;", "getProvidedFields", "()Ljava/util/List;", "setProvidedFields", "(Ljava/util/List;)V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DpayLogMessage implements Serializable {
        private String deviceTid;
        private String error;
        private DpayDeviceIdPerfMetric perfMs;
        private List<String> providedFields;

        public DpayLogMessage(String str, String str2, DpayDeviceIdPerfMetric dpayDeviceIdPerfMetric, List<String> list) {
            this.error = str;
            this.deviceTid = str2;
            this.perfMs = dpayDeviceIdPerfMetric;
            this.providedFields = list;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DpayLogMessage)) {
                return false;
            }
            DpayLogMessage dpayLogMessage = (DpayLogMessage) other;
            return Intrinsics.areEqual(this.error, dpayLogMessage.error) && Intrinsics.areEqual(this.deviceTid, dpayLogMessage.deviceTid) && Intrinsics.areEqual(this.perfMs, dpayLogMessage.perfMs) && Intrinsics.areEqual(this.providedFields, dpayLogMessage.providedFields);
        }

        public int hashCode() {
            String str = this.error;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.deviceTid;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            DpayDeviceIdPerfMetric dpayDeviceIdPerfMetric = this.perfMs;
            int iHashCode3 = (iHashCode2 + (dpayDeviceIdPerfMetric == null ? 0 : dpayDeviceIdPerfMetric.hashCode())) * 31;
            List<String> list = this.providedFields;
            return iHashCode3 + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            return "DpayLogMessage(error=" + this.error + ", deviceTid=" + this.deviceTid + ", perfMs=" + this.perfMs + ", providedFields=" + this.providedFields + ")";
        }

        public /* synthetic */ DpayLogMessage(String str, String str2, DpayDeviceIdPerfMetric dpayDeviceIdPerfMetric, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : dpayDeviceIdPerfMetric, (i & 8) != 0 ? null : list);
        }
    }
}
