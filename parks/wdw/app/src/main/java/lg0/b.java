package lg0;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.l0;

/* JADX INFO: loaded from: classes3.dex */
public class b extends l0 {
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

    public int getCount() {
        return this.g;
    }

    public Fragment getItem(int i) {
        int[] iArr = new int[1];
        int[][] iArr2 = this.c;
        if (i < iArr2.length) {
            iArr = iArr2[i];
        }
        int[] iArr3 = iArr;
        String[] strArr = this.a;
        String str = i < strArr.length ? strArr[i] : "";
        String[] strArr2 = this.b;
        return a.h0(iArr3, str, this.d, i < strArr2.length ? strArr2[i] : "", this.e, this.f);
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
