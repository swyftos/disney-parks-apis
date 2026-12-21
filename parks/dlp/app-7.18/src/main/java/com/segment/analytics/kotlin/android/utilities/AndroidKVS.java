package com.segment.analytics.kotlin.android.utilities;

import android.content.SharedPreferences;
import com.segment.analytics.kotlin.core.utilities.KVS;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/segment/analytics/kotlin/android/utilities/AndroidKVS;", "Lcom/segment/analytics/kotlin/core/utilities/KVS;", "sharedPreferences", "Landroid/content/SharedPreferences;", "(Landroid/content/SharedPreferences;)V", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "getInt", "", "key", "", "defaultVal", "putInt", "", "value", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidKVS implements KVS {
    private final SharedPreferences sharedPreferences;

    public AndroidKVS(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.sharedPreferences = sharedPreferences;
    }

    @NotNull
    public final SharedPreferences getSharedPreferences() {
        return this.sharedPreferences;
    }

    @Override // com.segment.analytics.kotlin.core.utilities.KVS
    public int getInt(@NotNull String key, int defaultVal) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.sharedPreferences.getInt(key, defaultVal);
    }

    @Override // com.segment.analytics.kotlin.core.utilities.KVS
    public boolean putInt(@NotNull String key, int value) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.sharedPreferences.edit().putInt(key, value).commit();
    }
}
