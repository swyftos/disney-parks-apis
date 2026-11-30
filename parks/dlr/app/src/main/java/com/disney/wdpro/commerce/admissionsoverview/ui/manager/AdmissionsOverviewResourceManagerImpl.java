package com.disney.wdpro.commerce.admissionsoverview.ui.manager;

import com.disney.wdpro.commerce.admissionsoverview.couchbase.AdmissionsOverviewGlobal;
import com.disney.wdpro.commerce.admissionsoverview.couchbase.AdmissionsOverviewGlobalRepository;
import com.disney.wdpro.dash.g;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/manager/AdmissionsOverviewResourceManagerImpl;", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/manager/AdmissionsOverviewResourceManager;", "repository", "Lcom/disney/wdpro/commerce/admissionsoverview/couchbase/AdmissionsOverviewGlobalRepository;", "<init>", "(Lcom/disney/wdpro/commerce/admissionsoverview/couchbase/AdmissionsOverviewGlobalRepository;)V", "getSignIn", "Lcom/disney/wdpro/commerce/admissionsoverview/couchbase/AdmissionsOverviewGlobal$SignIn;", "getLoadingTitle", "", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AdmissionsOverviewResourceManagerImpl implements AdmissionsOverviewResourceManager {

    @NotNull
    private final AdmissionsOverviewGlobalRepository repository;

    public AdmissionsOverviewResourceManagerImpl(@NotNull AdmissionsOverviewGlobalRepository admissionsOverviewGlobalRepository) {
        Intrinsics.checkNotNullParameter(admissionsOverviewGlobalRepository, "repository");
        this.repository = admissionsOverviewGlobalRepository;
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.ui.manager.AdmissionsOverviewResourceManager
    @NotNull
    public String getLoadingTitle() {
        AdmissionsOverviewGlobal admissionsOverviewGlobal;
        AdmissionsOverviewGlobal.Strings strings;
        AdmissionsOverviewGlobal.Hybrid hybrid;
        String loading;
        g<AdmissionsOverviewGlobal> admissionsOverviewGlobal2 = this.repository.getAdmissionsOverviewGlobal();
        return (admissionsOverviewGlobal2 == null || (admissionsOverviewGlobal = (AdmissionsOverviewGlobal) CollectionsKt.firstOrNull(admissionsOverviewGlobal2)) == null || (strings = admissionsOverviewGlobal.getStrings()) == null || (hybrid = strings.getHybrid()) == null || (loading = hybrid.getLoading()) == null) ? "" : loading;
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.ui.manager.AdmissionsOverviewResourceManager
    @Nullable
    public AdmissionsOverviewGlobal.SignIn getSignIn() {
        AdmissionsOverviewGlobal admissionsOverviewGlobal;
        AdmissionsOverviewGlobal.Strings strings;
        AdmissionsOverviewGlobal.AdmissionOverview admissionOverview;
        g<AdmissionsOverviewGlobal> admissionsOverviewGlobal2 = this.repository.getAdmissionsOverviewGlobal();
        if (admissionsOverviewGlobal2 == null || (admissionsOverviewGlobal = (AdmissionsOverviewGlobal) CollectionsKt.firstOrNull(admissionsOverviewGlobal2)) == null || (strings = admissionsOverviewGlobal.getStrings()) == null || (admissionOverview = strings.getAdmissionOverview()) == null) {
            return null;
        }
        return admissionOverview.getSignIn();
    }
}
