package io.jsonwebtoken;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public interface Jws<B> extends Jwt<JwsHeader, B> {
    String getSignature();
}
