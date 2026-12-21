package com.google.gson.internal.sql;

import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import p165m6.e;
import p165m6.v;
import p165m6.w;
import p229r6.b;
import p229r6.c;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class SqlTimeTypeAdapter extends v<Time> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final w f32274b = new w() { // from class: com.google.gson.internal.sql.SqlTimeTypeAdapter.1
        @Override // p165m6.w
        public <T> v<T> b(e eVar, TypeToken<T> typeToken) {
            Class<? super T> rawType = typeToken.getRawType();
            if (rawType == Time.class) {
                return new SqlTimeTypeAdapter();
            }
            return null;
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DateFormat f32275a;

    @Override // p165m6.v
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Time b(p229r6.a aVar) throws IOException {
        Time time;
        if (aVar.N0() == b.NULL) {
            aVar.G0();
            return null;
        }
        String strL0 = aVar.L0();
        try {
            synchronized (this) {
                time = new Time(this.f32275a.parse(strL0).getTime());
            }
            return time;
        } catch (ParseException e10) {
            throw new JsonSyntaxException("Failed parsing '" + strL0 + "' as SQL Time; at path " + aVar.R(), e10);
        }
    }

    @Override // p165m6.v
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(c cVar, Time time) throws IOException {
        String str;
        if (time == null) {
            cVar.W();
            return;
        }
        synchronized (this) {
            str = this.f32275a.format((Date) time);
        }
        cVar.W0(str);
    }

    private SqlTimeTypeAdapter() {
        this.f32275a = new SimpleDateFormat("hh:mm:ss a");
    }
}
