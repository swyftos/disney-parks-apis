package com.disney.wdpro.hawkeye.domain.guest.mapper;

import com.disney.wdpro.friendsservices.utils.Constants;
import com.disney.wdpro.hawkeye.domain.HawkeyeAvatar;
import com.disney.wdpro.hawkeye.domain.HawkeyeGuest;
import com.disney.wdpro.hawkeye.domain.HawkeyeSimpleGuest;
import com.disney.wdpro.ma.support.avatar.MAAvatarDTO;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import fu.Guest;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest/mapper/c;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/support/avatar/MAAvatarDTO;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeAvatar;", "avatarMapper", "<init>", "(Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;)V", "Lfu/l;", Constants.GUEST, StringUtils.EMPTY, "isPrimary", "avatar", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeSimpleGuest;", "a", "(Lfu/l;ZLcom/disney/wdpro/ma/support/avatar/MAAvatarDTO;)Lcom/disney/wdpro/hawkeye/domain/HawkeyeSimpleGuest;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeGuestResponseToSimpleGuestMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeGuestResponseToSimpleGuestMapper.kt\ncom/disney/wdpro/hawkeye/domain/guest/mapper/HawkeyeGuestAndAvatarToSimpleGuestMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,30:1\n1#2:31\n*E\n"})
public final class c {

    @NotNull
    private final ModelMapper<MAAvatarDTO, HawkeyeAvatar> avatarMapper;

    @Inject
    public c(@NotNull ModelMapper<MAAvatarDTO, HawkeyeAvatar> modelMapper) {
        Intrinsics.checkNotNullParameter(modelMapper, "avatarMapper");
        this.avatarMapper = modelMapper;
    }

    @Nullable
    public final HawkeyeSimpleGuest a(@NotNull Guest guest, boolean isPrimary, @Nullable MAAvatarDTO avatar) {
        String displayName;
        Intrinsics.checkNotNullParameter(guest, Constants.GUEST);
        String id = guest.getId();
        if (id == null || (displayName = guest.getDisplayName()) == null) {
            return null;
        }
        return new HawkeyeSimpleGuest(id, displayName, isPrimary ? HawkeyeGuest.b.PRIMARY : HawkeyeGuest.b.MANAGED, avatar != null ? (HawkeyeAvatar) this.avatarMapper.map(avatar) : null);
    }
}
