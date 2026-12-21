package com.disney.cruise.disneycruise.activities;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.work.ExistingWorkPolicy;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkInfo;
import androidx.work.WorkQuery;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.AppStateManager;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.fcm.JobFcmInterface;
import com.disney.cruise.disneycruise.feature.dmuster.workers.DownloadModelWorker;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.commons.di.CommonsComponentProvider;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.app.DclBaseSplashActivity;
import com.go.disney.disneycruise.app.state.AppVoyageState;
import com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity;
import com.go.disney.disneycruise.athome.vendomatic.VendomaticWorker;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.workers.ChatWorker;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import com.go.disney.flutter.workers.WarmUpWorker;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: SplashScreenActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\b\u0010\u0013\u001a\u00020\u0010H\u0014J\u000e\u0010\u0014\u001a\u00020\u0010H\u0082@¢\u0006\u0002\u0010\u0015J\u000e\u0010\u0016\u001a\u00020\u0010H\u0082@¢\u0006\u0002\u0010\u0015J\b\u0010\u0017\u001a\u00020\u0018H\u0014J\b\u0010\u0019\u001a\u00020\u0010H\u0014J\b\u0010\u001a\u001a\u00020\u0010H\u0014J\b\u0010\u001b\u001a\u00020\u0010H\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/cruise/disneycruise/activities/SplashScreenActivity;", "Lcom/go/disney/disneycruise/app/DclBaseSplashActivity;", "Lcom/disney/cruise/disneycruise/fcm/JobFcmInterface;", "<init>", "()V", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "onBoardMetricsAnalyticsHelper", "Lcom/go/disney/disneycruise/onboard/analytics/OnBoardMetricsAnalyticsHelper;", "onBoardAnalyticsHelper", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "intentActivity", "Landroid/content/Intent;", "vendomaticReceiver", "Landroid/content/BroadcastReceiver;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onStart", "executeChatWorker", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeFlutterWarmUpWorker", "getCurrentOnBoardState", "Lcom/go/disney/disneycruise/app/state/AppVoyageState;", "showNextScreen", "updateNetworkDataAnalytics", "onStop", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class SplashScreenActivity extends DclBaseSplashActivity implements JobFcmInterface {
    private GuestData guestData;
    private Intent intentActivity;
    private DclOnBoardAnalyticsHelper onBoardAnalyticsHelper;
    private OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper;
    private final BroadcastReceiver vendomaticReceiver = new BroadcastReceiver() { // from class: com.disney.cruise.disneycruise.activities.SplashScreenActivity$vendomaticReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intent intent2;
            Bundle extras;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            ComponentCallbacks2 application = this.this$0.getApplication();
            Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commons.di.CommonsComponentProvider");
            AuthenticationManager authenticationManager = ((CommonsComponentProvider) application).getCommonsComponent().getAuthenticationManager();
            if (AppStateManager.getInstance().calculateState() == AppVoyageState.PRE_VOYAGE) {
                if (!authenticationManager.isUserAuthenticated()) {
                    intent2 = new Intent((Context) this.this$0, (Class<?>) LandingPageActivity.class);
                } else {
                    intent2 = new Intent((Context) this.this$0, (Class<?>) DclFoundationAtHomeActivity.class);
                }
                intent2.setFlags(805306368);
                Intent intent3 = this.this$0.intentActivity;
                if (intent3 != null && (extras = intent3.getExtras()) != null) {
                    intent2.putExtras(extras);
                }
                this.this$0.startActivity(intent2);
            }
        }
    };

    /* JADX INFO: compiled from: SplashScreenActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AppVoyageState.values().length];
            try {
                iArr[AppVoyageState.PRE_VOYAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AppVoyageState.ROLLOVER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AppVoyageState.IN_VOYAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AppVoyageState.POST_VOYAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Application application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclApplication");
        ((DclApplication) application).ensureOneTrustColdStartInit();
        setContentView(R.layout.activity_splash_screen);
        Application application2 = getApplication();
        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclApplication");
        this.guestData = ((DclApplication) application2).getDclOnBoardCommonsComponent().provideGuestData();
        Application application3 = getApplication();
        Intrinsics.checkNotNull(application3, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclApplication");
        this.onBoardMetricsAnalyticsHelper = ((DclApplication) application3).getDclOnBoardCommonsComponent().provideOnBoardMetricsAnalyticsHelper();
        Application application4 = getApplication();
        Intrinsics.checkNotNull(application4, "null cannot be cast to non-null type com.disney.cruise.disneycruise.DclApplication");
        this.onBoardAnalyticsHelper = ((DclApplication) application4).getDclOnBoardCommonsComponent().provideDclOnBoardAnalyticsHelper();
        GuestData guestData = this.guestData;
        if (guestData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guestData");
            guestData = null;
        }
        if (guestData.isAuthenticated()) {
            OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper = this.onBoardMetricsAnalyticsHelper;
            if (onBoardMetricsAnalyticsHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onBoardMetricsAnalyticsHelper");
                onBoardMetricsAnalyticsHelper = null;
            }
            GuestData guestData2 = this.guestData;
            if (guestData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("guestData");
                guestData2 = null;
            }
            onBoardMetricsAnalyticsHelper.setGuestDataAttrs(guestData2);
            DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper = this.onBoardAnalyticsHelper;
            if (dclOnBoardAnalyticsHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onBoardAnalyticsHelper");
                dclOnBoardAnalyticsHelper = null;
            }
            GuestData guestData3 = this.guestData;
            if (guestData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("guestData");
                guestData3 = null;
            }
            dclOnBoardAnalyticsHelper.setCastawayId(guestData3.getCastawayId());
        } else {
            OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper2 = this.onBoardMetricsAnalyticsHelper;
            if (onBoardMetricsAnalyticsHelper2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onBoardMetricsAnalyticsHelper");
                onBoardMetricsAnalyticsHelper2 = null;
            }
            onBoardMetricsAnalyticsHelper2.setDefaultValuesToBasicData();
        }
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.activities.SplashScreenActivity$onCreate$1, reason: invalid class name */
    /* JADX INFO: compiled from: SplashScreenActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.activities.SplashScreenActivity$onCreate$1", f = "SplashScreenActivity.kt", i = {}, l = {83, 91}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = SplashScreenActivity.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
        
            if (r11.executeFlutterWarmUpWorker(r10) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Deferred[] deferredArr = {BuildersKt.async$default(coroutineScope, Dispatchers.getIO(), (CoroutineStart) null, new C00261(SplashScreenActivity.this, null), 2, (Object) null), BuildersKt.async$default(coroutineScope, Dispatchers.getDefault(), (CoroutineStart) null, new AnonymousClass2(SplashScreenActivity.this, null), 2, (Object) null)};
                this.label = 1;
                if (AwaitKt.awaitAll(deferredArr, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            SplashScreenActivity splashScreenActivity = SplashScreenActivity.this;
            this.label = 2;
        }

        /* JADX INFO: renamed from: com.disney.cruise.disneycruise.activities.SplashScreenActivity$onCreate$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: SplashScreenActivity.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.cruise.disneycruise.activities.SplashScreenActivity$onCreate$1$1", f = "SplashScreenActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00261 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ SplashScreenActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00261(SplashScreenActivity splashScreenActivity, Continuation<? super C00261> continuation) {
                super(2, continuation);
                this.this$0 = splashScreenActivity;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00261(this.this$0, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                DclBaseSplashActivity dclBaseSplashActivity = this.this$0;
                dclBaseSplashActivity.fetchFcmToken(dclBaseSplashActivity);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.disney.cruise.disneycruise.activities.SplashScreenActivity$onCreate$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: SplashScreenActivity.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.cruise.disneycruise.activities.SplashScreenActivity$onCreate$1$2", f = "SplashScreenActivity.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ SplashScreenActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(SplashScreenActivity splashScreenActivity, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = splashScreenActivity;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SplashScreenActivity splashScreenActivity = this.this$0;
                    this.label = 1;
                    if (splashScreenActivity.executeChatWorker(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onStart() {
        super.onStart();
        if (AppStateManager.getInstance().calculateState() == AppVoyageState.PRE_VOYAGE) {
            LocalBroadcastManager.getInstance(this).registerReceiver(this.vendomaticReceiver, new IntentFilter("vendomatic_fetch_executed"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object executeChatWorker(Continuation<? super Unit> continuation) {
        GuestData guestData = this.guestData;
        if (guestData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guestData");
            guestData = null;
        }
        if (!guestData.isAuthenticated()) {
            return Unit.INSTANCE;
        }
        OneTimeWorkRequest oneTimeWorkRequestFrom = OneTimeWorkRequest.Companion.from(ChatWorker.class);
        ((DclBaseSplashActivity) this).workManager.enqueue(oneTimeWorkRequestFrom);
        Flow workInfosFlow = ((DclBaseSplashActivity) this).workManager.getWorkInfosFlow(WorkQuery.fromIds(new UUID[]{oneTimeWorkRequestFrom.getId()}));
        Intrinsics.checkNotNullExpressionValue(workInfosFlow, "getWorkInfosFlow(...)");
        Object objFirst = FlowKt.first(workInfosFlow, new AnonymousClass2(null), continuation);
        return objFirst == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFirst : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.activities.SplashScreenActivity$executeChatWorker$2, reason: invalid class name */
    /* JADX INFO: compiled from: SplashScreenActivity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00060\u0003H\n"}, d2 = {"<anonymous>", "", "workInfos", "", "Landroidx/work/WorkInfo;", "kotlin.jvm.PlatformType", ""}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.activities.SplashScreenActivity$executeChatWorker$2", f = "SplashScreenActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<List<WorkInfo>, Continuation<? super Boolean>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(List<WorkInfo> list, Continuation<? super Boolean> continuation) {
            return create(list, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            WorkInfo.State state;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List list = (List) this.L$0;
            Intrinsics.checkNotNull(list);
            WorkInfo workInfo = (WorkInfo) CollectionsKt.firstOrNull(list);
            boolean z = false;
            if (workInfo != null && (state = workInfo.getState()) != null && state.isFinished()) {
                z = true;
            }
            return Boxing.boxBoolean(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object executeFlutterWarmUpWorker(Continuation<? super Unit> continuation) {
        OneTimeWorkRequest oneTimeWorkRequestFrom = OneTimeWorkRequest.Companion.from(WarmUpWorker.class);
        ((DclBaseSplashActivity) this).workManager.enqueue(oneTimeWorkRequestFrom);
        Flow workInfosFlow = ((DclBaseSplashActivity) this).workManager.getWorkInfosFlow(WorkQuery.fromIds(new UUID[]{oneTimeWorkRequestFrom.getId()}));
        Intrinsics.checkNotNullExpressionValue(workInfosFlow, "getWorkInfosFlow(...)");
        Object objFirst = FlowKt.first(workInfosFlow, new C02662(null), continuation);
        return objFirst == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFirst : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.activities.SplashScreenActivity$executeFlutterWarmUpWorker$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SplashScreenActivity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00060\u0003H\n"}, d2 = {"<anonymous>", "", "workInfos", "", "Landroidx/work/WorkInfo;", "kotlin.jvm.PlatformType", ""}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.activities.SplashScreenActivity$executeFlutterWarmUpWorker$2", f = "SplashScreenActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C02662 extends SuspendLambda implements Function2<List<WorkInfo>, Continuation<? super Boolean>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C02662(Continuation<? super C02662> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C02662 c02662 = new C02662(continuation);
            c02662.L$0 = obj;
            return c02662;
        }

        public final Object invoke(List<WorkInfo> list, Continuation<? super Boolean> continuation) {
            return create(list, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            WorkInfo.State state;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List list = (List) this.L$0;
            Intrinsics.checkNotNull(list);
            WorkInfo workInfo = (WorkInfo) CollectionsKt.firstOrNull(list);
            boolean z = false;
            if (workInfo != null && (state = workInfo.getState()) != null && state.isFinished()) {
                z = true;
            }
            return Boxing.boxBoolean(z);
        }
    }

    protected AppVoyageState getCurrentOnBoardState() {
        AppVoyageState state = AppStateManager.getInstance().getState();
        Intrinsics.checkNotNullExpressionValue(state, "getState(...)");
        return state;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void showNextScreen() {
        Intent intent;
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commons.di.CommonsComponentProvider");
        AuthenticationManager authenticationManager = ((CommonsComponentProvider) application).getCommonsComponent().getAuthenticationManager();
        AppVoyageState appVoyageStateCalculateState = AppStateManager.getInstance().calculateState();
        int i = appVoyageStateCalculateState == null ? -1 : WhenMappings.$EnumSwitchMapping$0[appVoyageStateCalculateState.ordinal()];
        if (i == 1) {
            ((DclBaseSplashActivity) this).workManager.enqueue(OneTimeWorkRequest.Companion.from(VendomaticWorker.class));
            this.intentActivity = getIntent();
            return;
        }
        if (i == 2) {
            Intent intent2 = new Intent((Context) this, (Class<?>) ConfirmationScreenActivity.class);
            Bundle extras = getIntent().getExtras();
            if (extras != null) {
                intent2.putExtras(extras);
            }
            startActivity(intent2);
            return;
        }
        if (i == 3) {
            Intent intent3 = new Intent((Context) this, (Class<?>) DclFoundationParentActivity.class);
            ((DclBaseSplashActivity) this).workManager.enqueueUniqueWork("DownloadModelWorker", ExistingWorkPolicy.KEEP, OneTimeWorkRequest.Companion.from(DownloadModelWorker.class));
            Bundle extras2 = getIntent().getExtras();
            if (extras2 != null) {
                intent3.putExtras(extras2);
            }
            startActivity(intent3);
            return;
        }
        if (i == 4) {
            Intent intent4 = new Intent((Context) this, (Class<?>) PostVoyageActivity.class);
            overridePendingTransition(R$anim.pull_up_from_bottom, R$anim.do_nothing);
            Bundle extras3 = getIntent().getExtras();
            if (extras3 != null) {
                intent4.putExtras(extras3);
            }
            startActivity(intent4);
            return;
        }
        if (!authenticationManager.isUserAuthenticated()) {
            intent = new Intent((Context) this, (Class<?>) LandingPageActivity.class);
        } else {
            intent = new Intent((Context) this, (Class<?>) DclFoundationAtHomeActivity.class);
        }
        Bundle extras4 = getIntent().getExtras();
        if (extras4 != null) {
            intent.putExtras(extras4);
        }
        startActivity(intent);
    }

    protected void updateNetworkDataAnalytics() {
        OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper = null;
        if (getCurrentOnBoardState() == AppVoyageState.IN_VOYAGE) {
            OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper2 = this.onBoardMetricsAnalyticsHelper;
            if (onBoardMetricsAnalyticsHelper2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onBoardMetricsAnalyticsHelper");
            } else {
                onBoardMetricsAnalyticsHelper = onBoardMetricsAnalyticsHelper2;
            }
            onBoardMetricsAnalyticsHelper.setNetworkDataAttrs(((DclBaseSplashActivity) this).networkConnectionHelper.getMacAddress(), StringsKt.replace$default(((DclBaseSplashActivity) this).networkConnectionHelper.getSsid(), "\"", "", false, 4, (Object) null));
            return;
        }
        OnBoardMetricsAnalyticsHelper onBoardMetricsAnalyticsHelper3 = this.onBoardMetricsAnalyticsHelper;
        if (onBoardMetricsAnalyticsHelper3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onBoardMetricsAnalyticsHelper");
        } else {
            onBoardMetricsAnalyticsHelper = onBoardMetricsAnalyticsHelper3;
        }
        onBoardMetricsAnalyticsHelper.setNetworkDataAttrs("N/A", "N/A");
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onStop() {
        if (AppStateManager.getInstance().getState() == AppVoyageState.PRE_VOYAGE || AppStateManager.getInstance().getState() == AppVoyageState.POST_VOYAGE) {
            LocalBroadcastManager.getInstance(this).unregisterReceiver(this.vendomaticReceiver);
        }
        super.onStop();
    }
}
