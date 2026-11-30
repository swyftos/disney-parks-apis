package com.disney.wdpro.family_and_friends_ui.flutter;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/ProfileEmbedGuestId;", "", "idType", "Lcom/disney/wdpro/family_and_friends_ui/flutter/ProfileEmbedGuestIdType;", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/flutter/ProfileEmbedGuestIdType;Ljava/lang/String;)V", "getIdType", "()Lcom/disney/wdpro/family_and_friends_ui/flutter/ProfileEmbedGuestIdType;", "getValue", "()Ljava/lang/String;", "toList", "", "equals", "", "other", "hashCode", "", "component1", "component2", "copy", "toString", "Companion", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProfileEmbedGuestId {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final ProfileEmbedGuestIdType idType;

    @NotNull
    private final String value;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/ProfileEmbedGuestId$Companion;", "", "<init>", "()V", "fromList", "Lcom/disney/wdpro/family_and_friends_ui/flutter/ProfileEmbedGuestId;", "pigeonVar_list", "", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ProfileEmbedGuestId fromList(@NotNull List<? extends Object> pigeonVar_list) {
            Intrinsics.checkNotNullParameter(pigeonVar_list, "pigeonVar_list");
            Object obj = pigeonVar_list.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.flutter.ProfileEmbedGuestIdType");
            Object obj2 = pigeonVar_list.get(1);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            return new ProfileEmbedGuestId((ProfileEmbedGuestIdType) obj, (String) obj2);
        }

        private Companion() {
        }
    }

    public ProfileEmbedGuestId(@NotNull ProfileEmbedGuestIdType profileEmbedGuestIdType, @NotNull String str) {
        Intrinsics.checkNotNullParameter(profileEmbedGuestIdType, "idType");
        Intrinsics.checkNotNullParameter(str, MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
        this.idType = profileEmbedGuestIdType;
        this.value = str;
    }

    public static /* synthetic */ ProfileEmbedGuestId copy$default(ProfileEmbedGuestId profileEmbedGuestId, ProfileEmbedGuestIdType profileEmbedGuestIdType, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            profileEmbedGuestIdType = profileEmbedGuestId.idType;
        }
        if ((i & 2) != 0) {
            str = profileEmbedGuestId.value;
        }
        return profileEmbedGuestId.copy(profileEmbedGuestIdType, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ProfileEmbedGuestIdType getIdType() {
        return this.idType;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final ProfileEmbedGuestId copy(@NotNull ProfileEmbedGuestIdType idType, @NotNull String value) {
        Intrinsics.checkNotNullParameter(idType, "idType");
        Intrinsics.checkNotNullParameter(value, MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
        return new ProfileEmbedGuestId(idType, value);
    }

    public boolean equals(@Nullable Object other) {
        if (!(other instanceof ProfileEmbedGuestId)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        return ProfileEmbedApiPigeonUtils.INSTANCE.deepEquals(toList(), ((ProfileEmbedGuestId) other).toList());
    }

    @NotNull
    public final ProfileEmbedGuestIdType getIdType() {
        return this.idType;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return toList().hashCode();
    }

    @NotNull
    public final List<Object> toList() {
        return CollectionsKt.listOf(new Object[]{this.idType, this.value});
    }

    @NotNull
    public String toString() {
        return "ProfileEmbedGuestId(idType=" + this.idType + ", value=" + this.value + ")";
    }
}
