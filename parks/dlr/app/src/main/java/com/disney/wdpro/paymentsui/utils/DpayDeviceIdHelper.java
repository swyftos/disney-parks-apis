package com.disney.wdpro.paymentsui.utils;

import android.content.Context;
import com.disney.wdpro.i;
import com.disney.wdpro.payments.models.FraudParameter;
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
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 32\u00020\u0001:\u0003345B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010-\u001a\n\u0012\u0006\b\u0001\u0012\u00020/0.2\u0006\u00100\u001a\u00020\u00052\u000e\u00101\u001a\n\u0012\u0006\b\u0001\u0012\u00020/0.¢\u0006\u0002\u00102R\u0019\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u001a\u0010\r\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\b\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\u0010R\u001a\u0010\u001a\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\b\"\u0004\b\u001c\u0010\u0010R\u001a\u0010\u001d\u001a\u00020\u001eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010%\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u000e\u0010(\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010)\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b*\u0010'R\u0011\u0010+\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b,\u0010\b¨\u00066"}, d2 = {"Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "SUCCESS_TAG", "getSUCCESS_TAG", "ERROR_TAG", "getERROR_TAG", "tId", "getTId", "setTId", "(Ljava/lang/String;)V", "mmeController", "Lcom/inmobile/MMEControllerSuspendable;", "getMmeController", "()Lcom/inmobile/MMEControllerSuspendable;", "setMmeController", "(Lcom/inmobile/MMEControllerSuspendable;)V", "serverUrl", "getServerUrl", "setServerUrl", "accountGuid", "getAccountGuid", "setAccountGuid", "logger", "Lcom/disney/wdpro/paymentsui/utils/DpayErrorLogger;", "getLogger", "()Lcom/disney/wdpro/paymentsui/utils/DpayErrorLogger;", "setLogger", "(Lcom/disney/wdpro/paymentsui/utils/DpayErrorLogger;)V", "_failedToLoad", "", "failedToLoad", "getFailedToLoad", "()Z", "_sentLogs", "sentLogs", "getSentLogs", "getFraudTransactionId", "getGetFraudTransactionId", "appendDeviceFraudParameter", "", "Lcom/disney/wdpro/payments/models/FraudParameter;", "sessionId", "additionalParameters", "(Ljava/lang/String;[Lcom/disney/wdpro/payments/models/FraudParameter;)[Lcom/disney/wdpro/payments/models/FraudParameter;", "Companion", "DpayLogMessage", "DpayDeviceIdPerfMetric", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class DpayDeviceIdHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static int initAttempts;
    private static int logAttempts;
    private static int updateAttempts;
    private boolean _failedToLoad;
    private boolean _sentLogs;
    public String accountGuid;
    public DpayErrorLogger logger;
    public MMEControllerSuspendable mmeController;
    public String serverUrl;
    public String tId;
    private final String TAG = DpayDeviceIdHelper.class.getName();

    @NotNull
    private final String SUCCESS_TAG = "device-id-data-collected";

    @NotNull
    private final String ERROR_TAG = "device-id-error";

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\b\u001a\u00020\t*\u00020\tH\u0002J4\u0010\n\u001a\u00020\u000b*\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010\u0013J\"\u0010\u0014\u001a\u00020\u000b*\u00020\f2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010\u0017J\u001a\u0010\u0018\u001a\u00020\u000b*\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010\u0019J4\u0010\n\u001a\u00020\u000b*\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010\u001cJ\"\u0010\u0014\u001a\u00020\u000b*\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010\u001dJ\u001a\u0010\u0018\u001a\u00020\u000b*\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0086@¢\u0006\u0002\u0010$R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper$Companion;", "", "<init>", "()V", "updateAttempts", "", "logAttempts", "initAttempts", "getTimeDiffFromNow", "", "init", "", "Lcom/inmobile/MMEControllerSuspendable;", "accountGuid", "", "serverKeysMessage", "", "applicationID", "serverUrl", "(Lcom/inmobile/MMEControllerSuspendable;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendLogs", "serverURL", "logSelectionList", "(Lcom/inmobile/MMEControllerSuspendable;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateList", "(Lcom/inmobile/MMEControllerSuspendable;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper;", "accountGUID", "(Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "newInstance", "context", "Landroid/content/Context;", "logger", "Lcom/disney/wdpro/paymentsui/utils/DpayErrorLogger;", "(Landroid/content/Context;Lcom/disney/wdpro/paymentsui/utils/DpayErrorLogger;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Instrumented
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final long getTimeDiffFromNow(long j) {
            return System.currentTimeMillis() - j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object init(MMEControllerSuspendable mMEControllerSuspendable, String str, byte[] bArr, String str2, String str3, Continuation<? super Unit> continuation) {
            Object objInitiate$default = MMEControllerSuspendable.DefaultImpls.initiate$default(mMEControllerSuspendable, str, (String) null, str2, (Map) null, (String) null, bArr, str3, continuation, 26, (Object) null);
            return objInitiate$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInitiate$default : Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object sendLogs(MMEControllerSuspendable mMEControllerSuspendable, String str, String str2, Continuation<? super Unit> continuation) {
            Object objSendLogs$default = MMEControllerSuspendable.DefaultImpls.sendLogs$default(mMEControllerSuspendable, str, (List) null, (Map) null, str2, (Map) null, (MMEConstants.MLEventType) null, continuation, 54, (Object) null);
            return objSendLogs$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSendLogs$default : Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object updateList(MMEControllerSuspendable mMEControllerSuspendable, String str, Continuation<? super Unit> continuation) {
            Object objRequestListUpdate$default = MMEControllerSuspendable.DefaultImpls.requestListUpdate$default(mMEControllerSuspendable, str, CollectionsKt.listOf(new String[]{"ROOT_SIG", "LOG_CONFIG", "MW_SIG"}), (String) null, continuation, 4, (Object) null);
            return objRequestListUpdate$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRequestListUpdate$default : Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:54:0x01cf  */
        /* JADX WARN: Code duplicated, block: B:77:0x029e  */
        /* JADX WARN: Code duplicated, block: B:8:0x001c  */
        @Nullable
        public final Object newInstance(@NotNull Context context, @NotNull DpayErrorLogger dpayErrorLogger, @NotNull Continuation<? super DpayDeviceIdHelper> continuation) {
            DpayDeviceIdHelper$Companion$newInstance$1 dpayDeviceIdHelper$Companion$newInstance$1;
            DpayErrorLogger dpayErrorLogger2;
            DpayDeviceIdHelper dpayDeviceIdHelper;
            Context context2;
            DpayDeviceIdPerfMetric dpayDeviceIdPerfMetric;
            DpayDeviceIdHelper dpayDeviceIdHelper2;
            byte[] bArr;
            DpayDeviceIdHelper dpayDeviceIdHelper3;
            long j;
            int i;
            String str;
            Companion companion;
            Context context3;
            String str2;
            Context context4;
            String serverUrl;
            long j2;
            int i2;
            DpayDeviceIdHelper dpayDeviceIdHelper4;
            DpayDeviceIdPerfMetric dpayDeviceIdPerfMetric2;
            long j3;
            Companion companion2;
            String serverUrl2;
            String getFraudTransactionId;
            long j4;
            int i3;
            if (continuation instanceof DpayDeviceIdHelper$Companion$newInstance$1) {
                dpayDeviceIdHelper$Companion$newInstance$1 = (DpayDeviceIdHelper$Companion$newInstance$1) continuation;
                int i4 = dpayDeviceIdHelper$Companion$newInstance$1.label;
                if ((i4 & Integer.MIN_VALUE) != 0) {
                    dpayDeviceIdHelper$Companion$newInstance$1.label = i4 - Integer.MIN_VALUE;
                } else {
                    dpayDeviceIdHelper$Companion$newInstance$1 = new DpayDeviceIdHelper$Companion$newInstance$1(this, continuation);
                }
            } else {
                dpayDeviceIdHelper$Companion$newInstance$1 = new DpayDeviceIdHelper$Companion$newInstance$1(this, continuation);
            }
            DpayDeviceIdHelper$Companion$newInstance$1 dpayDeviceIdHelper$Companion$newInstance$2 = dpayDeviceIdHelper$Companion$newInstance$1;
            Object obj = dpayDeviceIdHelper$Companion$newInstance$2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i5 = dpayDeviceIdHelper$Companion$newInstance$2.label;
            String str3 = ", ";
            if (i5 == 0) {
                ResultKt.throwOnFailure(obj);
                DpayDeviceIdHelper dpayDeviceIdHelper5 = new DpayDeviceIdHelper();
                DpayDeviceIdPerfMetric dpayDeviceIdPerfMetric3 = new DpayDeviceIdPerfMetric(0L, 0L, 0L, 7, null);
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    dpayDeviceIdHelper5.setLogger(dpayErrorLogger);
                    context2 = context;
                    dpayDeviceIdHelper5.setMmeController(MMEController.Companion.getInstanceSuspendable(context2));
                    CardValidator cardValidator = CardValidator.INSTANCE;
                    String fraudDeviceIdAccountId = cardValidator.getFinancialSettingsHelper().getFraudDeviceIdAccountId();
                    String str4 = "";
                    if (fraudDeviceIdAccountId == null) {
                        fraudDeviceIdAccountId = "";
                    }
                    dpayDeviceIdHelper5.setAccountGuid(fraudDeviceIdAccountId);
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    dpayDeviceIdHelper5.setTId(string);
                    String fraudDeviceIdLogUrl = cardValidator.getFinancialSettingsHelper().getFraudDeviceIdLogUrl();
                    if (fraudDeviceIdLogUrl != null) {
                        str4 = fraudDeviceIdLogUrl;
                    }
                    dpayDeviceIdHelper5.setServerUrl(str4);
                    InputStream inputStreamOpenRawResource = context2.getResources().openRawResource(i.server_keys_message_hosted);
                    try {
                        Intrinsics.checkNotNull(inputStreamOpenRawResource);
                        byte[] bytes = ByteStreamsKt.readBytes(inputStreamOpenRawResource);
                        CloseableKt.closeFinally(inputStreamOpenRawResource, (Throwable) null);
                        LogInstrumentation.d(dpayDeviceIdHelper5.getTAG(), "Initializing, Transaction Id = " + dpayDeviceIdHelper5.getGetFraudTransactionId());
                        Companion companion3 = DpayDeviceIdHelper.INSTANCE;
                        String accountGuid = dpayDeviceIdHelper5.getAccountGuid();
                        String fraudDeviceIdAppId = cardValidator.getFinancialSettingsHelper().getFraudDeviceIdAppId();
                        String serverUrl3 = dpayDeviceIdHelper5.getServerUrl();
                        dpayDeviceIdHelper$Companion$newInstance$2.L$0 = SpillingKt.nullOutSpilledVariable(context2);
                        dpayDeviceIdHelper$Companion$newInstance$2.L$1 = dpayErrorLogger;
                        dpayDeviceIdHelper$Companion$newInstance$2.L$2 = dpayDeviceIdHelper5;
                        dpayDeviceIdHelper$Companion$newInstance$2.L$3 = dpayDeviceIdPerfMetric3;
                        dpayDeviceIdHelper$Companion$newInstance$2.L$4 = dpayDeviceIdHelper5;
                        dpayDeviceIdHelper$Companion$newInstance$2.L$5 = dpayDeviceIdHelper5;
                        dpayDeviceIdHelper$Companion$newInstance$2.L$6 = SpillingKt.nullOutSpilledVariable(bytes);
                        dpayDeviceIdHelper$Companion$newInstance$2.J$0 = jCurrentTimeMillis;
                        dpayDeviceIdHelper$Companion$newInstance$2.I$0 = 0;
                        dpayDeviceIdHelper$Companion$newInstance$2.label = 1;
                        if (companion3.init(dpayDeviceIdHelper5, accountGuid, bytes, fraudDeviceIdAppId, serverUrl3, (Continuation<? super Unit>) dpayDeviceIdHelper$Companion$newInstance$2) != coroutine_suspended) {
                            dpayDeviceIdPerfMetric = dpayDeviceIdPerfMetric3;
                            dpayDeviceIdHelper2 = dpayDeviceIdHelper5;
                            bArr = bytes;
                            dpayDeviceIdHelper3 = dpayDeviceIdHelper2;
                            j = jCurrentTimeMillis;
                            dpayErrorLogger2 = dpayErrorLogger;
                            dpayDeviceIdHelper = dpayDeviceIdHelper3;
                            i = 0;
                            companion = DpayDeviceIdHelper.INSTANCE;
                            context3 = context2;
                            str2 = ", ";
                            dpayDeviceIdPerfMetric.setReady(companion.getTimeDiffFromNow(j));
                            serverUrl = dpayDeviceIdHelper3.getServerUrl();
                            dpayDeviceIdHelper$Companion$newInstance$2.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                            dpayDeviceIdHelper$Companion$newInstance$2.L$1 = dpayErrorLogger2;
                            dpayDeviceIdHelper$Companion$newInstance$2.L$2 = dpayDeviceIdHelper;
                            dpayDeviceIdHelper$Companion$newInstance$2.L$3 = dpayDeviceIdPerfMetric;
                            dpayDeviceIdHelper$Companion$newInstance$2.L$4 = dpayDeviceIdHelper2;
                            dpayDeviceIdHelper$Companion$newInstance$2.L$5 = dpayDeviceIdHelper3;
                            dpayDeviceIdHelper$Companion$newInstance$2.L$6 = SpillingKt.nullOutSpilledVariable(bArr);
                            dpayDeviceIdHelper$Companion$newInstance$2.J$0 = j;
                            dpayDeviceIdHelper$Companion$newInstance$2.I$0 = i;
                            dpayDeviceIdHelper$Companion$newInstance$2.label = 2;
                            if (companion.updateList(dpayDeviceIdHelper3, serverUrl, (Continuation<? super Unit>) dpayDeviceIdHelper$Companion$newInstance$2) != coroutine_suspended) {
                                context4 = context3;
                                String tag = dpayDeviceIdHelper3.getTAG();
                                String getFraudTransactionId2 = dpayDeviceIdHelper3.getGetFraudTransactionId();
                                i3 = i;
                                StringBuilder sb = new StringBuilder();
                                j2 = j;
                                sb.append("List Updated, Transaction Id = ");
                                sb.append(getFraudTransactionId2);
                                LogInstrumentation.d(tag, sb.toString());
                                i2 = i3;
                                str = str2;
                                byte[] bArr2 = bArr;
                                dpayDeviceIdHelper4 = dpayDeviceIdHelper3;
                                dpayDeviceIdPerfMetric2 = dpayDeviceIdPerfMetric;
                                j3 = j2;
                                companion2 = DpayDeviceIdHelper.INSTANCE;
                                Context context5 = context4;
                                dpayDeviceIdPerfMetric2.setUpdate(companion2.getTimeDiffFromNow(j3));
                                serverUrl2 = dpayDeviceIdHelper4.getServerUrl();
                                getFraudTransactionId = dpayDeviceIdHelper4.getGetFraudTransactionId();
                                dpayDeviceIdHelper$Companion$newInstance$2.L$0 = SpillingKt.nullOutSpilledVariable(context5);
                                dpayDeviceIdHelper$Companion$newInstance$2.L$1 = dpayErrorLogger2;
                                dpayDeviceIdHelper$Companion$newInstance$2.L$2 = dpayDeviceIdHelper;
                                dpayDeviceIdHelper$Companion$newInstance$2.L$3 = dpayDeviceIdPerfMetric2;
                                dpayDeviceIdHelper$Companion$newInstance$2.L$4 = dpayDeviceIdHelper2;
                                dpayDeviceIdHelper$Companion$newInstance$2.L$5 = dpayDeviceIdHelper4;
                                dpayDeviceIdHelper$Companion$newInstance$2.L$6 = SpillingKt.nullOutSpilledVariable(bArr2);
                                dpayDeviceIdHelper$Companion$newInstance$2.J$0 = j3;
                                dpayDeviceIdHelper$Companion$newInstance$2.I$0 = i2;
                                dpayDeviceIdHelper$Companion$newInstance$2.label = 3;
                                if (companion2.sendLogs(dpayDeviceIdHelper4, serverUrl2, getFraudTransactionId, (Continuation<? super Unit>) dpayDeviceIdHelper$Companion$newInstance$2) != coroutine_suspended) {
                                    j4 = j3;
                                    dpayDeviceIdPerfMetric2.setSent(DpayDeviceIdHelper.INSTANCE.getTimeDiffFromNow(j4));
                                    dpayDeviceIdHelper4._sentLogs = true;
                                    dpayErrorLogger2.sendDeviceLogs(dpayDeviceIdHelper4.getSUCCESS_TAG(), 4, new DpayLogMessage(null, dpayDeviceIdHelper4.getGetFraudTransactionId(), dpayDeviceIdPerfMetric2, null, 9, null));
                                    return dpayDeviceIdHelper;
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
                                dpayErrorLogger2 = dpayErrorLogger;
                                dpayDeviceIdHelper = dpayDeviceIdHelper5;
                                dpayDeviceIdHelper._failedToLoad = true;
                                LogInstrumentation.e(dpayDeviceIdHelper.getTAG(), "General Exception, error = " + e.getMessage() + str3 + e.getCause());
                                dpayErrorLogger2.sendDeviceErrorLogs(dpayDeviceIdHelper.getERROR_TAG(), 2, "General Exception, error = " + e.getMessage() + str3 + e.getCause());
                                return dpayDeviceIdHelper;
                            }
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } else {
                if (i5 == 1) {
                    i = dpayDeviceIdHelper$Companion$newInstance$2.I$0;
                    j = dpayDeviceIdHelper$Companion$newInstance$2.J$0;
                    bArr = (byte[]) dpayDeviceIdHelper$Companion$newInstance$2.L$6;
                    dpayDeviceIdHelper3 = (DpayDeviceIdHelper) dpayDeviceIdHelper$Companion$newInstance$2.L$5;
                    dpayDeviceIdHelper2 = (DpayDeviceIdHelper) dpayDeviceIdHelper$Companion$newInstance$2.L$4;
                    dpayDeviceIdPerfMetric = (DpayDeviceIdPerfMetric) dpayDeviceIdHelper$Companion$newInstance$2.L$3;
                    dpayDeviceIdHelper = (DpayDeviceIdHelper) dpayDeviceIdHelper$Companion$newInstance$2.L$2;
                    dpayErrorLogger2 = (DpayErrorLogger) dpayDeviceIdHelper$Companion$newInstance$2.L$1;
                    context2 = (Context) dpayDeviceIdHelper$Companion$newInstance$2.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        try {
                            companion = DpayDeviceIdHelper.INSTANCE;
                            context3 = context2;
                            str2 = ", ";
                            try {
                                dpayDeviceIdPerfMetric.setReady(companion.getTimeDiffFromNow(j));
                                try {
                                    serverUrl = dpayDeviceIdHelper3.getServerUrl();
                                    dpayDeviceIdHelper$Companion$newInstance$2.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                                    dpayDeviceIdHelper$Companion$newInstance$2.L$1 = dpayErrorLogger2;
                                    dpayDeviceIdHelper$Companion$newInstance$2.L$2 = dpayDeviceIdHelper;
                                    dpayDeviceIdHelper$Companion$newInstance$2.L$3 = dpayDeviceIdPerfMetric;
                                    dpayDeviceIdHelper$Companion$newInstance$2.L$4 = dpayDeviceIdHelper2;
                                    dpayDeviceIdHelper$Companion$newInstance$2.L$5 = dpayDeviceIdHelper3;
                                    dpayDeviceIdHelper$Companion$newInstance$2.L$6 = SpillingKt.nullOutSpilledVariable(bArr);
                                    dpayDeviceIdHelper$Companion$newInstance$2.J$0 = j;
                                    dpayDeviceIdHelper$Companion$newInstance$2.I$0 = i;
                                    dpayDeviceIdHelper$Companion$newInstance$2.label = 2;
                                    if (companion.updateList(dpayDeviceIdHelper3, serverUrl, (Continuation<? super Unit>) dpayDeviceIdHelper$Companion$newInstance$2) != coroutine_suspended) {
                                        context4 = context3;
                                        String tag2 = dpayDeviceIdHelper3.getTAG();
                                        String getFraudTransactionId3 = dpayDeviceIdHelper3.getGetFraudTransactionId();
                                        i3 = i;
                                        StringBuilder sb2 = new StringBuilder();
                                        j2 = j;
                                        sb2.append("List Updated, Transaction Id = ");
                                        sb2.append(getFraudTransactionId3);
                                        LogInstrumentation.d(tag2, sb2.toString());
                                        i2 = i3;
                                        str = str2;
                                        byte[] bArr3 = bArr;
                                        dpayDeviceIdHelper4 = dpayDeviceIdHelper3;
                                        dpayDeviceIdPerfMetric2 = dpayDeviceIdPerfMetric;
                                        j3 = j2;
                                        companion2 = DpayDeviceIdHelper.INSTANCE;
                                        Context context6 = context4;
                                        dpayDeviceIdPerfMetric2.setUpdate(companion2.getTimeDiffFromNow(j3));
                                        serverUrl2 = dpayDeviceIdHelper4.getServerUrl();
                                        getFraudTransactionId = dpayDeviceIdHelper4.getGetFraudTransactionId();
                                        dpayDeviceIdHelper$Companion$newInstance$2.L$0 = SpillingKt.nullOutSpilledVariable(context6);
                                        dpayDeviceIdHelper$Companion$newInstance$2.L$1 = dpayErrorLogger2;
                                        dpayDeviceIdHelper$Companion$newInstance$2.L$2 = dpayDeviceIdHelper;
                                        dpayDeviceIdHelper$Companion$newInstance$2.L$3 = dpayDeviceIdPerfMetric2;
                                        dpayDeviceIdHelper$Companion$newInstance$2.L$4 = dpayDeviceIdHelper2;
                                        dpayDeviceIdHelper$Companion$newInstance$2.L$5 = dpayDeviceIdHelper4;
                                        dpayDeviceIdHelper$Companion$newInstance$2.L$6 = SpillingKt.nullOutSpilledVariable(bArr3);
                                        dpayDeviceIdHelper$Companion$newInstance$2.J$0 = j3;
                                        dpayDeviceIdHelper$Companion$newInstance$2.I$0 = i2;
                                        dpayDeviceIdHelper$Companion$newInstance$2.label = 3;
                                        if (companion2.sendLogs(dpayDeviceIdHelper4, serverUrl2, getFraudTransactionId, (Continuation<? super Unit>) dpayDeviceIdHelper$Companion$newInstance$2) != coroutine_suspended) {
                                            j4 = j3;
                                            dpayDeviceIdPerfMetric2.setSent(DpayDeviceIdHelper.INSTANCE.getTimeDiffFromNow(j4));
                                            dpayDeviceIdHelper4._sentLogs = true;
                                            dpayErrorLogger2.sendDeviceLogs(dpayDeviceIdHelper4.getSUCCESS_TAG(), 4, new DpayLogMessage(null, dpayDeviceIdHelper4.getGetFraudTransactionId(), dpayDeviceIdPerfMetric2, null, 9, null));
                                            return dpayDeviceIdHelper;
                                        }
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    context4 = context3;
                                    String tag3 = dpayDeviceIdHelper3.getTAG();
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
                                    dpayErrorLogger2.sendDeviceErrorLogs(dpayDeviceIdHelper.getERROR_TAG(), 2, "Update List Exception, error = " + exc.getMessage() + str + exc.getCause());
                                    i2 = i6;
                                    byte[] bArr4 = bArr;
                                    dpayDeviceIdHelper4 = dpayDeviceIdHelper3;
                                    dpayDeviceIdPerfMetric2 = dpayDeviceIdPerfMetric;
                                    j3 = j2;
                                    companion2 = DpayDeviceIdHelper.INSTANCE;
                                    Context context7 = context4;
                                    dpayDeviceIdPerfMetric2.setUpdate(companion2.getTimeDiffFromNow(j3));
                                    serverUrl2 = dpayDeviceIdHelper4.getServerUrl();
                                    getFraudTransactionId = dpayDeviceIdHelper4.getGetFraudTransactionId();
                                    dpayDeviceIdHelper$Companion$newInstance$2.L$0 = SpillingKt.nullOutSpilledVariable(context7);
                                    dpayDeviceIdHelper$Companion$newInstance$2.L$1 = dpayErrorLogger2;
                                    dpayDeviceIdHelper$Companion$newInstance$2.L$2 = dpayDeviceIdHelper;
                                    dpayDeviceIdHelper$Companion$newInstance$2.L$3 = dpayDeviceIdPerfMetric2;
                                    dpayDeviceIdHelper$Companion$newInstance$2.L$4 = dpayDeviceIdHelper2;
                                    dpayDeviceIdHelper$Companion$newInstance$2.L$5 = dpayDeviceIdHelper4;
                                    dpayDeviceIdHelper$Companion$newInstance$2.L$6 = SpillingKt.nullOutSpilledVariable(bArr4);
                                    dpayDeviceIdHelper$Companion$newInstance$2.J$0 = j3;
                                    dpayDeviceIdHelper$Companion$newInstance$2.I$0 = i2;
                                    dpayDeviceIdHelper$Companion$newInstance$2.label = 3;
                                    if (companion2.sendLogs(dpayDeviceIdHelper4, serverUrl2, getFraudTransactionId, (Continuation<? super Unit>) dpayDeviceIdHelper$Companion$newInstance$2) != coroutine_suspended) {
                                        j4 = j3;
                                        dpayDeviceIdPerfMetric2.setSent(DpayDeviceIdHelper.INSTANCE.getTimeDiffFromNow(j4));
                                        dpayDeviceIdHelper4._sentLogs = true;
                                        dpayErrorLogger2.sendDeviceLogs(dpayDeviceIdHelper4.getSUCCESS_TAG(), 4, new DpayLogMessage(null, dpayDeviceIdHelper4.getGetFraudTransactionId(), dpayDeviceIdPerfMetric2, null, 9, null));
                                        return dpayDeviceIdHelper;
                                    }
                                    return coroutine_suspended;
                                }
                                return coroutine_suspended;
                            } catch (Exception e4) {
                                e = e4;
                                str = str2;
                                str3 = str;
                                dpayDeviceIdHelper._failedToLoad = true;
                                LogInstrumentation.e(dpayDeviceIdHelper.getTAG(), "General Exception, error = " + e.getMessage() + str3 + e.getCause());
                                dpayErrorLogger2.sendDeviceErrorLogs(dpayDeviceIdHelper.getERROR_TAG(), 2, "General Exception, error = " + e.getMessage() + str3 + e.getCause());
                                return dpayDeviceIdHelper;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            str = ", ";
                            str3 = str;
                            dpayDeviceIdHelper._failedToLoad = true;
                            LogInstrumentation.e(dpayDeviceIdHelper.getTAG(), "General Exception, error = " + e.getMessage() + str3 + e.getCause());
                            dpayErrorLogger2.sendDeviceErrorLogs(dpayDeviceIdHelper.getERROR_TAG(), 2, "General Exception, error = " + e.getMessage() + str3 + e.getCause());
                            return dpayDeviceIdHelper;
                        }
                    } catch (Exception e6) {
                        e = e6;
                        str3 = ", ";
                        dpayDeviceIdHelper._failedToLoad = true;
                        LogInstrumentation.e(dpayDeviceIdHelper.getTAG(), "General Exception, error = " + e.getMessage() + str3 + e.getCause());
                        dpayErrorLogger2.sendDeviceErrorLogs(dpayDeviceIdHelper.getERROR_TAG(), 2, "General Exception, error = " + e.getMessage() + str3 + e.getCause());
                        return dpayDeviceIdHelper;
                    }
                }
                if (i5 != 2) {
                    if (i5 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j4 = dpayDeviceIdHelper$Companion$newInstance$2.J$0;
                    dpayDeviceIdHelper4 = (DpayDeviceIdHelper) dpayDeviceIdHelper$Companion$newInstance$2.L$5;
                    dpayDeviceIdPerfMetric2 = (DpayDeviceIdPerfMetric) dpayDeviceIdHelper$Companion$newInstance$2.L$3;
                    DpayDeviceIdHelper dpayDeviceIdHelper6 = (DpayDeviceIdHelper) dpayDeviceIdHelper$Companion$newInstance$2.L$2;
                    DpayErrorLogger dpayErrorLogger3 = (DpayErrorLogger) dpayDeviceIdHelper$Companion$newInstance$2.L$1;
                    try {
                        ResultKt.throwOnFailure(obj);
                        dpayDeviceIdHelper = dpayDeviceIdHelper6;
                        dpayErrorLogger2 = dpayErrorLogger3;
                        dpayDeviceIdPerfMetric2.setSent(DpayDeviceIdHelper.INSTANCE.getTimeDiffFromNow(j4));
                        dpayDeviceIdHelper4._sentLogs = true;
                        dpayErrorLogger2.sendDeviceLogs(dpayDeviceIdHelper4.getSUCCESS_TAG(), 4, new DpayLogMessage(null, dpayDeviceIdHelper4.getGetFraudTransactionId(), dpayDeviceIdPerfMetric2, null, 9, null));
                        return dpayDeviceIdHelper;
                    } catch (Exception e7) {
                        e = e7;
                        dpayDeviceIdHelper = dpayDeviceIdHelper6;
                        dpayErrorLogger2 = dpayErrorLogger3;
                        str = ", ";
                        LogInstrumentation.d(dpayDeviceIdHelper4.getTAG(), "Send Longs Exception, error = " + e.getMessage() + str + e.getCause());
                        dpayErrorLogger2.sendDeviceErrorLogs(dpayDeviceIdHelper.getERROR_TAG(), 2, "Send Longs Exception, error = " + e.getMessage() + str + e.getCause());
                        dpayDeviceIdHelper._failedToLoad = true;
                        return dpayDeviceIdHelper;
                    }
                }
                i = dpayDeviceIdHelper$Companion$newInstance$2.I$0;
                j = dpayDeviceIdHelper$Companion$newInstance$2.J$0;
                bArr = (byte[]) dpayDeviceIdHelper$Companion$newInstance$2.L$6;
                dpayDeviceIdHelper3 = (DpayDeviceIdHelper) dpayDeviceIdHelper$Companion$newInstance$2.L$5;
                dpayDeviceIdHelper2 = (DpayDeviceIdHelper) dpayDeviceIdHelper$Companion$newInstance$2.L$4;
                dpayDeviceIdPerfMetric = (DpayDeviceIdPerfMetric) dpayDeviceIdHelper$Companion$newInstance$2.L$3;
                dpayDeviceIdHelper = (DpayDeviceIdHelper) dpayDeviceIdHelper$Companion$newInstance$2.L$2;
                dpayErrorLogger2 = (DpayErrorLogger) dpayDeviceIdHelper$Companion$newInstance$2.L$1;
                context4 = (Context) dpayDeviceIdHelper$Companion$newInstance$2.L$0;
                try {
                    try {
                        ResultKt.throwOnFailure(obj);
                        str2 = ", ";
                        try {
                            String tag4 = dpayDeviceIdHelper3.getTAG();
                            String getFraudTransactionId4 = dpayDeviceIdHelper3.getGetFraudTransactionId();
                            i3 = i;
                            try {
                                StringBuilder sb4 = new StringBuilder();
                                j2 = j;
                                try {
                                    sb4.append("List Updated, Transaction Id = ");
                                    sb4.append(getFraudTransactionId4);
                                    LogInstrumentation.d(tag4, sb4.toString());
                                    i2 = i3;
                                    str = str2;
                                } catch (Exception e8) {
                                    e = e8;
                                    i = i3;
                                    j = j2;
                                    String tag5 = dpayDeviceIdHelper3.getTAG();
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
                                        dpayErrorLogger2.sendDeviceErrorLogs(dpayDeviceIdHelper.getERROR_TAG(), 2, "Update List Exception, error = " + exc2.getMessage() + str + exc2.getCause());
                                        i2 = i7;
                                    } catch (Exception e9) {
                                        e = e9;
                                        str3 = str;
                                        dpayDeviceIdHelper._failedToLoad = true;
                                        LogInstrumentation.e(dpayDeviceIdHelper.getTAG(), "General Exception, error = " + e.getMessage() + str3 + e.getCause());
                                        dpayErrorLogger2.sendDeviceErrorLogs(dpayDeviceIdHelper.getERROR_TAG(), 2, "General Exception, error = " + e.getMessage() + str3 + e.getCause());
                                        return dpayDeviceIdHelper;
                                    }
                                }
                            } catch (Exception e10) {
                                e = e10;
                                i = i3;
                            }
                        } catch (Exception e11) {
                            e = e11;
                        }
                    } catch (Exception e12) {
                        e = e12;
                        str2 = ", ";
                        String tag6 = dpayDeviceIdHelper3.getTAG();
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
                        dpayErrorLogger2.sendDeviceErrorLogs(dpayDeviceIdHelper.getERROR_TAG(), 2, "Update List Exception, error = " + exc3.getMessage() + str + exc3.getCause());
                        i2 = i8;
                        byte[] bArr5 = bArr;
                        dpayDeviceIdHelper4 = dpayDeviceIdHelper3;
                        dpayDeviceIdPerfMetric2 = dpayDeviceIdPerfMetric;
                        j3 = j2;
                        companion2 = DpayDeviceIdHelper.INSTANCE;
                        Context context8 = context4;
                        dpayDeviceIdPerfMetric2.setUpdate(companion2.getTimeDiffFromNow(j3));
                        serverUrl2 = dpayDeviceIdHelper4.getServerUrl();
                        getFraudTransactionId = dpayDeviceIdHelper4.getGetFraudTransactionId();
                        dpayDeviceIdHelper$Companion$newInstance$2.L$0 = SpillingKt.nullOutSpilledVariable(context8);
                        dpayDeviceIdHelper$Companion$newInstance$2.L$1 = dpayErrorLogger2;
                        dpayDeviceIdHelper$Companion$newInstance$2.L$2 = dpayDeviceIdHelper;
                        dpayDeviceIdHelper$Companion$newInstance$2.L$3 = dpayDeviceIdPerfMetric2;
                        dpayDeviceIdHelper$Companion$newInstance$2.L$4 = dpayDeviceIdHelper2;
                        dpayDeviceIdHelper$Companion$newInstance$2.L$5 = dpayDeviceIdHelper4;
                        dpayDeviceIdHelper$Companion$newInstance$2.L$6 = SpillingKt.nullOutSpilledVariable(bArr5);
                        dpayDeviceIdHelper$Companion$newInstance$2.J$0 = j3;
                        dpayDeviceIdHelper$Companion$newInstance$2.I$0 = i2;
                        dpayDeviceIdHelper$Companion$newInstance$2.label = 3;
                        if (companion2.sendLogs(dpayDeviceIdHelper4, serverUrl2, getFraudTransactionId, (Continuation<? super Unit>) dpayDeviceIdHelper$Companion$newInstance$2) != coroutine_suspended) {
                            j4 = j3;
                            dpayDeviceIdPerfMetric2.setSent(DpayDeviceIdHelper.INSTANCE.getTimeDiffFromNow(j4));
                            dpayDeviceIdHelper4._sentLogs = true;
                            dpayErrorLogger2.sendDeviceLogs(dpayDeviceIdHelper4.getSUCCESS_TAG(), 4, new DpayLogMessage(null, dpayDeviceIdHelper4.getGetFraudTransactionId(), dpayDeviceIdPerfMetric2, null, 9, null));
                            return dpayDeviceIdHelper;
                        }
                        return coroutine_suspended;
                    }
                    serverUrl2 = dpayDeviceIdHelper4.getServerUrl();
                    getFraudTransactionId = dpayDeviceIdHelper4.getGetFraudTransactionId();
                    dpayDeviceIdHelper$Companion$newInstance$2.L$0 = SpillingKt.nullOutSpilledVariable(context8);
                    dpayDeviceIdHelper$Companion$newInstance$2.L$1 = dpayErrorLogger2;
                    dpayDeviceIdHelper$Companion$newInstance$2.L$2 = dpayDeviceIdHelper;
                    dpayDeviceIdHelper$Companion$newInstance$2.L$3 = dpayDeviceIdPerfMetric2;
                    dpayDeviceIdHelper$Companion$newInstance$2.L$4 = dpayDeviceIdHelper2;
                    dpayDeviceIdHelper$Companion$newInstance$2.L$5 = dpayDeviceIdHelper4;
                    dpayDeviceIdHelper$Companion$newInstance$2.L$6 = SpillingKt.nullOutSpilledVariable(bArr5);
                    dpayDeviceIdHelper$Companion$newInstance$2.J$0 = j3;
                    dpayDeviceIdHelper$Companion$newInstance$2.I$0 = i2;
                    dpayDeviceIdHelper$Companion$newInstance$2.label = 3;
                    if (companion2.sendLogs(dpayDeviceIdHelper4, serverUrl2, getFraudTransactionId, (Continuation<? super Unit>) dpayDeviceIdHelper$Companion$newInstance$2) != coroutine_suspended) {
                        j4 = j3;
                        dpayDeviceIdPerfMetric2.setSent(DpayDeviceIdHelper.INSTANCE.getTimeDiffFromNow(j4));
                        dpayDeviceIdHelper4._sentLogs = true;
                        dpayErrorLogger2.sendDeviceLogs(dpayDeviceIdHelper4.getSUCCESS_TAG(), 4, new DpayLogMessage(null, dpayDeviceIdHelper4.getGetFraudTransactionId(), dpayDeviceIdPerfMetric2, null, 9, null));
                        return dpayDeviceIdHelper;
                    }
                    return coroutine_suspended;
                } catch (Exception e13) {
                    e = e13;
                    LogInstrumentation.d(dpayDeviceIdHelper4.getTAG(), "Send Longs Exception, error = " + e.getMessage() + str + e.getCause());
                    dpayErrorLogger2.sendDeviceErrorLogs(dpayDeviceIdHelper.getERROR_TAG(), 2, "Send Longs Exception, error = " + e.getMessage() + str + e.getCause());
                    dpayDeviceIdHelper._failedToLoad = true;
                    return dpayDeviceIdHelper;
                }
                byte[] bArr6 = bArr;
                dpayDeviceIdHelper4 = dpayDeviceIdHelper3;
                dpayDeviceIdPerfMetric2 = dpayDeviceIdPerfMetric;
                j3 = j2;
                companion2 = DpayDeviceIdHelper.INSTANCE;
                Context context9 = context4;
                dpayDeviceIdPerfMetric2.setUpdate(companion2.getTimeDiffFromNow(j3));
            }
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:29:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:34:0x00d8  */
        /* JADX WARN: Code duplicated, block: B:8:0x0016  */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0097, code lost:
        
            if (init(r0, r12, r13, r14, r15, (kotlin.coroutines.Continuation<? super kotlin.Unit>) r8) == r1) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00d2, code lost:
        
            if (init(r3, r4, r5, r6, r7, (kotlin.coroutines.Continuation<? super kotlin.Unit>) r8) == r1) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00d4, code lost:
        
            return r1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object init(DpayDeviceIdHelper dpayDeviceIdHelper, String str, byte[] bArr, String str2, String str3, Continuation<? super Unit> continuation) throws Exception {
            DpayDeviceIdHelper$Companion$init$2 dpayDeviceIdHelper$Companion$init$2;
            DpayDeviceIdHelper dpayDeviceIdHelper2;
            String str4;
            byte[] bArr2;
            String str5;
            String str6;
            if (continuation instanceof DpayDeviceIdHelper$Companion$init$2) {
                dpayDeviceIdHelper$Companion$init$2 = (DpayDeviceIdHelper$Companion$init$2) continuation;
                int i = dpayDeviceIdHelper$Companion$init$2.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    dpayDeviceIdHelper$Companion$init$2.label = i - Integer.MIN_VALUE;
                } else {
                    dpayDeviceIdHelper$Companion$init$2 = new DpayDeviceIdHelper$Companion$init$2(this, continuation);
                }
            } else {
                dpayDeviceIdHelper$Companion$init$2 = new DpayDeviceIdHelper$Companion$init$2(this, continuation);
            }
            DpayDeviceIdHelper$Companion$init$2 dpayDeviceIdHelper$Companion$init$3 = dpayDeviceIdHelper$Companion$init$2;
            Object obj = dpayDeviceIdHelper$Companion$init$3.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = dpayDeviceIdHelper$Companion$init$3.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    DpayDeviceIdHelper.initAttempts++;
                    MMEControllerSuspendable mmeController = dpayDeviceIdHelper.getMmeController();
                    dpayDeviceIdHelper$Companion$init$3.L$0 = dpayDeviceIdHelper;
                    dpayDeviceIdHelper$Companion$init$3.L$1 = str;
                    dpayDeviceIdHelper$Companion$init$3.L$2 = bArr;
                    dpayDeviceIdHelper$Companion$init$3.L$3 = str2;
                    dpayDeviceIdHelper$Companion$init$3.L$4 = str3;
                    dpayDeviceIdHelper$Companion$init$3.label = 1;
                } catch (Exception e) {
                    e = e;
                    dpayDeviceIdHelper2 = dpayDeviceIdHelper;
                    str4 = str;
                    bArr2 = bArr;
                    str5 = str2;
                    str6 = str3;
                    if (DpayDeviceIdHelper.initAttempts <= 3) {
                        throw e;
                    }
                    dpayDeviceIdHelper$Companion$init$3.L$0 = SpillingKt.nullOutSpilledVariable(dpayDeviceIdHelper2);
                    dpayDeviceIdHelper$Companion$init$3.L$1 = SpillingKt.nullOutSpilledVariable(str4);
                    dpayDeviceIdHelper$Companion$init$3.L$2 = SpillingKt.nullOutSpilledVariable(bArr2);
                    dpayDeviceIdHelper$Companion$init$3.L$3 = SpillingKt.nullOutSpilledVariable(str5);
                    dpayDeviceIdHelper$Companion$init$3.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                    dpayDeviceIdHelper$Companion$init$3.L$5 = SpillingKt.nullOutSpilledVariable(e);
                    dpayDeviceIdHelper$Companion$init$3.label = 2;
                }
            } else if (i2 == 1) {
                String str7 = (String) dpayDeviceIdHelper$Companion$init$3.L$4;
                String str8 = (String) dpayDeviceIdHelper$Companion$init$3.L$3;
                byte[] bArr3 = (byte[]) dpayDeviceIdHelper$Companion$init$3.L$2;
                String str9 = (String) dpayDeviceIdHelper$Companion$init$3.L$1;
                DpayDeviceIdHelper dpayDeviceIdHelper3 = (DpayDeviceIdHelper) dpayDeviceIdHelper$Companion$init$3.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e2) {
                    e = e2;
                    str4 = str9;
                    dpayDeviceIdHelper2 = dpayDeviceIdHelper3;
                    str6 = str7;
                    str5 = str8;
                    bArr2 = bArr3;
                    if (DpayDeviceIdHelper.initAttempts <= 3) {
                        throw e;
                    }
                    dpayDeviceIdHelper$Companion$init$3.L$0 = SpillingKt.nullOutSpilledVariable(dpayDeviceIdHelper2);
                    dpayDeviceIdHelper$Companion$init$3.L$1 = SpillingKt.nullOutSpilledVariable(str4);
                    dpayDeviceIdHelper$Companion$init$3.L$2 = SpillingKt.nullOutSpilledVariable(bArr2);
                    dpayDeviceIdHelper$Companion$init$3.L$3 = SpillingKt.nullOutSpilledVariable(str5);
                    dpayDeviceIdHelper$Companion$init$3.L$4 = SpillingKt.nullOutSpilledVariable(str6);
                    dpayDeviceIdHelper$Companion$init$3.L$5 = SpillingKt.nullOutSpilledVariable(e);
                    dpayDeviceIdHelper$Companion$init$3.label = 2;
                }
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x007b, code lost:
        
            if (r6 == r1) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x00ab, code lost:
        
            if (r6.sendLogs(r7, r2, r4, (kotlin.coroutines.Continuation<? super kotlin.Unit>) r0) == r1) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x00ad, code lost:
        
            return r1;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v16 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object sendLogs(DpayDeviceIdHelper dpayDeviceIdHelper, String str, String str2, Continuation<? super Unit> continuation) throws Exception {
            DpayDeviceIdHelper$Companion$sendLogs$2 dpayDeviceIdHelper$Companion$sendLogs$2;
            if (continuation instanceof DpayDeviceIdHelper$Companion$sendLogs$2) {
                dpayDeviceIdHelper$Companion$sendLogs$2 = (DpayDeviceIdHelper$Companion$sendLogs$2) continuation;
                int i = dpayDeviceIdHelper$Companion$sendLogs$2.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    dpayDeviceIdHelper$Companion$sendLogs$2.label = i - Integer.MIN_VALUE;
                } else {
                    dpayDeviceIdHelper$Companion$sendLogs$2 = new DpayDeviceIdHelper$Companion$sendLogs$2(this, continuation);
                }
            } else {
                dpayDeviceIdHelper$Companion$sendLogs$2 = new DpayDeviceIdHelper$Companion$sendLogs$2(this, continuation);
            }
            Object obj = dpayDeviceIdHelper$Companion$sendLogs$2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = dpayDeviceIdHelper$Companion$sendLogs$2.label;
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        str2 = (String) dpayDeviceIdHelper$Companion$sendLogs$2.L$2;
                        str = (String) dpayDeviceIdHelper$Companion$sendLogs$2.L$1;
                        dpayDeviceIdHelper = (DpayDeviceIdHelper) dpayDeviceIdHelper$Companion$sendLogs$2.L$0;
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
                DpayDeviceIdHelper.logAttempts++;
                MMEControllerSuspendable mmeController = dpayDeviceIdHelper.getMmeController();
                dpayDeviceIdHelper$Companion$sendLogs$2.L$0 = dpayDeviceIdHelper;
                dpayDeviceIdHelper$Companion$sendLogs$2.L$1 = SpillingKt.nullOutSpilledVariable(str);
                dpayDeviceIdHelper$Companion$sendLogs$2.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                dpayDeviceIdHelper$Companion$sendLogs$2.label = 1;
                Object objSendLogs = sendLogs(mmeController, str, str2, (Continuation<? super Unit>) dpayDeviceIdHelper$Companion$sendLogs$2);
                this = objSendLogs;
            } catch (Exception e) {
                if (DpayDeviceIdHelper.logAttempts > 3) {
                    throw e;
                }
                String serverUrl = dpayDeviceIdHelper.getServerUrl();
                String getFraudTransactionId = dpayDeviceIdHelper.getGetFraudTransactionId();
                dpayDeviceIdHelper$Companion$sendLogs$2.L$0 = SpillingKt.nullOutSpilledVariable(dpayDeviceIdHelper);
                dpayDeviceIdHelper$Companion$sendLogs$2.L$1 = SpillingKt.nullOutSpilledVariable(str);
                dpayDeviceIdHelper$Companion$sendLogs$2.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                dpayDeviceIdHelper$Companion$sendLogs$2.L$3 = SpillingKt.nullOutSpilledVariable(e);
                dpayDeviceIdHelper$Companion$sendLogs$2.label = 2;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0068, code lost:
        
            if (r5 == r1) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x008a, code lost:
        
            if (r5.updateList(r6, r7, (kotlin.coroutines.Continuation<? super kotlin.Unit>) r0) == r1) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x008c, code lost:
        
            return r1;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v14 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object updateList(DpayDeviceIdHelper dpayDeviceIdHelper, String str, Continuation<? super Unit> continuation) throws Exception {
            DpayDeviceIdHelper$Companion$updateList$2 dpayDeviceIdHelper$Companion$updateList$2;
            if (continuation instanceof DpayDeviceIdHelper$Companion$updateList$2) {
                dpayDeviceIdHelper$Companion$updateList$2 = (DpayDeviceIdHelper$Companion$updateList$2) continuation;
                int i = dpayDeviceIdHelper$Companion$updateList$2.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    dpayDeviceIdHelper$Companion$updateList$2.label = i - Integer.MIN_VALUE;
                } else {
                    dpayDeviceIdHelper$Companion$updateList$2 = new DpayDeviceIdHelper$Companion$updateList$2(this, continuation);
                }
            } else {
                dpayDeviceIdHelper$Companion$updateList$2 = new DpayDeviceIdHelper$Companion$updateList$2(this, continuation);
            }
            Object obj = dpayDeviceIdHelper$Companion$updateList$2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = dpayDeviceIdHelper$Companion$updateList$2.label;
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    DpayDeviceIdHelper.updateAttempts++;
                    MMEControllerSuspendable mmeController = dpayDeviceIdHelper.getMmeController();
                    dpayDeviceIdHelper$Companion$updateList$2.L$0 = dpayDeviceIdHelper;
                    dpayDeviceIdHelper$Companion$updateList$2.L$1 = str;
                    dpayDeviceIdHelper$Companion$updateList$2.label = 1;
                    Object objUpdateList = updateList(mmeController, str, (Continuation<? super Unit>) dpayDeviceIdHelper$Companion$updateList$2);
                    this = objUpdateList;
                } else {
                    if (i2 == 1) {
                        str = (String) dpayDeviceIdHelper$Companion$updateList$2.L$1;
                        dpayDeviceIdHelper = (DpayDeviceIdHelper) dpayDeviceIdHelper$Companion$updateList$2.L$0;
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
            } catch (Exception e) {
                if (DpayDeviceIdHelper.updateAttempts <= 3) {
                    dpayDeviceIdHelper$Companion$updateList$2.L$0 = SpillingKt.nullOutSpilledVariable(dpayDeviceIdHelper);
                    dpayDeviceIdHelper$Companion$updateList$2.L$1 = SpillingKt.nullOutSpilledVariable(str);
                    dpayDeviceIdHelper$Companion$updateList$2.L$2 = SpillingKt.nullOutSpilledVariable(e);
                    dpayDeviceIdHelper$Companion$updateList$2.label = 2;
                } else {
                    throw e;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper$DpayDeviceIdPerfMetric;", "Ljava/io/Serializable;", "ready", "", "sent", "update", "<init>", "(JJJ)V", "getReady", "()J", "setReady", "(J)V", "getSent", "setSent", "getUpdate", "setUpdate", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DpayDeviceIdPerfMetric implements Serializable {
        private long ready;
        private long sent;
        private long update;

        public DpayDeviceIdPerfMetric() {
            this(0L, 0L, 0L, 7, null);
        }

        public static /* synthetic */ DpayDeviceIdPerfMetric copy$default(DpayDeviceIdPerfMetric dpayDeviceIdPerfMetric, long j, long j2, long j3, int i, Object obj) {
            if ((i & 1) != 0) {
                j = dpayDeviceIdPerfMetric.ready;
            }
            long j4 = j;
            if ((i & 2) != 0) {
                j2 = dpayDeviceIdPerfMetric.sent;
            }
            long j5 = j2;
            if ((i & 4) != 0) {
                j3 = dpayDeviceIdPerfMetric.update;
            }
            return dpayDeviceIdPerfMetric.copy(j4, j5, j3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getReady() {
            return this.ready;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getSent() {
            return this.sent;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getUpdate() {
            return this.update;
        }

        @NotNull
        public final DpayDeviceIdPerfMetric copy(long ready, long sent, long update) {
            return new DpayDeviceIdPerfMetric(ready, sent, update);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DpayDeviceIdPerfMetric)) {
                return false;
            }
            DpayDeviceIdPerfMetric dpayDeviceIdPerfMetric = (DpayDeviceIdPerfMetric) other;
            return this.ready == dpayDeviceIdPerfMetric.ready && this.sent == dpayDeviceIdPerfMetric.sent && this.update == dpayDeviceIdPerfMetric.update;
        }

        public final long getReady() {
            return this.ready;
        }

        public final long getSent() {
            return this.sent;
        }

        public final long getUpdate() {
            return this.update;
        }

        public int hashCode() {
            return (((Long.hashCode(this.ready) * 31) + Long.hashCode(this.sent)) * 31) + Long.hashCode(this.update);
        }

        public final void setReady(long j) {
            this.ready = j;
        }

        public final void setSent(long j) {
            this.sent = j;
        }

        public final void setUpdate(long j) {
            this.update = j;
        }

        @NotNull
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

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003J?\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper$DpayLogMessage;", "Ljava/io/Serializable;", "error", "", "deviceTid", "perfMs", "Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper$DpayDeviceIdPerfMetric;", "providedFields", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper$DpayDeviceIdPerfMetric;Ljava/util/List;)V", "getError", "()Ljava/lang/String;", "setError", "(Ljava/lang/String;)V", "getDeviceTid", "setDeviceTid", "getPerfMs", "()Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper$DpayDeviceIdPerfMetric;", "setPerfMs", "(Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper$DpayDeviceIdPerfMetric;)V", "getProvidedFields", "()Ljava/util/List;", "setProvidedFields", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DpayLogMessage implements Serializable {

        @Nullable
        private String deviceTid;

        @Nullable
        private String error;

        @Nullable
        private DpayDeviceIdPerfMetric perfMs;

        @Nullable
        private List<String> providedFields;

        public DpayLogMessage() {
            this(null, null, null, null, 15, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DpayLogMessage copy$default(DpayLogMessage dpayLogMessage, String str, String str2, DpayDeviceIdPerfMetric dpayDeviceIdPerfMetric, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = dpayLogMessage.error;
            }
            if ((i & 2) != 0) {
                str2 = dpayLogMessage.deviceTid;
            }
            if ((i & 4) != 0) {
                dpayDeviceIdPerfMetric = dpayLogMessage.perfMs;
            }
            if ((i & 8) != 0) {
                list = dpayLogMessage.providedFields;
            }
            return dpayLogMessage.copy(str, str2, dpayDeviceIdPerfMetric, list);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getError() {
            return this.error;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDeviceTid() {
            return this.deviceTid;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final DpayDeviceIdPerfMetric getPerfMs() {
            return this.perfMs;
        }

        @Nullable
        public final List<String> component4() {
            return this.providedFields;
        }

        @NotNull
        public final DpayLogMessage copy(@Nullable String error, @Nullable String deviceTid, @Nullable DpayDeviceIdPerfMetric perfMs, @Nullable List<String> providedFields) {
            return new DpayLogMessage(error, deviceTid, perfMs, providedFields);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DpayLogMessage)) {
                return false;
            }
            DpayLogMessage dpayLogMessage = (DpayLogMessage) other;
            return Intrinsics.areEqual(this.error, dpayLogMessage.error) && Intrinsics.areEqual(this.deviceTid, dpayLogMessage.deviceTid) && Intrinsics.areEqual(this.perfMs, dpayLogMessage.perfMs) && Intrinsics.areEqual(this.providedFields, dpayLogMessage.providedFields);
        }

        @Nullable
        public final String getDeviceTid() {
            return this.deviceTid;
        }

        @Nullable
        public final String getError() {
            return this.error;
        }

        @Nullable
        public final DpayDeviceIdPerfMetric getPerfMs() {
            return this.perfMs;
        }

        @Nullable
        public final List<String> getProvidedFields() {
            return this.providedFields;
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

        public final void setDeviceTid(@Nullable String str) {
            this.deviceTid = str;
        }

        public final void setError(@Nullable String str) {
            this.error = str;
        }

        public final void setPerfMs(@Nullable DpayDeviceIdPerfMetric dpayDeviceIdPerfMetric) {
            this.perfMs = dpayDeviceIdPerfMetric;
        }

        public final void setProvidedFields(@Nullable List<String> list) {
            this.providedFields = list;
        }

        @NotNull
        public String toString() {
            return "DpayLogMessage(error=" + this.error + ", deviceTid=" + this.deviceTid + ", perfMs=" + this.perfMs + ", providedFields=" + this.providedFields + ")";
        }

        public DpayLogMessage(@Nullable String str, @Nullable String str2, @Nullable DpayDeviceIdPerfMetric dpayDeviceIdPerfMetric, @Nullable List<String> list) {
            this.error = str;
            this.deviceTid = str2;
            this.perfMs = dpayDeviceIdPerfMetric;
            this.providedFields = list;
        }

        public /* synthetic */ DpayLogMessage(String str, String str2, DpayDeviceIdPerfMetric dpayDeviceIdPerfMetric, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : dpayDeviceIdPerfMetric, (i & 8) != 0 ? null : list);
        }
    }

    @NotNull
    public final FraudParameter[] appendDeviceFraudParameter(@NotNull String sessionId, @NotNull FraudParameter[] additionalParameters) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(additionalParameters, "additionalParameters");
        LogInstrumentation.d(this.TAG, "Creating Fraud Group, Transaction Id = " + getGetFraudTransactionId());
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(new FraudParameter("device_intelligence_info", MapsKt.mapOf(new Pair[]{new Pair("device_transaction_id", getGetFraudTransactionId()), new Pair("session_id", sessionId)})));
        spreadBuilder.addSpread(additionalParameters);
        return (FraudParameter[]) spreadBuilder.toArray(new FraudParameter[spreadBuilder.size()]);
    }

    @NotNull
    public final String getAccountGuid() {
        String str = this.accountGuid;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("accountGuid");
        return null;
    }

    @NotNull
    public final String getERROR_TAG() {
        return this.ERROR_TAG;
    }

    /* JADX INFO: renamed from: getFailedToLoad, reason: from getter */
    public final boolean get_failedToLoad() {
        return this._failedToLoad;
    }

    @NotNull
    public final String getGetFraudTransactionId() {
        return getTId();
    }

    @NotNull
    public final DpayErrorLogger getLogger() {
        DpayErrorLogger dpayErrorLogger = this.logger;
        if (dpayErrorLogger != null) {
            return dpayErrorLogger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logger");
        return null;
    }

    @NotNull
    public final MMEControllerSuspendable getMmeController() {
        MMEControllerSuspendable mMEControllerSuspendable = this.mmeController;
        if (mMEControllerSuspendable != null) {
            return mMEControllerSuspendable;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mmeController");
        return null;
    }

    @NotNull
    public final String getSUCCESS_TAG() {
        return this.SUCCESS_TAG;
    }

    /* JADX INFO: renamed from: getSentLogs, reason: from getter */
    public final boolean get_sentLogs() {
        return this._sentLogs;
    }

    @NotNull
    public final String getServerUrl() {
        String str = this.serverUrl;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("serverUrl");
        return null;
    }

    public final String getTAG() {
        return this.TAG;
    }

    @NotNull
    public final String getTId() {
        String str = this.tId;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tId");
        return null;
    }

    public final void setAccountGuid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accountGuid = str;
    }

    public final void setLogger(@NotNull DpayErrorLogger dpayErrorLogger) {
        Intrinsics.checkNotNullParameter(dpayErrorLogger, "<set-?>");
        this.logger = dpayErrorLogger;
    }

    public final void setMmeController(@NotNull MMEControllerSuspendable mMEControllerSuspendable) {
        Intrinsics.checkNotNullParameter(mMEControllerSuspendable, "<set-?>");
        this.mmeController = mMEControllerSuspendable;
    }

    public final void setServerUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.serverUrl = str;
    }

    public final void setTId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tId = str;
    }
}
