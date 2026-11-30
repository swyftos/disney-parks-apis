package com.disney.wdpro.friendsservices.business;

import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.facility.model.AvatarEntries;
import com.disney.wdpro.friendsservices.model.Profile;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&J\u001a\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0006H&J\u0012\u0010\r\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH&J\b\u0010\u0012\u001a\u00020\u0013H&¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/friendsservices/business/AvatarApiClient;", StringUtils.EMPTY, "getAvatarsFromService", "Lcom/disney/wdpro/facility/model/AvatarEntries;", "retrieveAvatarsByMediaSync", "avatarMedia", "Lcom/disney/wdpro/facility/model/Avatar$AvatarMedia;", "retrieveAvatarsSync", "retrieveAvatarByIdAndMediaKeySync", "Lcom/disney/wdpro/facility/model/Avatar;", "avatarId", StringUtils.EMPTY, "avatarMediaKey", "retrieveAvatarByIdSync", "matchAvatarsFromDB", StringUtils.EMPTY, "Lcom/disney/wdpro/friendsservices/model/Profile;", "guests", "loadAvatars", StringUtils.EMPTY, "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AvatarApiClient {
    @NotNull
    AvatarEntries getAvatarsFromService() throws IOException;

    void loadAvatars() throws IOException;

    @NotNull
    List<Profile> matchAvatarsFromDB(@NotNull List<? extends Profile> guests);

    @Nullable
    Avatar retrieveAvatarByIdAndMediaKeySync(@NotNull String avatarId, @NotNull Avatar.AvatarMedia avatarMediaKey);

    @Nullable
    Avatar retrieveAvatarByIdSync(@NotNull String avatarId);

    @NotNull
    AvatarEntries retrieveAvatarsByMediaSync(@NotNull Avatar.AvatarMedia avatarMedia) throws IOException;

    @NotNull
    AvatarEntries retrieveAvatarsSync() throws Exception;
}
