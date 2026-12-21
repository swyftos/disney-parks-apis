package org.bouncycastle.crypto.signers;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.util.Integers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
public class ISOTrailers {
    public static final int TRAILER_IMPLICIT = 188;
    public static final int TRAILER_RIPEMD128 = 13004;
    public static final int TRAILER_RIPEMD160 = 12748;
    public static final int TRAILER_SHA1 = 13260;
    public static final int TRAILER_SHA224 = 14540;
    public static final int TRAILER_SHA256 = 13516;
    public static final int TRAILER_SHA384 = 14028;
    public static final int TRAILER_SHA512 = 13772;
    public static final int TRAILER_SHA512_224 = 14796;
    public static final int TRAILER_SHA512_256 = 15052;
    public static final int TRAILER_WHIRLPOOL = 14284;
    private static final Map trailerMap;

    static {
        HashMap map = new HashMap();
        map.put("RIPEMD128", Integers.valueOf(13004));
        map.put("RIPEMD160", Integers.valueOf(12748));
        map.put("SHA-1", Integers.valueOf(13260));
        map.put("SHA-224", Integers.valueOf(14540));
        map.put("SHA-256", Integers.valueOf(13516));
        map.put("SHA-384", Integers.valueOf(14028));
        map.put("SHA-512", Integers.valueOf(13772));
        map.put(MessageDigestAlgorithms.SHA_512_224, Integers.valueOf(TRAILER_SHA512_224));
        map.put("SHA-512/256", Integers.valueOf(TRAILER_SHA512_256));
        map.put("Whirlpool", Integers.valueOf(14284));
        trailerMap = Collections.unmodifiableMap(map);
    }

    public static Integer getTrailer(Digest digest) {
        return (Integer) trailerMap.get(digest.getAlgorithmName());
    }

    public static boolean noTrailerAvailable(Digest digest) {
        return !trailerMap.containsKey(digest.getAlgorithmName());
    }
}
