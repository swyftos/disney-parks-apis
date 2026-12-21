package p165m6;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: LongSerializationPolicy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f47883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r f47884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ r[] f47885c;

    /* JADX INFO: compiled from: LongSerializationPolicy.java */
    final enum a extends r {
        a(String str, int i10) {
            super(str, i10, null);
        }
    }

    static {
        a aVar = new a("DEFAULT", 0);
        f47883a = aVar;
        r rVar = new r("STRING", 1) { // from class: m6.r.b
            {
                a aVar2 = null;
            }
        };
        f47884b = rVar;
        f47885c = new r[]{aVar, rVar};
    }

    private r(String str, int i10) {
        super(str, i10);
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f47885c.clone();
    }

    /* synthetic */ r(String str, int i10, a aVar) {
        this(str, i10);
    }
}
