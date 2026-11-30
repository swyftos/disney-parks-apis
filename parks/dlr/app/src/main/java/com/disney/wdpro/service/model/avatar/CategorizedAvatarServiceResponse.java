package com.disney.wdpro.service.model.avatar;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/service/model/avatar/CategorizedAvatarServiceResponse;", "Ljava/io/Serializable;", "characterAvatars", "", "Lcom/disney/wdpro/service/model/avatar/CharacterAvatar;", "taxonomies", "Lcom/disney/wdpro/service/model/avatar/AvatarTaxonomy;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getCharacterAvatars", "()Ljava/util/List;", "getTaxonomies", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CategorizedAvatarServiceResponse implements Serializable {

    @NotNull
    private final List<CharacterAvatar> characterAvatars;

    @NotNull
    private final List<AvatarTaxonomy> taxonomies;

    public CategorizedAvatarServiceResponse(@NotNull List<CharacterAvatar> list, @NotNull List<AvatarTaxonomy> list2) {
        Intrinsics.checkNotNullParameter(list, "characterAvatars");
        Intrinsics.checkNotNullParameter(list2, "taxonomies");
        this.characterAvatars = list;
        this.taxonomies = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CategorizedAvatarServiceResponse copy$default(CategorizedAvatarServiceResponse categorizedAvatarServiceResponse, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = categorizedAvatarServiceResponse.characterAvatars;
        }
        if ((i & 2) != 0) {
            list2 = categorizedAvatarServiceResponse.taxonomies;
        }
        return categorizedAvatarServiceResponse.copy(list, list2);
    }

    @NotNull
    public final List<CharacterAvatar> component1() {
        return this.characterAvatars;
    }

    @NotNull
    public final List<AvatarTaxonomy> component2() {
        return this.taxonomies;
    }

    @NotNull
    public final CategorizedAvatarServiceResponse copy(@NotNull List<CharacterAvatar> characterAvatars, @NotNull List<AvatarTaxonomy> taxonomies) {
        Intrinsics.checkNotNullParameter(characterAvatars, "characterAvatars");
        Intrinsics.checkNotNullParameter(taxonomies, "taxonomies");
        return new CategorizedAvatarServiceResponse(characterAvatars, taxonomies);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CategorizedAvatarServiceResponse)) {
            return false;
        }
        CategorizedAvatarServiceResponse categorizedAvatarServiceResponse = (CategorizedAvatarServiceResponse) other;
        return Intrinsics.areEqual(this.characterAvatars, categorizedAvatarServiceResponse.characterAvatars) && Intrinsics.areEqual(this.taxonomies, categorizedAvatarServiceResponse.taxonomies);
    }

    @NotNull
    public final List<CharacterAvatar> getCharacterAvatars() {
        return this.characterAvatars;
    }

    @NotNull
    public final List<AvatarTaxonomy> getTaxonomies() {
        return this.taxonomies;
    }

    public int hashCode() {
        return (this.characterAvatars.hashCode() * 31) + this.taxonomies.hashCode();
    }

    @NotNull
    public String toString() {
        return "CategorizedAvatarServiceResponse(characterAvatars=" + this.characterAvatars + ", taxonomies=" + this.taxonomies + ")";
    }
}
