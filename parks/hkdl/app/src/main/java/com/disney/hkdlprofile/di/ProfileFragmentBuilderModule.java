package com.disney.hkdlprofile.di;

import com.disney.hkdlprofile.common.HKDLBaseFragment;
import com.disney.hkdlprofile.login.views.LoginFragment;
import com.disney.hkdlprofile.profile.views.ProfileViewQrCodeFragment;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'J\b\u0010\b\u001a\u00020\tH'¨\u0006\n"}, d2 = {"Lcom/disney/hkdlprofile/di/ProfileFragmentBuilderModule;", "", "<init>", "()V", "contributesLoginFragment", "Lcom/disney/hkdlprofile/login/views/LoginFragment;", "contributesHKDLBaseFragment", "Lcom/disney/hkdlprofile/common/HKDLBaseFragment;", "contributesProfileViewQrCodeFragment", "Lcom/disney/hkdlprofile/profile/views/ProfileViewQrCodeFragment;", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ProfileFragmentBuilderModule {
    public abstract HKDLBaseFragment contributesHKDLBaseFragment();

    public abstract LoginFragment contributesLoginFragment();

    public abstract ProfileViewQrCodeFragment contributesProfileViewQrCodeFragment();
}
