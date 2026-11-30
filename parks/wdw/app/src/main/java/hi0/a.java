package hi0;

import com.disney.wdpro.friendsservices.utils.TimeUtility;
import com.newrelic.com.google.gson.e;
import com.newrelic.com.google.gson.reflect.TypeToken;
import com.newrelic.com.google.gson.t;
import com.newrelic.com.google.gson.x;
import com.newrelic.com.google.gson.y;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes4.dex */
final class a extends x<Date> {
    static final y b = new C0021a();
    private final DateFormat a;

    /* JADX INFO: renamed from: hi0.a$a, reason: collision with other inner class name */
    class C0021a implements y {
        C0021a() {
        }

        @Override // com.newrelic.com.google.gson.y
        public <T> x<T> a(e eVar, TypeToken<T> typeToken) {
            Class<? super T> rawType = typeToken.getRawType();
            C0021a c0021a = null;
            if (rawType == Date.class) {
                return new a(c0021a);
            }
            return null;
        }
    }

    /* synthetic */ a(C0021a c0021a) {
        this();
    }

    @Override // com.newrelic.com.google.gson.x
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public synchronized Date b(ii0.a aVar) throws IOException {
        if (aVar.z0() == ii0.b.NULL) {
            aVar.o0();
            return null;
        }
        try {
            return new Date(this.a.parse(aVar.u0()).getTime());
        } catch (ParseException e) {
            throw new t(e);
        }
    }

    @Override // com.newrelic.com.google.gson.x
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public synchronized void d(ii0.c cVar, Date date) throws IOException {
        cVar.L0(date == null ? null : this.a.format((java.util.Date) date));
    }

    private a() {
        this.a = new SimpleDateFormat(TimeUtility.SHORT_MONTH_DAY_YEAR);
    }
}
