package com.disney.id.android;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.tracker.EventAction;
import com.disney.id.android.tracker.Tracker;
import com.disney.id.android.tracker.TrackerEventKey;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;

/* JADX INFO: compiled from: OneID.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@DebugMetadata(c = "com.disney.id.android.OneID$Companion$initialize$2$4$1", f = "OneID.kt", i = {0}, l = {416, 429}, m = "invokeSuspend", n = {"transactionEventKey"}, s = {"L$0"})
final class OneID$Companion$initialize$2$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ OneIDListener $delegate;
    final /* synthetic */ String $email;
    final /* synthetic */ TrackerEventKey $initializationEventKey;
    final /* synthetic */ Ref.BooleanRef $scalpBundleRefreshed;
    final /* synthetic */ OneID $this_apply;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OneID$Companion$initialize$2$4$1(OneID oneID, TrackerEventKey trackerEventKey, Context context, String str, OneIDListener oneIDListener, Ref.BooleanRef booleanRef, Continuation<? super OneID$Companion$initialize$2$4$1> continuation) {
        super(2, continuation);
        this.$this_apply = oneID;
        this.$initializationEventKey = trackerEventKey;
        this.$context = context;
        this.$email = str;
        this.$delegate = oneIDListener;
        this.$scalpBundleRefreshed = booleanRef;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OneID$Companion$initialize$2$4$1(this.$this_apply, this.$initializationEventKey, this.$context, this.$email, this.$delegate, this.$scalpBundleRefreshed, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:30:0x0124  */
    /* JADX WARN: Instruction removed from duplicated block: B:29:0x00eb, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    public final Object invokeSuspend(Object obj) throws JSONException {
        ConfigData configData;
        TrackerEventKey trackerEventKey;
        Context context;
        final OneIDListener oneIDListener;
        Object objInitializeBundle;
        final OneID oneID;
        String str;
        final TrackerEventKey trackerEventKey2;
        Ref.BooleanRef booleanRef;
        Object objLoadSCALP;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TrackerEventKey trackerEventKeyStartTransactionEvent$default = Tracker.DefaultImpls.startTransactionEvent$default(this.$this_apply.getTracker$OneID_release(), this.$initializationEventKey.getId(), EventAction.LOG_GET_CONFIG_DATA, this.$this_apply.getSwid$OneID_release().get(), "from(expiredsession)", null, 16, null);
                SCALPBundle scalpBundleDownloader$OneID_release = this.$this_apply.getScalpBundleDownloader$OneID_release();
                this.L$0 = trackerEventKeyStartTransactionEvent$default;
                this.label = 1;
                objLoadSCALP = scalpBundleDownloader$OneID_release.loadSCALP(trackerEventKeyStartTransactionEvent$default, this);
                i = trackerEventKeyStartTransactionEvent$default;
                if (objLoadSCALP == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                TrackerEventKey trackerEventKey3 = (TrackerEventKey) this.L$0;
                ResultKt.throwOnFailure(obj);
                objLoadSCALP = obj;
                i = trackerEventKey3;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                booleanRef = (Ref.BooleanRef) this.L$5;
                TrackerEventKey trackerEventKey4 = (TrackerEventKey) this.L$4;
                OneIDListener oneIDListener2 = (OneIDListener) this.L$3;
                str = (String) this.L$2;
                Context context2 = (Context) this.L$1;
                OneID oneID2 = (OneID) this.L$0;
                ResultKt.throwOnFailure(obj);
                oneIDListener = oneIDListener2;
                context = context2;
                oneID = oneID2;
                trackerEventKey2 = trackerEventKey4;
                objInitializeBundle = obj;
            }
            if (((Boolean) objInitializeBundle).booleanValue()) {
                if (oneID.getScalpController$OneID_release().isExpiredNotificationEnabled()) {
                    Context context3 = context;
                    OneIDCallback<GuestCallbackData> oneIDCallback = new OneIDCallback<GuestCallbackData>() { // from class: com.disney.id.android.OneID$Companion$initialize$2$4$1$1$callback$1
                        @Override // com.disney.id.android.OneIDCallback
                        public void onSuccess(GuestCallbackData data) {
                            Token token$OneID_release;
                            Intrinsics.checkNotNullParameter(data, Guest.DATA);
                            InitializationCallbackHolder initializationCallbackHolder$OneID_release = oneID.getInitializationCallbackHolder$OneID_release();
                            OneIDState oneIDState = OneIDState.Ready;
                            initializationCallbackHolder$OneID_release.reportState(oneIDState);
                            Tracker.DefaultImpls.finishEvent$default(oneID.getTracker$OneID_release(), trackerEventKey2, false, null, null, "oneidstate(" + oneIDState + ")", false, 44, null);
                            String refreshToken = null;
                            oneID.getInitializationCallbackHolder$OneID_release().setTrackerEventKey(null);
                            Guest guest = data.getGuest();
                            if (guest != null && (token$OneID_release = guest.getToken$OneID_release()) != null) {
                                refreshToken = token$OneID_release.getRefreshToken();
                            }
                            if (refreshToken != null) {
                                oneIDListener.onTokenRefreshSuccess();
                            } else {
                                oneIDListener.onLogout();
                                refreshToken = "refresh token not found";
                            }
                            Logger logger$OneID_release = oneID.getLogger$OneID_release();
                            String str2 = OneID.TAG;
                            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$cp(...)");
                            Logger.DefaultImpls.i$default(logger$OneID_release, str2, "Refresh token: " + refreshToken, null, 4, null);
                        }

                        @Override // com.disney.id.android.OneIDCallback
                        public void onFailure(GuestCallbackData data) {
                            Intrinsics.checkNotNullParameter(data, Guest.DATA);
                            InitializationCallbackHolder initializationCallbackHolder$OneID_release = oneID.getInitializationCallbackHolder$OneID_release();
                            OneIDState oneIDState = OneIDState.Ready;
                            initializationCallbackHolder$OneID_release.reportState(oneIDState);
                            oneIDListener.onLogout();
                            Logger logger$OneID_release = oneID.getLogger$OneID_release();
                            String str2 = OneID.TAG;
                            Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$cp(...)");
                            Logger.DefaultImpls.e$default(logger$OneID_release, str2, "Launching lightbox failed : " + data.getError(), null, 4, null);
                            Tracker.DefaultImpls.finishEvent$default(oneID.getTracker$OneID_release(), trackerEventKey2, false, null, null, "oneidstate(" + oneIDState + ")", false, 44, null);
                            oneID.getInitializationCallbackHolder$OneID_release().setTrackerEventKey(null);
                        }
                    };
                    Context applicationContext = context3.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    OneID.launchExpiredSessionFlow$default(oneID, applicationContext, str, oneIDCallback, null, 8, null);
                } else {
                    InitializationCallbackHolder initializationCallbackHolder$OneID_release = oneID.getInitializationCallbackHolder$OneID_release();
                    OneIDState oneIDState = OneIDState.Ready;
                    initializationCallbackHolder$OneID_release.reportState(oneIDState);
                    oneIDListener.onLogout();
                    Tracker.DefaultImpls.finishEvent$default(oneID.getTracker$OneID_release(), trackerEventKey2, false, null, null, "oneidstate(" + oneIDState + ")", false, 44, null);
                    oneID.getInitializationCallbackHolder$OneID_release().setTrackerEventKey(null);
                }
            } else {
                booleanRef.element = false;
                Logger logger$OneID_release = oneID.getLogger$OneID_release();
                String str2 = OneID.TAG;
                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$cp(...)");
                Logger.DefaultImpls.e$default(logger$OneID_release, str2, "Bundler refresh failed", null, 4, null);
            }
            return Unit.INSTANCE;
            configData = (ConfigData) objLoadSCALP;
            trackerEventKey = i;
        } catch (Throwable unused) {
            Logger logger$OneID_release2 = this.$this_apply.getLogger$OneID_release();
            String str3 = OneID.TAG;
            Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$cp(...)");
            Logger.DefaultImpls.e$default(logger$OneID_release2, str3, "SCALP refresh failed", null, 4, null);
            configData = null;
            trackerEventKey = i;
        }
        if (configData != null) {
            OneID oneID3 = this.$this_apply;
            context = this.$context;
            String str4 = this.$email;
            oneIDListener = this.$delegate;
            TrackerEventKey trackerEventKey5 = this.$initializationEventKey;
            Ref.BooleanRef booleanRef2 = this.$scalpBundleRefreshed;
            SCALPBundle scalpBundleDownloader$OneID_release2 = oneID3.getScalpBundleDownloader$OneID_release();
            this.L$0 = oneID3;
            this.L$1 = context;
            this.L$2 = str4;
            this.L$3 = oneIDListener;
            this.L$4 = trackerEventKey5;
            this.L$5 = booleanRef2;
            this.label = 2;
            objInitializeBundle = scalpBundleDownloader$OneID_release2.initializeBundle(trackerEventKey, configData, this);
            if (objInitializeBundle != coroutine_suspended) {
                oneID = oneID3;
                str = str4;
                trackerEventKey2 = trackerEventKey5;
                booleanRef = booleanRef2;
                if (((Boolean) objInitializeBundle).booleanValue()) {
                    if (oneID.getScalpController$OneID_release().isExpiredNotificationEnabled()) {
                        Context context4 = context;
                        OneIDCallback<GuestCallbackData> oneIDCallback2 = new OneIDCallback<GuestCallbackData>() { // from class: com.disney.id.android.OneID$Companion$initialize$2$4$1$1$callback$1
                            @Override // com.disney.id.android.OneIDCallback
                            public void onSuccess(GuestCallbackData data) {
                                Token token$OneID_release;
                                Intrinsics.checkNotNullParameter(data, Guest.DATA);
                                InitializationCallbackHolder initializationCallbackHolder$OneID_release2 = oneID.getInitializationCallbackHolder$OneID_release();
                                OneIDState oneIDState2 = OneIDState.Ready;
                                initializationCallbackHolder$OneID_release2.reportState(oneIDState2);
                                Tracker.DefaultImpls.finishEvent$default(oneID.getTracker$OneID_release(), trackerEventKey2, false, null, null, "oneidstate(" + oneIDState2 + ")", false, 44, null);
                                String refreshToken = null;
                                oneID.getInitializationCallbackHolder$OneID_release().setTrackerEventKey(null);
                                Guest guest = data.getGuest();
                                if (guest != null && (token$OneID_release = guest.getToken$OneID_release()) != null) {
                                    refreshToken = token$OneID_release.getRefreshToken();
                                }
                                if (refreshToken != null) {
                                    oneIDListener.onTokenRefreshSuccess();
                                } else {
                                    oneIDListener.onLogout();
                                    refreshToken = "refresh token not found";
                                }
                                Logger logger$OneID_release3 = oneID.getLogger$OneID_release();
                                String str5 = OneID.TAG;
                                Intrinsics.checkNotNullExpressionValue(str5, "access$getTAG$cp(...)");
                                Logger.DefaultImpls.i$default(logger$OneID_release3, str5, "Refresh token: " + refreshToken, null, 4, null);
                            }

                            @Override // com.disney.id.android.OneIDCallback
                            public void onFailure(GuestCallbackData data) {
                                Intrinsics.checkNotNullParameter(data, Guest.DATA);
                                InitializationCallbackHolder initializationCallbackHolder$OneID_release2 = oneID.getInitializationCallbackHolder$OneID_release();
                                OneIDState oneIDState2 = OneIDState.Ready;
                                initializationCallbackHolder$OneID_release2.reportState(oneIDState2);
                                oneIDListener.onLogout();
                                Logger logger$OneID_release3 = oneID.getLogger$OneID_release();
                                String str5 = OneID.TAG;
                                Intrinsics.checkNotNullExpressionValue(str5, "access$getTAG$cp(...)");
                                Logger.DefaultImpls.e$default(logger$OneID_release3, str5, "Launching lightbox failed : " + data.getError(), null, 4, null);
                                Tracker.DefaultImpls.finishEvent$default(oneID.getTracker$OneID_release(), trackerEventKey2, false, null, null, "oneidstate(" + oneIDState2 + ")", false, 44, null);
                                oneID.getInitializationCallbackHolder$OneID_release().setTrackerEventKey(null);
                            }
                        };
                        Context applicationContext2 = context4.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                        OneID.launchExpiredSessionFlow$default(oneID, applicationContext2, str, oneIDCallback2, null, 8, null);
                    } else {
                        InitializationCallbackHolder initializationCallbackHolder$OneID_release2 = oneID.getInitializationCallbackHolder$OneID_release();
                        OneIDState oneIDState2 = OneIDState.Ready;
                        initializationCallbackHolder$OneID_release2.reportState(oneIDState2);
                        oneIDListener.onLogout();
                        Tracker.DefaultImpls.finishEvent$default(oneID.getTracker$OneID_release(), trackerEventKey2, false, null, null, "oneidstate(" + oneIDState2 + ")", false, 44, null);
                        oneID.getInitializationCallbackHolder$OneID_release().setTrackerEventKey(null);
                    }
                } else {
                    booleanRef.element = false;
                    Logger logger$OneID_release3 = oneID.getLogger$OneID_release();
                    String str5 = OneID.TAG;
                    Intrinsics.checkNotNullExpressionValue(str5, "access$getTAG$cp(...)");
                    Logger.DefaultImpls.e$default(logger$OneID_release3, str5, "Bundler refresh failed", null, 4, null);
                }
            }
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
