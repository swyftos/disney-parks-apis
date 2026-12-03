package p050qb;

import Ua.s;
import java.util.concurrent.TimeUnit;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p053rb.d;

/* JADX INFO: renamed from: qb.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CacheControl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0019\u0018\u0000 (2\u00020\u0001:\u0002\u0016\u001aBs\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0007¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00058\u0007¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b \u0010\u001fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b#\u0010\u0017\u001a\u0004\b#\u0010\u0019R\u0017\u0010\u000b\u001a\u00020\u00058\u0007¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b!\u0010\u001fR\u0017\u0010\f\u001a\u00020\u00058\u0007¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\"\u0010\u001fR\u0017\u0010\r\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b$\u0010\u0017\u001a\u0004\b%\u0010\u0019R\u0017\u0010\u000e\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b%\u0010\u0017\u001a\u0004\b$\u0010\u0019R\u0017\u0010\u000f\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b\u0016\u0010\u0019R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lqb/d;", "", "", "noCache", "noStore", "", "maxAgeSeconds", "sMaxAgeSeconds", "isPrivate", "isPublic", "mustRevalidate", "maxStaleSeconds", "minFreshSeconds", "onlyIfCached", "noTransform", "immutable", "", "headerValue", "<init>", "(ZZIIZZZIIZZZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "a", "Z", "h", "()Z", "b", "i", "c", "I", "d", "()I", "l", "e", "f", "g", "j", "k", "m", "Ljava/lang/String;", "n", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1568d {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final C1568d o = new a().d().a();
    public static final C1568d p = new a().e().c(Integer.MAX_VALUE, TimeUnit.SECONDS).a();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean noCache;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean noStore;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int maxAgeSeconds;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int sMaxAgeSeconds;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final boolean isPrivate;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final boolean isPublic;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final boolean mustRevalidate;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final int maxStaleSeconds;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final int minFreshSeconds;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final boolean onlyIfCached;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final boolean noTransform;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final boolean immutable;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private String headerValue;

    /* JADX INFO: renamed from: qb.d$a */
    /* JADX INFO: compiled from: CacheControl.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\tJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0014R\u0016\u0010\u001e\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0014R\u0016\u0010 \u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0014¨\u0006!"}, d2 = {"Lqb/d$a;", "", "<init>", "()V", "", "", "b", "(J)I", "d", "()Lqb/d$a;", "maxStale", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "c", "(ILjava/util/concurrent/TimeUnit;)Lqb/d$a;", "e", "Lqb/d;", "a", "()Lqb/d;", "", "Z", "noCache", "noStore", "I", "maxAgeSeconds", "maxStaleSeconds", "minFreshSeconds", "f", "onlyIfCached", "g", "noTransform", "h", "immutable", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private boolean noCache;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private boolean noStore;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private int maxAgeSeconds = -1;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private int maxStaleSeconds = -1;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private int minFreshSeconds = -1;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private boolean onlyIfCached;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private boolean noTransform;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private boolean immutable;

        private final int b(long j) {
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            return (int) j;
        }

        public final C1568d a() {
            return new C1568d(this.noCache, this.noStore, this.maxAgeSeconds, -1, false, false, false, this.maxStaleSeconds, this.minFreshSeconds, this.onlyIfCached, this.noTransform, this.immutable, null, null);
        }

        public final a c(int maxStale, TimeUnit timeUnit) {
            C1346t.f(timeUnit, "timeUnit");
            if (maxStale < 0) {
                throw new IllegalArgumentException(C1346t.n("maxStale < 0: ", Integer.valueOf(maxStale)).toString());
            }
            this.maxStaleSeconds = b(timeUnit.toSeconds(maxStale));
            return this;
        }

        public final a d() {
            this.noCache = true;
            return this;
        }

        public final a e() {
            this.onlyIfCached = true;
            return this;
        }
    }

    /* JADX INFO: renamed from: qb.d$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CacheControl.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u0006*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Lqb/d$b;", "", "<init>", "()V", "", "characters", "", "startIndex", "a", "(Ljava/lang/String;Ljava/lang/String;I)I", "Lqb/u;", "headers", "Lqb/d;", "b", "(Lqb/u;)Lqb/d;", "FORCE_CACHE", "Lqb/d;", "FORCE_NETWORK", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        private final int a(String str, String str2, int i) {
            int length = str.length();
            while (i < length) {
                int i2 = i + 1;
                if (s.S(str2, str.charAt(i), false, 2, null)) {
                    return i;
                }
                i = i2;
            }
            return str.length();
        }

        /* JADX WARN: Code duplicated, block: B:15:0x004d  */
        /* JADX WARN: Code duplicated, block: B:21:0x007c  */
        /* JADX WARN: Code duplicated, block: B:39:0x0106  */
        /* JADX WARN: Code duplicated, block: B:42:0x0114  */
        /* JADX WARN: Code duplicated, block: B:54:0x0156  */
        /* JADX WARN: Code duplicated, block: B:57:0x0164  */
        /* JADX WARN: Code duplicated, block: B:75:0x00e1 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:76:0x00f1 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:77:0x00d9 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:78:0x0191 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:79:0x00e9 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:80:0x011c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:81:0x012c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:82:0x013c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:83:0x016d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:84:0x017f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:85:0x00fe A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:86:0x00f9 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:87:0x010e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:88:0x014e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:89:0x015e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:90:0x0189 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:91:0x0177 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:92:0x0146 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:93:0x0134 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:94:0x0124 A[SYNTHETIC] */
        public final C1568d b(u headers) {
            int iA;
            int iA2;
            String string;
            boolean z;
            String string2;
            u headers2 = headers;
            C1346t.f(headers2, "headers");
            int size = headers2.size();
            boolean z2 = true;
            boolean z3 = true;
            int i = 0;
            String str = null;
            boolean z4 = false;
            boolean z5 = false;
            int iV = -1;
            int iV2 = -1;
            boolean z6 = false;
            boolean z7 = false;
            boolean z10 = false;
            int iV3 = -1;
            int iV4 = -1;
            boolean z11 = false;
            boolean z12 = false;
            boolean z13 = false;
            while (i < size) {
                int i2 = i + 1;
                String strD = headers2.d(i);
                String strI = headers2.i(i);
                if (s.z(strD, "Cache-Control", z2)) {
                    if (str == null) {
                        str = strI;
                    }
                    iA = 0;
                    while (iA < strI.length()) {
                        iA2 = a(strI, "=,;", iA);
                        String strSubstring = strI.substring(iA, iA2);
                        C1346t.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        string = s.d1(strSubstring).toString();
                        z = z2;
                        if (iA2 != strI.length() || strI.charAt(iA2) == ',' || strI.charAt(iA2) == ';') {
                            strI = strI;
                            iA = iA2 + 1;
                            string2 = null;
                        } else {
                            int iD = d.D(strI, iA2 + 1);
                            if (iD >= strI.length() || strI.charAt(iD) != '\"') {
                                strI = strI;
                                iA = a(strI, ",;", iD);
                                String strSubstring2 = strI.substring(iD, iA);
                                C1346t.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                                string2 = s.d1(strSubstring2).toString();
                            } else {
                                int i3 = iD + 1;
                                String str2 = strI;
                                int iF0 = s.f0(str2, '\"', i3, false, 4, null);
                                strI = str2;
                                String strSubstring3 = strI.substring(i3, iF0);
                                C1346t.e(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                                iA = iF0 + 1;
                                string2 = strSubstring3;
                            }
                        }
                        if (s.z("no-cache", string, z)) {
                            z4 = z;
                            z2 = z4;
                        } else if (s.z("no-store", string, z)) {
                            z5 = z;
                            z2 = z5;
                        } else {
                            if (s.z("max-age", string, z)) {
                                iV = d.V(string2, -1);
                            } else if (s.z("s-maxage", string, z)) {
                                iV2 = d.V(string2, -1);
                            } else if (s.z("private", string, z)) {
                                z6 = z;
                                z2 = z6;
                            } else if (s.z("public", string, z)) {
                                z7 = z;
                                z2 = z7;
                            } else if (s.z("must-revalidate", string, z)) {
                                z10 = z;
                                z2 = z10;
                            } else if (s.z("max-stale", string, z)) {
                                iV3 = d.V(string2, Integer.MAX_VALUE);
                            } else if (s.z("min-fresh", string, z)) {
                                iV4 = d.V(string2, -1);
                            } else if (s.z("only-if-cached", string, z)) {
                                z11 = z;
                                z2 = z11;
                            } else if (s.z("no-transform", string, z)) {
                                z12 = z;
                                z2 = z12;
                            } else if (s.z("immutable", string, z)) {
                                z13 = z;
                                z2 = z13;
                            }
                            z2 = z;
                        }
                    }
                    headers2 = headers;
                    i = i2;
                } else {
                    if (s.z(strD, "Pragma", z2)) {
                    }
                    headers2 = headers;
                    i = i2;
                }
                z3 = false;
                iA = 0;
                while (iA < strI.length()) {
                    iA2 = a(strI, "=,;", iA);
                    String strSubstring4 = strI.substring(iA, iA2);
                    C1346t.e(strSubstring4, "this as java.lang.String…ing(startIndex, endIndex)");
                    string = s.d1(strSubstring4).toString();
                    z = z2;
                    if (iA2 != strI.length()) {
                        strI = strI;
                        iA = iA2 + 1;
                        string2 = null;
                    } else {
                        strI = strI;
                        iA = iA2 + 1;
                        string2 = null;
                    }
                    if (s.z("no-cache", string, z)) {
                        z4 = z;
                        z2 = z4;
                    } else if (s.z("no-store", string, z)) {
                        z5 = z;
                        z2 = z5;
                    } else {
                        if (s.z("max-age", string, z)) {
                            iV = d.V(string2, -1);
                        } else if (s.z("s-maxage", string, z)) {
                            iV2 = d.V(string2, -1);
                        } else if (s.z("private", string, z)) {
                            z6 = z;
                            z2 = z6;
                        } else if (s.z("public", string, z)) {
                            z7 = z;
                            z2 = z7;
                        } else if (s.z("must-revalidate", string, z)) {
                            z10 = z;
                            z2 = z10;
                        } else if (s.z("max-stale", string, z)) {
                            iV3 = d.V(string2, Integer.MAX_VALUE);
                        } else if (s.z("min-fresh", string, z)) {
                            iV4 = d.V(string2, -1);
                        } else if (s.z("only-if-cached", string, z)) {
                            z11 = z;
                            z2 = z11;
                        } else if (s.z("no-transform", string, z)) {
                            z12 = z;
                            z2 = z12;
                        } else if (s.z("immutable", string, z)) {
                            z13 = z;
                            z2 = z13;
                        }
                        z2 = z;
                    }
                }
                headers2 = headers;
                i = i2;
            }
            return new C1568d(z4, z5, iV, iV2, z6, z7, z10, iV3, iV4, z11, z12, z13, !z3 ? null : str, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ C1568d(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z10, String str, C1338k c1338k) {
        this(z, z2, i, i2, z3, z4, z5, i3, i4, z6, z7, z10, str);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getImmutable() {
        return this.immutable;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsPrivate() {
        return this.isPrivate;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsPublic() {
        return this.isPublic;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getMaxAgeSeconds() {
        return this.maxAgeSeconds;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getMaxStaleSeconds() {
        return this.maxStaleSeconds;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getMinFreshSeconds() {
        return this.minFreshSeconds;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getMustRevalidate() {
        return this.mustRevalidate;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getNoCache() {
        return this.noCache;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getNoStore() {
        return this.noStore;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getNoTransform() {
        return this.noTransform;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getOnlyIfCached() {
        return this.onlyIfCached;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getSMaxAgeSeconds() {
        return this.sMaxAgeSeconds;
    }

    public String toString() {
        String str = this.headerValue;
        if (str != null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        if (getNoCache()) {
            sb2.append("no-cache, ");
        }
        if (getNoStore()) {
            sb2.append("no-store, ");
        }
        if (getMaxAgeSeconds() != -1) {
            sb2.append("max-age=");
            sb2.append(getMaxAgeSeconds());
            sb2.append(", ");
        }
        if (getSMaxAgeSeconds() != -1) {
            sb2.append("s-maxage=");
            sb2.append(getSMaxAgeSeconds());
            sb2.append(", ");
        }
        if (getIsPrivate()) {
            sb2.append("private, ");
        }
        if (getIsPublic()) {
            sb2.append("public, ");
        }
        if (getMustRevalidate()) {
            sb2.append("must-revalidate, ");
        }
        if (getMaxStaleSeconds() != -1) {
            sb2.append("max-stale=");
            sb2.append(getMaxStaleSeconds());
            sb2.append(", ");
        }
        if (getMinFreshSeconds() != -1) {
            sb2.append("min-fresh=");
            sb2.append(getMinFreshSeconds());
            sb2.append(", ");
        }
        if (getOnlyIfCached()) {
            sb2.append("only-if-cached, ");
        }
        if (getNoTransform()) {
            sb2.append("no-transform, ");
        }
        if (getImmutable()) {
            sb2.append("immutable, ");
        }
        if (sb2.length() == 0) {
            return "";
        }
        sb2.delete(sb2.length() - 2, sb2.length());
        String string = sb2.toString();
        C1346t.e(string, "StringBuilder().apply(builderAction).toString()");
        this.headerValue = string;
        return string;
    }

    private C1568d(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z10, String str) {
        this.noCache = z;
        this.noStore = z2;
        this.maxAgeSeconds = i;
        this.sMaxAgeSeconds = i2;
        this.isPrivate = z3;
        this.isPublic = z4;
        this.mustRevalidate = z5;
        this.maxStaleSeconds = i3;
        this.minFreshSeconds = i4;
        this.onlyIfCached = z6;
        this.noTransform = z7;
        this.immutable = z10;
        this.headerValue = str;
    }
}
