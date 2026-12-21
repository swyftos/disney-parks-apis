package com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.settings.domain.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApiConfig.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/disneyUnchartedAdventure/settings/domain/model/ApiConfig;", "", "getAvatarData", "", "getAvatarDataElement", "updateAvatarDataElement", "updateAvatarItemSeen", "events", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGetAvatarData", "()Ljava/lang/String;", "getGetAvatarDataElement", "getUpdateAvatarDataElement", "getUpdateAvatarItemSeen", "getEvents", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class ApiConfig {
    private final String events;
    private final String getAvatarData;
    private final String getAvatarDataElement;
    private final String updateAvatarDataElement;
    private final String updateAvatarItemSeen;

    public static /* synthetic */ ApiConfig copy$default(ApiConfig apiConfig, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = apiConfig.getAvatarData;
        }
        if ((i & 2) != 0) {
            str2 = apiConfig.getAvatarDataElement;
        }
        if ((i & 4) != 0) {
            str3 = apiConfig.updateAvatarDataElement;
        }
        if ((i & 8) != 0) {
            str4 = apiConfig.updateAvatarItemSeen;
        }
        if ((i & 16) != 0) {
            str5 = apiConfig.events;
        }
        String str6 = str5;
        String str7 = str3;
        return apiConfig.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGetAvatarData() {
        return this.getAvatarData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGetAvatarDataElement() {
        return this.getAvatarDataElement;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUpdateAvatarDataElement() {
        return this.updateAvatarDataElement;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUpdateAvatarItemSeen() {
        return this.updateAvatarItemSeen;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEvents() {
        return this.events;
    }

    public final ApiConfig copy(String getAvatarData, String getAvatarDataElement, String updateAvatarDataElement, String updateAvatarItemSeen, String events) {
        Intrinsics.checkNotNullParameter(getAvatarData, "getAvatarData");
        Intrinsics.checkNotNullParameter(getAvatarDataElement, "getAvatarDataElement");
        Intrinsics.checkNotNullParameter(updateAvatarDataElement, "updateAvatarDataElement");
        Intrinsics.checkNotNullParameter(updateAvatarItemSeen, "updateAvatarItemSeen");
        Intrinsics.checkNotNullParameter(events, "events");
        return new ApiConfig(getAvatarData, getAvatarDataElement, updateAvatarDataElement, updateAvatarItemSeen, events);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiConfig)) {
            return false;
        }
        ApiConfig apiConfig = (ApiConfig) other;
        return Intrinsics.areEqual(this.getAvatarData, apiConfig.getAvatarData) && Intrinsics.areEqual(this.getAvatarDataElement, apiConfig.getAvatarDataElement) && Intrinsics.areEqual(this.updateAvatarDataElement, apiConfig.updateAvatarDataElement) && Intrinsics.areEqual(this.updateAvatarItemSeen, apiConfig.updateAvatarItemSeen) && Intrinsics.areEqual(this.events, apiConfig.events);
    }

    public int hashCode() {
        return (((((((this.getAvatarData.hashCode() * 31) + this.getAvatarDataElement.hashCode()) * 31) + this.updateAvatarDataElement.hashCode()) * 31) + this.updateAvatarItemSeen.hashCode()) * 31) + this.events.hashCode();
    }

    public String toString() {
        return "ApiConfig(getAvatarData=" + this.getAvatarData + ", getAvatarDataElement=" + this.getAvatarDataElement + ", updateAvatarDataElement=" + this.updateAvatarDataElement + ", updateAvatarItemSeen=" + this.updateAvatarItemSeen + ", events=" + this.events + ")";
    }

    public ApiConfig(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, "getAvatarData");
        Intrinsics.checkNotNullParameter(str2, "getAvatarDataElement");
        Intrinsics.checkNotNullParameter(str3, "updateAvatarDataElement");
        Intrinsics.checkNotNullParameter(str4, "updateAvatarItemSeen");
        Intrinsics.checkNotNullParameter(str5, "events");
        this.getAvatarData = str;
        this.getAvatarDataElement = str2;
        this.updateAvatarDataElement = str3;
        this.updateAvatarItemSeen = str4;
        this.events = str5;
    }

    public final String getGetAvatarData() {
        return this.getAvatarData;
    }

    public final String getGetAvatarDataElement() {
        return this.getAvatarDataElement;
    }

    public final String getUpdateAvatarDataElement() {
        return this.updateAvatarDataElement;
    }

    public final String getUpdateAvatarItemSeen() {
        return this.updateAvatarItemSeen;
    }

    public final String getEvents() {
        return this.events;
    }
}
