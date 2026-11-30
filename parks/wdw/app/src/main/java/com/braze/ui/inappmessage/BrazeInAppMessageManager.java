package com.braze.ui.inappmessage;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.view.View;
import android.view.animation.Animation;
import android.webkit.WebView;
import com.braze.Braze;
import com.braze.BrazeInternal;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.enums.inappmessage.MessageType;
import com.braze.enums.inappmessage.Orientation;
import com.braze.events.BrazeUserChangeEvent;
import com.braze.events.IEventSubscriber;
import com.braze.events.InAppMessageEvent;
import com.braze.events.SdkDataWipeEvent;
import com.braze.models.inappmessage.IInAppMessage;
import com.braze.models.inappmessage.InAppMessageHtml;
import com.braze.models.inappmessage.InAppMessageImmersiveBase;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.JsonUtils;
import com.braze.support.PermissionUtils;
import com.braze.ui.actions.brazeactions.BrazeActionUtils;
import com.braze.ui.inappmessage.BrazeInAppMessageManager;
import com.braze.ui.inappmessage.listeners.DefaultInAppMessageViewLifecycleListener;
import com.braze.ui.inappmessage.listeners.IInAppMessageManagerListener;
import com.braze.ui.inappmessage.listeners.IInAppMessageViewLifecycleListener;
import com.braze.ui.inappmessage.listeners.IWebViewClientStateListener;
import com.braze.ui.inappmessage.utils.BackgroundInAppMessagePreparer;
import com.braze.ui.inappmessage.views.IInAppMessageBackEventListener;
import com.braze.ui.inappmessage.views.IInAppMessageImmersiveView;
import com.braze.ui.inappmessage.views.IInAppMessageView;
import com.braze.ui.inappmessage.views.InAppMessageFullView;
import com.braze.ui.inappmessage.views.InAppMessageHtmlBaseView;
import com.braze.ui.support.ViewUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0017\u0018\u0000 Y2\u00020\u0001:\u0001YB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001f\u0010\u0003J \u0010!\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u0019H\u0096@¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0015H\u0017¢\u0006\u0004\b#\u0010$J#\u0010'\u001a\u00020\u00192\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010&\u001a\u0004\u0018\u00010%H\u0017¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020\rH\u0000¢\u0006\u0004\b)\u0010\u0003J\u000f\u0010,\u001a\u00020\rH\u0000¢\u0006\u0004\b+\u0010\u0003R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00101\u001a\u0002008\u0006X\u0087\u0004¢\u0006\f\n\u0004\b1\u00102\u0012\u0004\b3\u0010\u0003R&\u00105\u001a\b\u0012\u0004\u0012\u00020\u0015048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b5\u00106\u0012\u0004\b9\u0010\u0003\u001a\u0004\b7\u00108R#\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00050:8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u001e\u0010?\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001e\u0010B\u001a\n\u0012\u0004\u0012\u00020A\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010@R\u001e\u0010C\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010@R\u0018\u0010E\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010H\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010K\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010MR*\u0010N\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bN\u0010O\u0012\u0004\bS\u0010\u0003\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010\u0018R*\u0010T\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bT\u0010O\u0012\u0004\bW\u0010\u0003\u001a\u0004\bU\u0010Q\"\u0004\bV\u0010\u0018R\u0011\u0010X\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\bX\u0010\u001b¨\u0006Z"}, d2 = {"Lcom/braze/ui/inappmessage/BrazeInAppMessageManager;", "Lcom/braze/ui/inappmessage/InAppMessageManagerBase;", "<init>", "()V", "Lcom/braze/events/IEventSubscriber;", "Lcom/braze/events/InAppMessageEvent;", "createInAppMessageEventSubscriber", "()Lcom/braze/events/IEventSubscriber;", "Landroid/content/Context;", "context", "Lcom/braze/events/BrazeUserChangeEvent;", "createBrazeUserChangeEventSubscriber", "(Landroid/content/Context;)Lcom/braze/events/IEventSubscriber;", ResidentOffersDataFactory.EMPTY_STRING, "ensureSubscribedToInAppMessageEvents", "(Landroid/content/Context;)V", "Landroid/app/Activity;", "activity", "registerInAppMessageManager", "(Landroid/app/Activity;)V", "unregisterInAppMessageManager", "Lcom/braze/models/inappmessage/IInAppMessage;", "inAppMessage", "addInAppMessage", "(Lcom/braze/models/inappmessage/IInAppMessage;)V", ResidentOffersDataFactory.EMPTY_STRING, "requestDisplayInAppMessage", "()Z", "dismissed", "hideCurrentlyDisplayingInAppMessage", "(Z)V", "resetAfterInAppMessageClose", "isCarryOver", "displayInAppMessage", "(Lcom/braze/models/inappmessage/IInAppMessage;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyOrientationStatus", "(Lcom/braze/models/inappmessage/IInAppMessage;)Z", ResidentOffersDataFactory.EMPTY_STRING, "currentUserId", "isInAppMessageForTheSameUser", "(Lcom/braze/models/inappmessage/IInAppMessage;Ljava/lang/String;)Z", "pauseWebviewIfNecessary$android_sdk_ui_release", "pauseWebviewIfNecessary", "resumeWebviewIfNecessary$android_sdk_ui_release", "resumeWebviewIfNecessary", "Lcom/braze/ui/inappmessage/listeners/IInAppMessageViewLifecycleListener;", "inAppMessageViewLifecycleListener", "Lcom/braze/ui/inappmessage/listeners/IInAppMessageViewLifecycleListener;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "displayingInAppMessage", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getDisplayingInAppMessage$annotations", "Ljava/util/Stack;", "inAppMessageStack", "Ljava/util/Stack;", "getInAppMessageStack", "()Ljava/util/Stack;", "getInAppMessageStack$annotations", ResidentOffersDataFactory.EMPTY_STRING, "inAppMessageEventMap", "Ljava/util/Map;", "getInAppMessageEventMap", "()Ljava/util/Map;", "inAppMessageEventSubscriber", "Lcom/braze/events/IEventSubscriber;", "Lcom/braze/events/SdkDataWipeEvent;", "sdkDataWipeEventSubscriber", "brazeUserChangeEventSubscriber", ResidentOffersDataFactory.EMPTY_STRING, "originalOrientation", "Ljava/lang/Integer;", "Lcom/braze/configuration/BrazeConfigurationProvider;", "configurationProvider", "Lcom/braze/configuration/BrazeConfigurationProvider;", "Lcom/braze/ui/inappmessage/IInAppMessageViewWrapper;", "inAppMessageViewWrapper", "Lcom/braze/ui/inappmessage/IInAppMessageViewWrapper;", "Ljava/lang/String;", "carryoverInAppMessage", "Lcom/braze/models/inappmessage/IInAppMessage;", "getCarryoverInAppMessage", "()Lcom/braze/models/inappmessage/IInAppMessage;", "setCarryoverInAppMessage", "getCarryoverInAppMessage$annotations", "unregisteredInAppMessage", "getUnregisteredInAppMessage", "setUnregisteredInAppMessage", "getUnregisteredInAppMessage$annotations", "isCurrentlyDisplayingInAppMessage", "Companion", "android-sdk-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SuppressLint({"StaticFieldLeak"})
@SourceDebugExtension({"SMAP\nBrazeInAppMessageManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BrazeInAppMessageManager.kt\ncom/braze/ui/inappmessage/BrazeInAppMessageManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,828:1\n1#2:829\n*E\n"})
public class BrazeInAppMessageManager extends InAppMessageManagerBase {

    @Nullable
    private static volatile BrazeInAppMessageManager instance;

    @Nullable
    private IEventSubscriber<BrazeUserChangeEvent> brazeUserChangeEventSubscriber;

    @Nullable
    private IInAppMessage carryoverInAppMessage;

    @Nullable
    private BrazeConfigurationProvider configurationProvider;

    @Nullable
    private String currentUserId;

    @Nullable
    private IEventSubscriber<InAppMessageEvent> inAppMessageEventSubscriber;

    @Nullable
    private IInAppMessageViewWrapper inAppMessageViewWrapper;

    @Nullable
    private Integer originalOrientation;

    @Nullable
    private IEventSubscriber<SdkDataWipeEvent> sdkDataWipeEventSubscriber;

    @Nullable
    private IInAppMessage unregisteredInAppMessage;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final ReentrantLock instanceLock = new ReentrantLock();

