package com.disney.wdpro.passport.flutter.ui;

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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 /2\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0019\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0011\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0018\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u000e\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001a\u0010\u0003J\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00061"}, d2 = {"Lcom/disney/wdpro/passport/flutter/ui/PassportFlutterActivity;", "Lcom/disney/wdpro/flutter/commons/activities/BaseFlutterFragmentActivity;", "<init>", "()V", "", "setupMethodChannel", "configureEdgeToEdgeWindow", "installEdgeToEdgeInsetListener", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "onDestroy", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "Lcom/disney/wdpro/flutter/commons/FlutterParkEngineManager;", "flutterEngineManager", "Lcom/disney/wdpro/flutter/commons/FlutterParkEngineManager;", "getFlutterEngineManager", "()Lcom/disney/wdpro/flutter/commons/FlutterParkEngineManager;", "setFlutterEngineManager", "(Lcom/disney/wdpro/flutter/commons/FlutterParkEngineManager;)V", "Lkotlinx/coroutines/p0;", "activityScope", "Lkotlinx/coroutines/p0;", "Lio/flutter/plugin/common/MethodChannel;", "methodChannel", "Lio/flutter/plugin/common/MethodChannel;", "getMethodChannel", "()Lio/flutter/plugin/common/MethodChannel;", "setMethodChannel", "(Lio/flutter/plugin/common/MethodChannel;)V", "Companion", "a", "passport-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPassportFlutterActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PassportFlutterActivity.kt\ncom/disney/wdpro/passport/flutter/ui/PassportFlutterActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,183:1\n808#2,11:184\n1869#2,2:195\n1869#2,2:197\n*S KotlinDebug\n*F\n+ 1 PassportFlutterActivity.kt\ncom/disney/wdpro/passport/flutter/ui/PassportFlutterActivity\n*L\n62#1:184,11\n112#1:195,2\n119#1:197,2\n*E\n"})
public final class PassportFlutterActivity extends BaseFlutterFragmentActivity {

    @NotNull
    private static final String CHANNEL_PASSPORT = "com.disney.flutter.passport";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String FLUTTER_FRAGMENT_TAG = "flutter_fragment";

    @NotNull
    public static final String PASSPORT_ENTRY_POINT = "passport";

    @NotNull
    public static final String ROUTE_KEY = "route";

    @NotNull
    private final p0 activityScope = q0.a(g1.c().plus(i2.b((f2) null, 1, (Object) null)));

    @Inject
    public FlutterParkEngineManager flutterEngineManager;
    public MethodChannel methodChannel;

    /* JADX INFO: renamed from: com.disney.wdpro.passport.flutter.ui.PassportFlutterActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/passport/flutter/ui/PassportFlutterActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", PassportFlutterActivity.ROUTE_KEY, "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "ROUTE_KEY", "Ljava/lang/String;", "PASSPORT_ENTRY_POINT", "CHANNEL_PASSPORT", "FLUTTER_FRAGMENT_TAG", "passport-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent a(@NotNull Context context, @NotNull String route) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(route, PassportFlutterActivity.ROUTE_KEY);
            Intent intent = new Intent(context, (Class<?>) PassportFlutterActivity.class);
            intent.putExtra(PassportFlutterActivity.ROUTE_KEY, route);
            return intent;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.passport.flutter.ui.PassportFlutterActivity$setupMethodChannel$2", f = "PassportFlutterActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/disney/wdpro/passport/flutter/ui/PassportFlutterActivity$b$a", "Lio/flutter/plugin/common/MethodChannel$Result;", "", "result", "", "success", "(Ljava/lang/Object;)V", "", "code", "message", "details", "error", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "notImplemented", "()V", "passport-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a implements MethodChannel.Result {
            a() {
            }

            public void error(String code, String message, Object details) {
                Intrinsics.checkNotNullParameter(code, "code");
                Objects.toString(details);
            }

            public void notImplemented() {
            }

            public void success(Object result) {
                Objects.toString(result);
            }
        }

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PassportFlutterActivity.this.new b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PassportFlutterActivity.this.getMethodChannel().invokeMethod(PassportFlutterActivity.PASSPORT_ENTRY_POINT, PassportFlutterActivity.this.getIntent().getStringExtra(PassportFlutterActivity.ROUTE_KEY), new a());
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(PassportFlutterActivity passportFlutterActivity, FragmentManager fragmentManager, Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragmentManager, "<unused var>");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        fragment.getTag();
        if (fragment instanceof BaseFlutterFragment) {
            passportFlutterActivity.setupMethodChannel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c0(PassportFlutterActivity passportFlutterActivity, FragmentManager fragmentManager, Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragmentManager, "<unused var>");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        fragment.getTag();
        passportFlutterActivity.setupMethodChannel();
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
        r0.A0(findViewById(R.id.content), new d0() { // from class: com.disney.wdpro.passport.flutter.ui.c
            public final l1 a(View view, l1 l1Var) {
                return PassportFlutterActivity.installEdgeToEdgeInsetListener$lambda$0(view, l1Var);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l1 installEdgeToEdgeInsetListener$lambda$0(View view, l1 l1Var) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(l1Var, "windowInsets");
        m4.e eVarG = l1Var.g(l1.r.h() | l1.r.i() | l1.r.c() | l1.r.d());
        Intrinsics.checkNotNullExpressionValue(eVarG, "getInsets(...)");
        view.setPadding(eVarG.a, eVarG.b, eVarG.c, eVarG.d);
        m4.e eVarC = m4.e.c(eVarG.a, eVarG.b, eVarG.c, eVarG.d);
        Intrinsics.checkNotNullExpressionValue(eVarC, "of(...)");
        return l1Var.r(eVarC);
    }

    private final void setupMethodChannel() {
        FlutterEngine flutterEngine = getFlutterEngine();
        if (flutterEngine != null) {
            setMethodChannel(new MethodChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), CHANNEL_PASSPORT));
        }
        i.d(this.activityScope, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b(null), 3, (Object) null);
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
        try {
            getStackComponent().getToolbar().hide();
        } catch (Exception e) {
            e.getMessage();
        }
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
            String stringExtra = getIntent().getStringExtra(ROUTE_KEY);
            if (stringExtra == null) {
                finish();
                return;
            }
            displayFlutterRoute(stringExtra, PASSPORT_ENTRY_POINT, e.class);
        }
        getSupportFragmentManager().l(new h0() { // from class: com.disney.wdpro.passport.flutter.ui.a
            public final void a(FragmentManager fragmentManager, Fragment fragment) {
                PassportFlutterActivity.b0(this.a, fragmentManager, fragment);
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
        String stringExtra = intent.getStringExtra(ROUTE_KEY);
        if (stringExtra == null) {
            finish();
        } else {
            displayFlutterRoute(stringExtra, PASSPORT_ENTRY_POINT, e.class);
            getSupportFragmentManager().l(new h0() { // from class: com.disney.wdpro.passport.flutter.ui.b
                public final void a(FragmentManager fragmentManager, Fragment fragment) {
                    PassportFlutterActivity.c0(this.a, fragmentManager, fragment);
                }
            });
        }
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

    public final void setMethodChannel(@NotNull MethodChannel methodChannel) {
        Intrinsics.checkNotNullParameter(methodChannel, "<set-?>");
        this.methodChannel = methodChannel;
    }
}
