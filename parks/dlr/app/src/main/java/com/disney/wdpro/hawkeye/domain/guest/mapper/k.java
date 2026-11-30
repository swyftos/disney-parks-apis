package com.disney.wdpro.hawkeye.domain.guest.mapper;

import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;
import com.disney.wdpro.hawkeye.domain.guest.usecase.HawkeyeProfileInformation;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Profile;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest/mapper/k;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/hawkeye/domain/guest/usecase/l;", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$Guest;", "<init>", "()V", "Lcom/disney/wdpro/service/model/Profile;", StringUtils.EMPTY, "a", "(Lcom/disney/wdpro/service/model/Profile;)Ljava/lang/String;", "input", "b", "(Lcom/disney/wdpro/hawkeye/domain/guest/usecase/l;)Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$Guest;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class k implements ModelMapper<HawkeyeProfileInformation, HawkeyeAssignableGuestsInfo.Guest> {
    @Inject
    public k() {
    }

    private final String a(Profile profile) {
        PersonName name = profile.getName();
        if (name == null) {
            return "Not found";
        }
        return StringsKt.trim(((String) name.getFirstName().c()) + StringUtils.SPACE + ((String) name.getLastName().c())).toString();
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HawkeyeAssignableGuestsInfo.Guest map(@NotNull HawkeyeProfileInformation input) {
        String id;
        String imageAvatar;
        Intrinsics.checkNotNullParameter(input, "input");
        String swid = input.getSwid();
        Avatar avatar = input.getUserProfile().getAvatar();
        if (avatar == null || (id = avatar.getId()) == null) {
            id = StringUtils.EMPTY;
        }
        String str = id;
        Avatar avatar2 = input.getUserProfile().getAvatar();
        return new HawkeyeAssignableGuestsInfo.Guest(swid, str, (avatar2 == null || (imageAvatar = avatar2.getImageAvatar()) == null) ? new MAAssetType.MAImageAsset(new MAImageAssetType.MAResourceImage(bs.e.avatar_placeholder, (Float) null, 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null) : new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(imageAvatar, (Integer) null, (Float) null, (MADrawableSpec) null, 14, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), a(input.getUserProfile()), true, HawkeyeAssignableGuestsInfo.c.OTHER, StringUtils.EMPTY);
    }
}
