package M4;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class K3 extends C1556l4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object[] f7982a = new Object[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f7983b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f7984c;

    K3(int i10) {
    }

    private final void b(int i10) {
        Object[] objArr = this.f7982a;
        int length = objArr.length;
        if (length >= i10) {
            if (this.f7984c) {
                this.f7982a = (Object[]) objArr.clone();
                this.f7984c = false;
                return;
            }
            return;
        }
        int i11 = length + (length >> 1) + 1;
        if (i11 < i10) {
            int iHighestOneBit = Integer.highestOneBit(i10 - 1);
            i11 = iHighestOneBit + iHighestOneBit;
        }
        if (i11 < 0) {
            i11 = Integer.MAX_VALUE;
        }
        this.f7982a = Arrays.copyOf(objArr, i11);
        this.f7984c = false;
    }

    public final K3 a(Object obj) {
        obj.getClass();
        b(this.f7983b + 1);
        Object[] objArr = this.f7982a;
        int i10 = this.f7983b;
        this.f7983b = i10 + 1;
        objArr[i10] = obj;
        return this;
    }
}
