package com.disney.wdpro.hawkeye.domain.guest.mapper;

import com.disney.wdpro.hawkeye.domain.HawkeyeAvatar;
import com.disney.wdpro.ma.support.avatar.MAAvatarDTO;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest/mapper/g;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/support/avatar/MAAvatarDTO;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeAvatar;", "<init>", "()V", "input", "a", "(Lcom/disney/wdpro/ma/support/avatar/MAAvatarDTO;)Lcom/disney/wdpro/hawkeye/domain/HawkeyeAvatar;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g implements ModelMapper<MAAvatarDTO, HawkeyeAvatar> {
    @Inject
    public g() {
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public HawkeyeAvatar map(@NotNull MAAvatarDTO input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new HawkeyeAvatar(input.getId(), input.getName(), input.getAsset());
    }
}
