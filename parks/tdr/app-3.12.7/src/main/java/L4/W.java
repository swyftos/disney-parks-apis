package L4;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class W extends X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object[] f6150a = new Object[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f6151b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f6152c;

    W(int i10) {
    }

    private final void d(int i10) {
        Object[] objArr = this.f6150a;
        int length = objArr.length;
        if (length >= i10) {
            if (this.f6152c) {
                this.f6150a = (Object[]) objArr.clone();
                this.f6152c = false;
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
        this.f6150a = Arrays.copyOf(objArr, i11);
        this.f6152c = false;
    }

    public final W b(Object obj) {
        obj.getClass();
        d(this.f6151b + 1);
        Object[] objArr = this.f6150a;
        int i10 = this.f6151b;
        this.f6151b = i10 + 1;
        objArr[i10] = obj;
        return this;
    }

    public final X c(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            d(this.f6151b + collection.size());
            if (collection instanceof Y) {
                this.f6151b = ((Y) collection).a(this.f6150a, this.f6151b);
                return this;
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
        return this;
    }
}
