package com.amplitude.android.events;

import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/amplitude/android/events/IngestionMetadata;", "Lcom/amplitude/core/events/IngestionMetadata;", "sourceName", "", "sourceVersion", "(Ljava/lang/String;Ljava/lang/String;)V", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class IngestionMetadata extends com.amplitude.core.events.IngestionMetadata {
    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public IngestionMetadata() {
        String str = null;
        this(str, str, 3, str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public IngestionMetadata(@Nullable String str) {
        String str2 = null;
        this(str, str2, 2, str2);
    }

    public /* synthetic */ IngestionMetadata(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    @JvmOverloads
    public IngestionMetadata(@Nullable String str, @Nullable String str2) {
        super(str, str2);
    }
}
