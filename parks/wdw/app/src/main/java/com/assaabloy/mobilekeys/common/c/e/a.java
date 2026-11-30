package com.assaabloy.mobilekeys.common.c.e;

import android.os.AsyncTask;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
public final class a extends AsyncTask implements TraceFieldInterface {
    public Trace _nr_trace;

    @NotNull
    private final Function0<Unit> c;

    public a(@NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, ResidentOffersDataFactory.EMPTY_STRING);
        this.c = function0;
    }

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    @Override // android.os.AsyncTask
    public final /* synthetic */ Object doInBackground(Object[] objArr) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "a#doInBackground", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "a#doInBackground", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter((Unit[]) objArr, ResidentOffersDataFactory.EMPTY_STRING);
        this.c.invoke();
        TraceMachine.exitMethod();
        return null;
    }
}
