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
import p047q6.e;
import p047q6.v;
import p047q6.w;
import p053s6.i;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class DateTypeAdapter extends v<Date> {
    public static final w b = new w() { // from class: com.google.gson.internal.bind.DateTypeAdapter.1
        @Override // p047q6.w
        public <T> v<T> b(e eVar, TypeToken<T> typeToken) {
            if (typeToken.getRawType() == Date.class) {
                return new DateTypeAdapter();
            }
            return null;
        }
    };
    private final List<DateFormat> a;

    public DateTypeAdapter() {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (p053s6.d.d()) {
            arrayList.add(i.c(2, 2));
        }
    }

    private Date e(p064v6.a aVar) throws IOException {
        String strL0 = aVar.L0();
        synchronized (this.a) {
            try {
                Iterator<DateFormat> it = this.a.iterator();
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
    public Date b(p064v6.a aVar) throws IOException {
        if (aVar.U0() != p064v6.b.NULL) {
            return e(aVar);
        }
        aVar.F0();
        return null;
    }

    @Override // p047q6.v
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void d(p064v6.c cVar, Date date) throws IOException {
        String str;
        if (date == null) {
            cVar.Y();
            return;
        }
        DateFormat dateFormat = this.a.get(0);
        synchronized (this.a) {
            str = dateFormat.format(date);
        }
        cVar.W0(str);
    }
}
