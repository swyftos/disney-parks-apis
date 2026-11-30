package je0;

import com.newrelic.agent.android.tracing.ActivityTrace;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.net.URI;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class k implements v {
    private volatile String a;
    private volatile Reader b;
    private final Object c;
    private final String d;
    private final String e;
    private final URI f;
    private final n g;

    public k(String str, String str2, String str3, URI uri, n nVar) {
        this.d = str == null ? "message" : str;
        this.a = str2 == null ? "" : str2;
        this.b = null;
        this.c = new Object();
        this.e = str3;
        this.f = uri;
        this.g = nVar;
    }

    public void a() {
        synchronized (this.c) {
            if (this.b != null) {
                try {
                    this.b.close();
                } catch (IOException unused) {
                }
            }
        }
    }

    public String b() {
        if (this.a != null) {
            return this.a;
        }
        synchronized (this.c) {
            try {
                if (this.a != null) {
                    return this.a;
                }
                char[] cArr = new char[ActivityTrace.MAX_TRACES];
                StringBuilder sb = new StringBuilder(ActivityTrace.MAX_TRACES);
                while (true) {
                    try {
                        int i = this.b.read(cArr, 0, ActivityTrace.MAX_TRACES);
                        if (i == -1) {
                            break;
                        }
                        sb.append(cArr, 0, i);
                    } catch (IOException unused) {
                    }
                }
                this.b.close();
                this.a = sb.toString();
                this.b = new StringReader(this.a);
                return this.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String c() {
        return this.d;
    }

    public String d() {
        return this.e;
    }

    public URI e() {
        return this.f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            k kVar = (k) obj;
            if (Objects.equals(c(), kVar.c()) && Objects.equals(b(), kVar.b()) && Objects.equals(d(), kVar.d()) && Objects.equals(e(), kVar.e())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(c(), b(), d(), e());
    }

    public String toString() {
        String string;
        synchronized (this.c) {
            try {
                StringBuilder sb = new StringBuilder("MessageEvent(eventName=");
                sb.append(this.d);
                sb.append(",data=");
                sb.append(this.a == null ? "<streaming>" : this.a);
                if (this.e != null) {
                    sb.append(",id=");
                    sb.append(this.e);
                }
                sb.append(",origin=");
                sb.append(this.f);
                sb.append(')');
                string = sb.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        return string;
    }

    public k(String str, Reader reader, String str2, URI uri, n nVar) {
        this.a = null;
        this.b = reader;
        this.c = new Object();
        this.d = str == null ? "message" : str;
        this.e = str2;
        this.f = uri;
        this.g = nVar;
    }
}
