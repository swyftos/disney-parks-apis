package ei0;

import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.com.google.gson.reflect.TypeToken;
import com.newrelic.com.google.gson.v;
import com.newrelic.com.google.gson.w;
import com.newrelic.com.google.gson.x;
import com.newrelic.com.google.gson.y;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends x<Object> {
    private static final y c = f(v.DOUBLE);
    private final com.newrelic.com.google.gson.e a;
    private final w b;

    class a implements y {
        final /* synthetic */ w a;

        a(w wVar) {
            this.a = wVar;
        }

        @Override // com.newrelic.com.google.gson.y
        public <T> x<T> a(com.newrelic.com.google.gson.e eVar, TypeToken<T> typeToken) {
            a aVar = null;
            if (typeToken.getRawType() == Object.class) {
                return new j(eVar, this.a, aVar);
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
                iArr[ii0.b.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ii0.b.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ii0.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ii0.b.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ii0.b.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ii0.b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* synthetic */ j(com.newrelic.com.google.gson.e eVar, w wVar, a aVar) {
        this(eVar, wVar);
    }

    public static y e(w wVar) {
        return wVar == v.DOUBLE ? c : f(wVar);
    }

    private static y f(w wVar) {
        return new a(wVar);
    }

    @Override // com.newrelic.com.google.gson.x
    public Object b(ii0.a aVar) throws IOException {
        switch (b.a[aVar.z0().ordinal()]) {
            case 1:
                ArrayList arrayList = new ArrayList();
                aVar.b();
                while (aVar.Q()) {
                    arrayList.add(b(aVar));
                }
                aVar.H();
                return arrayList;
            case 2:
                di0.h hVar = new di0.h();
                aVar.n();
                while (aVar.Q()) {
                    hVar.put(aVar.m0(), b(aVar));
                }
                aVar.K();
                return hVar;
            case 3:
                return aVar.u0();
            case 4:
                return this.b.readNumber(aVar);
            case AgentLog.DEBUG /* 5 */:
                return Boolean.valueOf(aVar.b0());
            case 6:
                aVar.o0();
                return null;
            default:
                throw new IllegalStateException();
        }
    }

    @Override // com.newrelic.com.google.gson.x
    public void d(ii0.c cVar, Object obj) throws IOException {
        if (obj == null) {
            cVar.b0();
            return;
        }
        x xVarM = this.a.m(obj.getClass());
        if (!(xVarM instanceof j)) {
            xVarM.d(cVar, obj);
        } else {
            cVar.E();
            cVar.K();
        }
    }

    private j(com.newrelic.com.google.gson.e eVar, w wVar) {
        this.a = eVar;
        this.b = wVar;
    }
}
