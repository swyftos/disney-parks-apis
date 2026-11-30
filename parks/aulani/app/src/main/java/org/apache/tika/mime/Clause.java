package org.apache.tika.mime;

import java.io.Serializable;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
interface Clause extends Serializable {
    boolean eval(byte[] bArr);

    int size();
}
