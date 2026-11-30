package org.bouncycastle.math.ec;

import java.math.BigInteger;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public interface ECMultiplier {
    ECPoint multiply(ECPoint eCPoint, BigInteger bigInteger);
}
