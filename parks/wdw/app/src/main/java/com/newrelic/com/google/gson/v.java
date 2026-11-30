package com.newrelic.com.google.gson;

import java.io.IOException;
import java.math.BigDecimal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public abstract class v implements w {
    private static final /* synthetic */ v[] $VALUES;
    public static final v BIG_DECIMAL;
    public static final v DOUBLE;
    public static final v LAZILY_PARSED_NUMBER;
    public static final v LONG_OR_DOUBLE;

    final enum a extends v {
        a(String str, int i) {
            super(str, i, null);
        }

        @Override // com.newrelic.com.google.gson.v, com.newrelic.com.google.gson.w
        public Double readNumber(ii0.a aVar) throws IOException {
            return Double.valueOf(aVar.d0());
        }
    }

    static {
        a aVar = new a("DOUBLE", 0);
        DOUBLE = aVar;
        v vVar = new v("LAZILY_PARSED_NUMBER", 1) { // from class: com.newrelic.com.google.gson.v.b
            {
                a aVar2 = null;
            }

            @Override // com.newrelic.com.google.gson.v, com.newrelic.com.google.gson.w
            public Number readNumber(ii0.a aVar2) throws IOException {
                return new di0.g(aVar2.u0());
            }
        };
        LAZILY_PARSED_NUMBER = vVar;
        v vVar2 = new v("LONG_OR_DOUBLE", 2) { // from class: com.newrelic.com.google.gson.v.c
            {
                a aVar2 = null;
            }

            @Override // com.newrelic.com.google.gson.v, com.newrelic.com.google.gson.w
            public Number readNumber(ii0.a aVar2) throws IOException, o {
                String strU0 = aVar2.u0();
                try {
                    try {
                        return Long.valueOf(Long.parseLong(strU0));
                    } catch (NumberFormatException unused) {
                        Double dValueOf = Double.valueOf(strU0);
                        if (dValueOf.isInfinite() || dValueOf.isNaN()) {
                            if (!aVar2.U()) {
                                throw new ii0.d("JSON forbids NaN and infinities: " + dValueOf + "; at path " + aVar2.getPath());
                            }
                        }
                        return dValueOf;
                    }
                } catch (NumberFormatException e) {
                    throw new o("Cannot parse " + strU0 + "; at path " + aVar2.getPath(), e);
                }
            }
        };
        LONG_OR_DOUBLE = vVar2;
        v vVar3 = new v("BIG_DECIMAL", 3) { // from class: com.newrelic.com.google.gson.v.d
            {
                a aVar2 = null;
            }

            @Override // com.newrelic.com.google.gson.v, com.newrelic.com.google.gson.w
            public BigDecimal readNumber(ii0.a aVar2) throws IOException {
                String strU0 = aVar2.u0();
                try {
                    return new BigDecimal(strU0);
                } catch (NumberFormatException e) {
                    throw new o("Cannot parse " + strU0 + "; at path " + aVar2.getPath(), e);
                }
            }
        };
        BIG_DECIMAL = vVar3;
        $VALUES = new v[]{aVar, vVar, vVar2, vVar3};
    }

    private v(String str, int i) {
        super(str, i);
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) $VALUES.clone();
    }

    @Override // com.newrelic.com.google.gson.w
    public abstract /* synthetic */ Number readNumber(ii0.a aVar) throws IOException;

    /* synthetic */ v(String str, int i, a aVar) {
        this(str, i);
    }
}
