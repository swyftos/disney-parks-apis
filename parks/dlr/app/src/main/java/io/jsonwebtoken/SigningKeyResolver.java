package io.jsonwebtoken;

import java.security.Key;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface SigningKeyResolver {
    Key resolveSigningKey(JwsHeader jwsHeader, Claims claims);

    Key resolveSigningKey(JwsHeader jwsHeader, String str);
}
