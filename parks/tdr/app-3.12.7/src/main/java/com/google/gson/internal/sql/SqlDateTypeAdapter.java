package com.google.gson.internal.sql;

import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import p165m6.e;
import p165m6.v;
import p165m6.w;
import p229r6.b;
import p229r6.c;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class SqlDateTypeAdapter extends v<Date> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final w f32272b = new w() { // from class: com.google.gson.internal.sql.SqlDateTypeAdapter.1
        @Override // p165m6.w
        public <T> v<T> b(e eVar, TypeToken<T> typeToken) {
            Class<? super T> rawType = typeToken.getRawType();
            if (rawType == Date.class) {
                return new SqlDateTypeAdapter();
            }
            return null;
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DateFormat f32273a;

    @Override // p165m6.v
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Date b(p229r6.a aVar) throws IOException {
        java.util.Date date;
        if (aVar.N0() == b.NULL) {
            aVar.G0();
            return null;
        }
        String strL0 = aVar.L0();
        try {
            synchronized (this) {
                date = this.f32273a.parse(strL0);
            }
            return new Date(date.getTime());
        } catch (ParseException e10) {
            throw new JsonSyntaxException("Failed parsing '" + strL0 + "' as SQL Date; at path " + aVar.R(), e10);
        }
    }

    @Override // p165m6.v
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(c cVar, Date date) throws IOException {
        String str;
        if (date == null) {
            cVar.W();
            return;
        }
        synchronized (this) {
            str = this.f32273a.format((java.util.Date) date);
        }
        cVar.W0(str);
    }

    private SqlDateTypeAdapter() {
        this.f32273a = new SimpleDateFormat("MMM d, yyyy");
    }
}
