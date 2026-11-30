package com.disney.wdpro.ma.orion.services.tipboard.models;

import com.disney.wdpro.support.dialog.p;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0003<=>Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\tHÆ\u0003J\t\u0010/\u001a\u00020\u000bHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\t\u00103\u001a\u00020\u0013HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J}\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0003HÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020:HÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0018¨\u0006?"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/ExperienceAsset;", "", "id", "", p.TYPE, "Lcom/disney/wdpro/ma/orion/services/tipboard/models/ExperienceAsset$Type;", "name", "description", "thrills", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/ExperienceAsset$Thrills;", "ages", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/ExperienceAsset$Ages;", "heightRequirement", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/HeightRequirement;", "park", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/AbbreviatedPark;", "land", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/Land;", "images", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/ExperienceImages;", "detailsUri", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/tipboard/models/ExperienceAsset$Type;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/services/tipboard/models/ExperienceAsset$Thrills;Lcom/disney/wdpro/ma/orion/services/tipboard/models/ExperienceAsset$Ages;Lcom/disney/wdpro/ma/orion/services/tipboard/models/HeightRequirement;Lcom/disney/wdpro/ma/orion/services/tipboard/models/AbbreviatedPark;Lcom/disney/wdpro/ma/orion/services/tipboard/models/Land;Lcom/disney/wdpro/ma/orion/services/tipboard/models/ExperienceImages;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getType", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/ExperienceAsset$Type;", "getName", "getDescription", "getThrills", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/ExperienceAsset$Thrills;", "getAges", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/ExperienceAsset$Ages;", "getHeightRequirement", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/HeightRequirement;", "getPark", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/AbbreviatedPark;", "getLand", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/Land;", "getImages", "()Lcom/disney/wdpro/ma/orion/services/tipboard/models/ExperienceImages;", "getDetailsUri", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "", "toString", "Type", "Thrills", "Ages", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExperienceAsset {

    @NotNull
    private final Ages ages;

    @NotNull
    private final String description;

    @NotNull
    private final String detailsUri;

    @Nullable
    private final HeightRequirement heightRequirement;

    @NotNull
    private final String id;

    @NotNull
    private final ExperienceImages images;

    @Nullable
    private final Land land;

    @NotNull
    private final String name;

    @Nullable
    private final AbbreviatedPark park;

    @NotNull
    private final Thrills thrills;

    @NotNull
    private final Type type;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/ExperienceAsset$Ages;", "", "<init>", "(Ljava/lang/String;I)V", "PRESCHOOLERS", "KIDS", "TWEENS", "TEENS", "ADULTS", "ALL_AGES", "OTHER", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Ages {
        PRESCHOOLERS,
        KIDS,
        TWEENS,
        TEENS,
        ADULTS,
        ALL_AGES,
        OTHER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Ages> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/ExperienceAsset$Thrills;", "", "<init>", "(Ljava/lang/String;I)V", "BIG_DROPS", "SMALL_DROPS", "THRILL_RIDE", "SLOW_RIDES", "WATER_RIDES", "SPINNING", "DARK", "LOUD", "SCARY", "OTHER", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Thrills {
        BIG_DROPS,
        SMALL_DROPS,
        THRILL_RIDE,
        SLOW_RIDES,
        WATER_RIDES,
        SPINNING,
        DARK,
        LOUD,
        SCARY,
        OTHER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Thrills> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/ExperienceAsset$Type;", "", "<init>", "(Ljava/lang/String;I)V", "ATTRACTION", "ENTERTAINMENT", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Type {
        ATTRACTION,
        ENTERTAINMENT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public ExperienceAsset(@NotNull String str, @NotNull Type type, @NotNull String str2, @NotNull String str3, @NotNull Thrills thrills, @NotNull Ages ages, @Nullable HeightRequirement heightRequirement, @Nullable AbbreviatedPark abbreviatedPark, @Nullable Land land, @NotNull ExperienceImages experienceImages, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(type, p.TYPE);
        Intrinsics.checkNotNullParameter(str2, "name");
        Intrinsics.checkNotNullParameter(str3, "description");
        Intrinsics.checkNotNullParameter(thrills, "thrills");
        Intrinsics.checkNotNullParameter(ages, "ages");
        Intrinsics.checkNotNullParameter(experienceImages, "images");
        Intrinsics.checkNotNullParameter(str4, "detailsUri");
        this.id = str;
        this.type = type;
        this.name = str2;
        this.description = str3;
        this.thrills = thrills;
        this.ages = ages;
        this.heightRequirement = heightRequirement;
        this.park = abbreviatedPark;
        this.land = land;
        this.images = experienceImages;
        this.detailsUri = str4;
    }

    public static /* synthetic */ ExperienceAsset copy$default(ExperienceAsset experienceAsset, String str, Type type, String str2, String str3, Thrills thrills, Ages ages, HeightRequirement heightRequirement, AbbreviatedPark abbreviatedPark, Land land, ExperienceImages experienceImages, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = experienceAsset.id;
        }
        if ((i & 2) != 0) {
            type = experienceAsset.type;
        }
        if ((i & 4) != 0) {
            str2 = experienceAsset.name;
        }
        if ((i & 8) != 0) {
            str3 = experienceAsset.description;
        }
        if ((i & 16) != 0) {
            thrills = experienceAsset.thrills;
        }
        if ((i & 32) != 0) {
            ages = experienceAsset.ages;
        }
        if ((i & 64) != 0) {
            heightRequirement = experienceAsset.heightRequirement;
        }
        if ((i & 128) != 0) {
            abbreviatedPark = experienceAsset.park;
        }
        if ((i & 256) != 0) {
            land = experienceAsset.land;
        }
        if ((i & 512) != 0) {
            experienceImages = experienceAsset.images;
        }
        if ((i & 1024) != 0) {
            str4 = experienceAsset.detailsUri;
        }
        ExperienceImages experienceImages2 = experienceImages;
        String str5 = str4;
        AbbreviatedPark abbreviatedPark2 = abbreviatedPark;
        Land land2 = land;
        Ages ages2 = ages;
        HeightRequirement heightRequirement2 = heightRequirement;
        Thrills thrills2 = thrills;
        String str6 = str2;
        return experienceAsset.copy(str, type, str6, str3, thrills2, ages2, heightRequirement2, abbreviatedPark2, land2, experienceImages2, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ExperienceImages getImages() {
        return this.images;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getDetailsUri() {
        return this.detailsUri;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Thrills getThrills() {
        return this.thrills;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Ages getAges() {
        return this.ages;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final HeightRequirement getHeightRequirement() {
        return this.heightRequirement;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final AbbreviatedPark getPark() {
        return this.park;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Land getLand() {
        return this.land;
    }

    @NotNull
    public final ExperienceAsset copy(@NotNull String id, @NotNull Type type, @NotNull String name, @NotNull String description, @NotNull Thrills thrills, @NotNull Ages ages, @Nullable HeightRequirement heightRequirement, @Nullable AbbreviatedPark park, @Nullable Land land, @NotNull ExperienceImages images, @NotNull String detailsUri) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, p.TYPE);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(thrills, "thrills");
        Intrinsics.checkNotNullParameter(ages, "ages");
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(detailsUri, "detailsUri");
        return new ExperienceAsset(id, type, name, description, thrills, ages, heightRequirement, park, land, images, detailsUri);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperienceAsset)) {
            return false;
        }
        ExperienceAsset experienceAsset = (ExperienceAsset) other;
        return Intrinsics.areEqual(this.id, experienceAsset.id) && this.type == experienceAsset.type && Intrinsics.areEqual(this.name, experienceAsset.name) && Intrinsics.areEqual(this.description, experienceAsset.description) && this.thrills == experienceAsset.thrills && this.ages == experienceAsset.ages && Intrinsics.areEqual(this.heightRequirement, experienceAsset.heightRequirement) && Intrinsics.areEqual(this.park, experienceAsset.park) && Intrinsics.areEqual(this.land, experienceAsset.land) && Intrinsics.areEqual(this.images, experienceAsset.images) && Intrinsics.areEqual(this.detailsUri, experienceAsset.detailsUri);
    }

    @NotNull
    public final Ages getAges() {
        return this.ages;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getDetailsUri() {
        return this.detailsUri;
    }

    @Nullable
    public final HeightRequirement getHeightRequirement() {
        return this.heightRequirement;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final ExperienceImages getImages() {
        return this.images;
    }

    @Nullable
    public final Land getLand() {
        return this.land;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final AbbreviatedPark getPark() {
        return this.park;
    }

    @NotNull
    public final Thrills getThrills() {
        return this.thrills;
    }

    @NotNull
    public final Type getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.id.hashCode() * 31) + this.type.hashCode()) * 31) + this.name.hashCode()) * 31) + this.description.hashCode()) * 31) + this.thrills.hashCode()) * 31) + this.ages.hashCode()) * 31;
        HeightRequirement heightRequirement = this.heightRequirement;
        int iHashCode2 = (iHashCode + (heightRequirement == null ? 0 : heightRequirement.hashCode())) * 31;
        AbbreviatedPark abbreviatedPark = this.park;
        int iHashCode3 = (iHashCode2 + (abbreviatedPark == null ? 0 : abbreviatedPark.hashCode())) * 31;
        Land land = this.land;
        return ((((iHashCode3 + (land != null ? land.hashCode() : 0)) * 31) + this.images.hashCode()) * 31) + this.detailsUri.hashCode();
    }

    @NotNull
    public String toString() {
        return "ExperienceAsset(id=" + this.id + ", type=" + this.type + ", name=" + this.name + ", description=" + this.description + ", thrills=" + this.thrills + ", ages=" + this.ages + ", heightRequirement=" + this.heightRequirement + ", park=" + this.park + ", land=" + this.land + ", images=" + this.images + ", detailsUri=" + this.detailsUri + ")";
    }
}
