package com.disney.wdpro.ma.support.avatar;

import com.disney.wdpro.facility.model.Avatar;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/support/avatar/MAAvatarDefaultDTOConfigurationImpl;", "Lcom/disney/wdpro/ma/support/avatar/MAAvatarDTOConfiguration;", "<init>", "()V", "getMediaType", "Lcom/disney/wdpro/facility/model/Avatar$AvatarMedia;", "ma-avatar_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAAvatarDefaultDTOConfigurationImpl implements MAAvatarDTOConfiguration {
    @Override // com.disney.wdpro.ma.support.avatar.MAAvatarDTOConfiguration
    @NotNull
    public Avatar.AvatarMedia getMediaType() {
        return Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE;
    }
}
