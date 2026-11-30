package com.assaabloy.mobilekeys.common.c.d;

import android.os.AsyncTask;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class a {

    @Instrumented
    public static final class d extends AsyncTask implements TraceFieldInterface {
        public Trace _nr_trace;
        private Throwable b;
        private /* synthetic */ Function0 c;
        private /* synthetic */ Function1<Throwable, Unit> d;
        private /* synthetic */ Function1 e;

        public d(Function0 function0, Function1 function1, Function1 function2) {
            this.c = function0;
            this.e = function1;
            this.d = function2;
        }

        @Nullable
        private Object c(@NotNull Unit... unitArr) {
            Intrinsics.checkNotNullParameter(unitArr, ResidentOffersDataFactory.EMPTY_STRING);
            try {
                return this.c.invoke();
            } catch (Throwable th2) {
                this.b = th2;
                return null;
            }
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
                TraceMachine.enterMethod(this._nr_trace, "a$d#doInBackground", (ArrayList) null);
            } catch (NoSuchFieldError unused) {
                TraceMachine.enterMethod((Trace) null, "a$d#doInBackground", (ArrayList) null);
            }
            Object objC = c((Unit[]) objArr);
            TraceMachine.exitMethod();
            return objC;
        }

        @Override // android.os.AsyncTask
        protected final void onPostExecute(@Nullable Object obj) {
            Unit unit;
            Throwable th2 = null;
            try {
                TraceMachine.enterMethod(this._nr_trace, "a$d#onPostExecute", (ArrayList) null);
            } catch (NoSuchFieldError unused) {
                TraceMachine.enterMethod((Trace) null, "a$d#onPostExecute", (ArrayList) null);
            }
            if (obj != null) {
                this.e.invoke(obj);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                Function1<Throwable, Unit> function1 = this.d;
                Throwable th3 = this.b;
                if (th3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(ResidentOffersDataFactory.EMPTY_STRING);
                } else {
                    th2 = th3;
                }
                function1.invoke(th2);
            }
            TraceMachine.exitMethod();
        }
    }
}
