package com.disney.wdpro.smed_ui.ui.activities;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.utils.ActivityManager;
import com.disney.wdpro.smed_ui.create_party.common.HarmonyNavigationEntriesProvider;
import com.disney.wdpro.smed_ui.di.HarmonyUIComponentProvider;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsHelper;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsValue;
import com.disney.wdpro.smed_ui.service.manager.HarmonyManager;
import com.disney.wdpro.smed_ui.service.model.LuckyDrawPrizeBean;
import com.disney.wdpro.smed_ui.service.model.LuckyDrawResultResponse;
import com.disney.wdpro.smed_ui.service.model.LuckyResultData;
import com.disney.wdpro.smed_ui.ui.anim.LuckyDrawAnimMediator;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.HarmonyLuckyDrawAnimation;
import com.disney.wdpro.support.anim.SlidingUpAnimation;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.squareup.otto.Subscribe;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0085\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u000f*\u0001G\u0018\u0000 T2\u00020\u0001:\u0005PQRSTB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u000107H\u0014J\b\u00108\u001a\u000205H\u0014J\b\u00109\u001a\u000205H\u0014J\b\u0010:\u001a\u000205H\u0014J\u0010\u0010;\u001a\u0002022\u0006\u0010<\u001a\u00020=H\u0016J\b\u0010>\u001a\u000205H\u0002J\b\u0010?\u001a\u000205H\u0002J\b\u0010@\u001a\u000205H\u0002J\b\u0010A\u001a\u000205H\u0002J\b\u0010B\u001a\u000205H\u0002J\b\u0010C\u001a\u000205H\u0002J\b\u0010D\u001a\u000205H\u0002J\u0010\u0010-\u001a\u0002052\u0006\u0010<\u001a\u00020EH\u0007J\b\u0010I\u001a\u000202H\u0002J\b\u0010J\u001a\u000202H\u0002J\b\u0010K\u001a\u000205H\u0002J\b\u0010L\u001a\u000205H\u0002J\b\u0010M\u001a\u000205H\u0002J\b\u0010N\u001a\u000205H\u0002J\b\u0010O\u001a\u000205H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0004\n\u0002\u0010*R\u0012\u0010+\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0004\n\u0002\u0010*R\u0012\u0010,\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0004\n\u0002\u0010*R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010F\u001a\u00020GX\u0082\u0004¢\u0006\u0004\n\u0002\u0010H¨\u0006U"}, d2 = {"Lcom/disney/wdpro/smed_ui/ui/activities/LuckyDrawAnimActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "<init>", "()V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "harmonyManager", "Lcom/disney/wdpro/smed_ui/service/manager/HarmonyManager;", "getHarmonyManager", "()Lcom/disney/wdpro/smed_ui/service/manager/HarmonyManager;", "setHarmonyManager", "(Lcom/disney/wdpro/smed_ui/service/manager/HarmonyManager;)V", "harmonyAnalyticsHelper", "Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;", "getHarmonyAnalyticsHelper", "()Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;", "setHarmonyAnalyticsHelper", "(Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;)V", "navigationEntriesProvider", "Lcom/disney/wdpro/smed_ui/create_party/common/HarmonyNavigationEntriesProvider;", "getNavigationEntriesProvider", "()Lcom/disney/wdpro/smed_ui/create_party/common/HarmonyNavigationEntriesProvider;", "setNavigationEntriesProvider", "(Lcom/disney/wdpro/smed_ui/create_party/common/HarmonyNavigationEntriesProvider;)V", "luckyDrawAnimMediator", "Lcom/disney/wdpro/smed_ui/ui/anim/LuckyDrawAnimMediator;", "animTotalTimer", "Ljava/util/Timer;", "animTotalTimerTask", "Ljava/util/TimerTask;", "animRetryTimer", "animRetryTimerTask", "getResultTimer", "getResultTimerTask", "luckyDrawHandler", "Lcom/disney/wdpro/smed_ui/ui/activities/LuckyDrawAnimActivity$LuckyDrawHandler;", "maxRequestTimeLong", "", "Ljava/lang/Long;", "showRefreshTimeLong", "getResultTimeLong", "luckyDrawResultResponse", "Lcom/disney/wdpro/smed_ui/service/model/LuckyDrawResultResponse;", "runLuckyDrawSession", "", "isActivityVisible", "", "isResponseSuccess", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onStart", "onStop", "onDestroy", "dispatchKeyEvent", "event", "Landroid/view/KeyEvent;", "runAnimRetryTimerTask", "cancelAnimRetryTimerTask", "runAnimTotalTimerTask", "cancelAnimTotalTimerTask", "runGetResultTimerTask", "cancelRunGetResultTimerTask", "getLuckyDrawResult", "Lcom/disney/wdpro/smed_ui/service/manager/HarmonyManager$LuckyDrawResultEvent;", "luckyDrawAnimMediatorListener", "com/disney/wdpro/smed_ui/ui/activities/LuckyDrawAnimActivity$luckyDrawAnimMediatorListener$1", "Lcom/disney/wdpro/smed_ui/ui/activities/LuckyDrawAnimActivity$luckyDrawAnimMediatorListener$1;", "isShowNetworkErrorBanner", "isNetworkConnected", "showNetworkErrorBanner", "showRetryBanner", "showErrorBanner", "navigateToResultPage", "finishActivity", "LuckyDrawHandler", "AnimRetryTimerTask", "AnimTotalTimerTask", "GetResultTimerTask", "Companion", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LuckyDrawAnimActivity extends BaseActivity {
    private static final int MESSAGE_ANIMATION_BANNER_AUTO_DISMISS = 4;
    private static final int MESSAGE_ANIMATION_GET_RESULT = 3;
    private static final int MESSAGE_ANIMATION_RETRY = 2;
    private static final int MESSAGE_ANIMATION_TOTAL_FINISH = 1;
    private static final String REQUEST_PARTY_ID = "REQUEST_PARTY_ID";
    private static final long TIME_ANIMATION_BANNER_AUTO_DISMISS = 3000;
    private static final long TIME_ANIMATION_GET_RESULT_INTERVAL = 3000;
    private static final long TIME_ANIMATION_RETRY_BANNER_INTERVAL = 6000;
    private static final long TIME_ANIMATION_TOTAL_FINISH = 30000;

    @Inject
    public ACPUtils acpUtils;
    private Timer animRetryTimer;
    private TimerTask animRetryTimerTask;
    private Timer animTotalTimer;
    private TimerTask animTotalTimerTask;
    private Long getResultTimeLong;
    private Timer getResultTimer;
    private TimerTask getResultTimerTask;

    @Inject
    public HarmonyAnalyticsHelper harmonyAnalyticsHelper;

    @Inject
    public HarmonyManager harmonyManager;
    private LuckyDrawAnimMediator luckyDrawAnimMediator;
    private LuckyDrawResultResponse luckyDrawResultResponse;
    private Long maxRequestTimeLong;

    @Inject
    public HarmonyNavigationEntriesProvider navigationEntriesProvider;
    private String runLuckyDrawSession;
    private Long showRefreshTimeLong;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = LuckyDrawAnimActivity.class.getSimpleName();
    private final LuckyDrawHandler luckyDrawHandler = new LuckyDrawHandler(this);
    private boolean isActivityVisible = true;
    private boolean isResponseSuccess = true;
    private final LuckyDrawAnimActivity$luckyDrawAnimMediatorListener$1 luckyDrawAnimMediatorListener = new LuckyDrawAnimMediator.LuckyDrawAnimMediatorListener() { // from class: com.disney.wdpro.smed_ui.ui.activities.LuckyDrawAnimActivity$luckyDrawAnimMediatorListener$1
        @Override // com.disney.wdpro.smed_ui.ui.anim.LuckyDrawAnimMediator.LuckyDrawAnimMediatorListener
        public void onAnimationError() {
            this.this$0.showErrorBanner();
        }

        @Override // com.disney.wdpro.smed_ui.ui.anim.LuckyDrawAnimMediator.LuckyDrawAnimMediatorListener
        public void onLoadingAnimationStart() {
        }

        @Override // com.disney.wdpro.smed_ui.ui.anim.LuckyDrawAnimMediator.LuckyDrawAnimMediatorListener
        public void onResultAnimationEnd() {
            this.this$0.navigateToResultPage();
        }
    };

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0016R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/smed_ui/ui/activities/LuckyDrawAnimActivity$AnimRetryTimerTask;", "Ljava/util/TimerTask;", "luckyDrawAnimActivity", "Lcom/disney/wdpro/smed_ui/ui/activities/LuckyDrawAnimActivity;", "<init>", "(Lcom/disney/wdpro/smed_ui/ui/activities/LuckyDrawAnimActivity;)V", "weakRef", "Ljava/lang/ref/WeakReference;", "getWeakRef", "()Ljava/lang/ref/WeakReference;", "setWeakRef", "(Ljava/lang/ref/WeakReference;)V", "run", "", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class AnimRetryTimerTask extends TimerTask {
        private WeakReference<LuckyDrawAnimActivity> weakRef;

        public AnimRetryTimerTask(LuckyDrawAnimActivity luckyDrawAnimActivity) {
            Intrinsics.checkNotNullParameter(luckyDrawAnimActivity, "luckyDrawAnimActivity");
            this.weakRef = new WeakReference<>(luckyDrawAnimActivity);
        }

        public final WeakReference<LuckyDrawAnimActivity> getWeakRef() {
            return this.weakRef;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            LuckyDrawAnimActivity luckyDrawAnimActivity;
            LuckyDrawHandler luckyDrawHandler;
            LuckyDrawHandler luckyDrawHandler2;
            String unused = LuckyDrawAnimActivity.TAG;
            LuckyDrawAnimActivity luckyDrawAnimActivity2 = this.weakRef.get();
            Message messageObtainMessage = (luckyDrawAnimActivity2 == null || (luckyDrawHandler2 = luckyDrawAnimActivity2.luckyDrawHandler) == null) ? null : luckyDrawHandler2.obtainMessage();
            if (messageObtainMessage != null) {
                messageObtainMessage.what = 2;
            }
            if (messageObtainMessage == null || (luckyDrawAnimActivity = this.weakRef.get()) == null || (luckyDrawHandler = luckyDrawAnimActivity.luckyDrawHandler) == null) {
                return;
            }
            luckyDrawHandler.sendMessage(messageObtainMessage);
        }

        public final void setWeakRef(WeakReference<LuckyDrawAnimActivity> weakReference) {
            Intrinsics.checkNotNullParameter(weakReference, "<set-?>");
            this.weakRef = weakReference;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0016R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/smed_ui/ui/activities/LuckyDrawAnimActivity$AnimTotalTimerTask;", "Ljava/util/TimerTask;", "luckyDrawAnimActivity", "Lcom/disney/wdpro/smed_ui/ui/activities/LuckyDrawAnimActivity;", "<init>", "(Lcom/disney/wdpro/smed_ui/ui/activities/LuckyDrawAnimActivity;)V", "weakRef", "Ljava/lang/ref/WeakReference;", "getWeakRef", "()Ljava/lang/ref/WeakReference;", "setWeakRef", "(Ljava/lang/ref/WeakReference;)V", "run", "", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class AnimTotalTimerTask extends TimerTask {
        private WeakReference<LuckyDrawAnimActivity> weakRef;

        public AnimTotalTimerTask(LuckyDrawAnimActivity luckyDrawAnimActivity) {
            Intrinsics.checkNotNullParameter(luckyDrawAnimActivity, "luckyDrawAnimActivity");
            this.weakRef = new WeakReference<>(luckyDrawAnimActivity);
        }

        public final WeakReference<LuckyDrawAnimActivity> getWeakRef() {
            return this.weakRef;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            LuckyDrawAnimActivity luckyDrawAnimActivity;
            LuckyDrawHandler luckyDrawHandler;
            LuckyDrawHandler luckyDrawHandler2;
            String unused = LuckyDrawAnimActivity.TAG;
            LuckyDrawAnimActivity luckyDrawAnimActivity2 = this.weakRef.get();
            Message messageObtainMessage = (luckyDrawAnimActivity2 == null || (luckyDrawHandler2 = luckyDrawAnimActivity2.luckyDrawHandler) == null) ? null : luckyDrawHandler2.obtainMessage();
            if (messageObtainMessage != null) {
                messageObtainMessage.what = 1;
            }
            if (messageObtainMessage == null || (luckyDrawAnimActivity = this.weakRef.get()) == null || (luckyDrawHandler = luckyDrawAnimActivity.luckyDrawHandler) == null) {
                return;
            }
            luckyDrawHandler.sendMessage(messageObtainMessage);
        }

        public final void setWeakRef(WeakReference<LuckyDrawAnimActivity> weakReference) {
            Intrinsics.checkNotNullParameter(weakReference, "<set-?>");
            this.weakRef = weakReference;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0005R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/smed_ui/ui/activities/LuckyDrawAnimActivity$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "TIME_ANIMATION_TOTAL_FINISH", "", "TIME_ANIMATION_RETRY_BANNER_INTERVAL", "TIME_ANIMATION_GET_RESULT_INTERVAL", "TIME_ANIMATION_BANNER_AUTO_DISMISS", "MESSAGE_ANIMATION_TOTAL_FINISH", "", "MESSAGE_ANIMATION_RETRY", "MESSAGE_ANIMATION_GET_RESULT", "MESSAGE_ANIMATION_BANNER_AUTO_DISMISS", LuckyDrawAnimActivity.REQUEST_PARTY_ID, "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "requestPartyId", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new Intent(context, (Class<?>) LuckyDrawAnimActivity.class);
        }

        public final Intent createIntent(Context context, String requestPartyId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(requestPartyId, "requestPartyId");
            Intent intentPutExtra = new Intent(context, (Class<?>) LuckyDrawAnimActivity.class).putExtra(LuckyDrawAnimActivity.REQUEST_PARTY_ID, requestPartyId);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            return intentPutExtra;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0016R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/smed_ui/ui/activities/LuckyDrawAnimActivity$GetResultTimerTask;", "Ljava/util/TimerTask;", "luckyDrawAnimActivity", "Lcom/disney/wdpro/smed_ui/ui/activities/LuckyDrawAnimActivity;", "<init>", "(Lcom/disney/wdpro/smed_ui/ui/activities/LuckyDrawAnimActivity;)V", "weakRef", "Ljava/lang/ref/WeakReference;", "getWeakRef", "()Ljava/lang/ref/WeakReference;", "setWeakRef", "(Ljava/lang/ref/WeakReference;)V", "run", "", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class GetResultTimerTask extends TimerTask {
        private WeakReference<LuckyDrawAnimActivity> weakRef;

        public GetResultTimerTask(LuckyDrawAnimActivity luckyDrawAnimActivity) {
            Intrinsics.checkNotNullParameter(luckyDrawAnimActivity, "luckyDrawAnimActivity");
            this.weakRef = new WeakReference<>(luckyDrawAnimActivity);
        }

        public final WeakReference<LuckyDrawAnimActivity> getWeakRef() {
            return this.weakRef;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            LuckyDrawAnimActivity luckyDrawAnimActivity;
            LuckyDrawHandler luckyDrawHandler;
            LuckyDrawHandler luckyDrawHandler2;
            String unused = LuckyDrawAnimActivity.TAG;
            LuckyDrawAnimActivity luckyDrawAnimActivity2 = this.weakRef.get();
            Message messageObtainMessage = (luckyDrawAnimActivity2 == null || (luckyDrawHandler2 = luckyDrawAnimActivity2.luckyDrawHandler) == null) ? null : luckyDrawHandler2.obtainMessage();
            if (messageObtainMessage != null) {
                messageObtainMessage.what = 3;
            }
            if (messageObtainMessage == null || (luckyDrawAnimActivity = this.weakRef.get()) == null || (luckyDrawHandler = luckyDrawAnimActivity.luckyDrawHandler) == null) {
                return;
            }
            luckyDrawHandler.sendMessage(messageObtainMessage);
        }

        public final void setWeakRef(WeakReference<LuckyDrawAnimActivity> weakReference) {
            Intrinsics.checkNotNullParameter(weakReference, "<set-?>");
            this.weakRef = weakReference;
        }
    }

    @NBSInstrumented
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/smed_ui/ui/activities/LuckyDrawAnimActivity$LuckyDrawHandler;", "Landroid/os/Handler;", "luckyDrawAnimActivity", "Lcom/disney/wdpro/smed_ui/ui/activities/LuckyDrawAnimActivity;", "<init>", "(Lcom/disney/wdpro/smed_ui/ui/activities/LuckyDrawAnimActivity;)V", "weakRef", "Ljava/lang/ref/WeakReference;", "getWeakRef", "()Ljava/lang/ref/WeakReference;", "setWeakRef", "(Ljava/lang/ref/WeakReference;)V", "handleMessage", "", "msg", "Landroid/os/Message;", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class LuckyDrawHandler extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private WeakReference<LuckyDrawAnimActivity> weakRef;

        public LuckyDrawHandler(LuckyDrawAnimActivity luckyDrawAnimActivity) {
            Intrinsics.checkNotNullParameter(luckyDrawAnimActivity, "luckyDrawAnimActivity");
            this.weakRef = new WeakReference<>(luckyDrawAnimActivity);
        }

        public final WeakReference<LuckyDrawAnimActivity> getWeakRef() {
            return this.weakRef;
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Intrinsics.checkNotNullParameter(msg, "msg");
            super.handleMessage(msg);
            int i = msg.what;
            if (i == 1) {
                LuckyDrawAnimActivity luckyDrawAnimActivity = this.weakRef.get();
                if (luckyDrawAnimActivity != null) {
                    luckyDrawAnimActivity.showErrorBanner();
                }
            } else if (i == 2) {
                LuckyDrawAnimActivity luckyDrawAnimActivity2 = this.weakRef.get();
                if (luckyDrawAnimActivity2 != null) {
                    luckyDrawAnimActivity2.showRetryBanner();
                }
            } else if (i == 3) {
                LuckyDrawAnimActivity luckyDrawAnimActivity3 = this.weakRef.get();
                if (luckyDrawAnimActivity3 != null) {
                    luckyDrawAnimActivity3.getLuckyDrawResult();
                }
            } else if (i == 4) {
                Banner.dismissCurrentBannerSilently();
                LuckyDrawAnimActivity luckyDrawAnimActivity4 = this.weakRef.get();
                if (luckyDrawAnimActivity4 != null) {
                    luckyDrawAnimActivity4.runAnimRetryTimerTask();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public final void setWeakRef(WeakReference<LuckyDrawAnimActivity> weakReference) {
            Intrinsics.checkNotNullParameter(weakReference, "<set-?>");
            this.weakRef = weakReference;
        }
    }

    private final void cancelAnimRetryTimerTask() {
        Timer timer = this.animRetryTimer;
        if (timer != null) {
            timer.cancel();
        }
        TimerTask timerTask = this.animRetryTimerTask;
        if (timerTask != null) {
            timerTask.cancel();
        }
    }

    private final void cancelAnimTotalTimerTask() {
        Timer timer = this.animTotalTimer;
        if (timer != null) {
            timer.cancel();
        }
        TimerTask timerTask = this.animTotalTimerTask;
        if (timerTask != null) {
            timerTask.cancel();
        }
    }

    private final void cancelRunGetResultTimerTask() {
        Timer timer = this.getResultTimer;
        if (timer != null) {
            timer.cancel();
        }
        TimerTask timerTask = this.getResultTimerTask;
        if (timerTask != null) {
            timerTask.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void finishActivity() {
        Banner.dismissCurrentBannerSilently();
        this.luckyDrawHandler.removeCallbacksAndMessages(null);
        ActivityManager.getInstance().clearTop(SmedLandingActivity.class, true);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getLuckyDrawResult() {
        if (isShowNetworkErrorBanner()) {
            return;
        }
        if (isUserLoggedIn()) {
            getHarmonyManager().getLuckyDrawResult(this.authenticationManager.getUserSwid(), this.runLuckyDrawSession);
        } else {
            this.navigator.navigateTo((NavigationEntry) getNavigationEntriesProvider().getHybridLoginNavigationEntry());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isNetworkConnected() {
        Object systemService = getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
    }

    private final boolean isShowNetworkErrorBanner() {
        if (isNetworkConnected()) {
            return false;
        }
        showNetworkErrorBanner();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void navigateToResultPage() {
        this.navigator.navigateTo((NavigationEntry) ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(LuckyDrawResultActivity.INSTANCE.createIntent(this, this.luckyDrawResultResponse, this.runLuckyDrawSession)).withAnimations(new SlidingUpAnimation())).build());
        overridePendingTransition(R.anim.pull_up_from_bottom, R.anim.do_nothing);
        finishActivity();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void runAnimRetryTimerTask() {
        cancelAnimRetryTimerTask();
        this.animRetryTimer = new Timer();
        this.animRetryTimerTask = new AnimRetryTimerTask(this);
        Long l = this.showRefreshTimeLong;
        long jLongValue = l != null ? l.longValue() : TIME_ANIMATION_RETRY_BANNER_INTERVAL;
        Timer timer = this.animRetryTimer;
        if (timer != null) {
            timer.schedule(this.animRetryTimerTask, jLongValue);
        }
    }

    private final void runAnimTotalTimerTask() {
        this.animTotalTimer = new Timer();
        this.animTotalTimerTask = new AnimTotalTimerTask(this);
        Long l = this.maxRequestTimeLong;
        long jLongValue = l != null ? l.longValue() : 30000L;
        Timer timer = this.animTotalTimer;
        if (timer != null) {
            timer.schedule(this.animTotalTimerTask, jLongValue);
        }
    }

    private final void runGetResultTimerTask() {
        cancelRunGetResultTimerTask();
        this.getResultTimer = new Timer();
        this.getResultTimerTask = new GetResultTimerTask(this);
        Long l = this.getResultTimeLong;
        long jLongValue = l != null ? l.longValue() : 3000L;
        Timer timer = this.getResultTimer;
        if (timer != null) {
            timer.schedule(this.getResultTimerTask, jLongValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void showErrorBanner() {
        cancelAnimRetryTimerTask();
        cancelAnimTotalTimerTask();
        cancelRunGetResultTimerTask();
        Banner.dismissCurrentBannerSilently();
        this.luckyDrawHandler.removeMessages(4);
        Banner.from(getString(com.disney.wdpro.smed_ui.R.string.harmony_banner_error_trouble_lucky_draw_request), this).setBannerType(Banner.BannerType.ERROR).cancelable().addListener(new ErrorBannerFragment.ErrorBannerListener() { // from class: com.disney.wdpro.smed_ui.ui.activities.LuckyDrawAnimActivity.showErrorBanner.1
            @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.ErrorBannerListener
            public void onErrorBannerDismiss(String tag) {
                String unused = LuckyDrawAnimActivity.TAG;
                LuckyDrawAnimActivity.this.finishActivity();
            }

            @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.ErrorBannerListener
            public void onErrorBannerRetry(String tag) {
                String unused = LuckyDrawAnimActivity.TAG;
            }
        }).show();
        if (this.isActivityVisible) {
            return;
        }
        finishActivity();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showNetworkErrorBanner() {
        cancelAnimRetryTimerTask();
        cancelRunGetResultTimerTask();
        Banner.from(getString(com.disney.wdpro.commons.R.string.common_no_internet_connection), this).setBannerType(Banner.BannerType.ERROR).cancelable().withRetry().addListener(new ErrorBannerFragment.ErrorBannerListener() { // from class: com.disney.wdpro.smed_ui.ui.activities.LuckyDrawAnimActivity.showNetworkErrorBanner.1
            @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.ErrorBannerListener
            public void onErrorBannerDismiss(String tag) {
                String unused = LuckyDrawAnimActivity.TAG;
            }

            @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.ErrorBannerListener
            public void onErrorBannerRetry(String tag) {
                String unused = LuckyDrawAnimActivity.TAG;
                LuckyDrawAnimActivity.this.getLuckyDrawResult();
                if (LuckyDrawAnimActivity.this.isNetworkConnected()) {
                    LuckyDrawAnimActivity.this.runAnimRetryTimerTask();
                }
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void showRetryBanner() {
        String string;
        if (this.isResponseSuccess) {
            if (TextUtils.isEmpty(getAcpUtils().getHarmonyLuckyDrawAnimation().getWaitingMessage())) {
                string = getString(com.disney.wdpro.smed_ui.R.string.harmony_banner_error_trouble_lucky_draw_request_try_again);
                Intrinsics.checkNotNull(string);
            } else {
                string = getAcpUtils().getHarmonyLuckyDrawAnimation().getWaitingMessage();
                Intrinsics.checkNotNull(string);
            }
        } else if (TextUtils.isEmpty(getAcpUtils().getHarmonyLuckyDrawAnimation().getErrorMessage())) {
            string = getString(com.disney.wdpro.smed_ui.R.string.harmony_banner_error_trouble_lucky_draw_error_with_retry);
            Intrinsics.checkNotNull(string);
        } else {
            string = getAcpUtils().getHarmonyLuckyDrawAnimation().getErrorMessage();
            Intrinsics.checkNotNull(string);
        }
        Banner.Builder builderAddListener = Banner.from(string, this).setBannerType(Banner.BannerType.ERROR).cancelable().withRetry().addListener(new ErrorBannerFragment.ErrorBannerListener() { // from class: com.disney.wdpro.smed_ui.ui.activities.LuckyDrawAnimActivity$showRetryBanner$banner$1
            @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.ErrorBannerListener
            public void onErrorBannerDismiss(String tag) {
                String unused = LuckyDrawAnimActivity.TAG;
                boolean unused2 = this.this$0.isResponseSuccess;
                if (this.this$0.isResponseSuccess) {
                    this.this$0.runAnimRetryTimerTask();
                } else {
                    this.this$0.finishActivity();
                }
            }

            @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.ErrorBannerListener
            public void onErrorBannerRetry(String tag) {
                String unused = LuckyDrawAnimActivity.TAG;
                this.this$0.runAnimRetryTimerTask();
            }
        });
        if (this.isResponseSuccess) {
            builderAddListener.withConfirmContent("").show();
        } else {
            builderAddListener.show();
        }
        Message messageObtainMessage = this.luckyDrawHandler.obtainMessage();
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        messageObtainMessage.what = 4;
        this.luckyDrawHandler.sendMessageDelayed(messageObtainMessage, 3000L);
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean dispatchKeyEvent(KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getKeyCode() == 4) {
            return true;
        }
        return super.dispatchKeyEvent(event);
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    public final HarmonyAnalyticsHelper getHarmonyAnalyticsHelper() {
        HarmonyAnalyticsHelper harmonyAnalyticsHelper = this.harmonyAnalyticsHelper;
        if (harmonyAnalyticsHelper != null) {
            return harmonyAnalyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("harmonyAnalyticsHelper");
        return null;
    }

    public final HarmonyManager getHarmonyManager() {
        HarmonyManager harmonyManager = this.harmonyManager;
        if (harmonyManager != null) {
            return harmonyManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("harmonyManager");
        return null;
    }

    public final HarmonyNavigationEntriesProvider getNavigationEntriesProvider() {
        HarmonyNavigationEntriesProvider harmonyNavigationEntriesProvider = this.navigationEntriesProvider;
        if (harmonyNavigationEntriesProvider != null) {
            return harmonyNavigationEntriesProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationEntriesProvider");
        return null;
    }

    @Subscribe
    public final void luckyDrawResultResponse(HarmonyManager.LuckyDrawResultEvent event) {
        LuckyDrawResultResponse luckyDrawResultResponse;
        LuckyResultData data;
        List<LuckyDrawPrizeBean> prizeResults;
        LuckyResultData data2;
        Intrinsics.checkNotNullParameter(event, "event");
        this.isResponseSuccess = event.isSuccess() && event.getPayload() != null && Intrinsics.areEqual("success", event.getPayload().getResult_code());
        LuckyDrawResultResponse payload = event.getPayload();
        this.luckyDrawResultResponse = payload;
        if (payload != null) {
            payload.toString();
        }
        LuckyDrawResultResponse luckyDrawResultResponse2 = this.luckyDrawResultResponse;
        LuckyDrawAnimMediator luckyDrawAnimMediator = null;
        if (TextUtils.isEmpty((luckyDrawResultResponse2 == null || (data2 = luckyDrawResultResponse2.getData()) == null) ? null : data2.getPrizeCode()) || (luckyDrawResultResponse = this.luckyDrawResultResponse) == null || (data = luckyDrawResultResponse.getData()) == null || (prizeResults = data.getPrizeResults()) == null || !(!prizeResults.isEmpty())) {
            runGetResultTimerTask();
            return;
        }
        cancelAnimRetryTimerTask();
        cancelAnimTotalTimerTask();
        cancelRunGetResultTimerTask();
        Banner.dismissCurrentBannerSilently();
        LuckyDrawAnimMediator luckyDrawAnimMediator2 = this.luckyDrawAnimMediator;
        if (luckyDrawAnimMediator2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("luckyDrawAnimMediator");
        } else {
            luckyDrawAnimMediator = luckyDrawAnimMediator2;
        }
        luckyDrawAnimMediator.startLuckyDrawAnimation(LuckyDrawAnimMediator.AnimType.DONE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.smed_ui.di.HarmonyUIComponentProvider");
        ((HarmonyUIComponentProvider) application).getHarmonyUIComponent().inject(this);
        setContentView(com.disney.wdpro.smed_ui.R.layout.activity_lucky_draw_animation);
        this.luckyDrawAnimMediator = new LuckyDrawAnimMediator.Builder(this).withACPUtils(getAcpUtils()).withLuckyDrawAnimMediatorListener(this.luckyDrawAnimMediatorListener).build();
        Intent intent = getIntent();
        LuckyDrawAnimMediator luckyDrawAnimMediator = null;
        this.runLuckyDrawSession = intent != null ? intent.getStringExtra(REQUEST_PARTY_ID) : null;
        HarmonyLuckyDrawAnimation harmonyLuckyDrawAnimation = getAcpUtils().getHarmonyLuckyDrawAnimation();
        this.maxRequestTimeLong = harmonyLuckyDrawAnimation != null ? Long.valueOf(harmonyLuckyDrawAnimation.getMaxRequestTime() * 1000) : null;
        HarmonyLuckyDrawAnimation harmonyLuckyDrawAnimation2 = getAcpUtils().getHarmonyLuckyDrawAnimation();
        this.showRefreshTimeLong = harmonyLuckyDrawAnimation2 != null ? Long.valueOf(harmonyLuckyDrawAnimation2.getShowRefreshTime() * 1000) : null;
        HarmonyLuckyDrawAnimation harmonyLuckyDrawAnimation3 = getAcpUtils().getHarmonyLuckyDrawAnimation();
        this.getResultTimeLong = harmonyLuckyDrawAnimation3 != null ? Long.valueOf(harmonyLuckyDrawAnimation3.getGetResultFrequency() * 1000) : null;
        LuckyDrawAnimMediator luckyDrawAnimMediator2 = this.luckyDrawAnimMediator;
        if (luckyDrawAnimMediator2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("luckyDrawAnimMediator");
            luckyDrawAnimMediator2 = null;
        }
        luckyDrawAnimMediator2.getHarmonyLuckyDrawAnimation();
        LuckyDrawAnimMediator luckyDrawAnimMediator3 = this.luckyDrawAnimMediator;
        if (luckyDrawAnimMediator3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("luckyDrawAnimMediator");
        } else {
            luckyDrawAnimMediator = luckyDrawAnimMediator3;
        }
        luckyDrawAnimMediator.startLuckyDrawAnimation(LuckyDrawAnimMediator.AnimType.LOADING);
        runAnimTotalTimerTask();
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    protected void onDestroy() {
        super.onDestroy();
        cancelAnimTotalTimerTask();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    protected void onStart() {
        super.onStart();
        getHarmonyAnalyticsHelper().trackPageView(HarmonyAnalyticsValue.PAGE_DRAW_ANIMATION);
        this.isActivityVisible = true;
        runAnimRetryTimerTask();
        runGetResultTimerTask();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    protected void onStop() {
        super.onStop();
        this.isActivityVisible = false;
        cancelAnimRetryTimerTask();
        cancelRunGetResultTimerTask();
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setHarmonyAnalyticsHelper(HarmonyAnalyticsHelper harmonyAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(harmonyAnalyticsHelper, "<set-?>");
        this.harmonyAnalyticsHelper = harmonyAnalyticsHelper;
    }

    public final void setHarmonyManager(HarmonyManager harmonyManager) {
        Intrinsics.checkNotNullParameter(harmonyManager, "<set-?>");
        this.harmonyManager = harmonyManager;
    }

    public final void setNavigationEntriesProvider(HarmonyNavigationEntriesProvider harmonyNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(harmonyNavigationEntriesProvider, "<set-?>");
        this.navigationEntriesProvider = harmonyNavigationEntriesProvider;
    }
}
