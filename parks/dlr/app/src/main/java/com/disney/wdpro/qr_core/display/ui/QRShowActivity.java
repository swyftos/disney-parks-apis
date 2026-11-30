package com.disney.wdpro.qr_core.display.ui;

import android.os.Bundle;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \f2\u00020\u00012\u00020\u0002:\u0001\rB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\u0004¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/qr_core/display/ui/QRShowActivity;", "Landroidx/appcompat/app/d;", "Lcom/disney/wdpro/qr_core/display/ui/d$b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "cancel", "d", "Companion", "a", "profile-qr-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class QRShowActivity extends androidx.appcompat.app.d implements d.b, TraceFieldInterface {
    public static final int SHOW_QR_REQUEST_CODE = 8888;

    @NotNull
    private static final String STYLE = "STYLE";
    public Trace _nr_trace;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.qr_core.display.ui.d.b
    public void cancel() {
        setResult(0);
        finish();
    }

    @Override // com.disney.wdpro.qr_core.display.ui.d.b
    public void d() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("QRShowActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "QRShowActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "QRShowActivity#onCreate", (ArrayList) null);
        }
        super/*androidx.fragment.app.r*/.onCreate(savedInstanceState);
        setContentView(c50.k.activity_qr_show);
        Serializable serializableExtra = getIntent().getSerializableExtra(STYLE);
        if (serializableExtra == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Required value was null.");
            TraceMachine.exitMethod();
            throw illegalArgumentException;
        }
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.disney.wdpro.qr_core.QRStyle");
        c50.d dVar = (c50.d) serializableExtra;
        if (savedInstanceState == null) {
            getSupportFragmentManager().r().b(c50.j.container, q.INSTANCE.a(s.SHOW_QRCODE, dVar)).k();
        }
        TraceMachine.exitMethod();
    }

    protected void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }
}
