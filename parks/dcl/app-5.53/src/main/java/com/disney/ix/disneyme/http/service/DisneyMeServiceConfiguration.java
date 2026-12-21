package com.disney.ix.disneyme.http.service;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisneyMeServiceConfiguration.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/disney/ix/disneyme/http/service/DisneyMeServiceConfiguration;", "", "authToken", "", "avatarManifestUrl", "getAvatarDnaUrl", "updateAvatarDnaUrl", "getInventoryDataUrl", "getOutfitDataUrl", "saveOutfitDataUrl", "removeOutfitDataUrl", "markItemAsSeenUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAuthToken", "()Ljava/lang/String;", "getAvatarManifestUrl", "getGetAvatarDnaUrl", "getUpdateAvatarDnaUrl", "getGetInventoryDataUrl", "getGetOutfitDataUrl", "getSaveOutfitDataUrl", "getRemoveOutfitDataUrl", "getMarkItemAsSeenUrl", "ix-disneyme-http_release"}, k = 1, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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

    public DisneyMeServiceConfiguration(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        Intrinsics.checkNotNullParameter(str, "authToken");
        Intrinsics.checkNotNullParameter(str2, "avatarManifestUrl");
        Intrinsics.checkNotNullParameter(str3, "getAvatarDnaUrl");
        Intrinsics.checkNotNullParameter(str4, "updateAvatarDnaUrl");
        Intrinsics.checkNotNullParameter(str5, "getInventoryDataUrl");
        Intrinsics.checkNotNullParameter(str6, "getOutfitDataUrl");
        Intrinsics.checkNotNullParameter(str7, "saveOutfitDataUrl");
        Intrinsics.checkNotNullParameter(str8, "removeOutfitDataUrl");
        Intrinsics.checkNotNullParameter(str9, "markItemAsSeenUrl");
        this.authToken = str;
        this.avatarManifestUrl = str2;
        this.getAvatarDnaUrl = str3;
        this.updateAvatarDnaUrl = str4;
        this.getInventoryDataUrl = str5;
        this.getOutfitDataUrl = str6;
        this.saveOutfitDataUrl = str7;
        this.removeOutfitDataUrl = str8;
        this.markItemAsSeenUrl = str9;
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
