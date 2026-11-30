package org.chromium.net;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.IOException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Instrumented
@Deprecated
public abstract class i extends e {

    public static class a extends e.a {
        public a(m mVar) {
            super(mVar);
        }

        @Override // org.chromium.net.e.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public i a() {
            return b();
        }

        @Override // org.chromium.net.e.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public a f(boolean z) {
            super.f(z);
            return this;
        }

        @Override // org.chromium.net.e.a
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public a g(int i, long j) {
            super.g(i, j);
            return this;
        }

        @Override // org.chromium.net.e.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public a h(boolean z) {
            super.h(z);
            return this;
        }
    }

    @Override // org.chromium.net.e
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public abstract k.a b(String str, j0.b bVar, Executor executor);

    public URLConnection e(URL url, Proxy proxy) throws IOException {
        return URLConnectionInstrumentation.openConnectionWithProxy(url.openConnection(proxy));
    }
}
