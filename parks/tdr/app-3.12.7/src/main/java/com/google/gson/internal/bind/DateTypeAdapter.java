package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p165m6.e;
import p165m6.v;
import p165m6.w;
import p190o6.i;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class DateTypeAdapter extends v<Date> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w f32135b = new w() { // from class: com.google.gson.internal.bind.DateTypeAdapter.1
        @Override // p165m6.w
        public <T> v<T> b(e eVar, TypeToken<T> typeToken) {
            if (typeToken.getRawType() == Date.class) {
                return new DateTypeAdapter();
            }
            return null;
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<DateFormat> f32136a;

    public DateTypeAdapter() {
        ArrayList arrayList = new ArrayList();
        this.f32136a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (p190o6.d.d()) {
            arrayList.add(i.c(2, 2));
        }
    }

    private Date e(p229r6.a aVar) throws IOException {
        String strL0 = aVar.L0();
        synchronized (this.f32136a) {
            try {
                Iterator<DateFormat> it = this.f32136a.iterator();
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
    public Date b(p229r6.a aVar) throws IOException {
        if (aVar.N0() != p229r6.b.NULL) {
            return e(aVar);
        }
        aVar.G0();
        return null;
    }

    @Override // p165m6.v
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void d(p229r6.c cVar, Date date) throws IOException {
        String str;
        if (date == null) {
            cVar.W();
            return;
        }
        DateFormat dateFormat = this.f32136a.get(0);
        synchronized (this.f32136a) {
            str = dateFormat.format(date);
        }
        cVar.W0(str);
    }
}
