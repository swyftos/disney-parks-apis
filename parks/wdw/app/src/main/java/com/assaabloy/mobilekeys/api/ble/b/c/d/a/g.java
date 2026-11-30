package com.assaabloy.mobilekeys.api.ble.b.c.d.a;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class g {

    @NotNull
    private final byte[] a;
    private int c;
    private int e;

    @JvmOverloads
    public g(@NotNull byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(bArr, ResidentOffersDataFactory.EMPTY_STRING);
        this.a = bArr;
        this.e = i;
        this.c = i2;
    }

    @Nullable
    public final b b() throws Throwable {
        int i;
        b bVarD = h.d(this.a, this.e, this.c);
        if (bVarD == null || (i = bVarD.c) > bVarD.d) {
            return null;
        }
        int i2 = bVarD.b + i;
        int i3 = i2 - this.e;
        this.e = i2;
        this.c -= i3;
        return bVarD;
    }
}
