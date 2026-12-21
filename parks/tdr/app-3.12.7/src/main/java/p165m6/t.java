package p165m6;

import com.google.gson.JsonParseException;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.math.BigDecimal;
import p190o6.f;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ToNumberPolicy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class t implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f47891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f47892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t f47893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t f47894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ t[] f47895e;

    /* JADX INFO: compiled from: ToNumberPolicy.java */
    final enum a extends t {
        a(String str, int i10) {
            super(str, i10, null);
        }

        @Override // p165m6.u
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Double a(p229r6.a aVar) throws IOException {
            return Double.valueOf(aVar.b0());
        }
    }

    static {
        a aVar = new a("DOUBLE", 0);
        f47891a = aVar;
        t tVar = new t("LAZILY_PARSED_NUMBER", 1) { // from class: m6.t.b
            {
                a aVar2 = null;
            }

            @Override // p165m6.u
            public Number a(p229r6.a aVar2) throws IOException {
                return new f(aVar2.L0());
            }
        };
        f47892b = tVar;
        t tVar2 = new t("LONG_OR_DOUBLE", 2) { // from class: m6.t.c
            {
                a aVar2 = null;
            }

            @Override // p165m6.u
            public Number a(p229r6.a aVar2) throws JsonParseException, IOException {
                String strL0 = aVar2.L0();
                try {
                    try {
                        return Long.valueOf(Long.parseLong(strL0));
                    } catch (NumberFormatException unused) {
                        Double dValueOf = Double.valueOf(strL0);
                        if (dValueOf.isInfinite() || dValueOf.isNaN()) {
                            if (!aVar2.T()) {
                                throw new MalformedJsonException("JSON forbids NaN and infinities: " + dValueOf + "; at path " + aVar2.R());
                            }
                        }
                        return dValueOf;
                    }
                } catch (NumberFormatException e10) {
                    throw new JsonParseException("Cannot parse " + strL0 + "; at path " + aVar2.R(), e10);
                }
            }
        };
        f47893c = tVar2;
        t tVar3 = new t("BIG_DECIMAL", 3) { // from class: m6.t.d
            {
                a aVar2 = null;
            }

            @Override // p165m6.u
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public BigDecimal a(p229r6.a aVar2) throws IOException {
                String strL0 = aVar2.L0();
                try {
                    return new BigDecimal(strL0);
                } catch (NumberFormatException e10) {
                    throw new JsonParseException("Cannot parse " + strL0 + "; at path " + aVar2.R(), e10);
                }
            }
        };
        f47894d = tVar3;
        f47895e = new t[]{aVar, tVar, tVar2, tVar3};
    }

    private t(String str, int i10) {
        super(str, i10);
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) f47895e.clone();
    }

    /* synthetic */ t(String str, int i10, a aVar) {
        this(str, i10);
    }
}
