package com.microsoft.appcenter.distribute;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class ReleaseDetails {
    @NonNull
    public Uri getDownloadUrl() {
        return null;
    }

    public int getId() {
        return 1;
    }

    @Nullable
    public Uri getReleaseNotesUrl() {
        return null;
    }

    public long getSize() {
        return 0L;
    }

    public int getVersion() {
        return 1;
    }

    public boolean isMandatoryUpdate() {
        return false;
    }

    @NonNull
    public String getShortVersion() {
        return "shortVersion";
    }

    @Nullable
    public String getReleaseNotes() {
        return "releaseNotes";
    }

    @NonNull
    public String getReleaseHash() {
        return "releaseHash";
    }

    public String getDistributionGroupId() {
        return "distributionGroupId";
    }
}
