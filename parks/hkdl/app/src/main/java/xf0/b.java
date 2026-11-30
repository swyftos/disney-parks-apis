package xf0;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.k0;
import com.coroutines.MMEConstants;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class b extends k0 {
    private final String[] a;
    private final String[] b;
    private final int[][] c;
    private final int d;
    private final int e;
    private final int f;
    private final int g;

    public b(FragmentManager fragmentManager, String[] strArr, String[] strArr2, int[][] iArr, int i, int i2, int i3) {
        this(fragmentManager, 1, strArr, strArr2, iArr, i, i2, i3);
    }

    public int c() {
        return this.g;
    }

    public Fragment p(int i) {
        int[] iArr = new int[1];
        int[][] iArr2 = this.c;
        if (i < iArr2.length) {
            iArr = iArr2[i];
        }
        int[] iArr3 = iArr;
        String[] strArr = this.a;
        int length = strArr.length;
        String str = MMEConstants.EMPTY;
        String str2 = i < length ? strArr[i] : MMEConstants.EMPTY;
        String[] strArr2 = this.b;
        if (i < strArr2.length) {
            str = strArr2[i];
        }
        return a.p2(iArr3, str2, this.d, str, this.e, this.f);
    }

    public b(FragmentManager fragmentManager, int i, String[] strArr, String[] strArr2, int[][] iArr, int i2, int i3, int i4) {
        super(fragmentManager, i);
        this.a = strArr;
        this.b = strArr2;
        this.c = iArr;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        int length = strArr.length;
        length = strArr2.length > length ? strArr2.length : length;
        this.g = iArr.length > length ? iArr.length : length;
    }
}
