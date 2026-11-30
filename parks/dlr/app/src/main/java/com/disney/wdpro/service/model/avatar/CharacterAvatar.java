package com.disney.wdpro.service.model.avatar;

import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.model.Media;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u0015\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\u000bHÆ\u0003JM\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\""}, d2 = {"Lcom/disney/wdpro/service/model/avatar/CharacterAvatar;", "", "id", "", APIConstants.JsonKeys.NAME, "parkIds", "", "media", "", "Lcom/disney/wdpro/service/model/Media;", "disneyOwned", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Z)V", "getId", "()Ljava/lang/String;", "getName", "getParkIds", "()Ljava/util/List;", "getMedia", "()Ljava/util/Map;", "getDisneyOwned", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CharacterAvatar {
    private final boolean disneyOwned;

    @NotNull
    private final String id;

    @NotNull
    private final Map<String, Media> media;

    @NotNull
    private final String name;

    @NotNull
    private final List<String> parkIds;

    public CharacterAvatar(@NotNull String str, @NotNull String str2, @NotNull List<String> list, @NotNull Map<String, Media> map, boolean z) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, APIConstants.JsonKeys.NAME);
        Intrinsics.checkNotNullParameter(list, "parkIds");
        Intrinsics.checkNotNullParameter(map, "media");
        this.id = str;
        this.name = str2;
        this.parkIds = list;
        this.media = map;
        this.disneyOwned = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CharacterAvatar copy$default(CharacterAvatar characterAvatar, String str, String str2, List list, Map map, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = characterAvatar.id;
        }
        if ((i & 2) != 0) {
            str2 = characterAvatar.name;
        }
        if ((i & 4) != 0) {
            list = characterAvatar.parkIds;
        }
        if ((i & 8) != 0) {
            map = characterAvatar.media;
        }
        if ((i & 16) != 0) {
            z = characterAvatar.disneyOwned;
        }
        boolean z2 = z;
        List list2 = list;
        return characterAvatar.copy(str, str2, list2, map, z2);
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
    public final List<String> component3() {
        return this.parkIds;
    }

    @NotNull
    public final Map<String, Media> component4() {
        return this.media;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getDisneyOwned() {
        return this.disneyOwned;
    }

    @NotNull
    public final CharacterAvatar copy(@NotNull String id, @NotNull String name, @NotNull List<String> parkIds, @NotNull Map<String, Media> media, boolean disneyOwned) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, APIConstants.JsonKeys.NAME);
        Intrinsics.checkNotNullParameter(parkIds, "parkIds");
        Intrinsics.checkNotNullParameter(media, "media");
        return new CharacterAvatar(id, name, parkIds, media, disneyOwned);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CharacterAvatar)) {
            return false;
        }
        CharacterAvatar characterAvatar = (CharacterAvatar) other;
        return Intrinsics.areEqual(this.id, characterAvatar.id) && Intrinsics.areEqual(this.name, characterAvatar.name) && Intrinsics.areEqual(this.parkIds, characterAvatar.parkIds) && Intrinsics.areEqual(this.media, characterAvatar.media) && this.disneyOwned == characterAvatar.disneyOwned;
    }

    public final boolean getDisneyOwned() {
        return this.disneyOwned;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final Map<String, Media> getMedia() {
        return this.media;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final List<String> getParkIds() {
        return this.parkIds;
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.parkIds.hashCode()) * 31) + this.media.hashCode()) * 31) + Boolean.hashCode(this.disneyOwned);
    }

    @NotNull
    public String toString() {
        return "CharacterAvatar(id=" + this.id + ", name=" + this.name + ", parkIds=" + this.parkIds + ", media=" + this.media + ", disneyOwned=" + this.disneyOwned + ")";
    }
}
