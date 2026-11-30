package com.disney.hkdlprofile.weblogin;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.widget.LinearLayout;
import androidx.lifecycle.f0;
import androidx.lifecycle.t1;
import androidx.lifecycle.u;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import androidx.lifecycle.z0;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.hkdlcore.views.components.NavbarType;
import com.disney.hkdlprofile.LightBoxNavigationEntry;
import com.disney.hkdlprofile.R;
import com.disney.hkdlprofile.apiHelper.HybridLoginResultListener;
import com.disney.hkdlprofile.common.HKDLBaseActivity;
import com.disney.hkdlprofile.databinding.ActivityWebLoginBinding;
import com.disney.hkdlprofile.databinding.ProfileEmptyViewBinding;
import com.disney.hkdlprofile.extension.ViewXKt;
import com.disney.hkdlprofile.lightbox.LightBoxCallbacks;
import com.disney.hkdlprofile.lightbox.LightBoxSessionManager;
import com.disney.hkdlprofile.utils.HKDLProfileUtils;
import com.disney.hkdlprofile.webview.HKDLProfileWebServices;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import ln0.i;
import ln0.j;
import ln0.k;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 ,2\u00020\u00012\u00020\u0002:\u0001,B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\n\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0012\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0014J\u0010\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020!H\u0014J\b\u0010\"\u001a\u00020\u001cH\u0002J\b\u0010#\u001a\u00020\u001cH\u0002J\b\u0010$\u001a\u00020\u001cH\u0016J\u0006\u0010%\u001a\u00020\u001cJ\u0006\u0010&\u001a\u00020\u001cJ\b\u0010'\u001a\u00020\u001cH\u0002J\u0017\u0010(\u001a\u00020\u001c2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0002\u0010+R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/disney/hkdlprofile/weblogin/WebLoginActivity;", "Lcom/disney/hkdlprofile/common/HKDLBaseActivity;", "Lcom/disney/hkdlprofile/apiHelper/HybridLoginResultListener;", "<init>", "()V", "lightBoxSessionManager", "Lcom/disney/hkdlprofile/lightbox/LightBoxSessionManager;", "getLightBoxSessionManager", "()Lcom/disney/hkdlprofile/lightbox/LightBoxSessionManager;", "setLightBoxSessionManager", "(Lcom/disney/hkdlprofile/lightbox/LightBoxSessionManager;)V", "signature", "", "getSignature", "()Ljava/lang/String;", "binding", "Lcom/disney/hkdlprofile/databinding/ActivityWebLoginBinding;", "webLoginViewModel", "Lcom/disney/hkdlprofile/weblogin/WebLoginViewModel;", "getWebLoginViewModel", "()Lcom/disney/hkdlprofile/weblogin/WebLoginViewModel;", "webLoginViewModel$delegate", "Lkotlin/Lazy;", "coordinator", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "getToolbar", "Lcom/disney/hkdlcore/views/components/HKDLToolbar;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", "intent", "Landroid/content/Intent;", "configureWebView", "loadWebView", "onBackPressed", "onLoginSucceeded", "onLoginFailed", "triggerLoginDataEvent", "onHybridLoginResult", "isSuccess", "", "(Ljava/lang/Boolean;)V", "Companion", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWebLoginActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebLoginActivity.kt\ncom/disney/hkdlprofile/weblogin/WebLoginActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n*L\n1#1,226:1\n70#2,11:227\n*S KotlinDebug\n*F\n+ 1 WebLoginActivity.kt\ncom/disney/hkdlprofile/weblogin/WebLoginActivity\n*L\n68#1:227,11\n*E\n"})
public final class WebLoginActivity extends HKDLBaseActivity implements HybridLoginResultListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String KEY_JWT = "jwt";
    public static final String KEY_LOGIN_CHANNEL = "KEY_LOGIN_CHANNEL";
    public static final String KEY_SIGNATURE = "signature";
    private static boolean isDemoFlow;
    private static LightBoxNavigationEntry lightBoxNavigationEntry;
    private ActivityWebLoginBinding binding;
    private HybridCoordinator coordinator;

    @Inject
    public LightBoxSessionManager lightBoxSessionManager;
    private final String signature;

    /* JADX INFO: renamed from: webLoginViewModel$delegate, reason: from kotlin metadata */
    private final Lazy webLoginViewModel;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/hkdlprofile/weblogin/WebLoginActivity$Companion;", "", "<init>", "()V", "KEY_LOGIN_CHANNEL", "", "KEY_JWT", "KEY_SIGNATURE", "isDemoFlow", "", "()Z", "setDemoFlow", "(Z)V", "lightBoxNavigationEntry", "Lcom/disney/hkdlprofile/LightBoxNavigationEntry;", "createNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "navigationEntry", WebLoginActivity.KEY_JWT, "signature", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ IntentNavigationEntry createNavigationEntry$default(Companion companion, Context context, LightBoxNavigationEntry lightBoxNavigationEntry, String str, String str2, int i, Object obj) {
            if ((i & 4) != 0) {
                str = null;
            }
            if ((i & 8) != 0) {
                str2 = null;
            }
            return companion.createNavigationEntry(context, lightBoxNavigationEntry, str, str2);
        }

        @JvmStatic
        public final IntentNavigationEntry createNavigationEntry(Context context, LightBoxNavigationEntry navigationEntry, String jwt, String signature) {
            WebLoginActivity.lightBoxNavigationEntry = navigationEntry;
            Intent intent = new Intent(context, (Class<?>) WebLoginActivity.class);
            intent.putExtra(WebLoginActivity.KEY_JWT, jwt);
            intent.putExtra("signature", signature);
            IntentNavigationEntry intentNavigationEntryBuild = new IntentNavigationEntry.b(intent).build();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryBuild, "build(...)");
            return intentNavigationEntryBuild;
        }

        public final boolean isDemoFlow() {
            return WebLoginActivity.isDemoFlow;
        }

        public final void setDemoFlow(boolean z) {
            WebLoginActivity.isDemoFlow = z;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlprofile.weblogin.WebLoginActivity$onCreate$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlprofile.weblogin.WebLoginActivity$onCreate$1", f = "WebLoginActivity.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.hkdlprofile.weblogin.WebLoginActivity$onCreate$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.hkdlprofile.weblogin.WebLoginActivity$onCreate$1$1", f = "WebLoginActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00171 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ WebLoginActivity this$0;

            /* JADX INFO: renamed from: com.disney.hkdlprofile.weblogin.WebLoginActivity$onCreate$1$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.hkdlprofile.weblogin.WebLoginActivity$onCreate$1$1$1", f = "WebLoginActivity.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C00181 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ WebLoginActivity this$0;

                /* JADX INFO: renamed from: com.disney.hkdlprofile.weblogin.WebLoginActivity$onCreate$1$1$1$1, reason: invalid class name and collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.disney.hkdlprofile.weblogin.WebLoginActivity$onCreate$1$1$1$1", f = "WebLoginActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                static final class C00191 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
                    /* synthetic */ Object L$0;
                    int label;
                    final /* synthetic */ WebLoginActivity this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C00191(WebLoginActivity webLoginActivity, Continuation<? super C00191> continuation) {
                        super(2, continuation);
                        this.this$0 = webLoginActivity;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C00191 c00191 = new C00191(this.this$0, continuation);
                        c00191.L$0 = obj;
                        return c00191;
                    }

                    public final Object invokeSuspend(Object obj) {
                        String str = (String) this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        ActivityWebLoginBinding activityWebLoginBinding = this.this$0.binding;
                        if (activityWebLoginBinding == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityWebLoginBinding = null;
                        }
                        activityWebLoginBinding.toolbar.setNavbarType(new NavbarType.Close(str, (Function0) null, 2, (DefaultConstructorMarker) null));
                        return Unit.INSTANCE;
                    }

                    public final Object invoke(String str, Continuation<? super Unit> continuation) {
                        return create(str, continuation).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C00181(WebLoginActivity webLoginActivity, Continuation<? super C00181> continuation) {
                    super(2, continuation);
                    this.this$0 = webLoginActivity;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C00181(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<String> toolBarTitle = this.this$0.getWebLoginViewModel().getToolBarTitle();
                        C00191 c00191 = new C00191(this.this$0, null);
                        this.label = 1;
                        if (k.l(toolBarTitle, c00191, this) == coroutine_suspended) {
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

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: com.disney.hkdlprofile.weblogin.WebLoginActivity$onCreate$1$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.hkdlprofile.weblogin.WebLoginActivity$onCreate$1$1$2", f = "WebLoginActivity.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ WebLoginActivity this$0;

                /* JADX INFO: renamed from: com.disney.hkdlprofile.weblogin.WebLoginActivity$onCreate$1$1$2$1, reason: invalid class name and collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.disney.hkdlprofile.weblogin.WebLoginActivity$onCreate$1$1$2$1", f = "WebLoginActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                static final class C00201 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
                    /* synthetic */ int I$0;
                    int label;
                    final /* synthetic */ WebLoginActivity this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C00201(WebLoginActivity webLoginActivity, Continuation<? super C00201> continuation) {
                        super(2, continuation);
                        this.this$0 = webLoginActivity;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C00201 c00201 = new C00201(this.this$0, continuation);
                        c00201.I$0 = ((Number) obj).intValue();
                        return c00201;
                    }

                    public final Object invoke(int i, Continuation<? super Unit> continuation) {
                        return create(Integer.valueOf(i), continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    public final Object invokeSuspend(Object obj) {
                        int i = this.I$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        ActivityWebLoginBinding activityWebLoginBinding = this.this$0.binding;
                        if (activityWebLoginBinding == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityWebLoginBinding = null;
                        }
                        activityWebLoginBinding.webContainer.setVisibility(i);
                        return Unit.INSTANCE;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return invoke(((Number) obj).intValue(), (Continuation<? super Unit>) obj2);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass2(WebLoginActivity webLoginActivity, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.this$0 = webLoginActivity;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass2(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<Integer> showWebView = this.this$0.getWebLoginViewModel().getShowWebView();
                        C00201 c00201 = new C00201(this.this$0, null);
                        this.label = 1;
                        if (k.l(showWebView, c00201, this) == coroutine_suspended) {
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

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: com.disney.hkdlprofile.weblogin.WebLoginActivity$onCreate$1$1$3, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.hkdlprofile.weblogin.WebLoginActivity$onCreate$1$1$3", f = "WebLoginActivity.kt", i = {}, l = {117}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass3 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ WebLoginActivity this$0;

                /* JADX INFO: renamed from: com.disney.hkdlprofile.weblogin.WebLoginActivity$onCreate$1$1$3$1, reason: invalid class name and collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.disney.hkdlprofile.weblogin.WebLoginActivity$onCreate$1$1$3$1", f = "WebLoginActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                static final class C00211 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
                    /* synthetic */ int I$0;
                    int label;
                    final /* synthetic */ WebLoginActivity this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C00211(WebLoginActivity webLoginActivity, Continuation<? super C00211> continuation) {
                        super(2, continuation);
                        this.this$0 = webLoginActivity;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C00211 c00211 = new C00211(this.this$0, continuation);
                        c00211.I$0 = ((Number) obj).intValue();
                        return c00211;
                    }

                    public final Object invoke(int i, Continuation<? super Unit> continuation) {
                        return create(Integer.valueOf(i), continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    public final Object invokeSuspend(Object obj) {
                        int i = this.I$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        ActivityWebLoginBinding activityWebLoginBinding = this.this$0.binding;
                        if (activityWebLoginBinding == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityWebLoginBinding = null;
                        }
                        activityWebLoginBinding.loader.setVisibility(i);
                        return Unit.INSTANCE;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return invoke(((Number) obj).intValue(), (Continuation<? super Unit>) obj2);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass3(WebLoginActivity webLoginActivity, Continuation<? super AnonymousClass3> continuation) {
                    super(2, continuation);
                    this.this$0 = webLoginActivity;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass3(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<Integer> showLoading = this.this$0.getWebLoginViewModel().getShowLoading();
                        C00211 c00211 = new C00211(this.this$0, null);
                        this.label = 1;
                        if (k.l(showLoading, c00211, this) == coroutine_suspended) {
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

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: com.disney.hkdlprofile.weblogin.WebLoginActivity$onCreate$1$1$4, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.hkdlprofile.weblogin.WebLoginActivity$onCreate$1$1$4", f = "WebLoginActivity.kt", i = {}, l = {123}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass4 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ WebLoginActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass4(WebLoginActivity webLoginActivity, Continuation<? super AnonymousClass4> continuation) {
                    super(2, continuation);
                    this.this$0 = webLoginActivity;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass4(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        i<Integer> finishWithResultEvent = this.this$0.getWebLoginViewModel().getFinishWithResultEvent();
                        final WebLoginActivity webLoginActivity = this.this$0;
                        j jVar = new j() { // from class: com.disney.hkdlprofile.weblogin.WebLoginActivity.onCreate.1.1.4.1
                            public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                                return emit(((Number) obj2).intValue(), (Continuation<? super Unit>) continuation);
                            }

                            /* JADX WARN: Type inference fix 'apply assigned field type' failed
                            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                             */
                            public final Object emit(int i2, Continuation<? super Unit> continuation) {
                                webLoginActivity.setResult(i2);
                                webLoginActivity.finish();
                                return Unit.INSTANCE;
                            }
                        };
                        this.label = 1;
                        if (finishWithResultEvent.collect(jVar, this) == coroutine_suspended) {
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

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: com.disney.hkdlprofile.weblogin.WebLoginActivity$onCreate$1$1$5, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.hkdlprofile.weblogin.WebLoginActivity$onCreate$1$1$5", f = "WebLoginActivity.kt", i = {}, l = {130}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass5 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ WebLoginActivity this$0;

                /* JADX INFO: renamed from: com.disney.hkdlprofile.weblogin.WebLoginActivity$onCreate$1$1$5$1, reason: invalid class name and collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", UXProxyConstants.SemanticAction.STATUS_KEY, "Lcom/disney/hkdlprofile/weblogin/EmptyStatus;"}, k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.disney.hkdlprofile.weblogin.WebLoginActivity$onCreate$1$1$5$1", f = "WebLoginActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                @SourceDebugExtension({"SMAP\nWebLoginActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebLoginActivity.kt\ncom/disney/hkdlprofile/weblogin/WebLoginActivity$onCreate$1$1$5$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,226:1\n257#2,2:227\n*S KotlinDebug\n*F\n+ 1 WebLoginActivity.kt\ncom/disney/hkdlprofile/weblogin/WebLoginActivity$onCreate$1$1$5$1\n*L\n131#1:227,2\n*E\n"})
                static final class C00231 extends SuspendLambda implements Function2<EmptyStatus, Continuation<? super Unit>, Object> {
                    /* synthetic */ Object L$0;
                    int label;
                    final /* synthetic */ WebLoginActivity this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C00231(WebLoginActivity webLoginActivity, Continuation<? super C00231> continuation) {
                        super(2, continuation);
                        this.this$0 = webLoginActivity;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final void invokeSuspend$lambda$0$0(WebLoginActivity webLoginActivity, View view) {
                        webLoginActivity.getWebLoginViewModel().refresh();
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C00231 c00231 = new C00231(this.this$0, continuation);
                        c00231.L$0 = obj;
                        return c00231;
                    }

                    public final Object invoke(EmptyStatus emptyStatus, Continuation<? super Unit> continuation) {
                        return create(emptyStatus, continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    public final Object invokeSuspend(Object obj) {
                        EmptyStatus emptyStatus = (EmptyStatus) this.L$0;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        ActivityWebLoginBinding activityWebLoginBinding = this.this$0.binding;
                        ActivityWebLoginBinding activityWebLoginBinding2 = null;
                        if (activityWebLoginBinding == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityWebLoginBinding = null;
                        }
                        LinearLayout linearLayout = activityWebLoginBinding.emptyView.viewContainer;
                        Intrinsics.checkNotNullExpressionValue(linearLayout, "viewContainer");
                        linearLayout.setVisibility(emptyStatus != null ? 0 : 8);
                        if (emptyStatus == null) {
                            return Unit.INSTANCE;
                        }
                        ActivityWebLoginBinding activityWebLoginBinding3 = this.this$0.binding;
                        if (activityWebLoginBinding3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityWebLoginBinding2 = activityWebLoginBinding3;
                        }
                        ProfileEmptyViewBinding profileEmptyViewBinding = activityWebLoginBinding2.emptyView;
                        final WebLoginActivity webLoginActivity = this.this$0;
                        Intrinsics.checkNotNull(profileEmptyViewBinding);
                        ViewXKt.set(profileEmptyViewBinding, emptyStatus);
                        profileEmptyViewBinding.btnAction.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdlprofile.weblogin.c
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                WebLoginActivity.AnonymousClass1.C00171.AnonymousClass5.C00231.invokeSuspend$lambda$0$0(webLoginActivity, view);
                            }
                        });
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass5(WebLoginActivity webLoginActivity, Continuation<? super AnonymousClass5> continuation) {
                    super(2, continuation);
                    this.this$0 = webLoginActivity;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass5(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow<EmptyStatus> emptyViewStatus = this.this$0.getWebLoginViewModel().getEmptyViewStatus();
                        C00231 c00231 = new C00231(this.this$0, null);
                        this.label = 1;
                        if (k.l(emptyViewStatus, c00231, this) == coroutine_suspended) {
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

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: com.disney.hkdlprofile.weblogin.WebLoginActivity$onCreate$1$1$6, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.hkdlprofile.weblogin.WebLoginActivity$onCreate$1$1$6", f = "WebLoginActivity.kt", i = {}, l = {143}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class AnonymousClass6 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ WebLoginActivity this$0;

                /* JADX INFO: renamed from: com.disney.hkdlprofile.weblogin.WebLoginActivity$onCreate$1$1$6$1, reason: invalid class name and collision with other inner class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                static final class C00241<T> implements j {
                    final /* synthetic */ WebLoginActivity this$0;

                    C00241(WebLoginActivity webLoginActivity) {
                        this.this$0 = webLoginActivity;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final void emit$lambda$0(Boolean bool) {
                    }

                    public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                        return emit((Unit) obj, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                        CookieManager.getInstance().removeAllCookies(new ValueCallback() { // from class: com.disney.hkdlprofile.weblogin.d
                            @Override // android.webkit.ValueCallback
                            public final void onReceiveValue(Object obj) {
                                WebLoginActivity.AnonymousClass1.C00171.AnonymousClass6.C00241.emit$lambda$0((Boolean) obj);
                            }
                        });
                        this.this$0.loadWebView();
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass6(WebLoginActivity webLoginActivity, Continuation<? super AnonymousClass6> continuation) {
                    super(2, continuation);
                    this.this$0 = webLoginActivity;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass6(this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        i<Unit> forceRefreshEvent = this.this$0.getWebLoginViewModel().getForceRefreshEvent();
                        C00241 c00241 = new C00241(this.this$0);
                        this.label = 1;
                        if (forceRefreshEvent.collect(c00241, this) == coroutine_suspended) {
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

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00171(WebLoginActivity webLoginActivity, Continuation<? super C00171> continuation) {
                super(2, continuation);
                this.this$0 = webLoginActivity;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00171 c00171 = new C00171(this.this$0, continuation);
                c00171.L$0 = obj;
                return c00171;
            }

            public final Object invokeSuspend(Object obj) {
                p0 p0Var = (p0) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new C00181(this.this$0, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass2(this.this$0, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass3(this.this$0, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass4(this.this$0, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass5(this.this$0, null), 3, (Object) null);
                kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass6(this.this$0, null), 3, (Object) null);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebLoginActivity.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WebLoginActivity webLoginActivity = WebLoginActivity.this;
                u.b bVar = u.b.RESUMED;
                C00171 c00171 = new C00171(webLoginActivity, null);
                this.label = 1;
                if (z0.b(webLoginActivity, bVar, c00171, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public WebLoginActivity() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.signature = string;
        final Function0 function0 = null;
        this.webLoginViewModel = new t1(Reflection.getOrCreateKotlinClass(WebLoginViewModel.class), new Function0<w1>() { // from class: com.disney.hkdlprofile.weblogin.WebLoginActivity$special$$inlined$viewModels$default$2
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m62invoke() {
                return this.getViewModelStore();
            }
        }, new Function0() { // from class: com.disney.hkdlprofile.weblogin.b
            public final Object invoke() {
                return WebLoginActivity.webLoginViewModel_delegate$lambda$0();
            }
        }, new Function0<t5.a>() { // from class: com.disney.hkdlprofile.weblogin.WebLoginActivity$special$$inlined$viewModels$default$3
            public final t5.a invoke() {
                t5.a aVar;
                Function0 function1 = function0;
                return (function1 == null || (aVar = (t5.a) function1.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : aVar;
            }
        });
    }

    private final void configureWebView() {
        HybridCoordinator hybridCoordinatorMakeCoordinator = getWebLoginViewModel().makeCoordinator();
        Plugin plugin = hybridCoordinatorMakeCoordinator.getPlugin(WebLoginPlugin.ID);
        Intrinsics.checkNotNull(plugin, "null cannot be cast to non-null type com.disney.hkdlprofile.weblogin.WebLoginPlugin");
        ((WebLoginPlugin) plugin).initAssignWebActivityReferenceInPlugin(this, isDemoFlow);
        getSupportFragmentManager().r().v(R.id.webContainer, hybridCoordinatorMakeCoordinator.getHybridFragment()).k();
        this.coordinator = hybridCoordinatorMakeCoordinator;
    }

    @JvmStatic
    public static final IntentNavigationEntry createNavigationEntry(Context context, LightBoxNavigationEntry lightBoxNavigationEntry2, String str, String str2) {
        return INSTANCE.createNavigationEntry(context, lightBoxNavigationEntry2, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WebLoginViewModel getWebLoginViewModel() {
        return (WebLoginViewModel) this.webLoginViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadWebView() {
        final HybridCoordinator hybridCoordinator = this.coordinator;
        if (hybridCoordinator != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.hkdlprofile.weblogin.a
                @Override // java.lang.Runnable
                public final void run() {
                    WebLoginActivity.loadWebView$lambda$0$0(hybridCoordinator);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadWebView$lambda$0$0(HybridCoordinator hybridCoordinator) {
        hybridCoordinator.getHybridFragment().webView.getSettings().setCacheMode(2);
        hybridCoordinator.load(HKDLProfileWebServices.ENTRY_POINT_WEB_VIEW, MapsKt.emptyMap());
    }

    private final void triggerLoginDataEvent() {
        LightBoxCallbacks callbacks;
        getLightBoxSessionManager().triggerLoginDataEvent("SUCCESS_STATUS", new Throwable());
        LightBoxNavigationEntry lightBoxNavigationEntry2 = lightBoxNavigationEntry;
        if (lightBoxNavigationEntry2 == null || lightBoxNavigationEntry2 == null || (callbacks = lightBoxNavigationEntry2.getCallbacks()) == null) {
            return;
        }
        callbacks.onSuccess();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1.c webLoginViewModel_delegate$lambda$0() {
        return WebLoginViewModel.INSTANCE.getFactory();
    }

    public final LightBoxSessionManager getLightBoxSessionManager() {
        LightBoxSessionManager lightBoxSessionManager = this.lightBoxSessionManager;
        if (lightBoxSessionManager != null) {
            return lightBoxSessionManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lightBoxSessionManager");
        return null;
    }

    public final String getSignature() {
        return this.signature;
    }

    @Override // com.disney.hkdlprofile.common.HKDLBaseActivity
    public HKDLToolbar getToolbar() {
        ActivityWebLoginBinding activityWebLoginBinding = this.binding;
        if (activityWebLoginBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebLoginBinding = null;
        }
        return activityWebLoginBinding.toolbar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() throws NoWhenBranchMatchedException {
        int i;
        Boolean boolIsLoggedIn = HKDLProfileUtils.isLoggedIn(this);
        if (Intrinsics.areEqual(boolIsLoggedIn, Boolean.TRUE)) {
            i = -1;
        } else {
            if (!Intrinsics.areEqual(boolIsLoggedIn, Boolean.FALSE)) {
                throw new NoWhenBranchMatchedException();
            }
            i = 0;
        }
        setResult(i);
        super/*androidx.activity.s*/.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.d
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityWebLoginBinding activityWebLoginBindingInflate = ActivityWebLoginBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityWebLoginBindingInflate, "inflate(...)");
        this.binding = activityWebLoginBindingInflate;
        if (activityWebLoginBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebLoginBindingInflate = null;
        }
        setContentView(activityWebLoginBindingInflate.getRoot());
        configureWebView();
        String stringExtra = getIntent().getStringExtra(KEY_JWT);
        if (stringExtra != null) {
            boolean zAreEqual = Intrinsics.areEqual(getIntent().getStringExtra("signature"), this.signature);
            boolean z = !zAreEqual;
            if (!zAreEqual) {
                setResult(0);
                finish();
                return;
            }
            getWebLoginViewModel().handleAuthCode(stringExtra, z);
        } else {
            loadWebView();
        }
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.hkdlprofile.apiHelper.HybridLoginResultListener
    public void onHybridLoginResult(Boolean isSuccess) {
        if (Intrinsics.areEqual(isSuccess, Boolean.TRUE)) {
            setResult(-1);
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onLoginFailed() {
        setResult(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onLoginSucceeded() {
        triggerLoginDataEvent();
        setResult(-1);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.disney.wdpro.commons.d
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        String stringExtra = intent.getStringExtra(KEY_JWT);
        if (stringExtra != null) {
            getWebLoginViewModel().handleAuthCode(stringExtra, !Intrinsics.areEqual(intent.getStringExtra("signature"), this.signature));
        }
    }

    public final void setLightBoxSessionManager(LightBoxSessionManager lightBoxSessionManager) {
        Intrinsics.checkNotNullParameter(lightBoxSessionManager, "<set-?>");
        this.lightBoxSessionManager = lightBoxSessionManager;
    }
}
