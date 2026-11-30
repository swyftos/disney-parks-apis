package hi0;

import com.newrelic.com.google.gson.e;
import com.newrelic.com.google.gson.reflect.TypeToken;
import com.newrelic.com.google.gson.t;
import com.newrelic.com.google.gson.x;
import com.newrelic.com.google.gson.y;
import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
final class b extends x<Time> {
    static final y b = new a();
    private final DateFormat a;

    class a implements y {
        a() {
        }

        @Override // com.newrelic.com.google.gson.y
        public <T> x<T> a(e eVar, TypeToken<T> typeToken) {
            Class<? super T> rawType = typeToken.getRawType();
            a aVar = null;
            if (rawType == Time.class) {
                return new b(aVar);
            }
            return null;
        }
    }

    /* synthetic */ b(a aVar) {
        this();
    }

    @Override // com.newrelic.com.google.gson.x
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public synchronized Time b(ii0.a aVar) throws IOException {
        if (aVar.z0() == ii0.b.NULL) {
            aVar.o0();
            return null;
        }
        try {
            return new Time(this.a.parse(aVar.u0()).getTime());
        } catch (ParseException e) {
            throw new t(e);
        }
    }

    @Override // com.newrelic.com.google.gson.x
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public synchronized void d(ii0.c cVar, Time time) throws IOException {
        cVar.L0(time == null ? null : this.a.format((Date) time));
    }

    private b() {
        this.a = new SimpleDateFormat("hh:mm:ss a");
    }
}
