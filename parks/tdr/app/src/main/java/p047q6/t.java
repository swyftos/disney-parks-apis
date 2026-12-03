package p047q6;

import com.google.gson.JsonParseException;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.math.BigDecimal;
import p053s6.f;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ToNumberPolicy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class t implements u {
    public static final t a;
    public static final t b;
    public static final t c;
    public static final t d;
    private static final /* synthetic */ t[] e;

    /* JADX INFO: compiled from: ToNumberPolicy.java */
    final enum a extends t {
        a(String str, int i) {
            super(str, i, null);
        }

        @Override // p047q6.u
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Double a(p064v6.a aVar) throws IOException {
            return Double.valueOf(aVar.b0());
        }
    }

    static {
        a aVar = new a("DOUBLE", 0);
        a = aVar;
        t tVar = new t("LAZILY_PARSED_NUMBER", 1) { // from class: q6.t.b
            {
                a aVar2 = null;
            }

            @Override // p047q6.u
            public Number a(p064v6.a aVar2) throws IOException {
                return new f(aVar2.L0());
            }
        };
        b = tVar;
        t tVar2 = new t("LONG_OR_DOUBLE", 2) { // from class: q6.t.c
            {
                a aVar2 = null;
            }

            @Override // p047q6.u
            public Number a(p064v6.a aVar2) throws JsonParseException, IOException {
                String strL0 = aVar2.L0();
                try {
                    try {
                        return Long.valueOf(Long.parseLong(strL0));
                    } catch (NumberFormatException unused) {
                        Double dValueOf = Double.valueOf(strL0);
                        if (dValueOf.isInfinite() || dValueOf.isNaN()) {
                            if (!aVar2.T()) {
                                throw new MalformedJsonException("JSON forbids NaN and infinities: " + dValueOf + "; at path " + aVar2.Q());
                            }
                        }
                        return dValueOf;
                    }
                } catch (NumberFormatException e2) {
                    throw new JsonParseException("Cannot parse " + strL0 + "; at path " + aVar2.Q(), e2);
                }
            }
        };
        c = tVar2;
        t tVar3 = new t("BIG_DECIMAL", 3) { // from class: q6.t.d
            {
                a aVar2 = null;
            }

            @Override // p047q6.u
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public BigDecimal a(p064v6.a aVar2) throws IOException {
                String strL0 = aVar2.L0();
                try {
                    return new BigDecimal(strL0);
                } catch (NumberFormatException e2) {
                    throw new JsonParseException("Cannot parse " + strL0 + "; at path " + aVar2.Q(), e2);
                }
            }
        };
        d = tVar3;
        e = new t[]{aVar, tVar, tVar2, tVar3};
    }

    private t(String str, int i) {
        super(str, i);
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) e.clone();
    }

    /* synthetic */ t(String str, int i, a aVar) {
        this(str, i);
    }
}
