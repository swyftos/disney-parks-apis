package com.disney.wdpro.hawkeye.domain.guest.mapper;

import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.hawkeye.domain.HawkeyeAssignableGuests;
import com.disney.wdpro.hawkeye.domain.HawkeyeAvatar;
import com.disney.wdpro.hawkeye.domain.HawkeyeGuest;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Profile;
import com.google.common.base.p;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest/mapper/m;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileDataEvent;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeAssignableGuests;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "input", "a", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileDataEvent;)Lcom/disney/wdpro/hawkeye/domain/HawkeyeAssignableGuests;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class m implements ModelMapper<ProfileManager.ProfileDataEvent, HawkeyeAssignableGuests> {

    @NotNull
    private final AuthenticationManager authenticationManager;

    public m(@NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.authenticationManager = authenticationManager;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public HawkeyeAssignableGuests map(@NotNull ProfileManager.ProfileDataEvent input) {
        HawkeyeAvatar hawkeyeAvatar;
        PersonName name;
        p lastName;
        PersonName name2;
        p firstName;
        Intrinsics.checkNotNullParameter(input, "input");
        Profile profile = (Profile) input.getPayload();
        String str = (profile == null || (name2 = profile.getName()) == null || (firstName = name2.getFirstName()) == null) ? null : (String) firstName.g("");
        Profile profile2 = (Profile) input.getPayload();
        String str2 = str + APCommerceConstants.BLANK_SPACE + ((profile2 == null || (name = profile2.getName()) == null || (lastName = name.getLastName()) == null) ? null : (String) lastName.g(""));
        String userSwid = this.authenticationManager.getUserSwid();
        String str3 = userSwid == null ? "" : userSwid;
        HawkeyeGuest.b bVar = HawkeyeGuest.b.PRIMARY;
        MAColorType.MAHexColor mAHexColor = new MAColorType.MAHexColor("153866");
        Avatar avatar = ((Profile) input.getPayload()).getAvatar();
        if (avatar != null) {
            String id = avatar.getId();
            if (id == null) {
                id = "";
            }
            String name3 = avatar.getName();
            String str4 = name3 != null ? name3 : "";
            String imageAvatar = avatar.getImageAvatar();
            hawkeyeAvatar = new HawkeyeAvatar(id, str4, imageAvatar != null ? new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(imageAvatar, (Integer) null, (Float) null, (MADrawableSpec) null, 14, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null) : new MAAssetType.MAImageAsset(new MAImageAssetType.MAResourceImage(ps.e.avatar_placeholder, (Float) null, 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null));
        } else {
            hawkeyeAvatar = null;
        }
        return new HawkeyeAssignableGuests(CollectionsKt.listOf(new HawkeyeGuest(str3, str2, bVar, mAHexColor, hawkeyeAvatar, CollectionsKt.emptyList())), null);
    }
}
