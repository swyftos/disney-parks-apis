package com.disney.wdpro.eservices_ui.olci.data.datasource.local.profile;

import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.Profile;
import javax.inject.Inject;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\f\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\r\u001a\u00020\u000bH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/profile/ProfileLocalDataSourceImpl;", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/profile/ProfileLocalDataSource;", "<init>", "()V", "profile", "Lcom/disney/wdpro/service/model/Profile;", "address", "Lcom/disney/wdpro/service/model/Address;", "fetchProfile", "fetchBillingAddress", "saveProfile", "", "saveAddress", "clearDataSource", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProfileLocalDataSourceImpl implements ProfileLocalDataSource {
    public static final int $stable = 8;

    @Nullable
    private Address address;

    @Nullable
    private Profile profile;

    @Inject
    public ProfileLocalDataSourceImpl() {
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.profile.ProfileLocalDataSource
    public void clearDataSource() {
        this.profile = null;
        this.address = null;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.profile.ProfileLocalDataSource
    @Nullable
    /* JADX INFO: renamed from: fetchBillingAddress, reason: from getter */
    public Address getAddress() {
        return this.address;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.profile.ProfileLocalDataSource
    @Nullable
    /* JADX INFO: renamed from: fetchProfile, reason: from getter */
    public Profile getProfile() {
        return this.profile;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.profile.ProfileLocalDataSource
    public void saveAddress(@Nullable Address address) {
        this.address = address;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.datasource.local.profile.ProfileLocalDataSource
    public void saveProfile(@Nullable Profile profile) {
        this.profile = profile;
    }
}
