package yj;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class ei {
    public final int a;
    public final String b;
    public final int c;
    public final ArrayList d;
    public byte[] e;

    public ei(int i, int i2, String str) {
        Intrinsics.checkNotNullParameter(str, "appVersion");
        this.a = i;
        this.b = str;
        this.c = i2;
        this.d = new ArrayList();
        this.e = new byte[0];
    }
}
