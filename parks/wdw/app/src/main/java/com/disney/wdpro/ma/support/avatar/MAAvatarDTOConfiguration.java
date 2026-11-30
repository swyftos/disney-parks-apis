package com.disney.wdpro.ma.support.avatar;

import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/avatar/MAAvatarDTOConfiguration;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getMediaType", "Lcom/disney/wdpro/facility/model/Avatar$AvatarMedia;", "ma-avatar_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAAvatarDTOConfiguration {
    @NotNull
    Avatar.AvatarMedia getMediaType();
}
