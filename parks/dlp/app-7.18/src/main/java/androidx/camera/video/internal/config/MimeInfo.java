package androidx.camera.video.internal.config;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes.dex */
public abstract class MimeInfo {

    public static abstract class Builder<B> {
        @NonNull
        public abstract MimeInfo build();

        @NonNull
        protected abstract B setMimeType(@NonNull String str);

        @NonNull
        public abstract B setProfile(int i);
    }

    @NonNull
    public abstract String getMimeType();

    public abstract int getProfile();
}
