package com.disney.wdpro.service.model.avatar;

import com.disney.wdpro.service.business.APIConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/service/model/avatar/AvatarTaxonomy;", "", "id", "", APIConstants.JsonKeys.NAME, "characterAvatars", "", "Lcom/disney/wdpro/service/model/avatar/AvatarIdentifier;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getName", "getCharacterAvatars", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AvatarTaxonomy {

    @NotNull
    private final List<AvatarIdentifier> characterAvatars;

    @NotNull
    private final String id;

    @NotNull
    private final String name;

    public AvatarTaxonomy(@NotNull String str, @NotNull String str2, @NotNull List<AvatarIdentifier> list) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, APIConstants.JsonKeys.NAME);
        Intrinsics.checkNotNullParameter(list, "characterAvatars");
        this.id = str;
        this.name = str2;
        this.characterAvatars = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AvatarTaxonomy copy$default(AvatarTaxonomy avatarTaxonomy, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = avatarTaxonomy.id;
        }
        if ((i & 2) != 0) {
            str2 = avatarTaxonomy.name;
        }
        if ((i & 4) != 0) {
            list = avatarTaxonomy.characterAvatars;
        }
        return avatarTaxonomy.copy(str, str2, list);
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
    public final List<AvatarIdentifier> component3() {
        return this.characterAvatars;
    }

    @NotNull
    public final AvatarTaxonomy copy(@NotNull String id, @NotNull String name, @NotNull List<AvatarIdentifier> characterAvatars) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, APIConstants.JsonKeys.NAME);
        Intrinsics.checkNotNullParameter(characterAvatars, "characterAvatars");
        return new AvatarTaxonomy(id, name, characterAvatars);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvatarTaxonomy)) {
            return false;
        }
        AvatarTaxonomy avatarTaxonomy = (AvatarTaxonomy) other;
        return Intrinsics.areEqual(this.id, avatarTaxonomy.id) && Intrinsics.areEqual(this.name, avatarTaxonomy.name) && Intrinsics.areEqual(this.characterAvatars, avatarTaxonomy.characterAvatars);
    }

    @NotNull
    public final List<AvatarIdentifier> getCharacterAvatars() {
        return this.characterAvatars;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.characterAvatars.hashCode();
    }

    @NotNull
    public String toString() {
        return "AvatarTaxonomy(id=" + this.id + ", name=" + this.name + ", characterAvatars=" + this.characterAvatars + ")";
    }
}
