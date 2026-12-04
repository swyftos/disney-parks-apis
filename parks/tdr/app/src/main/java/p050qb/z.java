package p050qb;

import Cb.c;
import java.net.Proxy;
import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p053rb.d;
import p065vb.e;
import p065vb.h;

/* JADX INFO: compiled from: OkHttpClient.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 Q2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0011\u000eB\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0015\u001a\u00020\u00108G¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u001a\u001a\u00020\u00168G¢\u0006\f\n\u0004\b\u000e\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8G¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8G¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010 R\u0017\u0010*\u001a\u00020%8G¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u00100\u001a\u00020+8G¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u00105\u001a\u0002018G¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b,\u00104R\u0017\u00108\u001a\u00020+8G¢\u0006\f\n\u0004\b6\u0010-\u001a\u0004\b7\u0010/R\u0017\u0010;\u001a\u00020+8G¢\u0006\f\n\u0004\b9\u0010-\u001a\u0004\b:\u0010/R\u0017\u0010A\u001a\u00020<8G¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010G\u001a\u00020B8G¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0019\u0010M\u001a\u0004\u0018\u00010H8G¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0017\u0010S\u001a\u00020N8G¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0017\u0010U\u001a\u0002018G¢\u0006\f\n\u0004\b\u0018\u00103\u001a\u0004\bT\u00104R\u0017\u0010[\u001a\u00020V8G¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u0016\u0010^\u001a\u0004\u0018\u00010\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010]R\u0019\u0010a\u001a\u0004\u0018\u00010_8G¢\u0006\f\n\u0004\b\u0013\u0010`\u001a\u0004\ba\u0010bR\u001d\u0010d\u001a\b\u0012\u0004\u0012\u00020c0\u001b8G¢\u0006\f\n\u0004\bE\u0010\u001e\u001a\u0004\bW\u0010 R\u001d\u0010g\u001a\b\u0012\u0004\u0012\u00020e0\u001b8G¢\u0006\f\n\u0004\b(\u0010\u001e\u001a\u0004\bf\u0010 R\u0017\u0010l\u001a\u00020h8G¢\u0006\f\n\u0004\b7\u0010i\u001a\u0004\bj\u0010kR\u0017\u0010p\u001a\u00020m8G¢\u0006\f\n\u0004\b:\u0010n\u001a\u0004\bI\u0010oR\u0019\u0010t\u001a\u0004\u0018\u00010q8G¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR\u0017\u0010x\u001a\u00020v8G¢\u0006\f\n\u0004\bj\u0010Y\u001a\u0004\b=\u0010wR\u0017\u0010y\u001a\u00020v8G¢\u0006\f\n\u0004\b\u001f\u0010Y\u001a\u0004\bO\u0010wR\u0017\u0010{\u001a\u00020v8G¢\u0006\f\n\u0004\b#\u0010Y\u001a\u0004\bz\u0010wR\u0017\u0010~\u001a\u00020v8G¢\u0006\f\n\u0004\b|\u0010Y\u001a\u0004\b}\u0010wR\u0017\u0010\u007f\u001a\u00020v8G¢\u0006\f\n\u0004\bf\u0010Y\u001a\u0004\b|\u0010wR\u001c\u0010\u0082\u0001\u001a\u00030\u0080\u00018G¢\u0006\u000f\n\u0005\bK\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001b\u0010\u0087\u0001\u001a\u00030\u0084\u00018\u0006¢\u0006\u000e\n\u0005\bT\u0010\u0085\u0001\u001a\u0005\br\u0010\u0086\u0001R\u001e\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0088\u00018G¢\u0006\u000f\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0005\b2\u0010\u008b\u0001R\u0014\u0010\u008d\u0001\u001a\u00020\\8G¢\u0006\b\u001a\u0006\b\u0081\u0001\u0010\u008c\u0001¨\u0006\u008e\u0001"}, d2 = {"Lqb/z;", "", "Lqb/e$a;", "", "Lqb/z$a;", "builder", "<init>", "(Lqb/z$a;)V", "()V", "Lza/G;", "K", "Lqb/B;", "request", "Lqb/e;", "b", "(Lqb/B;)Lqb/e;", "Lqb/p;", "a", "Lqb/p;", "q", "()Lqb/p;", "dispatcher", "Lqb/k;", "Lqb/k;", "n", "()Lqb/k;", "connectionPool", "", "Lqb/w;", "c", "Ljava/util/List;", "x", "()Ljava/util/List;", "interceptors", "d", "y", "networkInterceptors", "Lqb/r$c;", "e", "Lqb/r$c;", "s", "()Lqb/r$c;", "eventListenerFactory", "", "f", "Z", "H", "()Z", "retryOnConnectionFailure", "Lqb/b;", "g", "Lqb/b;", "()Lqb/b;", "authenticator", "h", "t", "followRedirects", "i", "u", "followSslRedirects", "Lqb/n;", "j", "Lqb/n;", "p", "()Lqb/n;", "cookieJar", "Lqb/q;", "k", "Lqb/q;", "r", "()Lqb/q;", "dns", "Ljava/net/Proxy;", "l", "Ljava/net/Proxy;", "B", "()Ljava/net/Proxy;", "proxy", "Ljava/net/ProxySelector;", "m", "Ljava/net/ProxySelector;", "D", "()Ljava/net/ProxySelector;", "proxySelector", "C", "proxyAuthenticator", "Ljavax/net/SocketFactory;", "o", "Ljavax/net/SocketFactory;", "I", "()Ljavax/net/SocketFactory;", "socketFactory", "Ljavax/net/ssl/SSLSocketFactory;", "Ljavax/net/ssl/SSLSocketFactory;", "sslSocketFactoryOrNull", "Ljavax/net/ssl/X509TrustManager;", "Ljavax/net/ssl/X509TrustManager;", "x509TrustManager", "()Ljavax/net/ssl/X509TrustManager;", "Lqb/l;", "connectionSpecs", "Lqb/A;", "A", "protocols", "Ljavax/net/ssl/HostnameVerifier;", "Ljavax/net/ssl/HostnameVerifier;", "w", "()Ljavax/net/ssl/HostnameVerifier;", "hostnameVerifier", "Lqb/g;", "Lqb/g;", "()Lqb/g;", "certificatePinner", "LCb/c;", "v", "LCb/c;", "certificateChainCleaner", "()LCb/c;", "", "()I", "callTimeoutMillis", "connectTimeoutMillis", "F", "readTimeoutMillis", "z", "L", "writeTimeoutMillis", "pingIntervalMillis", "", "J", "minWebSocketMessageToCompress", "()J", "Lvb/h;", "Lvb/h;", "()Lvb/h;", "routeDatabase", "Lqb/c;", "cache", "Lqb/c;", "()Lqb/c;", "()Ljavax/net/ssl/SSLSocketFactory;", "sslSocketFactory", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public class z implements Cloneable, InterfaceC1569e.a {

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<A> E = d.w(A.HTTP_2, A.HTTP_1_1);
    private static final List<l> F = d.w(l.i, l.k);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final int pingIntervalMillis;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final long minWebSocketMessageToCompress;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final h routeDatabase;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final p dispatcher;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final k connectionPool;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List<w> interceptors;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final List<w> networkInterceptors;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final r.c eventListenerFactory;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final boolean retryOnConnectionFailure;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final InterfaceC1566b authenticator;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final boolean followRedirects;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final boolean followSslRedirects;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final n cookieJar;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final q dns;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Proxy proxy;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final ProxySelector proxySelector;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final InterfaceC1566b proxyAuthenticator;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final SocketFactory socketFactory;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final SSLSocketFactory sslSocketFactoryOrNull;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final X509TrustManager x509TrustManager;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final List<l> connectionSpecs;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final List<A> protocols;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final HostnameVerifier hostnameVerifier;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final C1571g certificatePinner;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final c certificateChainCleaner;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final int callTimeoutMillis;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final int connectTimeoutMillis;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final int readTimeoutMillis;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final int writeTimeoutMillis;

    /* JADX INFO: compiled from: OkHttpClient.kt */
    @Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0011J\u001d\u0010\u0013\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0011J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u001d\u001a\u00020\u00178\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010$\u001a\u00020\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R \u0010)\u001a\b\u0012\u0004\u0012\u00020\u00040%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010&\u001a\u0004\b'\u0010(R \u0010+\u001a\b\u0012\u0004\u0012\u00020\u00040%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010&\u001a\u0004\b*\u0010(R\"\u00103\u001a\u00020,8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010;\u001a\u0002048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010\t\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b-\u0010>\"\u0004\b?\u0010@R\"\u0010D\u001a\u0002048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bA\u00106\u001a\u0004\bB\u00108\"\u0004\bC\u0010:R\"\u0010H\u001a\u0002048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bE\u00106\u001a\u0004\bF\u00108\"\u0004\bG\u0010:R\"\u0010P\u001a\u00020I8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010W\u001a\u00020Q8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b \u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR$\u0010_\u001a\u0004\u0018\u00010X8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R$\u0010f\u001a\u0004\u0018\u00010`8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bL\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\"\u0010i\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010=\u001a\u0004\bg\u0010>\"\u0004\bh\u0010@R\"\u0010p\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bS\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR$\u0010w\u001a\u0004\u0018\u00010q8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b/\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR$\u0010~\u001a\u0004\u0018\u00010x8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bB\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R,\u0010\u0083\u0001\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010\u007f8\u0000@\u0000X\u0080\u000e¢\u0006\u0014\n\u0004\bF\u0010&\u001a\u0004\bY\u0010(\"\u0006\b\u0081\u0001\u0010\u0082\u0001R.\u0010\u0088\u0001\u001a\t\u0012\u0005\u0012\u00030\u0084\u00010\u007f8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b\u0085\u0001\u0010&\u001a\u0005\b\u0086\u0001\u0010(\"\u0006\b\u0087\u0001\u0010\u0082\u0001R)\u0010\u008e\u0001\u001a\u00030\u0089\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b'\u0010\u008a\u0001\u001a\u0006\b\u0085\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R)\u0010\u0095\u0001\u001a\u00030\u008f\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0005\bE\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R*\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u0096\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b*\u0010\u0097\u0001\u001a\u0005\bA\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R(\u0010¡\u0001\u001a\u00030\u009c\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b\u009d\u0001\u0010\u0012\u001a\u0005\b<\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R(\u0010£\u0001\u001a\u00030\u009c\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b\u0086\u0001\u0010\u0012\u001a\u0005\bJ\u0010\u009e\u0001\"\u0006\b¢\u0001\u0010 \u0001R(\u0010¦\u0001\u001a\u00030\u009c\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0004\b[\u0010\u0012\u001a\u0006\b¤\u0001\u0010\u009e\u0001\"\u0006\b¥\u0001\u0010 \u0001R(\u0010©\u0001\u001a\u00030\u009c\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0004\bg\u0010\u0012\u001a\u0006\b§\u0001\u0010\u009e\u0001\"\u0006\b¨\u0001\u0010 \u0001R(\u0010«\u0001\u001a\u00030\u009c\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0004\bb\u0010\u0012\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\bª\u0001\u0010 \u0001R(\u0010¯\u0001\u001a\u00020\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b¤\u0001\u0010?\u001a\u0006\b\u0090\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R+\u0010¶\u0001\u001a\u0005\u0018\u00010°\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b7\u0010±\u0001\u001a\u0006\b²\u0001\u0010³\u0001\"\u0006\b´\u0001\u0010µ\u0001R+\u0010¸\u0001\u001a\u0005\u0018\u00010·\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0005\b5\u0010º\u0001\"\u0006\b»\u0001\u0010¼\u0001¨\u0006½\u0001"}, d2 = {"Lqb/z$a;", "", "<init>", "()V", "Lqb/w;", "interceptor", "a", "(Lqb/w;)Lqb/z$a;", "Lqb/b;", "authenticator", "b", "(Lqb/b;)Lqb/z$a;", "", "timeout", "Ljava/util/concurrent/TimeUnit;", "unit", "d", "(JLjava/util/concurrent/TimeUnit;)Lqb/z$a;", "I", "N", "Lqb/z;", "c", "()Lqb/z;", "Lqb/p;", "Lqb/p;", "n", "()Lqb/p;", "setDispatcher$okhttp", "(Lqb/p;)V", "dispatcher", "Lqb/k;", "Lqb/k;", "k", "()Lqb/k;", "setConnectionPool$okhttp", "(Lqb/k;)V", "connectionPool", "", "Ljava/util/List;", "t", "()Ljava/util/List;", "interceptors", "v", "networkInterceptors", "Lqb/r$c;", "e", "Lqb/r$c;", "p", "()Lqb/r$c;", "setEventListenerFactory$okhttp", "(Lqb/r$c;)V", "eventListenerFactory", "", "f", "Z", "C", "()Z", "setRetryOnConnectionFailure$okhttp", "(Z)V", "retryOnConnectionFailure", "g", "Lqb/b;", "()Lqb/b;", "J", "(Lqb/b;)V", "h", "q", "setFollowRedirects$okhttp", "followRedirects", "i", "r", "setFollowSslRedirects$okhttp", "followSslRedirects", "Lqb/n;", "j", "Lqb/n;", "m", "()Lqb/n;", "setCookieJar$okhttp", "(Lqb/n;)V", "cookieJar", "Lqb/q;", "Lqb/q;", "o", "()Lqb/q;", "setDns$okhttp", "(Lqb/q;)V", "dns", "Ljava/net/Proxy;", "l", "Ljava/net/Proxy;", "y", "()Ljava/net/Proxy;", "setProxy$okhttp", "(Ljava/net/Proxy;)V", "proxy", "Ljava/net/ProxySelector;", "Ljava/net/ProxySelector;", "A", "()Ljava/net/ProxySelector;", "setProxySelector$okhttp", "(Ljava/net/ProxySelector;)V", "proxySelector", "z", "setProxyAuthenticator$okhttp", "proxyAuthenticator", "Ljavax/net/SocketFactory;", "Ljavax/net/SocketFactory;", "E", "()Ljavax/net/SocketFactory;", "setSocketFactory$okhttp", "(Ljavax/net/SocketFactory;)V", "socketFactory", "Ljavax/net/ssl/SSLSocketFactory;", "Ljavax/net/ssl/SSLSocketFactory;", "F", "()Ljavax/net/ssl/SSLSocketFactory;", "setSslSocketFactoryOrNull$okhttp", "(Ljavax/net/ssl/SSLSocketFactory;)V", "sslSocketFactoryOrNull", "Ljavax/net/ssl/X509TrustManager;", "Ljavax/net/ssl/X509TrustManager;", "H", "()Ljavax/net/ssl/X509TrustManager;", "setX509TrustManagerOrNull$okhttp", "(Ljavax/net/ssl/X509TrustManager;)V", "x509TrustManagerOrNull", "", "Lqb/l;", "setConnectionSpecs$okhttp", "(Ljava/util/List;)V", "connectionSpecs", "Lqb/A;", "s", "x", "setProtocols$okhttp", "protocols", "Ljavax/net/ssl/HostnameVerifier;", "Ljavax/net/ssl/HostnameVerifier;", "()Ljavax/net/ssl/HostnameVerifier;", "setHostnameVerifier$okhttp", "(Ljavax/net/ssl/HostnameVerifier;)V", "hostnameVerifier", "Lqb/g;", "u", "Lqb/g;", "()Lqb/g;", "setCertificatePinner$okhttp", "(Lqb/g;)V", "certificatePinner", "LCb/c;", "LCb/c;", "()LCb/c;", "setCertificateChainCleaner$okhttp", "(LCb/c;)V", "certificateChainCleaner", "", "w", "()I", "setCallTimeout$okhttp", "(I)V", "callTimeout", "K", "connectTimeout", "B", "L", "readTimeout", "G", "M", "writeTimeout", "setPingInterval$okhttp", "pingInterval", "()J", "setMinWebSocketMessageToCompress$okhttp", "(J)V", "minWebSocketMessageToCompress", "Lvb/h;", "Lvb/h;", "D", "()Lvb/h;", "setRouteDatabase$okhttp", "(Lvb/h;)V", "routeDatabase", "Lqb/c;", "cache", "Lqb/c;", "()Lqb/c;", "setCache$okhttp", "(Lqb/c;)V", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: A, reason: from kotlin metadata */
        private int pingInterval;

        /* JADX INFO: renamed from: B, reason: from kotlin metadata */
        private long minWebSocketMessageToCompress;

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        private h routeDatabase;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private p dispatcher = new p();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private k connectionPool = new k();

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final List<w> interceptors = new ArrayList();

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final List<w> networkInterceptors = new ArrayList();

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private r.c eventListenerFactory = d.g(r.b);

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private boolean retryOnConnectionFailure = true;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private InterfaceC1566b authenticator;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private boolean followRedirects;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private boolean followSslRedirects;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private n cookieJar;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        private q dns;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        private Proxy proxy;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        private ProxySelector proxySelector;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        private InterfaceC1566b proxyAuthenticator;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        private SocketFactory socketFactory;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        private SSLSocketFactory sslSocketFactoryOrNull;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        private X509TrustManager x509TrustManagerOrNull;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        private List<l> connectionSpecs;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        private List<? extends A> protocols;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        private HostnameVerifier hostnameVerifier;

        /* JADX INFO: renamed from: u, reason: from kotlin metadata */
        private C1571g certificatePinner;

        /* JADX INFO: renamed from: v, reason: from kotlin metadata */
        private c certificateChainCleaner;

        /* JADX INFO: renamed from: w, reason: from kotlin metadata */
        private int callTimeout;

        /* JADX INFO: renamed from: x, reason: from kotlin metadata */
        private int connectTimeout;

        /* JADX INFO: renamed from: y, reason: from kotlin metadata */
        private int readTimeout;

        /* JADX INFO: renamed from: z, reason: from kotlin metadata */
        private int writeTimeout;

        public a() {
            InterfaceC1566b interfaceC1566b = InterfaceC1566b.b;
            this.authenticator = interfaceC1566b;
            this.followRedirects = true;
            this.followSslRedirects = true;
            this.cookieJar = n.b;
            this.dns = q.b;
            this.proxyAuthenticator = interfaceC1566b;
            SocketFactory socketFactory = SocketFactory.getDefault();
            C1346t.e(socketFactory, "getDefault()");
            this.socketFactory = socketFactory;
            Companion companion = z.INSTANCE;
            this.connectionSpecs = companion.a();
            this.protocols = companion.b();
            this.hostnameVerifier = Cb.d.a;
            this.certificatePinner = C1571g.d;
            this.connectTimeout = 10000;
            this.readTimeout = 10000;
            this.writeTimeout = 10000;
            this.minWebSocketMessageToCompress = 1024L;
        }

        /* JADX INFO: renamed from: A, reason: from getter */
        public final ProxySelector getProxySelector() {
            return this.proxySelector;
        }

        /* JADX INFO: renamed from: B, reason: from getter */
        public final int getReadTimeout() {
            return this.readTimeout;
        }

        /* JADX INFO: renamed from: C, reason: from getter */
        public final boolean getRetryOnConnectionFailure() {
            return this.retryOnConnectionFailure;
        }

        /* JADX INFO: renamed from: D, reason: from getter */
        public final h getRouteDatabase() {
            return this.routeDatabase;
        }

        /* JADX INFO: renamed from: E, reason: from getter */
        public final SocketFactory getSocketFactory() {
            return this.socketFactory;
        }

        /* JADX INFO: renamed from: F, reason: from getter */
        public final SSLSocketFactory getSslSocketFactoryOrNull() {
            return this.sslSocketFactoryOrNull;
        }

        /* JADX INFO: renamed from: G, reason: from getter */
        public final int getWriteTimeout() {
            return this.writeTimeout;
        }

        /* JADX INFO: renamed from: H, reason: from getter */
        public final X509TrustManager getX509TrustManagerOrNull() {
            return this.x509TrustManagerOrNull;
        }

        public final a I(long timeout, TimeUnit unit) {
            C1346t.f(unit, "unit");
            L(d.k("timeout", timeout, unit));
            return this;
        }

        public final void J(InterfaceC1566b interfaceC1566b) {
            C1346t.f(interfaceC1566b, "<set-?>");
            this.authenticator = interfaceC1566b;
        }

        public final void K(int i) {
            this.connectTimeout = i;
        }

        public final void L(int i) {
            this.readTimeout = i;
        }

        public final void M(int i) {
            this.writeTimeout = i;
        }

        public final a N(long timeout, TimeUnit unit) {
            C1346t.f(unit, "unit");
            M(d.k("timeout", timeout, unit));
            return this;
        }

        public final a a(w interceptor) {
            C1346t.f(interceptor, "interceptor");
            t().add(interceptor);
            return this;
        }

        public final a b(InterfaceC1566b authenticator) {
            C1346t.f(authenticator, "authenticator");
            J(authenticator);
            return this;
        }

        public final z c() {
            return new z(this);
        }

        public final a d(long timeout, TimeUnit unit) {
            C1346t.f(unit, "unit");
            K(d.k("timeout", timeout, unit));
            return this;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final InterfaceC1566b getAuthenticator() {
            return this.authenticator;
        }

        public final C1567c f() {
            return null;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final int getCallTimeout() {
            return this.callTimeout;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final c getCertificateChainCleaner() {
            return this.certificateChainCleaner;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final C1571g getCertificatePinner() {
            return this.certificatePinner;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final int getConnectTimeout() {
            return this.connectTimeout;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final k getConnectionPool() {
            return this.connectionPool;
        }

        public final List<l> l() {
            return this.connectionSpecs;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final n getCookieJar() {
            return this.cookieJar;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final p getDispatcher() {
            return this.dispatcher;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final q getDns() {
            return this.dns;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final r.c getEventListenerFactory() {
            return this.eventListenerFactory;
        }

        /* JADX INFO: renamed from: q, reason: from getter */
        public final boolean getFollowRedirects() {
            return this.followRedirects;
        }

        /* JADX INFO: renamed from: r, reason: from getter */
        public final boolean getFollowSslRedirects() {
            return this.followSslRedirects;
        }

        /* JADX INFO: renamed from: s, reason: from getter */
        public final HostnameVerifier getHostnameVerifier() {
            return this.hostnameVerifier;
        }

        public final List<w> t() {
            return this.interceptors;
        }

        /* JADX INFO: renamed from: u, reason: from getter */
        public final long getMinWebSocketMessageToCompress() {
            return this.minWebSocketMessageToCompress;
        }

        public final List<w> v() {
            return this.networkInterceptors;
        }

        /* JADX INFO: renamed from: w, reason: from getter */
        public final int getPingInterval() {
            return this.pingInterval;
        }

        public final List<A> x() {
            return this.protocols;
        }

        /* JADX INFO: renamed from: y, reason: from getter */
        public final Proxy getProxy() {
            return this.proxy;
        }

        /* JADX INFO: renamed from: z, reason: from getter */
        public final InterfaceC1566b getProxyAuthenticator() {
            return this.proxyAuthenticator;
        }
    }

    /* JADX INFO: renamed from: qb.z$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OkHttpClient.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lqb/z$b;", "", "<init>", "()V", "", "Lqb/A;", "DEFAULT_PROTOCOLS", "Ljava/util/List;", "b", "()Ljava/util/List;", "Lqb/l;", "DEFAULT_CONNECTION_SPECS", "a", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final List<l> a() {
            return z.F;
        }

        public final List<A> b() {
            return z.E;
        }

        private Companion() {
        }
    }

    public z(a builder) throws NoSuchAlgorithmException, KeyStoreException {
        ProxySelector proxySelector;
        C1346t.f(builder, "builder");
        this.dispatcher = builder.getDispatcher();
        this.connectionPool = builder.getConnectionPool();
        this.interceptors = d.S(builder.t());
        this.networkInterceptors = d.S(builder.v());
        this.eventListenerFactory = builder.getEventListenerFactory();
        this.retryOnConnectionFailure = builder.getRetryOnConnectionFailure();
        this.authenticator = builder.getAuthenticator();
        this.followRedirects = builder.getFollowRedirects();
        this.followSslRedirects = builder.getFollowSslRedirects();
        this.cookieJar = builder.getCookieJar();
        builder.f();
        this.dns = builder.getDns();
        this.proxy = builder.getProxy();
        if (builder.getProxy() != null) {
            proxySelector = Bb.a.a;
        } else {
            proxySelector = builder.getProxySelector();
            proxySelector = proxySelector == null ? ProxySelector.getDefault() : proxySelector;
            if (proxySelector == null) {
                proxySelector = Bb.a.a;
            }
        }
        this.proxySelector = proxySelector;
        this.proxyAuthenticator = builder.getProxyAuthenticator();
        this.socketFactory = builder.getSocketFactory();
        List<l> listL = builder.l();
        this.connectionSpecs = listL;
        this.protocols = builder.x();
        this.hostnameVerifier = builder.getHostnameVerifier();
        this.callTimeoutMillis = builder.getCallTimeout();
        this.connectTimeoutMillis = builder.getConnectTimeout();
        this.readTimeoutMillis = builder.getReadTimeout();
        this.writeTimeoutMillis = builder.getWriteTimeout();
        this.pingIntervalMillis = builder.getPingInterval();
        this.minWebSocketMessageToCompress = builder.getMinWebSocketMessageToCompress();
        h routeDatabase = builder.getRouteDatabase();
        this.routeDatabase = routeDatabase == null ? new h() : routeDatabase;
        if (listL == null || !listL.isEmpty()) {
            Iterator<T> it = listL.iterator();
            while (it.hasNext()) {
                if (((l) it.next()).getIsTls()) {
                    if (builder.getSslSocketFactoryOrNull() != null) {
                        this.sslSocketFactoryOrNull = builder.getSslSocketFactoryOrNull();
                        c certificateChainCleaner = builder.getCertificateChainCleaner();
                        C1346t.c(certificateChainCleaner);
                        this.certificateChainCleaner = certificateChainCleaner;
                        X509TrustManager x509TrustManagerOrNull = builder.getX509TrustManagerOrNull();
                        C1346t.c(x509TrustManagerOrNull);
                        this.x509TrustManager = x509TrustManagerOrNull;
                        C1571g certificatePinner = builder.getCertificatePinner();
                        C1346t.c(certificateChainCleaner);
                        this.certificatePinner = certificatePinner.e(certificateChainCleaner);
                    } else {
                        p080zb.h.Companion companion = p080zb.h.INSTANCE;
                        X509TrustManager x509TrustManagerO = companion.g().o();
                        this.x509TrustManager = x509TrustManagerO;
                        p080zb.h hVarG = companion.g();
                        C1346t.c(x509TrustManagerO);
                        this.sslSocketFactoryOrNull = hVarG.n(x509TrustManagerO);
                        c.Companion companion2 = c.INSTANCE;
                        C1346t.c(x509TrustManagerO);
                        c cVarA = companion2.a(x509TrustManagerO);
                        this.certificateChainCleaner = cVarA;
                        C1571g certificatePinner2 = builder.getCertificatePinner();
                        C1346t.c(cVarA);
                        this.certificatePinner = certificatePinner2.e(cVarA);
                    }
                }
            }
            this.sslSocketFactoryOrNull = null;
            this.certificateChainCleaner = null;
            this.x509TrustManager = null;
            this.certificatePinner = C1571g.d;
        } else {
            this.sslSocketFactoryOrNull = null;
            this.certificateChainCleaner = null;
            this.x509TrustManager = null;
            this.certificatePinner = C1571g.d;
        }
        K();
    }

    private final void K() {
        if (this.interceptors.contains(null)) {
            throw new IllegalStateException(C1346t.n("Null interceptor: ", x()).toString());
        }
        if (this.networkInterceptors.contains(null)) {
            throw new IllegalStateException(C1346t.n("Null network interceptor: ", y()).toString());
        }
        List<l> list = this.connectionSpecs;
        if (list == null || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((l) it.next()).getIsTls()) {
                    if (this.sslSocketFactoryOrNull == null) {
                        throw new IllegalStateException("sslSocketFactory == null");
                    }
                    if (this.certificateChainCleaner == null) {
                        throw new IllegalStateException("certificateChainCleaner == null");
                    }
                    if (this.x509TrustManager == null) {
                        throw new IllegalStateException("x509TrustManager == null");
                    }
                    return;
                }
            }
        }
        if (this.sslSocketFactoryOrNull != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.certificateChainCleaner != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.x509TrustManager != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (!C1346t.a(this.certificatePinner, C1571g.d)) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final List<A> A() {
        return this.protocols;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final Proxy getProxy() {
        return this.proxy;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final InterfaceC1566b getProxyAuthenticator() {
        return this.proxyAuthenticator;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final ProxySelector getProxySelector() {
        return this.proxySelector;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final int getReadTimeoutMillis() {
        return this.readTimeoutMillis;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final boolean getRetryOnConnectionFailure() {
        return this.retryOnConnectionFailure;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final SocketFactory getSocketFactory() {
        return this.socketFactory;
    }

    public final SSLSocketFactory J() {
        SSLSocketFactory sSLSocketFactory = this.sslSocketFactoryOrNull;
        if (sSLSocketFactory != null) {
            return sSLSocketFactory;
        }
        throw new IllegalStateException("CLEARTEXT-only client");
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final int getWriteTimeoutMillis() {
        return this.writeTimeoutMillis;
    }

    @Override // p050qb.InterfaceC1569e.a
    public InterfaceC1569e b(B request) {
        C1346t.f(request, "request");
        return new e(this, request, false);
    }

    public Object clone() {
        return super.clone();
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final InterfaceC1566b getAuthenticator() {
        return this.authenticator;
    }

    public final C1567c g() {
        return null;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getCallTimeoutMillis() {
        return this.callTimeoutMillis;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final C1571g getCertificatePinner() {
        return this.certificatePinner;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final int getConnectTimeoutMillis() {
        return this.connectTimeoutMillis;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final k getConnectionPool() {
        return this.connectionPool;
    }

    public final List<l> o() {
        return this.connectionSpecs;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final n getCookieJar() {
        return this.cookieJar;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final p getDispatcher() {
        return this.dispatcher;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final q getDns() {
        return this.dns;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final r.c getEventListenerFactory() {
        return this.eventListenerFactory;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final boolean getFollowRedirects() {
        return this.followRedirects;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getFollowSslRedirects() {
        return this.followSslRedirects;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final h getRouteDatabase() {
        return this.routeDatabase;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final HostnameVerifier getHostnameVerifier() {
        return this.hostnameVerifier;
    }

    public final List<w> x() {
        return this.interceptors;
    }

    public final List<w> y() {
        return this.networkInterceptors;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final int getPingIntervalMillis() {
        return this.pingIntervalMillis;
    }

    public z() {
        this(new a());
    }
}
