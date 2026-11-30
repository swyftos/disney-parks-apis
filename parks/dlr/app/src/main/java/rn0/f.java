package rn0;

import android.content.Context;
import android.os.AsyncTask;
import android.provider.Settings;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Instrumented
public class f extends AsyncTask implements TraceFieldInterface {
    private Exception a = null;
    private String b = null;
    private String c = null;
    private Context d;
    private d e;
    private a f;
    public Trace g;

    interface a {
        void a(String str, Exception exc, int i);
    }

    public f(Context context, String str, a aVar) {
        this.d = context;
        this.e = new d(str, e());
        this.f = aVar;
    }

    private String b() {
        return Settings.Secure.getString(this.d.getContentResolver(), "android_id");
    }

    private String c() {
        return rn0.a.a().toString();
    }

    private String d() {
        return this.d.getPackageName();
    }

    private String e() {
        return "Android Beacon Library;" + f() + ";" + d() + ";" + b() + ";" + c();
    }

    private String f() {
        return "2.19.5";
    }

    public void _nr_setTrace(Trace trace) {
        try {
            this.g = trace;
        } catch (Exception unused) {
        }
    }

    protected Void a(Void... voidArr) {
        this.e.d();
        a aVar = this.f;
        if (aVar == null) {
            return null;
        }
        aVar.a(this.e.c(), this.e.a(), this.e.b());
        return null;
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        try {
            TraceMachine.enterMethod(this.g, "ModelSpecificDistanceUpdater#doInBackground", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "ModelSpecificDistanceUpdater#doInBackground", (ArrayList) null);
        }
        Void voidA = a((Void[]) objArr);
        TraceMachine.exitMethod();
        return voidA;
    }
}
