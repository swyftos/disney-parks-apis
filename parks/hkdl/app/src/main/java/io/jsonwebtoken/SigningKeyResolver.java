package io.jsonwebtoken;

import java.security.Key;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public interface SigningKeyResolver {
    Key resolveSigningKey(JwsHeader jwsHeader, Claims claims);

    Key resolveSigningKey(JwsHeader jwsHeader, String str);
}
