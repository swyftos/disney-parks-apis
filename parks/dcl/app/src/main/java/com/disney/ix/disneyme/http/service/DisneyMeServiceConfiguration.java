package com.disney.ix.disneyme.http.service;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisneyMeServiceConfiguration.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/disney/ix/disneyme/http/service/DisneyMeServiceConfiguration;", "", "authToken", "", "avatarManifestUrl", "getAvatarDnaUrl", "updateAvatarDnaUrl", "getInventoryDataUrl", "getOutfitDataUrl", "saveOutfitDataUrl", "removeOutfitDataUrl", "markItemAsSeenUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAuthToken", "()Ljava/lang/String;", "getAvatarManifestUrl", "getGetAvatarDnaUrl", "getUpdateAvatarDnaUrl", "getGetInventoryDataUrl", "getGetOutfitDataUrl", "getSaveOutfitDataUrl", "getRemoveOutfitDataUrl", "getMarkItemAsSeenUrl", "ix-disneyme-http_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DisneyMeServiceConfiguration {
    private final String authToken;
    private final String avatarManifestUrl;
    private final String getAvatarDnaUrl;
    private final String getInventoryDataUrl;
    private final String getOutfitDataUrl;
    private final String markItemAsSeenUrl;
    private final String removeOutfitDataUrl;
    private final String saveOutfitDataUrl;
    private final String updateAvatarDnaUrl;

    public DisneyMeServiceConfiguration(String authToken, String avatarManifestUrl, String getAvatarDnaUrl, String updateAvatarDnaUrl, String getInventoryDataUrl, String getOutfitDataUrl, String saveOutfitDataUrl, String removeOutfitDataUrl, String markItemAsSeenUrl) {
        Intrinsics.checkNotNullParameter(authToken, "authToken");
        Intrinsics.checkNotNullParameter(avatarManifestUrl, "avatarManifestUrl");
        Intrinsics.checkNotNullParameter(getAvatarDnaUrl, "getAvatarDnaUrl");
        Intrinsics.checkNotNullParameter(updateAvatarDnaUrl, "updateAvatarDnaUrl");
        Intrinsics.checkNotNullParameter(getInventoryDataUrl, "getInventoryDataUrl");
        Intrinsics.checkNotNullParameter(getOutfitDataUrl, "getOutfitDataUrl");
        Intrinsics.checkNotNullParameter(saveOutfitDataUrl, "saveOutfitDataUrl");
        Intrinsics.checkNotNullParameter(removeOutfitDataUrl, "removeOutfitDataUrl");
        Intrinsics.checkNotNullParameter(markItemAsSeenUrl, "markItemAsSeenUrl");
        this.authToken = authToken;
        this.avatarManifestUrl = avatarManifestUrl;
        this.getAvatarDnaUrl = getAvatarDnaUrl;
        this.updateAvatarDnaUrl = updateAvatarDnaUrl;
        this.getInventoryDataUrl = getInventoryDataUrl;
        this.getOutfitDataUrl = getOutfitDataUrl;
        this.saveOutfitDataUrl = saveOutfitDataUrl;
        this.removeOutfitDataUrl = removeOutfitDataUrl;
        this.markItemAsSeenUrl = markItemAsSeenUrl;
    }

    public final String getAuthToken() {
        return this.authToken;
    }

    public final String getAvatarManifestUrl() {
        return this.avatarManifestUrl;
    }

    public final String getGetAvatarDnaUrl() {
        return this.getAvatarDnaUrl;
    }

    public final String getUpdateAvatarDnaUrl() {
        return this.updateAvatarDnaUrl;
    }

    public final String getGetInventoryDataUrl() {
        return this.getInventoryDataUrl;
    }

    public final String getGetOutfitDataUrl() {
        return this.getOutfitDataUrl;
    }

    public final String getSaveOutfitDataUrl() {
        return this.saveOutfitDataUrl;
    }

    public final String getRemoveOutfitDataUrl() {
        return this.removeOutfitDataUrl;
    }

    public final String getMarkItemAsSeenUrl() {
        return this.markItemAsSeenUrl;
    }
}
