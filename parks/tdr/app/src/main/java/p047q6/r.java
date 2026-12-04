package p047q6;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: LongSerializationPolicy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class r {
    public static final r a;
    public static final r b;
    private static final /* synthetic */ r[] c;

    /* JADX INFO: compiled from: LongSerializationPolicy.java */
    final enum a extends r {
        a(String str, int i) {
            super(str, i, null);
        }
    }

    static {
        a aVar = new a("DEFAULT", 0);
        a = aVar;
        r rVar = new r("STRING", 1) { // from class: q6.r.b
            {
                a aVar2 = null;
            }
        };
        b = rVar;
        c = new r[]{aVar, rVar};
    }

    private r(String str, int i) {
        super(str, i);
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) c.clone();
    }

    /* synthetic */ r(String str, int i, a aVar) {
        this(str, i);
    }
}
