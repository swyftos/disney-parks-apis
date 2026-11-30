package io.jsonwebtoken;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface Jws<B> extends Jwt<JwsHeader, B> {
    String getSignature();
}
