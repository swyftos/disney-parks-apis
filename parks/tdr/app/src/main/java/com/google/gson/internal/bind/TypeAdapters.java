package com.google.gson.internal.bind;

import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayDeque;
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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class TypeAdapters {
    public static final p047q6.v<BigInteger> A;
    public static final p047q6.v<p053s6.f> B;
    public static final p047q6.w C;
    public static final p047q6.v<StringBuilder> D;
    public static final p047q6.w E;
    public static final p047q6.v<StringBuffer> F;
    public static final p047q6.w G;
    public static final p047q6.v<URL> H;
    public static final p047q6.w I;
    public static final p047q6.v<URI> J;
    public static final p047q6.w K;
    public static final p047q6.v<InetAddress> L;
    public static final p047q6.w M;
    public static final p047q6.v<UUID> N;
    public static final p047q6.w O;
    public static final p047q6.v<Currency> P;
    public static final p047q6.w Q;
    public static final p047q6.v<Calendar> R;
    public static final p047q6.w S;
    public static final p047q6.v<Locale> T;
    public static final p047q6.w U;
    public static final p047q6.v<p047q6.k> V;
    public static final p047q6.w W;
    public static final p047q6.w X;
    public static final p047q6.v<Class> a;
    public static final p047q6.w b;
    public static final p047q6.v<BitSet> c;
    public static final p047q6.w d;
    public static final p047q6.v<Boolean> e;
    public static final p047q6.v<Boolean> f;
    public static final p047q6.w g;
    public static final p047q6.v<Number> h;
    public static final p047q6.w i;
    public static final p047q6.v<Number> j;
    public static final p047q6.w k;
    public static final p047q6.v<Number> l;
    public static final p047q6.w m;
    public static final p047q6.v<AtomicInteger> n;
    public static final p047q6.w o;
    public static final p047q6.v<AtomicBoolean> p;
    public static final p047q6.w q;
    public static final p047q6.v<AtomicIntegerArray> r;
    public static final p047q6.w s;
    public static final p047q6.v<Number> t;
    public static final p047q6.v<Number> u;
    public static final p047q6.v<Number> v;
    public static final p047q6.v<Character> w;
    public static final p047q6.w x;
    public static final p047q6.v<String> y;
    public static final p047q6.v<BigDecimal> z;

    class A extends p047q6.v<Number> {
        A() {
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(p064v6.a aVar) throws IOException {
            if (aVar.U0() == p064v6.b.NULL) {
                aVar.F0();
                return null;
            }
            try {
                return Integer.valueOf(aVar.j0());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, Number number) throws IOException {
            cVar.V0(number);
        }
    }

    class B extends p047q6.v<AtomicInteger> {
        B() {
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicInteger b(p064v6.a aVar) throws IOException {
            try {
                return new AtomicInteger(aVar.j0());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, AtomicInteger atomicInteger) throws IOException {
            cVar.N0(atomicInteger.get());
        }
    }

    class C extends p047q6.v<AtomicBoolean> {
        C() {
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicBoolean b(p064v6.a aVar) throws IOException {
            return new AtomicBoolean(aVar.Z());
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, AtomicBoolean atomicBoolean) throws IOException {
            cVar.X0(atomicBoolean.get());
        }
    }

    private static final class D<T extends Enum<T>> extends p047q6.v<T> {
        private final Map<String, T> a = new HashMap();
        private final Map<String, T> b = new HashMap();
        private final Map<T, String> c = new HashMap();

        class a implements PrivilegedAction<Field[]> {
            final /* synthetic */ Class a;

            a(Class cls) {
                this.a = cls;
            }

            @Override // java.security.PrivilegedAction
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Field[] run() {
                Field[] declaredFields = this.a.getDeclaredFields();
                ArrayList arrayList = new ArrayList(declaredFields.length);
                for (Field field : declaredFields) {
                    if (field.isEnumConstant()) {
                        arrayList.add(field);
                    }
                }
                Field[] fieldArr = (Field[]) arrayList.toArray(new Field[0]);
                AccessibleObject.setAccessible(fieldArr, true);
                return fieldArr;
            }
        }

        public D(Class<T> cls) {
            try {
                for (Field field : (Field[]) AccessController.doPrivileged(new a(cls))) {
                    Enum r4 = (Enum) field.get(null);
                    String strName = r4.name();
                    String string = r4.toString();
                    p050r6.c cVar = (p050r6.c) field.getAnnotation(p050r6.c.class);
                    if (cVar != null) {
                        strName = cVar.value();
                        for (String str : cVar.alternate()) {
                            this.a.put(str, (T) r4);
                        }
                    }
                    this.a.put(strName, (T) r4);
                    this.b.put(string, (T) r4);
                    this.c.put((T) r4, strName);
                }
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public T b(p064v6.a aVar) throws IOException {
            if (aVar.U0() == p064v6.b.NULL) {
                aVar.F0();
                return null;
            }
            String strL0 = aVar.L0();
            T t = this.a.get(strL0);
            return t == null ? this.b.get(strL0) : t;
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, T t) throws IOException {
            cVar.W0(t == null ? null : this.c.get(t));
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$a, reason: case insensitive filesystem */
    class C1473a extends p047q6.v<AtomicIntegerArray> {
        C1473a() {
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicIntegerArray b(p064v6.a aVar) throws IOException {
            ArrayList arrayList = new ArrayList();
            aVar.a();
            while (aVar.R()) {
                try {
                    arrayList.add(Integer.valueOf(aVar.j0()));
                } catch (NumberFormatException e) {
                    throw new JsonSyntaxException(e);
                }
            }
            aVar.E();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i = 0; i < size; i++) {
                atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, AtomicIntegerArray atomicIntegerArray) throws IOException {
            cVar.h();
            int length = atomicIntegerArray.length();
            for (int i = 0; i < length; i++) {
                cVar.N0(atomicIntegerArray.get(i));
            }
            cVar.E();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$b, reason: case insensitive filesystem */
    class C1474b extends p047q6.v<Number> {
        C1474b() {
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(p064v6.a aVar) throws IOException {
            if (aVar.U0() == p064v6.b.NULL) {
                aVar.F0();
                return null;
            }
            try {
                return Long.valueOf(aVar.q0());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, Number number) throws IOException {
            cVar.V0(number);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$c, reason: case insensitive filesystem */
    class C1475c extends p047q6.v<Number> {
        C1475c() {
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(p064v6.a aVar) throws IOException {
            if (aVar.U0() != p064v6.b.NULL) {
                return Float.valueOf((float) aVar.b0());
            }
            aVar.F0();
            return null;
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, Number number) throws IOException {
            cVar.V0(number);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$d, reason: case insensitive filesystem */
    class C1476d extends p047q6.v<Number> {
        C1476d() {
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(p064v6.a aVar) throws IOException {
            if (aVar.U0() != p064v6.b.NULL) {
                return Double.valueOf(aVar.b0());
            }
            aVar.F0();
            return null;
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, Number number) throws IOException {
            cVar.V0(number);
        }
    }

    class e extends p047q6.v<Character> {
        e() {
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Character b(p064v6.a aVar) throws IOException {
            if (aVar.U0() == p064v6.b.NULL) {
                aVar.F0();
                return null;
            }
            String strL0 = aVar.L0();
            if (strL0.length() == 1) {
                return Character.valueOf(strL0.charAt(0));
            }
            throw new JsonSyntaxException("Expecting character, got: " + strL0 + "; at " + aVar.Q());
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, Character ch) throws IOException {
            cVar.W0(ch == null ? null : String.valueOf(ch));
        }
    }

    class f extends p047q6.v<String> {
        f() {
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public String b(p064v6.a aVar) throws IOException {
            p064v6.b bVarU0 = aVar.U0();
            if (bVarU0 != p064v6.b.NULL) {
                return bVarU0 == p064v6.b.BOOLEAN ? Boolean.toString(aVar.Z()) : aVar.L0();
            }
            aVar.F0();
            return null;
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, String str) throws IOException {
            cVar.W0(str);
        }
    }

    class g extends p047q6.v<BigDecimal> {
        g() {
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public BigDecimal b(p064v6.a aVar) throws IOException {
            if (aVar.U0() == p064v6.b.NULL) {
                aVar.F0();
                return null;
            }
            String strL0 = aVar.L0();
            try {
                return new BigDecimal(strL0);
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException("Failed parsing '" + strL0 + "' as BigDecimal; at path " + aVar.Q(), e);
            }
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, BigDecimal bigDecimal) throws IOException {
            cVar.V0(bigDecimal);
        }
    }

    class h extends p047q6.v<BigInteger> {
        h() {
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public BigInteger b(p064v6.a aVar) throws IOException {
            if (aVar.U0() == p064v6.b.NULL) {
                aVar.F0();
                return null;
            }
            String strL0 = aVar.L0();
            try {
                return new BigInteger(strL0);
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException("Failed parsing '" + strL0 + "' as BigInteger; at path " + aVar.Q(), e);
            }
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, BigInteger bigInteger) throws IOException {
            cVar.V0(bigInteger);
        }
    }

    class i extends p047q6.v<p053s6.f> {
        i() {
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public p053s6.f b(p064v6.a aVar) throws IOException {
            if (aVar.U0() != p064v6.b.NULL) {
                return new p053s6.f(aVar.L0());
            }
            aVar.F0();
            return null;
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, p053s6.f fVar) throws IOException {
            cVar.V0(fVar);
        }
    }

    class j extends p047q6.v<StringBuilder> {
        j() {
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public StringBuilder b(p064v6.a aVar) throws IOException {
            if (aVar.U0() != p064v6.b.NULL) {
                return new StringBuilder(aVar.L0());
            }
            aVar.F0();
            return null;
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, StringBuilder sb) throws IOException {
            cVar.W0(sb == null ? null : sb.toString());
        }
    }

    class k extends p047q6.v<Class> {
        k() {
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Class b(p064v6.a aVar) throws IOException {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, Class cls) throws IOException {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
        }
    }

    class l extends p047q6.v<StringBuffer> {
        l() {
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public StringBuffer b(p064v6.a aVar) throws IOException {
            if (aVar.U0() != p064v6.b.NULL) {
                return new StringBuffer(aVar.L0());
            }
            aVar.F0();
            return null;
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, StringBuffer stringBuffer) throws IOException {
            cVar.W0(stringBuffer == null ? null : stringBuffer.toString());
        }
    }

    class m extends p047q6.v<URL> {
        m() {
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public URL b(p064v6.a aVar) throws IOException {
            if (aVar.U0() == p064v6.b.NULL) {
                aVar.F0();
                return null;
            }
            String strL0 = aVar.L0();
            if ("null".equals(strL0)) {
                return null;
            }
            return new URL(strL0);
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, URL url) throws IOException {
            cVar.W0(url == null ? null : url.toExternalForm());
        }
    }

    class n extends p047q6.v<URI> {
        n() {
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public URI b(p064v6.a aVar) throws IOException {
            if (aVar.U0() == p064v6.b.NULL) {
                aVar.F0();
                return null;
            }
            try {
                String strL0 = aVar.L0();
                if ("null".equals(strL0)) {
                    return null;
                }
                return new URI(strL0);
            } catch (URISyntaxException e) {
                throw new JsonIOException(e);
            }
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, URI uri) throws IOException {
            cVar.W0(uri == null ? null : uri.toASCIIString());
        }
    }

    class o extends p047q6.v<InetAddress> {
        o() {
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public InetAddress b(p064v6.a aVar) throws IOException {
            if (aVar.U0() != p064v6.b.NULL) {
                return InetAddress.getByName(aVar.L0());
            }
            aVar.F0();
            return null;
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, InetAddress inetAddress) throws IOException {
            cVar.W0(inetAddress == null ? null : inetAddress.getHostAddress());
        }
    }

    class p extends p047q6.v<UUID> {
        p() {
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public UUID b(p064v6.a aVar) throws IOException {
            if (aVar.U0() == p064v6.b.NULL) {
                aVar.F0();
                return null;
            }
            String strL0 = aVar.L0();
            try {
                return UUID.fromString(strL0);
            } catch (IllegalArgumentException e) {
                throw new JsonSyntaxException("Failed parsing '" + strL0 + "' as UUID; at path " + aVar.Q(), e);
            }
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, UUID uuid) throws IOException {
            cVar.W0(uuid == null ? null : uuid.toString());
        }
    }

    class q extends p047q6.v<Currency> {
        q() {
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Currency b(p064v6.a aVar) throws IOException {
            String strL0 = aVar.L0();
            try {
                return Currency.getInstance(strL0);
            } catch (IllegalArgumentException e) {
                throw new JsonSyntaxException("Failed parsing '" + strL0 + "' as Currency; at path " + aVar.Q(), e);
            }
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, Currency currency) throws IOException {
            cVar.W0(currency.getCurrencyCode());
        }
    }

    class r extends p047q6.v<Calendar> {
        r() {
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Calendar b(p064v6.a aVar) throws IOException {
            if (aVar.U0() == p064v6.b.NULL) {
                aVar.F0();
                return null;
            }
            aVar.c();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i9 = 0;
            int i10 = 0;
            while (aVar.U0() != p064v6.b.END_OBJECT) {
                String strW0 = aVar.w0();
                int iJ0 = aVar.j0();
                if ("year".equals(strW0)) {
                    i = iJ0;
                } else if ("month".equals(strW0)) {
                    i2 = iJ0;
                } else if ("dayOfMonth".equals(strW0)) {
                    i3 = iJ0;
                } else if ("hourOfDay".equals(strW0)) {
                    i4 = iJ0;
                } else if ("minute".equals(strW0)) {
                    i9 = iJ0;
                } else if ("second".equals(strW0)) {
                    i10 = iJ0;
                }
            }
            aVar.G();
            return new GregorianCalendar(i, i2, i3, i4, i9, i10);
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, Calendar calendar) throws IOException {
            if (calendar == null) {
                cVar.Y();
                return;
            }
            cVar.i();
            cVar.T("year");
            cVar.N0(calendar.get(1));
            cVar.T("month");
            cVar.N0(calendar.get(2));
            cVar.T("dayOfMonth");
            cVar.N0(calendar.get(5));
            cVar.T("hourOfDay");
            cVar.N0(calendar.get(11));
            cVar.T("minute");
            cVar.N0(calendar.get(12));
            cVar.T("second");
            cVar.N0(calendar.get(13));
            cVar.G();
        }
    }

    class s extends p047q6.v<Locale> {
        s() {
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Locale b(p064v6.a aVar) throws IOException {
            if (aVar.U0() == p064v6.b.NULL) {
                aVar.F0();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(aVar.L0(), "_");
            String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            if (strNextToken2 == null && strNextToken3 == null) {
                return new Locale(strNextToken);
            }
            return strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, Locale locale) throws IOException {
            cVar.W0(locale == null ? null : locale.toString());
        }
    }

    class t extends p047q6.v<p047q6.k> {
        t() {
        }

        private p047q6.k f(p064v6.a aVar, p064v6.b bVar) throws IOException {
            int i = v.a[bVar.ordinal()];
            if (i == 1) {
                return new p047q6.o(new p053s6.f(aVar.L0()));
            }
            if (i == 2) {
                return new p047q6.o(aVar.L0());
            }
            if (i == 3) {
                return new p047q6.o(Boolean.valueOf(aVar.Z()));
            }
            if (i == 6) {
                aVar.F0();
                return p047q6.l.a;
            }
            throw new IllegalStateException("Unexpected token: " + bVar);
        }

        private p047q6.k g(p064v6.a aVar, p064v6.b bVar) throws IOException {
            int i = v.a[bVar.ordinal()];
            if (i == 4) {
                aVar.a();
                return new p047q6.h();
            }
            if (i != 5) {
                return null;
            }
            aVar.c();
            return new p047q6.m();
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public p047q6.k b(p064v6.a aVar) throws IOException {
            if (aVar instanceof b) {
                return ((b) aVar).h1();
            }
            p064v6.b bVarU0 = aVar.U0();
            p047q6.k kVarG = g(aVar, bVarU0);
            if (kVarG == null) {
                return f(aVar, bVarU0);
            }
            ArrayDeque arrayDeque = new ArrayDeque();
            while (true) {
                if (aVar.R()) {
                    String strW0 = kVarG instanceof p047q6.m ? aVar.w0() : null;
                    p064v6.b bVarU1 = aVar.U0();
                    p047q6.k kVarG2 = g(aVar, bVarU1);
                    boolean z = kVarG2 != null;
                    if (kVarG2 == null) {
                        kVarG2 = f(aVar, bVarU1);
                    }
                    if (kVarG instanceof p047q6.h) {
                        ((p047q6.h) kVarG).t(kVarG2);
                    } else {
                        ((p047q6.m) kVarG).t(strW0, kVarG2);
                    }
                    if (z) {
                        arrayDeque.addLast(kVarG);
                        kVarG = kVarG2;
                    }
                } else {
                    if (kVarG instanceof p047q6.h) {
                        aVar.E();
                    } else {
                        aVar.G();
                    }
                    if (arrayDeque.isEmpty()) {
                        return kVarG;
                    }
                    kVarG = (p047q6.k) arrayDeque.removeLast();
                }
            }
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, p047q6.k kVar) throws IOException {
            if (kVar == null || kVar.n()) {
                cVar.Y();
                return;
            }
            if (kVar.s()) {
                p047q6.o oVarI = kVar.i();
                if (oVarI.C()) {
                    cVar.V0(oVarI.x());
                    return;
                } else if (oVarI.y()) {
                    cVar.X0(oVarI.u());
                    return;
                } else {
                    cVar.W0(oVarI.j());
                    return;
                }
            }
            if (kVar.k()) {
                cVar.h();
                Iterator<p047q6.k> it = kVar.g().iterator();
                while (it.hasNext()) {
                    d(cVar, it.next());
                }
                cVar.E();
                return;
            }
            if (!kVar.r()) {
                throw new IllegalArgumentException("Couldn't write " + kVar.getClass());
            }
            cVar.i();
            for (Map.Entry<String, p047q6.k> entry : kVar.h().x()) {
                cVar.T(entry.getKey());
                d(cVar, entry.getValue());
            }
            cVar.G();
        }
    }

    class u extends p047q6.v<BitSet> {
        u() {
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public BitSet b(p064v6.a aVar) throws IOException {
            BitSet bitSet = new BitSet();
            aVar.a();
            p064v6.b bVarU0 = aVar.U0();
            int i = 0;
            while (bVarU0 != p064v6.b.END_ARRAY) {
                int i2 = v.a[bVarU0.ordinal()];
                boolean Z = true;
                if (i2 == 1 || i2 == 2) {
                    int iJ0 = aVar.j0();
                    if (iJ0 == 0) {
                        Z = false;
                    } else if (iJ0 != 1) {
                        throw new JsonSyntaxException("Invalid bitset value " + iJ0 + ", expected 0 or 1; at path " + aVar.Q());
                    }
                } else {
                    if (i2 != 3) {
                        throw new JsonSyntaxException("Invalid bitset value type: " + bVarU0 + "; at path " + aVar.getPath());
                    }
                    Z = aVar.Z();
                }
                if (Z) {
                    bitSet.set(i);
                }
                i++;
                bVarU0 = aVar.U0();
            }
            aVar.E();
            return bitSet;
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, BitSet bitSet) throws IOException {
            cVar.h();
            int length = bitSet.length();
            for (int i = 0; i < length; i++) {
                cVar.N0(bitSet.get(i) ? 1L : 0L);
            }
            cVar.E();
        }
    }

    static /* synthetic */ class v {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[p064v6.b.values().length];
            a = iArr;
            try {
                iArr[p064v6.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[p064v6.b.STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[p064v6.b.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[p064v6.b.BEGIN_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[p064v6.b.BEGIN_OBJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[p064v6.b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    class w extends p047q6.v<Boolean> {
        w() {
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Boolean b(p064v6.a aVar) throws IOException {
            p064v6.b bVarU0 = aVar.U0();
            if (bVarU0 != p064v6.b.NULL) {
                return bVarU0 == p064v6.b.STRING ? Boolean.valueOf(Boolean.parseBoolean(aVar.L0())) : Boolean.valueOf(aVar.Z());
            }
            aVar.F0();
            return null;
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, Boolean bool) throws IOException {
            cVar.U0(bool);
        }
    }

    class x extends p047q6.v<Boolean> {
        x() {
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Boolean b(p064v6.a aVar) throws IOException {
            if (aVar.U0() != p064v6.b.NULL) {
                return Boolean.valueOf(aVar.L0());
            }
            aVar.F0();
            return null;
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, Boolean bool) throws IOException {
            cVar.W0(bool == null ? "null" : bool.toString());
        }
    }

    class y extends p047q6.v<Number> {
        y() {
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(p064v6.a aVar) throws IOException {
            if (aVar.U0() == p064v6.b.NULL) {
                aVar.F0();
                return null;
            }
            try {
                int iJ0 = aVar.j0();
                if (iJ0 <= 255 && iJ0 >= -128) {
                    return Byte.valueOf((byte) iJ0);
                }
                throw new JsonSyntaxException("Lossy conversion from " + iJ0 + " to byte; at path " + aVar.Q());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, Number number) throws IOException {
            cVar.V0(number);
        }
    }

    class z extends p047q6.v<Number> {
        z() {
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(p064v6.a aVar) throws IOException {
            if (aVar.U0() == p064v6.b.NULL) {
                aVar.F0();
                return null;
            }
            try {
                int iJ0 = aVar.j0();
                if (iJ0 <= 65535 && iJ0 >= -32768) {
                    return Short.valueOf((short) iJ0);
                }
                throw new JsonSyntaxException("Lossy conversion from " + iJ0 + " to short; at path " + aVar.Q());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // p047q6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p064v6.c cVar, Number number) throws IOException {
            cVar.V0(number);
        }
    }

    static {
        p047q6.v<Class> vVarA = new k().a();
        a = vVarA;
        b = c(Class.class, vVarA);
        p047q6.v<BitSet> vVarA2 = new u().a();
        c = vVarA2;
        d = c(BitSet.class, vVarA2);
        w wVar = new w();
        e = wVar;
        f = new x();
        g = b(Boolean.TYPE, Boolean.class, wVar);
        y yVar = new y();
        h = yVar;
        i = b(Byte.TYPE, Byte.class, yVar);
        z zVar = new z();
        j = zVar;
        k = b(Short.TYPE, Short.class, zVar);
        A a2 = new A();
        l = a2;
        m = b(Integer.TYPE, Integer.class, a2);
        p047q6.v<AtomicInteger> vVarA3 = new B().a();
        n = vVarA3;
        o = c(AtomicInteger.class, vVarA3);
        p047q6.v<AtomicBoolean> vVarA4 = new C().a();
        p = vVarA4;
        q = c(AtomicBoolean.class, vVarA4);
        p047q6.v<AtomicIntegerArray> vVarA5 = new C1473a().a();
        r = vVarA5;
        s = c(AtomicIntegerArray.class, vVarA5);
        t = new C1474b();
        u = new C1475c();
        v = new C1476d();
        e eVar = new e();
        w = eVar;
        x = b(Character.TYPE, Character.class, eVar);
        f fVar = new f();
        y = fVar;
        z = new g();
        A = new h();
        B = new i();
        C = c(String.class, fVar);
        j jVar = new j();
        D = jVar;
        E = c(StringBuilder.class, jVar);
        l lVar = new l();
        F = lVar;
        G = c(StringBuffer.class, lVar);
        m mVar = new m();
        H = mVar;
        I = c(URL.class, mVar);
        n nVar = new n();
        J = nVar;
        K = c(URI.class, nVar);
        o oVar = new o();
        L = oVar;
        M = e(InetAddress.class, oVar);
        p pVar = new p();
        N = pVar;
        O = c(UUID.class, pVar);
        p047q6.v<Currency> vVarA6 = new q().a();
        P = vVarA6;
        Q = c(Currency.class, vVarA6);
        r rVar = new r();
        R = rVar;
        S = d(Calendar.class, GregorianCalendar.class, rVar);
        s sVar = new s();
        T = sVar;
        U = c(Locale.class, sVar);
        t tVar = new t();
        V = tVar;
        W = e(p047q6.k.class, tVar);
        X = new p047q6.w() { // from class: com.google.gson.internal.bind.TypeAdapters.29
            @Override // p047q6.w
            public <T> p047q6.v<T> b(p047q6.e eVar2, TypeToken<T> typeToken) {
                Class<? super T> rawType = typeToken.getRawType();
                if (!Enum.class.isAssignableFrom(rawType) || rawType == Enum.class) {
                    return null;
                }
                if (!rawType.isEnum()) {
                    rawType = rawType.getSuperclass();
                }
                return new D(rawType);
            }
        };
    }

    public static <TT> p047q6.w a(final TypeToken<TT> typeToken, final p047q6.v<TT> vVar) {
        return new p047q6.w() { // from class: com.google.gson.internal.bind.TypeAdapters.30
            @Override // p047q6.w
            public <T> p047q6.v<T> b(p047q6.e eVar, TypeToken<T> typeToken2) {
                if (typeToken2.equals(typeToken)) {
                    return vVar;
                }
                return null;
            }
        };
    }

    public static <TT> p047q6.w b(final Class<TT> cls, final Class<TT> cls2, final p047q6.v<? super TT> vVar) {
        return new p047q6.w() { // from class: com.google.gson.internal.bind.TypeAdapters.32
            @Override // p047q6.w
            public <T> p047q6.v<T> b(p047q6.e eVar, TypeToken<T> typeToken) {
                Class<? super T> rawType = typeToken.getRawType();
                if (rawType == cls || rawType == cls2) {
                    return vVar;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls2.getName() + "+" + cls.getName() + ",adapter=" + vVar + "]";
            }
        };
    }

    public static <TT> p047q6.w c(final Class<TT> cls, final p047q6.v<TT> vVar) {
        return new p047q6.w() { // from class: com.google.gson.internal.bind.TypeAdapters.31
            @Override // p047q6.w
            public <T> p047q6.v<T> b(p047q6.e eVar, TypeToken<T> typeToken) {
                if (typeToken.getRawType() == cls) {
                    return vVar;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls.getName() + ",adapter=" + vVar + "]";
            }
        };
    }

    public static <TT> p047q6.w d(final Class<TT> cls, final Class<? extends TT> cls2, final p047q6.v<? super TT> vVar) {
        return new p047q6.w() { // from class: com.google.gson.internal.bind.TypeAdapters.33
            @Override // p047q6.w
            public <T> p047q6.v<T> b(p047q6.e eVar, TypeToken<T> typeToken) {
                Class<? super T> rawType = typeToken.getRawType();
                if (rawType == cls || rawType == cls2) {
                    return vVar;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls.getName() + "+" + cls2.getName() + ",adapter=" + vVar + "]";
            }
        };
    }

    public static <T1> p047q6.w e(final Class<T1> cls, final p047q6.v<T1> vVar) {
        return new p047q6.w() { // from class: com.google.gson.internal.bind.TypeAdapters.34

            /* JADX INFO: Add missing generic type declarations: [T1] */
            /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$34$a */
            class a<T1> extends p047q6.v<T1> {
                final /* synthetic */ Class a;

                a(Class cls) {
                    this.a = cls;
                }

                @Override // p047q6.v
                public T1 b(p064v6.a aVar) throws IOException {
                    T1 t1 = (T1) vVar.b(aVar);
                    if (t1 == null || this.a.isInstance(t1)) {
                        return t1;
                    }
                    throw new JsonSyntaxException("Expected a " + this.a.getName() + " but was " + t1.getClass().getName() + "; at path " + aVar.Q());
                }

                @Override // p047q6.v
                public void d(p064v6.c cVar, T1 t1) throws IOException {
                    vVar.d(cVar, t1);
                }
            }

            @Override // p047q6.w
            public <T2> p047q6.v<T2> b(p047q6.e eVar, TypeToken<T2> typeToken) {
                Class<? super T2> rawType = typeToken.getRawType();
                if (cls.isAssignableFrom(rawType)) {
                    return new a(rawType);
                }
                return null;
            }

            public String toString() {
                return "Factory[typeHierarchy=" + cls.getName() + ",adapter=" + vVar + "]";
            }
        };
    }
}
