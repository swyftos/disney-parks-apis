package ei0;

import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.newrelic.com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: loaded from: classes4.dex */
public final class n {
    public static final com.newrelic.com.google.gson.x<BigInteger> A;
    public static final com.newrelic.com.google.gson.y B;
    public static final com.newrelic.com.google.gson.x<StringBuilder> C;
    public static final com.newrelic.com.google.gson.y D;
    public static final com.newrelic.com.google.gson.x<StringBuffer> E;
    public static final com.newrelic.com.google.gson.y F;
    public static final com.newrelic.com.google.gson.x<URL> G;
    public static final com.newrelic.com.google.gson.y H;
    public static final com.newrelic.com.google.gson.x<URI> I;
    public static final com.newrelic.com.google.gson.y J;
    public static final com.newrelic.com.google.gson.x<InetAddress> K;
    public static final com.newrelic.com.google.gson.y L;
    public static final com.newrelic.com.google.gson.x<UUID> M;
    public static final com.newrelic.com.google.gson.y N;
    public static final com.newrelic.com.google.gson.x<Currency> O;
    public static final com.newrelic.com.google.gson.y P;
    public static final com.newrelic.com.google.gson.x<Calendar> Q;
    public static final com.newrelic.com.google.gson.y R;
    public static final com.newrelic.com.google.gson.x<Locale> S;
    public static final com.newrelic.com.google.gson.y T;
    public static final com.newrelic.com.google.gson.x<com.newrelic.com.google.gson.k> U;
    public static final com.newrelic.com.google.gson.y V;
    public static final com.newrelic.com.google.gson.y W;
    public static final com.newrelic.com.google.gson.x<Class> a;
    public static final com.newrelic.com.google.gson.y b;
    public static final com.newrelic.com.google.gson.x<BitSet> c;
    public static final com.newrelic.com.google.gson.y d;
    public static final com.newrelic.com.google.gson.x<Boolean> e;
    public static final com.newrelic.com.google.gson.x<Boolean> f;
    public static final com.newrelic.com.google.gson.y g;
    public static final com.newrelic.com.google.gson.x<Number> h;
    public static final com.newrelic.com.google.gson.y i;
    public static final com.newrelic.com.google.gson.x<Number> j;
    public static final com.newrelic.com.google.gson.y k;
    public static final com.newrelic.com.google.gson.x<Number> l;
    public static final com.newrelic.com.google.gson.y m;
    public static final com.newrelic.com.google.gson.x<AtomicInteger> n;
    public static final com.newrelic.com.google.gson.y o;
    public static final com.newrelic.com.google.gson.x<AtomicBoolean> p;
    public static final com.newrelic.com.google.gson.y q;
    public static final com.newrelic.com.google.gson.x<AtomicIntegerArray> r;
    public static final com.newrelic.com.google.gson.y s;
    public static final com.newrelic.com.google.gson.x<Number> t;
    public static final com.newrelic.com.google.gson.x<Number> u;
    public static final com.newrelic.com.google.gson.x<Number> v;
    public static final com.newrelic.com.google.gson.x<Character> w;
    public static final com.newrelic.com.google.gson.y x;
    public static final com.newrelic.com.google.gson.x<String> y;
    public static final com.newrelic.com.google.gson.x<BigDecimal> z;

    class a extends com.newrelic.com.google.gson.x<AtomicIntegerArray> {
        a() {
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicIntegerArray b(ii0.a aVar) throws IOException {
            ArrayList arrayList = new ArrayList();
            aVar.b();
            while (aVar.Q()) {
                try {
                    arrayList.add(Integer.valueOf(aVar.i0()));
                } catch (NumberFormatException e) {
                    throw new com.newrelic.com.google.gson.t(e);
                }
            }
            aVar.H();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i = 0; i < size; i++) {
                atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, AtomicIntegerArray atomicIntegerArray) throws IOException {
            cVar.q();
            int length = atomicIntegerArray.length();
            for (int i = 0; i < length; i++) {
                cVar.z0(atomicIntegerArray.get(i));
            }
            cVar.H();
        }
    }

