package com.segment.analytics.kotlin.core;

import com.urbanairship.AirshipConfigOptions;
import kotlin.Metadata;
import kotlinx.coroutines.CoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import sovran.kotlin.Store;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0001H&¨\u0006\r"}, d2 = {"Lcom/segment/analytics/kotlin/core/StorageProvider;", "", "getStorage", "Lcom/segment/analytics/kotlin/core/Storage;", AirshipConfigOptions.FEATURE_ANALYTICS, "Lcom/segment/analytics/kotlin/core/Analytics;", "store", "Lsovran/kotlin/Store;", "writeKey", "", "ioDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "application", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface StorageProvider {
    @NotNull
    Storage getStorage(@NotNull Analytics analytics, @NotNull Store store, @NotNull String writeKey, @NotNull CoroutineDispatcher ioDispatcher, @NotNull Object application);
}
