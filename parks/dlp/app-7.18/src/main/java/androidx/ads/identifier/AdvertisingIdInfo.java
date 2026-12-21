package androidx.ads.identifier;

import androidx.annotation.NonNull;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes.dex */
@AutoValue
public abstract class AdvertisingIdInfo {
    @NonNull
    public abstract String getId();

    @NonNull
    public abstract String getProviderPackageName();

    public abstract boolean isLimitAdTrackingEnabled();

    AdvertisingIdInfo() {
    }

    static Builder builder() {
        return new AutoValue_AdvertisingIdInfo.Builder();
    }

    static abstract class Builder {
        abstract AdvertisingIdInfo build();

        abstract Builder setId(String str);

        abstract Builder setLimitAdTrackingEnabled(boolean z);

        abstract Builder setProviderPackageName(String str);

        Builder() {
        }
    }
}
