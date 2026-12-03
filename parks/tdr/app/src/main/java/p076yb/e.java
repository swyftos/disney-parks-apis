package p076yb;

import Eb.C0325d;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import okhttp3.internal.http2.ConnectionShutdownException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.M;
import p032kotlin.jvm.internal.N;
import p079za.G;

/* JADX INFO: compiled from: Http2Connection.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0005\u0018\u0000 Ã\u00012\u00020\u0001:\u0004V\\bhB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0018\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0019\u0010\u0017J\u0017\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001e\u001a\u00020\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010\"\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u000b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0000¢\u0006\u0004\b\"\u0010#J/\u0010'\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010&\u001a\u00020\u001a¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)H\u0000¢\u0006\u0004\b+\u0010,J\u001f\u0010.\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010-\u001a\u00020)H\u0000¢\u0006\u0004\b.\u0010,J\u001f\u00100\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u001aH\u0000¢\u0006\u0004\b0\u00101J%\u00105\u001a\u00020\u00122\u0006\u00102\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u0006¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u0012¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\u00020\u00122\u0006\u0010-\u001a\u00020)¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0012H\u0016¢\u0006\u0004\b;\u00108J)\u0010?\u001a\u00020\u00122\u0006\u0010<\u001a\u00020)2\u0006\u0010=\u001a\u00020)2\b\u0010>\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b?\u0010@J#\u0010D\u001a\u00020\u00122\b\b\u0002\u0010A\u001a\u00020\u000b2\b\b\u0002\u0010C\u001a\u00020BH\u0007¢\u0006\u0004\bD\u0010EJ\u0015\u0010G\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u001a¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u0012H\u0000¢\u0006\u0004\bI\u00108J\u0017\u0010J\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0006H\u0000¢\u0006\u0004\bJ\u0010KJ%\u0010L\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0000¢\u0006\u0004\bL\u0010MJ-\u0010O\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010N\u001a\u00020\u000bH\u0000¢\u0006\u0004\bO\u0010PJ/\u0010S\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010R\u001a\u00020Q2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010N\u001a\u00020\u000bH\u0000¢\u0006\u0004\bS\u0010TJ\u001f\u0010U\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)H\u0000¢\u0006\u0004\bU\u0010,R\u001a\u0010Z\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u001a\u0010`\u001a\u00020[8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R&\u0010f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u001a\u0010l\u001a\u00020g8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\"\u0010r\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\"\u0010v\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bs\u0010m\u001a\u0004\bt\u0010o\"\u0004\bu\u0010qR\u0016\u0010x\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010WR\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010zR\u0014\u0010~\u001a\u00020{8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010}R\u0015\u0010\u0080\u0001\u001a\u00020{8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u007f\u0010}R\u0016\u0010\u0082\u0001\u001a\u00020{8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010}R\u0018\u0010\u0086\u0001\u001a\u00030\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0019\u0010\u0089\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0019\u0010\u008b\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u0088\u0001R\u0019\u0010\u008d\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u0088\u0001R\u0019\u0010\u008f\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u0088\u0001R\u0019\u0010\u0091\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0088\u0001R\u0019\u0010\u0093\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0088\u0001R\u001d\u0010\u0099\u0001\u001a\u00030\u0094\u00018\u0006¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R*\u0010\u009e\u0001\u001a\u00030\u0094\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u0096\u0001\u001a\u0006\b\u009b\u0001\u0010\u0098\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001R*\u0010£\u0001\u001a\u00020\u001a2\u0007\u0010\u009f\u0001\u001a\u00020\u001a8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b \u0001\u0010\u0088\u0001\u001a\u0006\b¡\u0001\u0010¢\u0001R*\u0010¦\u0001\u001a\u00020\u001a2\u0007\u0010\u009f\u0001\u001a\u00020\u001a8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b¤\u0001\u0010\u0088\u0001\u001a\u0006\b¥\u0001\u0010¢\u0001R*\u0010©\u0001\u001a\u00020\u001a2\u0007\u0010\u009f\u0001\u001a\u00020\u001a8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b§\u0001\u0010\u0088\u0001\u001a\u0006\b¨\u0001\u0010¢\u0001R*\u0010¬\u0001\u001a\u00020\u001a2\u0007\u0010\u009f\u0001\u001a\u00020\u001a8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\bª\u0001\u0010\u0088\u0001\u001a\u0006\b«\u0001\u0010¢\u0001R \u0010²\u0001\u001a\u00030\u00ad\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001R\u001d\u0010¸\u0001\u001a\u00030³\u00018\u0006¢\u0006\u0010\n\u0006\b´\u0001\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001R!\u0010¾\u0001\u001a\u00070¹\u0001R\u00020\u00008\u0006¢\u0006\u0010\n\u0006\bº\u0001\u0010»\u0001\u001a\u0006\b¼\u0001\u0010½\u0001R\u001e\u0010Â\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060¿\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001¨\u0006Ä\u0001"}, d2 = {"Lyb/e;", "Ljava/io/Closeable;", "Lyb/e$a;", "builder", "<init>", "(Lyb/e$a;)V", "", "associatedStreamId", "", "Lyb/b;", "requestHeaders", "", "out", "Lyb/h;", "e1", "(ILjava/util/List;Z)Lyb/h;", "Ljava/io/IOException;", "e", "Lza/G;", "E0", "(Ljava/io/IOException;)V", "id", "Y0", "(I)Lyb/h;", "streamId", "l1", "", "read", "t1", "(J)V", "f1", "(Ljava/util/List;Z)Lyb/h;", "outFinished", "alternating", "v1", "(IZLjava/util/List;)V", "LEb/d;", "buffer", "byteCount", "u1", "(IZLEb/d;J)V", "Lyb/a;", "errorCode", "y1", "(ILyb/a;)V", "statusCode", "x1", "unacknowledgedBytesRead", "z1", "(IJ)V", "reply", "payload1", "payload2", "w1", "(ZII)V", "flush", "()V", "q1", "(Lyb/a;)V", "close", "connectionCode", "streamCode", "cause", "w0", "(Lyb/a;Lyb/a;Ljava/io/IOException;)V", "sendConnectionPreface", "Lub/e;", "taskRunner", "r1", "(ZLub/e;)V", "nowNs", "d1", "(J)Z", "m1", "k1", "(I)Z", "i1", "(ILjava/util/List;)V", "inFinished", "h1", "(ILjava/util/List;Z)V", "LEb/f;", "source", "g1", "(ILEb/f;IZ)V", "j1", "a", "Z", "F0", "()Z", "client", "Lyb/e$c;", "b", "Lyb/e$c;", "N0", "()Lyb/e$c;", "listener", "", "c", "Ljava/util/Map;", "Z0", "()Ljava/util/Map;", "streams", "", "d", "Ljava/lang/String;", "K0", "()Ljava/lang/String;", "connectionName", "I", "L0", "()I", "n1", "(I)V", "lastGoodStreamId", "f", "U0", "o1", "nextStreamId", "g", "isShutdown", "h", "Lub/e;", "Lub/d;", "i", "Lub/d;", "writerQueue", "j", "pushQueue", "k", "settingsListenerQueue", "Lyb/k;", "l", "Lyb/k;", "pushObserver", "m", "J", "intervalPingsSent", "n", "intervalPongsReceived", "o", "degradedPingsSent", "p", "degradedPongsReceived", "q", "awaitPongsReceived", "r", "degradedPongDeadlineNs", "Lyb/l;", "s", "Lyb/l;", "V0", "()Lyb/l;", "okHttpSettings", "t", "W0", "p1", "(Lyb/l;)V", "peerSettings", "<set-?>", "u", "getReadBytesTotal", "()J", "readBytesTotal", "v", "getReadBytesAcknowledged", "readBytesAcknowledged", "w", "b1", "writeBytesTotal", "x", "a1", "writeBytesMaximum", "Ljava/net/Socket;", "y", "Ljava/net/Socket;", "X0", "()Ljava/net/Socket;", "socket", "Lyb/i;", "z", "Lyb/i;", "c1", "()Lyb/i;", "writer", "Lyb/e$d;", "A", "Lyb/e$d;", "getReaderRunnable", "()Lyb/e$d;", "readerRunnable", "", "B", "Ljava/util/Set;", "currentPushRequests", "C", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class e implements Closeable {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final p076yb.l D;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final d readerRunnable;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final Set<Integer> currentPushRequests;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean client;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final c listener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Map<Integer, p076yb.h> streams;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String connectionName;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private int lastGoodStreamId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int nextStreamId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean isShutdown;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final p062ub.e taskRunner;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final p062ub.d writerQueue;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final p062ub.d pushQueue;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final p062ub.d settingsListenerQueue;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final p076yb.k pushObserver;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private long intervalPingsSent;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private long intervalPongsReceived;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private long degradedPingsSent;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private long degradedPongsReceived;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private long awaitPongsReceived;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private long degradedPongDeadlineNs;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final p076yb.l okHttpSettings;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private p076yb.l peerSettings;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private long readBytesTotal;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private long readBytesAcknowledged;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private long writeBytesTotal;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private long writeBytesMaximum;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final Socket socket;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final p076yb.i writer;

    /* JADX INFO: compiled from: Http2Connection.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J5\u0010\u0010\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0003\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\"\u001a\u0004\b#\u0010$R\"\u0010\t\u001a\u00020\b8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00100\u001a\u00020\n8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b%\u0010-\"\u0004\b.\u0010/R\"\u0010\r\u001a\u00020\f8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010\u000f\u001a\u00020\u000e8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010\u0013\u001a\u00020\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b9\u0010=\u001a\u0004\b+\u0010>\"\u0004\b?\u0010@R\"\u0010F\u001a\u00020A8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b'\u0010B\u001a\u0004\b7\u0010C\"\u0004\bD\u0010ER\"\u0010\u0017\u001a\u00020\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b3\u0010G\u001a\u0004\b1\u0010H\"\u0004\bI\u0010J¨\u0006K"}, d2 = {"Lyb/e$a;", "", "", "client", "Lub/e;", "taskRunner", "<init>", "(ZLub/e;)V", "Ljava/net/Socket;", "socket", "", "peerName", "LEb/f;", "source", "LEb/e;", "sink", "s", "(Ljava/net/Socket;Ljava/lang/String;LEb/f;LEb/e;)Lyb/e$a;", "Lyb/e$c;", "listener", "k", "(Lyb/e$c;)Lyb/e$a;", "", "pingIntervalMillis", "l", "(I)Lyb/e$a;", "Lyb/e;", "a", "()Lyb/e;", "Z", "b", "()Z", "setClient$okhttp", "(Z)V", "Lub/e;", "j", "()Lub/e;", "c", "Ljava/net/Socket;", "h", "()Ljava/net/Socket;", "q", "(Ljava/net/Socket;)V", "d", "Ljava/lang/String;", "()Ljava/lang/String;", "m", "(Ljava/lang/String;)V", "connectionName", "e", "LEb/f;", "i", "()LEb/f;", "r", "(LEb/f;)V", "f", "LEb/e;", "g", "()LEb/e;", "p", "(LEb/e;)V", "Lyb/e$c;", "()Lyb/e$c;", "n", "(Lyb/e$c;)V", "Lyb/k;", "Lyb/k;", "()Lyb/k;", "setPushObserver$okhttp", "(Lyb/k;)V", "pushObserver", "I", "()I", "o", "(I)V", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private boolean client;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final p062ub.e taskRunner;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public Socket socket;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public String connectionName;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public Eb.f source;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public Eb.e sink;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private c listener;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private p076yb.k pushObserver;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private int pingIntervalMillis;

        public a(boolean z, p062ub.e taskRunner) {
            C1346t.f(taskRunner, "taskRunner");
            this.client = z;
            this.taskRunner = taskRunner;
            this.listener = c.b;
            this.pushObserver = p076yb.k.b;
        }

        public final e a() {
            return new e(this);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getClient() {
            return this.client;
        }

        public final String c() {
            String str = this.connectionName;
            if (str != null) {
                return str;
            }
            C1346t.w("connectionName");
            return null;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final c getListener() {
            return this.listener;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getPingIntervalMillis() {
            return this.pingIntervalMillis;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final p076yb.k getPushObserver() {
            return this.pushObserver;
        }

        public final Eb.e g() {
            Eb.e eVar = this.sink;
            if (eVar != null) {
                return eVar;
            }
            C1346t.w("sink");
            return null;
        }

        public final Socket h() {
            Socket socket = this.socket;
            if (socket != null) {
                return socket;
            }
            C1346t.w("socket");
            return null;
        }

        public final Eb.f i() {
            Eb.f fVar = this.source;
            if (fVar != null) {
                return fVar;
            }
            C1346t.w("source");
            return null;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final p062ub.e getTaskRunner() {
            return this.taskRunner;
        }

        public final a k(c listener) {
            C1346t.f(listener, "listener");
            n(listener);
            return this;
        }

        public final a l(int pingIntervalMillis) {
            o(pingIntervalMillis);
            return this;
        }

        public final void m(String str) {
            C1346t.f(str, "<set-?>");
            this.connectionName = str;
        }

        public final void n(c cVar) {
            C1346t.f(cVar, "<set-?>");
            this.listener = cVar;
        }

        public final void o(int i) {
            this.pingIntervalMillis = i;
        }

        public final void p(Eb.e eVar) {
            C1346t.f(eVar, "<set-?>");
            this.sink = eVar;
        }

        public final void q(Socket socket) {
            C1346t.f(socket, "<set-?>");
            this.socket = socket;
        }

        public final void r(Eb.f fVar) {
            C1346t.f(fVar, "<set-?>");
            this.source = fVar;
        }

        public final a s(Socket socket, String peerName, Eb.f source, Eb.e sink) throws IOException {
            String strN;
            C1346t.f(socket, "socket");
            C1346t.f(peerName, "peerName");
            C1346t.f(source, "source");
            C1346t.f(sink, "sink");
            q(socket);
            if (getClient()) {
                strN = p053rb.d.i + ' ' + peerName;
            } else {
                strN = C1346t.n("MockWebServer ", peerName);
            }
            m(strN);
            r(source);
            p(sink);
            return this;
        }
    }

    /* JADX INFO: renamed from: yb.e$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Http2Connection.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lyb/e$b;", "", "<init>", "()V", "Lyb/l;", "DEFAULT_SETTINGS", "Lyb/l;", "a", "()Lyb/l;", "", "AWAIT_PING", "I", "DEGRADED_PING", "DEGRADED_PONG_TIMEOUT_NS", "INTERVAL_PING", "OKHTTP_CLIENT_WINDOW_SIZE", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final p076yb.l a() {
            return e.D;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Http2Connection.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 \u000f2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lyb/e$c;", "", "<init>", "()V", "Lyb/h;", "stream", "Lza/G;", "c", "(Lyb/h;)V", "Lyb/e;", "connection", "Lyb/l;", "settings", "b", "(Lyb/e;Lyb/l;)V", "a", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static abstract class c {
        public static final c b = new a();

        /* JADX INFO: compiled from: Http2Connection.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"yb/e$c$a", "Lyb/e$c;", "Lyb/h;", "stream", "Lza/G;", "c", "(Lyb/h;)V", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a extends c {
            a() {
            }

            @Override // yb.e.c
            public void c(p076yb.h stream) throws IOException {
                C1346t.f(stream, "stream");
                stream.d(p076yb.a.REFUSED_STREAM, null);
            }
        }

        public void b(e connection, p076yb.l settings) {
            C1346t.f(connection, "connection");
            C1346t.f(settings, "settings");
        }

        public abstract void c(p076yb.h stream) throws IOException;
    }

    /* JADX INFO: renamed from: yb.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ub/c", "Lub/a;", "", "f", "()J", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0223e extends p062ub.a {
        final /* synthetic */ String e;
        final /* synthetic */ boolean f;
        final /* synthetic */ e g;
        final /* synthetic */ int h;
        final /* synthetic */ C0325d i;
        final /* synthetic */ int j;
        final /* synthetic */ boolean k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0223e(String str, boolean z, e eVar, int i, C0325d c0325d, int i2, boolean z2) {
            super(str, z);
            this.e = str;
            this.f = z;
            this.g = eVar;
            this.h = i;
            this.i = c0325d;
            this.j = i2;
            this.k = z2;
        }

        @Override // p062ub.a
        public long f() {
            try {
                boolean zA = this.g.pushObserver.a(this.h, this.i, this.j, this.k);
                if (zA) {
                    this.g.getWriter().R(this.h, p076yb.a.CANCEL);
                }
                if (!zA && !this.k) {
                    return -1L;
                }
                synchronized (this.g) {
                    this.g.currentPushRequests.remove(Integer.valueOf(this.h));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ub/c", "Lub/a;", "", "f", "()J", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f extends p062ub.a {
        final /* synthetic */ String e;
        final /* synthetic */ boolean f;
        final /* synthetic */ e g;
        final /* synthetic */ int h;
        final /* synthetic */ List i;
        final /* synthetic */ boolean j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, boolean z, e eVar, int i, List list, boolean z2) {
            super(str, z);
            this.e = str;
            this.f = z;
            this.g = eVar;
            this.h = i;
            this.i = list;
            this.j = z2;
        }

        @Override // p062ub.a
        public long f() {
            boolean zD = this.g.pushObserver.d(this.h, this.i, this.j);
            if (zD) {
                try {
                    this.g.getWriter().R(this.h, p076yb.a.CANCEL);
                } catch (IOException unused) {
                    return -1L;
                }
            }
            if (!zD && !this.j) {
                return -1L;
            }
            synchronized (this.g) {
                this.g.currentPushRequests.remove(Integer.valueOf(this.h));
            }
            return -1L;
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ub/c", "Lub/a;", "", "f", "()J", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class g extends p062ub.a {
        final /* synthetic */ String e;
        final /* synthetic */ boolean f;
        final /* synthetic */ e g;
        final /* synthetic */ int h;
        final /* synthetic */ List i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, boolean z, e eVar, int i, List list) {
            super(str, z);
            this.e = str;
            this.f = z;
            this.g = eVar;
            this.h = i;
            this.i = list;
        }

        @Override // p062ub.a
        public long f() {
            if (!this.g.pushObserver.c(this.h, this.i)) {
                return -1L;
            }
            try {
                this.g.getWriter().R(this.h, p076yb.a.CANCEL);
                synchronized (this.g) {
                    this.g.currentPushRequests.remove(Integer.valueOf(this.h));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ub/c", "Lub/a;", "", "f", "()J", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class h extends p062ub.a {
        final /* synthetic */ String e;
        final /* synthetic */ boolean f;
        final /* synthetic */ e g;
        final /* synthetic */ int h;
        final /* synthetic */ p076yb.a i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, boolean z, e eVar, int i, p076yb.a aVar) {
            super(str, z);
            this.e = str;
            this.f = z;
            this.g = eVar;
            this.h = i;
            this.i = aVar;
        }

        @Override // p062ub.a
        public long f() {
            this.g.pushObserver.b(this.h, this.i);
            synchronized (this.g) {
                this.g.currentPushRequests.remove(Integer.valueOf(this.h));
                G g = G.a;
            }
            return -1L;
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ub/c", "Lub/a;", "", "f", "()J", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class i extends p062ub.a {
        final /* synthetic */ String e;
        final /* synthetic */ boolean f;
        final /* synthetic */ e g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, boolean z, e eVar) {
            super(str, z);
            this.e = str;
            this.f = z;
            this.g = eVar;
        }

        @Override // p062ub.a
        public long f() {
            this.g.w1(false, 2, 0);
            return -1L;
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"yb/e$j", "Lub/a;", "", "f", "()J", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class j extends p062ub.a {
        final /* synthetic */ String e;
        final /* synthetic */ e f;
        final /* synthetic */ long g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, e eVar, long j) {
            super(str, false, 2, null);
            this.e = str;
            this.f = eVar;
            this.g = j;
        }

        @Override // p062ub.a
        public long f() {
            boolean z;
            synchronized (this.f) {
                if (this.f.intervalPongsReceived < this.f.intervalPingsSent) {
                    z = true;
                } else {
                    this.f.intervalPingsSent++;
                    z = false;
                }
            }
            if (z) {
                this.f.E0(null);
                return -1L;
            }
            this.f.w1(false, 1, 0);
            return this.g;
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ub/c", "Lub/a;", "", "f", "()J", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class k extends p062ub.a {
        final /* synthetic */ String e;
        final /* synthetic */ boolean f;
        final /* synthetic */ e g;
        final /* synthetic */ int h;
        final /* synthetic */ p076yb.a i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, boolean z, e eVar, int i, p076yb.a aVar) {
            super(str, z);
            this.e = str;
            this.f = z;
            this.g = eVar;
            this.h = i;
            this.i = aVar;
        }

        @Override // p062ub.a
        public long f() {
            try {
                this.g.x1(this.h, this.i);
                return -1L;
            } catch (IOException e) {
                this.g.E0(e);
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ub/c", "Lub/a;", "", "f", "()J", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class l extends p062ub.a {
        final /* synthetic */ String e;
        final /* synthetic */ boolean f;
        final /* synthetic */ e g;
        final /* synthetic */ int h;
        final /* synthetic */ long i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, boolean z, e eVar, int i, long j) {
            super(str, z);
            this.e = str;
            this.f = z;
            this.g = eVar;
            this.h = i;
            this.i = j;
        }

        @Override // p062ub.a
        public long f() {
            try {
                this.g.getWriter().U(this.h, this.i);
                return -1L;
            } catch (IOException e) {
                this.g.E0(e);
                return -1L;
            }
        }
    }

    static {
        p076yb.l lVar = new p076yb.l();
        lVar.h(7, 65535);
        lVar.h(5, 16384);
        D = lVar;
    }

    public e(a builder) {
        C1346t.f(builder, "builder");
        boolean client = builder.getClient();
        this.client = client;
        this.listener = builder.getListener();
        this.streams = new LinkedHashMap();
        String strC = builder.c();
        this.connectionName = strC;
        this.nextStreamId = builder.getClient() ? 3 : 2;
        p062ub.e taskRunner = builder.getTaskRunner();
        this.taskRunner = taskRunner;
        p062ub.d dVarI = taskRunner.i();
        this.writerQueue = dVarI;
        this.pushQueue = taskRunner.i();
        this.settingsListenerQueue = taskRunner.i();
        this.pushObserver = builder.getPushObserver();
        p076yb.l lVar = new p076yb.l();
        if (builder.getClient()) {
            lVar.h(7, 16777216);
        }
        this.okHttpSettings = lVar;
        p076yb.l lVar2 = D;
        this.peerSettings = lVar2;
        this.writeBytesMaximum = lVar2.c();
        this.socket = builder.h();
        this.writer = new p076yb.i(builder.g(), client);
        this.readerRunnable = new d(this, new p076yb.g(builder.i(), client));
        this.currentPushRequests = new LinkedHashSet();
        if (builder.getPingIntervalMillis() != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(builder.getPingIntervalMillis());
            dVarI.i(new j(C1346t.n(strC, " ping"), this, nanos), nanos);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E0(IOException e) {
        p076yb.a aVar = p076yb.a.PROTOCOL_ERROR;
        w0(aVar, aVar, e);
    }

    private final p076yb.h e1(int associatedStreamId, List<b> requestHeaders, boolean out) throws IOException {
        Throwable th;
        p076yb.h hVar;
        boolean z = true;
        boolean z2 = !out;
        synchronized (this.writer) {
            try {
                synchronized (this) {
                    try {
                        if (getNextStreamId() > 1073741823) {
                            try {
                                q1(p076yb.a.REFUSED_STREAM);
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        try {
                            if (this.isShutdown) {
                                throw new ConnectionShutdownException();
                            }
                            int nextStreamId = getNextStreamId();
                            o1(getNextStreamId() + 2);
                            hVar = new p076yb.h(nextStreamId, this, z2, false, null);
                            if (out && getWriteBytesTotal() < getWriteBytesMaximum() && hVar.getWriteBytesTotal() < hVar.getWriteBytesMaximum()) {
                                z = false;
                            }
                            if (hVar.u()) {
                                Z0().put(Integer.valueOf(nextStreamId), hVar);
                            }
                            G g2 = G.a;
                            if (associatedStreamId == 0) {
                                getWriter().G(z2, nextStreamId, requestHeaders);
                            } else {
                                if (getClient()) {
                                    throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                                }
                                getWriter().Q(associatedStreamId, nextStreamId, requestHeaders);
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                    th = th;
                    throw th;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
        if (z) {
            this.writer.flush();
        }
        return hVar;
    }

    public static /* synthetic */ void s1(e eVar, boolean z, p062ub.e eVar2, int i2, Object obj) throws IOException {
        if ((i2 & 1) != 0) {
            z = true;
        }
        if ((i2 & 2) != 0) {
            eVar2 = p062ub.e.i;
        }
        eVar.r1(z, eVar2);
    }

    /* JADX INFO: renamed from: F0, reason: from getter */
    public final boolean getClient() {
        return this.client;
    }

    /* JADX INFO: renamed from: K0, reason: from getter */
    public final String getConnectionName() {
        return this.connectionName;
    }

    /* JADX INFO: renamed from: L0, reason: from getter */
    public final int getLastGoodStreamId() {
        return this.lastGoodStreamId;
    }

    /* JADX INFO: renamed from: N0, reason: from getter */
    public final c getListener() {
        return this.listener;
    }

    /* JADX INFO: renamed from: U0, reason: from getter */
    public final int getNextStreamId() {
        return this.nextStreamId;
    }

    /* JADX INFO: renamed from: V0, reason: from getter */
    public final p076yb.l getOkHttpSettings() {
        return this.okHttpSettings;
    }

    /* JADX INFO: renamed from: W0, reason: from getter */
    public final p076yb.l getPeerSettings() {
        return this.peerSettings;
    }

    /* JADX INFO: renamed from: X0, reason: from getter */
    public final Socket getSocket() {
        return this.socket;
    }

    public final synchronized p076yb.h Y0(int id) {
        return this.streams.get(Integer.valueOf(id));
    }

    public final Map<Integer, p076yb.h> Z0() {
        return this.streams;
    }

    /* JADX INFO: renamed from: a1, reason: from getter */
    public final long getWriteBytesMaximum() {
        return this.writeBytesMaximum;
    }

    /* JADX INFO: renamed from: b1, reason: from getter */
    public final long getWriteBytesTotal() {
        return this.writeBytesTotal;
    }

    /* JADX INFO: renamed from: c1, reason: from getter */
    public final p076yb.i getWriter() {
        return this.writer;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        w0(p076yb.a.NO_ERROR, p076yb.a.CANCEL, null);
    }

    public final synchronized boolean d1(long nowNs) {
        if (this.isShutdown) {
            return false;
        }
        return this.degradedPongsReceived >= this.degradedPingsSent || nowNs < this.degradedPongDeadlineNs;
    }

    public final p076yb.h f1(List<b> requestHeaders, boolean out) throws IOException {
        C1346t.f(requestHeaders, "requestHeaders");
        return e1(0, requestHeaders, out);
    }

    public final void flush() throws IOException {
        this.writer.flush();
    }

    public final void g1(int streamId, Eb.f source, int byteCount, boolean inFinished) throws IOException {
        C1346t.f(source, "source");
        C0325d c0325d = new C0325d();
        long j2 = byteCount;
        source.d0(j2);
        source.read(c0325d, j2);
        this.pushQueue.i(new C0223e(this.connectionName + '[' + streamId + "] onData", true, this, streamId, c0325d, byteCount, inFinished), 0L);
    }

    public final void h1(int streamId, List<b> requestHeaders, boolean inFinished) {
        C1346t.f(requestHeaders, "requestHeaders");
        this.pushQueue.i(new f(this.connectionName + '[' + streamId + "] onHeaders", true, this, streamId, requestHeaders, inFinished), 0L);
    }

    public final void i1(int streamId, List<b> requestHeaders) throws Throwable {
        Throwable th;
        C1346t.f(requestHeaders, "requestHeaders");
        synchronized (this) {
            try {
                if (!this.currentPushRequests.contains(Integer.valueOf(streamId))) {
                    this.currentPushRequests.add(Integer.valueOf(streamId));
                    this.pushQueue.i(new g(this.connectionName + '[' + streamId + "] onRequest", true, this, streamId, requestHeaders), 0L);
                    return;
                }
                try {
                    y1(streamId, p076yb.a.PROTOCOL_ERROR);
                    return;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
            throw th;
        }
    }

    public final void j1(int streamId, p076yb.a errorCode) {
        C1346t.f(errorCode, "errorCode");
        this.pushQueue.i(new h(this.connectionName + '[' + streamId + "] onReset", true, this, streamId, errorCode), 0L);
    }

    public final boolean k1(int streamId) {
        return streamId != 0 && (streamId & 1) == 0;
    }

    public final synchronized p076yb.h l1(int streamId) {
        p076yb.h hVarRemove;
        hVarRemove = this.streams.remove(Integer.valueOf(streamId));
        notifyAll();
        return hVarRemove;
    }

    public final void m1() {
        synchronized (this) {
            long j2 = this.degradedPongsReceived;
            long j3 = this.degradedPingsSent;
            if (j2 < j3) {
                return;
            }
            this.degradedPingsSent = j3 + 1;
            this.degradedPongDeadlineNs = System.nanoTime() + ((long) 1000000000);
            G g2 = G.a;
            this.writerQueue.i(new i(C1346t.n(this.connectionName, " ping"), true, this), 0L);
        }
    }

    public final void n1(int i2) {
        this.lastGoodStreamId = i2;
    }

    public final void o1(int i2) {
        this.nextStreamId = i2;
    }

    public final void p1(p076yb.l lVar) {
        C1346t.f(lVar, "<set-?>");
        this.peerSettings = lVar;
    }

    public final void q1(p076yb.a statusCode) throws IOException {
        C1346t.f(statusCode, "statusCode");
        synchronized (this.writer) {
            M m = new M();
            synchronized (this) {
                if (this.isShutdown) {
                    return;
                }
                this.isShutdown = true;
                m.a = getLastGoodStreamId();
                G g2 = G.a;
                getWriter().E(m.a, statusCode, p053rb.d.a);
            }
        }
    }

    public final void r1(boolean sendConnectionPreface, p062ub.e taskRunner) throws IOException {
        C1346t.f(taskRunner, "taskRunner");
        if (sendConnectionPreface) {
            this.writer.c();
            this.writer.T(this.okHttpSettings);
            int iC = this.okHttpSettings.c();
            if (iC != 65535) {
                this.writer.U(0, iC - 65535);
            }
        }
        taskRunner.i().i(new p062ub.c(this.connectionName, true, this.readerRunnable), 0L);
    }

    public final synchronized void t1(long read) {
        long j2 = this.readBytesTotal + read;
        this.readBytesTotal = j2;
        long j3 = j2 - this.readBytesAcknowledged;
        if (j3 >= this.okHttpSettings.c() / 2) {
            z1(0, j3);
            this.readBytesAcknowledged += j3;
        }
    }

    public final void u1(int streamId, boolean outFinished, C0325d buffer, long byteCount) throws IOException {
        int iMin;
        long j2;
        if (byteCount == 0) {
            this.writer.h(outFinished, streamId, buffer, 0);
            return;
        }
        while (byteCount > 0) {
            synchronized (this) {
                while (getWriteBytesTotal() >= getWriteBytesMaximum()) {
                    try {
                        try {
                            if (!Z0().containsKey(Integer.valueOf(streamId))) {
                                throw new IOException("stream closed");
                            }
                            wait();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                iMin = Math.min((int) Math.min(byteCount, getWriteBytesMaximum() - getWriteBytesTotal()), getWriter().getMaxFrameSize());
                j2 = iMin;
                this.writeBytesTotal = getWriteBytesTotal() + j2;
                G g2 = G.a;
            }
            byteCount -= j2;
            this.writer.h(outFinished && byteCount == 0, streamId, buffer, iMin);
        }
    }

    public final void v1(int streamId, boolean outFinished, List<b> alternating) throws IOException {
        C1346t.f(alternating, "alternating");
        this.writer.G(outFinished, streamId, alternating);
    }

    public final void w0(p076yb.a connectionCode, p076yb.a streamCode, IOException cause) {
        int i2;
        Object[] array;
        C1346t.f(connectionCode, "connectionCode");
        C1346t.f(streamCode, "streamCode");
        if (p053rb.d.h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        try {
            q1(connectionCode);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (Z0().isEmpty()) {
                    array = null;
                } else {
                    array = Z0().values().toArray(new p076yb.h[0]);
                    if (array == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                    }
                    Z0().clear();
                }
                G g2 = G.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        p076yb.h[] hVarArr = (p076yb.h[]) array;
        if (hVarArr != null) {
            for (p076yb.h hVar : hVarArr) {
                try {
                    hVar.d(streamCode, cause);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            getWriter().close();
        } catch (IOException unused3) {
        }
        try {
            getSocket().close();
        } catch (IOException unused4) {
        }
        this.writerQueue.o();
        this.pushQueue.o();
        this.settingsListenerQueue.o();
    }

    public final void w1(boolean reply, int payload1, int payload2) {
        try {
            this.writer.P(reply, payload1, payload2);
        } catch (IOException e) {
            E0(e);
        }
    }

    public final void x1(int streamId, p076yb.a statusCode) throws IOException {
        C1346t.f(statusCode, "statusCode");
        this.writer.R(streamId, statusCode);
    }

    public final void y1(int streamId, p076yb.a errorCode) {
        C1346t.f(errorCode, "errorCode");
        this.writerQueue.i(new k(this.connectionName + '[' + streamId + "] writeSynReset", true, this, streamId, errorCode), 0L);
    }

    public final void z1(int streamId, long unacknowledgedBytesRead) {
        this.writerQueue.i(new l(this.connectionName + '[' + streamId + "] windowUpdate", true, this, streamId, unacknowledgedBytesRead), 0L);
    }

    /* JADX INFO: compiled from: Http2Connection.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0010\b\u0086\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\u0003H\u0016¢\u0006\u0004\b#\u0010\tJ'\u0010'\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\n2\u0006\u0010%\u001a\u00020\f2\u0006\u0010&\u001a\u00020\fH\u0016¢\u0006\u0004\b'\u0010(J'\u0010,\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J/\u00105\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\f2\u0006\u00104\u001a\u00020\nH\u0016¢\u0006\u0004\b5\u00106J-\u00109\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u00107\u001a\u00020\f2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b9\u0010:R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010;\u001a\u0004\b<\u0010=¨\u0006>"}, d2 = {"Lyb/e$d;", "Lyb/g$c;", "Lkotlin/Function0;", "Lza/G;", "Lyb/g;", "reader", "<init>", "(Lyb/e;Lyb/g;)V", "l", "()V", "", "inFinished", "", "streamId", "LEb/f;", "source", "length", "c", "(ZILEb/f;I)V", "associatedStreamId", "", "Lyb/b;", "headerBlock", "a", "(ZIILjava/util/List;)V", "Lyb/a;", "errorCode", "j", "(ILyb/a;)V", "clearPrevious", "Lyb/l;", "settings", "f", "(ZLyb/l;)V", "k", "e", "ack", "payload1", "payload2", "h", "(ZII)V", "lastGoodStreamId", "LEb/g;", "debugData", "g", "(ILyb/a;LEb/g;)V", "", "windowSizeIncrement", "b", "(IJ)V", "streamDependency", "weight", "exclusive", "i", "(IIIZ)V", "promisedStreamId", "requestHeaders", "d", "(IILjava/util/List;)V", "Lyb/g;", "getReader$okhttp", "()Lyb/g;", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class d implements yb.g.c, Ka.a<G> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final p076yb.g reader;
        final /* synthetic */ e b;

        /* JADX INFO: compiled from: TaskQueue.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ub/c", "Lub/a;", "", "f", "()J", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a extends p062ub.a {
            final /* synthetic */ String e;
            final /* synthetic */ boolean f;
            final /* synthetic */ e g;
            final /* synthetic */ N h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, boolean z, e eVar, N n) {
                super(str, z);
                this.e = str;
                this.f = z;
                this.g = eVar;
                this.h = n;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p062ub.a
            public long f() {
                this.g.getListener().b(this.g, (p076yb.l) this.h.a);
                return -1L;
            }
        }

        /* JADX INFO: compiled from: TaskQueue.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ub/c", "Lub/a;", "", "f", "()J", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class b extends p062ub.a {
            final /* synthetic */ String e;
            final /* synthetic */ boolean f;
            final /* synthetic */ e g;
            final /* synthetic */ p076yb.h h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, boolean z, e eVar, p076yb.h hVar) {
                super(str, z);
                this.e = str;
                this.f = z;
                this.g = eVar;
                this.h = hVar;
            }

            @Override // p062ub.a
            public long f() {
                try {
                    this.g.getListener().c(this.h);
                    return -1L;
                } catch (IOException e) {
                    p080zb.h.INSTANCE.g().j(C1346t.n("Http2Connection.Listener failure for ", this.g.getConnectionName()), 4, e);
                    try {
                        this.h.d(p076yb.a.PROTOCOL_ERROR, e);
                        return -1L;
                    } catch (IOException unused) {
                        return -1L;
                    }
                }
            }
        }

        /* JADX INFO: compiled from: TaskQueue.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ub/c", "Lub/a;", "", "f", "()J", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class c extends p062ub.a {
            final /* synthetic */ String e;
            final /* synthetic */ boolean f;
            final /* synthetic */ e g;
            final /* synthetic */ int h;
            final /* synthetic */ int i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, boolean z, e eVar, int i, int i2) {
                super(str, z);
                this.e = str;
                this.f = z;
                this.g = eVar;
                this.h = i;
                this.i = i2;
            }

            @Override // p062ub.a
            public long f() {
                this.g.w1(true, this.h, this.i);
                return -1L;
            }
        }

        /* JADX INFO: renamed from: yb.e$d$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TaskQueue.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ub/c", "Lub/a;", "", "f", "()J", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class C0222d extends p062ub.a {
            final /* synthetic */ String e;
            final /* synthetic */ boolean f;
            final /* synthetic */ d g;
            final /* synthetic */ boolean h;
            final /* synthetic */ p076yb.l i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0222d(String str, boolean z, d dVar, boolean z2, p076yb.l lVar) {
                super(str, z);
                this.e = str;
                this.f = z;
                this.g = dVar;
                this.h = z2;
                this.i = lVar;
            }

            @Override // p062ub.a
            public long f() {
                this.g.k(this.h, this.i);
                return -1L;
            }
        }

        public d(e this$0, p076yb.g reader) {
            C1346t.f(this$0, "this$0");
            C1346t.f(reader, "reader");
            this.b = this$0;
            this.reader = reader;
        }

        @Override // yb.g.c
        public void a(boolean inFinished, int streamId, int associatedStreamId, List<p076yb.b> headerBlock) {
            C1346t.f(headerBlock, "headerBlock");
            if (this.b.k1(streamId)) {
                this.b.h1(streamId, headerBlock, inFinished);
                return;
            }
            e eVar = this.b;
            synchronized (eVar) {
                p076yb.h hVarY0 = eVar.Y0(streamId);
                if (hVarY0 != null) {
                    G g = G.a;
                    hVarY0.x(p053rb.d.P(headerBlock), inFinished);
                    return;
                }
                if (eVar.isShutdown) {
                    return;
                }
                if (streamId <= eVar.getLastGoodStreamId()) {
                    return;
                }
                if (streamId % 2 == eVar.getNextStreamId() % 2) {
                    return;
                }
                p076yb.h hVar = new p076yb.h(streamId, eVar, false, inFinished, p053rb.d.P(headerBlock));
                eVar.n1(streamId);
                eVar.Z0().put(Integer.valueOf(streamId), hVar);
                eVar.taskRunner.i().i(new b(eVar.getConnectionName() + '[' + streamId + "] onStream", true, eVar, hVar), 0L);
            }
        }

        @Override // yb.g.c
        public void b(int streamId, long windowSizeIncrement) {
            if (streamId == 0) {
                e eVar = this.b;
                synchronized (eVar) {
                    eVar.writeBytesMaximum = eVar.getWriteBytesMaximum() + windowSizeIncrement;
                    eVar.notifyAll();
                    G g = G.a;
                }
                return;
            }
            p076yb.h hVarY0 = this.b.Y0(streamId);
            if (hVarY0 != null) {
                synchronized (hVarY0) {
                    hVarY0.a(windowSizeIncrement);
                    G g2 = G.a;
                }
            }
        }

        @Override // yb.g.c
        public void c(boolean inFinished, int streamId, Eb.f source, int length) throws IOException {
            C1346t.f(source, "source");
            if (this.b.k1(streamId)) {
                this.b.g1(streamId, source, length, inFinished);
                return;
            }
            p076yb.h hVarY0 = this.b.Y0(streamId);
            if (hVarY0 == null) {
                this.b.y1(streamId, p076yb.a.PROTOCOL_ERROR);
                long j = length;
                this.b.t1(j);
                source.l(j);
                return;
            }
            hVarY0.w(source, length);
            if (inFinished) {
                hVarY0.x(p053rb.d.b, true);
            }
        }

        @Override // yb.g.c
        public void d(int streamId, int promisedStreamId, List<p076yb.b> requestHeaders) throws Throwable {
            C1346t.f(requestHeaders, "requestHeaders");
            this.b.i1(promisedStreamId, requestHeaders);
        }

        @Override // yb.g.c
        public void f(boolean clearPrevious, p076yb.l settings) {
            C1346t.f(settings, "settings");
            this.b.writerQueue.i(new C0222d(C1346t.n(this.b.getConnectionName(), " applyAndAckSettings"), true, this, clearPrevious, settings), 0L);
        }

        @Override // yb.g.c
        public void g(int lastGoodStreamId, p076yb.a errorCode, Eb.g debugData) {
            int i;
            Object[] array;
            C1346t.f(errorCode, "errorCode");
            C1346t.f(debugData, "debugData");
            debugData.x();
            e eVar = this.b;
            synchronized (eVar) {
                i = 0;
                array = eVar.Z0().values().toArray(new p076yb.h[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
                eVar.isShutdown = true;
                G g = G.a;
            }
            p076yb.h[] hVarArr = (p076yb.h[]) array;
            int length = hVarArr.length;
            while (i < length) {
                p076yb.h hVar = hVarArr[i];
                i++;
                if (hVar.getId() > lastGoodStreamId && hVar.t()) {
                    hVar.y(p076yb.a.REFUSED_STREAM);
                    this.b.l1(hVar.getId());
                }
            }
        }

        @Override // yb.g.c
        public void h(boolean ack, int payload1, int payload2) {
            if (!ack) {
                this.b.writerQueue.i(new c(C1346t.n(this.b.getConnectionName(), " ping"), true, this.b, payload1, payload2), 0L);
                return;
            }
            e eVar = this.b;
            synchronized (eVar) {
                try {
                    if (payload1 == 1) {
                        eVar.intervalPongsReceived++;
                    } else if (payload1 != 2) {
                        if (payload1 == 3) {
                            eVar.awaitPongsReceived++;
                            eVar.notifyAll();
                        }
                        G g = G.a;
                    } else {
                        eVar.degradedPongsReceived++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // Ka.a
        public /* bridge */ /* synthetic */ G invoke() throws Throwable {
            l();
            return G.a;
        }

        @Override // yb.g.c
        public void j(int streamId, p076yb.a errorCode) {
            C1346t.f(errorCode, "errorCode");
            if (this.b.k1(streamId)) {
                this.b.j1(streamId, errorCode);
                return;
            }
            p076yb.h hVarL1 = this.b.l1(streamId);
            if (hVarL1 == null) {
                return;
            }
            hVarL1.y(errorCode);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v1 */
        /* JADX WARN: Type inference failed for: r12v2, types: [T, yb.l] */
        /* JADX WARN: Type inference failed for: r12v3 */
        public final void k(boolean clearPrevious, p076yb.l settings) {
            ?? r12;
            long jC;
            int i;
            p076yb.h[] hVarArr;
            C1346t.f(settings, "settings");
            N n = new N();
            p076yb.i writer = this.b.getWriter();
            e eVar = this.b;
            synchronized (writer) {
                synchronized (eVar) {
                    try {
                        p076yb.l peerSettings = eVar.getPeerSettings();
                        if (clearPrevious) {
                            r12 = settings;
                        } else {
                            p076yb.l lVar = new p076yb.l();
                            lVar.g(peerSettings);
                            lVar.g(settings);
                            r12 = lVar;
                        }
                        n.a = r12;
                        jC = ((long) r12.c()) - ((long) peerSettings.c());
                        i = 0;
                        if (jC == 0 || eVar.Z0().isEmpty()) {
                            hVarArr = null;
                        } else {
                            Object[] array = eVar.Z0().values().toArray(new p076yb.h[0]);
                            if (array == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                            }
                            hVarArr = (p076yb.h[]) array;
                        }
                        eVar.p1((p076yb.l) n.a);
                        eVar.settingsListenerQueue.i(new a(C1346t.n(eVar.getConnectionName(), " onSettings"), true, eVar, n), 0L);
                        G g = G.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                try {
                    eVar.getWriter().a((p076yb.l) n.a);
                } catch (IOException e) {
                    eVar.E0(e);
                }
                G g2 = G.a;
            }
            if (hVarArr != null) {
                int length = hVarArr.length;
                while (i < length) {
                    p076yb.h hVar = hVarArr[i];
                    i++;
                    synchronized (hVar) {
                        hVar.a(jC);
                        G g3 = G.a;
                    }
                }
            }
        }

        public void l() throws Throwable {
            p076yb.a aVar = p076yb.a.INTERNAL_ERROR;
            try {
                try {
                    this.reader.h(this);
                    while (this.reader.c(false, this)) {
                    }
                    try {
                        this.b.w0(p076yb.a.NO_ERROR, p076yb.a.CANCEL, null);
                        p053rb.d.m(this.reader);
                    } catch (IOException e) {
                        e = e;
                        p076yb.a aVar2 = p076yb.a.PROTOCOL_ERROR;
                        this.b.w0(aVar2, aVar2, e);
                        p053rb.d.m(this.reader);
                    }
                } catch (Throwable th) {
                    th = th;
                    this.b.w0(aVar, aVar, null);
                    p053rb.d.m(this.reader);
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
            } catch (Throwable th2) {
                th = th2;
                this.b.w0(aVar, aVar, null);
                p053rb.d.m(this.reader);
                throw th;
            }
        }

        @Override // yb.g.c
        public void e() {
        }

        @Override // yb.g.c
        public void i(int streamId, int streamDependency, int weight, boolean exclusive) {
        }
    }
}
