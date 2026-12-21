package com.disney.wdpro.profile_ui.model.adapter_items;

import com.braze.models.FeatureFlag;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.profile_ui.utils.AvatarUtils;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.Media;
import com.google.common.collect.ComparisonChain;
import com.google.common.collect.Ordering;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UiAvatar.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u0011\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0000H\u0096\u0002J\u0013\u0010\u0019\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u001aH\u0096\u0002J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u0017H\u0016J\b\u0010\u001f\u001a\u00020\u0017H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000b¨\u0006 "}, d2 = {"Lcom/disney/wdpro/profile_ui/model/adapter_items/UiAvatar;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "", FeatureFlag.ID, "", "name", "media", "", "Lcom/disney/wdpro/service/model/Media;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getId", "()Ljava/lang/String;", "imageAvatar", "getImageAvatar", "isChecked", "", "()Z", "setChecked", "(Z)V", "getMedia", "()Ljava/util/Map;", "getName", "compareTo", "", "other", "equals", "", "getImageAvatarByType", "type", "Lcom/disney/wdpro/service/model/Avatar$AvatarMedia;", "getViewType", "hashCode", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class UiAvatar implements RecyclerViewType, Comparable<UiAvatar> {
    private final String id;
    private boolean isChecked;
    private final Map<String, Media> media;
    private final String name;

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return 12;
    }

    public UiAvatar(String str, String str2, Map<String, Media> map) {
        String strSplitAvatarId = AvatarUtils.splitAvatarId(str);
        this.id = strSplitAvatarId == null ? "" : strSplitAvatarId;
        this.name = str2 == null ? "" : str2;
        this.media = map == null ? MapsKt.emptyMap() : map;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final Map<String, Media> getMedia() {
        return this.media;
    }

    /* JADX INFO: renamed from: isChecked, reason: from getter */
    public final boolean getIsChecked() {
        return this.isChecked;
    }

    public final void setChecked(boolean z) {
        this.isChecked = z;
    }

    public final String getImageAvatar() {
        return getImageAvatarByType(Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE);
    }

    @Override // java.lang.Comparable
    public int compareTo(UiAvatar other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return ComparisonChain.start().compare(this.id, other.id, Ordering.natural().nullsLast()).result();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof UiAvatar) {
            return Intrinsics.areEqual(this.id, ((UiAvatar) other).id);
        }
        return false;
    }

    public int hashCode() {
        return this.id.hashCode();
    }

    private final String getImageAvatarByType(Avatar.AvatarMedia type) {
        Media media = this.media.get(type.getKey());
        if (media != null) {
            return media.getUrl();
        }
        return null;
    }
}
