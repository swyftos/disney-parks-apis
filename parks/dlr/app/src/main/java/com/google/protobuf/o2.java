package com.google.protobuf;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.IOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class o2 {
    private static final Logger a = Logger.getLogger(o2.class.getName());
    private static final c b = c.a().a();

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[q.g.c.values().length];
            b = iArr;
            try {
                iArr[q.g.c.INT32.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[q.g.c.SINT32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[q.g.c.SFIXED32.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[q.g.c.INT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[q.g.c.SINT64.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[q.g.c.SFIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[q.g.c.BOOL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                b[q.g.c.FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                b[q.g.c.DOUBLE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                b[q.g.c.UINT32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                b[q.g.c.FIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                b[q.g.c.UINT64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                b[q.g.c.FIXED64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                b[q.g.c.STRING.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                b[q.g.c.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                b[q.g.c.ENUM.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                b[q.g.c.MESSAGE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                b[q.g.c.GROUP.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[q.g.b.values().length];
            a = iArr2;
            try {
                iArr2[q.g.b.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                a[q.g.b.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                a[q.g.b.INT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                a[q.g.b.STRING.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
        }
    }

    public static class b extends IOException {
        private static final long serialVersionUID = -8164033650142593304L;

        b(String str) {
            super(str);
        }
    }

    public static class c {
        private final u2 a;
        private final boolean b;
        private final boolean c;
        private final boolean d;
        private final b e;
        private final int f;

        public static class a {
            private boolean a = false;
            private boolean b = false;
            private boolean c = false;
            private b d = b.ALLOW_SINGULAR_OVERWRITES;
            private u2 e = u2.c();
            private int f = 100;

            public c a() {
                return new c(this.e, this.a, this.b, this.c, this.d, null, this.f, null);
            }
        }

        public enum b {
            ALLOW_SINGULAR_OVERWRITES,
            FORBID_SINGULAR_OVERWRITES
        }

        /* synthetic */ c(u2 u2Var, boolean z, boolean z2, boolean z3, b bVar, q2 q2Var, int i, a aVar) {
            this(u2Var, z, z2, z3, bVar, q2Var, i);
        }

        public static a a() {
            return new a();
        }

        private c(u2 u2Var, boolean z, boolean z2, boolean z3, b bVar, q2 q2Var, int i) {
            this.a = u2Var;
            this.b = z;
            this.c = z2;
            this.d = z3;
            this.e = bVar;
            this.f = i;
        }
    }

    public static final class d {
        private static final d c = new d(true, u2.c());
        private final boolean a;
        private final u2 b;

        private static class a implements Comparable<a> {
            private Object a;
            private y0 b;
            private final q.g.b c;

            a(Object obj, q.g gVar) {
                if (obj instanceof y0) {
                    this.b = (y0) obj;
                } else {
                    this.a = obj;
                }
                this.c = c(gVar);
            }

            private static q.g.b c(q.g gVar) {
                return gVar.t().k().get(0).s();
            }

            @Override // java.lang.Comparable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compareTo(a aVar) {
                if (e() == null || aVar.e() == null) {
                    o2.a.info("Invalid key for map field.");
                    return -1;
                }
                int i = a.a[this.c.ordinal()];
                if (i == 1) {
                    Boolean bool = (Boolean) e();
                    bool.booleanValue();
                    Boolean bool2 = (Boolean) aVar.e();
                    bool2.booleanValue();
                    return bool.compareTo(bool2);
                }
                if (i == 2) {
                    Long l = (Long) e();
                    l.longValue();
                    Long l2 = (Long) aVar.e();
                    l2.longValue();
                    return l.compareTo(l2);
                }
                if (i == 3) {
                    Integer num = (Integer) e();
                    num.intValue();
                    Integer num2 = (Integer) aVar.e();
                    num2.intValue();
                    return num.compareTo(num2);
                }
                if (i != 4) {
                    return 0;
                }
                String str = (String) e();
                String str2 = (String) aVar.e();
                if (str == null && str2 == null) {
                    return 0;
                }
                if (str == null && str2 != null) {
                    return -1;
                }
                if (str == null || str2 != null) {
                    return str.compareTo(str2);
                }
                return 1;
            }

            Object d() {
                y0 y0Var = this.b;
                return y0Var != null ? y0Var : this.a;
            }

            Object e() {
                y0 y0Var = this.b;
                if (y0Var != null) {
                    return y0Var.n();
                }
                return null;
            }
        }

        private d(boolean z, u2 u2Var) {
            this.a = z;
            this.b = u2Var;
        }

        private void b(n1 n1Var, e eVar) throws IOException {
            if (n1Var.getDescriptorForType().c().equals("google.protobuf.Any") && e(n1Var, eVar)) {
                return;
            }
            h(n1Var, eVar);
        }

        private boolean e(n1 n1Var, e eVar) throws IOException {
            q.b descriptorForType = n1Var.getDescriptorForType();
            q.g gVarI = descriptorForType.i(1);
            q.g gVarI2 = descriptorForType.i(2);
            if (gVarI != null && gVarI.w() == q.g.c.STRING && gVarI2 != null && gVarI2.w() == q.g.c.BYTES) {
                String str = (String) n1Var.getField(gVarI);
                if (str.isEmpty()) {
                    return false;
                }
                Object field = n1Var.getField(gVarI2);
                try {
                    q.b bVarB = this.b.b(str);
                    if (bVarB == null) {
                        return false;
                    }
                    s.c cVarQ = s.m(bVarB).newBuilderForType();
                    cVarQ.mergeFrom((j) field);
                    eVar.d("[");
                    eVar.d(str);
                    eVar.d("] {");
                    eVar.a();
                    eVar.b();
                    b(cVarQ, eVar);
                    eVar.c();
                    eVar.d("}");
                    eVar.a();
                    return true;
                } catch (n0 unused) {
                }
            }
            return false;
        }

        private void f(q.g gVar, Object obj, e eVar) throws IOException {
            if (!gVar.A()) {
                if (!gVar.isRepeated()) {
                    i(gVar, obj, eVar);
                    return;
                }
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    i(gVar, it.next(), eVar);
                }
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it2 = ((List) obj).iterator();
            while (it2.hasNext()) {
                arrayList.add(new a(it2.next(), gVar));
            }
            Collections.sort(arrayList);
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                i(gVar, ((a) it3.next()).d(), eVar);
            }
        }

        private void g(q.g gVar, Object obj, e eVar) throws IOException {
            switch (a.b[gVar.w().ordinal()]) {
                case 1:
                case 2:
                case 3:
                    eVar.d(((Integer) obj).toString());
                    break;
                case 4:
                case 5:
                case 6:
                    eVar.d(((Long) obj).toString());
                    break;
                case 7:
                    eVar.d(((Boolean) obj).toString());
                    break;
                case 8:
                    eVar.d(((Float) obj).toString());
                    break;
                case 9:
                    eVar.d(((Double) obj).toString());
                    break;
                case 10:
                case TYPE_MESSAGE_VALUE:
                    eVar.d(o2.q(((Integer) obj).intValue()));
                    break;
                case TYPE_BYTES_VALUE:
                case TYPE_UINT32_VALUE:
                    eVar.d(o2.r(((Long) obj).longValue()));
                    break;
                case 14:
                    eVar.d("\"");
                    eVar.d(this.a ? p2.e((String) obj) : o2.f((String) obj).replace("\n", "\\n"));
                    eVar.d("\"");
                    break;
                case TYPE_SFIXED32_VALUE:
                    eVar.d("\"");
                    if (obj instanceof j) {
                        eVar.d(o2.d((j) obj));
                    } else {
                        eVar.d(o2.e((byte[]) obj));
                    }
                    eVar.d("\"");
                    break;
                case 16:
                    eVar.d(((q.f) obj).d());
                    break;
                case TYPE_SINT32_VALUE:
                case TYPE_SINT64_VALUE:
                    b((n1) obj, eVar);
                    break;
            }
        }

        private void h(n1 n1Var, e eVar) throws IOException {
            for (Map.Entry<q.g, Object> entry : n1Var.getAllFields().entrySet()) {
                f(entry.getKey(), entry.getValue(), eVar);
            }
            n(n1Var.getUnknownFields(), eVar);
        }

        private void i(q.g gVar, Object obj, e eVar) throws IOException {
            if (gVar.z()) {
                eVar.d("[");
                if (gVar.l().p().k0() && gVar.w() == q.g.c.MESSAGE && gVar.B() && gVar.q() == gVar.t()) {
                    eVar.d(gVar.t().c());
                } else {
                    eVar.d(gVar.c());
                }
                eVar.d("]");
            } else if (gVar.w() == q.g.c.GROUP) {
                eVar.d(gVar.t().d());
            } else {
                eVar.d(gVar.d());
            }
            q.g.b bVarS = gVar.s();
            q.g.b bVar = q.g.b.MESSAGE;
            if (bVarS == bVar) {
                eVar.d(" {");
                eVar.a();
                eVar.b();
            } else {
                eVar.d(ComposeSessionReplayConstants.Formats.COLON_SPACE);
            }
            g(gVar, obj, eVar);
            if (gVar.s() == bVar) {
                eVar.c();
                eVar.d("}");
            }
            eVar.a();
        }

        private static void l(int i, int i2, List<?> list, e eVar) throws IOException {
            for (Object obj : list) {
                eVar.d(String.valueOf(i));
                eVar.d(ComposeSessionReplayConstants.Formats.COLON_SPACE);
                m(i2, obj, eVar);
                eVar.a();
            }
        }

        private static void m(int i, Object obj, e eVar) throws IOException {
            int iB = e3.b(i);
            if (iB == 0) {
                eVar.d(o2.r(((Long) obj).longValue()));
                return;
            }
            if (iB == 1) {
                eVar.d(String.format(null, "0x%016x", (Long) obj));
                return;
            }
            if (iB != 2) {
                if (iB == 3) {
                    n((x2) obj, eVar);
                    return;
                } else {
                    if (iB == 5) {
                        eVar.d(String.format(null, "0x%08x", (Integer) obj));
                        return;
                    }
                    throw new IllegalArgumentException("Bad tag: " + i);
                }
            }
            try {
                x2 x2VarJ = x2.j((j) obj);
                eVar.d("{");
                eVar.a();
                eVar.b();
                n(x2VarJ, eVar);
                eVar.c();
                eVar.d("}");
            } catch (n0 unused) {
                eVar.d("\"");
                eVar.d(o2.d((j) obj));
                eVar.d("\"");
            }
        }

        private static void n(x2 x2Var, e eVar) throws IOException {
            for (Map.Entry<Integer, x2.c> entry : x2Var.b().entrySet()) {
                int iIntValue = entry.getKey().intValue();
                x2.c value = entry.getValue();
                l(iIntValue, 0, value.s(), eVar);
                l(iIntValue, 5, value.l(), eVar);
                l(iIntValue, 1, value.m(), eVar);
                l(iIntValue, 2, value.p(), eVar);
                for (x2 x2Var2 : value.n()) {
                    eVar.d(entry.getKey().toString());
                    eVar.d(" {");
                    eVar.a();
                    eVar.b();
                    n(x2Var2, eVar);
                    eVar.c();
                    eVar.d("}");
                    eVar.a();
                }
            }
        }

        public void c(n1 n1Var, Appendable appendable) throws IOException {
            b(n1Var, o2.i(appendable));
        }

        public void d(x2 x2Var, Appendable appendable) throws IOException {
            n(x2Var, o2.i(appendable));
        }

        public String j(n1 n1Var) {
            try {
                StringBuilder sb = new StringBuilder();
                c(n1Var, sb);
                return sb.toString();
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }

        public String k(x2 x2Var) {
            try {
                StringBuilder sb = new StringBuilder();
                d(x2Var, sb);
                return sb.toString();
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }
    }

    private static final class e {
        private final Appendable a;
        private final StringBuilder b;
        private final boolean c;
        private boolean d;

        /* synthetic */ e(Appendable appendable, boolean z, a aVar) {
            this(appendable, z);
        }

        public void a() throws IOException {
            if (!this.c) {
                this.a.append("\n");
            }
            this.d = true;
        }

        public void b() {
            this.b.append("  ");
        }

        public void c() {
            int length = this.b.length();
            if (length == 0) {
                throw new IllegalArgumentException(" Outdent() without matching Indent().");
            }
            this.b.setLength(length - 2);
        }

        public void d(CharSequence charSequence) throws IOException {
            if (this.d) {
                this.d = false;
                this.a.append(this.c ? " " : this.b);
            }
            this.a.append(charSequence);
        }

        private e(Appendable appendable, boolean z) {
            this.b = new StringBuilder();
            this.d = false;
            this.a = appendable;
            this.c = z;
        }
    }

    private o2() {
    }

    private static int c(byte b2) {
        if (48 > b2 || b2 > 57) {
            return (97 > b2 || b2 > 122) ? b2 - 55 : b2 - 87;
        }
        return b2 - 48;
    }

    public static String d(j jVar) {
        return p2.a(jVar);
    }

    public static String e(byte[] bArr) {
        return p2.c(bArr);
    }

    public static String f(String str) {
        return p2.d(str);
    }

    private static boolean g(byte b2) {
        if (48 <= b2 && b2 <= 57) {
            return true;
        }
        if (97 > b2 || b2 > 102) {
            return 65 <= b2 && b2 <= 70;
        }
        return true;
    }

    private static boolean h(byte b2) {
        return 48 <= b2 && b2 <= 55;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static e i(Appendable appendable) {
        return new e(appendable, false, null);
    }

    static int j(String str) throws NumberFormatException {
        return (int) l(str, true, false);
    }

    static long k(String str) throws NumberFormatException {
        return l(str, true, true);
    }

    private static long l(String str, boolean z, boolean z2) throws NumberFormatException {
        int i;
        int i2 = 0;
        if (str.startsWith("-", 0)) {
            if (!z) {
                throw new NumberFormatException("Number must be positive: " + str);
            }
            i2 = 1;
        }
        int i3 = i2;
        if (str.startsWith("0x", i2)) {
            i2 += 2;
            i = 16;
        } else {
            i = str.startsWith("0", i2) ? 8 : 10;
        }
        String strSubstring = str.substring(i2);
        if (strSubstring.length() < 16) {
            long j = Long.parseLong(strSubstring, i);
            if (i3 != 0) {
                j = -j;
            }
            if (!z2) {
                if (z) {
                    if (j > 2147483647L || j < -2147483648L) {
                        throw new NumberFormatException("Number out of range for 32-bit signed integer: " + str);
                    }
                } else if (j >= 4294967296L || j < 0) {
                    throw new NumberFormatException("Number out of range for 32-bit unsigned integer: " + str);
                }
            }
            return j;
        }
        BigInteger bigInteger = new BigInteger(strSubstring, i);
        if (i3 != 0) {
            bigInteger = bigInteger.negate();
        }
        if (z2) {
            if (z) {
                if (bigInteger.bitLength() > 63) {
                    throw new NumberFormatException("Number out of range for 64-bit signed integer: " + str);
                }
            } else if (bigInteger.bitLength() > 64) {
                throw new NumberFormatException("Number out of range for 64-bit unsigned integer: " + str);
            }
        } else if (z) {
            if (bigInteger.bitLength() > 31) {
                throw new NumberFormatException("Number out of range for 32-bit signed integer: " + str);
            }
        } else if (bigInteger.bitLength() > 32) {
            throw new NumberFormatException("Number out of range for 32-bit unsigned integer: " + str);
        }
        return bigInteger.longValue();
    }

    static int m(String str) throws NumberFormatException {
        return (int) l(str, false, false);
    }

    static long n(String str) throws NumberFormatException {
        return l(str, false, true);
    }

    public static d o() {
        return d.c;
    }

    public static j p(CharSequence charSequence) throws b {
        int i;
        int i2;
        int length;
        int i3;
        j jVarQ = j.q(charSequence.toString());
        int size = jVarQ.size();
        byte[] bArr = new byte[size];
        int i4 = 0;
        int i5 = 0;
        while (i4 < jVarQ.size()) {
            byte bF = jVarQ.f(i4);
            if (bF == 92) {
                int i6 = i4 + 1;
                if (i6 >= jVarQ.size()) {
                    throw new b("Invalid escape sequence: '\\' at end of string.");
                }
                byte bF2 = jVarQ.f(i6);
                if (h(bF2)) {
                    int iC = c(bF2);
                    int i7 = i4 + 2;
                    if (i7 < jVarQ.size() && h(jVarQ.f(i7))) {
                        iC = (iC * 8) + c(jVarQ.f(i7));
                        i6 = i7;
                    }
                    i4 = i6 + 1;
                    if (i4 >= jVarQ.size() || !h(jVarQ.f(i4))) {
                        i4 = i6;
                    } else {
                        iC = (iC * 8) + c(jVarQ.f(i4));
                    }
                    i3 = i5 + 1;
                    bArr[i5] = (byte) iC;
                } else {
                    if (bF2 == 34) {
                        i = i5 + 1;
                        bArr[i5] = 34;
                    } else if (bF2 == 39) {
                        i = i5 + 1;
                        bArr[i5] = 39;
                    } else if (bF2 != 63) {
                        if (bF2 == 85) {
                            int i8 = i4 + 2;
                            i2 = i4 + 9;
                            if (i2 >= jVarQ.size()) {
                                throw new b("Invalid escape sequence: '\\U' with too few hex chars");
                            }
                            int iC2 = 0;
                            int i9 = i8;
                            while (true) {
                                int i10 = i4 + 10;
                                if (i9 < i10) {
                                    byte bF3 = jVarQ.f(i9);
                                    if (!g(bF3)) {
                                        throw new b("Invalid escape sequence: '\\U' with too few hex chars");
                                    }
                                    iC2 = (iC2 << 4) | c(bF3);
                                    i9++;
                                } else {
                                    if (!Character.isValidCodePoint(iC2)) {
                                        throw new b("Invalid escape sequence: '\\U" + jVarQ.G(i8, i10).M() + "' is not a valid code point value");
                                    }
                                    Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(iC2);
                                    if (unicodeBlockOf != null && (unicodeBlockOf.equals(Character.UnicodeBlock.LOW_SURROGATES) || unicodeBlockOf.equals(Character.UnicodeBlock.HIGH_SURROGATES) || unicodeBlockOf.equals(Character.UnicodeBlock.HIGH_PRIVATE_USE_SURROGATES))) {
                                        throw new b("Invalid escape sequence: '\\U" + jVarQ.G(i8, i10).M() + "' refers to a surrogate code unit");
                                    }
                                    byte[] bytes = new String(new int[]{iC2}, 0, 1).getBytes(m0.b);
                                    System.arraycopy(bytes, 0, bArr, i5, bytes.length);
                                    length = bytes.length;
                                }
                            }
                        } else if (bF2 == 92) {
                            i = i5 + 1;
                            bArr[i5] = 92;
                        } else if (bF2 == 102) {
                            i = i5 + 1;
                            bArr[i5] = 12;
                        } else if (bF2 == 110) {
                            i = i5 + 1;
                            bArr[i5] = 10;
                        } else if (bF2 == 114) {
                            i = i5 + 1;
                            bArr[i5] = 13;
                        } else if (bF2 == 120) {
                            int i11 = i4 + 2;
                            if (i11 >= jVarQ.size() || !g(jVarQ.f(i11))) {
                                throw new b("Invalid escape sequence: '\\x' with no digits");
                            }
                            int iC3 = c(jVarQ.f(i11));
                            i4 += 3;
                            if (i4 >= jVarQ.size() || !g(jVarQ.f(i4))) {
                                i4 = i11;
                            } else {
                                iC3 = (iC3 * 16) + c(jVarQ.f(i4));
                            }
                            i3 = i5 + 1;
                            bArr[i5] = (byte) iC3;
                        } else if (bF2 == 97) {
                            i = i5 + 1;
                            bArr[i5] = 7;
                        } else if (bF2 != 98) {
                            switch (bF2) {
                                case 116:
                                    i = i5 + 1;
                                    bArr[i5] = 9;
                                    break;
                                case 117:
                                    int i12 = i4 + 2;
                                    i2 = i4 + 5;
                                    if (i2 < jVarQ.size() && g(jVarQ.f(i12))) {
                                        int i13 = i4 + 3;
                                        if (g(jVarQ.f(i13))) {
                                            int i14 = i4 + 4;
                                            if (g(jVarQ.f(i14)) && g(jVarQ.f(i2))) {
                                                char c2 = (char) ((c(jVarQ.f(i14)) << 4) | (c(jVarQ.f(i12)) << 12) | (c(jVarQ.f(i13)) << 8) | c(jVarQ.f(i2)));
                                                if (c2 >= 55296 && c2 <= 57343) {
                                                    throw new b("Invalid escape sequence: '\\u' refers to a surrogate");
                                                }
                                                byte[] bytes2 = Character.toString(c2).getBytes(m0.b);
                                                System.arraycopy(bytes2, 0, bArr, i5, bytes2.length);
                                                length = bytes2.length;
                                                break;
                                            }
                                        }
                                    }
                                    throw new b("Invalid escape sequence: '\\u' with too few hex chars");
                                case 118:
                                    i = i5 + 1;
                                    bArr[i5] = 11;
                                    break;
                                default:
                                    throw new b("Invalid escape sequence: '\\" + ((char) bF2) + '\'');
                            }
                        } else {
                            i = i5 + 1;
                            bArr[i5] = 8;
                        }
                        i5 += length;
                        i4 = i2;
                    } else {
                        i = i5 + 1;
                        bArr[i5] = 63;
                    }
                    i5 = i;
                    i4 = i6;
                }
                i5 = i3;
            } else {
                bArr[i5] = bF;
                i5++;
            }
            i4++;
        }
        return size == i5 ? j.S(bArr) : j.p(bArr, 0, i5);
    }

    public static String q(int i) {
        return i >= 0 ? Integer.toString(i) : Long.toString(((long) i) & 4294967295L);
    }

    public static String r(long j) {
        return j >= 0 ? Long.toString(j) : BigInteger.valueOf(j & Long.MAX_VALUE).setBit(63).toString();
    }
}
