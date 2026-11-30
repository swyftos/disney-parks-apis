package com.salesforce.android.smi.remote.internal.adapters;

import com.squareup.moshi.FromJson;
import com.squareup.moshi.ToJson;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¨\u0006\t"}, d2 = {"Lcom/salesforce/android/smi/remote/internal/adapters/UUIDAdapter;", "", "<init>", "()V", "toJson", "", "uuid", "Ljava/util/UUID;", "fromJson", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UUIDAdapter {
    @FromJson
    @NotNull
    public final UUID fromJson(@NotNull String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        UUID uuidFromString = UUID.fromString(uuid);
        Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(...)");
        return uuidFromString;
    }

    @ToJson
    @NotNull
    public final String toJson(@NotNull UUID uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        String string = uuid.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
