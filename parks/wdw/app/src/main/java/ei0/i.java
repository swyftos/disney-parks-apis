package ei0;

import com.newrelic.com.google.gson.reflect.TypeToken;
import com.newrelic.com.google.gson.t;
import com.newrelic.com.google.gson.v;
import com.newrelic.com.google.gson.w;
import com.newrelic.com.google.gson.x;
import com.newrelic.com.google.gson.y;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends x<Number> {
    private static final y b = f(v.LAZILY_PARSED_NUMBER);
    private final w a;

    class a implements y {
        a() {
        }

        @Override // com.newrelic.com.google.gson.y
        public <T> x<T> a(com.newrelic.com.google.gson.e eVar, TypeToken<T> typeToken) {
            if (typeToken.getRawType() == Number.class) {
                return i.this;
            }
            return null;
        }
    }

    static /* synthetic */ class b {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ii0.b.values().length];
            a = iArr;
            try {
                iArr[ii0.b.NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ii0.b.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ii0.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private i(w wVar) {
        this.a = wVar;
    }

    public static y e(w wVar) {
        return wVar == v.LAZILY_PARSED_NUMBER ? b : f(wVar);
    }

    private static y f(w wVar) {
        return new i(wVar).new a();
    }

    @Override // com.newrelic.com.google.gson.x
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Number b(ii0.a aVar) throws IOException {
        ii0.b bVarZ0 = aVar.z0();
        int i = b.a[bVarZ0.ordinal()];
        if (i == 1) {
            aVar.o0();
            return null;
        }
        if (i == 2 || i == 3) {
            return this.a.readNumber(aVar);
        }
        throw new t("Expecting number, got: " + bVarZ0);
    }

    @Override // com.newrelic.com.google.gson.x
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void d(ii0.c cVar, Number number) throws IOException {
        cVar.I0(number);
    }
}
