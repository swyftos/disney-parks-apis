package com.assaabloy.seos.access;

import com.assaabloy.seos.access.apdu.StatusWord;
import com.assaabloy.seos.access.internal.util.HexUtils;
import org.slf4j.Logger;
import νεββρλνλοϕγώγθθ.ψψψψϕψψ;
import νεββρλνλοϕγώγθθ.ψψϕψϕψψ;
import νεββρλνλοϕγώγθθ.ψψϕϕψψψ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
final class SecureResponseUtil {
    private SecureResponseUtil() {
    }

    static byte[] parseSecureData(ψψϕψϕψψ r0, byte[] bArr, StatusWord statusWord, Logger logger) {
        ψψϕϕψψψ r1 = ψψϕϕψψψ.о043Eо043E043Eоо(bArr);
        r0.о043E043Eооо043E(r1, statusWord);
        byte[] bArr2 = new byte[0];
        ψψψψϕψψ r2 = r1.ооо043E043Eоо(ψψϕϕψψψ.ψϕϕϕψψψ.ѸѸ0478Ѹ0478ѸѸ);
        if (r2 == null) {
            return bArr2;
        }
        byte[] bArr3 = r0.оооо043E043Eо(r2.о043E043Eоо043Eо());
        HexUtils.toHex(bArr3);
        return bArr3;
    }
}