    @NotNull
    private final IInAppMessageViewLifecycleListener inAppMessageViewLifecycleListener = new DefaultInAppMessageViewLifecycleListener();

    @JvmField
    @NotNull
    public final AtomicBoolean displayingInAppMessage = new AtomicBoolean(false);

    @NotNull
    private final Stack<IInAppMessage> inAppMessageStack = new Stack<>();

    @NotNull
    private final Map<IInAppMessage, InAppMessageEvent> inAppMessageEventMap = new LinkedHashMap();

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/braze/ui/inappmessage/BrazeInAppMessageManager$Companion;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Lcom/braze/models/inappmessage/IInAppMessage;", ResidentOffersDataFactory.EMPTY_STRING, "containsPushPermissionPrompt", "(Lcom/braze/models/inappmessage/IInAppMessage;)Z", "Lcom/braze/ui/inappmessage/BrazeInAppMessageManager;", "getInstance", "()Lcom/braze/ui/inappmessage/BrazeInAppMessageManager;", "Ljava/util/concurrent/locks/ReentrantLock;", "instanceLock", "Ljava/util/concurrent/locks/ReentrantLock;", "instance", "Lcom/braze/ui/inappmessage/BrazeInAppMessageManager;", "android-sdk-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean containsPushPermissionPrompt(IInAppMessage iInAppMessage) {
            return iInAppMessage instanceof InAppMessageHtml ? ((InAppMessageHtml) iInAppMessage).isPushPrimer() : BrazeActionUtils.containsAnyPushPermissionBrazeActions(iInAppMessage);
        }

