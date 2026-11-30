package com.disney.wdpro.park;

import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.UserMinimumProfile;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/park/q6;", "Lcom/disney/wdpro/park/p6;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "<init>", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;)V", "Lcom/disney/wdpro/service/model/UserMinimumProfile;", "getUserMinimumProfile", "()Lcom/disney/wdpro/service/model/UserMinimumProfile;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class q6 implements p6 {
    public static final int $stable = 8;

    @NotNull
    private final ProfileManager profileManager;

    @Inject
    public q6(@NotNull ProfileManager profileManager) {
        Intrinsics.checkNotNullParameter(profileManager, "profileManager");
        this.profileManager = profileManager;
    }

    @Override // com.disney.wdpro.park.p6
    @Nullable
    public UserMinimumProfile getUserMinimumProfile() {
        com.google.common.base.p lastName;
        com.google.common.base.p firstName;
        try {
            Profile aggregatedProfile = this.profileManager.getAggregatedProfile();
            if (aggregatedProfile != null) {
                PersonName name = aggregatedProfile.getName();
                UserMinimumProfile.Builder builderAvatar = new UserMinimumProfile.Builder().avatar(aggregatedProfile.getAvatar());
                String str = (name == null || (firstName = name.getFirstName()) == null) ? null : (String) firstName.h();
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                UserMinimumProfile.Builder builderFirstName = builderAvatar.firstName(str);
                String str3 = (name == null || (lastName = name.getLastName()) == null) ? null : (String) lastName.h();
                if (str3 != null) {
                    str2 = str3;
                }
                return builderFirstName.lastName(str2).build();
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
