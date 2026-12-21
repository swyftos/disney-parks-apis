package com.google.gson.internal.sql;

import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.Date;
import p165m6.e;
import p165m6.v;
import p165m6.w;
import p229r6.c;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class SqlTimestampTypeAdapter extends v<Timestamp> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final w f32276b = new w() { // from class: com.google.gson.internal.sql.SqlTimestampTypeAdapter.1
        @Override // p165m6.w
        public <T> v<T> b(e eVar, TypeToken<T> typeToken) {
            if (typeToken.getRawType() == Timestamp.class) {
                return new SqlTimestampTypeAdapter(eVar.m(Date.class));
            }
            return null;
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v<Date> f32277a;

    @Override // p165m6.v
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Timestamp b(p229r6.a aVar) throws IOException {
        Date dateB = this.f32277a.b(aVar);
        if (dateB != null) {
            return new Timestamp(dateB.getTime());
        }
        return null;
    }

    @Override // p165m6.v
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(c cVar, Timestamp timestamp) throws IOException {
        this.f32277a.d(cVar, timestamp);
    }

    private SqlTimestampTypeAdapter(v<Date> vVar) {
        this.f32277a = vVar;
    }
}
