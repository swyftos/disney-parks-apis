package com.disney.wdpro.photopass.services.model;

import com.google.ar.core.ImageMetadata;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003Ji\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020\u000bHÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0012\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0012\"\u0004\b\u001b\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/Encounter;", "", "originPark", "", "encounterName", "encounterId", "park", "resort", "attraction", "attractionId", "encounterCount", "", "mediaList", "", "Lcom/disney/wdpro/photopass/services/model/MediaItem;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)V", "getOriginPark", "()Ljava/lang/String;", "getEncounterName", "setEncounterName", "(Ljava/lang/String;)V", "getEncounterId", "getPark", "getResort", "getAttraction", "getAttractionId", "setAttractionId", "getEncounterCount", "()I", "getMediaList", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class Encounter {

    @NotNull
    private final String attraction;

    @NotNull
    private String attractionId;
    private final int encounterCount;

    @NotNull
    private final String encounterId;

    @NotNull
    private String encounterName;

    @NotNull
    private final List<MediaItem> mediaList;

    @NotNull
    private final String originPark;

    @NotNull
    private final String park;

    @NotNull
    private final String resort;

    public Encounter(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, int i, @NotNull List<MediaItem> list) {
        Intrinsics.checkNotNullParameter(str, "originPark");
        Intrinsics.checkNotNullParameter(str2, "encounterName");
        Intrinsics.checkNotNullParameter(str3, "encounterId");
        Intrinsics.checkNotNullParameter(str4, "park");
        Intrinsics.checkNotNullParameter(str5, "resort");
        Intrinsics.checkNotNullParameter(str6, "attraction");
        Intrinsics.checkNotNullParameter(str7, "attractionId");
        Intrinsics.checkNotNullParameter(list, "mediaList");
        this.originPark = str;
        this.encounterName = str2;
        this.encounterId = str3;
        this.park = str4;
        this.resort = str5;
        this.attraction = str6;
        this.attractionId = str7;
        this.encounterCount = i;
        this.mediaList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Encounter copy$default(Encounter encounter, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = encounter.originPark;
        }
        if ((i2 & 2) != 0) {
            str2 = encounter.encounterName;
        }
        if ((i2 & 4) != 0) {
            str3 = encounter.encounterId;
        }
        if ((i2 & 8) != 0) {
            str4 = encounter.park;
        }
        if ((i2 & 16) != 0) {
            str5 = encounter.resort;
        }
        if ((i2 & 32) != 0) {
            str6 = encounter.attraction;
        }
        if ((i2 & 64) != 0) {
            str7 = encounter.attractionId;
        }
        if ((i2 & 128) != 0) {
            i = encounter.encounterCount;
        }
        if ((i2 & 256) != 0) {
            list = encounter.mediaList;
        }
        int i3 = i;
        List list2 = list;
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return encounter.copy(str, str2, str11, str4, str10, str8, str9, i3, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOriginPark() {
        return this.originPark;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEncounterName() {
        return this.encounterName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEncounterId() {
        return this.encounterId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPark() {
        return this.park;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getResort() {
        return this.resort;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAttraction() {
        return this.attraction;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAttractionId() {
        return this.attractionId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getEncounterCount() {
        return this.encounterCount;
    }

    @NotNull
    public final List<MediaItem> component9() {
        return this.mediaList;
    }

    @NotNull
    public final Encounter copy(@NotNull String originPark, @NotNull String encounterName, @NotNull String encounterId, @NotNull String park, @NotNull String resort, @NotNull String attraction, @NotNull String attractionId, int encounterCount, @NotNull List<MediaItem> mediaList) {
        Intrinsics.checkNotNullParameter(originPark, "originPark");
        Intrinsics.checkNotNullParameter(encounterName, "encounterName");
        Intrinsics.checkNotNullParameter(encounterId, "encounterId");
        Intrinsics.checkNotNullParameter(park, "park");
        Intrinsics.checkNotNullParameter(resort, "resort");
        Intrinsics.checkNotNullParameter(attraction, "attraction");
        Intrinsics.checkNotNullParameter(attractionId, "attractionId");
        Intrinsics.checkNotNullParameter(mediaList, "mediaList");
        return new Encounter(originPark, encounterName, encounterId, park, resort, attraction, attractionId, encounterCount, mediaList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Encounter)) {
            return false;
        }
        Encounter encounter = (Encounter) other;
        return Intrinsics.areEqual(this.originPark, encounter.originPark) && Intrinsics.areEqual(this.encounterName, encounter.encounterName) && Intrinsics.areEqual(this.encounterId, encounter.encounterId) && Intrinsics.areEqual(this.park, encounter.park) && Intrinsics.areEqual(this.resort, encounter.resort) && Intrinsics.areEqual(this.attraction, encounter.attraction) && Intrinsics.areEqual(this.attractionId, encounter.attractionId) && this.encounterCount == encounter.encounterCount && Intrinsics.areEqual(this.mediaList, encounter.mediaList);
    }

    @NotNull
    public final String getAttraction() {
        return this.attraction;
    }

    @NotNull
    public final String getAttractionId() {
        return this.attractionId;
    }

    public final int getEncounterCount() {
        return this.encounterCount;
    }

    @NotNull
    public final String getEncounterId() {
        return this.encounterId;
    }

    @NotNull
    public final String getEncounterName() {
        return this.encounterName;
    }

    @NotNull
    public final List<MediaItem> getMediaList() {
        return this.mediaList;
    }

    @NotNull
    public final String getOriginPark() {
        return this.originPark;
    }

    @NotNull
    public final String getPark() {
        return this.park;
    }

    @NotNull
    public final String getResort() {
        return this.resort;
    }

    public int hashCode() {
        return (((((((((((((((this.originPark.hashCode() * 31) + this.encounterName.hashCode()) * 31) + this.encounterId.hashCode()) * 31) + this.park.hashCode()) * 31) + this.resort.hashCode()) * 31) + this.attraction.hashCode()) * 31) + this.attractionId.hashCode()) * 31) + Integer.hashCode(this.encounterCount)) * 31) + this.mediaList.hashCode();
    }

    public final void setAttractionId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.attractionId = str;
    }

    public final void setEncounterName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.encounterName = str;
    }

    @NotNull
    public String toString() {
        return "Encounter(originPark=" + this.originPark + ", encounterName=" + this.encounterName + ", encounterId=" + this.encounterId + ", park=" + this.park + ", resort=" + this.resort + ", attraction=" + this.attraction + ", attractionId=" + this.attractionId + ", encounterCount=" + this.encounterCount + ", mediaList=" + this.mediaList + ")";
    }

    public /* synthetic */ Encounter(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, (i2 & 128) != 0 ? 0 : i, (i2 & 256) != 0 ? CollectionsKt.emptyList() : list);
    }
}
