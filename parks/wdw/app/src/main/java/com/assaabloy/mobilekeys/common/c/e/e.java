package com.assaabloy.mobilekeys.common.c.e;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class e {
    @NotNull
    public static final d a(@NotNull ByteBuffer byteBuffer, int i) {
        Intrinsics.checkNotNullParameter(byteBuffer, ResidentOffersDataFactory.EMPTY_STRING);
        int iArrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
        byte[] bArrArray = byteBuffer.array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, ResidentOffersDataFactory.EMPTY_STRING);
        return new d(bArrArray, iArrayOffset, i + iArrayOffset);
    }
}
