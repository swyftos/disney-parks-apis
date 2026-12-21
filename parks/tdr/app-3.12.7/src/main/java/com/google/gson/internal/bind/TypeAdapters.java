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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class TypeAdapters {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final p165m6.v<BigInteger> f32184A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final p165m6.v<p190o6.f> f32185B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final p165m6.w f32186C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final p165m6.v<StringBuilder> f32187D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final p165m6.w f32188E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final p165m6.v<StringBuffer> f32189F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final p165m6.w f32190G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final p165m6.v<URL> f32191H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final p165m6.w f32192I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final p165m6.v<URI> f32193J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final p165m6.w f32194K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final p165m6.v<InetAddress> f32195L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final p165m6.w f32196M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final p165m6.v<UUID> f32197N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final p165m6.w f32198O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final p165m6.v<Currency> f32199P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final p165m6.w f32200Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final p165m6.v<Calendar> f32201R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final p165m6.w f32202S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final p165m6.v<Locale> f32203T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final p165m6.w f32204U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final p165m6.v<p165m6.k> f32205V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final p165m6.w f32206W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final p165m6.w f32207X;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p165m6.v<Class> f32208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p165m6.w f32209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p165m6.v<BitSet> f32210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p165m6.w f32211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p165m6.v<Boolean> f32212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p165m6.v<Boolean> f32213f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p165m6.w f32214g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p165m6.v<Number> f32215h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final p165m6.w f32216i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final p165m6.v<Number> f32217j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final p165m6.w f32218k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final p165m6.v<Number> f32219l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final p165m6.w f32220m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final p165m6.v<AtomicInteger> f32221n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final p165m6.w f32222o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final p165m6.v<AtomicBoolean> f32223p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final p165m6.w f32224q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final p165m6.v<AtomicIntegerArray> f32225r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final p165m6.w f32226s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final p165m6.v<Number> f32227t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final p165m6.v<Number> f32228u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final p165m6.v<Number> f32229v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final p165m6.v<Character> f32230w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final p165m6.w f32231x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final p165m6.v<String> f32232y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final p165m6.v<BigDecimal> f32233z;

    class A extends p165m6.v<Number> {
        A() {
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(p229r6.a aVar) throws IOException {
            if (aVar.N0() == p229r6.b.NULL) {
                aVar.G0();
                return null;
            }
            try {
                return Integer.valueOf(aVar.c0());
            } catch (NumberFormatException e10) {
                throw new JsonSyntaxException(e10);
            }
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, Number number) throws IOException {
            cVar.V0(number);
        }
    }

    class B extends p165m6.v<AtomicInteger> {
        B() {
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicInteger b(p229r6.a aVar) throws IOException {
            try {
                return new AtomicInteger(aVar.c0());
            } catch (NumberFormatException e10) {
                throw new JsonSyntaxException(e10);
            }
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, AtomicInteger atomicInteger) throws IOException {
            cVar.M0(atomicInteger.get());
        }
    }

    class C extends p165m6.v<AtomicBoolean> {
        C() {
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicBoolean b(p229r6.a aVar) throws IOException {
            return new AtomicBoolean(aVar.X());
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, AtomicBoolean atomicBoolean) throws IOException {
            cVar.X0(atomicBoolean.get());
        }
    }

    private static final class D<T extends Enum<T>> extends p165m6.v<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<String, T> f32248a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<String, T> f32249b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map<T, String> f32250c = new HashMap();

        class a implements PrivilegedAction<Field[]> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Class f32251a;

            a(Class cls) {
                this.f32251a = cls;
            }

            @Override // java.security.PrivilegedAction
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Field[] run() {
                Field[] declaredFields = this.f32251a.getDeclaredFields();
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
                    Enum r10 = (Enum) field.get(null);
                    String strName = r10.name();
                    String string = r10.toString();
                    p177n6.c cVar = (p177n6.c) field.getAnnotation(p177n6.c.class);
                    if (cVar != null) {
                        strName = cVar.value();
                        for (String str : cVar.alternate()) {
                            this.f32248a.put(str, (T) r10);
                        }
                    }
                    this.f32248a.put(strName, (T) r10);
                    this.f32249b.put(string, (T) r10);
                    this.f32250c.put((T) r10, strName);
                }
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            }
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public T b(p229r6.a aVar) throws IOException {
            if (aVar.N0() == p229r6.b.NULL) {
                aVar.G0();
                return null;
            }
            String strL0 = aVar.L0();
            T t10 = this.f32248a.get(strL0);
            return t10 == null ? this.f32249b.get(strL0) : t10;
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, T t10) throws IOException {
            cVar.W0(t10 == null ? null : this.f32250c.get(t10));
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$a, reason: case insensitive filesystem */
    class C3262a extends p165m6.v<AtomicIntegerArray> {
        C3262a() {
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicIntegerArray b(p229r6.a aVar) throws IOException {
            ArrayList arrayList = new ArrayList();
            aVar.a();
            while (aVar.S()) {
                try {
                    arrayList.add(Integer.valueOf(aVar.c0()));
                } catch (NumberFormatException e10) {
                    throw new JsonSyntaxException(e10);
                }
            }
            aVar.D();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i10 = 0; i10 < size; i10++) {
                atomicIntegerArray.set(i10, ((Integer) arrayList.get(i10)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, AtomicIntegerArray atomicIntegerArray) throws IOException {
            cVar.h();
            int length = atomicIntegerArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                cVar.M0(atomicIntegerArray.get(i10));
            }
            cVar.D();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$b, reason: case insensitive filesystem */
    class C3263b extends p165m6.v<Number> {
        C3263b() {
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(p229r6.a aVar) throws IOException {
            if (aVar.N0() == p229r6.b.NULL) {
                aVar.G0();
                return null;
            }
            try {
                return Long.valueOf(aVar.m0());
            } catch (NumberFormatException e10) {
                throw new JsonSyntaxException(e10);
            }
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, Number number) throws IOException {
            cVar.V0(number);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$c, reason: case insensitive filesystem */
    class C3264c extends p165m6.v<Number> {
        C3264c() {
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(p229r6.a aVar) throws IOException {
            if (aVar.N0() != p229r6.b.NULL) {
                return Float.valueOf((float) aVar.b0());
            }
            aVar.G0();
            return null;
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, Number number) throws IOException {
            cVar.V0(number);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$d, reason: case insensitive filesystem */
    class C3265d extends p165m6.v<Number> {
        C3265d() {
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(p229r6.a aVar) throws IOException {
            if (aVar.N0() != p229r6.b.NULL) {
                return Double.valueOf(aVar.b0());
            }
            aVar.G0();
            return null;
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, Number number) throws IOException {
            cVar.V0(number);
        }
    }

    class e extends p165m6.v<Character> {
        e() {
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Character b(p229r6.a aVar) throws IOException {
            if (aVar.N0() == p229r6.b.NULL) {
                aVar.G0();
                return null;
            }
            String strL0 = aVar.L0();
            if (strL0.length() == 1) {
                return Character.valueOf(strL0.charAt(0));
            }
            throw new JsonSyntaxException("Expecting character, got: " + strL0 + "; at " + aVar.R());
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, Character ch) throws IOException {
            cVar.W0(ch == null ? null : String.valueOf(ch));
        }
    }

    class f extends p165m6.v<String> {
        f() {
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public String b(p229r6.a aVar) throws IOException {
            p229r6.b bVarN0 = aVar.N0();
            if (bVarN0 != p229r6.b.NULL) {
                return bVarN0 == p229r6.b.BOOLEAN ? Boolean.toString(aVar.X()) : aVar.L0();
            }
            aVar.G0();
            return null;
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, String str) throws IOException {
            cVar.W0(str);
        }
    }

    class g extends p165m6.v<BigDecimal> {
        g() {
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public BigDecimal b(p229r6.a aVar) throws IOException {
            if (aVar.N0() == p229r6.b.NULL) {
                aVar.G0();
                return null;
            }
            String strL0 = aVar.L0();
            try {
                return new BigDecimal(strL0);
            } catch (NumberFormatException e10) {
                throw new JsonSyntaxException("Failed parsing '" + strL0 + "' as BigDecimal; at path " + aVar.R(), e10);
            }
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, BigDecimal bigDecimal) throws IOException {
            cVar.V0(bigDecimal);
        }
    }

    class h extends p165m6.v<BigInteger> {
        h() {
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public BigInteger b(p229r6.a aVar) throws IOException {
            if (aVar.N0() == p229r6.b.NULL) {
                aVar.G0();
                return null;
            }
            String strL0 = aVar.L0();
            try {
                return new BigInteger(strL0);
            } catch (NumberFormatException e10) {
                throw new JsonSyntaxException("Failed parsing '" + strL0 + "' as BigInteger; at path " + aVar.R(), e10);
            }
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, BigInteger bigInteger) throws IOException {
            cVar.V0(bigInteger);
        }
    }

    class i extends p165m6.v<p190o6.f> {
        i() {
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public p190o6.f b(p229r6.a aVar) throws IOException {
            if (aVar.N0() != p229r6.b.NULL) {
                return new p190o6.f(aVar.L0());
            }
            aVar.G0();
            return null;
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, p190o6.f fVar) throws IOException {
            cVar.V0(fVar);
        }
    }

    class j extends p165m6.v<StringBuilder> {
        j() {
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public StringBuilder b(p229r6.a aVar) throws IOException {
            if (aVar.N0() != p229r6.b.NULL) {
                return new StringBuilder(aVar.L0());
            }
            aVar.G0();
            return null;
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, StringBuilder sb2) throws IOException {
            cVar.W0(sb2 == null ? null : sb2.toString());
        }
    }

    class k extends p165m6.v<Class> {
        k() {
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Class b(p229r6.a aVar) throws IOException {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, Class cls) throws IOException {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
        }
    }

    class l extends p165m6.v<StringBuffer> {
        l() {
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public StringBuffer b(p229r6.a aVar) throws IOException {
            if (aVar.N0() != p229r6.b.NULL) {
                return new StringBuffer(aVar.L0());
            }
            aVar.G0();
            return null;
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, StringBuffer stringBuffer) throws IOException {
            cVar.W0(stringBuffer == null ? null : stringBuffer.toString());
        }
    }

    class m extends p165m6.v<URL> {
        m() {
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public URL b(p229r6.a aVar) throws IOException {
            if (aVar.N0() == p229r6.b.NULL) {
                aVar.G0();
                return null;
            }
            String strL0 = aVar.L0();
            if ("null".equals(strL0)) {
                return null;
            }
            return new URL(strL0);
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, URL url) throws IOException {
            cVar.W0(url == null ? null : url.toExternalForm());
        }
    }

    class n extends p165m6.v<URI> {
        n() {
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public URI b(p229r6.a aVar) throws IOException {
            if (aVar.N0() == p229r6.b.NULL) {
                aVar.G0();
                return null;
            }
            try {
                String strL0 = aVar.L0();
                if ("null".equals(strL0)) {
                    return null;
                }
                return new URI(strL0);
            } catch (URISyntaxException e10) {
                throw new JsonIOException(e10);
            }
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, URI uri) throws IOException {
            cVar.W0(uri == null ? null : uri.toASCIIString());
        }
    }

    class o extends p165m6.v<InetAddress> {
        o() {
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public InetAddress b(p229r6.a aVar) throws IOException {
            if (aVar.N0() != p229r6.b.NULL) {
                return InetAddress.getByName(aVar.L0());
            }
            aVar.G0();
            return null;
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, InetAddress inetAddress) throws IOException {
            cVar.W0(inetAddress == null ? null : inetAddress.getHostAddress());
        }
    }

    class p extends p165m6.v<UUID> {
        p() {
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public UUID b(p229r6.a aVar) throws IOException {
            if (aVar.N0() == p229r6.b.NULL) {
                aVar.G0();
                return null;
            }
            String strL0 = aVar.L0();
            try {
                return UUID.fromString(strL0);
            } catch (IllegalArgumentException e10) {
                throw new JsonSyntaxException("Failed parsing '" + strL0 + "' as UUID; at path " + aVar.R(), e10);
            }
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, UUID uuid) throws IOException {
            cVar.W0(uuid == null ? null : uuid.toString());
        }
    }

    class q extends p165m6.v<Currency> {
        q() {
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Currency b(p229r6.a aVar) throws IOException {
            String strL0 = aVar.L0();
            try {
                return Currency.getInstance(strL0);
            } catch (IllegalArgumentException e10) {
                throw new JsonSyntaxException("Failed parsing '" + strL0 + "' as Currency; at path " + aVar.R(), e10);
            }
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, Currency currency) throws IOException {
            cVar.W0(currency.getCurrencyCode());
        }
    }

    class r extends p165m6.v<Calendar> {
        r() {
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Calendar b(p229r6.a aVar) throws IOException {
            if (aVar.N0() == p229r6.b.NULL) {
                aVar.G0();
                return null;
            }
            aVar.c();
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            while (aVar.N0() != p229r6.b.END_OBJECT) {
                String strT0 = aVar.t0();
                int iC0 = aVar.c0();
                if ("year".equals(strT0)) {
                    i10 = iC0;
                } else if ("month".equals(strT0)) {
                    i11 = iC0;
                } else if ("dayOfMonth".equals(strT0)) {
                    i12 = iC0;
                } else if ("hourOfDay".equals(strT0)) {
                    i13 = iC0;
                } else if ("minute".equals(strT0)) {
                    i14 = iC0;
                } else if ("second".equals(strT0)) {
                    i15 = iC0;
                }
            }
            aVar.H();
            return new GregorianCalendar(i10, i11, i12, i13, i14, i15);
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, Calendar calendar) throws IOException {
            if (calendar == null) {
                cVar.W();
                return;
            }
            cVar.i();
            cVar.T("year");
            cVar.M0(calendar.get(1));
            cVar.T("month");
            cVar.M0(calendar.get(2));
            cVar.T("dayOfMonth");
            cVar.M0(calendar.get(5));
            cVar.T("hourOfDay");
            cVar.M0(calendar.get(11));
            cVar.T("minute");
            cVar.M0(calendar.get(12));
            cVar.T("second");
            cVar.M0(calendar.get(13));
            cVar.H();
        }
    }

    class s extends p165m6.v<Locale> {
        s() {
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Locale b(p229r6.a aVar) throws IOException {
            if (aVar.N0() == p229r6.b.NULL) {
                aVar.G0();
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

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, Locale locale) throws IOException {
            cVar.W0(locale == null ? null : locale.toString());
        }
    }

    class t extends p165m6.v<p165m6.k> {
        t() {
        }

        private p165m6.k f(p229r6.a aVar, p229r6.b bVar) throws IOException {
            int i10 = v.f32253a[bVar.ordinal()];
            if (i10 == 1) {
                return new p165m6.o(new p190o6.f(aVar.L0()));
            }
            if (i10 == 2) {
                return new p165m6.o(aVar.L0());
            }
            if (i10 == 3) {
                return new p165m6.o(Boolean.valueOf(aVar.X()));
            }
            if (i10 == 6) {
                aVar.G0();
                return p165m6.l.f47880a;
            }
            throw new IllegalStateException("Unexpected token: " + bVar);
        }

        private p165m6.k g(p229r6.a aVar, p229r6.b bVar) throws IOException {
            int i10 = v.f32253a[bVar.ordinal()];
            if (i10 == 4) {
                aVar.a();
                return new p165m6.h();
            }
            if (i10 != 5) {
                return null;
            }
            aVar.c();
            return new p165m6.m();
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public p165m6.k b(p229r6.a aVar) throws IOException {
            if (aVar instanceof b) {
                return ((b) aVar).h1();
            }
            p229r6.b bVarN0 = aVar.N0();
            p165m6.k kVarG = g(aVar, bVarN0);
            if (kVarG == null) {
                return f(aVar, bVarN0);
            }
            ArrayDeque arrayDeque = new ArrayDeque();
            while (true) {
                if (aVar.S()) {
                    String strT0 = kVarG instanceof p165m6.m ? aVar.t0() : null;
                    p229r6.b bVarN1 = aVar.N0();
                    p165m6.k kVarG2 = g(aVar, bVarN1);
                    boolean z10 = kVarG2 != null;
                    if (kVarG2 == null) {
                        kVarG2 = f(aVar, bVarN1);
                    }
                    if (kVarG instanceof p165m6.h) {
                        ((p165m6.h) kVarG).t(kVarG2);
                    } else {
                        ((p165m6.m) kVarG).t(strT0, kVarG2);
                    }
                    if (z10) {
                        arrayDeque.addLast(kVarG);
                        kVarG = kVarG2;
                    }
                } else {
                    if (kVarG instanceof p165m6.h) {
                        aVar.D();
                    } else {
                        aVar.H();
                    }
                    if (arrayDeque.isEmpty()) {
                        return kVarG;
                    }
                    kVarG = (p165m6.k) arrayDeque.removeLast();
                }
            }
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, p165m6.k kVar) throws IOException {
            if (kVar == null || kVar.n()) {
                cVar.W();
                return;
            }
            if (kVar.s()) {
                p165m6.o oVarI = kVar.i();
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
                Iterator<p165m6.k> it = kVar.g().iterator();
                while (it.hasNext()) {
                    d(cVar, it.next());
                }
                cVar.D();
                return;
            }
            if (!kVar.r()) {
                throw new IllegalArgumentException("Couldn't write " + kVar.getClass());
            }
            cVar.i();
            for (Map.Entry<String, p165m6.k> entry : kVar.h().x()) {
                cVar.T(entry.getKey());
                d(cVar, entry.getValue());
            }
            cVar.H();
        }
    }

    class u extends p165m6.v<BitSet> {
        u() {
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public BitSet b(p229r6.a aVar) throws IOException {
            BitSet bitSet = new BitSet();
            aVar.a();
            p229r6.b bVarN0 = aVar.N0();
            int i10 = 0;
            while (bVarN0 != p229r6.b.END_ARRAY) {
                int i11 = v.f32253a[bVarN0.ordinal()];
                boolean zX = true;
                if (i11 == 1 || i11 == 2) {
                    int iC0 = aVar.c0();
                    if (iC0 == 0) {
                        zX = false;
                    } else if (iC0 != 1) {
                        throw new JsonSyntaxException("Invalid bitset value " + iC0 + ", expected 0 or 1; at path " + aVar.R());
                    }
                } else {
                    if (i11 != 3) {
                        throw new JsonSyntaxException("Invalid bitset value type: " + bVarN0 + "; at path " + aVar.getPath());
                    }
                    zX = aVar.X();
                }
                if (zX) {
                    bitSet.set(i10);
                }
                i10++;
                bVarN0 = aVar.N0();
            }
            aVar.D();
            return bitSet;
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, BitSet bitSet) throws IOException {
            cVar.h();
            int length = bitSet.length();
            for (int i10 = 0; i10 < length; i10++) {
                cVar.M0(bitSet.get(i10) ? 1L : 0L);
            }
            cVar.D();
        }
    }

    static /* synthetic */ class v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f32253a;

        static {
            int[] iArr = new int[p229r6.b.values().length];
            f32253a = iArr;
            try {
                iArr[p229r6.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32253a[p229r6.b.STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32253a[p229r6.b.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f32253a[p229r6.b.BEGIN_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f32253a[p229r6.b.BEGIN_OBJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f32253a[p229r6.b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    class w extends p165m6.v<Boolean> {
        w() {
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Boolean b(p229r6.a aVar) throws IOException {
            p229r6.b bVarN0 = aVar.N0();
            if (bVarN0 != p229r6.b.NULL) {
                return bVarN0 == p229r6.b.STRING ? Boolean.valueOf(Boolean.parseBoolean(aVar.L0())) : Boolean.valueOf(aVar.X());
            }
            aVar.G0();
            return null;
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, Boolean bool) throws IOException {
            cVar.N0(bool);
        }
    }

    class x extends p165m6.v<Boolean> {
        x() {
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Boolean b(p229r6.a aVar) throws IOException {
            if (aVar.N0() != p229r6.b.NULL) {
                return Boolean.valueOf(aVar.L0());
            }
            aVar.G0();
            return null;
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, Boolean bool) throws IOException {
            cVar.W0(bool == null ? "null" : bool.toString());
        }
    }

    class y extends p165m6.v<Number> {
        y() {
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(p229r6.a aVar) throws IOException {
            if (aVar.N0() == p229r6.b.NULL) {
                aVar.G0();
                return null;
            }
            try {
                int iC0 = aVar.c0();
                if (iC0 <= 255 && iC0 >= -128) {
                    return Byte.valueOf((byte) iC0);
                }
                throw new JsonSyntaxException("Lossy conversion from " + iC0 + " to byte; at path " + aVar.R());
            } catch (NumberFormatException e10) {
                throw new JsonSyntaxException(e10);
            }
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, Number number) throws IOException {
            cVar.V0(number);
        }
    }

    class z extends p165m6.v<Number> {
        z() {
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(p229r6.a aVar) throws IOException {
            if (aVar.N0() == p229r6.b.NULL) {
                aVar.G0();
                return null;
            }
            try {
                int iC0 = aVar.c0();
                if (iC0 <= 65535 && iC0 >= -32768) {
                    return Short.valueOf((short) iC0);
                }
                throw new JsonSyntaxException("Lossy conversion from " + iC0 + " to short; at path " + aVar.R());
            } catch (NumberFormatException e10) {
                throw new JsonSyntaxException(e10);
            }
        }

        @Override // p165m6.v
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(p229r6.c cVar, Number number) throws IOException {
            cVar.V0(number);
        }
    }

    static {
        p165m6.v<Class> vVarA = new k().a();
        f32208a = vVarA;
        f32209b = c(Class.class, vVarA);
        p165m6.v<BitSet> vVarA2 = new u().a();
        f32210c = vVarA2;
        f32211d = c(BitSet.class, vVarA2);
        w wVar = new w();
        f32212e = wVar;
        f32213f = new x();
        f32214g = b(Boolean.TYPE, Boolean.class, wVar);
        y yVar = new y();
        f32215h = yVar;
        f32216i = b(Byte.TYPE, Byte.class, yVar);
        z zVar = new z();
        f32217j = zVar;
        f32218k = b(Short.TYPE, Short.class, zVar);
        A a10 = new A();
        f32219l = a10;
        f32220m = b(Integer.TYPE, Integer.class, a10);
        p165m6.v<AtomicInteger> vVarA3 = new B().a();
        f32221n = vVarA3;
        f32222o = c(AtomicInteger.class, vVarA3);
        p165m6.v<AtomicBoolean> vVarA4 = new C().a();
        f32223p = vVarA4;
        f32224q = c(AtomicBoolean.class, vVarA4);
        p165m6.v<AtomicIntegerArray> vVarA5 = new C3262a().a();
        f32225r = vVarA5;
        f32226s = c(AtomicIntegerArray.class, vVarA5);
        f32227t = new C3263b();
        f32228u = new C3264c();
        f32229v = new C3265d();
        e eVar = new e();
        f32230w = eVar;
        f32231x = b(Character.TYPE, Character.class, eVar);
        f fVar = new f();
        f32232y = fVar;
        f32233z = new g();
        f32184A = new h();
        f32185B = new i();
        f32186C = c(String.class, fVar);
        j jVar = new j();
        f32187D = jVar;
        f32188E = c(StringBuilder.class, jVar);
        l lVar = new l();
        f32189F = lVar;
        f32190G = c(StringBuffer.class, lVar);
        m mVar = new m();
        f32191H = mVar;
        f32192I = c(URL.class, mVar);
        n nVar = new n();
        f32193J = nVar;
        f32194K = c(URI.class, nVar);
        o oVar = new o();
        f32195L = oVar;
        f32196M = e(InetAddress.class, oVar);
        p pVar = new p();
        f32197N = pVar;
        f32198O = c(UUID.class, pVar);
        p165m6.v<Currency> vVarA6 = new q().a();
        f32199P = vVarA6;
        f32200Q = c(Currency.class, vVarA6);
        r rVar = new r();
        f32201R = rVar;
        f32202S = d(Calendar.class, GregorianCalendar.class, rVar);
        s sVar = new s();
        f32203T = sVar;
        f32204U = c(Locale.class, sVar);
        t tVar = new t();
        f32205V = tVar;
        f32206W = e(p165m6.k.class, tVar);
        f32207X = new p165m6.w() { // from class: com.google.gson.internal.bind.TypeAdapters.29
            @Override // p165m6.w
            public <T> p165m6.v<T> b(p165m6.e eVar2, TypeToken<T> typeToken) {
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

    public static <TT> p165m6.w a(final TypeToken<TT> typeToken, final p165m6.v<TT> vVar) {
        return new p165m6.w() { // from class: com.google.gson.internal.bind.TypeAdapters.30
            @Override // p165m6.w
            public <T> p165m6.v<T> b(p165m6.e eVar, TypeToken<T> typeToken2) {
                if (typeToken2.equals(typeToken)) {
                    return vVar;
                }
                return null;
            }
        };
    }

    public static <TT> p165m6.w b(final Class<TT> cls, final Class<TT> cls2, final p165m6.v<? super TT> vVar) {
        return new p165m6.w() { // from class: com.google.gson.internal.bind.TypeAdapters.32
            @Override // p165m6.w
            public <T> p165m6.v<T> b(p165m6.e eVar, TypeToken<T> typeToken) {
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

    public static <TT> p165m6.w c(final Class<TT> cls, final p165m6.v<TT> vVar) {
        return new p165m6.w() { // from class: com.google.gson.internal.bind.TypeAdapters.31
            @Override // p165m6.w
            public <T> p165m6.v<T> b(p165m6.e eVar, TypeToken<T> typeToken) {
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

    public static <TT> p165m6.w d(final Class<TT> cls, final Class<? extends TT> cls2, final p165m6.v<? super TT> vVar) {
        return new p165m6.w() { // from class: com.google.gson.internal.bind.TypeAdapters.33
            @Override // p165m6.w
            public <T> p165m6.v<T> b(p165m6.e eVar, TypeToken<T> typeToken) {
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

    public static <T1> p165m6.w e(final Class<T1> cls, final p165m6.v<T1> vVar) {
        return new p165m6.w() { // from class: com.google.gson.internal.bind.TypeAdapters.34

            /* JADX INFO: Add missing generic type declarations: [T1] */
            /* JADX INFO: renamed from: com.google.gson.internal.bind.TypeAdapters$34$a */
            class a<T1> extends p165m6.v<T1> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Class f32246a;

                a(Class cls) {
                    this.f32246a = cls;
                }

                @Override // p165m6.v
                public T1 b(p229r6.a aVar) throws IOException {
                    T1 t10 = (T1) vVar.b(aVar);
                    if (t10 == null || this.f32246a.isInstance(t10)) {
                        return t10;
                    }
                    throw new JsonSyntaxException("Expected a " + this.f32246a.getName() + " but was " + t10.getClass().getName() + "; at path " + aVar.R());
                }

                @Override // p165m6.v
                public void d(p229r6.c cVar, T1 t10) throws IOException {
                    vVar.d(cVar, t10);
                }
            }

            @Override // p165m6.w
            public <T2> p165m6.v<T2> b(p165m6.e eVar, TypeToken<T2> typeToken) {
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
