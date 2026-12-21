package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: WireFormat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f18223a = c(1, 3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f18224b = c(1, 4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f18225c = c(2, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f18226d = c(3, 2);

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
        public static final b f18227c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f18228d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final b f18229e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final b f18230f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final b f18231g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final b f18232h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final b f18233i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final b f18234j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final b f18235k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final b f18236l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final b f18237m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final b f18238n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final b f18239o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final b f18240p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f18241q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final b f18242r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final b f18243s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final b f18244t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final /* synthetic */ b[] f18245u;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f18246a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f18247b;

        /* JADX INFO: compiled from: WireFormat.java */
        final enum a extends b {
            a(String str, int i10, c cVar, int i11) {
                super(str, i10, cVar, i11);
            }
        }

        /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WireFormat.java */
        final enum C0211b extends b {
            C0211b(String str, int i10, c cVar, int i11) {
                super(str, i10, cVar, i11);
            }
        }

        /* JADX INFO: compiled from: WireFormat.java */
        final enum c extends b {
            c(String str, int i10, c cVar, int i11) {
                super(str, i10, cVar, i11);
            }
        }

        /* JADX INFO: compiled from: WireFormat.java */
        final enum d extends b {
            d(String str, int i10, c cVar, int i11) {
                super(str, i10, cVar, i11);
            }
        }

        static {
            b bVar = new b("DOUBLE", 0, c.DOUBLE, 1);
            f18227c = bVar;
            b bVar2 = new b("FLOAT", 1, c.FLOAT, 5);
            f18228d = bVar2;
            c cVar = c.LONG;
            b bVar3 = new b("INT64", 2, cVar, 0);
            f18229e = bVar3;
            b bVar4 = new b("UINT64", 3, cVar, 0);
            f18230f = bVar4;
            c cVar2 = c.INT;
            b bVar5 = new b("INT32", 4, cVar2, 0);
            f18231g = bVar5;
            b bVar6 = new b("FIXED64", 5, cVar, 1);
            f18232h = bVar6;
            b bVar7 = new b("FIXED32", 6, cVar2, 5);
            f18233i = bVar7;
            b bVar8 = new b("BOOL", 7, c.BOOLEAN, 0);
            f18234j = bVar8;
            a aVar = new a("STRING", 8, c.STRING, 2);
            f18235k = aVar;
            c cVar3 = c.MESSAGE;
            C0211b c0211b = new C0211b("GROUP", 9, cVar3, 3);
            f18236l = c0211b;
            c cVar4 = new c("MESSAGE", 10, cVar3, 2);
            f18237m = cVar4;
            d dVar = new d("BYTES", 11, c.BYTE_STRING, 2);
            f18238n = dVar;
            b bVar9 = new b("UINT32", 12, cVar2, 0);
            f18239o = bVar9;
            b bVar10 = new b("ENUM", 13, c.ENUM, 0);
            f18240p = bVar10;
            b bVar11 = new b("SFIXED32", 14, cVar2, 5);
            f18241q = bVar11;
            b bVar12 = new b("SFIXED64", 15, cVar, 1);
            f18242r = bVar12;
            b bVar13 = new b("SINT32", 16, cVar2, 0);
            f18243s = bVar13;
            b bVar14 = new b("SINT64", 17, cVar, 0);
            f18244t = bVar14;
            f18245u = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, aVar, c0211b, cVar4, dVar, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f18245u.clone();
        }

        public c a() {
            return this.f18246a;
        }

        public int b() {
            return this.f18247b;
        }

        private b(String str, int i10, c cVar, int i11) {
            super(str, i10);
            this.f18246a = cVar;
            this.f18247b = i11;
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
        BYTE_STRING(AbstractC2283g.f18110b),
        ENUM(null),
        MESSAGE(null);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f18258a;

        c(Object obj) {
            this.f18258a = obj;
        }
    }

    public static int a(int i10) {
        return i10 >>> 3;
    }

    public static int b(int i10) {
        return i10 & 7;
    }

    static int c(int i10, int i11) {
        return (i10 << 3) | i11;
    }
}
