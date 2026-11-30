package jj0;

import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0005\u001a,\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0000H\u0081\u0010¢\u0006\u0004\b\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"", "n", "a", "b", "(III)I", "remote_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class a {
    @JvmOverloads
    public static final int a(int i, int i2, int i3) {
        while (i != 0) {
            if (i == 1) {
                return i3;
            }
            i--;
            int i4 = i3;
            i3 = i2 + i3;
            i2 = i4;
        }
        return i2;
    }

    public static /* synthetic */ int b(int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = 1;
        }
        return a(i, i2, i3);
    }
}
