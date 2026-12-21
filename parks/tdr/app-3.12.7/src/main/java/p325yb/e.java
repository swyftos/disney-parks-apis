package p325yb;

import Eb.C0797d;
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
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.M;
import p144kotlin.jvm.internal.N;
import p337za.G;

/* JADX INFO: compiled from: Http2Connection.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0005\u0018\u0000 Ã\u00012\u00020\u0001:\u0004V\\bhB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0018\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0019\u0010\u0017J\u0017\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001e\u001a\u00020\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010\"\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u000b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0000¢\u0006\u0004\b\"\u0010#J/\u0010'\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010&\u001a\u00020\u001a¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)H\u0000¢\u0006\u0004\b+\u0010,J\u001f\u0010.\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010-\u001a\u00020)H\u0000¢\u0006\u0004\b.\u0010,J\u001f\u00100\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u001aH\u0000¢\u0006\u0004\b0\u00101J%\u00105\u001a\u00020\u00122\u0006\u00102\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u0006¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u0012¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\u00020\u00122\u0006\u0010-\u001a\u00020)¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0012H\u0016¢\u0006\u0004\b;\u00108J)\u0010?\u001a\u00020\u00122\u0006\u0010<\u001a\u00020)2\u0006\u0010=\u001a\u00020)2\b\u0010>\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b?\u0010@J#\u0010D\u001a\u00020\u00122\b\b\u0002\u0010A\u001a\u00020\u000b2\b\b\u0002\u0010C\u001a\u00020BH\u0007¢\u0006\u0004\bD\u0010EJ\u0015\u0010G\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u001a¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u0012H\u0000¢\u0006\u0004\bI\u00108J\u0017\u0010J\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0006H\u0000¢\u0006\u0004\bJ\u0010KJ%\u0010L\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0000¢\u0006\u0004\bL\u0010MJ-\u0010O\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010N\u001a\u00020\u000bH\u0000¢\u0006\u0004\bO\u0010PJ/\u0010S\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010R\u001a\u00020Q2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010N\u001a\u00020\u000bH\u0000¢\u0006\u0004\bS\u0010TJ\u001f\u0010U\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)H\u0000¢\u0006\u0004\bU\u0010,R\u001a\u0010Z\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u001a\u0010`\u001a\u00020[8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R&\u0010f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u001a\u0010l\u001a\u00020g8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\"\u0010r\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\"\u0010v\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bs\u0010m\u001a\u0004\bt\u0010o\"\u0004\bu\u0010qR\u0016\u0010x\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010WR\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010zR\u0014\u0010~\u001a\u00020{8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010}R\u0015\u0010\u0080\u0001\u001a\u00020{8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u007f\u0010}R\u0016\u0010\u0082\u0001\u001a\u00020{8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010}R\u0018\u0010\u0086\u0001\u001a\u00030\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0019\u0010\u0089\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0019\u0010\u008b\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u0088\u0001R\u0019\u0010\u008d\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u0088\u0001R\u0019\u0010\u008f\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u0088\u0001R\u0019\u0010\u0091\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0088\u0001R\u0019\u0010\u0093\u0001\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0088\u0001R\u001d\u0010\u0099\u0001\u001a\u00030\u0094\u00018\u0006¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R*\u0010\u009e\u0001\u001a\u00030\u0094\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u0096\u0001\u001a\u0006\b\u009b\u0001\u0010\u0098\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001R*\u0010£\u0001\u001a\u00020\u001a2\u0007\u0010\u009f\u0001\u001a\u00020\u001a8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b \u0001\u0010\u0088\u0001\u001a\u0006\b¡\u0001\u0010¢\u0001R*\u0010¦\u0001\u001a\u00020\u001a2\u0007\u0010\u009f\u0001\u001a\u00020\u001a8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b¤\u0001\u0010\u0088\u0001\u001a\u0006\b¥\u0001\u0010¢\u0001R*\u0010©\u0001\u001a\u00020\u001a2\u0007\u0010\u009f\u0001\u001a\u00020\u001a8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b§\u0001\u0010\u0088\u0001\u001a\u0006\b¨\u0001\u0010¢\u0001R*\u0010¬\u0001\u001a\u00020\u001a2\u0007\u0010\u009f\u0001\u001a\u00020\u001a8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\bª\u0001\u0010\u0088\u0001\u001a\u0006\b«\u0001\u0010¢\u0001R \u0010²\u0001\u001a\u00030\u00ad\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001R\u001d\u0010¸\u0001\u001a\u00030³\u00018\u0006¢\u0006\u0010\n\u0006\b´\u0001\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001R!\u0010¾\u0001\u001a\u00070¹\u0001R\u00020\u00008\u0006¢\u0006\u0010\n\u0006\bº\u0001\u0010»\u0001\u001a\u0006\b¼\u0001\u0010½\u0001R\u001e\u0010Â\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060¿\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001¨\u0006Ä\u0001"}, d2 = {"Lyb/e;", "Ljava/io/Closeable;", "Lyb/e$a;", "builder", "<init>", "(Lyb/e$a;)V", "", "associatedStreamId", "", "Lyb/b;", "requestHeaders", "", "out", "Lyb/h;", "c1", "(ILjava/util/List;Z)Lyb/h;", "Ljava/io/IOException;", "e", "Lza/G;", "y0", "(Ljava/io/IOException;)V", "id", "X0", "(I)Lyb/h;", "streamId", "j1", "", "read", "q1", "(J)V", "d1", "(Ljava/util/List;Z)Lyb/h;", "outFinished", "alternating", "s1", "(IZLjava/util/List;)V", "LEb/d;", "buffer", "byteCount", "r1", "(IZLEb/d;J)V", "Lyb/a;", "errorCode", "v1", "(ILyb/a;)V", "statusCode", "u1", "unacknowledgedBytesRead", "w1", "(IJ)V", "reply", "payload1", "payload2", "t1", "(ZII)V", "flush", "()V", "n1", "(Lyb/a;)V", "close", "connectionCode", "streamCode", "cause", "t0", "(Lyb/a;Lyb/a;Ljava/io/IOException;)V", "sendConnectionPreface", "Lub/e;", "taskRunner", "o1", "(ZLub/e;)V", "nowNs", "b1", "(J)Z", "k1", "i1", "(I)Z", "g1", "(ILjava/util/List;)V", "inFinished", "f1", "(ILjava/util/List;Z)V", "LEb/f;", "source", "e1", "(ILEb/f;IZ)V", "h1", "a", "Z", "G0", "()Z", "client", "Lyb/e$c;", "b", "Lyb/e$c;", "M0", "()Lyb/e$c;", "listener", "", "c", "Ljava/util/Map;", "Y0", "()Ljava/util/Map;", "streams", "", "d", "Ljava/lang/String;", "H0", "()Ljava/lang/String;", "connectionName", "I", "L0", "()I", "l1", "(I)V", "lastGoodStreamId", "f", "N0", "setNextStreamId$okhttp", "nextStreamId", "g", "isShutdown", "h", "Lub/e;", "Lub/d;", "i", "Lub/d;", "writerQueue", "j", "pushQueue", "k", "settingsListenerQueue", "Lyb/k;", "l", "Lyb/k;", "pushObserver", "m", "J", "intervalPingsSent", "n", "intervalPongsReceived", "o", "degradedPingsSent", "p", "degradedPongsReceived", "q", "awaitPongsReceived", "r", "degradedPongDeadlineNs", "Lyb/l;", "s", "Lyb/l;", "V0", "()Lyb/l;", "okHttpSettings", "t", "W0", "m1", "(Lyb/l;)V", "peerSettings", "<set-?>", "u", "getReadBytesTotal", "()J", "readBytesTotal", "v", "getReadBytesAcknowledged", "readBytesAcknowledged", "w", "getWriteBytesTotal", "writeBytesTotal", "x", "Z0", "writeBytesMaximum", "Ljava/net/Socket;", "y", "Ljava/net/Socket;", "getSocket$okhttp", "()Ljava/net/Socket;", "socket", "Lyb/i;", "z", "Lyb/i;", "a1", "()Lyb/i;", "writer", "Lyb/e$d;", "A", "Lyb/e$d;", "getReaderRunnable", "()Lyb/e$d;", "readerRunnable", "", "B", "Ljava/util/Set;", "currentPushRequests", "C", "okhttp"}, k = 1, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class e implements Closeable {

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final p325yb.l f61051D;

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final d readerRunnable;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private final Set<Integer> currentPushRequests;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean client;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final c listener;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Map<Integer, p325yb.h> streams;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String connectionName;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int lastGoodStreamId;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int nextStreamId;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean isShutdown;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final p273ub.e taskRunner;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final p273ub.d writerQueue;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final p273ub.d pushQueue;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final p273ub.d settingsListenerQueue;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final p325yb.k pushObserver;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private long intervalPingsSent;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private long intervalPongsReceived;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private long degradedPingsSent;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private long degradedPongsReceived;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private long awaitPongsReceived;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private long degradedPongDeadlineNs;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final p325yb.l okHttpSettings;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private p325yb.l peerSettings;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private long readBytesTotal;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private long readBytesAcknowledged;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private long writeBytesTotal;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private long writeBytesMaximum;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final Socket socket;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final p325yb.i writer;

    /* JADX INFO: compiled from: Http2Connection.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J5\u0010\u0010\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0003\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\"\u001a\u0004\b#\u0010$R\"\u0010\t\u001a\u00020\b8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00100\u001a\u00020\n8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b%\u0010-\"\u0004\b.\u0010/R\"\u0010\r\u001a\u00020\f8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010\u000f\u001a\u00020\u000e8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010\u0013\u001a\u00020\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b9\u0010=\u001a\u0004\b+\u0010>\"\u0004\b?\u0010@R\"\u0010F\u001a\u00020A8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b'\u0010B\u001a\u0004\b7\u0010C\"\u0004\bD\u0010ER\"\u0010\u0017\u001a\u00020\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b3\u0010G\u001a\u0004\b1\u0010H\"\u0004\bI\u0010J¨\u0006K"}, d2 = {"Lyb/e$a;", "", "", "client", "Lub/e;", "taskRunner", "<init>", "(ZLub/e;)V", "Ljava/net/Socket;", "socket", "", "peerName", "LEb/f;", "source", "LEb/e;", "sink", "q", "(Ljava/net/Socket;Ljava/lang/String;LEb/f;LEb/e;)Lyb/e$a;", "Lyb/e$c;", "listener", "k", "(Lyb/e$c;)Lyb/e$a;", "", "pingIntervalMillis", "l", "(I)Lyb/e$a;", "Lyb/e;", "a", "()Lyb/e;", "Z", "b", "()Z", "setClient$okhttp", "(Z)V", "Lub/e;", "j", "()Lub/e;", "c", "Ljava/net/Socket;", "h", "()Ljava/net/Socket;", "o", "(Ljava/net/Socket;)V", "d", "Ljava/lang/String;", "()Ljava/lang/String;", "m", "(Ljava/lang/String;)V", "connectionName", "e", "LEb/f;", "i", "()LEb/f;", "p", "(LEb/f;)V", "f", "LEb/e;", "g", "()LEb/e;", "n", "(LEb/e;)V", "Lyb/e$c;", "()Lyb/e$c;", "setListener$okhttp", "(Lyb/e$c;)V", "Lyb/k;", "Lyb/k;", "()Lyb/k;", "setPushObserver$okhttp", "(Lyb/k;)V", "pushObserver", "I", "()I", "setPingIntervalMillis$okhttp", "(I)V", "okhttp"}, k = 1, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private boolean client;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final p273ub.e taskRunner;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        public Socket socket;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        public String connectionName;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        public Eb.f source;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        public Eb.e sink;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private c listener;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private p325yb.k pushObserver;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private int pingIntervalMillis;

        public a(boolean z10, p273ub.e taskRunner) {
            C4448t.f(taskRunner, "taskRunner");
            this.client = z10;
            this.taskRunner = taskRunner;
            this.listener = c.f61090b;
            this.pushObserver = p325yb.k.f61192b;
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
            C4448t.w("connectionName");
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
        public final p325yb.k getPushObserver() {
            return this.pushObserver;
        }

        public final Eb.e g() {
            Eb.e eVar = this.sink;
            if (eVar != null) {
                return eVar;
            }
            C4448t.w("sink");
            return null;
        }

        public final Socket h() {
            Socket socket = this.socket;
            if (socket != null) {
                return socket;
            }
            C4448t.w("socket");
            return null;
        }

        public final Eb.f i() {
            Eb.f fVar = this.source;
            if (fVar != null) {
                return fVar;
            }
            C4448t.w("source");
            return null;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final p273ub.e getTaskRunner() {
            return this.taskRunner;
        }

        public final a k(c listener) {
            C4448t.f(listener, "listener");
            this.listener = listener;
            return this;
        }

        public final a l(int pingIntervalMillis) {
            this.pingIntervalMillis = pingIntervalMillis;
            return this;
        }

        public final void m(String str) {
            C4448t.f(str, "<set-?>");
            this.connectionName = str;
        }

        public final void n(Eb.e eVar) {
            C4448t.f(eVar, "<set-?>");
            this.sink = eVar;
        }

        public final void o(Socket socket) {
            C4448t.f(socket, "<set-?>");
            this.socket = socket;
        }

        public final void p(Eb.f fVar) {
            C4448t.f(fVar, "<set-?>");
            this.source = fVar;
        }

        public final a q(Socket socket, String peerName, Eb.f source, Eb.e sink) throws IOException {
            String str;
            C4448t.f(socket, "socket");
            C4448t.f(peerName, "peerName");
            C4448t.f(source, "source");
            C4448t.f(sink, "sink");
            o(socket);
            if (this.client) {
                str = p234rb.d.f51192i + ' ' + peerName;
            } else {
                str = "MockWebServer " + peerName;
            }
            m(str);
            p(source);
            n(sink);
            return this;
        }
    }

    /* JADX INFO: renamed from: yb.e$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Http2Connection.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lyb/e$b;", "", "<init>", "()V", "Lyb/l;", "DEFAULT_SETTINGS", "Lyb/l;", "a", "()Lyb/l;", "", "AWAIT_PING", "I", "DEGRADED_PING", "DEGRADED_PONG_TIMEOUT_NS", "INTERVAL_PING", "OKHTTP_CLIENT_WINDOW_SIZE", "okhttp"}, k = 1, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final p325yb.l a() {
            return e.f61051D;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Http2Connection.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 \u000f2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lyb/e$c;", "", "<init>", "()V", "Lyb/h;", "stream", "Lza/G;", "c", "(Lyb/h;)V", "Lyb/e;", "connection", "Lyb/l;", "settings", "b", "(Lyb/e;Lyb/l;)V", "a", "okhttp"}, k = 1, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static abstract class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f61090b = new a();

        /* JADX INFO: compiled from: Http2Connection.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"yb/e$c$a", "Lyb/e$c;", "Lyb/h;", "stream", "Lza/G;", "c", "(Lyb/h;)V", "okhttp"}, k = 1, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
        public static final class a extends c {
            a() {
            }

            @Override // yb.e.c
            public void c(p325yb.h stream) throws IOException {
                C4448t.f(stream, "stream");
                stream.d(p325yb.a.REFUSED_STREAM, null);
            }
        }

        public void b(e connection, p325yb.l settings) {
            C4448t.f(connection, "connection");
            C4448t.f(settings, "settings");
        }

        public abstract void c(p325yb.h stream) throws IOException;
    }

    /* JADX INFO: renamed from: yb.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ub/c", "Lub/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class C0591e extends p273ub.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f61103e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f61104f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ C0797d f61105g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f61106h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f61107i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0591e(String str, boolean z10, e eVar, int i10, C0797d c0797d, int i11, boolean z11) {
            super(str, z10);
            this.f61103e = eVar;
            this.f61104f = i10;
            this.f61105g = c0797d;
            this.f61106h = i11;
            this.f61107i = z11;
        }

        @Override // p273ub.a
        public long f() {
            try {
                boolean zA = this.f61103e.pushObserver.a(this.f61104f, this.f61105g, this.f61106h, this.f61107i);
                if (zA) {
                    this.f61103e.getWriter().S(this.f61104f, p325yb.a.CANCEL);
                }
                if (!zA && !this.f61107i) {
                    return -1L;
                }
                synchronized (this.f61103e) {
                    this.f61103e.currentPushRequests.remove(Integer.valueOf(this.f61104f));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ub/c", "Lub/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class f extends p273ub.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f61108e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f61109f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ List f61110g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f61111h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, boolean z10, e eVar, int i10, List list, boolean z11) {
            super(str, z10);
            this.f61108e = eVar;
            this.f61109f = i10;
            this.f61110g = list;
            this.f61111h = z11;
        }

        @Override // p273ub.a
        public long f() {
            boolean zD = this.f61108e.pushObserver.d(this.f61109f, this.f61110g, this.f61111h);
            if (zD) {
                try {
                    this.f61108e.getWriter().S(this.f61109f, p325yb.a.CANCEL);
                } catch (IOException unused) {
                    return -1L;
                }
            }
            if (!zD && !this.f61111h) {
                return -1L;
            }
            synchronized (this.f61108e) {
                this.f61108e.currentPushRequests.remove(Integer.valueOf(this.f61109f));
            }
            return -1L;
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ub/c", "Lub/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class g extends p273ub.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f61112e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f61113f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ List f61114g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, boolean z10, e eVar, int i10, List list) {
            super(str, z10);
            this.f61112e = eVar;
            this.f61113f = i10;
            this.f61114g = list;
        }

        @Override // p273ub.a
        public long f() {
            if (!this.f61112e.pushObserver.c(this.f61113f, this.f61114g)) {
                return -1L;
            }
            try {
                this.f61112e.getWriter().S(this.f61113f, p325yb.a.CANCEL);
                synchronized (this.f61112e) {
                    this.f61112e.currentPushRequests.remove(Integer.valueOf(this.f61113f));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ub/c", "Lub/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class h extends p273ub.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f61115e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f61116f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ p325yb.a f61117g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, boolean z10, e eVar, int i10, p325yb.a aVar) {
            super(str, z10);
            this.f61115e = eVar;
            this.f61116f = i10;
            this.f61117g = aVar;
        }

        @Override // p273ub.a
        public long f() {
            this.f61115e.pushObserver.b(this.f61116f, this.f61117g);
            synchronized (this.f61115e) {
                this.f61115e.currentPushRequests.remove(Integer.valueOf(this.f61116f));
                G g10 = G.f62060a;
            }
            return -1L;
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ub/c", "Lub/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class i extends p273ub.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f61118e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, boolean z10, e eVar) {
            super(str, z10);
            this.f61118e = eVar;
        }

        @Override // p273ub.a
        public long f() {
            this.f61118e.t1(false, 2, 0);
            return -1L;
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"yb/e$j", "Lub/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class j extends p273ub.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f61119e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f61120f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, e eVar, long j10) {
            super(str, false, 2, null);
            this.f61119e = eVar;
            this.f61120f = j10;
        }

        @Override // p273ub.a
        public long f() {
            boolean z10;
            synchronized (this.f61119e) {
                if (this.f61119e.intervalPongsReceived < this.f61119e.intervalPingsSent) {
                    z10 = true;
                } else {
                    this.f61119e.intervalPingsSent++;
                    z10 = false;
                }
            }
            if (z10) {
                this.f61119e.y0(null);
                return -1L;
            }
            this.f61119e.t1(false, 1, 0);
            return this.f61120f;
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ub/c", "Lub/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class k extends p273ub.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f61121e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f61122f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ p325yb.a f61123g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, boolean z10, e eVar, int i10, p325yb.a aVar) {
            super(str, z10);
            this.f61121e = eVar;
            this.f61122f = i10;
            this.f61123g = aVar;
        }

        @Override // p273ub.a
        public long f() {
            try {
                this.f61121e.u1(this.f61122f, this.f61123g);
                return -1L;
            } catch (IOException e10) {
                this.f61121e.y0(e10);
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ub/c", "Lub/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class l extends p273ub.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f61124e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f61125f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ long f61126g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, boolean z10, e eVar, int i10, long j10) {
            super(str, z10);
            this.f61124e = eVar;
            this.f61125f = i10;
            this.f61126g = j10;
        }

        @Override // p273ub.a
        public long f() {
            try {
                this.f61124e.getWriter().U(this.f61125f, this.f61126g);
                return -1L;
            } catch (IOException e10) {
                this.f61124e.y0(e10);
                return -1L;
            }
        }
    }

    static {
        p325yb.l lVar = new p325yb.l();
        lVar.h(7, 65535);
        lVar.h(5, 16384);
        f61051D = lVar;
    }

    public e(a builder) {
        C4448t.f(builder, "builder");
        boolean client = builder.getClient();
        this.client = client;
        this.listener = builder.getListener();
        this.streams = new LinkedHashMap();
        String strC = builder.c();
        this.connectionName = strC;
        this.nextStreamId = builder.getClient() ? 3 : 2;
        p273ub.e taskRunner = builder.getTaskRunner();
        this.taskRunner = taskRunner;
        p273ub.d dVarI = taskRunner.i();
        this.writerQueue = dVarI;
        this.pushQueue = taskRunner.i();
        this.settingsListenerQueue = taskRunner.i();
        this.pushObserver = builder.getPushObserver();
        p325yb.l lVar = new p325yb.l();
        if (builder.getClient()) {
            lVar.h(7, 16777216);
        }
        this.okHttpSettings = lVar;
        p325yb.l lVar2 = f61051D;
        this.peerSettings = lVar2;
        this.writeBytesMaximum = lVar2.c();
        this.socket = builder.h();
        this.writer = new p325yb.i(builder.g(), client);
        this.readerRunnable = new d(this, new p325yb.g(builder.i(), client));
        this.currentPushRequests = new LinkedHashSet();
        if (builder.getPingIntervalMillis() != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(builder.getPingIntervalMillis());
            dVarI.i(new j(strC + " ping", this, nanos), nanos);
        }
    }

    private final p325yb.h c1(int associatedStreamId, List<b> requestHeaders, boolean out) throws IOException {
        Throwable th;
        p325yb.h hVar;
        boolean z10 = true;
        boolean z11 = !out;
        synchronized (this.writer) {
            try {
                synchronized (this) {
                    try {
                        if (this.nextStreamId > 1073741823) {
                            try {
                                n1(p325yb.a.REFUSED_STREAM);
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        try {
                            if (this.isShutdown) {
                                throw new ConnectionShutdownException();
                            }
                            int i10 = this.nextStreamId;
                            this.nextStreamId = i10 + 2;
                            hVar = new p325yb.h(i10, this, z11, false, null);
                            if (out && this.writeBytesTotal < this.writeBytesMaximum && hVar.getWriteBytesTotal() < hVar.getWriteBytesMaximum()) {
                                z10 = false;
                            }
                            if (hVar.u()) {
                                this.streams.put(Integer.valueOf(i10), hVar);
                            }
                            G g10 = G.f62060a;
                            if (associatedStreamId == 0) {
                                this.writer.H(z11, i10, requestHeaders);
                            } else {
                                if (this.client) {
                                    throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                                }
                                this.writer.R(associatedStreamId, i10, requestHeaders);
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
        if (z10) {
            this.writer.flush();
        }
        return hVar;
    }

    public static /* synthetic */ void p1(e eVar, boolean z10, p273ub.e eVar2, int i10, Object obj) throws IOException {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            eVar2 = p273ub.e.f56793i;
        }
        eVar.o1(z10, eVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y0(IOException e10) {
        p325yb.a aVar = p325yb.a.PROTOCOL_ERROR;
        t0(aVar, aVar, e10);
    }

    /* JADX INFO: renamed from: G0, reason: from getter */
    public final boolean getClient() {
        return this.client;
    }

    /* JADX INFO: renamed from: H0, reason: from getter */
    public final String getConnectionName() {
        return this.connectionName;
    }

    /* JADX INFO: renamed from: L0, reason: from getter */
    public final int getLastGoodStreamId() {
        return this.lastGoodStreamId;
    }

    /* JADX INFO: renamed from: M0, reason: from getter */
    public final c getListener() {
        return this.listener;
    }

    /* JADX INFO: renamed from: N0, reason: from getter */
    public final int getNextStreamId() {
        return this.nextStreamId;
    }

    /* JADX INFO: renamed from: V0, reason: from getter */
    public final p325yb.l getOkHttpSettings() {
        return this.okHttpSettings;
    }

    /* JADX INFO: renamed from: W0, reason: from getter */
    public final p325yb.l getPeerSettings() {
        return this.peerSettings;
    }

    public final synchronized p325yb.h X0(int id) {
        return this.streams.get(Integer.valueOf(id));
    }

    public final Map<Integer, p325yb.h> Y0() {
        return this.streams;
    }

    /* JADX INFO: renamed from: Z0, reason: from getter */
    public final long getWriteBytesMaximum() {
        return this.writeBytesMaximum;
    }

    /* JADX INFO: renamed from: a1, reason: from getter */
    public final p325yb.i getWriter() {
        return this.writer;
    }

    public final synchronized boolean b1(long nowNs) {
        if (this.isShutdown) {
            return false;
        }
        return this.degradedPongsReceived >= this.degradedPingsSent || nowNs < this.degradedPongDeadlineNs;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        t0(p325yb.a.NO_ERROR, p325yb.a.CANCEL, null);
    }

    public final p325yb.h d1(List<b> requestHeaders, boolean out) throws IOException {
        C4448t.f(requestHeaders, "requestHeaders");
        return c1(0, requestHeaders, out);
    }

    public final void e1(int streamId, Eb.f source, int byteCount, boolean inFinished) throws IOException {
        C4448t.f(source, "source");
        C0797d c0797d = new C0797d();
        long j10 = byteCount;
        source.g0(j10);
        source.read(c0797d, j10);
        this.pushQueue.i(new C0591e(this.connectionName + '[' + streamId + "] onData", true, this, streamId, c0797d, byteCount, inFinished), 0L);
    }

    public final void f1(int streamId, List<b> requestHeaders, boolean inFinished) {
        C4448t.f(requestHeaders, "requestHeaders");
        this.pushQueue.i(new f(this.connectionName + '[' + streamId + "] onHeaders", true, this, streamId, requestHeaders, inFinished), 0L);
    }

    public final void flush() throws IOException {
        this.writer.flush();
    }

    public final void g1(int streamId, List<b> requestHeaders) throws Throwable {
        Throwable th;
        C4448t.f(requestHeaders, "requestHeaders");
        synchronized (this) {
            try {
                if (!this.currentPushRequests.contains(Integer.valueOf(streamId))) {
                    this.currentPushRequests.add(Integer.valueOf(streamId));
                    this.pushQueue.i(new g(this.connectionName + '[' + streamId + "] onRequest", true, this, streamId, requestHeaders), 0L);
                    return;
                }
                try {
                    v1(streamId, p325yb.a.PROTOCOL_ERROR);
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

    public final void h1(int streamId, p325yb.a errorCode) {
        C4448t.f(errorCode, "errorCode");
        this.pushQueue.i(new h(this.connectionName + '[' + streamId + "] onReset", true, this, streamId, errorCode), 0L);
    }

    public final boolean i1(int streamId) {
        return streamId != 0 && (streamId & 1) == 0;
    }

    public final synchronized p325yb.h j1(int streamId) {
        p325yb.h hVarRemove;
        hVarRemove = this.streams.remove(Integer.valueOf(streamId));
        C4448t.d(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return hVarRemove;
    }

    public final void k1() {
        synchronized (this) {
            long j10 = this.degradedPongsReceived;
            long j11 = this.degradedPingsSent;
            if (j10 < j11) {
                return;
            }
            this.degradedPingsSent = j11 + 1;
            this.degradedPongDeadlineNs = System.nanoTime() + ((long) 1000000000);
            G g10 = G.f62060a;
            this.writerQueue.i(new i(this.connectionName + " ping", true, this), 0L);
        }
    }

    public final void l1(int i10) {
        this.lastGoodStreamId = i10;
    }

    public final void m1(p325yb.l lVar) {
        C4448t.f(lVar, "<set-?>");
        this.peerSettings = lVar;
    }

    public final void n1(p325yb.a statusCode) throws IOException {
        C4448t.f(statusCode, "statusCode");
        synchronized (this.writer) {
            M m10 = new M();
            synchronized (this) {
                if (this.isShutdown) {
                    return;
                }
                this.isShutdown = true;
                int i10 = this.lastGoodStreamId;
                m10.f47256a = i10;
                G g10 = G.f62060a;
                this.writer.D(i10, statusCode, p234rb.d.f51184a);
            }
        }
    }

    public final void o1(boolean sendConnectionPreface, p273ub.e taskRunner) throws IOException {
        C4448t.f(taskRunner, "taskRunner");
        if (sendConnectionPreface) {
            this.writer.c();
            this.writer.T(this.okHttpSettings);
            int iC = this.okHttpSettings.c();
            if (iC != 65535) {
                this.writer.U(0, iC - 65535);
            }
        }
        taskRunner.i().i(new p273ub.c(this.connectionName, true, this.readerRunnable), 0L);
    }

    public final synchronized void q1(long read) {
        long j10 = this.readBytesTotal + read;
        this.readBytesTotal = j10;
        long j11 = j10 - this.readBytesAcknowledged;
        if (j11 >= this.okHttpSettings.c() / 2) {
            w1(0, j11);
            this.readBytesAcknowledged += j11;
        }
    }

    public final void r1(int streamId, boolean outFinished, C0797d buffer, long byteCount) throws IOException {
        long j10;
        long j11;
        int iMin;
        long j12;
        if (byteCount == 0) {
            this.writer.h(outFinished, streamId, buffer, 0);
            return;
        }
        while (byteCount > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j10 = this.writeBytesTotal;
                            j11 = this.writeBytesMaximum;
                            if (j10 >= j11) {
                                if (!this.streams.containsKey(Integer.valueOf(streamId))) {
                                    throw new IOException("stream closed");
                                }
                                C4448t.d(this, "null cannot be cast to non-null type java.lang.Object");
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    throw th;
                }
                iMin = Math.min((int) Math.min(byteCount, j11 - j10), this.writer.getMaxFrameSize());
                j12 = iMin;
                this.writeBytesTotal += j12;
                G g10 = G.f62060a;
            }
            byteCount -= j12;
            this.writer.h(outFinished && byteCount == 0, streamId, buffer, iMin);
        }
    }

    public final void s1(int streamId, boolean outFinished, List<b> alternating) throws IOException {
        C4448t.f(alternating, "alternating");
        this.writer.H(outFinished, streamId, alternating);
    }

    public final void t0(p325yb.a connectionCode, p325yb.a streamCode, IOException cause) {
        int i10;
        Object[] array;
        C4448t.f(connectionCode, "connectionCode");
        C4448t.f(streamCode, "streamCode");
        if (p234rb.d.f51191h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        try {
            n1(connectionCode);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (this.streams.isEmpty()) {
                    array = null;
                } else {
                    array = this.streams.values().toArray(new p325yb.h[0]);
                    this.streams.clear();
                }
                G g10 = G.f62060a;
            } catch (Throwable th) {
                throw th;
            }
        }
        p325yb.h[] hVarArr = (p325yb.h[]) array;
        if (hVarArr != null) {
            for (p325yb.h hVar : hVarArr) {
                try {
                    hVar.d(streamCode, cause);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.writer.close();
        } catch (IOException unused3) {
        }
        try {
            this.socket.close();
        } catch (IOException unused4) {
        }
        this.writerQueue.n();
        this.pushQueue.n();
        this.settingsListenerQueue.n();
    }

    public final void t1(boolean reply, int payload1, int payload2) {
        try {
            this.writer.K(reply, payload1, payload2);
        } catch (IOException e10) {
            y0(e10);
        }
    }

    public final void u1(int streamId, p325yb.a statusCode) throws IOException {
        C4448t.f(statusCode, "statusCode");
        this.writer.S(streamId, statusCode);
    }

    public final void v1(int streamId, p325yb.a errorCode) {
        C4448t.f(errorCode, "errorCode");
        this.writerQueue.i(new k(this.connectionName + '[' + streamId + "] writeSynReset", true, this, streamId, errorCode), 0L);
    }

    public final void w1(int streamId, long unacknowledgedBytesRead) {
        this.writerQueue.i(new l(this.connectionName + '[' + streamId + "] windowUpdate", true, this, streamId, unacknowledgedBytesRead), 0L);
    }

    /* JADX INFO: compiled from: Http2Connection.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0010\b\u0086\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\u0003H\u0016¢\u0006\u0004\b#\u0010\tJ'\u0010'\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\n2\u0006\u0010%\u001a\u00020\f2\u0006\u0010&\u001a\u00020\fH\u0016¢\u0006\u0004\b'\u0010(J'\u0010,\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J/\u00105\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\f2\u0006\u00104\u001a\u00020\nH\u0016¢\u0006\u0004\b5\u00106J-\u00109\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u00107\u001a\u00020\f2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b9\u0010:R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010;\u001a\u0004\b<\u0010=¨\u0006>"}, d2 = {"Lyb/e$d;", "Lyb/g$c;", "Lkotlin/Function0;", "Lza/G;", "Lyb/g;", "reader", "<init>", "(Lyb/e;Lyb/g;)V", "l", "()V", "", "inFinished", "", "streamId", "LEb/f;", "source", "length", "c", "(ZILEb/f;I)V", "associatedStreamId", "", "Lyb/b;", "headerBlock", "a", "(ZIILjava/util/List;)V", "Lyb/a;", "errorCode", "j", "(ILyb/a;)V", "clearPrevious", "Lyb/l;", "settings", "f", "(ZLyb/l;)V", "k", "e", "ack", "payload1", "payload2", "h", "(ZII)V", "lastGoodStreamId", "LEb/g;", "debugData", "g", "(ILyb/a;LEb/g;)V", "", "windowSizeIncrement", "b", "(IJ)V", "streamDependency", "weight", "exclusive", "i", "(IIIZ)V", "promisedStreamId", "requestHeaders", "d", "(IILjava/util/List;)V", "Lyb/g;", "getReader$okhttp", "()Lyb/g;", "okhttp"}, k = 1, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public final class d implements yb.g.c, Ka.a<G> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final p325yb.g reader;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f61092b;

        /* JADX INFO: compiled from: TaskQueue.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ub/c", "Lub/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
        public static final class a extends p273ub.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ e f61093e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ N f61094f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, boolean z10, e eVar, N n10) {
                super(str, z10);
                this.f61093e = eVar;
                this.f61094f = n10;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p273ub.a
            public long f() {
                this.f61093e.getListener().b(this.f61093e, (p325yb.l) this.f61094f.f47257a);
                return -1L;
            }
        }

        /* JADX INFO: compiled from: TaskQueue.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ub/c", "Lub/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
        public static final class b extends p273ub.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ e f61095e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ p325yb.h f61096f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, boolean z10, e eVar, p325yb.h hVar) {
                super(str, z10);
                this.f61095e = eVar;
                this.f61096f = hVar;
            }

            @Override // p273ub.a
            public long f() {
                try {
                    this.f61095e.getListener().c(this.f61096f);
                    return -1L;
                } catch (IOException e10) {
                    p338zb.h.INSTANCE.g().j("Http2Connection.Listener failure for " + this.f61095e.getConnectionName(), 4, e10);
                    try {
                        this.f61096f.d(p325yb.a.PROTOCOL_ERROR, e10);
                        return -1L;
                    } catch (IOException unused) {
                        return -1L;
                    }
                }
            }
        }

        /* JADX INFO: compiled from: TaskQueue.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ub/c", "Lub/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
        public static final class c extends p273ub.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ e f61097e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ int f61098f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ int f61099g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, boolean z10, e eVar, int i10, int i11) {
                super(str, z10);
                this.f61097e = eVar;
                this.f61098f = i10;
                this.f61099g = i11;
            }

            @Override // p273ub.a
            public long f() {
                this.f61097e.t1(true, this.f61098f, this.f61099g);
                return -1L;
            }
        }

        /* JADX INFO: renamed from: yb.e$d$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TaskQueue.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"ub/c", "Lub/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
        public static final class C0590d extends p273ub.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ d f61100e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f61101f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ p325yb.l f61102g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0590d(String str, boolean z10, d dVar, boolean z11, p325yb.l lVar) {
                super(str, z10);
                this.f61100e = dVar;
                this.f61101f = z11;
                this.f61102g = lVar;
            }

            @Override // p273ub.a
            public long f() {
                this.f61100e.k(this.f61101f, this.f61102g);
                return -1L;
            }
        }

        public d(e eVar, p325yb.g reader) {
            C4448t.f(reader, "reader");
            this.f61092b = eVar;
            this.reader = reader;
        }

        @Override // yb.g.c
        public void a(boolean inFinished, int streamId, int associatedStreamId, List<p325yb.b> headerBlock) {
            C4448t.f(headerBlock, "headerBlock");
            if (this.f61092b.i1(streamId)) {
                this.f61092b.f1(streamId, headerBlock, inFinished);
                return;
            }
            e eVar = this.f61092b;
            synchronized (eVar) {
                p325yb.h hVarX0 = eVar.X0(streamId);
                if (hVarX0 != null) {
                    G g10 = G.f62060a;
                    hVarX0.x(p234rb.d.P(headerBlock), inFinished);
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
                p325yb.h hVar = new p325yb.h(streamId, eVar, false, inFinished, p234rb.d.P(headerBlock));
                eVar.l1(streamId);
                eVar.Y0().put(Integer.valueOf(streamId), hVar);
                eVar.taskRunner.i().i(new b(eVar.getConnectionName() + '[' + streamId + "] onStream", true, eVar, hVar), 0L);
            }
        }

        @Override // yb.g.c
        public void b(int streamId, long windowSizeIncrement) {
            if (streamId == 0) {
                e eVar = this.f61092b;
                synchronized (eVar) {
                    eVar.writeBytesMaximum = eVar.getWriteBytesMaximum() + windowSizeIncrement;
                    C4448t.d(eVar, "null cannot be cast to non-null type java.lang.Object");
                    eVar.notifyAll();
                    G g10 = G.f62060a;
                }
                return;
            }
            p325yb.h hVarX0 = this.f61092b.X0(streamId);
            if (hVarX0 != null) {
                synchronized (hVarX0) {
                    hVarX0.a(windowSizeIncrement);
                    G g11 = G.f62060a;
                }
            }
        }

        @Override // yb.g.c
        public void c(boolean inFinished, int streamId, Eb.f source, int length) throws IOException {
            C4448t.f(source, "source");
            if (this.f61092b.i1(streamId)) {
                this.f61092b.e1(streamId, source, length, inFinished);
                return;
            }
            p325yb.h hVarX0 = this.f61092b.X0(streamId);
            if (hVarX0 == null) {
                this.f61092b.v1(streamId, p325yb.a.PROTOCOL_ERROR);
                long j10 = length;
                this.f61092b.q1(j10);
                source.l(j10);
                return;
            }
            hVarX0.w(source, length);
            if (inFinished) {
                hVarX0.x(p234rb.d.f51185b, true);
            }
        }

        @Override // yb.g.c
        public void d(int streamId, int promisedStreamId, List<p325yb.b> requestHeaders) throws Throwable {
            C4448t.f(requestHeaders, "requestHeaders");
            this.f61092b.g1(promisedStreamId, requestHeaders);
        }

        @Override // yb.g.c
        public void f(boolean clearPrevious, p325yb.l settings) {
            C4448t.f(settings, "settings");
            this.f61092b.writerQueue.i(new C0590d(this.f61092b.getConnectionName() + " applyAndAckSettings", true, this, clearPrevious, settings), 0L);
        }

        @Override // yb.g.c
        public void g(int lastGoodStreamId, p325yb.a errorCode, Eb.g debugData) {
            int i10;
            Object[] array;
            C4448t.f(errorCode, "errorCode");
            C4448t.f(debugData, "debugData");
            debugData.x();
            e eVar = this.f61092b;
            synchronized (eVar) {
                array = eVar.Y0().values().toArray(new p325yb.h[0]);
                eVar.isShutdown = true;
                G g10 = G.f62060a;
            }
            for (p325yb.h hVar : (p325yb.h[]) array) {
                if (hVar.getId() > lastGoodStreamId && hVar.t()) {
                    hVar.y(p325yb.a.REFUSED_STREAM);
                    this.f61092b.j1(hVar.getId());
                }
            }
        }

        @Override // yb.g.c
        public void h(boolean ack, int payload1, int payload2) {
            if (!ack) {
                this.f61092b.writerQueue.i(new c(this.f61092b.getConnectionName() + " ping", true, this.f61092b, payload1, payload2), 0L);
                return;
            }
            e eVar = this.f61092b;
            synchronized (eVar) {
                try {
                    if (payload1 == 1) {
                        eVar.intervalPongsReceived++;
                    } else if (payload1 != 2) {
                        if (payload1 == 3) {
                            eVar.awaitPongsReceived++;
                            C4448t.d(eVar, "null cannot be cast to non-null type java.lang.Object");
                            eVar.notifyAll();
                        }
                        G g10 = G.f62060a;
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
            return G.f62060a;
        }

        @Override // yb.g.c
        public void j(int streamId, p325yb.a errorCode) {
            C4448t.f(errorCode, "errorCode");
            if (this.f61092b.i1(streamId)) {
                this.f61092b.h1(streamId, errorCode);
                return;
            }
            p325yb.h hVarJ1 = this.f61092b.j1(streamId);
            if (hVarJ1 != null) {
                hVarJ1.y(errorCode);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v1 */
        /* JADX WARN: Type inference failed for: r12v2, types: [T, yb.l] */
        /* JADX WARN: Type inference failed for: r12v3 */
        public final void k(boolean clearPrevious, p325yb.l settings) {
            ?? r12;
            long jC;
            int i10;
            p325yb.h[] hVarArr;
            C4448t.f(settings, "settings");
            N n10 = new N();
            p325yb.i writer = this.f61092b.getWriter();
            e eVar = this.f61092b;
            synchronized (writer) {
                synchronized (eVar) {
                    try {
                        p325yb.l peerSettings = eVar.getPeerSettings();
                        if (clearPrevious) {
                            r12 = settings;
                        } else {
                            p325yb.l lVar = new p325yb.l();
                            lVar.g(peerSettings);
                            lVar.g(settings);
                            r12 = lVar;
                        }
                        n10.f47257a = r12;
                        jC = ((long) r12.c()) - ((long) peerSettings.c());
                        hVarArr = (jC == 0 || eVar.Y0().isEmpty()) ? null : (p325yb.h[]) eVar.Y0().values().toArray(new p325yb.h[0]);
                        eVar.m1((p325yb.l) n10.f47257a);
                        eVar.settingsListenerQueue.i(new a(eVar.getConnectionName() + " onSettings", true, eVar, n10), 0L);
                        G g10 = G.f62060a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                try {
                    eVar.getWriter().a((p325yb.l) n10.f47257a);
                } catch (IOException e10) {
                    eVar.y0(e10);
                }
                G g11 = G.f62060a;
            }
            if (hVarArr != null) {
                for (p325yb.h hVar : hVarArr) {
                    synchronized (hVar) {
                        hVar.a(jC);
                        G g12 = G.f62060a;
                    }
                }
            }
        }

        public void l() throws Throwable {
            p325yb.a aVar = p325yb.a.INTERNAL_ERROR;
            try {
                try {
                    this.reader.h(this);
                    while (this.reader.c(false, this)) {
                    }
                    try {
                        this.f61092b.t0(p325yb.a.NO_ERROR, p325yb.a.CANCEL, null);
                        p234rb.d.m(this.reader);
                    } catch (IOException e10) {
                        e = e10;
                        p325yb.a aVar2 = p325yb.a.PROTOCOL_ERROR;
                        this.f61092b.t0(aVar2, aVar2, e);
                        p234rb.d.m(this.reader);
                    }
                } catch (Throwable th) {
                    th = th;
                    this.f61092b.t0(aVar, aVar, null);
                    p234rb.d.m(this.reader);
                    throw th;
                }
            } catch (IOException e11) {
                e = e11;
            } catch (Throwable th2) {
                th = th2;
                this.f61092b.t0(aVar, aVar, null);
                p234rb.d.m(this.reader);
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
