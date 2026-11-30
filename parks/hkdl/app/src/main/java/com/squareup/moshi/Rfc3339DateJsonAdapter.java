package com.squareup.moshi;

import java.io.IOException;
import java.util.Date;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public final class Rfc3339DateJsonAdapter extends JsonAdapter<Date> {
    private final com.squareup.moshi.adapters.Rfc3339DateJsonAdapter delegate = new com.squareup.moshi.adapters.Rfc3339DateJsonAdapter();

    @Override // com.squareup.moshi.JsonAdapter
    public Date fromJson(i iVar) throws IOException {
        return this.delegate.fromJson(iVar);
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(o oVar, Date date) throws IOException {
        this.delegate.toJson(oVar, date);
    }
}
