package ei0;

import com.newrelic.com.google.gson.reflect.TypeToken;
import com.newrelic.com.google.gson.t;
import com.newrelic.com.google.gson.x;
import com.newrelic.com.google.gson.y;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends x<Date> {
    public static final y b = new a();
    private final List<DateFormat> a;

    class a implements y {
        a() {
        }

        @Override // com.newrelic.com.google.gson.y
        public <T> x<T> a(com.newrelic.com.google.gson.e eVar, TypeToken<T> typeToken) {
            if (typeToken.getRawType() == Date.class) {
                return new c();
            }
            return null;
        }
    }

    public c() {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (di0.e.e()) {
            arrayList.add(di0.j.c(2, 2));
        }
    }

    private synchronized Date e(String str) {
        Iterator<DateFormat> it = this.a.iterator();
        while (it.hasNext()) {
            try {
                return it.next().parse(str);
            } catch (ParseException unused) {
            }
        }
        try {
            return fi0.a.c(str, new ParsePosition(0));
        } catch (ParseException e) {
            throw new t(str, e);
        }
    }

    @Override // com.newrelic.com.google.gson.x
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Date b(ii0.a aVar) throws IOException {
        if (aVar.z0() != ii0.b.NULL) {
            return e(aVar.u0());
        }
        aVar.o0();
        return null;
    }

    @Override // com.newrelic.com.google.gson.x
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public synchronized void d(ii0.c cVar, Date date) throws IOException {
        try {
            if (date == null) {
                cVar.b0();
            } else {
                cVar.L0(this.a.get(0).format(date));
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
