package com.urbanairship;

import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface AirshipComponentGroups {
    public static final int ACTION_AUTOMATION = 4;
    public static final int ANALYTICS = 1;
    public static final int CHANNEL = 7;
    public static final int CHAT = 8;
    public static final int CONTACT = 9;
    public static final int EXPERIMENT = 12;
    public static final int FEATURE_FLAGS = 13;
    public static final int IN_APP = 3;
    public static final int LIVE_UPDATE = 11;
    public static final int LOCATION = 6;
    public static final int MESSAGE_CENTER = 2;
    public static final int NAMED_USER = 5;
    public static final int NONE = -1;
    public static final int PREFERENCE_CENTER = 10;
    public static final int PUSH = 0;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Group {
    }
}
