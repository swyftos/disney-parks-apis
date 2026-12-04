package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: WireFormat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f8871a = c(1, 3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f8872b = c(1, 4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f8873c = c(2, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f8874d = c(3, 2);

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'e' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: WireFormat.java */
    public static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f8875c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f8876d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final b f8877e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final b f8878f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final b f8879g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final b f8880h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final b f8881i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final b f8882j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final b f8883k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final b f8884l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final b f8885m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final b f8886n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final b f8887o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final b f8888p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f8889q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final b f8890r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final b f8891s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final b f8892t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final /* synthetic */ b[] f8893u;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f8894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f8895b;

        /* JADX INFO: compiled from: WireFormat.java */
        final enum a extends b {
            a(String str, int i5, c cVar, int i6) {
                super(str, i5, cVar, i6);
            }
        }

        /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WireFormat.java */
        final enum C0095b extends b {
            C0095b(String str, int i5, c cVar, int i6) {
                super(str, i5, cVar, i6);
            }
        }

        /* JADX INFO: compiled from: WireFormat.java */
        final enum c extends b {
            c(String str, int i5, c cVar, int i6) {
                super(str, i5, cVar, i6);
            }
        }

        /* JADX INFO: compiled from: WireFormat.java */
        final enum d extends b {
            d(String str, int i5, c cVar, int i6) {
                super(str, i5, cVar, i6);
            }
        }

        static {
            b bVar = new b("DOUBLE", 0, c.DOUBLE, 1);
            f8875c = bVar;
            b bVar2 = new b("FLOAT", 1, c.FLOAT, 5);
            f8876d = bVar2;
            c cVar = c.LONG;
            b bVar3 = new b("INT64", 2, cVar, 0);
            f8877e = bVar3;
            b bVar4 = new b("UINT64", 3, cVar, 0);
            f8878f = bVar4;
            c cVar2 = c.INT;
            b bVar5 = new b("INT32", 4, cVar2, 0);
            f8879g = bVar5;
            b bVar6 = new b("FIXED64", 5, cVar, 1);
            f8880h = bVar6;
            b bVar7 = new b("FIXED32", 6, cVar2, 5);
            f8881i = bVar7;
            b bVar8 = new b("BOOL", 7, c.BOOLEAN, 0);
            f8882j = bVar8;
            a aVar = new a("STRING", 8, c.STRING, 2);
            f8883k = aVar;
            c cVar3 = c.MESSAGE;
            C0095b c0095b = new C0095b("GROUP", 9, cVar3, 3);
            f8884l = c0095b;
            c cVar4 = new c("MESSAGE", 10, cVar3, 2);
            f8885m = cVar4;
            d dVar = new d("BYTES", 11, c.BYTE_STRING, 2);
            f8886n = dVar;
            b bVar9 = new b("UINT32", 12, cVar2, 0);
            f8887o = bVar9;
            b bVar10 = new b("ENUM", 13, c.ENUM, 0);
            f8888p = bVar10;
            b bVar11 = new b("SFIXED32", 14, cVar2, 5);
            f8889q = bVar11;
            b bVar12 = new b("SFIXED64", 15, cVar, 1);
            f8890r = bVar12;
            b bVar13 = new b("SINT32", 16, cVar2, 0);
            f8891s = bVar13;
            b bVar14 = new b("SINT64", 17, cVar, 0);
            f8892t = bVar14;
            f8893u = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, aVar, c0095b, cVar4, dVar, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f8893u.clone();
        }

        public c a() {
            return this.f8894a;
        }

        public int b() {
            return this.f8895b;
        }

        private b(String str, int i5, c cVar, int i6) {
            super(str, i5);
            this.f8894a = cVar;
            this.f8895b = i6;
        }
    }

    /* JADX INFO: compiled from: WireFormat.java */
    public enum c {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(0.0d)),
        BOOLEAN(Boolean.FALSE),
        STRING(""),
        BYTE_STRING(AbstractC0810g.f8758b),
        ENUM(null),
        MESSAGE(null);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f8906a;

        c(Object obj) {
            this.f8906a = obj;
        }
    }

    public static int a(int i5) {
        return i5 >>> 3;
    }

    public static int b(int i5) {
        return i5 & 7;
    }

    static int c(int i5, int i6) {
        return (i5 << 3) | i6;
    }
}
