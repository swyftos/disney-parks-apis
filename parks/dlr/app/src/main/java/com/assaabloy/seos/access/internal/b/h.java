package com.assaabloy.seos.access.internal.b;

import com.assaabloy.seos.access.domain.SeosInputStream;
import com.assaabloy.seos.access.domain.SeosObject;
import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.util.SeosException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class h extends i {
    private static SeosTag a = new SeosTag(32585);
    public static final SeosTag b;

    static {
        new SeosTag(6);
        b = new SeosTag(134);
    }

    private h(List<i.a> list) {
        super(list);
    }

    public static h b(byte[] bArr) {
        byte[] bytes = a.toBytes();
        if (bArr.length < 2 || bArr[0] != bytes[0] || bArr[1] != bytes[1]) {
            throw new IllegalArgumentException("Expected response template (7F49...)");
        }
        try {
            SeosInputStream seosInputStream = new SeosInputStream(new SeosInputStream(bArr).readObject().seosData());
            ArrayList arrayList = new ArrayList();
            for (SeosObject object = seosInputStream.readObject(); object != null; object = seosInputStream.readObject()) {
                arrayList.add(new i.a(object.seosTag(), object.seosData()));
            }
            return new h(arrayList);
        } catch (IOException e) {
            throw new SeosException("Failed to parse response template", e);
        }
    }
}
