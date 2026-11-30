package org.bouncycastle.math.field;

import java.math.BigInteger;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public interface FiniteField {
    BigInteger getCharacteristic();

    int getDimension();
}
