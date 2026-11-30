package com.adobe.marketing.mobile.services.ui.common;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import com.adobe.marketing.mobile.core.R;
import com.adobe.marketing.mobile.internal.util.ActivityCompatOwnerUtils;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceConstants;
import com.adobe.marketing.mobile.services.ui.AlreadyDismissed;
import com.adobe.marketing.mobile.services.ui.AlreadyHidden;
import com.adobe.marketing.mobile.services.ui.AlreadyShown;
import com.adobe.marketing.mobile.services.ui.ConflictingPresentation;
import com.adobe.marketing.mobile.services.ui.NoActivityToDetachFrom;
import com.adobe.marketing.mobile.services.ui.NoAttachableActivity;
import com.adobe.marketing.mobile.services.ui.Presentable;
import com.adobe.marketing.mobile.services.ui.Presentation;
import com.adobe.marketing.mobile.services.ui.PresentationDelegate;
import com.adobe.marketing.mobile.services.ui.PresentationUtilityProvider;
import com.adobe.marketing.mobile.services.ui.SuppressedByAppDeveloper;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Random;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AEPPresentable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\b \u0018\u0000 =*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u00020\u0004:\u0001=B7\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eBO\b\u0011\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0002\u0010\u0015J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0018H\u0003J\u0016\u0010$\u001a\u00020\"2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0&H\u0014J\u0010\u0010'\u001a\u00020\"2\u0006\u0010(\u001a\u00020\u0018H\u0003J\b\u0010)\u001a\u00020\"H\u0016J\u0010\u0010)\u001a\u00020\"2\u0006\u0010*\u001a\u00020\u0018H\u0003J\b\u0010+\u001a\u00020,H&J\u0010\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H&J\b\u00101\u001a\u000202H\u0016J\u0015\u00103\u001a\u0002002\u0006\u00104\u001a\u000200H\u0001¢\u0006\u0002\b5J\u001a\u00106\u001a\u00020,2\u0010\u00107\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000208H&J\b\u00109\u001a\u00020\"H\u0016J\u0010\u0010:\u001a\u00020\"2\u0006\u0010*\u001a\u00020\u0018H\u0016J\u0010\u0010;\u001a\u00020\"2\u0006\u0010*\u001a\u00020\u0018H\u0016J\b\u0010<\u001a\u00020\"H\u0016J\u0010\u0010<\u001a\u00020\"2\u0006\u0010*\u001a\u00020\u0018H\u0003R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0019\u001a\u00020\u001a8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u0010X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/common/AEPPresentable;", "T", "Lcom/adobe/marketing/mobile/services/ui/Presentation;", "Lcom/adobe/marketing/mobile/services/ui/Presentable;", "Lcom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider$AppLifecycleListener;", "presentation", "presentationUtilityProvider", "Lcom/adobe/marketing/mobile/services/ui/PresentationUtilityProvider;", "presentationDelegate", "Lcom/adobe/marketing/mobile/services/ui/PresentationDelegate;", "appLifecycleProvider", "Lcom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider;", "mainScope", "Lkotlinx/coroutines/CoroutineScope;", "(Lcom/adobe/marketing/mobile/services/ui/Presentation;Lcom/adobe/marketing/mobile/services/ui/PresentationUtilityProvider;Lcom/adobe/marketing/mobile/services/ui/PresentationDelegate;Lcom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider;Lkotlinx/coroutines/CoroutineScope;)V", "presentationStateManager", "Lcom/adobe/marketing/mobile/services/ui/common/PresentationStateManager;", "activityCompatOwnerUtils", "Lcom/adobe/marketing/mobile/internal/util/ActivityCompatOwnerUtils;", "presentationObserver", "Lcom/adobe/marketing/mobile/services/ui/common/PresentationObserver;", "(Lcom/adobe/marketing/mobile/services/ui/Presentation;Lcom/adobe/marketing/mobile/services/ui/PresentationUtilityProvider;Lcom/adobe/marketing/mobile/services/ui/PresentationDelegate;Lcom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider;Lcom/adobe/marketing/mobile/services/ui/common/PresentationStateManager;Lcom/adobe/marketing/mobile/internal/util/ActivityCompatOwnerUtils;Lkotlinx/coroutines/CoroutineScope;Lcom/adobe/marketing/mobile/services/ui/common/PresentationObserver;)V", "attachmentHandle", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "contentIdentifier", "", "getContentIdentifier$core_phoneRelease$annotations", "()V", "getContentIdentifier$core_phoneRelease", "()I", "getPresentationStateManager", "()Lcom/adobe/marketing/mobile/services/ui/common/PresentationStateManager;", "attach", "", "activityToAttach", "awaitExitAnimation", "onAnimationComplete", "Lkotlin/Function0;", "detach", "activityToDetach", "dismiss", "activity", "gateDisplay", "", "getContent", "Landroidx/compose/ui/platform/ComposeView;", "activityContext", "Landroid/content/Context;", "getState", "Lcom/adobe/marketing/mobile/services/ui/Presentable$State;", "getThemedContext", "context", "getThemedContext$core_phoneRelease", "hasConflicts", "visiblePresentations", "", "hide", "onActivityDestroyed", "onActivityResumed", "show", "Companion", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class AEPPresentable<T extends Presentation<T>> implements Presentable<T>, AppLifecycleProvider.AppLifecycleListener {
    private static final String LOG_SOURCE = "AEPPresentable";
    private final ActivityCompatOwnerUtils activityCompatOwnerUtils;
    private final AppLifecycleProvider appLifecycleProvider;
    private WeakReference<Activity> attachmentHandle;
    private final int contentIdentifier;
    private final CoroutineScope mainScope;
    private final Presentation<T> presentation;
    private final PresentationDelegate presentationDelegate;
    private final PresentationObserver presentationObserver;
    private final PresentationStateManager presentationStateManager;
    private final PresentationUtilityProvider presentationUtilityProvider;

    public static /* synthetic */ void getContentIdentifier$core_phoneRelease$annotations() {
    }

    public abstract boolean gateDisplay();

    public abstract ComposeView getContent(Context activityContext);

    public abstract boolean hasConflicts(List<? extends Presentation<?>> visiblePresentations);

    protected final PresentationStateManager getPresentationStateManager() {
        return this.presentationStateManager;
    }

    /* JADX INFO: renamed from: getContentIdentifier$core_phoneRelease, reason: from getter */
    public final int getContentIdentifier() {
        return this.contentIdentifier;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AEPPresentable(Presentation<T> presentation, PresentationUtilityProvider presentationUtilityProvider, PresentationDelegate presentationDelegate, AppLifecycleProvider appLifecycleProvider, CoroutineScope mainScope) {
        this(presentation, presentationUtilityProvider, presentationDelegate, appLifecycleProvider, new PresentationStateManager(), new ActivityCompatOwnerUtils(), mainScope, PresentationObserver.INSTANCE.getINSTANCE$core_phoneRelease());
        Intrinsics.checkNotNullParameter(presentation, "presentation");
        Intrinsics.checkNotNullParameter(presentationUtilityProvider, "presentationUtilityProvider");
        Intrinsics.checkNotNullParameter(appLifecycleProvider, "appLifecycleProvider");
        Intrinsics.checkNotNullParameter(mainScope, "mainScope");
    }

    public AEPPresentable(Presentation<T> presentation, PresentationUtilityProvider presentationUtilityProvider, PresentationDelegate presentationDelegate, AppLifecycleProvider appLifecycleProvider, PresentationStateManager presentationStateManager, ActivityCompatOwnerUtils activityCompatOwnerUtils, CoroutineScope mainScope, PresentationObserver presentationObserver) {
        Intrinsics.checkNotNullParameter(presentation, "presentation");
        Intrinsics.checkNotNullParameter(presentationUtilityProvider, "presentationUtilityProvider");
        Intrinsics.checkNotNullParameter(appLifecycleProvider, "appLifecycleProvider");
        Intrinsics.checkNotNullParameter(presentationStateManager, "presentationStateManager");
        Intrinsics.checkNotNullParameter(activityCompatOwnerUtils, "activityCompatOwnerUtils");
        Intrinsics.checkNotNullParameter(mainScope, "mainScope");
        Intrinsics.checkNotNullParameter(presentationObserver, "presentationObserver");
        this.contentIdentifier = new Random().nextInt();
        this.attachmentHandle = new WeakReference<>(null);
        this.presentation = presentation;
        this.presentationUtilityProvider = presentationUtilityProvider;
        this.presentationDelegate = presentationDelegate;
        this.appLifecycleProvider = appLifecycleProvider;
        this.presentationStateManager = presentationStateManager;
        this.activityCompatOwnerUtils = activityCompatOwnerUtils;
        this.mainScope = mainScope;
        this.presentationObserver = presentationObserver;
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.services.ui.common.AEPPresentable$show$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AEPPresentable.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lcom/adobe/marketing/mobile/services/ui/Presentation;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.adobe.marketing.mobile.services.ui.common.AEPPresentable$show$1", f = "AEPPresentable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C09271 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ AEPPresentable<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09271(AEPPresentable<T> aEPPresentable, Continuation<? super C09271> continuation) {
            super(2, continuation);
            this.this$0 = aEPPresentable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C09271(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09271) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.this$0.getState() != Presentable.State.VISIBLE) {
                Activity currentActivity = ((AEPPresentable) this.this$0).presentationUtilityProvider.getCurrentActivity();
                if (currentActivity == null) {
                    Log.debug(ServiceConstants.LOG_TAG, AEPPresentable.LOG_SOURCE, "Current activity is null. Cannot show presentable.", new Object[0]);
                    ((AEPPresentable) this.this$0).presentation.getListener().onError(this.this$0, NoAttachableActivity.INSTANCE);
                    return Unit.INSTANCE;
                }
                AEPPresentable<T> aEPPresentable = this.this$0;
                if (aEPPresentable.hasConflicts(((AEPPresentable) aEPPresentable).presentationObserver.getVisiblePresentations$core_phoneRelease())) {
                    Log.debug(ServiceConstants.LOG_TAG, AEPPresentable.LOG_SOURCE, "Presentable has conflicts with other visible presentations. Ignoring show request.", new Object[0]);
                    ((AEPPresentable) this.this$0).presentation.getListener().onError(this.this$0, ConflictingPresentation.INSTANCE);
                    return Unit.INSTANCE;
                }
                if (this.this$0.gateDisplay()) {
                    PresentationDelegate presentationDelegate = ((AEPPresentable) this.this$0).presentationDelegate;
                    if (!(presentationDelegate != null ? presentationDelegate.canShow(this.this$0) : true)) {
                        Log.debug(ServiceConstants.LOG_TAG, AEPPresentable.LOG_SOURCE, "Presentable couldn't be displayed, PresentationDelegate#canShow states the presentable should not be displayed.", new Object[0]);
                        ((AEPPresentable) this.this$0).presentation.getListener().onError(this.this$0, SuppressedByAppDeveloper.INSTANCE);
                        return Unit.INSTANCE;
                    }
                }
                this.this$0.show(currentActivity);
                ((AEPPresentable) this.this$0).appLifecycleProvider.registerListener$core_phoneRelease(this.this$0);
                ((AEPPresentable) this.this$0).presentation.getListener().onShow(this.this$0);
                PresentationDelegate presentationDelegate2 = ((AEPPresentable) this.this$0).presentationDelegate;
                if (presentationDelegate2 != null) {
                    presentationDelegate2.onShow(this.this$0);
                }
                ((AEPPresentable) this.this$0).presentationObserver.onPresentationVisible$core_phoneRelease(this.this$0.getPresentation());
                return Unit.INSTANCE;
            }
            Log.debug(ServiceConstants.LOG_TAG, AEPPresentable.LOG_SOURCE, "Presentable is already shown. Ignoring show request.", new Object[0]);
            ((AEPPresentable) this.this$0).presentation.getListener().onError(this.this$0, AlreadyShown.INSTANCE);
            return Unit.INSTANCE;
        }
    }

    @Override // com.adobe.marketing.mobile.services.ui.Presentable
    public void show() {
        BuildersKt__Builders_commonKt.launch$default(this.mainScope, null, null, new C09271(this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.services.ui.common.AEPPresentable$dismiss$1, reason: invalid class name */
    /* JADX INFO: compiled from: AEPPresentable.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lcom/adobe/marketing/mobile/services/ui/Presentation;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.adobe.marketing.mobile.services.ui.common.AEPPresentable$dismiss$1", f = "AEPPresentable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ AEPPresentable<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(AEPPresentable<T> aEPPresentable, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = aEPPresentable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ((AEPPresentable) this.this$0).appLifecycleProvider.unregisterListener$core_phoneRelease(this.this$0);
                if (this.this$0.getState() != Presentable.State.DETACHED) {
                    Activity currentActivity = ((AEPPresentable) this.this$0).presentationUtilityProvider.getCurrentActivity();
                    if (currentActivity != null) {
                        this.this$0.dismiss(currentActivity);
                        ((AEPPresentable) this.this$0).presentation.getListener().onDismiss(this.this$0);
                        PresentationDelegate presentationDelegate = ((AEPPresentable) this.this$0).presentationDelegate;
                        if (presentationDelegate != null) {
                            presentationDelegate.onDismiss(this.this$0);
                        }
                        ((AEPPresentable) this.this$0).presentationObserver.onPresentationInvisible$core_phoneRelease(this.this$0.getPresentation());
                        return Unit.INSTANCE;
                    }
                    Log.debug(ServiceConstants.LOG_TAG, AEPPresentable.LOG_SOURCE, "Current activity is null. Cannot dismiss presentable.", new Object[0]);
                    ((AEPPresentable) this.this$0).presentation.getListener().onError(this.this$0, NoActivityToDetachFrom.INSTANCE);
                    return Unit.INSTANCE;
                }
                Log.debug(ServiceConstants.LOG_TAG, AEPPresentable.LOG_SOURCE, "Presentable is already detached. Ignoring dismiss request.", new Object[0]);
                ((AEPPresentable) this.this$0).presentation.getListener().onError(this.this$0, AlreadyDismissed.INSTANCE);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.adobe.marketing.mobile.services.ui.Presentable
    public void dismiss() {
        BuildersKt__Builders_commonKt.launch$default(this.mainScope, null, null, new AnonymousClass1(this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.services.ui.common.AEPPresentable$hide$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AEPPresentable.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lcom/adobe/marketing/mobile/services/ui/Presentation;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.adobe.marketing.mobile.services.ui.common.AEPPresentable$hide$1", f = "AEPPresentable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C09241 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ AEPPresentable<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09241(AEPPresentable<T> aEPPresentable, Continuation<? super C09241> continuation) {
            super(2, continuation);
            this.this$0 = aEPPresentable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C09241(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09241) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.this$0.getState() != Presentable.State.VISIBLE) {
                Log.debug(ServiceConstants.LOG_TAG, AEPPresentable.LOG_SOURCE, "Presentable is already hidden. Ignoring hide request.", new Object[0]);
                ((AEPPresentable) this.this$0).presentation.getListener().onError(this.this$0, AlreadyHidden.INSTANCE);
                return Unit.INSTANCE;
            }
            this.this$0.getPresentationStateManager().onHidden();
            ((AEPPresentable) this.this$0).presentation.getListener().onHide(this.this$0);
            PresentationDelegate presentationDelegate = ((AEPPresentable) this.this$0).presentationDelegate;
            if (presentationDelegate != null) {
                presentationDelegate.onHide(this.this$0);
            }
            ((AEPPresentable) this.this$0).presentationObserver.onPresentationInvisible$core_phoneRelease(this.this$0.getPresentation());
            return Unit.INSTANCE;
        }
    }

    @Override // com.adobe.marketing.mobile.services.ui.Presentable
    public void hide() {
        BuildersKt__Builders_commonKt.launch$default(this.mainScope, null, null, new C09241(this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.services.ui.common.AEPPresentable$onActivityResumed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AEPPresentable.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lcom/adobe/marketing/mobile/services/ui/Presentation;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.adobe.marketing.mobile.services.ui.common.AEPPresentable$onActivityResumed$1", f = "AEPPresentable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C09261 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        int label;
        final /* synthetic */ AEPPresentable<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09261(AEPPresentable<T> aEPPresentable, Activity activity, Continuation<? super C09261> continuation) {
            super(2, continuation);
            this.this$0 = aEPPresentable;
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C09261(this.this$0, this.$activity, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09261) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.this$0.getState() == Presentable.State.VISIBLE) {
                Activity activity = (Activity) ((AEPPresentable) this.this$0).attachmentHandle.get();
                if (activity != null && !Intrinsics.areEqual(activity, this.$activity)) {
                    Log.trace(ServiceConstants.LOG_TAG, AEPPresentable.LOG_SOURCE, "Detaching from " + activity + " before attaching to " + this.$activity + '.', new Object[0]);
                    this.this$0.detach(activity);
                }
                this.this$0.attach(this.$activity);
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.adobe.marketing.mobile.services.ui.common.AppLifecycleProvider.AppLifecycleListener
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        BuildersKt__Builders_commonKt.launch$default(this.mainScope, null, null, new C09261(this, activity, null), 3, null);
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.services.ui.common.AEPPresentable$onActivityDestroyed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AEPPresentable.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lcom/adobe/marketing/mobile/services/ui/Presentation;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.adobe.marketing.mobile.services.ui.common.AEPPresentable$onActivityDestroyed$1", f = "AEPPresentable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C09251 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        int label;
        final /* synthetic */ AEPPresentable<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09251(AEPPresentable<T> aEPPresentable, Activity activity, Continuation<? super C09251> continuation) {
            super(2, continuation);
            this.this$0 = aEPPresentable;
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C09251(this.this$0, this.$activity, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09251) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.detach(this.$activity);
            return Unit.INSTANCE;
        }
    }

    @Override // com.adobe.marketing.mobile.services.ui.common.AppLifecycleProvider.AppLifecycleListener
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        BuildersKt__Builders_commonKt.launch$default(this.mainScope, null, null, new C09251(this, activity, null), 3, null);
    }

    @Override // com.adobe.marketing.mobile.services.ui.Presentable
    public Presentable.State getState() {
        return this.presentationStateManager.getPresentableState().getValue();
    }

    protected void awaitExitAnimation(Function0<Unit> onAnimationComplete) {
        Intrinsics.checkNotNullParameter(onAnimationComplete, "onAnimationComplete");
        onAnimationComplete.invoke();
    }

    public final Context getThemedContext$core_phoneRelease(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, themeNewTheme);
            contextThemeWrapper.getTheme().applyStyle(R.style.AepSdkUiService_OverrideTheme, true);
            return contextThemeWrapper;
        } catch (Exception e) {
            Log.error(ServiceConstants.LOG_TAG, LOG_SOURCE, "Error while creating themed context", e);
            return context;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void show(Activity activity) {
        attach(activity);
        this.presentationStateManager.onShown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void attach(Activity activityToAttach) {
        if (activityToAttach.findViewById(this.contentIdentifier) != null) {
            Log.debug(ServiceConstants.LOG_TAG, LOG_SOURCE, "Compose view already exists with id: " + this.contentIdentifier + ". Showing it instead of creating a new one.", new Object[0]);
            return;
        }
        this.activityCompatOwnerUtils.attachActivityCompatOwner$core_phoneRelease(activityToAttach);
        ComposeView content = getContent(activityToAttach);
        content.setId(this.contentIdentifier);
        ((ViewGroup) activityToAttach.findViewById(android.R.id.content)).addView(content);
        this.attachmentHandle = new WeakReference<>(activityToAttach);
        Log.trace(ServiceConstants.LOG_TAG, LOG_SOURCE, "Attached " + this.contentIdentifier + " to " + activityToAttach + '.', new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismiss(final Activity activity) {
        this.presentationStateManager.onDetached();
        awaitExitAnimation(new Function0<Unit>(this) { // from class: com.adobe.marketing.mobile.services.ui.common.AEPPresentable.dismiss.2
            final /* synthetic */ AEPPresentable<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.detach(activity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void detach(Activity activityToDetach) {
        View viewFindViewById = activityToDetach.findViewById(android.R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "activityToDetach.findVie…yId(android.R.id.content)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        ComposeView composeView = (ComposeView) activityToDetach.findViewById(this.contentIdentifier);
        if (composeView == null) {
            Log.debug(ServiceConstants.LOG_TAG, LOG_SOURCE, "Compose view does not exist. Nothing to detach.", new Object[0]);
            return;
        }
        composeView.removeAllViews();
        viewGroup.removeView(composeView);
        if (Intrinsics.areEqual(this.attachmentHandle.get(), activityToDetach)) {
            Log.trace(ServiceConstants.LOG_TAG, LOG_SOURCE, "Clearing attachment handle (" + activityToDetach + ").", new Object[0]);
            this.attachmentHandle.clear();
        }
        this.activityCompatOwnerUtils.detachActivityCompatOwner$core_phoneRelease(activityToDetach);
        Log.trace(ServiceConstants.LOG_TAG, LOG_SOURCE, "Detached " + this.contentIdentifier + "from " + activityToDetach + '.', new Object[0]);
    }
}
