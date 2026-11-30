package com.assaabloy.seos.access.internal.b;

import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.internal.util.HexUtils;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class j {
    public final f.b a;
    public final byte[] b;

    j(f.b bVar, byte[] bArr) {
        this.a = bVar;
        this.b = ArrayUtils.copy(bArr);
    }

    public static j b(f.b bVar) {
        return new j(bVar, new byte[0]);
    }

    public static j e(f.b bVar, byte[] bArr) {
        return new j(bVar, bArr);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a.name());
        sb.append(' ');
        sb.append(HexUtils.toHex(this.b));
        return sb.toString();
    }

    public final byte[] e() {
        return new FluentOutputStream().write(this.a.f).writeLength(this.b.length).write(this.b).toByteArray();
    }
}
