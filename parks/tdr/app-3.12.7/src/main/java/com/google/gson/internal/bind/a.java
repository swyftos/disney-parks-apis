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
import p165m6.v;
import p165m6.w;
import p190o6.i;

/* JADX INFO: compiled from: DefaultDateTypeAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class a<T extends Date> extends v<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<T> f32254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<DateFormat> f32255b;

    private Date e(p229r6.a aVar) throws IOException {
        String strL0 = aVar.L0();
        synchronized (this.f32255b) {
            try {
                Iterator<DateFormat> it = this.f32255b.iterator();
                while (it.hasNext()) {
                    try {
                        return it.next().parse(strL0);
                    } catch (ParseException unused) {
                    }
                }
                try {
                    return p203p6.a.c(strL0, new ParsePosition(0));
                } catch (ParseException e10) {
                    throw new JsonSyntaxException("Failed parsing '" + strL0 + "' as Date; at path " + aVar.R(), e10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p165m6.v
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public T b(p229r6.a aVar) throws IOException {
        if (aVar.N0() == p229r6.b.NULL) {
            aVar.G0();
            return null;
        }
        return (T) this.f32254a.d(e(aVar));
    }

    @Override // p165m6.v
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void d(p229r6.c cVar, Date date) throws IOException {
        String str;
        if (date == null) {
            cVar.W();
            return;
        }
        DateFormat dateFormat = this.f32255b.get(0);
        synchronized (this.f32255b) {
            str = dateFormat.format(date);
        }
        cVar.W0(str);
    }

    public String toString() {
        DateFormat dateFormat = this.f32255b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }

    private a(b<T> bVar, String str) {
        ArrayList arrayList = new ArrayList();
        this.f32255b = arrayList;
        this.f32254a = (b) p190o6.a.b(bVar);
        Locale locale = Locale.US;
        arrayList.add(new SimpleDateFormat(str, locale));
        if (Locale.getDefault().equals(locale)) {
            return;
        }
        arrayList.add(new SimpleDateFormat(str));
    }

    private a(b<T> bVar, int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        this.f32255b = arrayList;
        this.f32254a = (b) p190o6.a.b(bVar);
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i10, i11, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i10, i11));
        }
        if (p190o6.d.d()) {
            arrayList.add(i.c(i10, i11));
        }
    }

    /* JADX INFO: compiled from: DefaultDateTypeAdapter.java */
    public static abstract class b<T extends Date> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b<Date> f32256b = new C0309a(Date.class);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f32257a;

        protected b(Class<T> cls) {
            this.f32257a = cls;
        }

        private final w c(a<T> aVar) {
            return TypeAdapters.c(this.f32257a, aVar);
        }

        public final w a(int i10, int i11) {
            return c(new a<>(this, i10, i11));
        }

        public final w b(String str) {
            return c(new a<>(this, str));
        }

        protected abstract T d(Date date);

        /* JADX INFO: renamed from: com.google.gson.internal.bind.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DefaultDateTypeAdapter.java */
        class C0309a extends b<Date> {
            C0309a(Class cls) {
                super(cls);
            }

            @Override // com.google.gson.internal.bind.a.b
            protected Date d(Date date) {
                return date;
            }
        }
    }
}
