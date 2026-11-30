package je0;

import com.coroutines.MMEConstants;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URI;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class f {
    private static final Pattern v = Pattern.compile("^[\\d]+$");
    private final boolean a;
    private Set<String> b;
    private final le0.c c;
    private final URI d;
    private final n e;
    private je0.a f;
    private byte[] g;
    private int h;
    private int i;
    private boolean j;
    private int k;
    private ByteArrayOutputStream l = new ByteArrayOutputStream(com.google.protobuf.p.c.EDITION_2023_VALUE);
    private ByteArrayOutputStream m;
    private boolean n;
    private boolean o;
    private String p;
    private String q;
    private String r;
    private boolean s;
    private boolean t;
    private b u;

    f(InputStream inputStream, URI uri, int i, boolean z, Set<String> set, le0.c cVar, n nVar) {
        this.f = new je0.a(inputStream, i);
        this.d = uri;
        this.a = z;
        this.b = set;
        this.c = cVar;
        this.e = nVar;
    }

    private boolean m() {
        if (!this.a) {
            return false;
        }
        Set<String> set = this.b;
        if (set == null) {
            return true;
        }
        if (set.contains(MMEConstants.CUSTOM_INFO_LOG) && this.r == null) {
            return false;
        }
        return (this.b.contains(DistributedTracing.NR_ID_ATTRIBUTE) && this.q == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() throws IOException, t {
        boolean z = this.j;
        this.j = this.f.e();
        this.g = this.f.a();
        this.h = this.f.b();
        int iC = this.f.c();
        this.i = iC;
        if (iC == 0 && this.f.d()) {
            throw new t();
        }
        if (z) {
            this.k = this.i;
        } else {
            this.k += this.i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String p() {
        int i = 0;
        while (i < this.i && this.g[this.h + i] != 58) {
            i++;
        }
        r();
        if (i == this.i && !this.j) {
            return null;
        }
        String str = i == 0 ? "" : new String(this.g, this.h, i, i.a);
        int i2 = this.i;
        if (i < i2) {
            int i3 = i + 1;
            i = (i3 >= i2 || this.g[this.h + i3] != 32) ? i3 : i + 2;
        }
        this.h += i;
        this.i = i2 - i;
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        this.n = false;
        this.o = false;
        this.r = null;
        this.p = null;
        r();
        if (this.l.size() != 0) {
            if (this.l.size() > 1000) {
                this.l = new ByteArrayOutputStream(com.google.protobuf.p.c.EDITION_2023_VALUE);
            } else {
                this.l.reset();
            }
        }
        this.u = null;
    }

    private void r() {
        ByteArrayOutputStream byteArrayOutputStream = this.m;
        if (byteArrayOutputStream != null) {
            if (byteArrayOutputStream.size() > 1000) {
                this.m = null;
            } else {
                this.m.reset();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private v s() throws w {
        String str;
        b bVar = this.u;
        byte b2 = 1;
        if (bVar != null) {
            this.s = true;
            this.u = null;
            bVar.close();
        }
        try {
            n();
            if (this.s) {
                if (this.j && this.k == 0) {
                    this.s = false;
                    q();
                }
                return null;
            }
            if (this.t) {
                this.t = !this.j;
                return null;
            }
            if (this.j && this.k == 0) {
                if (!this.n) {
                    q();
                    return null;
                }
                k kVar = new k(this.r, i.c(this.l), this.q, this.d, this.e);
                q();
                this.c.b("Received message: {}", kVar);
                return kVar;
            }
            if (this.p == null) {
                String strP = p();
                this.p = strP;
                if (strP == null) {
                    this.t = !this.j;
                    return null;
                }
            }
            if (this.p.equals("data")) {
                if (m()) {
                    b bVar2 = new b();
                    this.u = bVar2;
                    k kVar2 = new k(this.r, new InputStreamReader(bVar2), this.q, this.d, this.e);
                    this.c.b("Received message: {}", kVar2);
                    return kVar2;
                }
                if (this.o) {
                    this.l.write(10);
                }
                int i = this.i;
                if (i != 0) {
                    this.l.write(this.g, this.h, i);
                }
                boolean z = this.j;
                this.o = z;
                this.n = true;
                if (z) {
                    this.p = null;
                }
                return null;
            }
            if (!this.j) {
                if (this.m == null) {
                    this.m = new ByteArrayOutputStream(com.google.protobuf.p.c.EDITION_2023_VALUE);
                }
                this.m.write(this.g, this.h, this.i);
                return null;
            }
            String str2 = this.p;
            this.p = null;
            ByteArrayOutputStream byteArrayOutputStream = this.m;
            if (byteArrayOutputStream == null || byteArrayOutputStream.size() == 0) {
                int i2 = this.i;
                str = i2 == 0 ? "" : new String(this.g, this.h, i2, i.a);
            } else {
                this.m.write(this.g, this.h, this.i);
                str = i.c(this.m);
                r();
            }
            str2.getClass();
            switch (str2.hashCode()) {
                case 0:
                    b2 = !str2.equals("") ? (byte) -1 : (byte) 0;
                    break;
                case 3355:
                    if (!str2.equals(DistributedTracing.NR_ID_ATTRIBUTE)) {
                        b2 = -1;
                    }
                    break;
                case 96891546:
                    b2 = !str2.equals(MMEConstants.CUSTOM_INFO_LOG) ? (byte) -1 : (byte) 2;
                    break;
                case 108405416:
                    b2 = !str2.equals("retry") ? (byte) -1 : (byte) 3;
                    break;
                default:
                    b2 = -1;
                    break;
            }
            switch (b2) {
                case 0:
                    return new je0.b(str);
                case 1:
                    if (!str.contains("\u0000")) {
                        this.q = str;
                    }
                    return null;
                case 2:
                    this.r = str;
                    return null;
                case 3:
                    if (v.matcher(str).matches()) {
                        return new q(Long.parseLong(str));
                    }
                    return null;
                default:
                    return null;
            }
        } catch (IOException e) {
            throw new y(e);
        }
    }

    public v o() throws w {
        v vVarS;
        do {
            vVarS = s();
        } while (vVarS == null);
        return vVarS;
    }

    private class b extends InputStream {
        private boolean a;
        private int b;
        private final AtomicBoolean c;

        private b() {
            this.a = true;
            this.b = 0;
            this.c = new AtomicBoolean();
        }

        private boolean b() throws IOException {
            try {
                f.this.n();
                return true;
            } catch (t unused) {
                close();
                return false;
            }
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.c.getAndSet(true) && f.this.u == this) {
                f.this.u = null;
                f.this.s = true;
            }
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            int i;
            byte[] bArr = new byte[0];
            do {
                i = read(bArr, 0, 1);
                if (i < 0) {
                    return i;
                }
            } while (i != 1);
            return bArr[0];
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr) throws IOException {
            return read(bArr, 0, bArr.length);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            while (i2 > 0 && !this.c.get()) {
                if (this.a) {
                    if (f.this.t) {
                        f fVar = f.this;
                        fVar.t = true ^ fVar.j;
                        this.a = false;
                    } else {
                        int i3 = f.this.i - this.b;
                        if (i3 > i2) {
                            System.arraycopy(f.this.g, f.this.h + this.b, bArr, i, i2);
                            this.b += i2;
                            return i2;
                        }
                        System.arraycopy(f.this.g, f.this.h + this.b, bArr, i, i3);
                        this.a = false;
                        this.b = 0;
                        return i3;
                    }
                } else if (!f.this.j) {
                    if (b()) {
                        this.a = true;
                    } else {
                        throw new u();
                    }
                } else if (b()) {
                    if (f.this.j && f.this.i == 0) {
                        this.c.set(true);
                        f.this.q();
                        return -1;
                    }
                    if (!"data".equals(f.this.p())) {
                        f fVar2 = f.this;
                        fVar2.t = !fVar2.j;
                    } else {
                        bArr[0] = 10;
                        this.a = true;
                        return 1;
                    }
                } else {
                    throw new u();
                }
            }
            return 0;
        }
    }
}
