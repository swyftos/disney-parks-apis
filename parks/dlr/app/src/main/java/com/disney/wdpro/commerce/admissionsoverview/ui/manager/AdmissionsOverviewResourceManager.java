package com.disney.wdpro.commerce.admissionsoverview.ui.manager;

import com.disney.wdpro.commerce.admissionsoverview.couchbase.AdmissionsOverviewGlobal;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/manager/AdmissionsOverviewResourceManager;", "", "getSignIn", "Lcom/disney/wdpro/commerce/admissionsoverview/couchbase/AdmissionsOverviewGlobal$SignIn;", "getLoadingTitle", "", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AdmissionsOverviewResourceManager {
    @NotNull
    String getLoadingTitle();

    @Nullable
    AdmissionsOverviewGlobal.SignIn getSignIn();
}
