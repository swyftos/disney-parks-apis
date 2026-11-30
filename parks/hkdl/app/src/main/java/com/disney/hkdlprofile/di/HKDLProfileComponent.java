package com.disney.hkdlprofile.di;

import com.disney.hkdlprofile.HKDLProfileConfiguration;
import com.disney.hkdlprofile.domain.HKDLUseCaseManager;
import com.disney.hkdlprofile.network.ProfileApiService;
import com.disney.hkdlprofile.rahybrid.HKDLLoginPlugin;
import kotlin.Metadata;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/disney/hkdlprofile/di/HKDLProfileComponent;", "", "Lcom/disney/hkdlprofile/rahybrid/HKDLLoginPlugin;", "hkdlLoginPlugin", "", "inject", "(Lcom/disney/hkdlprofile/rahybrid/HKDLLoginPlugin;)V", "Lcom/disney/hkdlprofile/HKDLProfileConfiguration;", "hkdlProfileConfiguration", "()Lcom/disney/hkdlprofile/HKDLProfileConfiguration;", "Lcom/disney/hkdlprofile/network/ProfileApiService;", "hkdlProfileAPIService", "()Lcom/disney/hkdlprofile/network/ProfileApiService;", "Lcom/disney/hkdlprofile/domain/HKDLUseCaseManager;", "hkdlUseCaseManager", "()Lcom/disney/hkdlprofile/domain/HKDLUseCaseManager;", "Lqm/n;", "hkdlCrashHelper", "()Lqm/n;", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface HKDLProfileComponent {
    n hkdlCrashHelper();

    ProfileApiService hkdlProfileAPIService();

    HKDLProfileConfiguration hkdlProfileConfiguration();

    HKDLUseCaseManager hkdlUseCaseManager();

    void inject(HKDLLoginPlugin hkdlLoginPlugin);
}
