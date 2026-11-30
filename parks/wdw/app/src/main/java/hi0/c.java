package hi0;

import com.newrelic.com.google.gson.e;
import com.newrelic.com.google.gson.reflect.TypeToken;
import com.newrelic.com.google.gson.x;
import com.newrelic.com.google.gson.y;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
class c extends x<Timestamp> {
    static final y b = new a();
    private final x<Date> a;

    class a implements y {
        a() {
        }

        @Override // com.newrelic.com.google.gson.y
        public <T> x<T> a(e eVar, TypeToken<T> typeToken) {
            a aVar = null;
            if (typeToken.getRawType() == Timestamp.class) {
                return new c(eVar.m(Date.class), aVar);
            }
            return null;
        }
    }

    /* synthetic */ c(x xVar, a aVar) {
        this(xVar);
    }

    @Override // com.newrelic.com.google.gson.x
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Timestamp b(ii0.a aVar) throws IOException {
        Date dateB = this.a.b(aVar);
        if (dateB != null) {
            return new Timestamp(dateB.getTime());
        }
        return null;
    }

    @Override // com.newrelic.com.google.gson.x
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(ii0.c cVar, Timestamp timestamp) throws IOException {
        this.a.d(cVar, timestamp);
    }

    private c(x<Date> xVar) {
        this.a = xVar;
    }
}
