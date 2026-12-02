package com.disney.wdpro.httpclient;

import com.google.gson.JsonParseException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public interface ModelValidator<T> {
    void validate(T t) throws JsonParseException;
}
