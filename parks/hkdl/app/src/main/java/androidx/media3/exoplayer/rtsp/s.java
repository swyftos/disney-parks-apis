package androidx.media3.exoplayer.rtsp;

import android.os.Handler;
import android.os.HandlerThread;
import com.google.common.collect.j0;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class s implements Closeable {
    public static final Charset g = StandardCharsets.UTF_8;
    private final d a;
    private final androidx.media3.exoplayer.upstream.m b = new androidx.media3.exoplayer.upstream.m("ExoPlayer:RtspMessageChannel:ReceiverLoader");
    private final Map<Integer, b> c = Collections.synchronizedMap(new HashMap());
    private g d;
    private Socket e;
    private volatile boolean f;

    public interface b {
        void k(byte[] bArr);
    }

    private final class c implements androidx.media3.exoplayer.upstream.m.b<f> {
        private c() {
        }

        @Override // androidx.media3.exoplayer.upstream.m.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void r(f fVar, long j, long j2, boolean z) {
        }

        @Override // androidx.media3.exoplayer.upstream.m.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void v(f fVar, long j, long j2) {
        }

        @Override // androidx.media3.exoplayer.upstream.m.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public androidx.media3.exoplayer.upstream.m.c i(f fVar, long j, long j2, IOException iOException, int i) {
            if (!s.this.f) {
                s.this.a.c(iOException);
            }
            return androidx.media3.exoplayer.upstream.m.f;
        }
    }

    public interface d {
        default void a(List<String> list, Exception exc) {
        }

        void b(List<String> list);

        default void c(Exception exc) {
        }
    }

    private static final class e {
        private final List<String> a = new ArrayList();
        private int b = 1;
        private long c;

        private j0<String> a(byte[] bArr) {
            com.google.common.base.p.y(this.b == 3);
            if (bArr.length <= 0 || bArr[bArr.length - 1] != 10) {
                throw new IllegalArgumentException("Message body is empty or does not end with a LF.");
            }
            this.a.add((bArr.length <= 1 || bArr[bArr.length + (-2)] != 13) ? new String(bArr, 0, bArr.length - 1, s.g) : new String(bArr, 0, bArr.length - 2, s.g));
            j0<String> j0VarQ = j0.q(this.a);
            e();
            return j0VarQ;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        private j0<String> b(byte[] bArr) throws x5.w {
            com.google.common.base.p.d(bArr.length >= 2 && bArr[bArr.length - 2] == 13 && bArr[bArr.length - 1] == 10);
            String str = new String(bArr, 0, bArr.length - 2, s.g);
            this.a.add(str);
            int i = this.b;
            if (i == 1) {
                if (!u.f(str)) {
                    return null;
                }
                this.b = 2;
                return null;
            }
            if (i != 2) {
                throw new IllegalStateException();
            }
            long jG = u.g(str);
            if (jG != -1) {
                this.c = jG;
            }
            if (!str.isEmpty()) {
                return null;
            }
            if (this.c > 0) {
                this.b = 3;
                return null;
            }
            j0<String> j0VarQ = j0.q(this.a);
            e();
            return j0VarQ;
        }

        private static byte[] d(byte b, DataInputStream dataInputStream) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = {b, dataInputStream.readByte()};
            byteArrayOutputStream.write(bArr);
            while (true) {
                if (bArr[0] == 13 && bArr[1] == 10) {
                    return byteArrayOutputStream.toByteArray();
                }
                bArr[0] = bArr[1];
                byte b2 = dataInputStream.readByte();
                bArr[1] = b2;
                byteArrayOutputStream.write(b2);
            }
        }

        private void e() {
            this.a.clear();
            this.b = 1;
            this.c = 0L;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        public j0<String> c(byte b, DataInputStream dataInputStream) throws x5.w, IOException {
            j0<String> j0VarB = b(d(b, dataInputStream));
            while (j0VarB == null) {
                if (this.b == 3) {
                    long j = this.c;
                    if (j <= 0) {
                        throw new IllegalStateException("Expects a greater than zero Content-Length.");
                    }
                    int iE = com.google.common.primitives.g.e(j);
                    com.google.common.base.p.y(iE != -1);
                    byte[] bArr = new byte[iE];
                    dataInputStream.readFully(bArr, 0, iE);
                    j0VarB = a(bArr);
                } else {
                    j0VarB = b(d(dataInputStream.readByte(), dataInputStream));
                }
            }
            return j0VarB;
        }
    }

    private final class f implements androidx.media3.exoplayer.upstream.m.e {
        private final DataInputStream a;
        private final e b = new e();
        private volatile boolean c;

        public f(InputStream inputStream) {
            this.a = new DataInputStream(inputStream);
        }

        private void b() throws IOException {
            int unsignedByte = this.a.readUnsignedByte();
            int unsignedShort = this.a.readUnsignedShort();
            byte[] bArr = new byte[unsignedShort];
            this.a.readFully(bArr, 0, unsignedShort);
            b bVar = (b) s.this.c.get(Integer.valueOf(unsignedByte));
            if (bVar == null || s.this.f) {
                return;
            }
            bVar.k(bArr);
        }

        private void d(byte b) throws IOException {
            if (s.this.f) {
                return;
            }
            s.this.a.b(this.b.c(b, this.a));
        }

        @Override // androidx.media3.exoplayer.upstream.m.e
        public void a() throws IOException {
            while (!this.c) {
                byte b = this.a.readByte();
                if (b == 36) {
                    b();
                } else {
                    d(b);
                }
            }
        }

        @Override // androidx.media3.exoplayer.upstream.m.e
        public void c() {
            this.c = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class g implements Closeable {
        private final OutputStream a;
        private final HandlerThread b;
        private final Handler c;

        public g(OutputStream outputStream) {
            this.a = outputStream;
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:RtspMessageChannel:Sender");
            this.b = handlerThread;
            handlerThread.start();
            this.c = new Handler(handlerThread.getLooper());
        }

        public static /* synthetic */ void a(g gVar, byte[] bArr, List list) {
            gVar.getClass();
            try {
                gVar.a.write(bArr);
            } catch (Exception e) {
                if (s.this.f) {
                    return;
                }
                s.this.a.a(list, e);
            }
        }

        public void b(final List<String> list) {
            final byte[] bArrB = u.b(list);
            this.c.post(new Runnable() { // from class: androidx.media3.exoplayer.rtsp.t
                @Override // java.lang.Runnable
                public final void run() {
                    s.g.a(this.a, bArrB, list);
                }
            });
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            Handler handler = this.c;
            final HandlerThread handlerThread = this.b;
            Objects.requireNonNull(handlerThread);
            handler.post(new Runnable() { // from class: t6.c
                @Override // java.lang.Runnable
                public final void run() {
                    handlerThread.quit();
                }
            });
            try {
                this.b.join();
            } catch (InterruptedException unused) {
                this.b.interrupt();
            }
        }
    }

    public s(d dVar) {
        this.a = dVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f) {
            return;
        }
        try {
            g gVar = this.d;
            if (gVar != null) {
                gVar.close();
            }
            this.b.l();
            Socket socket = this.e;
            if (socket != null) {
                socket.close();
            }
        } finally {
            this.f = true;
        }
    }

    public void i(Socket socket) throws IOException {
        this.e = socket;
        this.d = new g(socket.getOutputStream());
        this.b.n(new f(socket.getInputStream()), new c(), 0);
    }

    public void k(int i, b bVar) {
        this.c.put(Integer.valueOf(i), bVar);
    }

    public void l(List<String> list) {
        com.google.common.base.p.s(this.d);
        this.d.b(list);
    }
}