        @JvmStatic
        @NotNull
        public final BrazeInAppMessageManager getInstance() {
            if (BrazeInAppMessageManager.instance != null) {
                BrazeInAppMessageManager brazeInAppMessageManager = BrazeInAppMessageManager.instance;
                Intrinsics.checkNotNull(brazeInAppMessageManager, "null cannot be cast to non-null type com.braze.ui.inappmessage.BrazeInAppMessageManager");
                return brazeInAppMessageManager;
            }
            ReentrantLock reentrantLock = BrazeInAppMessageManager.instanceLock;
            reentrantLock.lock();
            try {
                if (BrazeInAppMessageManager.instance == null) {
                    BrazeInAppMessageManager.instance = new BrazeInAppMessageManager();
                }
                Unit unit = Unit.INSTANCE;
                reentrantLock.unlock();
                BrazeInAppMessageManager brazeInAppMessageManager2 = BrazeInAppMessageManager.instance;
                Intrinsics.checkNotNull(brazeInAppMessageManager2, "null cannot be cast to non-null type com.braze.ui.inappmessage.BrazeInAppMessageManager");
                return brazeInAppMessageManager2;
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[InAppMessageOperation.values().length];
            try {
                iArr[InAppMessageOperation.DISPLAY_NOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InAppMessageOperation.DISPLAY_LATER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InAppMessageOperation.DISCARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InAppMessageOperation.REENQUEUE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[MessageType.values().length];
            try {
                iArr2[MessageType.HTML.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[MessageType.HTML_FULL.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.braze.ui.inappmessage.BrazeInAppMessageManager$displayInAppMessage$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.braze.ui.inappmessage.BrazeInAppMessageManager", f = "BrazeInAppMessageManager.kt", i = {0, 0, 0, 0}, l = {590}, m = "displayInAppMessage$suspendImpl", n = {"$this", "inAppMessage", "activity", "configProvider"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BrazeInAppMessageManager.displayInAppMessage$suspendImpl(BrazeInAppMessageManager.this, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.braze.ui.inappmessage.BrazeInAppMessageManager$hideCurrentlyDisplayingInAppMessage$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.braze.ui.inappmessage.BrazeInAppMessageManager$hideCurrentlyDisplayingInAppMessage$1", f = "BrazeInAppMessageManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C03581 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ IInAppMessageViewWrapper $inAppMessageWrapperView;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03581(IInAppMessageViewWrapper iInAppMessageViewWrapper, Continuation<? super C03581> continuation) {
            super(2, continuation);
            this.$inAppMessageWrapperView = iInAppMessageViewWrapper;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C03581(this.$inAppMessageWrapperView, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$inAppMessageWrapperView.close();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final IEventSubscriber<BrazeUserChangeEvent> createBrazeUserChangeEventSubscriber(Context context) {
        return new IEventSubscriber() { // from class: og.k0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                BrazeInAppMessageManager.createBrazeUserChangeEventSubscriber$lambda$57(this.a, (BrazeUserChangeEvent) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void createBrazeUserChangeEventSubscriber$lambda$57(final BrazeInAppMessageManager brazeInAppMessageManager, final BrazeUserChangeEvent brazeUserChangeEvent) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(brazeUserChangeEvent, "event");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) brazeInAppMessageManager, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: og.x0
            public final Object invoke() {
                return BrazeInAppMessageManager.createBrazeUserChangeEventSubscriber$lambda$57$lambda$54(brazeUserChangeEvent);
            }
        }, 6, (Object) null);
        final String currentUserId = brazeUserChangeEvent.getCurrentUserId();
        brazeInAppMessageManager.currentUserId = currentUserId;
        BrazeLogger.brazelog$default(brazeLogger, (Object) brazeInAppMessageManager, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.y0
            public final Object invoke() {
                return BrazeInAppMessageManager.createBrazeUserChangeEventSubscriber$lambda$57$lambda$55(currentUserId);
            }
        }, 7, (Object) null);
        CollectionsKt.removeAll(brazeInAppMessageManager.inAppMessageStack, new Function1() { // from class: og.z0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(BrazeInAppMessageManager.createBrazeUserChangeEventSubscriber$lambda$57$lambda$56(this.a, currentUserId, (IInAppMessage) obj));
            }
        });
        if (!brazeInAppMessageManager.isInAppMessageForTheSameUser(brazeInAppMessageManager.carryoverInAppMessage, currentUserId)) {
            brazeInAppMessageManager.carryoverInAppMessage = null;
        }
        if (!brazeInAppMessageManager.isInAppMessageForTheSameUser(brazeInAppMessageManager.unregisteredInAppMessage, currentUserId)) {
            brazeInAppMessageManager.unregisteredInAppMessage = null;
        }
        if (brazeInAppMessageManager.displayingInAppMessage.get()) {
            brazeInAppMessageManager.hideCurrentlyDisplayingInAppMessage(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String createBrazeUserChangeEventSubscriber$lambda$57$lambda$54(BrazeUserChangeEvent brazeUserChangeEvent) {
        return "InAppMessage manager handling new current user id: '" + brazeUserChangeEvent + "'";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String createBrazeUserChangeEventSubscriber$lambda$57$lambda$55(String str) {
        return "Removing in-app messages not from user " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean createBrazeUserChangeEventSubscriber$lambda$57$lambda$56(BrazeInAppMessageManager brazeInAppMessageManager, String str, IInAppMessage iInAppMessage) {
        return !brazeInAppMessageManager.isInAppMessageForTheSameUser(iInAppMessage, str);
    }

    private final IEventSubscriber<InAppMessageEvent> createInAppMessageEventSubscriber() {
        return new IEventSubscriber() { // from class: og.v0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) throws NoWhenBranchMatchedException {
                BrazeInAppMessageManager.createInAppMessageEventSubscriber$lambda$53(this.a, (InAppMessageEvent) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void createInAppMessageEventSubscriber$lambda$53(BrazeInAppMessageManager brazeInAppMessageManager, InAppMessageEvent inAppMessageEvent) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(inAppMessageEvent, "event");
        IInAppMessage inAppMessage = inAppMessageEvent.getInAppMessage();
        brazeInAppMessageManager.inAppMessageEventMap.put(inAppMessage, inAppMessageEvent);
        brazeInAppMessageManager.addInAppMessage(inAppMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String displayInAppMessage$lambda$37(IInAppMessage iInAppMessage) {
        return "Attempting to display in-app message with payload: " + JsonUtils.getPrettyPrintedString(iInAppMessage.getKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String displayInAppMessage$lambda$38() {
        return "A in-app message is currently being displayed. Adding in-app message back on the stack.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String displayInAppMessage$lambda$39() {
        return "Expiration timestamp not defined. Continuing.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String displayInAppMessage$lambda$40() {
        return "Not displaying control in-app message. Logging impression and ending display execution.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String displayInAppMessage$lambda$41() {
        return "Cannot show message containing an invalid Braze Action.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String displayInAppMessage$lambda$42() {
        return "Attempting to perform any fallback actions.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String displayInAppMessage$lambda$43() {
        return "Cannot show message containing a Push Prompt due to existing push prompt status, Android API version, or Target SDK level.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String displayInAppMessage$lambda$44() {
        return "Attempting to perform any fallback actions.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String displayInAppMessage$lambda$45() {
        return "Creating view wrapper for immersive in-app message.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String displayInAppMessage$lambda$46() {
        return "Creating view wrapper for base in-app message.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String displayInAppMessage$lambda$47() {
        return "Creating view wrapper for in-app message.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String displayInAppMessage$lambda$48() {
        return "In-app message view includes HTML. Delaying display until the content has finished loading.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void displayInAppMessage$lambda$51(IInAppMessageViewWrapper iInAppMessageViewWrapper, BrazeInAppMessageManager brazeInAppMessageManager, Activity activity) throws NoWhenBranchMatchedException {
        if (iInAppMessageViewWrapper != null) {
            try {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeInAppMessageManager, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.o0
                    public final Object invoke() {
                        return BrazeInAppMessageManager.displayInAppMessage$lambda$51$lambda$49();
                    }
                }, 7, (Object) null);
                iInAppMessageViewWrapper.open(activity);
            } catch (Exception e) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeInAppMessageManager, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: og.p0
                    public final Object invoke() {
                        return BrazeInAppMessageManager.displayInAppMessage$lambda$51$lambda$50();
                    }
                }, 4, (Object) null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String displayInAppMessage$lambda$51$lambda$49() {
        return "Page has finished loading. Opening in-app message view wrapper.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String displayInAppMessage$lambda$51$lambda$50() {
        return "Failed to open view wrapper in page finished listener";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String displayInAppMessage$lambda$52(IInAppMessage iInAppMessage) {
        return "Could not display in-app message with payload: " + JsonUtils.getPrettyPrintedString(iInAppMessage.getKey());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:101:0x0271 A[Catch: all -> 0x0267, TryCatch #3 {all -> 0x0267, blocks: (B:90:0x0203, B:92:0x0208, B:94:0x020e, B:96:0x0226, B:103:0x02af, B:105:0x02b5, B:108:0x02da, B:110:0x02de, B:112:0x02e4, B:107:0x02d7, B:99:0x026d, B:101:0x0271, B:102:0x0294, B:113:0x02ec, B:114:0x02f3, B:115:0x02f4, B:116:0x02fb), top: B:132:0x0203 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x0294 A[Catch: all -> 0x0267, TryCatch #3 {all -> 0x0267, blocks: (B:90:0x0203, B:92:0x0208, B:94:0x020e, B:96:0x0226, B:103:0x02af, B:105:0x02b5, B:108:0x02da, B:110:0x02de, B:112:0x02e4, B:107:0x02d7, B:99:0x026d, B:101:0x0271, B:102:0x0294, B:113:0x02ec, B:114:0x02f3, B:115:0x02f4, B:116:0x02fb), top: B:132:0x0203 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x02b5 A[Catch: all -> 0x0267, TryCatch #3 {all -> 0x0267, blocks: (B:90:0x0203, B:92:0x0208, B:94:0x020e, B:96:0x0226, B:103:0x02af, B:105:0x02b5, B:108:0x02da, B:110:0x02de, B:112:0x02e4, B:107:0x02d7, B:99:0x026d, B:101:0x0271, B:102:0x0294, B:113:0x02ec, B:114:0x02f3, B:115:0x02f4, B:116:0x02fb), top: B:132:0x0203 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x02d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x02d7 A[Catch: all -> 0x0267, TryCatch #3 {all -> 0x0267, blocks: (B:90:0x0203, B:92:0x0208, B:94:0x020e, B:96:0x0226, B:103:0x02af, B:105:0x02b5, B:108:0x02da, B:110:0x02de, B:112:0x02e4, B:107:0x02d7, B:99:0x026d, B:101:0x0271, B:102:0x0294, B:113:0x02ec, B:114:0x02f3, B:115:0x02f4, B:116:0x02fb), top: B:132:0x0203 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x02ec A[Catch: all -> 0x0267, TryCatch #3 {all -> 0x0267, blocks: (B:90:0x0203, B:92:0x0208, B:94:0x020e, B:96:0x0226, B:103:0x02af, B:105:0x02b5, B:108:0x02da, B:110:0x02de, B:112:0x02e4, B:107:0x02d7, B:99:0x026d, B:101:0x0271, B:102:0x0294, B:113:0x02ec, B:114:0x02f3, B:115:0x02f4, B:116:0x02fb), top: B:132:0x0203 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x02f4 A[Catch: all -> 0x0267, TryCatch #3 {all -> 0x0267, blocks: (B:90:0x0203, B:92:0x0208, B:94:0x020e, B:96:0x0226, B:103:0x02af, B:105:0x02b5, B:108:0x02da, B:110:0x02de, B:112:0x02e4, B:107:0x02d7, B:99:0x026d, B:101:0x0271, B:102:0x0294, B:113:0x02ec, B:114:0x02f3, B:115:0x02f4, B:116:0x02fb), top: B:132:0x0203 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0208 A[Catch: all -> 0x0267, TryCatch #3 {all -> 0x0267, blocks: (B:90:0x0203, B:92:0x0208, B:94:0x020e, B:96:0x0226, B:103:0x02af, B:105:0x02b5, B:108:0x02da, B:110:0x02de, B:112:0x02e4, B:107:0x02d7, B:99:0x026d, B:101:0x0271, B:102:0x0294, B:113:0x02ec, B:114:0x02f3, B:115:0x02f4, B:116:0x02fb), top: B:132:0x0203 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x020e A[Catch: all -> 0x0267, TryCatch #3 {all -> 0x0267, blocks: (B:90:0x0203, B:92:0x0208, B:94:0x020e, B:96:0x0226, B:103:0x02af, B:105:0x02b5, B:108:0x02da, B:110:0x02de, B:112:0x02e4, B:107:0x02d7, B:99:0x026d, B:101:0x0271, B:102:0x0294, B:113:0x02ec, B:114:0x02f3, B:115:0x02f4, B:116:0x02fb), top: B:132:0x0203 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0226 A[Catch: all -> 0x0267, TryCatch #3 {all -> 0x0267, blocks: (B:90:0x0203, B:92:0x0208, B:94:0x020e, B:96:0x0226, B:103:0x02af, B:105:0x02b5, B:108:0x02da, B:110:0x02de, B:112:0x02e4, B:107:0x02d7, B:99:0x026d, B:101:0x0271, B:102:0x0294, B:113:0x02ec, B:114:0x02f3, B:115:0x02f4, B:116:0x02fb), top: B:132:0x0203 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x026d A[Catch: all -> 0x0267, TryCatch #3 {all -> 0x0267, blocks: (B:90:0x0203, B:92:0x0208, B:94:0x020e, B:96:0x0226, B:103:0x02af, B:105:0x02b5, B:108:0x02da, B:110:0x02de, B:112:0x02e4, B:107:0x02d7, B:99:0x026d, B:101:0x0271, B:102:0x0294, B:113:0x02ec, B:114:0x02f3, B:115:0x02f4, B:116:0x02fb), top: B:132:0x0203 }] */
    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object displayInAppMessage$suspendImpl(BrazeInAppMessageManager brazeInAppMessageManager, IInAppMessage iInAppMessage, boolean z, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        Throwable th2;
        BrazeInAppMessageManager brazeInAppMessageManager2;
        final Activity activity;
        final BrazeInAppMessageManager brazeInAppMessageManager3;
        BrazeConfigurationProvider brazeConfigurationProvider;
        IInAppMessage iInAppMessage2;
        BrazeInAppMessageManager brazeInAppMessageManager4;
        BrazeInAppMessageManager brazeInAppMessageManager5;
        View view;
        Animation openingAnimation;
        Animation closingAnimation;
        IInAppMessageViewWrapperFactory inAppMessageViewWrapperFactory;
        final IInAppMessageViewWrapper iInAppMessageViewWrapperCreateInAppMessageViewWrapper;
        BrazeInAppMessageManager brazeInAppMessageManager6 = brazeInAppMessageManager;
        final IInAppMessage iInAppMessage3 = iInAppMessage;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = brazeInAppMessageManager6.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = brazeInAppMessageManager6.new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objG = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG);
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger, (Object) brazeInAppMessageManager6, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: og.o
                public final Object invoke() {
                    return BrazeInAppMessageManager.displayInAppMessage$lambda$37(iInAppMessage3);
                }
            }, 6, (Object) null);
            if (!brazeInAppMessageManager6.displayingInAppMessage.compareAndSet(false, true)) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) brazeInAppMessageManager6, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.t
                    public final Object invoke() {
                        return BrazeInAppMessageManager.displayInAppMessage$lambda$38();
                    }
                }, 7, (Object) null);
                brazeInAppMessageManager6.inAppMessageStack.push(iInAppMessage3);
                return Unit.INSTANCE;
            }
            try {
                WeakReference<Activity> weakReference = brazeInAppMessageManager6.mActivity;
                activity = weakReference != null ? weakReference.get() : null;
                if (activity == null) {
                    brazeInAppMessageManager6.carryoverInAppMessage = iInAppMessage3;
                    throw new Exception("No Activity is currently registered to receive in-app messages. Registering in-app message as carry-over in-app message. It will automatically be displayed when the next Activity registers to receive in-app messages.");
                }
                long expirationTimestamp = iInAppMessage3.getExpirationTimestamp();
                if (expirationTimestamp > 0) {
                    long jNowInMilliseconds = DateTimeUtils.nowInMilliseconds();
                    if (jNowInMilliseconds > expirationTimestamp) {
                        throw new Exception("In-app message is expired. Doing nothing. Expiration: " + expirationTimestamp + ". Current time: " + jNowInMilliseconds);
                    }
                } else {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) brazeInAppMessageManager6, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.u
                        public final Object invoke() {
                            return BrazeInAppMessageManager.displayInAppMessage$lambda$39();
                        }
                    }, 7, (Object) null);
                }
                if (!brazeInAppMessageManager.verifyOrientationStatus(iInAppMessage)) {
                    throw new Exception("Current orientation did not match specified orientation for in-app message. Doing nothing.");
                }
                BrazeConfigurationProvider brazeConfigurationProvider2 = brazeInAppMessageManager6.configurationProvider;
                if (brazeConfigurationProvider2 == null) {
                    throw new Exception("configurationProvider is null. The in-app message will not be displayed and will not beput back on the stack.");
                }
                if (!brazeInAppMessageManager6.isInAppMessageForTheSameUser(iInAppMessage3, brazeInAppMessageManager6.currentUserId)) {
                    String str = brazeInAppMessageManager6.currentUserId;
                    InAppMessageEvent inAppMessageEvent = brazeInAppMessageManager6.inAppMessageEventMap.get(iInAppMessage3);
                    throw new Exception("The last identified user '" + str + "' does not match the incoming in-app message's user '" + (inAppMessageEvent != null ? inAppMessageEvent.getUserId() : null) + "'. The in-app message will not be displayed and will not be put back on the stack.");
                }
                if (iInAppMessage3.isControl()) {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) brazeInAppMessageManager6, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.v
                        public final Object invoke() {
                            return BrazeInAppMessageManager.displayInAppMessage$lambda$40();
                        }
                    }, 7, (Object) null);
                    iInAppMessage3.logImpression();
                    brazeInAppMessageManager6.resetAfterInAppMessageClose();
                    return Unit.INSTANCE;
                }
                try {
                    if (BrazeActionUtils.containsInvalidBrazeAction(iInAppMessage3)) {
                        InAppMessageEvent inAppMessageEvent2 = brazeInAppMessageManager6.inAppMessageEventMap.get(iInAppMessage3);
                        BrazeLogger.Priority priority = BrazeLogger.Priority.I;
                        BrazeLogger.brazelog$default(brazeLogger, (Object) brazeInAppMessageManager6, priority, (Throwable) null, false, new Function0() { // from class: og.x
                            public final Object invoke() {
                                return BrazeInAppMessageManager.displayInAppMessage$lambda$41();
                            }
                        }, 6, (Object) null);
                        if (inAppMessageEvent2 != null) {
                            brazeInAppMessageManager5 = brazeInAppMessageManager;
                            BrazeLogger.brazelog$default(brazeLogger, (Object) brazeInAppMessageManager5, priority, (Throwable) null, false, new Function0() { // from class: og.y
                                public final Object invoke() {
                                    return BrazeInAppMessageManager.displayInAppMessage$lambda$42();
                                }
                            }, 6, (Object) null);
                            Context applicationContext = activity.getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                            BrazeInternal.retryInAppMessage(applicationContext, inAppMessageEvent2);
                        } else {
                            brazeInAppMessageManager5 = brazeInAppMessageManager;
                        }
                        brazeInAppMessageManager5.resetAfterInAppMessageClose();
                        return Unit.INSTANCE;
                    }
                    if (INSTANCE.containsPushPermissionPrompt(iInAppMessage3) && !PermissionUtils.wouldPushPermissionPromptDisplay(activity)) {
                        InAppMessageEvent inAppMessageEvent3 = brazeInAppMessageManager6.inAppMessageEventMap.get(iInAppMessage3);
                        BrazeLogger.Priority priority2 = BrazeLogger.Priority.I;
                        BrazeLogger.brazelog$default(brazeLogger, (Object) brazeInAppMessageManager6, priority2, (Throwable) null, false, new Function0() { // from class: og.z
                            public final Object invoke() {
                                return BrazeInAppMessageManager.displayInAppMessage$lambda$43();
                            }
                        }, 6, (Object) null);
                        if (inAppMessageEvent3 != null) {
                            brazeInAppMessageManager4 = brazeInAppMessageManager;
                            BrazeLogger.brazelog$default(brazeLogger, (Object) brazeInAppMessageManager4, priority2, (Throwable) null, false, new Function0() { // from class: og.a0
                                public final Object invoke() {
                                    return BrazeInAppMessageManager.displayInAppMessage$lambda$44();
                                }
                            }, 6, (Object) null);
                            Context applicationContext2 = activity.getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                            BrazeInternal.retryInAppMessage(applicationContext2, inAppMessageEvent3);
                        } else {
                            brazeInAppMessageManager4 = brazeInAppMessageManager;
                        }
                        brazeInAppMessageManager4.resetAfterInAppMessageClose();
                        return Unit.INSTANCE;
                    }
                    IInAppMessageViewFactory inAppMessageViewFactory = brazeInAppMessageManager.getInAppMessageViewFactory(iInAppMessage);
                    if (inAppMessageViewFactory == null) {
                        throw new Exception("ViewFactory from getInAppMessageViewFactory was null.");
                    }
                    int i3 = WhenMappings.$EnumSwitchMapping$1[iInAppMessage3.getMessageType().ordinal()];
                    l0 l0VarC = (i3 == 1 || i3 == 2) ? g1.c() : g1.b();
                    BrazeInAppMessageManager$displayInAppMessage$inAppMessageView$1 brazeInAppMessageManager$displayInAppMessage$inAppMessageView$1 = new BrazeInAppMessageManager$displayInAppMessage$inAppMessageView$1(inAppMessageViewFactory, activity, iInAppMessage3, null);
                    anonymousClass2.L$0 = brazeInAppMessageManager6;
                    anonymousClass2.L$1 = iInAppMessage3;
                    anonymousClass2.L$2 = activity;
                    anonymousClass2.L$3 = brazeConfigurationProvider2;
                    anonymousClass2.label = 1;
                    objG = i.g(l0VarC, brazeInAppMessageManager$displayInAppMessage$inAppMessageView$1, anonymousClass2);
                    if (objG == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    brazeInAppMessageManager3 = brazeInAppMessageManager6;
                    brazeConfigurationProvider = brazeConfigurationProvider2;
                    iInAppMessage2 = iInAppMessage3;
                    view = (View) objG;
                    if (view != 0) {
                        throw new Exception("The in-app message view returned from the IInAppMessageViewFactory was null. The in-app message will not be displayed and will not be put back on the stack.");
                    }
                    if (view.getParent() == null) {
                        throw new Exception("The in-app message view returned from the IInAppMessageViewFactory already has a parent. This is a sign that the view is being reused. The IInAppMessageViewFactory method createInAppMessageViewmust return a new view without a parent. The in-app message will not be displayed and will not be put back on the stack.");
                    }
                    openingAnimation = brazeInAppMessageManager3.getInAppMessageAnimationFactory().getOpeningAnimation(iInAppMessage2);
                    closingAnimation = brazeInAppMessageManager3.getInAppMessageAnimationFactory().getClosingAnimation(iInAppMessage2);
                    inAppMessageViewWrapperFactory = brazeInAppMessageManager3.getInAppMessageViewWrapperFactory();
                    if (view instanceof IInAppMessageImmersiveView) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeInAppMessageManager3, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.b0
                            public final Object invoke() {
                                return BrazeInAppMessageManager.displayInAppMessage$lambda$45();
                            }
                        }, 7, (Object) null);
                        IInAppMessageImmersiveView iInAppMessageImmersiveView = (IInAppMessageImmersiveView) view;
                        Intrinsics.checkNotNull(iInAppMessage2, "null cannot be cast to non-null type com.braze.models.inappmessage.InAppMessageImmersiveBase");
                        iInAppMessageViewWrapperCreateInAppMessageViewWrapper = inAppMessageViewWrapperFactory.createInAppMessageViewWrapper(view, iInAppMessage2, brazeInAppMessageManager3.inAppMessageViewLifecycleListener, brazeConfigurationProvider, openingAnimation, closingAnimation, iInAppMessageImmersiveView.getMessageClickableView(), iInAppMessageImmersiveView.getMessageButtonViews(((InAppMessageImmersiveBase) iInAppMessage2).getMessageButtons().size()), iInAppMessageImmersiveView.getMessageCloseButtonView());
                    } else if (view instanceof IInAppMessageView) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeInAppMessageManager3, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.c0
                            public final Object invoke() {
                                return BrazeInAppMessageManager.displayInAppMessage$lambda$46();
                            }
                        }, 7, (Object) null);
                        iInAppMessageViewWrapperCreateInAppMessageViewWrapper = inAppMessageViewWrapperFactory.createInAppMessageViewWrapper(view, iInAppMessage2, brazeInAppMessageManager3.inAppMessageViewLifecycleListener, brazeConfigurationProvider, openingAnimation, closingAnimation, ((IInAppMessageView) view).getMessageClickableView());
                    } else {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeInAppMessageManager3, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.p
                            public final Object invoke() {
                                return BrazeInAppMessageManager.displayInAppMessage$lambda$47();
                            }
                        }, 7, (Object) null);
                        iInAppMessageViewWrapperCreateInAppMessageViewWrapper = inAppMessageViewWrapperFactory.createInAppMessageViewWrapper(view, iInAppMessage2, brazeInAppMessageManager3.inAppMessageViewLifecycleListener, brazeConfigurationProvider, openingAnimation, closingAnimation, view);
                    }
                    brazeInAppMessageManager3.inAppMessageViewWrapper = iInAppMessageViewWrapperCreateInAppMessageViewWrapper;
                    if (view instanceof InAppMessageHtmlBaseView) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeInAppMessageManager3, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.q
                            public final Object invoke() {
                                return BrazeInAppMessageManager.displayInAppMessage$lambda$48();
                            }
                        }, 7, (Object) null);
                        ((InAppMessageHtmlBaseView) view).setHtmlPageFinishedListener(new IWebViewClientStateListener() { // from class: og.r
                            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                            @Override // com.braze.ui.inappmessage.listeners.IWebViewClientStateListener
                            public final void onPageFinished() throws NoWhenBranchMatchedException {
                                BrazeInAppMessageManager.displayInAppMessage$lambda$51(iInAppMessageViewWrapperCreateInAppMessageViewWrapper, brazeInAppMessageManager3, activity);
                            }
                        });
                    } else if (iInAppMessageViewWrapperCreateInAppMessageViewWrapper != null) {
                        iInAppMessageViewWrapperCreateInAppMessageViewWrapper.open(activity);
                    }
                    if (view instanceof InAppMessageFullView) {
                        new InAppMessageBackEventHandler(activity, (IInAppMessageBackEventListener) view);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    brazeInAppMessageManager6 = brazeInAppMessageManager;
                    th2 = th;
                    brazeInAppMessageManager2 = brazeInAppMessageManager6;
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeInAppMessageManager2, BrazeLogger.Priority.E, th2, false, new Function0() { // from class: og.s
                        public final Object invoke() {
                            return BrazeInAppMessageManager.displayInAppMessage$lambda$52(iInAppMessage3);
                        }
                    }, 4, (Object) null);
                    brazeInAppMessageManager2.resetAfterInAppMessageClose();
                    return Unit.INSTANCE;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            BrazeConfigurationProvider brazeConfigurationProvider3 = (BrazeConfigurationProvider) anonymousClass2.L$3;
            Activity activity2 = (Activity) anonymousClass2.L$2;
            IInAppMessage iInAppMessage4 = (IInAppMessage) anonymousClass2.L$1;
            BrazeInAppMessageManager brazeInAppMessageManager7 = (BrazeInAppMessageManager) anonymousClass2.L$0;
            try {
                ResultKt.throwOnFailure(objG);
                activity = activity2;
                iInAppMessage2 = iInAppMessage4;
                brazeInAppMessageManager3 = brazeInAppMessageManager7;
                brazeConfigurationProvider = brazeConfigurationProvider3;
                try {
                    view = (View) objG;
                    if (view != 0) {
                        throw new Exception("The in-app message view returned from the IInAppMessageViewFactory was null. The in-app message will not be displayed and will not be put back on the stack.");
                    }
                    if (view.getParent() == null) {
                        throw new Exception("The in-app message view returned from the IInAppMessageViewFactory already has a parent. This is a sign that the view is being reused. The IInAppMessageViewFactory method createInAppMessageViewmust return a new view without a parent. The in-app message will not be displayed and will not be put back on the stack.");
                    }
                    openingAnimation = brazeInAppMessageManager3.getInAppMessageAnimationFactory().getOpeningAnimation(iInAppMessage2);
                    closingAnimation = brazeInAppMessageManager3.getInAppMessageAnimationFactory().getClosingAnimation(iInAppMessage2);
                    inAppMessageViewWrapperFactory = brazeInAppMessageManager3.getInAppMessageViewWrapperFactory();
                    if (view instanceof IInAppMessageImmersiveView) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeInAppMessageManager3, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.b0
                            public final Object invoke() {
                                return BrazeInAppMessageManager.displayInAppMessage$lambda$45();
                            }
                        }, 7, (Object) null);
                        IInAppMessageImmersiveView iInAppMessageImmersiveView2 = (IInAppMessageImmersiveView) view;
                        Intrinsics.checkNotNull(iInAppMessage2, "null cannot be cast to non-null type com.braze.models.inappmessage.InAppMessageImmersiveBase");
                        iInAppMessageViewWrapperCreateInAppMessageViewWrapper = inAppMessageViewWrapperFactory.createInAppMessageViewWrapper(view, iInAppMessage2, brazeInAppMessageManager3.inAppMessageViewLifecycleListener, brazeConfigurationProvider, openingAnimation, closingAnimation, iInAppMessageImmersiveView2.getMessageClickableView(), iInAppMessageImmersiveView2.getMessageButtonViews(((InAppMessageImmersiveBase) iInAppMessage2).getMessageButtons().size()), iInAppMessageImmersiveView2.getMessageCloseButtonView());
                    } else if (view instanceof IInAppMessageView) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeInAppMessageManager3, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.c0
                            public final Object invoke() {
                                return BrazeInAppMessageManager.displayInAppMessage$lambda$46();
                            }
                        }, 7, (Object) null);
                        iInAppMessageViewWrapperCreateInAppMessageViewWrapper = inAppMessageViewWrapperFactory.createInAppMessageViewWrapper(view, iInAppMessage2, brazeInAppMessageManager3.inAppMessageViewLifecycleListener, brazeConfigurationProvider, openingAnimation, closingAnimation, ((IInAppMessageView) view).getMessageClickableView());
                    } else {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeInAppMessageManager3, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.p
                            public final Object invoke() {
                                return BrazeInAppMessageManager.displayInAppMessage$lambda$47();
                            }
                        }, 7, (Object) null);
                        iInAppMessageViewWrapperCreateInAppMessageViewWrapper = inAppMessageViewWrapperFactory.createInAppMessageViewWrapper(view, iInAppMessage2, brazeInAppMessageManager3.inAppMessageViewLifecycleListener, brazeConfigurationProvider, openingAnimation, closingAnimation, view);
                    }
                    brazeInAppMessageManager3.inAppMessageViewWrapper = iInAppMessageViewWrapperCreateInAppMessageViewWrapper;
                    if (view instanceof InAppMessageHtmlBaseView) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeInAppMessageManager3, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.q
                            public final Object invoke() {
                                return BrazeInAppMessageManager.displayInAppMessage$lambda$48();
                            }
                        }, 7, (Object) null);
                        ((InAppMessageHtmlBaseView) view).setHtmlPageFinishedListener(new IWebViewClientStateListener() { // from class: og.r
                            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                            @Override // com.braze.ui.inappmessage.listeners.IWebViewClientStateListener
                            public final void onPageFinished() throws NoWhenBranchMatchedException {
                                BrazeInAppMessageManager.displayInAppMessage$lambda$51(iInAppMessageViewWrapperCreateInAppMessageViewWrapper, brazeInAppMessageManager3, activity);
                            }
                        });
                    } else if (iInAppMessageViewWrapperCreateInAppMessageViewWrapper != null) {
                        iInAppMessageViewWrapperCreateInAppMessageViewWrapper.open(activity);
                    }
                    if ((view instanceof InAppMessageFullView) && Build.VERSION.SDK_INT >= 34) {
                        new InAppMessageBackEventHandler(activity, (IInAppMessageBackEventListener) view);
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                    iInAppMessage3 = iInAppMessage2;
                    brazeInAppMessageManager2 = brazeInAppMessageManager3;
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeInAppMessageManager2, BrazeLogger.Priority.E, th2, false, new Function0() { // from class: og.s
                        public final Object invoke() {
                            return BrazeInAppMessageManager.displayInAppMessage$lambda$52(iInAppMessage3);
                        }
                    }, 4, (Object) null);
                    brazeInAppMessageManager2.resetAfterInAppMessageClose();
                }
            } catch (Throwable th6) {
                iInAppMessage3 = iInAppMessage4;
                brazeInAppMessageManager2 = brazeInAppMessageManager7;
                th2 = th6;
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) brazeInAppMessageManager2, BrazeLogger.Priority.E, th2, false, new Function0() { // from class: og.s
                    public final Object invoke() {
                        return BrazeInAppMessageManager.displayInAppMessage$lambda$52(iInAppMessage3);
                    }
                }, 4, (Object) null);
                brazeInAppMessageManager2.resetAfterInAppMessageClose();
                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ensureSubscribedToInAppMessageEvents$lambda$0() {
        return "Removing existing in-app message event subscriber before subscribing a new one.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ensureSubscribedToInAppMessageEvents$lambda$1() {
        return "Subscribing in-app message event subscriber";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ensureSubscribedToInAppMessageEvents$lambda$3() {
        return "Removing existing sdk data wipe event subscriber before subscribing a new one.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ensureSubscribedToInAppMessageEvents$lambda$4() {
        return "Subscribing sdk data wipe subscriber";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ensureSubscribedToInAppMessageEvents$lambda$5(BrazeInAppMessageManager brazeInAppMessageManager, SdkDataWipeEvent sdkDataWipeEvent) {
        Intrinsics.checkNotNullParameter(sdkDataWipeEvent, "it");
        if (brazeInAppMessageManager.displayingInAppMessage.get()) {
            brazeInAppMessageManager.hideCurrentlyDisplayingInAppMessage(false);
        }
        brazeInAppMessageManager.inAppMessageStack.clear();
        brazeInAppMessageManager.carryoverInAppMessage = null;
        brazeInAppMessageManager.unregisteredInAppMessage = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ensureSubscribedToInAppMessageEvents$lambda$7() {
        return "Removing existing user change event subscriber before subscribing a new one.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String pauseWebviewIfNecessary$lambda$62() {
        return "Pausing InAppMessage WebView";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String registerInAppMessageManager$lambda$10(Activity activity) {
        return "Registering InAppMessageManager with activity: " + activity.getLocalClassName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String registerInAppMessageManager$lambda$11() {
        return "Activity had null applicationContext in registerInAppMessageManager. Doing Nothing.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String registerInAppMessageManager$lambda$14$lambda$13() {
        return "Requesting display of carryover in-app message.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String registerInAppMessageManager$lambda$16$lambda$15() {
        return "Adding previously unregistered in-app message.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String registerInAppMessageManager$lambda$18() {
        return "Error while calling attempting to register the InAppMessageManager";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String registerInAppMessageManager$lambda$9() {
        return "Null Activity passed to registerInAppMessageManager. Doing nothing";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestDisplayInAppMessage$lambda$24() {
        return "No activity is currently registered to receive in-app messages. Saving in-app message as unregistered in-app message. It will automatically be displayed when the next activity registers to receive in-app messages.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestDisplayInAppMessage$lambda$25() {
        return "No activity is currently registered to receive in-app messages and the in-app message stack is empty. Doing nothing.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestDisplayInAppMessage$lambda$26() {
        return "A in-app message is currently being displayed. Ignoring request to display in-app message.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestDisplayInAppMessage$lambda$27() {
        return "The in-app message stack is empty. No in-app message will be displayed.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestDisplayInAppMessage$lambda$28() {
        return "Using the control in-app message manager listener.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestDisplayInAppMessage$lambda$29() {
        return "The IInAppMessageManagerListener method beforeInAppMessageDisplayed returned DISPLAY_NOW. The in-app message will be displayed.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestDisplayInAppMessage$lambda$30() {
        return "The IInAppMessageManagerListener method beforeInAppMessageDisplayed returned DISPLAY_LATER. The in-app message will be pushed back onto the stack.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestDisplayInAppMessage$lambda$31() {
        return "The IInAppMessageManagerListener method beforeInAppMessageDisplayed returned DISCARD. The in-app message will not be displayed and will not be put back on the stack.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestDisplayInAppMessage$lambda$32() {
        return "The IInAppMessageManagerListener method beforeInAppMessageDisplayed returned REENQUEUE. The in-app message will not be displayed and will be marked as eligible for next time.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestDisplayInAppMessage$lambda$33(IInAppMessage iInAppMessage) {
        return "An in-app message was requested to be re-enqueued, but it was not found. Discarding instead. In-app message = " + iInAppMessage;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String requestDisplayInAppMessage$lambda$34() {
        return "Error running requestDisplayInAppMessage";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String resetAfterInAppMessageClose$lambda$35() {
        return "Resetting after in-app message close.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String resetAfterInAppMessageClose$lambda$36(Integer num) {
        return "Setting requested orientation to original orientation " + num;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String resumeWebviewIfNecessary$lambda$63() {
        return "Resuming InAppMessage WebView";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String unregisterInAppMessageManager$lambda$19(Activity activity) {
        return "Skipping unregistration due to setShouldNextUnregisterBeSkipped being true. Activity: " + (activity != null ? activity.getLocalClassName() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String unregisterInAppMessageManager$lambda$20() {
        return "Null Activity passed to unregisterInAppMessageManager.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String unregisterInAppMessageManager$lambda$21(Activity activity) {
        return "Unregistering InAppMessageManager from activity: " + activity.getLocalClassName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String unregisterInAppMessageManager$lambda$22() {
        return "In-app message view includes HTML. Removing the page finished listener.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String unregisterInAppMessageManager$lambda$23() {
        return "Error while calling attempting to unregister the InAppMessageManager";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String verifyOrientationStatus$lambda$58() {
        return "Cannot verify orientation status with null Activity.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String verifyOrientationStatus$lambda$59() {
        return "Running on tablet. In-app message can be displayed in any orientation.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String verifyOrientationStatus$lambda$60() {
        return "Any orientation specified. In-app message can be displayed in any orientation.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String verifyOrientationStatus$lambda$61() {
        return "Requesting orientation lock.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void addInAppMessage(@Nullable IInAppMessage inAppMessage) throws NoWhenBranchMatchedException {
        if (inAppMessage != null) {
            this.inAppMessageStack.push(inAppMessage);
            requestDisplayInAppMessage();
        }
    }

    @Nullable
    public Object displayInAppMessage(@NotNull IInAppMessage iInAppMessage, boolean z, @NotNull Continuation<? super Unit> continuation) {
        return displayInAppMessage$suspendImpl(this, iInAppMessage, z, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void ensureSubscribedToInAppMessageEvents(@NotNull Context context) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.inAppMessageEventSubscriber != null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.d0
                public final Object invoke() {
                    return BrazeInAppMessageManager.ensureSubscribedToInAppMessageEvents$lambda$0();
                }
            }, 7, (Object) null);
            Braze.INSTANCE.getInstance(context).removeSingleSubscription(this.inAppMessageEventSubscriber, InAppMessageEvent.class);
        }
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.e0
            public final Object invoke() {
                return BrazeInAppMessageManager.ensureSubscribedToInAppMessageEvents$lambda$1();
            }
        }, 7, (Object) null);
        IEventSubscriber<InAppMessageEvent> iEventSubscriberCreateInAppMessageEventSubscriber = createInAppMessageEventSubscriber();
        Braze.Companion companion = Braze.INSTANCE;
        companion.getInstance(context).subscribeToNewInAppMessages(iEventSubscriberCreateInAppMessageEventSubscriber);
        this.inAppMessageEventSubscriber = iEventSubscriberCreateInAppMessageEventSubscriber;
        if (this.sdkDataWipeEventSubscriber != null) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: og.f0
                public final Object invoke() {
                    return BrazeInAppMessageManager.ensureSubscribedToInAppMessageEvents$lambda$3();
                }
            }, 6, (Object) null);
            companion.getInstance(context).removeSingleSubscription(this.sdkDataWipeEventSubscriber, SdkDataWipeEvent.class);
        }
        BrazeLogger.Priority priority = BrazeLogger.Priority.V;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Function0() { // from class: og.g0
            public final Object invoke() {
                return BrazeInAppMessageManager.ensureSubscribedToInAppMessageEvents$lambda$4();
            }
        }, 6, (Object) null);
        IEventSubscriber<SdkDataWipeEvent> iEventSubscriber = new IEventSubscriber() { // from class: og.i0
            @Override // com.braze.events.IEventSubscriber
            public final void trigger(Object obj) {
                BrazeInAppMessageManager.ensureSubscribedToInAppMessageEvents$lambda$5(this.a, (SdkDataWipeEvent) obj);
            }
        };
        companion.getInstance(context).addSingleSynchronousSubscription(iEventSubscriber, SdkDataWipeEvent.class);
        this.sdkDataWipeEventSubscriber = iEventSubscriber;
        if (this.brazeUserChangeEventSubscriber != null) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Function0() { // from class: og.j0
                public final Object invoke() {
                    return BrazeInAppMessageManager.ensureSubscribedToInAppMessageEvents$lambda$7();
                }
            }, 6, (Object) null);
            companion.getInstance(context).removeSingleSubscription(this.brazeUserChangeEventSubscriber, BrazeUserChangeEvent.class);
        }
        IEventSubscriber<BrazeUserChangeEvent> iEventSubscriberCreateBrazeUserChangeEventSubscriber = createBrazeUserChangeEventSubscriber(context);
        companion.getInstance(context).subscribeToChangeUserEvents(iEventSubscriberCreateBrazeUserChangeEventSubscriber);
        this.brazeUserChangeEventSubscriber = iEventSubscriberCreateBrazeUserChangeEventSubscriber;
    }

    public void hideCurrentlyDisplayingInAppMessage(boolean dismissed) {
        setShouldNextUnregisterBeSkipped(false);
        IInAppMessageViewWrapper iInAppMessageViewWrapper = this.inAppMessageViewWrapper;
        if (iInAppMessageViewWrapper != null) {
            if (dismissed) {
                this.inAppMessageViewLifecycleListener.onDismissed(iInAppMessageViewWrapper.getInAppMessageView(), iInAppMessageViewWrapper.getInAppMessage());
            }
            if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                iInAppMessageViewWrapper.close();
            } else {
                i.d(BrazeCoroutineScope.INSTANCE, g1.c(), (r0) null, new C03581(iInAppMessageViewWrapper, null), 2, (Object) null);
            }
        }
    }

    public final boolean isCurrentlyDisplayingInAppMessage() {
        return this.displayingInAppMessage.get();
    }

    public boolean isInAppMessageForTheSameUser(@Nullable IInAppMessage inAppMessage, @Nullable String currentUserId) {
        if (inAppMessage != null && currentUserId != null) {
            InAppMessageEvent inAppMessageEvent = this.inAppMessageEventMap.get(inAppMessage);
            String userId = inAppMessageEvent != null ? inAppMessageEvent.getUserId() : null;
            if (userId != null && !Intrinsics.areEqual(userId, currentUserId)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void pauseWebviewIfNecessary$android_sdk_ui_release() throws NoWhenBranchMatchedException {
        WebView messageWebView;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.w0
            public final Object invoke() {
                return BrazeInAppMessageManager.pauseWebviewIfNecessary$lambda$62();
            }
        }, 7, (Object) null);
        IInAppMessageViewWrapper iInAppMessageViewWrapper = this.inAppMessageViewWrapper;
        if (iInAppMessageViewWrapper != null) {
            View inAppMessageView = iInAppMessageViewWrapper.getInAppMessageView();
            if (!(inAppMessageView instanceof InAppMessageHtmlBaseView) || (messageWebView = ((InAppMessageHtmlBaseView) inAppMessageView).getMessageWebView()) == null) {
                return;
            }
            messageWebView.onPause();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void registerInAppMessageManager(@Nullable final Activity activity) throws NoWhenBranchMatchedException {
        try {
            if (activity == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: og.a1
                    public final Object invoke() {
                        return BrazeInAppMessageManager.registerInAppMessageManager$lambda$9();
                    }
                }, 6, (Object) null);
                return;
            }
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: og.b1
                public final Object invoke() {
                    return BrazeInAppMessageManager.registerInAppMessageManager$lambda$10(activity);
                }
            }, 6, (Object) null);
            this.mActivity = new WeakReference<>(activity);
            if (this.mApplicationContext == null) {
                Context applicationContext = activity.getApplicationContext();
                this.mApplicationContext = applicationContext;
                if (applicationContext == null) {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: og.c1
                        public final Object invoke() {
                            return BrazeInAppMessageManager.registerInAppMessageManager$lambda$11();
                        }
                    }, 6, (Object) null);
                    return;
                }
            }
            if (this.configurationProvider == null) {
                Context context = this.mApplicationContext;
                this.configurationProvider = context != null ? new BrazeConfigurationProvider(context) : null;
            }
            IInAppMessage iInAppMessage = this.carryoverInAppMessage;
            if (iInAppMessage != null) {
                if (iInAppMessage != null) {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.d1
                        public final Object invoke() {
                            return BrazeInAppMessageManager.registerInAppMessageManager$lambda$14$lambda$13();
                        }
                    }, 7, (Object) null);
                    iInAppMessage.setAnimateIn(false);
                    i.d(BrazeCoroutineScope.INSTANCE, g1.c(), (r0) null, new BrazeInAppMessageManager$registerInAppMessageManager$5$2(this, iInAppMessage, null), 2, (Object) null);
                }
                this.carryoverInAppMessage = null;
            } else {
                IInAppMessage iInAppMessage2 = this.unregisteredInAppMessage;
                if (iInAppMessage2 != null) {
                    BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.e1
                        public final Object invoke() {
                            return BrazeInAppMessageManager.registerInAppMessageManager$lambda$16$lambda$15();
                        }
                    }, 7, (Object) null);
                    addInAppMessage(iInAppMessage2);
                    this.unregisteredInAppMessage = null;
                }
            }
            Context context2 = this.mApplicationContext;
            if (context2 != null) {
                ensureSubscribedToInAppMessageEvents(context2);
            }
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: og.b
                public final Object invoke() {
                    return BrazeInAppMessageManager.registerInAppMessageManager$lambda$18();
                }
            }, 4, (Object) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public boolean requestDisplayInAppMessage() throws NoWhenBranchMatchedException {
        InAppMessageOperation inAppMessageOperationBeforeInAppMessageDisplayed;
        try {
            WeakReference<Activity> weakReference = this.mActivity;
            Activity activity = weakReference != null ? weakReference.get() : null;
            if (activity == null) {
                if (this.inAppMessageStack.empty()) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.e
                        public final Object invoke() {
                            return BrazeInAppMessageManager.requestDisplayInAppMessage$lambda$25();
                        }
                    }, 7, (Object) null);
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: og.c
                        public final Object invoke() {
                            return BrazeInAppMessageManager.requestDisplayInAppMessage$lambda$24();
                        }
                    }, 6, (Object) null);
                    this.unregisteredInAppMessage = this.inAppMessageStack.pop();
                }
                return false;
            }
            if (this.displayingInAppMessage.get()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.f
                    public final Object invoke() {
                        return BrazeInAppMessageManager.requestDisplayInAppMessage$lambda$26();
                    }
                }, 7, (Object) null);
                return false;
            }
            if (this.inAppMessageStack.isEmpty()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.g
                    public final Object invoke() {
                        return BrazeInAppMessageManager.requestDisplayInAppMessage$lambda$27();
                    }
                }, 7, (Object) null);
                return false;
            }
            final IInAppMessage iInAppMessagePop = this.inAppMessageStack.pop();
            if (iInAppMessagePop.isControl()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.h
                    public final Object invoke() {
                        return BrazeInAppMessageManager.requestDisplayInAppMessage$lambda$28();
                    }
                }, 7, (Object) null);
                IInAppMessageManagerListener controlInAppMessageManagerListener = getControlInAppMessageManagerListener();
                Intrinsics.checkNotNull(iInAppMessagePop);
                inAppMessageOperationBeforeInAppMessageDisplayed = controlInAppMessageManagerListener.beforeInAppMessageDisplayed(iInAppMessagePop);
            } else {
                IInAppMessageManagerListener inAppMessageManagerListener = getInAppMessageManagerListener();
                Intrinsics.checkNotNull(iInAppMessagePop);
                inAppMessageOperationBeforeInAppMessageDisplayed = inAppMessageManagerListener.beforeInAppMessageDisplayed(iInAppMessagePop);
            }
            int i = WhenMappings.$EnumSwitchMapping$0[inAppMessageOperationBeforeInAppMessageDisplayed.ordinal()];
            if (i == 1) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.i
                    public final Object invoke() {
                        return BrazeInAppMessageManager.requestDisplayInAppMessage$lambda$29();
                    }
                }, 7, (Object) null);
                BackgroundInAppMessagePreparer.prepareInAppMessageForDisplay(iInAppMessagePop);
                return true;
            }
            if (i == 2) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.j
                    public final Object invoke() {
                        return BrazeInAppMessageManager.requestDisplayInAppMessage$lambda$30();
                    }
                }, 7, (Object) null);
                this.inAppMessageStack.push(iInAppMessagePop);
                return false;
            }
            if (i == 3) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.k
                    public final Object invoke() {
                        return BrazeInAppMessageManager.requestDisplayInAppMessage$lambda$31();
                    }
                }, 7, (Object) null);
                return false;
            }
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            InAppMessageEvent inAppMessageEvent = this.inAppMessageEventMap.get(iInAppMessagePop);
            if (inAppMessageEvent != null) {
                BrazeInternal brazeInternal = BrazeInternal.INSTANCE;
                Context applicationContext = activity.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                brazeInternal.reenqueueInAppMessage(applicationContext, inAppMessageEvent);
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.m
                    public final Object invoke() {
                        return BrazeInAppMessageManager.requestDisplayInAppMessage$lambda$32();
                    }
                }, 7, (Object) null);
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.n
                    public final Object invoke() {
                        return BrazeInAppMessageManager.requestDisplayInAppMessage$lambda$33(iInAppMessagePop);
                    }
                }, 7, (Object) null);
            }
            return false;
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: og.d
                public final Object invoke() {
                    return BrazeInAppMessageManager.requestDisplayInAppMessage$lambda$34();
                }
            }, 4, (Object) null);
            return false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void resetAfterInAppMessageClose() throws NoWhenBranchMatchedException {
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: og.m0
            public final Object invoke() {
                return BrazeInAppMessageManager.resetAfterInAppMessageClose$lambda$35();
            }
        }, 6, (Object) null);
        this.inAppMessageViewWrapper = null;
        WeakReference<Activity> weakReference = this.mActivity;
        Activity activity = weakReference != null ? weakReference.get() : null;
        final Integer num = this.originalOrientation;
        this.displayingInAppMessage.set(false);
        if (activity == null || num == null) {
            return;
        }
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.n0
            public final Object invoke() {
                return BrazeInAppMessageManager.resetAfterInAppMessageClose$lambda$36(num);
            }
        }, 7, (Object) null);
        ViewUtils.setActivityRequestedOrientation(activity, num.intValue());
        this.originalOrientation = null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void resumeWebviewIfNecessary$android_sdk_ui_release() throws NoWhenBranchMatchedException {
        WebView messageWebView;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.l0
            public final Object invoke() {
                return BrazeInAppMessageManager.resumeWebviewIfNecessary$lambda$63();
            }
        }, 7, (Object) null);
        IInAppMessageViewWrapper iInAppMessageViewWrapper = this.inAppMessageViewWrapper;
        if (iInAppMessageViewWrapper != null) {
            View inAppMessageView = iInAppMessageViewWrapper.getInAppMessageView();
            if (!(inAppMessageView instanceof InAppMessageHtmlBaseView) || (messageWebView = ((InAppMessageHtmlBaseView) inAppMessageView).getMessageWebView()) == null) {
                return;
            }
            messageWebView.onResume();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void unregisterInAppMessageManager(@Nullable final Activity activity) throws NoWhenBranchMatchedException {
        IInAppMessage inAppMessage;
        try {
            if (getShouldNextUnregisterBeSkipped()) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.a
                    public final Object invoke() {
                        return BrazeInAppMessageManager.unregisterInAppMessageManager$lambda$19(activity);
                    }
                }, 7, (Object) null);
                setShouldNextUnregisterBeSkipped(false);
                return;
            }
            if (activity == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: og.l
                    public final Object invoke() {
                        return BrazeInAppMessageManager.unregisterInAppMessageManager$lambda$20();
                    }
                }, 6, (Object) null);
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: og.w
                    public final Object invoke() {
                        return BrazeInAppMessageManager.unregisterInAppMessageManager$lambda$21(activity);
                    }
                }, 6, (Object) null);
            }
            IInAppMessageViewWrapper iInAppMessageViewWrapper = this.inAppMessageViewWrapper;
            if (iInAppMessageViewWrapper != null) {
                View inAppMessageView = iInAppMessageViewWrapper.getInAppMessageView();
                if (inAppMessageView instanceof InAppMessageHtmlBaseView) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.h0
                        public final Object invoke() {
                            return BrazeInAppMessageManager.unregisterInAppMessageManager$lambda$22();
                        }
                    }, 7, (Object) null);
                    ((InAppMessageHtmlBaseView) inAppMessageView).setHtmlPageFinishedListener(null);
                }
                ViewUtils.removeViewFromParent(inAppMessageView);
                if (iInAppMessageViewWrapper.getIsAnimatingClose()) {
                    this.inAppMessageViewLifecycleListener.afterClosed(iInAppMessageViewWrapper.getInAppMessage());
                    inAppMessage = null;
                } else {
                    inAppMessage = iInAppMessageViewWrapper.getInAppMessage();
                }
                this.carryoverInAppMessage = inAppMessage;
                this.inAppMessageViewWrapper = null;
            } else {
                this.carryoverInAppMessage = null;
            }
            this.mActivity = null;
            this.displayingInAppMessage.set(false);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: og.s0
                public final Object invoke() {
                    return BrazeInAppMessageManager.unregisterInAppMessageManager$lambda$23();
                }
            }, 4, (Object) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @SuppressLint({"InlinedApi"})
    public boolean verifyOrientationStatus(@NotNull IInAppMessage inAppMessage) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(inAppMessage, "inAppMessage");
        WeakReference<Activity> weakReference = this.mActivity;
        Activity activity = weakReference != null ? weakReference.get() : null;
        Orientation orientation = inAppMessage.getOrientation();
        if (activity == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: og.q0
                public final Object invoke() {
                    return BrazeInAppMessageManager.verifyOrientationStatus$lambda$58();
                }
            }, 6, (Object) null);
        } else if (ViewUtils.isRunningOnTablet(activity)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.r0
                public final Object invoke() {
                    return BrazeInAppMessageManager.verifyOrientationStatus$lambda$59();
                }
            }, 7, (Object) null);
        } else {
            if (orientation != Orientation.ANY) {
                if (!ViewUtils.isCurrentOrientationValid(activity.getResources().getConfiguration().orientation, orientation)) {
                    return false;
                }
                if (this.originalOrientation == null) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.u0
                        public final Object invoke() {
                            return BrazeInAppMessageManager.verifyOrientationStatus$lambda$61();
                        }
                    }, 7, (Object) null);
                    this.originalOrientation = Integer.valueOf(activity.getRequestedOrientation());
                    ViewUtils.setActivityRequestedOrientation(activity, 14);
                }
                return true;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: og.t0
                public final Object invoke() {
                    return BrazeInAppMessageManager.verifyOrientationStatus$lambda$60();
                }
            }, 7, (Object) null);
        }
        return true;
    }
}
