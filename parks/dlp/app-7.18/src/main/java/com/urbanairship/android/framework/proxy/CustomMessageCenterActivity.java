package com.urbanairship.android.framework.proxy;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.EdgeToEdge;
import androidx.activity.SystemBarStyle;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwnerKt;
import com.appdynamics.eumagent.runtime.InstrumentationCallbacks;
import com.urbanairship.Autopilot;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.android.framework.proxy.proxies.AirshipProxy;
import com.urbanairship.android.framework.proxy.proxies.MessageCenterProxy;
import com.urbanairship.messagecenter.MessageCenter;
import com.urbanairship.messagecenter.ui.MessageCenterFragment;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0014J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/urbanairship/android/framework/proxy/CustomMessageCenterActivity;", "Landroidx/fragment/app/FragmentActivity;", "()V", "messageCenterFragment", "Lcom/urbanairship/messagecenter/ui/MessageCenterFragment;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", "intent", "Landroid/content/Intent;", "Companion", "airship-framework-proxy_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCustomMessageCenterActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomMessageCenterActivity.kt\ncom/urbanairship/android/framework/proxy/CustomMessageCenterActivity\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,94:1\n50#2,12:95\n1#3:107\n*S KotlinDebug\n*F\n+ 1 CustomMessageCenterActivity.kt\ncom/urbanairship/android/framework/proxy/CustomMessageCenterActivity\n*L\n54#1:95,12\n*E\n"})
public final class CustomMessageCenterActivity extends FragmentActivity {
    private MessageCenterFragment messageCenterFragment;

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        InstrumentationCallbacks.dispatchTouchEventCalled(this, motionEvent);
        return super/*android.app.Activity*/.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onConfigurationChanged(Configuration configuration) {
        InstrumentationCallbacks.onConfigurationChangedCalled(this, configuration);
        super/*androidx.activity.ComponentActivity*/.onConfigurationChanged(configuration);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDestroy() {
        InstrumentationCallbacks.onDestroyCalled(this);
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onPause() {
        InstrumentationCallbacks.onPauseCalled((Activity) this);
        super.onPause();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onRestart() {
        InstrumentationCallbacks.onRestartCalled(this);
        super/*android.app.Activity*/.onRestart();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResume() {
        InstrumentationCallbacks.onResumeCalled((Activity) this);
        super.onResume();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onStart() {
        InstrumentationCallbacks.onStartCalled((Activity) this);
        super.onStart();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onStop() {
        InstrumentationCallbacks.onStopCalled((Activity) this);
        super.onStop();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0044  */
    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        MessageCenterFragment messageCenterFragmentNewInstance;
        InstrumentationCallbacks.onCreateCalled(this, savedInstanceState);
        EdgeToEdge.enable$default(this, (SystemBarStyle) null, (SystemBarStyle) null, 3, (Object) null);
        getWindow().setNavigationBarContrastEnforced(false);
        super.onCreate(savedInstanceState);
        Autopilot.automaticTakeOff(getApplication());
        if (!UAirship.isTakingOff() && !UAirship.isFlying()) {
            UALog.e("MessageCenterActivity - unable to create activity, takeOff not called.", new Object[0]);
            finish();
            return;
        }
        if (savedInstanceState != null) {
            Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("MESSAGE_CENTER_FRAGMENT");
            if (fragmentFindFragmentByTag instanceof MessageCenterFragment) {
                messageCenterFragmentNewInstance = (MessageCenterFragment) fragmentFindFragmentByTag;
            } else {
                messageCenterFragmentNewInstance = null;
            }
        } else {
            messageCenterFragmentNewInstance = null;
        }
        if (messageCenterFragmentNewInstance == null) {
            messageCenterFragmentNewInstance = MessageCenterFragment.Companion.newInstance(MessageCenter.Companion.parseMessageId(getIntent()));
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(android.R.id.content, messageCenterFragmentNewInstance, "MESSAGE_CENTER_FRAGMENT");
            fragmentTransactionBeginTransaction.commitNow();
        }
        this.messageCenterFragment = messageCenterFragmentNewInstance;
        if (messageCenterFragmentNewInstance == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageCenterFragment");
            messageCenterFragmentNewInstance = null;
        }
        messageCenterFragmentNewInstance.setListPredicate(MessageCenter.Companion.shared().getPredicate());
        final ViewGroup viewGroup = (ViewGroup) findViewById(android.R.id.content);
        ViewCompat.setOnApplyWindowInsetsListener(viewGroup, new OnApplyWindowInsetsListener() { // from class: com.urbanairship.android.framework.proxy.CustomMessageCenterActivity$$ExternalSyntheticLambda0
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return CustomMessageCenterActivity.onCreate$lambda$1(viewGroup, view, windowInsetsCompat);
            }
        });
        ViewCompat.requestApplyInsets(viewGroup);
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(AirshipProxy.INSTANCE.shared(this).getMessageCenter(), this, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat onCreate$lambda$1(ViewGroup viewGroup, View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        int i = insets.left;
        viewGroup.setPadding(i, insets.right, i, insets.bottom);
        return windowInsetsCompat;
    }

    /* JADX INFO: renamed from: com.urbanairship.android.framework.proxy.CustomMessageCenterActivity$onCreate$3, reason: invalid class name */
    static final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ MessageCenterProxy $messageCenter;
        int label;
        final /* synthetic */ CustomMessageCenterActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(MessageCenterProxy messageCenterProxy, CustomMessageCenterActivity customMessageCenterActivity, Continuation continuation) {
            super(2, continuation);
            this.$messageCenter = messageCenterProxy;
            this.this$0 = customMessageCenterActivity;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass3(this.$messageCenter, this.this$0, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Boolean> displayState$airship_framework_proxy_release = this.$messageCenter.getDisplayState$airship_framework_proxy_release();
                final CustomMessageCenterActivity customMessageCenterActivity = this.this$0;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.urbanairship.android.framework.proxy.CustomMessageCenterActivity.onCreate.3.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), continuation);
                    }

                    public final Object emit(boolean z, Continuation continuation) {
                        if (!z) {
                            customMessageCenterActivity.finish();
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (displayState$airship_framework_proxy_release.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    protected void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super/*androidx.activity.ComponentActivity*/.onNewIntent(intent);
        String messageId = MessageCenter.Companion.parseMessageId(intent);
        if (messageId != null) {
            MessageCenterFragment messageCenterFragment = this.messageCenterFragment;
            if (messageCenterFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageCenterFragment");
                messageCenterFragment = null;
            }
            MessageCenterFragment.showMessage$default(messageCenterFragment, messageId, (String) null, 2, (Object) null);
        }
    }
}
