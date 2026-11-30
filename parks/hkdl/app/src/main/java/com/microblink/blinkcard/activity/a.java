package com.microblink.blinkcard.activity;

import android.R;
import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import androidx.appcompat.app.d;
import androidx.fragment.app.m0;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import ig0.g;
import ig0.j;
import java.util.ArrayList;
import sf0.h;
import yg0.c;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Instrumented
abstract class a extends d implements rf0.b.d, TraceFieldInterface {
    protected rf0.b a;
    protected c b;
    protected h c;
    private Throwable d;
    public Trace e;

    /* JADX INFO: renamed from: com.microblink.blinkcard.activity.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0057a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[tg0.b.values().length];
            a = iArr;
            try {
                iArr[tg0.b.SUCCESSFUL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[tg0.b.PARTIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[tg0.b.STAGE_SUCCESSFUL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[tg0.b.UNSUCCESSFUL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public class b implements ch0.d {
        b() {
        }

        @Override // ch0.d
        public void c(tg0.b bVar) {
            a.this.W1(bVar);
        }

        @Override // ch0.d
        public void d(Throwable th) {
            a.this.d = th;
        }
    }

    a() {
    }

    protected abstract void P1(Intent intent);

    protected abstract yg0.b S1(Intent intent);

    /* JADX WARN: Multi-variable type inference failed */
    final void T1() {
        TypedValue typedValue = new TypedValue();
        getTheme().resolveAttribute(i.a.z, typedValue, true);
        if (typedValue.data == 0) {
            setTheme(j.c);
        }
    }

    public h U0() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void W1(tg0.b bVar) {
        this.a.r2().w0();
        Intent intent = new Intent();
        int i = C0057a.a[bVar.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            setResult(-1, intent);
        } else if (i == 4) {
            setResult(0);
        }
        P1(intent);
        finish();
    }

    public void _nr_setTrace(Trace trace) {
        try {
            this.e = trace;
        } catch (Exception unused) {
        }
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
            TraceMachine.enterMethod(this.e, "BaseScanActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "BaseScanActivity#onCreate", (ArrayList) null);
        }
        yg0.b bVarS1 = S1(getIntent());
        this.b = bVarS1;
        this.c = bVarS1.o(this, new b());
        int iE = this.b.e();
        if (iE != 0) {
            setTheme(iE);
        }
        T1();
        super/*androidx.fragment.app.r*/.onCreate(bundle);
        setContentView(ug0.a.a);
        setVolumeControlStream(3);
        if (this.b.h()) {
            getWindow().setFlags(8192, 8192);
        }
        findViewById(R.id.content).getRootView().setFilterTouchesWhenObscured(this.b.f());
        if (bundle == null) {
            this.a = new rf0.b();
            m0 m0VarR = getSupportFragmentManager().r();
            m0VarR.v(g.F, this.a);
            m0VarR.k();
        } else {
            this.a = (rf0.b) getSupportFragmentManager().n0(g.F);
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
