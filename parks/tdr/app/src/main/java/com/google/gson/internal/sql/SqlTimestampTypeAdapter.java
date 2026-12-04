package com.google.gson.internal.sql;

import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.Date;
import p047q6.e;
import p047q6.v;
import p047q6.w;
import p064v6.c;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
class SqlTimestampTypeAdapter extends v<Timestamp> {
    static final w b = new w() { // from class: com.google.gson.internal.sql.SqlTimestampTypeAdapter.1
        @Override // p047q6.w
        public <T> v<T> b(e eVar, TypeToken<T> typeToken) {
            if (typeToken.getRawType() == Timestamp.class) {
                return new SqlTimestampTypeAdapter(eVar.l(Date.class));
            }
            return null;
        }
    };
    private final v<Date> a;

    @Override // p047q6.v
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Timestamp b(p064v6.a aVar) throws IOException {
        Date dateB = this.a.b(aVar);
        if (dateB != null) {
            return new Timestamp(dateB.getTime());
        }
        return null;
    }

    @Override // p047q6.v
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(c cVar, Timestamp timestamp) throws IOException {
        this.a.d(cVar, timestamp);
    }

    private SqlTimestampTypeAdapter(v<Date> vVar) {
        this.a = vVar;
    }
}