    static /* synthetic */ class a0 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ii0.b.values().length];
            a = iArr;
            try {
                iArr[ii0.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ii0.b.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ii0.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ii0.b.NULL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ii0.b.BEGIN_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ii0.b.BEGIN_OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ii0.b.END_DOCUMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[ii0.b.NAME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[ii0.b.END_OBJECT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[ii0.b.END_ARRAY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    class b extends com.newrelic.com.google.gson.x<Number> {
        b() {
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(ii0.a aVar) throws IOException {
            if (aVar.z0() == ii0.b.NULL) {
                aVar.o0();
                return null;
            }
            try {
                return Long.valueOf(aVar.j0());
            } catch (NumberFormatException e) {
                throw new com.newrelic.com.google.gson.t(e);
            }
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, Number number) throws IOException {
            cVar.I0(number);
        }
    }

    class b0 extends com.newrelic.com.google.gson.x<Boolean> {
        b0() {
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Boolean b(ii0.a aVar) throws IOException {
            ii0.b bVarZ0 = aVar.z0();
            if (bVarZ0 != ii0.b.NULL) {
                return bVarZ0 == ii0.b.STRING ? Boolean.valueOf(Boolean.parseBoolean(aVar.u0())) : Boolean.valueOf(aVar.b0());
            }
            aVar.o0();
            return null;
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, Boolean bool) throws IOException {
            cVar.H0(bool);
        }
    }

    class c extends com.newrelic.com.google.gson.x<Number> {
        c() {
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(ii0.a aVar) throws IOException {
            if (aVar.z0() != ii0.b.NULL) {
                return Float.valueOf((float) aVar.d0());
            }
            aVar.o0();
            return null;
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, Number number) throws IOException {
            cVar.I0(number);
        }
    }

    class c0 extends com.newrelic.com.google.gson.x<Boolean> {
        c0() {
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Boolean b(ii0.a aVar) throws IOException {
            if (aVar.z0() != ii0.b.NULL) {
                return Boolean.valueOf(aVar.u0());
            }
            aVar.o0();
            return null;
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, Boolean bool) throws IOException {
            cVar.L0(bool == null ? SafeJsonPrimitive.NULL_STRING : bool.toString());
        }
    }

    class d extends com.newrelic.com.google.gson.x<Number> {
        d() {
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(ii0.a aVar) throws IOException {
            if (aVar.z0() != ii0.b.NULL) {
                return Double.valueOf(aVar.d0());
            }
            aVar.o0();
            return null;
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, Number number) throws IOException {
            cVar.I0(number);
        }
    }

    class d0 extends com.newrelic.com.google.gson.x<Number> {
        d0() {
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(ii0.a aVar) throws IOException {
            if (aVar.z0() == ii0.b.NULL) {
                aVar.o0();
                return null;
            }
            try {
                return Byte.valueOf((byte) aVar.i0());
            } catch (NumberFormatException e) {
                throw new com.newrelic.com.google.gson.t(e);
            }
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, Number number) throws IOException {
            cVar.I0(number);
        }
    }

    class e extends com.newrelic.com.google.gson.x<Character> {
        e() {
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Character b(ii0.a aVar) throws IOException {
            if (aVar.z0() == ii0.b.NULL) {
                aVar.o0();
                return null;
            }
            String strU0 = aVar.u0();
            if (strU0.length() == 1) {
                return Character.valueOf(strU0.charAt(0));
            }
            throw new com.newrelic.com.google.gson.t("Expecting character, got: " + strU0);
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, Character ch) throws IOException {
            cVar.L0(ch == null ? null : String.valueOf(ch));
        }
    }

    class e0 extends com.newrelic.com.google.gson.x<Number> {
        e0() {
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(ii0.a aVar) throws IOException {
            if (aVar.z0() == ii0.b.NULL) {
                aVar.o0();
                return null;
            }
            try {
                return Short.valueOf((short) aVar.i0());
            } catch (NumberFormatException e) {
                throw new com.newrelic.com.google.gson.t(e);
            }
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, Number number) throws IOException {
            cVar.I0(number);
        }
    }

    class f extends com.newrelic.com.google.gson.x<String> {
        f() {
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public String b(ii0.a aVar) throws IOException {
            ii0.b bVarZ0 = aVar.z0();
            if (bVarZ0 != ii0.b.NULL) {
                return bVarZ0 == ii0.b.BOOLEAN ? Boolean.toString(aVar.b0()) : aVar.u0();
            }
            aVar.o0();
            return null;
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, String str) throws IOException {
            cVar.L0(str);
        }
    }

    class f0 extends com.newrelic.com.google.gson.x<Number> {
        f0() {
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(ii0.a aVar) throws IOException {
            if (aVar.z0() == ii0.b.NULL) {
                aVar.o0();
                return null;
            }
            try {
                return Integer.valueOf(aVar.i0());
            } catch (NumberFormatException e) {
                throw new com.newrelic.com.google.gson.t(e);
            }
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, Number number) throws IOException {
            cVar.I0(number);
        }
    }

    class g extends com.newrelic.com.google.gson.x<BigDecimal> {
        g() {
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public BigDecimal b(ii0.a aVar) throws IOException {
            if (aVar.z0() == ii0.b.NULL) {
                aVar.o0();
                return null;
            }
            try {
                return new BigDecimal(aVar.u0());
            } catch (NumberFormatException e) {
                throw new com.newrelic.com.google.gson.t(e);
            }
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, BigDecimal bigDecimal) throws IOException {
            cVar.I0(bigDecimal);
        }
    }

    class g0 extends com.newrelic.com.google.gson.x<AtomicInteger> {
        g0() {
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicInteger b(ii0.a aVar) throws IOException {
            try {
                return new AtomicInteger(aVar.i0());
            } catch (NumberFormatException e) {
                throw new com.newrelic.com.google.gson.t(e);
            }
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, AtomicInteger atomicInteger) throws IOException {
            cVar.z0(atomicInteger.get());
        }
    }

    class h extends com.newrelic.com.google.gson.x<BigInteger> {
        h() {
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public BigInteger b(ii0.a aVar) throws IOException {
            if (aVar.z0() == ii0.b.NULL) {
                aVar.o0();
                return null;
            }
            try {
                return new BigInteger(aVar.u0());
            } catch (NumberFormatException e) {
                throw new com.newrelic.com.google.gson.t(e);
            }
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, BigInteger bigInteger) throws IOException {
            cVar.I0(bigInteger);
        }
    }

    class h0 extends com.newrelic.com.google.gson.x<AtomicBoolean> {
        h0() {
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicBoolean b(ii0.a aVar) throws IOException {
            return new AtomicBoolean(aVar.b0());
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, AtomicBoolean atomicBoolean) throws IOException {
            cVar.N0(atomicBoolean.get());
        }
    }

    class i extends com.newrelic.com.google.gson.x<StringBuilder> {
        i() {
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public StringBuilder b(ii0.a aVar) throws IOException {
            if (aVar.z0() != ii0.b.NULL) {
                return new StringBuilder(aVar.u0());
            }
            aVar.o0();
            return null;
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, StringBuilder sb) throws IOException {
            cVar.L0(sb == null ? null : sb.toString());
        }
    }

    private static final class i0<T extends Enum<T>> extends com.newrelic.com.google.gson.x<T> {
        private final Map<String, T> a = new HashMap();
        private final Map<T, String> b = new HashMap();

        class a implements PrivilegedAction<Void> {
            final /* synthetic */ Field a;

            a(Field field) {
                this.a = field;
            }

            @Override // java.security.PrivilegedAction
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void run() {
                this.a.setAccessible(true);
                return null;
            }
        }

        public i0(Class<T> cls) {
            try {
                for (Field field : cls.getDeclaredFields()) {
                    if (field.isEnumConstant()) {
                        AccessController.doPrivileged(new a(field));
                        Enum r4 = (Enum) field.get(null);
                        String strName = r4.name();
                        ci0.c cVar = (ci0.c) field.getAnnotation(ci0.c.class);
                        if (cVar != null) {
                            strName = cVar.value();
                            for (String str : cVar.alternate()) {
                                this.a.put(str, (T) r4);
                            }
                        }
                        this.a.put(strName, (T) r4);
                        this.b.put((T) r4, strName);
                    }
                }
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public T b(ii0.a aVar) throws IOException {
            if (aVar.z0() != ii0.b.NULL) {
                return this.a.get(aVar.u0());
            }
            aVar.o0();
            return null;
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, T t) throws IOException {
            cVar.L0(t == null ? null : this.b.get(t));
        }
    }

    class j extends com.newrelic.com.google.gson.x<StringBuffer> {
        j() {
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public StringBuffer b(ii0.a aVar) throws IOException {
            if (aVar.z0() != ii0.b.NULL) {
                return new StringBuffer(aVar.u0());
            }
            aVar.o0();
            return null;
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, StringBuffer stringBuffer) throws IOException {
            cVar.L0(stringBuffer == null ? null : stringBuffer.toString());
        }
    }

    class k extends com.newrelic.com.google.gson.x<Class> {
        k() {
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Class b(ii0.a aVar) throws IOException {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, Class cls) throws IOException {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
        }
    }

    class l extends com.newrelic.com.google.gson.x<URL> {
        l() {
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public URL b(ii0.a aVar) throws IOException {
            if (aVar.z0() == ii0.b.NULL) {
                aVar.o0();
                return null;
            }
            String strU0 = aVar.u0();
            if (SafeJsonPrimitive.NULL_STRING.equals(strU0)) {
                return null;
            }
            return new URL(strU0);
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, URL url) throws IOException {
            cVar.L0(url == null ? null : url.toExternalForm());
        }
    }

    class m extends com.newrelic.com.google.gson.x<URI> {
        m() {
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public URI b(ii0.a aVar) throws IOException {
            if (aVar.z0() == ii0.b.NULL) {
                aVar.o0();
                return null;
            }
            try {
                String strU0 = aVar.u0();
                if (SafeJsonPrimitive.NULL_STRING.equals(strU0)) {
                    return null;
                }
                return new URI(strU0);
            } catch (URISyntaxException e) {
                throw new com.newrelic.com.google.gson.l(e);
            }
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, URI uri) throws IOException {
            cVar.L0(uri == null ? null : uri.toASCIIString());
        }
    }

    /* JADX INFO: renamed from: ei0.n$n, reason: collision with other inner class name */
    class C0020n extends com.newrelic.com.google.gson.x<InetAddress> {
        C0020n() {
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public InetAddress b(ii0.a aVar) throws IOException {
            if (aVar.z0() != ii0.b.NULL) {
                return InetAddress.getByName(aVar.u0());
            }
            aVar.o0();
            return null;
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, InetAddress inetAddress) throws IOException {
            cVar.L0(inetAddress == null ? null : inetAddress.getHostAddress());
        }
    }

    class o extends com.newrelic.com.google.gson.x<UUID> {
        o() {
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public UUID b(ii0.a aVar) throws IOException {
            if (aVar.z0() != ii0.b.NULL) {
                return UUID.fromString(aVar.u0());
            }
            aVar.o0();
            return null;
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, UUID uuid) throws IOException {
            cVar.L0(uuid == null ? null : uuid.toString());
        }
    }

    class p extends com.newrelic.com.google.gson.x<Currency> {
        p() {
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Currency b(ii0.a aVar) throws IOException {
            return Currency.getInstance(aVar.u0());
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, Currency currency) throws IOException {
            cVar.L0(currency.getCurrencyCode());
        }
    }

    class q extends com.newrelic.com.google.gson.x<Calendar> {
        q() {
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Calendar b(ii0.a aVar) throws IOException {
            if (aVar.z0() == ii0.b.NULL) {
                aVar.o0();
                return null;
            }
            aVar.n();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (aVar.z0() != ii0.b.END_OBJECT) {
                String strM0 = aVar.m0();
                int iI0 = aVar.i0();
                if ("year".equals(strM0)) {
                    i = iI0;
                } else if ("month".equals(strM0)) {
                    i2 = iI0;
                } else if ("dayOfMonth".equals(strM0)) {
                    i3 = iI0;
                } else if ("hourOfDay".equals(strM0)) {
                    i4 = iI0;
                } else if ("minute".equals(strM0)) {
                    i5 = iI0;
                } else if ("second".equals(strM0)) {
                    i6 = iI0;
                }
            }
            aVar.K();
            return new GregorianCalendar(i, i2, i3, i4, i5, i6);
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, Calendar calendar) throws IOException {
            if (calendar == null) {
                cVar.b0();
                return;
            }
            cVar.E();
            cVar.V("year");
            cVar.z0(calendar.get(1));
            cVar.V("month");
            cVar.z0(calendar.get(2));
            cVar.V("dayOfMonth");
            cVar.z0(calendar.get(5));
            cVar.V("hourOfDay");
            cVar.z0(calendar.get(11));
            cVar.V("minute");
            cVar.z0(calendar.get(12));
            cVar.V("second");
            cVar.z0(calendar.get(13));
            cVar.K();
        }
    }

    class r extends com.newrelic.com.google.gson.x<Locale> {
        r() {
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Locale b(ii0.a aVar) throws IOException {
            if (aVar.z0() == ii0.b.NULL) {
                aVar.o0();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(aVar.u0(), ComposeSessionReplayConstants.CacheKeys.SEPARATOR);
            String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            if (strNextToken2 == null && strNextToken3 == null) {
                return new Locale(strNextToken);
            }
            return strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, Locale locale) throws IOException {
            cVar.L0(locale == null ? null : locale.toString());
        }
    }

    class s extends com.newrelic.com.google.gson.x<com.newrelic.com.google.gson.k> {
        s() {
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public com.newrelic.com.google.gson.k b(ii0.a aVar) throws IOException {
            if (aVar instanceof ei0.f) {
                return ((ei0.f) aVar).u1();
            }
            switch (a0.a[aVar.z0().ordinal()]) {
                case 1:
                    return new com.newrelic.com.google.gson.q(new di0.g(aVar.u0()));
                case 2:
                    return new com.newrelic.com.google.gson.q(Boolean.valueOf(aVar.b0()));
                case 3:
                    return new com.newrelic.com.google.gson.q(aVar.u0());
                case 4:
                    aVar.o0();
                    return com.newrelic.com.google.gson.m.a;
                case AgentLog.DEBUG /* 5 */:
                    com.newrelic.com.google.gson.h hVar = new com.newrelic.com.google.gson.h();
                    aVar.b();
                    while (aVar.Q()) {
                        hVar.q(b(aVar));
                    }
                    aVar.H();
                    return hVar;
                case 6:
                    com.newrelic.com.google.gson.n nVar = new com.newrelic.com.google.gson.n();
                    aVar.n();
                    while (aVar.Q()) {
                        nVar.q(aVar.m0(), b(aVar));
                    }
                    aVar.K();
                    return nVar;
                default:
                    throw new IllegalArgumentException();
            }
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, com.newrelic.com.google.gson.k kVar) throws IOException {
            if (kVar == null || kVar.l()) {
                cVar.b0();
                return;
            }
            if (kVar.p()) {
                com.newrelic.com.google.gson.q qVarH = kVar.h();
                if (qVarH.v()) {
                    cVar.I0(qVarH.s());
                    return;
                } else if (qVarH.t()) {
                    cVar.N0(qVarH.a());
                    return;
                } else {
                    cVar.L0(qVarH.j());
                    return;
                }
            }
            if (kVar.k()) {
                cVar.q();
                Iterator<com.newrelic.com.google.gson.k> it = kVar.e().iterator();
                while (it.hasNext()) {
                    d(cVar, it.next());
                }
                cVar.H();
                return;
            }
            if (!kVar.o()) {
                throw new IllegalArgumentException("Couldn't write " + kVar.getClass());
            }
            cVar.E();
            for (Map.Entry<String, com.newrelic.com.google.gson.k> entry : kVar.g().entrySet()) {
                cVar.V(entry.getKey());
                d(cVar, entry.getValue());
            }
            cVar.K();
        }
    }

    class t implements com.newrelic.com.google.gson.y {
        t() {
        }

        @Override // com.newrelic.com.google.gson.y
        public <T> com.newrelic.com.google.gson.x<T> a(com.newrelic.com.google.gson.e eVar, TypeToken<T> typeToken) {
            Class<? super T> rawType = typeToken.getRawType();
            if (!Enum.class.isAssignableFrom(rawType) || rawType == Enum.class) {
                return null;
            }
            if (!rawType.isEnum()) {
                rawType = rawType.getSuperclass();
            }
            return new i0(rawType);
        }
    }

    class u implements com.newrelic.com.google.gson.y {
        final /* synthetic */ TypeToken a;
        final /* synthetic */ com.newrelic.com.google.gson.x b;

        u(TypeToken typeToken, com.newrelic.com.google.gson.x xVar) {
            this.a = typeToken;
            this.b = xVar;
        }

        @Override // com.newrelic.com.google.gson.y
        public <T> com.newrelic.com.google.gson.x<T> a(com.newrelic.com.google.gson.e eVar, TypeToken<T> typeToken) {
            if (typeToken.equals(this.a)) {
                return this.b;
            }
            return null;
        }
    }

    class v extends com.newrelic.com.google.gson.x<BitSet> {
        v() {
        }

        /* JADX WARN: Code duplicated, block: B:15:0x002e  */
        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public BitSet b(ii0.a aVar) throws IOException {
            BitSet bitSet = new BitSet();
            aVar.b();
            ii0.b bVarZ0 = aVar.z0();
            int i = 0;
            while (bVarZ0 != ii0.b.END_ARRAY) {
                int i2 = a0.a[bVarZ0.ordinal()];
                boolean zB0 = true;
                if (i2 != 1) {
                    if (i2 == 2) {
                        zB0 = aVar.b0();
                    } else {
                        if (i2 != 3) {
                            throw new com.newrelic.com.google.gson.t("Invalid bitset value type: " + bVarZ0);
                        }
                        String strU0 = aVar.u0();
                        try {
                            if (Integer.parseInt(strU0) == 0) {
                                zB0 = false;
                            }
                        } catch (NumberFormatException unused) {
                            throw new com.newrelic.com.google.gson.t("Error: Expecting: bitset number value (1, 0), Found: " + strU0);
                        }
                    }
                } else if (aVar.i0() == 0) {
                    zB0 = false;
                }
                if (zB0) {
                    bitSet.set(i);
                }
                i++;
                bVarZ0 = aVar.z0();
            }
            aVar.H();
            return bitSet;
        }

        @Override // com.newrelic.com.google.gson.x
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(ii0.c cVar, BitSet bitSet) throws IOException {
            cVar.q();
            int length = bitSet.length();
            for (int i = 0; i < length; i++) {
                cVar.z0(bitSet.get(i) ? 1L : 0L);
            }
            cVar.H();
        }
    }

    class w implements com.newrelic.com.google.gson.y {
        final /* synthetic */ Class a;
        final /* synthetic */ com.newrelic.com.google.gson.x b;

        w(Class cls, com.newrelic.com.google.gson.x xVar) {
            this.a = cls;
            this.b = xVar;
        }

        @Override // com.newrelic.com.google.gson.y
        public <T> com.newrelic.com.google.gson.x<T> a(com.newrelic.com.google.gson.e eVar, TypeToken<T> typeToken) {
            if (typeToken.getRawType() == this.a) {
                return this.b;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.a.getName() + ",adapter=" + this.b + "]";
        }
    }

    class x implements com.newrelic.com.google.gson.y {
        final /* synthetic */ Class a;
        final /* synthetic */ Class b;
        final /* synthetic */ com.newrelic.com.google.gson.x c;

        x(Class cls, Class cls2, com.newrelic.com.google.gson.x xVar) {
            this.a = cls;
            this.b = cls2;
            this.c = xVar;
        }

        @Override // com.newrelic.com.google.gson.y
        public <T> com.newrelic.com.google.gson.x<T> a(com.newrelic.com.google.gson.e eVar, TypeToken<T> typeToken) {
            Class<? super T> rawType = typeToken.getRawType();
            if (rawType == this.a || rawType == this.b) {
                return this.c;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.b.getName() + "+" + this.a.getName() + ",adapter=" + this.c + "]";
        }
    }

    class y implements com.newrelic.com.google.gson.y {
        final /* synthetic */ Class a;
        final /* synthetic */ Class b;
        final /* synthetic */ com.newrelic.com.google.gson.x c;

        y(Class cls, Class cls2, com.newrelic.com.google.gson.x xVar) {
            this.a = cls;
            this.b = cls2;
            this.c = xVar;
        }

        @Override // com.newrelic.com.google.gson.y
        public <T> com.newrelic.com.google.gson.x<T> a(com.newrelic.com.google.gson.e eVar, TypeToken<T> typeToken) {
            Class<? super T> rawType = typeToken.getRawType();
            if (rawType == this.a || rawType == this.b) {
                return this.c;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.a.getName() + "+" + this.b.getName() + ",adapter=" + this.c + "]";
        }
    }

    class z implements com.newrelic.com.google.gson.y {
        final /* synthetic */ Class a;
        final /* synthetic */ com.newrelic.com.google.gson.x b;

        /* JADX INFO: Add missing generic type declarations: [T1] */
        class a<T1> extends com.newrelic.com.google.gson.x<T1> {
            final /* synthetic */ Class a;

            a(Class cls) {
                this.a = cls;
            }

            @Override // com.newrelic.com.google.gson.x
            public T1 b(ii0.a aVar) throws IOException {
                T1 t1 = (T1) z.this.b.b(aVar);
                if (t1 == null || this.a.isInstance(t1)) {
                    return t1;
                }
                throw new com.newrelic.com.google.gson.t("Expected a " + this.a.getName() + " but was " + t1.getClass().getName());
            }

            @Override // com.newrelic.com.google.gson.x
            public void d(ii0.c cVar, T1 t1) throws IOException {
                z.this.b.d(cVar, t1);
            }
        }

        z(Class cls, com.newrelic.com.google.gson.x xVar) {
            this.a = cls;
            this.b = xVar;
        }

        @Override // com.newrelic.com.google.gson.y
        public <T2> com.newrelic.com.google.gson.x<T2> a(com.newrelic.com.google.gson.e eVar, TypeToken<T2> typeToken) {
            Class<? super T2> rawType = typeToken.getRawType();
            if (this.a.isAssignableFrom(rawType)) {
                return new a(rawType);
            }
            return null;
        }

        public String toString() {
            return "Factory[typeHierarchy=" + this.a.getName() + ",adapter=" + this.b + "]";
        }
    }

    static {
        com.newrelic.com.google.gson.x<Class> xVarA = new k().a();
        a = xVarA;
        b = b(Class.class, xVarA);
        com.newrelic.com.google.gson.x<BitSet> xVarA2 = new v().a();
        c = xVarA2;
        d = b(BitSet.class, xVarA2);
        b0 b0Var = new b0();
        e = b0Var;
        f = new c0();
        g = c(Boolean.TYPE, Boolean.class, b0Var);
        d0 d0Var = new d0();
        h = d0Var;
        i = c(Byte.TYPE, Byte.class, d0Var);
        e0 e0Var = new e0();
        j = e0Var;
        k = c(Short.TYPE, Short.class, e0Var);
        f0 f0Var = new f0();
        l = f0Var;
        m = c(Integer.TYPE, Integer.class, f0Var);
        com.newrelic.com.google.gson.x<AtomicInteger> xVarA3 = new g0().a();
        n = xVarA3;
        o = b(AtomicInteger.class, xVarA3);
        com.newrelic.com.google.gson.x<AtomicBoolean> xVarA4 = new h0().a();
        p = xVarA4;
        q = b(AtomicBoolean.class, xVarA4);
        com.newrelic.com.google.gson.x<AtomicIntegerArray> xVarA5 = new a().a();
        r = xVarA5;
        s = b(AtomicIntegerArray.class, xVarA5);
        t = new b();
        u = new c();
        v = new d();
        e eVar = new e();
        w = eVar;
        x = c(Character.TYPE, Character.class, eVar);
        f fVar = new f();
        y = fVar;
        z = new g();
        A = new h();
        B = b(String.class, fVar);
        i iVar = new i();
        C = iVar;
        D = b(StringBuilder.class, iVar);
        j jVar = new j();
        E = jVar;
        F = b(StringBuffer.class, jVar);
        l lVar = new l();
        G = lVar;
        H = b(URL.class, lVar);
        m mVar = new m();
        I = mVar;
        J = b(URI.class, mVar);
        C0020n c0020n = new C0020n();
        K = c0020n;
        L = e(InetAddress.class, c0020n);
        o oVar = new o();
        M = oVar;
        N = b(UUID.class, oVar);
        com.newrelic.com.google.gson.x<Currency> xVarA6 = new p().a();
        O = xVarA6;
        P = b(Currency.class, xVarA6);
        q qVar = new q();
        Q = qVar;
        R = d(Calendar.class, GregorianCalendar.class, qVar);
        r rVar = new r();
        S = rVar;
        T = b(Locale.class, rVar);
        s sVar = new s();
        U = sVar;
        V = e(com.newrelic.com.google.gson.k.class, sVar);
        W = new t();
    }

    public static <TT> com.newrelic.com.google.gson.y a(TypeToken<TT> typeToken, com.newrelic.com.google.gson.x<TT> xVar) {
        return new u(typeToken, xVar);
    }

    public static <TT> com.newrelic.com.google.gson.y b(Class<TT> cls, com.newrelic.com.google.gson.x<TT> xVar) {
        return new w(cls, xVar);
    }

    public static <TT> com.newrelic.com.google.gson.y c(Class<TT> cls, Class<TT> cls2, com.newrelic.com.google.gson.x<? super TT> xVar) {
        return new x(cls, cls2, xVar);
    }

    public static <TT> com.newrelic.com.google.gson.y d(Class<TT> cls, Class<? extends TT> cls2, com.newrelic.com.google.gson.x<? super TT> xVar) {
        return new y(cls, cls2, xVar);
    }

    public static <T1> com.newrelic.com.google.gson.y e(Class<T1> cls, com.newrelic.com.google.gson.x<T1> xVar) {
        return new z(cls, xVar);
    }
}
