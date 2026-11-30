package com.disney.wdpro.ticketsandpasses.flutter.ui;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.d0;
import androidx.core.view.f1;
import androidx.core.view.l1;
import androidx.core.view.n1;
import androidx.core.view.r0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.h0;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import com.disney.wdpro.flutter.commons.activities.BaseFlutterFragmentActivity;
import com.disney.wdpro.flutter.commons.fragments.BaseFlutterFragment;
import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import m4.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 /2\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0019\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0011\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0018\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u000e\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001a\u0010\u0003J\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/flutter/ui/TicketsAndPassesFlutterActivity;", "Lcom/disney/wdpro/flutter/commons/activities/BaseFlutterFragmentActivity;", "<init>", "()V", "", "setupMethodChannel", "configureEdgeToEdgeWindow", "installEdgeToEdgeInsetListener", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "onDestroy", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "Lcom/disney/wdpro/flutter/commons/FlutterParkEngineManager;", "flutterEngineManager", "Lcom/disney/wdpro/flutter/commons/FlutterParkEngineManager;", "getFlutterEngineManager", "()Lcom/disney/wdpro/flutter/commons/FlutterParkEngineManager;", "setFlutterEngineManager", "(Lcom/disney/wdpro/flutter/commons/FlutterParkEngineManager;)V", "Lkotlinx/coroutines/p0;", "activityScope", "Lkotlinx/coroutines/p0;", "Lio/flutter/plugin/common/MethodChannel;", "methodChannel", "Lio/flutter/plugin/common/MethodChannel;", "getMethodChannel", "()Lio/flutter/plugin/common/MethodChannel;", "setMethodChannel", "(Lio/flutter/plugin/common/MethodChannel;)V", "Companion", "tickets-and-passes-flutter_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
@SourceDebugExtension({"SMAP\nTicketsAndPassesFlutterActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TicketsAndPassesFlutterActivity.kt\ncom/disney/wdpro/ticketsandpasses/flutter/ui/TicketsAndPassesFlutterActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,179:1\n808#2,11:180\n1869#2,2:191\n1869#2,2:193\n*S KotlinDebug\n*F\n+ 1 TicketsAndPassesFlutterActivity.kt\ncom/disney/wdpro/ticketsandpasses/flutter/ui/TicketsAndPassesFlutterActivity\n*L\n60#1:180,11\n110#1:191,2\n117#1:193,2\n*E\n"})
public final class TicketsAndPassesFlutterActivity extends BaseFlutterFragmentActivity {

    @NotNull
    private static final String CHANNEL_TNP = "com.disney.flutter.ticketsAndPasses";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String FLUTTER_FRAGMENT_TAG = "flutter_fragment";

    @NotNull
    public static final String PARAMS_KEY = "params";

    @NotNull
    public static final String TNP_ENTRY_POINT = "ticketsAndPasses";

    @NotNull
    public static final String TNP_ROUTE = "/tickets-and-passes";

    @NotNull
    private final p0 activityScope = q0.a(g1.c().plus(i2.b((f2) null, 1, (Object) null)));

