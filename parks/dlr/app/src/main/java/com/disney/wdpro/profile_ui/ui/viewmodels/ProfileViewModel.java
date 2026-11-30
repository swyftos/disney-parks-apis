package com.disney.wdpro.profile_ui.ui.viewmodels;

import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.service.model.UserMinimumProfile;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006R\u0019\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/viewmodels/ProfileViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager;", "identityManager", "<init>", "(Lcom/disney/wdpro/profile_ui/identity/IdentityManager;)V", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager;", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/service/model/UserMinimumProfile;", "getUserMinimumProfile", "()Landroidx/lifecycle/m0;", "userMinimumProfile", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProfileViewModel extends r1 {

    @NotNull
    private final IdentityManager identityManager;

    public ProfileViewModel(@NotNull IdentityManager identityManager) {
        Intrinsics.checkNotNullParameter(identityManager, "identityManager");
        this.identityManager = identityManager;
    }

    @NotNull
    public final m0<UserMinimumProfile> getUserMinimumProfile() {
        return this.identityManager.getUserMinimumProfile();
    }
}
