package com.amplitude.android.migration;

import com.amplitude.core.Amplitude;
import com.amplitude.core.Configuration;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0002J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bR\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amplitude/android/migration/DatabaseStorageProvider;", "", "()V", "instances", "", "", "Lcom/amplitude/android/migration/DatabaseStorage;", "getDatabaseName", "instanceName", "getStorage", "amplitude", "Lcom/amplitude/core/Amplitude;", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DatabaseStorageProvider {

    @NotNull
    public static final DatabaseStorageProvider INSTANCE = new DatabaseStorageProvider();
    private static final Map instances = new LinkedHashMap();

    private DatabaseStorageProvider() {
    }

    @NotNull
    public final DatabaseStorage getStorage(@NotNull Amplitude amplitude) {
        Intrinsics.checkNotNullParameter(amplitude, "amplitude");
        Configuration configuration = amplitude.getConfiguration();
        Intrinsics.checkNotNull(configuration, "null cannot be cast to non-null type com.amplitude.android.Configuration");
        com.amplitude.android.Configuration configuration2 = (com.amplitude.android.Configuration) configuration;
        String databaseName = getDatabaseName(configuration2.getInstanceName());
        Map map = instances;
        DatabaseStorage databaseStorage = (DatabaseStorage) map.get(databaseName);
        if (databaseStorage != null) {
            return databaseStorage;
        }
        DatabaseStorage databaseStorage2 = new DatabaseStorage(configuration2.getContext(), databaseName, configuration2.getLoggerProvider().getLogger(amplitude));
        map.put(databaseName, databaseStorage2);
        return databaseStorage2;
    }

    private final String getDatabaseName(String instanceName) {
        String lowerCase;
        if (instanceName != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
            lowerCase = instanceName.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        } else {
            lowerCase = null;
        }
        if (lowerCase == null || lowerCase.length() == 0 || Intrinsics.areEqual(lowerCase, Configuration.DEFAULT_INSTANCE)) {
            return DatabaseConstants.DATABASE_NAME;
        }
        return "com.amplitude.api_" + lowerCase;
    }
}
