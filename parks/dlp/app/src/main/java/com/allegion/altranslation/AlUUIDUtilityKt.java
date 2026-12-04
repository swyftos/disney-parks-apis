package com.allegion.altranslation;

import java.nio.ByteBuffer;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0002*\u00020\u0001¨\u0006\u0004"}, d2 = {"toByteArray", "", "Ljava/util/UUID;", "toUUID", "AlTranslation_release"}, k = 2, mv = {1, 1, 15})
public final class AlUUIDUtilityKt {
    @NotNull
    public static final UUID toUUID(@NotNull byte[] bArr) {
        Intrinsics.checkParameterIsNotNull(bArr, "$this$toUUID");
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        Intrinsics.checkExpressionValueIsNotNull(byteBufferWrap, "ByteBuffer.wrap(this)");
        return new UUID(byteBufferWrap.getLong(), byteBufferWrap.getLong());
    }

    @NotNull
    public static final byte[] toByteArray(@NotNull UUID uuid) {
        Intrinsics.checkParameterIsNotNull(uuid, "$this$toByteArray");
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[16]);
        Intrinsics.checkExpressionValueIsNotNull(byteBufferWrap, "ByteBuffer.wrap(ByteArray(16))");
        byteBufferWrap.putLong(uuid.getMostSignificantBits());
        byteBufferWrap.putLong(uuid.getLeastSignificantBits());
        byte[] bArrArray = byteBufferWrap.array();
        Intrinsics.checkExpressionValueIsNotNull(bArrArray, "bb.array()");
        return bArrArray;
    }
}
