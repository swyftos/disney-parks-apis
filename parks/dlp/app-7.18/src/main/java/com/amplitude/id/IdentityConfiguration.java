package com.amplitude.id;

import ch.qos.logback.core.CoreConstants;
import com.amplitude.android.migration.DatabaseConstants;
import com.amplitude.common.Logger;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fHÆ\u0003JU\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006'"}, d2 = {"Lcom/amplitude/id/IdentityConfiguration;", "", "instanceName", "", "apiKey", "experimentApiKey", "identityStorageProvider", "Lcom/amplitude/id/IdentityStorageProvider;", "storageDirectory", "Ljava/io/File;", "fileName", "logger", "Lcom/amplitude/common/Logger;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amplitude/id/IdentityStorageProvider;Ljava/io/File;Ljava/lang/String;Lcom/amplitude/common/Logger;)V", "getApiKey", "()Ljava/lang/String;", "getExperimentApiKey", "getFileName", "getIdentityStorageProvider", "()Lcom/amplitude/id/IdentityStorageProvider;", "getInstanceName", "getLogger", "()Lcom/amplitude/common/Logger;", "getStorageDirectory", "()Ljava/io/File;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", DatabaseConstants.ID_FIELD}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class IdentityConfiguration {
    private final String apiKey;
    private final String experimentApiKey;
    private final String fileName;
    private final IdentityStorageProvider identityStorageProvider;
    private final String instanceName;
    private final Logger logger;
    private final File storageDirectory;

    public static /* synthetic */ IdentityConfiguration copy$default(IdentityConfiguration identityConfiguration, String str, String str2, String str3, IdentityStorageProvider identityStorageProvider, File file, String str4, Logger logger, int i, Object obj) {
        if ((i & 1) != 0) {
            str = identityConfiguration.instanceName;
        }
        if ((i & 2) != 0) {
            str2 = identityConfiguration.apiKey;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = identityConfiguration.experimentApiKey;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            identityStorageProvider = identityConfiguration.identityStorageProvider;
        }
        IdentityStorageProvider identityStorageProvider2 = identityStorageProvider;
        if ((i & 16) != 0) {
            file = identityConfiguration.storageDirectory;
        }
        File file2 = file;
        if ((i & 32) != 0) {
            str4 = identityConfiguration.fileName;
        }
        String str7 = str4;
        if ((i & 64) != 0) {
            logger = identityConfiguration.logger;
        }
        return identityConfiguration.copy(str, str5, str6, identityStorageProvider2, file2, str7, logger);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInstanceName() {
        return this.instanceName;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getApiKey() {
        return this.apiKey;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getExperimentApiKey() {
        return this.experimentApiKey;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final IdentityStorageProvider getIdentityStorageProvider() {
        return this.identityStorageProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final File getStorageDirectory() {
        return this.storageDirectory;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Logger getLogger() {
        return this.logger;
    }

    @NotNull
    public final IdentityConfiguration copy(@NotNull String instanceName, @Nullable String apiKey, @Nullable String experimentApiKey, @NotNull IdentityStorageProvider identityStorageProvider, @NotNull File storageDirectory, @NotNull String fileName, @Nullable Logger logger) {
        Intrinsics.checkNotNullParameter(instanceName, "instanceName");
        Intrinsics.checkNotNullParameter(identityStorageProvider, "identityStorageProvider");
        Intrinsics.checkNotNullParameter(storageDirectory, "storageDirectory");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return new IdentityConfiguration(instanceName, apiKey, experimentApiKey, identityStorageProvider, storageDirectory, fileName, logger);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityConfiguration)) {
            return false;
        }
        IdentityConfiguration identityConfiguration = (IdentityConfiguration) other;
        return Intrinsics.areEqual(this.instanceName, identityConfiguration.instanceName) && Intrinsics.areEqual(this.apiKey, identityConfiguration.apiKey) && Intrinsics.areEqual(this.experimentApiKey, identityConfiguration.experimentApiKey) && Intrinsics.areEqual(this.identityStorageProvider, identityConfiguration.identityStorageProvider) && Intrinsics.areEqual(this.storageDirectory, identityConfiguration.storageDirectory) && Intrinsics.areEqual(this.fileName, identityConfiguration.fileName) && Intrinsics.areEqual(this.logger, identityConfiguration.logger);
    }

    public int hashCode() {
        int iHashCode = this.instanceName.hashCode() * 31;
        String str = this.apiKey;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.experimentApiKey;
        int iHashCode3 = (((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.identityStorageProvider.hashCode()) * 31) + this.storageDirectory.hashCode()) * 31) + this.fileName.hashCode()) * 31;
        Logger logger = this.logger;
        return iHashCode3 + (logger != null ? logger.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IdentityConfiguration(instanceName=" + this.instanceName + ", apiKey=" + this.apiKey + ", experimentApiKey=" + this.experimentApiKey + ", identityStorageProvider=" + this.identityStorageProvider + ", storageDirectory=" + this.storageDirectory + ", fileName=" + this.fileName + ", logger=" + this.logger + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public IdentityConfiguration(@NotNull String str, @Nullable String str2, @Nullable String str3, @NotNull IdentityStorageProvider identityStorageProvider, @NotNull File file, @NotNull String str4, @Nullable Logger logger) {
        Intrinsics.checkNotNullParameter(str, "instanceName");
        Intrinsics.checkNotNullParameter(identityStorageProvider, "identityStorageProvider");
        Intrinsics.checkNotNullParameter(file, "storageDirectory");
        Intrinsics.checkNotNullParameter(str4, "fileName");
        this.instanceName = str;
        this.apiKey = str2;
        this.experimentApiKey = str3;
        this.identityStorageProvider = identityStorageProvider;
        this.storageDirectory = file;
        this.fileName = str4;
        this.logger = logger;
    }

    public /* synthetic */ IdentityConfiguration(String str, String str2, String str3, IdentityStorageProvider identityStorageProvider, File file, String str4, Logger logger, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, identityStorageProvider, file, str4, (i & 64) != 0 ? null : logger);
    }

    @NotNull
    public final String getInstanceName() {
        return this.instanceName;
    }

    @Nullable
    public final String getApiKey() {
        return this.apiKey;
    }

    @Nullable
    public final String getExperimentApiKey() {
        return this.experimentApiKey;
    }

    @NotNull
    public final IdentityStorageProvider getIdentityStorageProvider() {
        return this.identityStorageProvider;
    }

    @NotNull
    public final File getStorageDirectory() {
        return this.storageDirectory;
    }

    @NotNull
    public final String getFileName() {
        return this.fileName;
    }

    @Nullable
    public final Logger getLogger() {
        return this.logger;
    }
}
