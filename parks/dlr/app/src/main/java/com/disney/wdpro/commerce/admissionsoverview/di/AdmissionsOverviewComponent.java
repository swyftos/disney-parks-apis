package com.disney.wdpro.commerce.admissionsoverview.di;

import com.disney.wdpro.commerce.admissionsoverview.mvp.presenters.AdmissionsOverviewPresenter;
import com.disney.wdpro.commerce.admissionsoverview.ui.activities.AdmissionsOverviewActivity;
import com.disney.wdpro.commerce.admissionsoverview.ui.fragments.AdmissionsOverviewFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/di/AdmissionsOverviewComponent;", "", "inject", "", "admissionsOverviewFragment", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/fragments/AdmissionsOverviewFragment;", "admissionsOverviewPresenter", "Lcom/disney/wdpro/commerce/admissionsoverview/mvp/presenters/AdmissionsOverviewPresenter;", "baseAdmissionsOverviewActivity", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/activities/AdmissionsOverviewActivity;", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AdmissionsOverviewComponent {
    void inject(@NotNull AdmissionsOverviewPresenter admissionsOverviewPresenter);

    void inject(@NotNull AdmissionsOverviewActivity baseAdmissionsOverviewActivity);

    void inject(@NotNull AdmissionsOverviewFragment admissionsOverviewFragment);
}
