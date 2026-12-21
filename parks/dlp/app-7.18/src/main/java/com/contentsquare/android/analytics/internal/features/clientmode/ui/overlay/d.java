package com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay;

import android.app.Application;
import android.content.Intent;
import android.view.View;
import ch.qos.logback.core.CoreConstants;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.SettingsActivity;
import com.contentsquare.android.sdk.AbstractC0141b6;
import com.contentsquare.android.sdk.C0171e6;
import com.contentsquare.android.sdk.C0228k3;
import com.contentsquare.android.sdk.C0250m5;
import com.contentsquare.android.sdk.C0270o5;
import com.contentsquare.android.sdk.F3;
import com.contentsquare.android.sdk.G3;
import com.contentsquare.android.sdk.H3;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class d implements com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.a.InterfaceC0025a {
    public final /* synthetic */ OverlayService a;

    public /* synthetic */ class a extends FunctionReferenceImpl implements Function2<AbstractC0141b6, Continuation<? super Boolean>, Object>, SuspendFunction {
        public a(com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.a aVar) {
            super(2, aVar, com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.a.class, "showSnapshotDialog", "showSnapshotDialog(Lcom/contentsquare/android/analytics/internal/features/clientmode/screencapture/screenrecorder/SnapshotConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final Object invoke(Object obj, Object obj2) {
            return ((com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.a) ((CallableReference) this).receiver).a((AbstractC0141b6) obj, (Continuation<? super Boolean>) obj2);
        }
    }

    public d(OverlayService overlayService) {
        this.a = overlayService;
    }

    @Override // com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.a.InterfaceC0025a
    public final void a() {
        H3 h3 = this.a.b;
        if (h3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            h3 = null;
        }
        Mutex.DefaultImpls.tryLock$default(h3.j.a, (Object) null, 1, (Object) null);
        h3.b.c.a.set(true);
    }

    @Override // com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.a.InterfaceC0025a
    public final void b() {
        H3 h3 = this.a.b;
        if (h3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            h3 = null;
        }
        C0228k3 c0228k3 = h3.h;
        c0228k3.getClass();
        int i = SettingsActivity.g;
        Application application = c0228k3.a;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type android.content.Context");
        Intrinsics.checkNotNullParameter(application, CoreConstants.CONTEXT_SCOPE_VALUE);
        Intent intent = new Intent(application, (Class<?>) SettingsActivity.class);
        intent.addFlags(268435456);
        application.startActivity(intent);
    }

    @Override // com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.a.InterfaceC0025a
    public final void c() {
        H3 h3 = this.a.b;
        if (h3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            h3 = null;
        }
        com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.a aVar = this.a.c;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlayLayoutManager");
            aVar = null;
        }
        a aVar2 = new a(aVar);
        h3.getClass();
        Intrinsics.checkNotNullParameter(aVar2, "setUp");
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(h3.k.plus(Dispatchers.getMain())), (CoroutineContext) null, (CoroutineStart) null, new F3(h3, aVar2, null), 3, (Object) null);
    }

    @Override // com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.a.InterfaceC0025a
    public final void d() {
        H3 h3 = this.a.b;
        com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.a aVar = null;
        if (h3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            h3 = null;
        }
        JobKt.cancelChildren$default(h3.k, (CancellationException) null, 1, (Object) null);
        C0270o5 c0270o5 = h3.b;
        c0270o5.c.a.set(false);
        c0270o5.e = null;
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), (CoroutineContext) null, (CoroutineStart) null, new C0250m5(c0270o5, null), 3, (Object) null);
        com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.a aVar2 = this.a.c;
        if (aVar2 != null) {
            aVar = aVar2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("overlayLayoutManager");
        }
        View viewA = aVar.a();
        if (viewA == null) {
            return;
        }
        viewA.setVisibility(0);
    }

    @Override // com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.a.InterfaceC0025a
    public final void e() {
        H3 h3 = this.a.b;
        if (h3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            h3 = null;
        }
        C0171e6 c0171e6 = h3.j;
        c0171e6.getClass();
        try {
            Mutex.DefaultImpls.unlock$default(c0171e6.a, (Object) null, 1, (Object) null);
        } catch (IllegalStateException unused) {
        }
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(h3.k), (CoroutineContext) null, (CoroutineStart) null, new G3(h3, null), 3, (Object) null);
    }
}
