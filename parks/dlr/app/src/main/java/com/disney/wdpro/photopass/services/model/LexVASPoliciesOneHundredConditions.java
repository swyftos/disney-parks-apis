package com.disney.wdpro.photopass.services.model;

import com.disney.wdpro.photopass.services.utils.PhotoPassConstants;
import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003JY\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006+"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/LexVASPoliciesOneHundredConditions;", "", "id", "", "name", "descriptions", "Lcom/disney/wdpro/photopass/services/model/LexVASPoliciesOneHundredConditionsDescriptions;", "group", "subgroup", "media", "Lcom/disney/wdpro/photopass/services/model/LexVASPoliciesConditionsMedia;", PhotoPassConstants.DESTINATION_ID_KEY, "contentEntityId", "Lcom/disney/wdpro/photopass/services/model/LexVASPoliciesConditionsContentEntity;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/photopass/services/model/LexVASPoliciesOneHundredConditionsDescriptions;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/photopass/services/model/LexVASPoliciesConditionsMedia;Ljava/lang/String;Lcom/disney/wdpro/photopass/services/model/LexVASPoliciesConditionsContentEntity;)V", "getId", "()Ljava/lang/String;", "getName", "getDescriptions", "()Lcom/disney/wdpro/photopass/services/model/LexVASPoliciesOneHundredConditionsDescriptions;", "getGroup", "getSubgroup", "getMedia", "()Lcom/disney/wdpro/photopass/services/model/LexVASPoliciesConditionsMedia;", "getDestinationId", "getContentEntityId", "()Lcom/disney/wdpro/photopass/services/model/LexVASPoliciesConditionsContentEntity;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class LexVASPoliciesOneHundredConditions {

    @NotNull
    private final LexVASPoliciesConditionsContentEntity contentEntityId;

    @NotNull
    private final LexVASPoliciesOneHundredConditionsDescriptions descriptions;

    @NotNull
    private final String destinationId;

    @NotNull
    private final String group;

    @NotNull
    private final String id;

    @NotNull
    private final LexVASPoliciesConditionsMedia media;

    @NotNull
    private final String name;

    @NotNull
    private final String subgroup;

    public LexVASPoliciesOneHundredConditions(@NotNull String str, @NotNull String str2, @NotNull LexVASPoliciesOneHundredConditionsDescriptions lexVASPoliciesOneHundredConditionsDescriptions, @NotNull String str3, @NotNull String str4, @NotNull LexVASPoliciesConditionsMedia lexVASPoliciesConditionsMedia, @NotNull String str5, @NotNull LexVASPoliciesConditionsContentEntity lexVASPoliciesConditionsContentEntity) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "name");
        Intrinsics.checkNotNullParameter(lexVASPoliciesOneHundredConditionsDescriptions, "descriptions");
        Intrinsics.checkNotNullParameter(str3, "group");
        Intrinsics.checkNotNullParameter(str4, "subgroup");
        Intrinsics.checkNotNullParameter(lexVASPoliciesConditionsMedia, "media");
        Intrinsics.checkNotNullParameter(str5, PhotoPassConstants.DESTINATION_ID_KEY);
        Intrinsics.checkNotNullParameter(lexVASPoliciesConditionsContentEntity, "contentEntityId");
        this.id = str;
        this.name = str2;
        this.descriptions = lexVASPoliciesOneHundredConditionsDescriptions;
        this.group = str3;
        this.subgroup = str4;
        this.media = lexVASPoliciesConditionsMedia;
        this.destinationId = str5;
        this.contentEntityId = lexVASPoliciesConditionsContentEntity;
    }

    public static /* synthetic */ LexVASPoliciesOneHundredConditions copy$default(LexVASPoliciesOneHundredConditions lexVASPoliciesOneHundredConditions, String str, String str2, LexVASPoliciesOneHundredConditionsDescriptions lexVASPoliciesOneHundredConditionsDescriptions, String str3, String str4, LexVASPoliciesConditionsMedia lexVASPoliciesConditionsMedia, String str5, LexVASPoliciesConditionsContentEntity lexVASPoliciesConditionsContentEntity, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lexVASPoliciesOneHundredConditions.id;
        }
        if ((i & 2) != 0) {
            str2 = lexVASPoliciesOneHundredConditions.name;
        }
        if ((i & 4) != 0) {
            lexVASPoliciesOneHundredConditionsDescriptions = lexVASPoliciesOneHundredConditions.descriptions;
        }
        if ((i & 8) != 0) {
            str3 = lexVASPoliciesOneHundredConditions.group;
        }
        if ((i & 16) != 0) {
            str4 = lexVASPoliciesOneHundredConditions.subgroup;
        }
        if ((i & 32) != 0) {
            lexVASPoliciesConditionsMedia = lexVASPoliciesOneHundredConditions.media;
        }
        if ((i & 64) != 0) {
            str5 = lexVASPoliciesOneHundredConditions.destinationId;
        }
        if ((i & 128) != 0) {
            lexVASPoliciesConditionsContentEntity = lexVASPoliciesOneHundredConditions.contentEntityId;
        }
        String str6 = str5;
        LexVASPoliciesConditionsContentEntity lexVASPoliciesConditionsContentEntity2 = lexVASPoliciesConditionsContentEntity;
        String str7 = str4;
        LexVASPoliciesConditionsMedia lexVASPoliciesConditionsMedia2 = lexVASPoliciesConditionsMedia;
        return lexVASPoliciesOneHundredConditions.copy(str, str2, lexVASPoliciesOneHundredConditionsDescriptions, str3, str7, lexVASPoliciesConditionsMedia2, str6, lexVASPoliciesConditionsContentEntity2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LexVASPoliciesOneHundredConditionsDescriptions getDescriptions() {
        return this.descriptions;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGroup() {
        return this.group;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSubgroup() {
        return this.subgroup;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LexVASPoliciesConditionsMedia getMedia() {
        return this.media;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDestinationId() {
        return this.destinationId;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final LexVASPoliciesConditionsContentEntity getContentEntityId() {
        return this.contentEntityId;
    }

    @NotNull
    public final LexVASPoliciesOneHundredConditions copy(@NotNull String id, @NotNull String name, @NotNull LexVASPoliciesOneHundredConditionsDescriptions descriptions, @NotNull String group, @NotNull String subgroup, @NotNull LexVASPoliciesConditionsMedia media, @NotNull String destinationId, @NotNull LexVASPoliciesConditionsContentEntity contentEntityId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(descriptions, "descriptions");
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(subgroup, "subgroup");
        Intrinsics.checkNotNullParameter(media, "media");
        Intrinsics.checkNotNullParameter(destinationId, PhotoPassConstants.DESTINATION_ID_KEY);
        Intrinsics.checkNotNullParameter(contentEntityId, "contentEntityId");
        return new LexVASPoliciesOneHundredConditions(id, name, descriptions, group, subgroup, media, destinationId, contentEntityId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LexVASPoliciesOneHundredConditions)) {
            return false;
        }
        LexVASPoliciesOneHundredConditions lexVASPoliciesOneHundredConditions = (LexVASPoliciesOneHundredConditions) other;
        return Intrinsics.areEqual(this.id, lexVASPoliciesOneHundredConditions.id) && Intrinsics.areEqual(this.name, lexVASPoliciesOneHundredConditions.name) && Intrinsics.areEqual(this.descriptions, lexVASPoliciesOneHundredConditions.descriptions) && Intrinsics.areEqual(this.group, lexVASPoliciesOneHundredConditions.group) && Intrinsics.areEqual(this.subgroup, lexVASPoliciesOneHundredConditions.subgroup) && Intrinsics.areEqual(this.media, lexVASPoliciesOneHundredConditions.media) && Intrinsics.areEqual(this.destinationId, lexVASPoliciesOneHundredConditions.destinationId) && Intrinsics.areEqual(this.contentEntityId, lexVASPoliciesOneHundredConditions.contentEntityId);
    }

    @NotNull
    public final LexVASPoliciesConditionsContentEntity getContentEntityId() {
        return this.contentEntityId;
    }

    @NotNull
    public final LexVASPoliciesOneHundredConditionsDescriptions getDescriptions() {
        return this.descriptions;
    }

    @NotNull
    public final String getDestinationId() {
        return this.destinationId;
    }

    @NotNull
    public final String getGroup() {
        return this.group;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final LexVASPoliciesConditionsMedia getMedia() {
        return this.media;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getSubgroup() {
        return this.subgroup;
    }

    public int hashCode() {
        return (((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.descriptions.hashCode()) * 31) + this.group.hashCode()) * 31) + this.subgroup.hashCode()) * 31) + this.media.hashCode()) * 31) + this.destinationId.hashCode()) * 31) + this.contentEntityId.hashCode();
    }

    @NotNull
    public String toString() {
        return "LexVASPoliciesOneHundredConditions(id=" + this.id + ", name=" + this.name + ", descriptions=" + this.descriptions + ", group=" + this.group + ", subgroup=" + this.subgroup + ", media=" + this.media + ", destinationId=" + this.destinationId + ", contentEntityId=" + this.contentEntityId + ")";
    }
}
