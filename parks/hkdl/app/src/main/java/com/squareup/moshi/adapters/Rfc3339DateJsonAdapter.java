package com.squareup.moshi.adapters;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.i;
import com.squareup.moshi.o;
import java.io.IOException;
import java.util.Date;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public final class Rfc3339DateJsonAdapter extends JsonAdapter<Date> {
    @Override // com.squareup.moshi.JsonAdapter
    public synchronized Date fromJson(i iVar) throws IOException {
        if (iVar.S() == i.b.NULL) {
            return (Date) iVar.F();
        }
        return a.e(iVar.M());
    }

    @Override // com.squareup.moshi.JsonAdapter
    public synchronized void toJson(o oVar, Date date) throws IOException {
        try {
            if (date == null) {
                oVar.F();
            } else {
                oVar.j0(a.b(date));
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
