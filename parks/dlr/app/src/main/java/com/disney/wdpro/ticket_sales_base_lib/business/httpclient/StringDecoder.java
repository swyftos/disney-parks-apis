package com.disney.wdpro.ticket_sales_base_lib.business.httpclient;

import com.disney.wdpro.httpclient.h;
import com.google.common.base.f;
import ja0.d;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class StringDecoder implements h {
    public Object decode(InputStream inputStream, Type type) throws IOException {
        return d.f(new InputStreamReader(inputStream, f.c));
    }
}
