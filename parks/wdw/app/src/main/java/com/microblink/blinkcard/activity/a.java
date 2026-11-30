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
import gg0.h;
import java.util.ArrayList;
import mh0.c;
import wg0.g;
import wg0.j;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
abstract class a extends d implements fg0.b.d, TraceFieldInterface {
    protected fg0.b a;
    protected c b;
    protected h c;
    private Throwable d;
    public Trace e;

    /* JADX INFO: renamed from: com.microblink.blinkcard.activity.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C0164a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[hh0.b.values().length];
            a = iArr;
            try {
                iArr[hh0.b.SUCCESSFUL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[hh0.b.PARTIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[hh0.b.STAGE_SUCCESSFUL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[hh0.b.UNSUCCESSFUL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public class b implements qh0.d {
        b() {
        }

        @Override // qh0.d
        public void d(Throwable th) {
            a.this.d = th;
        }

        @Override // qh0.d
        public void e(hh0.b bVar) {
            a.this.j1(bVar);
        }
    }

    a() {
    }

    public void _nr_setTrace(Trace trace) {
        try {
            this.e = trace;
        } catch (Exception unused) {
        }
    }

    protected abstract void f1(Intent intent);

    protected abstract mh0.b g1(Intent intent);

    /* JADX WARN: Multi-variable type inference failed */
    final void h1() {
        TypedValue typedValue = new TypedValue();
        getTheme().resolveAttribute(i.a.colorPrimary, typedValue, true);
        if (typedValue.data == 0) {
            setTheme(j.MB_theme);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void j1(hh0.b bVar) {
        this.a.k0().y0();
        Intent intent = new Intent();
        int i = C0164a.a[bVar.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            setResult(-1, intent);
        } else if (i == 4) {
            setResult(0);
        }
        f1(intent);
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
            TraceMachine.enterMethod(this.e, "BaseScanActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "BaseScanActivity#onCreate", (ArrayList) null);
        }
        mh0.b bVarG1 = g1(getIntent());
        this.b = bVarG1;
        this.c = bVarG1.o(this, new b());
        int iE = this.b.e();
        if (iE != 0) {
            setTheme(iE);
        }
        h1();
        super/*androidx.fragment.app.r*/.onCreate(bundle);
        setContentView(ih0.a.a);
        setVolumeControlStream(3);
        if (this.b.h()) {
            getWindow().setFlags(8192, 8192);
        }
        findViewById(R.id.content).getRootView().setFilterTouchesWhenObscured(this.b.f());
        if (bundle == null) {
            this.a = new fg0.b();
            n0 n0VarR = getSupportFragmentManager().r();
            n0VarR.v(g.recognizer_runner_view_container, this.a);
            n0VarR.k();
        } else {
            this.a = (fg0.b) getSupportFragmentManager().o0(g.recognizer_runner_view_container);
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

    public h s0() {
        return this.c;
    }
}
