package com.assaabloy.mobilekeys.common.c.e;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class d {

    @NotNull
    public final byte[] a;
    public final int b;
    public final int e;

    @NotNull
    public static final b d = new b(0);

    @NotNull
    private static final d c = new d(new byte[0], 0, 0);

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(byte b) {
            this();
        }
    }

    public d(@NotNull byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        this.a = bArr;
        this.e = i;
        this.b = i2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(d.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, ResidentOffersDataFactory.EMPTY_STRING);
        d dVar = (d) obj;
        int i = this.b;
        int i2 = this.e;
        int i3 = i - i2;
        int i4 = dVar.b;
        int i5 = dVar.e;
        if (i3 != i4 - i5) {
            return false;
        }
        int i10 = 0;
        while (i2 < i) {
            int i11 = i10 + 1;
            if (this.a[i2] != dVar.a[i10 + i5]) {
                return false;
            }
            i2++;
            i10 = i11;
        }
        return true;
    }

    public final int hashCode() {
        int i = this.b;
        int i2 = 1;
        for (int i3 = this.e; i3 < i; i3++) {
            i2 = (i2 * 31) + this.a[i3];
        }
        return i2;
    }

    @NotNull
    public final String toString() {
        byte[] bArr = this.a;
        int i = this.e;
        return new String(bArr, i, this.b - i, Charsets.UTF_8);
    }
}