    @Inject
    public FlutterParkEngineManager flutterEngineManager;
    public MethodChannel methodChannel;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/flutter/ui/TicketsAndPassesFlutterActivity$Companion;", "", "<init>", "()V", "PARAMS_KEY", "", "TNP_ROUTE", "TNP_ENTRY_POINT", "CHANNEL_TNP", "FLUTTER_FRAGMENT_TAG", "newIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", TicketsAndPassesFlutterActivity.PARAMS_KEY, "tickets-and-passes-flutter_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent newIntent(@NotNull Context context, @NotNull String params) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(params, TicketsAndPassesFlutterActivity.PARAMS_KEY);
            Intent intent = new Intent(context, (Class<?>) TicketsAndPassesFlutterActivity.class);
            intent.putExtra(TicketsAndPassesFlutterActivity.PARAMS_KEY, params);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ticketsandpasses.flutter.ui.TicketsAndPassesFlutterActivity$setupMethodChannel$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER})
    @DebugMetadata(c = "com.disney.wdpro.ticketsandpasses.flutter.ui.TicketsAndPassesFlutterActivity$setupMethodChannel$2", f = "TicketsAndPassesFlutterActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TicketsAndPassesFlutterActivity.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            TicketsAndPassesFlutterActivity.this.getMethodChannel().invokeMethod(TicketsAndPassesFlutterActivity.TNP_ENTRY_POINT, TicketsAndPassesFlutterActivity.this.getIntent().getStringExtra(TicketsAndPassesFlutterActivity.PARAMS_KEY), new MethodChannel.Result() { // from class: com.disney.wdpro.ticketsandpasses.flutter.ui.TicketsAndPassesFlutterActivity.setupMethodChannel.2.1
                public void error(String code, String message, Object details) {
                    Intrinsics.checkNotNullParameter(code, "code");
                    Objects.toString(details);
                }

                public void notImplemented() {
                }

                public void success(Object result) {
                    Objects.toString(result);
                }
            });
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void configureEdgeToEdgeWindow() {
        f1.c(getWindow(), false);
        n1 n1VarB = f1.b(getWindow(), getWindow().getDecorView());
        Intrinsics.checkNotNullExpressionValue(n1VarB, "getInsetsController(...)");
        n1VarB.d(true);
        n1VarB.c(true);
    }

    private final void installEdgeToEdgeInsetListener() {
        r0.A0(findViewById(R.id.content), new d0() { // from class: com.disney.wdpro.ticketsandpasses.flutter.ui.b
            public final l1 a(View view, l1 l1Var) {
                return TicketsAndPassesFlutterActivity.installEdgeToEdgeInsetListener$lambda$0(view, l1Var);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l1 installEdgeToEdgeInsetListener$lambda$0(View view, l1 l1Var) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(l1Var, "windowInsets");
        e eVarG = l1Var.g(l1.r.h() | l1.r.i() | l1.r.c() | l1.r.d());
        Intrinsics.checkNotNullExpressionValue(eVarG, "getInsets(...)");
        view.setPadding(eVarG.a, eVarG.b, eVarG.c, eVarG.d);
        e eVarC = e.c(eVarG.a, eVarG.b, eVarG.c, eVarG.d);
        Intrinsics.checkNotNullExpressionValue(eVarC, "of(...)");
        return l1Var.r(eVarC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(TicketsAndPassesFlutterActivity ticketsAndPassesFlutterActivity, FragmentManager fragmentManager, Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragmentManager, "<unused var>");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        fragment.getTag();
        if (fragment instanceof BaseFlutterFragment) {
            ticketsAndPassesFlutterActivity.setupMethodChannel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onNewIntent$lambda$0(TicketsAndPassesFlutterActivity ticketsAndPassesFlutterActivity, FragmentManager fragmentManager, Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragmentManager, "<unused var>");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        fragment.getTag();
        ticketsAndPassesFlutterActivity.setupMethodChannel();
    }

    private final void setupMethodChannel() {
        FlutterEngine flutterEngine = getFlutterEngine();
        if (flutterEngine != null) {
            setMethodChannel(new MethodChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), CHANNEL_TNP));
        }
        i.d(this.activityScope, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass2(null), 3, (Object) null);
    }

    @NotNull
    public final FlutterParkEngineManager getFlutterEngineManager() {
        FlutterParkEngineManager flutterParkEngineManager = this.flutterEngineManager;
        if (flutterParkEngineManager != null) {
            return flutterParkEngineManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("flutterEngineManager");
        return null;
    }

    @NotNull
    public final MethodChannel getMethodChannel() {
        MethodChannel methodChannel = this.methodChannel;
        if (methodChannel != null) {
            return methodChannel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("methodChannel");
        return null;
    }

    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
        List listE0 = getSupportFragmentManager().E0();
        Intrinsics.checkNotNullExpressionValue(listE0, "getFragments(...)");
        Iterator it = listE0.iterator();
        while (it.hasNext()) {
            ((Fragment) it.next()).onActivityResult(requestCode, resultCode, data);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        configureEdgeToEdgeWindow();
        super/*com.disney.wdpro.support.activities.f*/.onCreate(savedInstanceState);
        installEdgeToEdgeInsetListener();
        if (savedInstanceState != null) {
            List listE0 = getSupportFragmentManager().E0();
            Intrinsics.checkNotNullExpressionValue(listE0, "getFragments(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : listE0) {
                if (obj instanceof BaseFlutterFragment) {
                    arrayList.add(obj);
                }
            }
            BaseFlutterFragment baseFlutterFragment = (BaseFlutterFragment) CollectionsKt.firstOrNull(arrayList);
            if (baseFlutterFragment != null) {
                setFlutterEngine(baseFlutterFragment.getFlutterEngine());
                setupMethodChannel();
            }
        }
        if (savedInstanceState == null) {
            displayFlutterRoute(TNP_ROUTE + getIntent().getStringExtra(PARAMS_KEY), TNP_ENTRY_POINT, TicketsAndPassesFlutterFragment.class);
        }
        getSupportFragmentManager().l(new h0() { // from class: com.disney.wdpro.ticketsandpasses.flutter.ui.a
            public final void a(FragmentManager fragmentManager, Fragment fragment) {
                TicketsAndPassesFlutterActivity.onCreate$lambda$1(this.a, fragmentManager, fragment);
            }
        });
    }

    protected void onDestroy() {
        super/*androidx.appcompat.app.d*/.onDestroy();
        q0.f(this.activityScope, (CancellationException) null, 1, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        displayFlutterRoute(TNP_ROUTE + intent.getStringExtra(PARAMS_KEY), TNP_ENTRY_POINT, TicketsAndPassesFlutterFragment.class);
        getSupportFragmentManager().l(new h0() { // from class: com.disney.wdpro.ticketsandpasses.flutter.ui.c
            public final void a(FragmentManager fragmentManager, Fragment fragment) {
                TicketsAndPassesFlutterActivity.onNewIntent$lambda$0(this.a, fragmentManager, fragment);
            }
        });
    }

    public void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        List listE0 = getSupportFragmentManager().E0();
        Intrinsics.checkNotNullExpressionValue(listE0, "getFragments(...)");
        Iterator it = listE0.iterator();
        while (it.hasNext()) {
            ((Fragment) it.next()).onRequestPermissionsResult(requestCode, permissions, grantResults);
        }
    }

    public final void setFlutterEngineManager(@NotNull FlutterParkEngineManager flutterParkEngineManager) {
        Intrinsics.checkNotNullParameter(flutterParkEngineManager, "<set-?>");
        this.flutterEngineManager = flutterParkEngineManager;
    }

    public final void setMethodChannel(@NotNull MethodChannel methodChannel) {
        Intrinsics.checkNotNullParameter(methodChannel, "<set-?>");
        this.methodChannel = methodChannel;
    }
}
