package org.chromium.net;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandlerFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import org.chromium.net.impl.t0;
import org.chromium.net.impl.u0;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public abstract class e {

    @Instrumented
    public static class a {
        protected JSONObject a;
        private final List<j.a> b;
        protected final m c;

        /* JADX INFO: renamed from: org.chromium.net.e$a$a, reason: collision with other inner class name */
        class C0084a implements Comparator<g.a> {
            C0084a() {
            }

            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(g.a aVar, g.a aVar2) {
                if ("Fallback-Cronet-Provider".equals(aVar.a.e())) {
                    return 1;
                }
                if ("Fallback-Cronet-Provider".equals(aVar2.a.e())) {
                    return -1;
                }
                return -a.c(aVar.a.f(), aVar2.a.f());
            }
        }

        public static abstract class b {
        }

        public a(Context context) {
            this(d(context));
        }

        static int c(String str, String str2) {
            if (str == null || str2 == null) {
                throw new IllegalArgumentException("The input values cannot be null");
            }
            String[] strArrSplit = str.split("\\.");
            String[] strArrSplit2 = str2.split("\\.");
            for (int i = 0; i < strArrSplit.length && i < strArrSplit2.length; i++) {
                try {
                    int i2 = Integer.parseInt(strArrSplit[i]);
                    int i3 = Integer.parseInt(strArrSplit2[i]);
                    if (i2 != i3) {
                        return Integer.signum(i2 - i3);
                    }
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Unable to convert version segments into integers: " + strArrSplit[i] + " & " + strArrSplit2[i], e);
                }
            }
            return Integer.signum(strArrSplit.length - strArrSplit2.length);
        }

        private static m d(Context context) {
            go0.c cVarA = go0.c.a("CronetEngine#createBuilderDelegate");
            try {
                long jUptimeMillis = SystemClock.uptimeMillis();
                g.a aVar = i(context, new ArrayList(g.d(context))).get(0);
                t0 t0VarA = u0.a(context, aVar.b);
                t0.b bVar = new t0.b();
                try {
                    bVar.e = Boolean.FALSE;
                    bVar.b = t0.b.a.API;
                    bVar.d = aVar.b;
                    bVar.h = Process.myUid();
                    bVar.f = new t0.f(org.chromium.net.a.b());
                    if (Log.isLoggable("CronetEngine.Builder", 3)) {
                        LogInstrumentation.d("CronetEngine.Builder", String.format("Using '%s' provider for creating CronetEngine.Builder.", aVar.a));
                    }
                    m mVar = aVar.a.c().c;
                    String strK = k(mVar);
                    if (strK != null) {
                        bVar.g = new t0.f(strK);
                    }
                    bVar.a = mVar.f();
                    bVar.e = Boolean.TRUE;
                    bVar.c = (int) (SystemClock.uptimeMillis() - jUptimeMillis);
                    t0VarA.b(bVar);
                    if (cVarA != null) {
                        cVarA.close();
                    }
                    return mVar;
                } catch (Throwable th) {
                    bVar.c = (int) (SystemClock.uptimeMillis() - jUptimeMillis);
                    t0VarA.b(bVar);
                    throw th;
                }
            } catch (Throwable th2) {
                if (cVarA != null) {
                    try {
                        cVarA.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }

        static List<g.a> i(Context context, List<g.a> list) {
            if (list.isEmpty()) {
                throw new RuntimeException("Unable to find any Cronet provider. Have you included all necessary jars?");
            }
            Iterator<g.a> it = list.iterator();
            while (it.hasNext()) {
                if (!it.next().a.g()) {
                    it.remove();
                }
            }
            if (list.isEmpty()) {
                throw new RuntimeException("All available Cronet providers are disabled. A provider should be enabled before it can be used.");
            }
            Collections.sort(list, new C0084a());
            return list;
        }

        private static int j(m mVar) {
            try {
                Method methodL = l(mVar, "getApiLevel");
                if (methodL == null) {
                    return -1;
                }
                return ((Integer) methodL.invoke(null, null)).intValue();
            } catch (ReflectiveOperationException e) {
                throw new RuntimeException("Failed to retrieve Cronet impl API level", e);
            }
        }

        private static String k(m mVar) {
            try {
                Method methodL = l(mVar, "getCronetVersion");
                if (methodL == null) {
                    return null;
                }
                return (String) methodL.invoke(null, null);
            } catch (ReflectiveOperationException e) {
                throw new RuntimeException("Failed to retrieve Cronet impl version", e);
            }
        }

        private static Method l(m mVar, String str) {
            try {
                return mVar.getClass().getClassLoader().loadClass("org.chromium.net.impl.ImplVersion").getMethod(str, null);
            } catch (ClassNotFoundException | NoSuchMethodException unused) {
                return null;
            }
        }

        private int m() {
            return org.chromium.net.a.c();
        }

        private void n() {
            JSONObject jSONObjectA = j.a(this.a, this.b);
            if (jSONObjectA != null) {
                this.c.g(JSONObjectInstrumentation.toString(jSONObjectA));
            }
        }

        public e a() {
            return b();
        }

        protected i b() {
            int iJ = j(this.c);
            if (iJ != -1 && iJ < m()) {
                LogInstrumentation.w("CronetEngine.Builder", "The implementation version is lower than the API version. Calls to methods added in API " + (iJ + 1) + " and newer will likely have no effect.");
            }
            n();
            return this.c.a();
        }

        public a e(boolean z) {
            this.c.b(z);
            return this;
        }

        public a f(boolean z) {
            this.c.c(z);
            return this;
        }

        public a g(int i, long j) {
            this.c.d(i, j);
            return this;
        }

        public a h(boolean z) {
            this.c.e(z);
            return this;
        }

        public a(m mVar) {
            this.b = new ArrayList();
            this.c = mVar;
        }
    }

    public abstract URLStreamHandlerFactory a();

    public abstract j0.a b(String str, j0.b bVar, Executor executor);

    public abstract URLConnection c(URL url) throws IOException;
}
