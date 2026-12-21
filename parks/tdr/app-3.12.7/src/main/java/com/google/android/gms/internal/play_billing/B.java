package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object[] f28764a = new Object[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f28765b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    A f28766c;

    public final B a(Object obj, Object obj2) {
        int i10 = this.f28765b + 1;
        Object[] objArr = this.f28764a;
        int length = objArr.length;
        int i11 = i10 + i10;
        if (i11 > length) {
            if (i11 > length) {
                length = length + (length >> 1) + 1;
                if (length < i11) {
                    int iHighestOneBit = Integer.highestOneBit(i11 - 1);
                    length = iHighestOneBit + iHighestOneBit;
                }
                if (length < 0) {
                    length = Integer.MAX_VALUE;
                }
            }
            this.f28764a = Arrays.copyOf(objArr, length);
        }
        C3066u.a(obj, obj2);
        Object[] objArr2 = this.f28764a;
        int i12 = this.f28765b;
        int i13 = i12 + i12;
        objArr2[i13] = obj;
        objArr2[i13 + 1] = obj2;
        this.f28765b = i12 + 1;
        return this;
    }

    public final C b() {
        A a10 = this.f28766c;
        if (a10 != null) {
            throw a10.a();
        }
        M mG = M.g(this.f28765b, this.f28764a, this);
        A a11 = this.f28766c;
        if (a11 == null) {
            return mG;
        }
        throw a11.a();
    }
}
