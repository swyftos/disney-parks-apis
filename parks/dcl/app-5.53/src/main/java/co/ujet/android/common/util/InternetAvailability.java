package co.ujet.android.common.util;

import android.os.AsyncTask;
import co.ujet.android.commons.util.MainLooper;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class InternetAvailability {

    public interface Callback {
        void a();

        void b();
    }

    @Instrumented
    public static class CheckInternetTask extends AsyncTask implements TraceFieldInterface {
        public Trace _nr_trace;

        public void _nr_setTrace(Trace trace) {
            try {
                this._nr_trace = trace;
            } catch (Exception unused) {
            }
        }

        @Override // android.os.AsyncTask
        public final Object doInBackground(Object[] objArr) {
            Runnable runnable;
            try {
                TraceMachine.enterMethod(this._nr_trace, "InternetAvailability$CheckInternetTask#doInBackground", (ArrayList) null);
            } catch (NoSuchFieldError unused) {
                TraceMachine.enterMethod((Trace) null, "InternetAvailability$CheckInternetTask#doInBackground", (ArrayList) null);
            }
            final boolean z = false;
            final Callback callback = ((Callback[]) objArr)[0];
            try {
                try {
                    InetSocketAddress inetSocketAddress = new InetSocketAddress("google.com", 80);
                    Socket socket = new Socket();
                    socket.setSoTimeout(3000);
                    socket.connect(inetSocketAddress, 1500);
                    socket.close();
                    final boolean z2 = true;
                    runnable = new Runnable() { // from class: co.ujet.android.common.util.InternetAvailability.CheckInternetTask.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z3 = z2;
                            Callback callback2 = callback;
                            if (z3) {
                                callback2.b();
                            } else {
                                callback2.a();
                            }
                        }
                    };
                } catch (Exception unused2) {
                    MainLooper.post(new Runnable() { // from class: co.ujet.android.common.util.InternetAvailability.CheckInternetTask.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z3 = z;
                            Callback callback2 = callback;
                            if (z3) {
                                callback2.b();
                            } else {
                                callback2.a();
                            }
                        }
                    });
                }
            } catch (IOException unused3) {
                runnable = new Runnable() { // from class: co.ujet.android.common.util.InternetAvailability.CheckInternetTask.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z3 = z;
                        Callback callback2 = callback;
                        if (z3) {
                            callback2.b();
                        } else {
                            callback2.a();
                        }
                    }
                };
            }
            MainLooper.post(runnable);
            TraceMachine.exitMethod();
            return null;
        }
    }
}
