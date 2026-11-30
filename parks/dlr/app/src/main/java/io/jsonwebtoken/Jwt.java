package io.jsonwebtoken;

import io.jsonwebtoken.Header;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface Jwt<H extends Header, B> {
    B getBody();

    H getHeader();
}
