package io.jsonwebtoken;

/* JADX INFO: loaded from: classes31.dex */
public interface Jws<B> extends Jwt<JwsHeader, B> {
    String getSignature();
}
