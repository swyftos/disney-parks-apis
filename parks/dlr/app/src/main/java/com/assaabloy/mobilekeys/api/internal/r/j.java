package com.assaabloy.mobilekeys.api.internal.r;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class j implements com.assaabloy.mobilekeys.api.internal.f.j {

    @NotNull
    private final byte[] data;

    @NotNull
    private final com.assaabloy.mobilekeys.api.internal.f.j.a protection;

    public j(@NotNull byte[] bArr, @NotNull com.assaabloy.mobilekeys.api.internal.f.j.a aVar) {
        Intrinsics.checkNotNullParameter(bArr, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        this.data = bArr;
        this.protection = aVar;
    }

    @NotNull
    public byte[] data() {
        return this.data;
    }

    @NotNull
    public com.assaabloy.mobilekeys.api.internal.f.j.a protectionType() {
        return this.protection;
    }
}
