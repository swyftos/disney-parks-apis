package com.google.gson.internal.sql;

import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import p047q6.e;
import p047q6.v;
import p047q6.w;
import p064v6.b;
import p064v6.c;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class SqlTimeTypeAdapter extends v<Time> {
    static final w b = new w() { // from class: com.google.gson.internal.sql.SqlTimeTypeAdapter.1
        @Override // p047q6.w
        public <T> v<T> b(e eVar, TypeToken<T> typeToken) {
            Class<? super T> rawType = typeToken.getRawType();
            if (rawType == Time.class) {
                return new SqlTimeTypeAdapter();
            }
            return null;
        }
    };
    private final DateFormat a;

    @Override // p047q6.v
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Time b(p064v6.a aVar) throws IOException {
        Time time;
        if (aVar.U0() == b.NULL) {
            aVar.F0();
            return null;
        }
        String strL0 = aVar.L0();
        try {
            synchronized (this) {
                time = new Time(this.a.parse(strL0).getTime());
            }
            return time;
        } catch (ParseException e) {
            throw new JsonSyntaxException("Failed parsing '" + strL0 + "' as SQL Time; at path " + aVar.Q(), e);
        }
    }

    @Override // p047q6.v
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(c cVar, Time time) throws IOException {
        String str;
        if (time == null) {
            cVar.Y();
            return;
        }
        synchronized (this) {
            str = this.a.format((Date) time);
        }
        cVar.W0(str);
    }

    private SqlTimeTypeAdapter() {
        this.a = new SimpleDateFormat("hh:mm:ss a");
    }
}
