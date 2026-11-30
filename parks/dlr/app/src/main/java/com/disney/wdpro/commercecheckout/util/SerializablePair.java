package com.disney.wdpro.commercecheckout.util;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SerializablePair<F, S> implements Serializable {
    public final F first;
    public final S second;

    public SerializablePair(F f, S s) {
        this.first = f;
        this.second = s;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SerializablePair)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        SerializablePair serializablePair = (SerializablePair) obj;
        return Objects.equals(serializablePair.first, this.first) && Objects.equals(serializablePair.second, this.second);
    }

    public int hashCode() {
        return Objects.hash(this.first, this.second);
    }
}
