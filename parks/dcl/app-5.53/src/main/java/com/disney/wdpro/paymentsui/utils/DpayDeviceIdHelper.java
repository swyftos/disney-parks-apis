package com.disney.wdpro.paymentsui.utils;

import android.content.Context;
import com.disney.wdpro.R;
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
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: DpayDeviceIdHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u0000 72\u00020\u0001:\u0003789B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u001f\u0010\f\u001a\n \u000b*\u0004\u0018\u00010\u00040\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0012\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\"\u0010\u0014\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u000f\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u001f\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001f\u0010\r\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\u0017R\"\u0010\"\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\"\u0010\r\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010\u0017R\"\u0010&\u001a\u00020%8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010.R\u0011\u00102\u001a\u00020,8F¢\u0006\u0006\u001a\u0004\b0\u00101R\u0011\u00104\u001a\u00020,8F¢\u0006\u0006\u001a\u0004\b3\u00101R\u0011\u00106\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b5\u0010\u000f¨\u0006:"}, d2 = {"Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper;", "", "<init>", "()V", "", "sessionId", "", "Lcom/disney/wdpro/payments/models/FraudParameter;", "additionalParameters", "appendDeviceFraudParameter", "(Ljava/lang/String;[Lcom/disney/wdpro/payments/models/FraudParameter;)[Lcom/disney/wdpro/payments/models/FraudParameter;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "SUCCESS_TAG", "getSUCCESS_TAG", "ERROR_TAG", "getERROR_TAG", "tId", "getTId", "setTId", "(Ljava/lang/String;)V", "Lcom/inmobile/MMEControllerSuspendable;", "mmeController", "Lcom/inmobile/MMEControllerSuspendable;", "getMmeController", "()Lcom/inmobile/MMEControllerSuspendable;", "setMmeController", "(Lcom/inmobile/MMEControllerSuspendable;)V", "serverUrl", "getServerUrl", "setServerUrl", "accountGuid", "getAccountGuid", "setAccountGuid", "Lcom/disney/wdpro/paymentsui/utils/DpayErrorLogger;", "logger", "Lcom/disney/wdpro/paymentsui/utils/DpayErrorLogger;", "getLogger", "()Lcom/disney/wdpro/paymentsui/utils/DpayErrorLogger;", "setLogger", "(Lcom/disney/wdpro/paymentsui/utils/DpayErrorLogger;)V", "", "_failedToLoad", "Z", "_sentLogs", "getFailedToLoad", "()Z", "failedToLoad", "getSentLogs", "sentLogs", "getGetFraudTransactionId", "getFraudTransactionId", "Companion", "DpayDeviceIdPerfMetric", "DpayLogMessage", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class DpayDeviceIdHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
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
    private final String SUCCESS_TAG = "device-id-data-collected";
    private final String ERROR_TAG = "device-id-error";

    public final String getTAG() {
        return this.TAG;
    }

    public final String getSUCCESS_TAG() {
        return this.SUCCESS_TAG;
    }

    public final String getERROR_TAG() {
        return this.ERROR_TAG;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final String getTId() throws UninitializedPropertyAccessException {
        String str = this.tId;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tId");
        return null;
    }

    public final void setTId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tId = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final MMEControllerSuspendable getMmeController() throws UninitializedPropertyAccessException {
        MMEControllerSuspendable mMEControllerSuspendable = this.mmeController;
        if (mMEControllerSuspendable != null) {
            return mMEControllerSuspendable;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mmeController");
        return null;
    }

    public final void setMmeController(MMEControllerSuspendable mMEControllerSuspendable) {
        Intrinsics.checkNotNullParameter(mMEControllerSuspendable, "<set-?>");
        this.mmeController = mMEControllerSuspendable;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final String getServerUrl() throws UninitializedPropertyAccessException {
        String str = this.serverUrl;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("serverUrl");
        return null;
    }

    public final void setServerUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.serverUrl = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final String getAccountGuid() throws UninitializedPropertyAccessException {
        String str = this.accountGuid;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("accountGuid");
        return null;
    }

    public final void setAccountGuid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accountGuid = str;
    }

    public final void setLogger(DpayErrorLogger dpayErrorLogger) {
        Intrinsics.checkNotNullParameter(dpayErrorLogger, "<set-?>");
        this.logger = dpayErrorLogger;
    }

    /* JADX INFO: renamed from: getFailedToLoad, reason: from getter */
    public final boolean get_failedToLoad() {
        return this._failedToLoad;
    }

    /* JADX INFO: renamed from: getSentLogs, reason: from getter */
    public final boolean get_sentLogs() {
        return this._sentLogs;
    }

    public final String getGetFraudTransactionId() {
        return getTId();
    }

    public final FraudParameter[] appendDeviceFraudParameter(String sessionId, FraudParameter[] additionalParameters) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(additionalParameters, "additionalParameters");
        LogInstrumentation.d(this.TAG, "Creating Fraud Group, Transaction Id = " + getGetFraudTransactionId());
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(new FraudParameter("device_intelligence_info", MapsKt.mapOf(new Pair("device_transaction_id", getGetFraudTransactionId()), new Pair("session_id", sessionId))));
        spreadBuilder.addSpread(additionalParameters);
        return (FraudParameter[]) spreadBuilder.toArray(new FraudParameter[spreadBuilder.size()]);
    }

    /* JADX INFO: compiled from: DpayDeviceIdHelper.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J!\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\rJ\f\u0010\u000e\u001a\u00020\u000f*\u00020\u000fH\u0002J7\u0010\u0010\u001a\u00020\u0011*\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0017\u001a\u00020\u0013H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0018J7\u0010\u0010\u001a\u00020\u0011*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0017\u001a\u00020\u0013H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001bJ%\u0010\u001c\u001a\u00020\u0011*\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0013H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001fJ%\u0010\u001c\u001a\u00020\u0011*\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0013H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010 J\u001d\u0010!\u001a\u00020\u0011*\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0013H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\"J\u001d\u0010!\u001a\u00020\u0011*\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u0013H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010#R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006$"}, d2 = {"Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper$Companion;", "", "()V", "initAttempts", "", "logAttempts", "updateAttempts", "newInstance", "Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper;", "context", "Landroid/content/Context;", "logger", "Lcom/disney/wdpro/paymentsui/utils/DpayErrorLogger;", "(Landroid/content/Context;Lcom/disney/wdpro/paymentsui/utils/DpayErrorLogger;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTimeDiffFromNow", "", "init", "", "accountGUID", "", "serverKeysMessage", "", "applicationID", "serverUrl", "(Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/MMEControllerSuspendable;", "accountGuid", "(Lcom/inmobile/MMEControllerSuspendable;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendLogs", "serverURL", "logSelectionList", "(Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lcom/inmobile/MMEControllerSuspendable;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateList", "(Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lcom/inmobile/MMEControllerSuspendable;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    @Instrumented
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final long getTimeDiffFromNow(long j) {
            return System.currentTimeMillis() - j;
        }

        private final Object init(MMEControllerSuspendable mMEControllerSuspendable, String str, byte[] bArr, String str2, String str3, Continuation<? super Unit> continuation) {
            Object objInitiate$default = MMEControllerSuspendable.DefaultImpls.initiate$default(mMEControllerSuspendable, str, (String) null, str2, (Map) null, (String) null, bArr, str3, continuation, 26, (Object) null);
            return objInitiate$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInitiate$default : Unit.INSTANCE;
        }

        private final Object sendLogs(MMEControllerSuspendable mMEControllerSuspendable, String str, String str2, Continuation<? super Unit> continuation) {
            Object objSendLogs$default = MMEControllerSuspendable.DefaultImpls.sendLogs$default(mMEControllerSuspendable, str, (List) null, (Map) null, str2, (Map) null, (MMEConstants.MLEventType) null, continuation, 54, (Object) null);
            return objSendLogs$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSendLogs$default : Unit.INSTANCE;
        }

        private final Object updateList(MMEControllerSuspendable mMEControllerSuspendable, String str, Continuation<? super Unit> continuation) {
            Object objRequestListUpdate$default = MMEControllerSuspendable.DefaultImpls.requestListUpdate$default(mMEControllerSuspendable, str, CollectionsKt.listOf((Object[]) new String[]{"ROOT_SIG", "LOG_CONFIG", "MW_SIG"}), (String) null, continuation, 4, (Object) null);
            return objRequestListUpdate$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRequestListUpdate$default : Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
        /* JADX WARN: Code duplicated, block: B:29:0x0096  */
        /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:8:0x0016  */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0087, code lost:
        
            if (init(r0, r13, r14, r15, r16, r8) == r1) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00ae, code lost:
        
            if (r11.init(r12, r13, r14, r0, r2, r8) == r1) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00b0, code lost:
        
            return r1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object init(DpayDeviceIdHelper dpayDeviceIdHelper, String str, byte[] bArr, String str2, String str3, Continuation<? super Unit> continuation) throws Exception {
            DpayDeviceIdHelper$Companion$init$2 dpayDeviceIdHelper$Companion$init$2;
            String str4;
            Exception exc;
            String str5;
            if (continuation instanceof DpayDeviceIdHelper$Companion$init$2) {
                dpayDeviceIdHelper$Companion$init$2 = (DpayDeviceIdHelper$Companion$init$2) continuation;
                int i = dpayDeviceIdHelper$Companion$init$2.label;
                if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                    dpayDeviceIdHelper$Companion$init$2.label = i - IntCompanionObject.MIN_VALUE;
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
                    dpayDeviceIdHelper$Companion$init$3.L$0 = this;
                    dpayDeviceIdHelper$Companion$init$3.L$1 = dpayDeviceIdHelper;
                    dpayDeviceIdHelper$Companion$init$3.L$2 = str;
                    dpayDeviceIdHelper$Companion$init$3.L$3 = bArr;
                    dpayDeviceIdHelper$Companion$init$3.L$4 = str2;
                    dpayDeviceIdHelper$Companion$init$3.L$5 = str3;
                    dpayDeviceIdHelper$Companion$init$3.label = 1;
                } catch (Exception e) {
                    str4 = str3;
                    exc = e;
                    str5 = str2;
                    if (DpayDeviceIdHelper.initAttempts <= 3) {
                        dpayDeviceIdHelper$Companion$init$3.L$0 = null;
                        dpayDeviceIdHelper$Companion$init$3.L$1 = null;
                        dpayDeviceIdHelper$Companion$init$3.L$2 = null;
                        dpayDeviceIdHelper$Companion$init$3.L$3 = null;
                        dpayDeviceIdHelper$Companion$init$3.L$4 = null;
                        dpayDeviceIdHelper$Companion$init$3.L$5 = null;
                        dpayDeviceIdHelper$Companion$init$3.label = 2;
                    } else {
                        throw exc;
                    }
                }
            } else if (i2 == 1) {
                String str6 = (String) dpayDeviceIdHelper$Companion$init$3.L$5;
                String str7 = (String) dpayDeviceIdHelper$Companion$init$3.L$4;
                bArr = (byte[]) dpayDeviceIdHelper$Companion$init$3.L$3;
                str = (String) dpayDeviceIdHelper$Companion$init$3.L$2;
                DpayDeviceIdHelper dpayDeviceIdHelper2 = (DpayDeviceIdHelper) dpayDeviceIdHelper$Companion$init$3.L$1;
                Companion companion = (Companion) dpayDeviceIdHelper$Companion$init$3.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e2) {
                    str4 = str6;
                    this = companion;
                    exc = e2;
                    str5 = str7;
                    dpayDeviceIdHelper = dpayDeviceIdHelper2;
                    if (DpayDeviceIdHelper.initAttempts <= 3) {
                        dpayDeviceIdHelper$Companion$init$3.L$0 = null;
                        dpayDeviceIdHelper$Companion$init$3.L$1 = null;
                        dpayDeviceIdHelper$Companion$init$3.L$2 = null;
                        dpayDeviceIdHelper$Companion$init$3.L$3 = null;
                        dpayDeviceIdHelper$Companion$init$3.L$4 = null;
                        dpayDeviceIdHelper$Companion$init$3.L$5 = null;
                        dpayDeviceIdHelper$Companion$init$3.label = 2;
                    } else {
                        throw exc;
                    }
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
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
        
            if (r5 == r1) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0079, code lost:
        
            if (r5.sendLogs(r6, r7, r8, r0) == r1) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x007b, code lost:
        
            return r1;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object sendLogs(DpayDeviceIdHelper dpayDeviceIdHelper, String str, String str2, Continuation<? super Unit> continuation) throws Exception {
            DpayDeviceIdHelper$Companion$sendLogs$2 dpayDeviceIdHelper$Companion$sendLogs$2;
            if (continuation instanceof DpayDeviceIdHelper$Companion$sendLogs$2) {
                dpayDeviceIdHelper$Companion$sendLogs$2 = (DpayDeviceIdHelper$Companion$sendLogs$2) continuation;
                int i = dpayDeviceIdHelper$Companion$sendLogs$2.label;
                if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                    dpayDeviceIdHelper$Companion$sendLogs$2.label = i - IntCompanionObject.MIN_VALUE;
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
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    DpayDeviceIdHelper.logAttempts++;
                    MMEControllerSuspendable mmeController = dpayDeviceIdHelper.getMmeController();
                    dpayDeviceIdHelper$Companion$sendLogs$2.L$0 = this;
                    dpayDeviceIdHelper$Companion$sendLogs$2.L$1 = dpayDeviceIdHelper;
                    dpayDeviceIdHelper$Companion$sendLogs$2.label = 1;
                    Object objSendLogs = sendLogs(mmeController, str, str2, dpayDeviceIdHelper$Companion$sendLogs$2);
                    this = objSendLogs;
                } else {
                    if (i2 == 1) {
                        dpayDeviceIdHelper = (DpayDeviceIdHelper) dpayDeviceIdHelper$Companion$sendLogs$2.L$1;
                        Companion companion = (Companion) dpayDeviceIdHelper$Companion$sendLogs$2.L$0;
                        ResultKt.throwOnFailure(obj);
                        this = companion;
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            } catch (Exception e) {
                if (DpayDeviceIdHelper.logAttempts <= 3) {
                    String serverUrl = dpayDeviceIdHelper.getServerUrl();
                    String getFraudTransactionId = dpayDeviceIdHelper.getGetFraudTransactionId();
                    dpayDeviceIdHelper$Companion$sendLogs$2.L$0 = null;
                    dpayDeviceIdHelper$Companion$sendLogs$2.L$1 = null;
                    dpayDeviceIdHelper$Companion$sendLogs$2.label = 2;
                } else {
                    throw e;
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0063, code lost:
        
            if (r5 == r1) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x007a, code lost:
        
            if (r5.updateList(r6, r7, r0) == r1) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
        
            return r1;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object updateList(DpayDeviceIdHelper dpayDeviceIdHelper, String str, Continuation<? super Unit> continuation) throws Exception {
            DpayDeviceIdHelper$Companion$updateList$2 dpayDeviceIdHelper$Companion$updateList$2;
            if (continuation instanceof DpayDeviceIdHelper$Companion$updateList$2) {
                dpayDeviceIdHelper$Companion$updateList$2 = (DpayDeviceIdHelper$Companion$updateList$2) continuation;
                int i = dpayDeviceIdHelper$Companion$updateList$2.label;
                if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                    dpayDeviceIdHelper$Companion$updateList$2.label = i - IntCompanionObject.MIN_VALUE;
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
                    dpayDeviceIdHelper$Companion$updateList$2.L$0 = this;
                    dpayDeviceIdHelper$Companion$updateList$2.L$1 = dpayDeviceIdHelper;
                    dpayDeviceIdHelper$Companion$updateList$2.L$2 = str;
                    dpayDeviceIdHelper$Companion$updateList$2.label = 1;
                    Object objUpdateList = updateList(mmeController, str, dpayDeviceIdHelper$Companion$updateList$2);
                    this = objUpdateList;
                } else {
                    if (i2 == 1) {
                        str = (String) dpayDeviceIdHelper$Companion$updateList$2.L$2;
                        dpayDeviceIdHelper = (DpayDeviceIdHelper) dpayDeviceIdHelper$Companion$updateList$2.L$1;
                        Companion companion = (Companion) dpayDeviceIdHelper$Companion$updateList$2.L$0;
                        ResultKt.throwOnFailure(obj);
                        this = companion;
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
                    dpayDeviceIdHelper$Companion$updateList$2.L$0 = null;
                    dpayDeviceIdHelper$Companion$updateList$2.L$1 = null;
                    dpayDeviceIdHelper$Companion$updateList$2.L$2 = null;
                    dpayDeviceIdHelper$Companion$updateList$2.label = 2;
                } else {
                    throw e;
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
        /* JADX WARN: Code duplicated, block: B:65:0x0238  */
        /* JADX WARN: Code duplicated, block: B:8:0x001c  */
        public final Object newInstance(Context context, DpayErrorLogger dpayErrorLogger, Continuation<? super DpayDeviceIdHelper> continuation) throws UninitializedPropertyAccessException {
            DpayDeviceIdHelper$Companion$newInstance$1 dpayDeviceIdHelper$Companion$newInstance$1;
            DpayDeviceIdHelper dpayDeviceIdHelper;
            boolean z;
            DpayDeviceIdHelper dpayDeviceIdHelper2;
            long j;
            DpayDeviceIdPerfMetric dpayDeviceIdPerfMetric;
            DpayDeviceIdHelper dpayDeviceIdHelper3;
            Companion companion;
            String str;
            DpayErrorLogger dpayErrorLogger2;
            DpayDeviceIdHelper dpayDeviceIdHelper4;
            DpayDeviceIdPerfMetric dpayDeviceIdPerfMetric2;
            Companion companion2;
            String serverUrl;
            String getFraudTransactionId;
            long j2;
            DpayErrorLogger dpayErrorLogger3 = dpayErrorLogger;
            if (continuation instanceof DpayDeviceIdHelper$Companion$newInstance$1) {
                dpayDeviceIdHelper$Companion$newInstance$1 = (DpayDeviceIdHelper$Companion$newInstance$1) continuation;
                int i = dpayDeviceIdHelper$Companion$newInstance$1.label;
                if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                    dpayDeviceIdHelper$Companion$newInstance$1.label = i - IntCompanionObject.MIN_VALUE;
                } else {
                    dpayDeviceIdHelper$Companion$newInstance$1 = new DpayDeviceIdHelper$Companion$newInstance$1(this, continuation);
                }
            } else {
                dpayDeviceIdHelper$Companion$newInstance$1 = new DpayDeviceIdHelper$Companion$newInstance$1(this, continuation);
            }
            DpayDeviceIdHelper$Companion$newInstance$1 dpayDeviceIdHelper$Companion$newInstance$2 = dpayDeviceIdHelper$Companion$newInstance$1;
            Object obj = dpayDeviceIdHelper$Companion$newInstance$2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = dpayDeviceIdHelper$Companion$newInstance$2.label;
            String str2 = ", ";
            try {
                try {
                    try {
                        if (i2 == 0) {
                            ResultKt.throwOnFailure(obj);
                            dpayDeviceIdHelper2 = new DpayDeviceIdHelper();
                            DpayDeviceIdPerfMetric dpayDeviceIdPerfMetric3 = new DpayDeviceIdPerfMetric(0L, 0L, 0L, 7, null);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            try {
                                dpayDeviceIdHelper2.setLogger(dpayErrorLogger3);
                                dpayDeviceIdHelper2.setMmeController(MMEController.Companion.getInstanceSuspendable(context));
                                CardValidator cardValidator = CardValidator.INSTANCE;
                                String fraudDeviceIdAccountId = cardValidator.getFinancialSettingsHelper().getFraudDeviceIdAccountId();
                                if (fraudDeviceIdAccountId == null) {
                                    fraudDeviceIdAccountId = "";
                                }
                                dpayDeviceIdHelper2.setAccountGuid(fraudDeviceIdAccountId);
                                String string = UUID.randomUUID().toString();
                                Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
                                dpayDeviceIdHelper2.setTId(string);
                                String fraudDeviceIdLogUrl = cardValidator.getFinancialSettingsHelper().getFraudDeviceIdLogUrl();
                                if (fraudDeviceIdLogUrl == null) {
                                    fraudDeviceIdLogUrl = "";
                                }
                                dpayDeviceIdHelper2.setServerUrl(fraudDeviceIdLogUrl);
                                InputStream stream = context.getResources().openRawResource(R.raw.server_keys_message_hosted);
                                try {
                                    Intrinsics.checkNotNullExpressionValue(stream, "stream");
                                    byte[] bytes = ByteStreamsKt.readBytes(stream);
                                    CloseableKt.closeFinally(stream, null);
                                    LogInstrumentation.d(dpayDeviceIdHelper2.getTAG(), "Initializing, Transaction Id = " + dpayDeviceIdHelper2.getGetFraudTransactionId());
                                    Companion companion3 = DpayDeviceIdHelper.INSTANCE;
                                    String accountGuid = dpayDeviceIdHelper2.getAccountGuid();
                                    String fraudDeviceIdAppId = cardValidator.getFinancialSettingsHelper().getFraudDeviceIdAppId();
                                    String serverUrl2 = dpayDeviceIdHelper2.getServerUrl();
                                    dpayDeviceIdHelper$Companion$newInstance$2.L$0 = dpayErrorLogger3;
                                    dpayDeviceIdHelper$Companion$newInstance$2.L$1 = dpayDeviceIdHelper2;
                                    dpayDeviceIdHelper$Companion$newInstance$2.L$2 = dpayDeviceIdPerfMetric3;
                                    dpayDeviceIdHelper$Companion$newInstance$2.L$3 = dpayDeviceIdHelper2;
                                    dpayDeviceIdHelper$Companion$newInstance$2.L$4 = dpayDeviceIdHelper2;
                                    dpayDeviceIdHelper$Companion$newInstance$2.J$0 = jCurrentTimeMillis;
                                    dpayDeviceIdHelper$Companion$newInstance$2.label = 1;
                                    j = jCurrentTimeMillis;
                                    if (companion3.init(dpayDeviceIdHelper2, accountGuid, bytes, fraudDeviceIdAppId, serverUrl2, dpayDeviceIdHelper$Companion$newInstance$2) != coroutine_suspended) {
                                        dpayDeviceIdPerfMetric = dpayDeviceIdPerfMetric3;
                                        dpayDeviceIdHelper3 = dpayDeviceIdHelper2;
                                        dpayDeviceIdHelper = dpayDeviceIdHelper3;
                                    }
                                    return coroutine_suspended;
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        try {
                                            CloseableKt.closeFinally(stream, th);
                                            throw th2;
                                        } catch (Exception e) {
                                            e = e;
                                            dpayDeviceIdHelper = dpayDeviceIdHelper2;
                                            z = true;
                                            dpayDeviceIdHelper._failedToLoad = z;
                                            LogInstrumentation.e(dpayDeviceIdHelper.getTAG(), "General Exception, error = " + e.getMessage() + str2 + e.getCause());
                                            dpayErrorLogger3.sendDeviceErrorLogs(dpayDeviceIdHelper.getERROR_TAG(), 2, "General Exception, error = " + e.getMessage() + str2 + e.getCause());
                                            return dpayDeviceIdHelper;
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                e = e2;
                            }
                        } else {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    if (i2 != 3) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    j2 = dpayDeviceIdHelper$Companion$newInstance$2.J$0;
                                    DpayDeviceIdHelper dpayDeviceIdHelper5 = (DpayDeviceIdHelper) dpayDeviceIdHelper$Companion$newInstance$2.L$4;
                                    dpayDeviceIdPerfMetric2 = (DpayDeviceIdPerfMetric) dpayDeviceIdHelper$Companion$newInstance$2.L$2;
                                    DpayDeviceIdHelper dpayDeviceIdHelper6 = (DpayDeviceIdHelper) dpayDeviceIdHelper$Companion$newInstance$2.L$1;
                                    DpayErrorLogger dpayErrorLogger4 = (DpayErrorLogger) dpayDeviceIdHelper$Companion$newInstance$2.L$0;
                                    try {
                                        ResultKt.throwOnFailure(obj);
                                        dpayDeviceIdHelper = dpayDeviceIdHelper6;
                                        dpayDeviceIdHelper2 = dpayDeviceIdHelper5;
                                        dpayErrorLogger3 = dpayErrorLogger4;
                                        DpayDeviceIdPerfMetric dpayDeviceIdPerfMetric4 = dpayDeviceIdPerfMetric2;
                                        dpayDeviceIdPerfMetric4.setSent(DpayDeviceIdHelper.INSTANCE.getTimeDiffFromNow(j2));
                                        dpayDeviceIdHelper2._sentLogs = true;
                                        dpayErrorLogger3.sendDeviceLogs(dpayDeviceIdHelper2.getSUCCESS_TAG(), 4, new DpayLogMessage(null, dpayDeviceIdHelper2.getGetFraudTransactionId(), dpayDeviceIdPerfMetric4, null, 9, null));
                                        return dpayDeviceIdHelper;
                                    } catch (Exception e3) {
                                        e = e3;
                                        dpayDeviceIdHelper = dpayDeviceIdHelper6;
                                        str = ", ";
                                        dpayDeviceIdHelper2 = dpayDeviceIdHelper5;
                                        dpayErrorLogger3 = dpayErrorLogger4;
                                        LogInstrumentation.d(dpayDeviceIdHelper2.getTAG(), "Send Longs Exception, error = " + e.getMessage() + str + e.getCause());
                                        dpayErrorLogger3.sendDeviceErrorLogs(dpayDeviceIdHelper.getERROR_TAG(), 2, "Send Longs Exception, error = " + e.getMessage() + str + e.getCause());
                                        dpayDeviceIdHelper._failedToLoad = true;
                                        return dpayDeviceIdHelper;
                                    }
                                }
                                long j3 = dpayDeviceIdHelper$Companion$newInstance$2.J$0;
                                dpayDeviceIdHelper4 = (DpayDeviceIdHelper) dpayDeviceIdHelper$Companion$newInstance$2.L$4;
                                dpayDeviceIdHelper3 = (DpayDeviceIdHelper) dpayDeviceIdHelper$Companion$newInstance$2.L$3;
                                dpayDeviceIdPerfMetric = (DpayDeviceIdPerfMetric) dpayDeviceIdHelper$Companion$newInstance$2.L$2;
                                dpayDeviceIdHelper = (DpayDeviceIdHelper) dpayDeviceIdHelper$Companion$newInstance$2.L$1;
                                DpayErrorLogger dpayErrorLogger5 = (DpayErrorLogger) dpayDeviceIdHelper$Companion$newInstance$2.L$0;
                                try {
                                    ResultKt.throwOnFailure(obj);
                                    j = j3;
                                    dpayErrorLogger2 = dpayErrorLogger5;
                                    str = ", ";
                                    try {
                                        LogInstrumentation.d(dpayDeviceIdHelper4.getTAG(), "List Updated, Transaction Id = " + dpayDeviceIdHelper4.getGetFraudTransactionId());
                                        DpayErrorLogger dpayErrorLogger6 = dpayErrorLogger2;
                                        dpayDeviceIdHelper2 = dpayDeviceIdHelper4;
                                        dpayErrorLogger3 = dpayErrorLogger6;
                                    } catch (Exception e4) {
                                        e = e4;
                                        DpayErrorLogger dpayErrorLogger7 = dpayErrorLogger2;
                                        dpayDeviceIdHelper2 = dpayDeviceIdHelper4;
                                        dpayErrorLogger3 = dpayErrorLogger7;
                                        LogInstrumentation.d(dpayDeviceIdHelper2.getTAG(), "Update List Exception, error = " + e.getMessage() + str + e.getCause());
                                        dpayErrorLogger3.sendDeviceErrorLogs(dpayDeviceIdHelper.getERROR_TAG(), 2, "Update List Exception, error = " + e.getMessage() + str + e.getCause());
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                    j = j3;
                                    dpayDeviceIdHelper2 = dpayDeviceIdHelper4;
                                    dpayErrorLogger3 = dpayErrorLogger5;
                                    str = ", ";
                                    LogInstrumentation.d(dpayDeviceIdHelper2.getTAG(), "Update List Exception, error = " + e.getMessage() + str + e.getCause());
                                    dpayErrorLogger3.sendDeviceErrorLogs(dpayDeviceIdHelper.getERROR_TAG(), 2, "Update List Exception, error = " + e.getMessage() + str + e.getCause());
                                    dpayDeviceIdPerfMetric2 = dpayDeviceIdPerfMetric;
                                    companion2 = DpayDeviceIdHelper.INSTANCE;
                                    dpayDeviceIdPerfMetric2.setUpdate(companion2.getTimeDiffFromNow(j));
                                    serverUrl = dpayDeviceIdHelper2.getServerUrl();
                                    getFraudTransactionId = dpayDeviceIdHelper2.getGetFraudTransactionId();
                                    dpayDeviceIdHelper$Companion$newInstance$2.L$0 = dpayErrorLogger3;
                                    dpayDeviceIdHelper$Companion$newInstance$2.L$1 = dpayDeviceIdHelper;
                                    dpayDeviceIdHelper$Companion$newInstance$2.L$2 = dpayDeviceIdPerfMetric2;
                                    dpayDeviceIdHelper$Companion$newInstance$2.L$3 = dpayDeviceIdHelper3;
                                    dpayDeviceIdHelper$Companion$newInstance$2.L$4 = dpayDeviceIdHelper2;
                                    dpayDeviceIdHelper$Companion$newInstance$2.J$0 = j;
                                    dpayDeviceIdHelper$Companion$newInstance$2.label = 3;
                                    if (companion2.sendLogs(dpayDeviceIdHelper2, serverUrl, getFraudTransactionId, dpayDeviceIdHelper$Companion$newInstance$2) != coroutine_suspended) {
                                        j2 = j;
                                        DpayDeviceIdPerfMetric dpayDeviceIdPerfMetric5 = dpayDeviceIdPerfMetric2;
                                        dpayDeviceIdPerfMetric5.setSent(DpayDeviceIdHelper.INSTANCE.getTimeDiffFromNow(j2));
                                        dpayDeviceIdHelper2._sentLogs = true;
                                        dpayErrorLogger3.sendDeviceLogs(dpayDeviceIdHelper2.getSUCCESS_TAG(), 4, new DpayLogMessage(null, dpayDeviceIdHelper2.getGetFraudTransactionId(), dpayDeviceIdPerfMetric5, null, 9, null));
                                        return dpayDeviceIdHelper;
                                    }
                                    return coroutine_suspended;
                                }
                                dpayDeviceIdPerfMetric2 = dpayDeviceIdPerfMetric;
                                companion2 = DpayDeviceIdHelper.INSTANCE;
                                dpayDeviceIdPerfMetric2.setUpdate(companion2.getTimeDiffFromNow(j));
                                try {
                                    serverUrl = dpayDeviceIdHelper2.getServerUrl();
                                    getFraudTransactionId = dpayDeviceIdHelper2.getGetFraudTransactionId();
                                    dpayDeviceIdHelper$Companion$newInstance$2.L$0 = dpayErrorLogger3;
                                    dpayDeviceIdHelper$Companion$newInstance$2.L$1 = dpayDeviceIdHelper;
                                    dpayDeviceIdHelper$Companion$newInstance$2.L$2 = dpayDeviceIdPerfMetric2;
                                    dpayDeviceIdHelper$Companion$newInstance$2.L$3 = dpayDeviceIdHelper3;
                                    dpayDeviceIdHelper$Companion$newInstance$2.L$4 = dpayDeviceIdHelper2;
                                    dpayDeviceIdHelper$Companion$newInstance$2.J$0 = j;
                                    dpayDeviceIdHelper$Companion$newInstance$2.label = 3;
                                    if (companion2.sendLogs(dpayDeviceIdHelper2, serverUrl, getFraudTransactionId, dpayDeviceIdHelper$Companion$newInstance$2) != coroutine_suspended) {
                                        j2 = j;
                                        DpayDeviceIdPerfMetric dpayDeviceIdPerfMetric6 = dpayDeviceIdPerfMetric2;
                                        dpayDeviceIdPerfMetric6.setSent(DpayDeviceIdHelper.INSTANCE.getTimeDiffFromNow(j2));
                                        dpayDeviceIdHelper2._sentLogs = true;
                                        dpayErrorLogger3.sendDeviceLogs(dpayDeviceIdHelper2.getSUCCESS_TAG(), 4, new DpayLogMessage(null, dpayDeviceIdHelper2.getGetFraudTransactionId(), dpayDeviceIdPerfMetric6, null, 9, null));
                                        return dpayDeviceIdHelper;
                                    }
                                    return coroutine_suspended;
                                } catch (Exception e6) {
                                    e = e6;
                                    LogInstrumentation.d(dpayDeviceIdHelper2.getTAG(), "Send Longs Exception, error = " + e.getMessage() + str + e.getCause());
                                    dpayErrorLogger3.sendDeviceErrorLogs(dpayDeviceIdHelper.getERROR_TAG(), 2, "Send Longs Exception, error = " + e.getMessage() + str + e.getCause());
                                    dpayDeviceIdHelper._failedToLoad = true;
                                    return dpayDeviceIdHelper;
                                }
                            }
                            long j4 = dpayDeviceIdHelper$Companion$newInstance$2.J$0;
                            DpayDeviceIdHelper dpayDeviceIdHelper7 = (DpayDeviceIdHelper) dpayDeviceIdHelper$Companion$newInstance$2.L$4;
                            dpayDeviceIdHelper3 = (DpayDeviceIdHelper) dpayDeviceIdHelper$Companion$newInstance$2.L$3;
                            dpayDeviceIdPerfMetric = (DpayDeviceIdPerfMetric) dpayDeviceIdHelper$Companion$newInstance$2.L$2;
                            dpayDeviceIdHelper = (DpayDeviceIdHelper) dpayDeviceIdHelper$Companion$newInstance$2.L$1;
                            DpayErrorLogger dpayErrorLogger8 = (DpayErrorLogger) dpayDeviceIdHelper$Companion$newInstance$2.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                j = j4;
                                dpayDeviceIdHelper2 = dpayDeviceIdHelper7;
                                dpayErrorLogger3 = dpayErrorLogger8;
                            } catch (Exception e7) {
                                e = e7;
                                dpayErrorLogger3 = dpayErrorLogger8;
                                z = true;
                                str2 = ", ";
                                dpayDeviceIdHelper._failedToLoad = z;
                                LogInstrumentation.e(dpayDeviceIdHelper.getTAG(), "General Exception, error = " + e.getMessage() + str2 + e.getCause());
                                dpayErrorLogger3.sendDeviceErrorLogs(dpayDeviceIdHelper.getERROR_TAG(), 2, "General Exception, error = " + e.getMessage() + str2 + e.getCause());
                                return dpayDeviceIdHelper;
                            }
                        }
                        String serverUrl3 = dpayDeviceIdHelper2.getServerUrl();
                        dpayDeviceIdHelper$Companion$newInstance$2.L$0 = dpayErrorLogger3;
                        dpayDeviceIdHelper$Companion$newInstance$2.L$1 = dpayDeviceIdHelper;
                        dpayDeviceIdHelper$Companion$newInstance$2.L$2 = dpayDeviceIdPerfMetric;
                        dpayDeviceIdHelper$Companion$newInstance$2.L$3 = dpayDeviceIdHelper3;
                        dpayDeviceIdHelper$Companion$newInstance$2.L$4 = dpayDeviceIdHelper2;
                        dpayDeviceIdHelper$Companion$newInstance$2.J$0 = j;
                        dpayDeviceIdHelper$Companion$newInstance$2.label = 2;
                        if (companion.updateList(dpayDeviceIdHelper2, serverUrl3, dpayDeviceIdHelper$Companion$newInstance$2) != coroutine_suspended) {
                            DpayDeviceIdHelper dpayDeviceIdHelper8 = dpayDeviceIdHelper2;
                            dpayErrorLogger2 = dpayErrorLogger3;
                            dpayDeviceIdHelper4 = dpayDeviceIdHelper8;
                            LogInstrumentation.d(dpayDeviceIdHelper4.getTAG(), "List Updated, Transaction Id = " + dpayDeviceIdHelper4.getGetFraudTransactionId());
                            DpayErrorLogger dpayErrorLogger9 = dpayErrorLogger2;
                            dpayDeviceIdHelper2 = dpayDeviceIdHelper4;
                            dpayErrorLogger3 = dpayErrorLogger9;
                            dpayDeviceIdPerfMetric2 = dpayDeviceIdPerfMetric;
                            companion2 = DpayDeviceIdHelper.INSTANCE;
                            dpayDeviceIdPerfMetric2.setUpdate(companion2.getTimeDiffFromNow(j));
                            serverUrl = dpayDeviceIdHelper2.getServerUrl();
                            getFraudTransactionId = dpayDeviceIdHelper2.getGetFraudTransactionId();
                            dpayDeviceIdHelper$Companion$newInstance$2.L$0 = dpayErrorLogger3;
                            dpayDeviceIdHelper$Companion$newInstance$2.L$1 = dpayDeviceIdHelper;
                            dpayDeviceIdHelper$Companion$newInstance$2.L$2 = dpayDeviceIdPerfMetric2;
                            dpayDeviceIdHelper$Companion$newInstance$2.L$3 = dpayDeviceIdHelper3;
                            dpayDeviceIdHelper$Companion$newInstance$2.L$4 = dpayDeviceIdHelper2;
                            dpayDeviceIdHelper$Companion$newInstance$2.J$0 = j;
                            dpayDeviceIdHelper$Companion$newInstance$2.label = 3;
                            if (companion2.sendLogs(dpayDeviceIdHelper2, serverUrl, getFraudTransactionId, dpayDeviceIdHelper$Companion$newInstance$2) != coroutine_suspended) {
                                j2 = j;
                                DpayDeviceIdPerfMetric dpayDeviceIdPerfMetric7 = dpayDeviceIdPerfMetric2;
                                dpayDeviceIdPerfMetric7.setSent(DpayDeviceIdHelper.INSTANCE.getTimeDiffFromNow(j2));
                                dpayDeviceIdHelper2._sentLogs = true;
                                dpayErrorLogger3.sendDeviceLogs(dpayDeviceIdHelper2.getSUCCESS_TAG(), 4, new DpayLogMessage(null, dpayDeviceIdHelper2.getGetFraudTransactionId(), dpayDeviceIdPerfMetric7, null, 9, null));
                                return dpayDeviceIdHelper;
                            }
                        }
                    } catch (Exception e8) {
                        e = e8;
                        LogInstrumentation.d(dpayDeviceIdHelper2.getTAG(), "Update List Exception, error = " + e.getMessage() + str + e.getCause());
                        dpayErrorLogger3.sendDeviceErrorLogs(dpayDeviceIdHelper.getERROR_TAG(), 2, "Update List Exception, error = " + e.getMessage() + str + e.getCause());
                        dpayDeviceIdPerfMetric2 = dpayDeviceIdPerfMetric;
                        companion2 = DpayDeviceIdHelper.INSTANCE;
                        dpayDeviceIdPerfMetric2.setUpdate(companion2.getTimeDiffFromNow(j));
                        serverUrl = dpayDeviceIdHelper2.getServerUrl();
                        getFraudTransactionId = dpayDeviceIdHelper2.getGetFraudTransactionId();
                        dpayDeviceIdHelper$Companion$newInstance$2.L$0 = dpayErrorLogger3;
                        dpayDeviceIdHelper$Companion$newInstance$2.L$1 = dpayDeviceIdHelper;
                        dpayDeviceIdHelper$Companion$newInstance$2.L$2 = dpayDeviceIdPerfMetric2;
                        dpayDeviceIdHelper$Companion$newInstance$2.L$3 = dpayDeviceIdHelper3;
                        dpayDeviceIdHelper$Companion$newInstance$2.L$4 = dpayDeviceIdHelper2;
                        dpayDeviceIdHelper$Companion$newInstance$2.J$0 = j;
                        dpayDeviceIdHelper$Companion$newInstance$2.label = 3;
                        if (companion2.sendLogs(dpayDeviceIdHelper2, serverUrl, getFraudTransactionId, dpayDeviceIdHelper$Companion$newInstance$2) != coroutine_suspended) {
                            j2 = j;
                            DpayDeviceIdPerfMetric dpayDeviceIdPerfMetric8 = dpayDeviceIdPerfMetric2;
                            dpayDeviceIdPerfMetric8.setSent(DpayDeviceIdHelper.INSTANCE.getTimeDiffFromNow(j2));
                            dpayDeviceIdHelper2._sentLogs = true;
                            dpayErrorLogger3.sendDeviceLogs(dpayDeviceIdHelper2.getSUCCESS_TAG(), 4, new DpayLogMessage(null, dpayDeviceIdHelper2.getGetFraudTransactionId(), dpayDeviceIdPerfMetric8, null, 9, null));
                            return dpayDeviceIdHelper;
                        }
                        return coroutine_suspended;
                    }
                    companion = DpayDeviceIdHelper.INSTANCE;
                    str = ", ";
                    dpayDeviceIdPerfMetric.setReady(companion.getTimeDiffFromNow(j));
                    return coroutine_suspended;
                } catch (Exception e9) {
                    e = e9;
                    str2 = ", ";
                    z = true;
                    dpayDeviceIdHelper._failedToLoad = z;
                    LogInstrumentation.e(dpayDeviceIdHelper.getTAG(), "General Exception, error = " + e.getMessage() + str2 + e.getCause());
                    dpayErrorLogger3.sendDeviceErrorLogs(dpayDeviceIdHelper.getERROR_TAG(), 2, "General Exception, error = " + e.getMessage() + str2 + e.getCause());
                    return dpayDeviceIdHelper;
                }
            } catch (Exception e10) {
                e = e10;
            }
        }
    }

    /* JADX INFO: compiled from: DpayDeviceIdHelper.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u0018R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u0018R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper$DpayLogMessage;", "Ljava/io/Serializable;", "", "error", "deviceTid", "Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper$DpayDeviceIdPerfMetric;", "perfMs", "", "providedFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper$DpayDeviceIdPerfMetric;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getError", "setError", "(Ljava/lang/String;)V", "getDeviceTid", "setDeviceTid", "Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper$DpayDeviceIdPerfMetric;", "getPerfMs", "()Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper$DpayDeviceIdPerfMetric;", "setPerfMs", "(Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper$DpayDeviceIdPerfMetric;)V", "Ljava/util/List;", "getProvidedFields", "()Ljava/util/List;", "setProvidedFields", "(Ljava/util/List;)V", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class DpayLogMessage implements Serializable {
        private String deviceTid;
        private String error;
        private DpayDeviceIdPerfMetric perfMs;
        private List<String> providedFields;

        public DpayLogMessage() {
            this(null, null, null, null, 15, null);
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
            return "DpayLogMessage(error=" + this.error + ", deviceTid=" + this.deviceTid + ", perfMs=" + this.perfMs + ", providedFields=" + this.providedFields + ')';
        }

        public DpayLogMessage(String str, String str2, DpayDeviceIdPerfMetric dpayDeviceIdPerfMetric, List<String> list) {
            this.error = str;
            this.deviceTid = str2;
            this.perfMs = dpayDeviceIdPerfMetric;
            this.providedFields = list;
        }

        public /* synthetic */ DpayLogMessage(String str, String str2, DpayDeviceIdPerfMetric dpayDeviceIdPerfMetric, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : dpayDeviceIdPerfMetric, (i & 8) != 0 ? null : list);
        }
    }

    /* JADX INFO: compiled from: DpayDeviceIdHelper.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/paymentsui/utils/DpayDeviceIdHelper$DpayDeviceIdPerfMetric;", "Ljava/io/Serializable;", "", "ready", "sent", "update", "<init>", "(JJJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getReady", "()J", "setReady", "(J)V", "getSent", "setSent", "getUpdate", "setUpdate", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class DpayDeviceIdPerfMetric implements Serializable {
        private long ready;
        private long sent;
        private long update;

        public DpayDeviceIdPerfMetric() {
            this(0L, 0L, 0L, 7, null);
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
            return "DpayDeviceIdPerfMetric(ready=" + this.ready + ", sent=" + this.sent + ", update=" + this.update + ')';
        }

        public DpayDeviceIdPerfMetric(long j, long j2, long j3) {
            this.ready = j;
            this.sent = j2;
            this.update = j3;
        }

        public /* synthetic */ DpayDeviceIdPerfMetric(long j, long j2, long j3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? 0L : j2, (i & 4) != 0 ? 0L : j3);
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
    }
}
