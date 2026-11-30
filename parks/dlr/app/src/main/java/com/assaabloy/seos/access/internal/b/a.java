package com.assaabloy.seos.access.internal.b;

import com.assaabloy.seos.access.domain.SeosInputStream;
import com.assaabloy.seos.access.domain.SeosObject;
import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.util.SeosException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class a extends i {
    public static final SeosTag d = new SeosTag(124);
    public static final SeosTag e = new SeosTag(128);
    public static final SeosTag a = new SeosTag(129);
    public static final SeosTag b = new SeosTag(130);
    public static final SeosTag c = new SeosTag(224);
    public static final SeosTag j = new SeosTag(128);
    public static final SeosTag h = new SeosTag(129);
    public static final SeosTag i = new SeosTag(130);
    public static final SeosTag f = new SeosTag(131);
    public static final SeosTag g = new SeosTag(144);

    public a(SeosTag seosTag, byte[] bArr) {
        super(seosTag, bArr);
    }

    public static a c(byte[] bArr) {
        if (bArr.length < 4) {
            throw new IllegalArgumentException("Data too short, expected at least 4 bytes");
        }
        if (bArr[0] != ((byte) d.tag())) {
            StringBuilder sb = new StringBuilder("Expected authentication template (7c...), start: ");
            sb.append((int) bArr[0]);
            throw new IllegalArgumentException(sb.toString());
        }
        try {
            SeosInputStream seosInputStream = new SeosInputStream(new SeosInputStream(bArr).readObject().seosData());
            SeosObject object = seosInputStream.readObject();
            ArrayList arrayList = new ArrayList();
            if (object.seosTag().tag() == c.tag()) {
                byte[] bArrSeosData = object.seosData();
                ArrayList arrayList2 = new ArrayList();
                SeosInputStream seosInputStream2 = new SeosInputStream(bArrSeosData);
                for (SeosObject object2 = seosInputStream2.readObject(); object2 != null; object2 = seosInputStream2.readObject()) {
                    arrayList2.add(new i.a(object2.seosTag(), object2.seosData()));
                }
                arrayList.addAll(arrayList2);
            }
            while (object != null) {
                arrayList.add(new i.a(object.seosTag(), object.seosData()));
                object = seosInputStream.readObject();
            }
            return new a(arrayList);
        } catch (IOException e2) {
            throw new SeosException("Failed to parse authentication template", e2);
        }
    }

    public final byte[] d() throws IOException {
        FluentOutputStream fluentOutputStream = new FluentOutputStream();
        for (Map.Entry<SeosTag, byte[]> entry : this.l.entrySet()) {
            fluentOutputStream.write(entry.getKey().toBytes()).writeLength(entry.getValue().length).write(entry.getValue());
        }
        byte[] byteArray = fluentOutputStream.toByteArray();
        return new FluentOutputStream().write(d.toBytes()).writeLength(byteArray.length).write(byteArray).toByteArray();
    }

    public a(SeosTag seosTag) {
        this(seosTag, new byte[0]);
    }

    private a(List<i.a> list) {
        super(list);
    }
}
