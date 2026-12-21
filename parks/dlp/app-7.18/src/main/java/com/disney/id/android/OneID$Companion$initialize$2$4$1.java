package com.disney.id.android;

import android.content.Context;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.tracker.EventAction;
import com.disney.id.android.tracker.Tracker;
import com.disney.id.android.tracker.TrackerEventKey;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
final class OneID$Companion$initialize$2$4$1 extends SuspendLambda implements Function2 {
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
    OneID$Companion$initialize$2$4$1(OneID oneID, TrackerEventKey trackerEventKey, Context context, String str, OneIDListener oneIDListener, Ref.BooleanRef booleanRef, Continuation continuation) {
        super(2, continuation);
        this.$this_apply = oneID;
        this.$initializationEventKey = trackerEventKey;
        this.$context = context;
        this.$email = str;
        this.$delegate = oneIDListener;
        this.$scalpBundleRefreshed = booleanRef;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new OneID$Companion$initialize$2$4$1(this.$this_apply, this.$initializationEventKey, this.$context, this.$email, this.$delegate, this.$scalpBundleRefreshed, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:30:0x0124  */
    /* JADX WARN: Instruction removed from duplicated block: B:29:0x00ec, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    public final Object invokeSuspend(Object obj) {
        ConfigData configData;
        TrackerEventKey trackerEventKey;
        Context context;
        String str;
        final OneIDListener oneIDListener;
        Object objInitializeBundle;
        final OneID oneID;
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
                    return coroutine_suspended;
                }
            } else {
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
                    String str2 = (String) this.L$2;
                    Context context2 = (Context) this.L$1;
                    OneID oneID2 = (OneID) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    oneIDListener = oneIDListener2;
                    str = str2;
                    context = context2;
                    oneID = oneID2;
                    trackerEventKey2 = trackerEventKey4;
                    objInitializeBundle = obj;
                }
                if (((Boolean) objInitializeBundle).booleanValue()) {
                    if (oneID.getScalpController$OneID_release().isExpiredNotificationEnabled()) {
                        OneIDCallback<GuestCallbackData> oneIDCallback = new OneIDCallback<GuestCallbackData>() { // from class: com.disney.id.android.OneID$Companion$initialize$2$4$1$1$callback$1
                            @Override // com.disney.id.android.OneIDCallback
                            public void onSuccess(@NotNull GuestCallbackData data) {
                                Token token$OneID_release;
                                Intrinsics.checkNotNullParameter(data, "data");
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
                                String str3 = OneID.TAG;
                                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$cp(...)");
                                Logger.DefaultImpls.i$default(logger$OneID_release, str3, "Refresh token: " + refreshToken, null, 4, null);
                            }

                            @Override // com.disney.id.android.OneIDCallback
                            public void onFailure(@NotNull GuestCallbackData data) {
                                Intrinsics.checkNotNullParameter(data, "data");
                                InitializationCallbackHolder initializationCallbackHolder$OneID_release = oneID.getInitializationCallbackHolder$OneID_release();
                                OneIDState oneIDState = OneIDState.Ready;
                                initializationCallbackHolder$OneID_release.reportState(oneIDState);
                                oneIDListener.onLogout();
                                Logger logger$OneID_release = oneID.getLogger$OneID_release();
                                String str3 = OneID.TAG;
                                Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$cp(...)");
                                Logger.DefaultImpls.e$default(logger$OneID_release, str3, "Launching lightbox failed : " + data.getError(), null, 4, null);
                                Tracker.DefaultImpls.finishEvent$default(oneID.getTracker$OneID_release(), trackerEventKey2, false, null, null, "oneidstate(" + oneIDState + ")", false, 44, null);
                                oneID.getInitializationCallbackHolder$OneID_release().setTrackerEventKey(null);
                            }
                        };
                        Context applicationContext = context.getApplicationContext();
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
                    String str3 = OneID.TAG;
                    Intrinsics.checkNotNullExpressionValue(str3, "access$getTAG$cp(...)");
                    Logger.DefaultImpls.e$default(logger$OneID_release, str3, "Bundler refresh failed", null, 4, null);
                }
                return Unit.INSTANCE;
            }
            configData = (ConfigData) objLoadSCALP;
            trackerEventKey = i;
        } catch (Throwable unused) {
            Logger logger$OneID_release2 = this.$this_apply.getLogger$OneID_release();
            String str4 = OneID.TAG;
            Intrinsics.checkNotNullExpressionValue(str4, "access$getTAG$cp(...)");
            Logger.DefaultImpls.e$default(logger$OneID_release2, str4, "SCALP refresh failed", null, 4, null);
            configData = null;
            trackerEventKey = i;
        }
        if (configData != null) {
            OneID oneID3 = this.$this_apply;
            context = this.$context;
            str = this.$email;
            oneIDListener = this.$delegate;
            TrackerEventKey trackerEventKey5 = this.$initializationEventKey;
            Ref.BooleanRef booleanRef2 = this.$scalpBundleRefreshed;
            SCALPBundle scalpBundleDownloader$OneID_release2 = oneID3.getScalpBundleDownloader$OneID_release();
            this.L$0 = oneID3;
            this.L$1 = context;
            this.L$2 = str;
            this.L$3 = oneIDListener;
            this.L$4 = trackerEventKey5;
            this.L$5 = booleanRef2;
            this.label = 2;
            objInitializeBundle = scalpBundleDownloader$OneID_release2.initializeBundle(trackerEventKey, configData, this);
            if (objInitializeBundle == coroutine_suspended) {
                return coroutine_suspended;
            }
            oneID = oneID3;
            trackerEventKey2 = trackerEventKey5;
            booleanRef = booleanRef2;
            if (((Boolean) objInitializeBundle).booleanValue()) {
                if (oneID.getScalpController$OneID_release().isExpiredNotificationEnabled()) {
                    OneIDCallback<GuestCallbackData> oneIDCallback2 = new OneIDCallback<GuestCallbackData>() { // from class: com.disney.id.android.OneID$Companion$initialize$2$4$1$1$callback$1
                        @Override // com.disney.id.android.OneIDCallback
                        public void onSuccess(@NotNull GuestCallbackData data) {
                            Token token$OneID_release;
                            Intrinsics.checkNotNullParameter(data, "data");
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
                        public void onFailure(@NotNull GuestCallbackData data) {
                            Intrinsics.checkNotNullParameter(data, "data");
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
                    Context applicationContext2 = context.getApplicationContext();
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
        return Unit.INSTANCE;
    }
}
