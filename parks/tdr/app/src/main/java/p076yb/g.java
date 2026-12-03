package p076yb;

import Eb.A;
import Eb.B;
import Eb.C0325d;
import Eb.f;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p053rb.d;

/* JADX INFO: compiled from: Http2Reader.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 22\u00020\u0001:\u0003')#B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0010J/\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0010J\u001f\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u0010J/\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u0010J/\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u0010J/\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u0010J/\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u0010J/\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\u0010J\u0015\u0010 \u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b \u0010!J\u001d\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u000eH\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010,R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00063"}, d2 = {"Lyb/g;", "Ljava/io/Closeable;", "LEb/f;", "source", "", "client", "<init>", "(LEb/f;Z)V", "Lyb/g$c;", "handler", "", "length", "flags", "streamId", "Lza/G;", "G", "(Lyb/g$c;III)V", "padding", "", "Lyb/b;", "E", "(IIII)Ljava/util/List;", "i", "Q", "P", "(Lyb/g$c;I)V", "T", "U", "R", "O", "k", "Y", "h", "(Lyb/g$c;)V", "requireSettings", "c", "(ZLyb/g$c;)Z", "close", "()V", "a", "LEb/f;", "b", "Z", "Lyb/g$b;", "Lyb/g$b;", "continuation", "Lyb/c$a;", "d", "Lyb/c$a;", "hpackReader", "e", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class g implements Closeable {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Logger f;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final f source;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean client;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final b continuation;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final yb.c.a hpackReader;

    /* JADX INFO: renamed from: yb.g$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Http2Reader.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lyb/g$a;", "", "<init>", "()V", "", "length", "flags", "padding", "b", "(III)I", "Ljava/util/logging/Logger;", "logger", "Ljava/util/logging/Logger;", "a", "()Ljava/util/logging/Logger;", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final Logger a() {
            return g.f;
        }

        public final int b(int length, int flags, int padding) throws IOException {
            if ((flags & 8) != 0) {
                length--;
            }
            if (padding <= length) {
                return length - padding;
            }
            throw new IOException("PROTOCOL_ERROR padding " + padding + " > remaining length " + length);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Http2Reader.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\r\bf\u0018\u00002\u00020\u0001J/\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH&¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH&¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010 \u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u0004H&¢\u0006\u0004\b \u0010!J'\u0010%\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#H&¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'H&¢\u0006\u0004\b)\u0010*J/\u0010.\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u0002H&¢\u0006\u0004\b.\u0010/J-\u00102\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00042\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH&¢\u0006\u0004\b2\u00103¨\u00064"}, d2 = {"Lyb/g$c;", "", "", "inFinished", "", "streamId", "LEb/f;", "source", "length", "Lza/G;", "c", "(ZILEb/f;I)V", "associatedStreamId", "", "Lyb/b;", "headerBlock", "a", "(ZIILjava/util/List;)V", "Lyb/a;", "errorCode", "j", "(ILyb/a;)V", "clearPrevious", "Lyb/l;", "settings", "f", "(ZLyb/l;)V", "e", "()V", "ack", "payload1", "payload2", "h", "(ZII)V", "lastGoodStreamId", "LEb/g;", "debugData", "g", "(ILyb/a;LEb/g;)V", "", "windowSizeIncrement", "b", "(IJ)V", "streamDependency", "weight", "exclusive", "i", "(IIIZ)V", "promisedStreamId", "requestHeaders", "d", "(IILjava/util/List;)V", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public interface c {
        void a(boolean inFinished, int streamId, int associatedStreamId, List<p076yb.b> headerBlock);

        void b(int streamId, long windowSizeIncrement);

        void c(boolean inFinished, int streamId, f source, int length) throws IOException;

        void d(int streamId, int promisedStreamId, List<p076yb.b> requestHeaders) throws IOException;

        void e();

        void f(boolean clearPrevious, l settings);

        void g(int lastGoodStreamId, a errorCode, Eb.g debugData);

        void h(boolean ack, int payload1, int payload2);

        void i(int streamId, int streamDependency, int weight, boolean exclusive);

        void j(int streamId, a errorCode);
    }

    static {
        Logger logger = Logger.getLogger(d.class.getName());
        C1346t.e(logger, "getLogger(Http2::class.java.name)");
        f = logger;
    }

    public g(f source, boolean z) {
        C1346t.f(source, "source");
        this.source = source;
        this.client = z;
        b bVar = new b(source);
        this.continuation = bVar;
        this.hpackReader = new yb.c.a(bVar, 4096, 0, 4, null);
    }

    private final List<p076yb.b> E(int length, int padding, int flags, int streamId) throws IOException {
        this.continuation.i(length);
        b bVar = this.continuation;
        bVar.k(bVar.getLeft());
        this.continuation.E(padding);
        this.continuation.h(flags);
        this.continuation.G(streamId);
        this.hpackReader.k();
        return this.hpackReader.e();
    }

    private final void G(c handler, int length, int flags, int streamId) throws IOException {
        if (streamId == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z = (flags & 1) != 0;
        int iD = (flags & 8) != 0 ? d.d(this.source.readByte(), 255) : 0;
        if ((flags & 32) != 0) {
            P(handler, streamId);
            length -= 5;
        }
        handler.a(z, streamId, -1, E(INSTANCE.b(length, flags, iD), iD, flags, streamId));
    }

    private final void O(c handler, int length, int flags, int streamId) throws IOException {
        if (length != 8) {
            throw new IOException(C1346t.n("TYPE_PING length != 8: ", Integer.valueOf(length)));
        }
        if (streamId != 0) {
            throw new IOException("TYPE_PING streamId != 0");
        }
        handler.h((flags & 1) != 0, this.source.readInt(), this.source.readInt());
    }

    private final void P(c handler, int streamId) throws IOException {
        int i = this.source.readInt();
        handler.i(streamId, i & Integer.MAX_VALUE, d.d(this.source.readByte(), 255) + 1, (Integer.MIN_VALUE & i) != 0);
    }

    private final void Q(c handler, int length, int flags, int streamId) throws IOException {
        if (length == 5) {
            if (streamId == 0) {
                throw new IOException("TYPE_PRIORITY streamId == 0");
            }
            P(handler, streamId);
        } else {
            throw new IOException("TYPE_PRIORITY length: " + length + " != 5");
        }
    }

    private final void R(c handler, int length, int flags, int streamId) throws IOException {
        if (streamId == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        int iD = (flags & 8) != 0 ? d.d(this.source.readByte(), 255) : 0;
        handler.d(streamId, this.source.readInt() & Integer.MAX_VALUE, E(INSTANCE.b(length - 4, flags, iD), iD, flags, streamId));
    }

    private final void T(c handler, int length, int flags, int streamId) throws IOException {
        if (length != 4) {
            throw new IOException("TYPE_RST_STREAM length: " + length + " != 4");
        }
        if (streamId == 0) {
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        }
        int i = this.source.readInt();
        a aVarA = a.INSTANCE.a(i);
        if (aVarA == null) {
            throw new IOException(C1346t.n("TYPE_RST_STREAM unexpected error code: ", Integer.valueOf(i)));
        }
        handler.j(streamId, aVarA);
    }

    private final void U(c handler, int length, int flags, int streamId) throws IOException {
        if (streamId != 0) {
            throw new IOException("TYPE_SETTINGS streamId != 0");
        }
        if ((flags & 1) != 0) {
            if (length != 0) {
                throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
            }
            handler.e();
            return;
        }
        if (length % 6 != 0) {
            throw new IOException(C1346t.n("TYPE_SETTINGS length % 6 != 0: ", Integer.valueOf(length)));
        }
        l lVar = new l();
        Pa.c cVarJ = Pa.f.j(Pa.f.k(0, length), 6);
        int first = cVarJ.getFirst();
        int last = cVarJ.getLast();
        int step = cVarJ.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                int i = first + step;
                int iE = d.e(this.source.readShort(), 65535);
                int i2 = this.source.readInt();
                if (iE != 2) {
                    if (iE == 3) {
                        iE = 4;
                    } else if (iE != 4) {
                        if (iE == 5 && (i2 < 16384 || i2 > 16777215)) {
                            throw new IOException(C1346t.n("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: ", Integer.valueOf(i2)));
                        }
                    } else {
                        if (i2 < 0) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                        }
                        iE = 7;
                    }
                } else if (i2 != 0 && i2 != 1) {
                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                }
                lVar.h(iE, i2);
                if (first != last) {
                    first = i;
                }
            }
        }
        handler.f(false, lVar);
    }

    private final void Y(c handler, int length, int flags, int streamId) throws IOException {
        if (length != 4) {
            throw new IOException(C1346t.n("TYPE_WINDOW_UPDATE length !=4: ", Integer.valueOf(length)));
        }
        long jF = d.f(this.source.readInt(), 2147483647L);
        if (jF == 0) {
            throw new IOException("windowSizeIncrement was 0");
        }
        handler.b(streamId, jF);
    }

    private final void i(c handler, int length, int flags, int streamId) throws IOException {
        if (streamId == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z = (flags & 1) != 0;
        if ((flags & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        int iD = (flags & 8) != 0 ? d.d(this.source.readByte(), 255) : 0;
        handler.c(z, streamId, this.source, INSTANCE.b(length, flags, iD));
        this.source.l(iD);
    }

    private final void k(c handler, int length, int flags, int streamId) throws IOException {
        if (length < 8) {
            throw new IOException(C1346t.n("TYPE_GOAWAY length < 8: ", Integer.valueOf(length)));
        }
        if (streamId != 0) {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
        int i = this.source.readInt();
        int i2 = this.source.readInt();
        int i3 = length - 8;
        a aVarA = a.INSTANCE.a(i2);
        if (aVarA == null) {
            throw new IOException(C1346t.n("TYPE_GOAWAY unexpected error code: ", Integer.valueOf(i2)));
        }
        Eb.g gVarI0 = Eb.g.e;
        if (i3 > 0) {
            gVarI0 = this.source.i0(i3);
        }
        handler.g(i, aVarA, gVarI0);
    }

    public final boolean c(boolean requireSettings, c handler) throws IOException {
        C1346t.f(handler, "handler");
        try {
            this.source.d0(9L);
            int iJ = d.J(this.source);
            if (iJ > 16384) {
                throw new IOException(C1346t.n("FRAME_SIZE_ERROR: ", Integer.valueOf(iJ)));
            }
            int iD = d.d(this.source.readByte(), 255);
            int iD2 = d.d(this.source.readByte(), 255);
            int i = this.source.readInt() & Integer.MAX_VALUE;
            Logger logger = f;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(d.a.c(true, i, iJ, iD, iD2));
            }
            if (requireSettings && iD != 4) {
                throw new IOException(C1346t.n("Expected a SETTINGS frame but was ", d.a.b(iD)));
            }
            switch (iD) {
                case WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY /* 0 */:
                    i(handler, iJ, iD2, i);
                    return true;
                case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                    G(handler, iJ, iD2, i);
                    return true;
                case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                    Q(handler, iJ, iD2, i);
                    return true;
                case 3:
                    T(handler, iJ, iD2, i);
                    return true;
                case 4:
                    U(handler, iJ, iD2, i);
                    return true;
                case 5:
                    R(handler, iJ, iD2, i);
                    return true;
                case 6:
                    O(handler, iJ, iD2, i);
                    return true;
                case 7:
                    k(handler, iJ, iD2, i);
                    return true;
                case 8:
                    Y(handler, iJ, iD2, i);
                    return true;
                default:
                    this.source.l(iJ);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.source.close();
    }

    public final void h(c handler) throws IOException {
        C1346t.f(handler, "handler");
        if (this.client) {
            if (!c(true, handler)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        f fVar = this.source;
        Eb.g gVar = d.CONNECTION_PREFACE;
        Eb.g gVarI0 = fVar.i0(gVar.x());
        Logger logger = f;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(d.t(C1346t.n("<< CONNECTION ", gVarI0.o()), new Object[0]));
        }
        if (!C1346t.a(gVar, gVarI0)) {
            throw new IOException(C1346t.n("Expected a connection header but was ", gVarI0.C()));
        }
    }

    /* JADX INFO: compiled from: Http2Reader.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0016\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001f\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\"\u0010#\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0017\u001a\u0004\b!\u0010\u0019\"\u0004\b\"\u0010\u001bR\"\u0010&\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0017\u001a\u0004\b\u0013\u0010\u0019\"\u0004\b%\u0010\u001bR\"\u0010*\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0017\u001a\u0004\b(\u0010\u0019\"\u0004\b)\u0010\u001b¨\u0006+"}, d2 = {"Lyb/g$b;", "LEb/A;", "LEb/f;", "source", "<init>", "(LEb/f;)V", "Lza/G;", "c", "()V", "LEb/d;", "sink", "", "byteCount", "read", "(LEb/d;J)J", "LEb/B;", "timeout", "()LEb/B;", "close", "a", "LEb/f;", "", "b", "I", "getLength", "()I", "k", "(I)V", "length", "getFlags", "h", "flags", "d", "getStreamId", "G", "streamId", "e", "i", "left", "f", "getPadding", "E", "padding", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements A {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final f source;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private int length;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private int flags;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private int streamId;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private int left;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private int padding;

        public b(f source) {
            C1346t.f(source, "source");
            this.source = source;
        }

        private final void c() throws IOException {
            int i = this.streamId;
            int iJ = d.J(this.source);
            this.left = iJ;
            this.length = iJ;
            int iD = d.d(this.source.readByte(), 255);
            this.flags = d.d(this.source.readByte(), 255);
            Companion companion = g.INSTANCE;
            if (companion.a().isLoggable(Level.FINE)) {
                companion.a().fine(d.a.c(true, this.streamId, this.length, iD, this.flags));
            }
            int i2 = this.source.readInt() & Integer.MAX_VALUE;
            this.streamId = i2;
            if (iD == 9) {
                if (i2 != i) {
                    throw new IOException("TYPE_CONTINUATION streamId changed");
                }
            } else {
                throw new IOException(iD + " != TYPE_CONTINUATION");
            }
        }

        public final void E(int i) {
            this.padding = i;
        }

        public final void G(int i) {
            this.streamId = i;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getLeft() {
            return this.left;
        }

        public final void h(int i) {
            this.flags = i;
        }

        public final void i(int i) {
            this.left = i;
        }

        public final void k(int i) {
            this.length = i;
        }

        @Override // Eb.A
        public long read(C0325d sink, long byteCount) throws IOException {
            C1346t.f(sink, "sink");
            while (true) {
                int i = this.left;
                if (i != 0) {
                    long j = this.source.read(sink, Math.min(byteCount, i));
                    if (j == -1) {
                        return -1L;
                    }
                    this.left -= (int) j;
                    return j;
                }
                this.source.l(this.padding);
                this.padding = 0;
                if ((this.flags & 4) != 0) {
                    return -1L;
                }
                c();
            }
        }

        @Override // Eb.A
        /* JADX INFO: renamed from: timeout */
        public B getTimeout() {
            return this.source.getTimeout();
        }

        @Override // Eb.A, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }
    }
}
