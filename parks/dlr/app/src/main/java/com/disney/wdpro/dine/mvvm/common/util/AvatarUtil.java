package com.disney.wdpro.dine.mvvm.common.util;

import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/util/AvatarUtil;", "", "avatarApiClient", "Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;", "<init>", "(Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;)V", "retrieveAvatar", "Lcom/disney/wdpro/facility/model/Avatar;", "avatarId", "", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AvatarUtil {

    @NotNull
    public static final String AVATAR_ENTITY_TYPE = ";entityType=Avatar";

    @NotNull
    private final AvatarApiClient avatarApiClient;

    @Inject
    public AvatarUtil(@NotNull AvatarApiClient avatarApiClient) {
        Intrinsics.checkNotNullParameter(avatarApiClient, "avatarApiClient");
        this.avatarApiClient = avatarApiClient;
    }

    @Nullable
    public final Avatar retrieveAvatar(@Nullable String avatarId) {
        if (avatarId == null || avatarId.length() == 0) {
            return null;
        }
        try {
            return this.avatarApiClient.retrieveAvatarByIdAndMediaKeySync(avatarId + AVATAR_ENTITY_TYPE, Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE);
        } catch (Exception unused) {
            return null;
        }
    }
}
