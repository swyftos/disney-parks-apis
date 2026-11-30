package com.disney.wdpro.commerce.admissionsoverview.mvp.interactors;

import com.disney.wdpro.commerce.admissionsoverview.api.cms.AdmissionsOverviewResponse;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u000fJ\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H&R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u001a\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/mvp/interactors/AdmissionsOverviewInteractor;", "", "fetchData", "Lcom/disney/wdpro/commerce/admissionsoverview/mvp/interactors/AdmissionsOverviewInteractor$AdmissionsOverviewCallToActionResponseEvent;", "screenResolution", "", "clearProducts", "", "isUserAuthenticated", "", "()Z", "userAffiliationList", "", "getUserAffiliationList", "()Ljava/util/List;", "AdmissionsOverviewCallToActionResponseEvent", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AdmissionsOverviewInteractor {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/mvp/interactors/AdmissionsOverviewInteractor$AdmissionsOverviewCallToActionResponseEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/AdmissionsOverviewResponse;", "<init>", "()V", "", "resolution", "Ljava/lang/String;", "getResolution", "()Ljava/lang/String;", "setResolution", "(Ljava/lang/String;)V", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AdmissionsOverviewCallToActionResponseEvent extends t<AdmissionsOverviewResponse> {

        @Nullable
        private String resolution;

        @Nullable
        public final String getResolution() {
            return this.resolution;
        }

        public final void setResolution(@Nullable String str) {
            this.resolution = str;
        }
    }

    void clearProducts();

    @UIEvent
    @NotNull
    AdmissionsOverviewCallToActionResponseEvent fetchData(@Nullable String screenResolution);

    @NotNull
    List<String> getUserAffiliationList();

    boolean isUserAuthenticated();
}
