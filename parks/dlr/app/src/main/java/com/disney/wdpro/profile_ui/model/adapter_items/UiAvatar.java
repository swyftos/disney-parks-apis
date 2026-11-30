package com.disney.wdpro.profile_ui.model.adapter_items;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.profile_ui.utils.AvatarUtils;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.Media;
import com.google.common.collect.d2;
import com.google.common.collect.z;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B1\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\"\u0010!\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#\"\u0004\b$\u0010%R\u0013\u0010'\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b&\u0010\u001c¨\u0006("}, d2 = {"Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;", "Lcom/disney/wdpro/commons/adapter/g;", "", "", "id", "name", "", "Lcom/disney/wdpro/service/model/Media;", "media", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "Lcom/disney/wdpro/service/model/Avatar$AvatarMedia;", "type", "getImageAvatarByType", "(Lcom/disney/wdpro/service/model/Avatar$AvatarMedia;)Ljava/lang/String;", "other", "", "compareTo", "(Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;)I", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "getViewType", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getName", "Ljava/util/Map;", "getMedia", "()Ljava/util/Map;", "isChecked", "Z", "()Z", "setChecked", "(Z)V", "getImageAvatar", "imageAvatar", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UiAvatar implements g, Comparable<UiAvatar> {

    @NotNull
    private final String id;
    private boolean isChecked;

    @NotNull
    private final Map<String, Media> media;

    @NotNull
    private final String name;

    public UiAvatar(@Nullable String str, @Nullable String str2, @Nullable Map<String, Media> map) {
        String strSplitAvatarId = AvatarUtils.splitAvatarId(str);
        this.id = strSplitAvatarId == null ? "" : strSplitAvatarId;
        this.name = str2 == null ? "" : str2;
        this.media = map == null ? MapsKt.emptyMap() : map;
    }

    private final String getImageAvatarByType(Avatar.AvatarMedia type) {
        Media media = this.media.get(type.getKey());
        if (media != null) {
            return media.getUrl();
        }
        return null;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof UiAvatar) {
            return Intrinsics.areEqual(this.id, ((UiAvatar) other).id);
        }
        return false;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getImageAvatar() {
        return getImageAvatarByType(Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE);
    }

    @NotNull
    public final Map<String, Media> getMedia() {
        return this.media;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int getViewType() {
        return 12;
    }

    public int hashCode() {
        return this.id.hashCode();
    }

    /* JADX INFO: renamed from: isChecked, reason: from getter */
    public final boolean getIsChecked() {
        return this.isChecked;
    }

    public final void setChecked(boolean z) {
        this.isChecked = z;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull UiAvatar other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return z.k().g(this.id, other.id, d2.natural().nullsLast()).j();
    }
}
