package com.microblink.blinkcard.activity;

import android.R;
import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import androidx.appcompat.app.d;
import androidx.fragment.app.n0;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import eg0.c;
import of0.g;
import of0.j;
import ye0.h;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Instrumented
abstract class a extends d implements xe0.b.d, TraceFieldInterface {
    protected xe0.b a;
    protected c b;
    protected h c;
    private Throwable d;
    public Trace e;

    /* JADX INFO: renamed from: com.microblink.blinkcard.activity.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0075a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[zf0.b.values().length];
            a = iArr;
            try {
                iArr[zf0.b.SUCCESSFUL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[zf0.b.PARTIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[zf0.b.STAGE_SUCCESSFUL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[zf0.b.UNSUCCESSFUL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public class b implements ig0.d {
        b() {
        }

        @Override // ig0.d
        public void b(zf0.b bVar) {
            a.this.b0(bVar);
        }

        @Override // ig0.d
        public void d(Throwable th) {
            a.this.d = th;
        }
    }

    a() {
    }

    protected abstract void X(Intent intent);

    protected abstract eg0.b Y(Intent intent);

    /* JADX WARN: Multi-variable type inference failed */
    final void Z() {
        TypedValue typedValue = new TypedValue();
        getTheme().resolveAttribute(i.a.z, typedValue, true);
        if (typedValue.data == 0) {
            setTheme(j.c);
        }
    }

    @Override // com.newrelic.agent.android.api.v2.TraceFieldInterface
    public void _nr_setTrace(Trace trace) {
        try {
            this.e = trace;
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void b0(zf0.b bVar) {
        this.a.T().y0();
        Intent intent = new Intent();
        int i = C0075a.a[bVar.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            setResult(-1, intent);
        } else if (i == 4) {
            setResult(0);
        }
        X(intent);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        if (this.d != null) {
            Intent intent = new Intent();
            intent.putExtra("com.microblink.blinkcard.scanexception", this.d);
            setResult(0, intent);
        } else {
            setResult(0);
        }
        super/*androidx.activity.s*/.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        TraceMachine.startTracing("BaseScanActivity");
        try {
            TraceMachine.enterMethod(this.e, "BaseScanActivity#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "BaseScanActivity#onCreate", null);
        }
        eg0.b bVarY = Y(getIntent());
        this.b = bVarY;
        this.c = bVarY.o(this, new b());
        int iE = this.b.e();
        if (iE != 0) {
            setTheme(iE);
        }
        Z();
        super/*androidx.fragment.app.r*/.onCreate(bundle);
        setContentView(ag0.a.a);
        setVolumeControlStream(3);
        if (this.b.h()) {
            getWindow().setFlags(8192, 8192);
        }
        findViewById(R.id.content).getRootView().setFilterTouchesWhenObscured(this.b.f());
        if (bundle == null) {
            this.a = new xe0.b();
            n0 n0VarR = getSupportFragmentManager().r();
            n0VarR.v(g.F, this.a);
            n0VarR.k();
        } else {
            this.a = (xe0.b) getSupportFragmentManager().n0(g.F);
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

    public h p() {
        return this.c;
    }
}
