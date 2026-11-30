package com.assaabloy.seos.access.internal.b;

import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class i {
    protected final Map<SeosTag, byte[]> l;

    static class a {
        final byte[] d;
        final SeosTag e;

        a(SeosTag seosTag, byte[] bArr) {
            this.e = seosTag;
            this.d = ArrayUtils.copy(bArr);
        }
    }

    i(SeosTag seosTag, byte[] bArr) {
        HashMap map = new HashMap();
        this.l = map;
        map.put(seosTag, ArrayUtils.copy(bArr));
    }

    public final boolean c(SeosTag seosTag) {
        return this.l.containsKey(seosTag);
    }

    public final byte[] d(SeosTag seosTag) {
        return ArrayUtils.copy(this.l.get(seosTag));
    }

    i(List<a> list) {
        this.l = new HashMap();
        for (a aVar : list) {
            this.l.put(aVar.e, aVar.d);
        }
    }
}
