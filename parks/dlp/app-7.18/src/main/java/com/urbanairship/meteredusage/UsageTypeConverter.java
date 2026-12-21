package com.urbanairship.meteredusage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
final class UsageTypeConverter {
    public final MeteredUsageType toUsageType(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return MeteredUsageType.INSTANCE.fromString(value);
    }

    public final String fromUsageType(MeteredUsageType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return type.getValue();
    }
}
