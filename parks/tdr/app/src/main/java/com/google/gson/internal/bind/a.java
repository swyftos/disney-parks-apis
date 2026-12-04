package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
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
import p047q6.v;
import p047q6.w;
import p053s6.i;

/* JADX INFO: compiled from: DefaultDateTypeAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class a<T extends Date> extends v<T> {
    private final b<T> a;
    private final List<DateFormat> b;

    private Date e(p064v6.a aVar) throws IOException {
        String strL0 = aVar.L0();
        synchronized (this.b) {
            try {
                Iterator<DateFormat> it = this.b.iterator();
                while (it.hasNext()) {
                    try {
                        return it.next().parse(strL0);
                    } catch (ParseException unused) {
                    }
                }
                try {
                    return p056t6.a.c(strL0, new ParsePosition(0));
                } catch (ParseException e) {
                    throw new JsonSyntaxException("Failed parsing '" + strL0 + "' as Date; at path " + aVar.Q(), e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p047q6.v
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public T b(p064v6.a aVar) throws IOException {
        if (aVar.U0() == p064v6.b.NULL) {
            aVar.F0();
            return null;
        }
        return (T) this.a.d(e(aVar));
    }

    @Override // p047q6.v
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void d(p064v6.c cVar, Date date) throws IOException {
        String str;
        if (date == null) {
            cVar.Y();
            return;
        }
        DateFormat dateFormat = this.b.get(0);
        synchronized (this.b) {
            str = dateFormat.format(date);
        }
        cVar.W0(str);
    }

    public String toString() {
        DateFormat dateFormat = this.b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }

    private a(b<T> bVar, String str) {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.a = (b) p053s6.a.b(bVar);
        Locale locale = Locale.US;
        arrayList.add(new SimpleDateFormat(str, locale));
        if (Locale.getDefault().equals(locale)) {
            return;
        }
        arrayList.add(new SimpleDateFormat(str));
    }

    private a(b<T> bVar, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.a = (b) p053s6.a.b(bVar);
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i, i2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i, i2));
        }
        if (p053s6.d.d()) {
            arrayList.add(i.c(i, i2));
        }
    }

    /* JADX INFO: compiled from: DefaultDateTypeAdapter.java */
    public static abstract class b<T extends Date> {
        public static final b<Date> b = new C0075a(Date.class);
        private final Class<T> a;

        protected b(Class<T> cls) {
            this.a = cls;
        }

        private final w c(a<T> aVar) {
            return TypeAdapters.c(this.a, aVar);
        }

        public final w a(int i, int i2) {
            return c(new a<>(this, i, i2));
        }

        public final w b(String str) {
            return c(new a<>(this, str));
        }

        protected abstract T d(Date date);

        /* JADX INFO: renamed from: com.google.gson.internal.bind.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DefaultDateTypeAdapter.java */
        class C0075a extends b<Date> {
            C0075a(Class cls) {
                super(cls);
            }

            @Override // com.google.gson.internal.bind.a.b
            protected Date d(Date date) {
                return date;
            }
        }
    }
}
