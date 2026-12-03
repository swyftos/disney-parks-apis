package com.google.gson.internal.sql;

import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import p047q6.e;
import p047q6.v;
import p047q6.w;
import p064v6.b;
import p064v6.c;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class SqlDateTypeAdapter extends v<Date> {
    static final w b = new w() { // from class: com.google.gson.internal.sql.SqlDateTypeAdapter.1
        @Override // p047q6.w
        public <T> v<T> b(e eVar, TypeToken<T> typeToken) {
            Class<? super T> rawType = typeToken.getRawType();
            if (rawType == Date.class) {
                return new SqlDateTypeAdapter();
            }
            return null;
        }
    };
    private final DateFormat a;

    @Override // p047q6.v
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Date b(p064v6.a aVar) throws IOException {
        java.util.Date date;
        if (aVar.U0() == b.NULL) {
            aVar.F0();
            return null;
        }
        String strL0 = aVar.L0();
        try {
            synchronized (this) {
                date = this.a.parse(strL0);
            }
            return new Date(date.getTime());
        } catch (ParseException e) {
            throw new JsonSyntaxException("Failed parsing '" + strL0 + "' as SQL Date; at path " + aVar.Q(), e);
        }
    }

    @Override // p047q6.v
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(c cVar, Date date) throws IOException {
        String str;
        if (date == null) {
            cVar.Y();
            return;
        }
        synchronized (this) {
            str = this.a.format((java.util.Date) date);
        }
        cVar.W0(str);
    }

    private SqlDateTypeAdapter() {
        this.a = new SimpleDateFormat("MMM d, yyyy");
    }
}
