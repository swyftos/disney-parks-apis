package ei0;

import com.newrelic.com.google.gson.t;
import com.newrelic.com.google.gson.x;
import com.newrelic.com.google.gson.y;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class d<T extends Date> extends x<T> {
    private final b<T> a;
    private final List<DateFormat> b;

    public static abstract class b<T extends Date> {
        public static final b<Date> b = new a(Date.class);
        private final Class<T> a;

        class a extends b<Date> {
            a(Class cls) {
                super(cls);
            }

            @Override // ei0.d.b
            protected Date d(Date date) {
                return date;
            }
        }

        protected b(Class<T> cls) {
            this.a = cls;
        }

        private final y c(d<T> dVar) {
            return n.b(this.a, dVar);
        }

        public final y a(int i, int i2) {
            return c(new d<>(this, i, i2));
        }

        public final y b(String str) {
            return c(new d<>(this, str));
        }

        protected abstract T d(Date date);
    }

    private Date e(String str) {
        synchronized (this.b) {
            try {
                Iterator<DateFormat> it = this.b.iterator();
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
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.newrelic.com.google.gson.x
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public T b(ii0.a aVar) throws IOException {
        if (aVar.z0() == ii0.b.NULL) {
            aVar.o0();
            return null;
        }
        return (T) this.a.d(e(aVar.u0()));
    }

    @Override // com.newrelic.com.google.gson.x
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void d(ii0.c cVar, Date date) throws IOException {
        if (date == null) {
            cVar.b0();
            return;
        }
        synchronized (this.b) {
            cVar.L0(this.b.get(0).format(date));
        }
    }

    public String toString() {
        DateFormat dateFormat = this.b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }

    private d(b<T> bVar, String str) {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.a = (b) di0.a.b(bVar);
        Locale locale = Locale.US;
        arrayList.add(new SimpleDateFormat(str, locale));
        if (Locale.getDefault().equals(locale)) {
            return;
        }
        arrayList.add(new SimpleDateFormat(str));
    }

    private d(b<T> bVar, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.a = (b) di0.a.b(bVar);
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i, i2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i, i2));
        }
        if (di0.e.e()) {
            arrayList.add(di0.j.c(i, i2));
        }
    }
}
