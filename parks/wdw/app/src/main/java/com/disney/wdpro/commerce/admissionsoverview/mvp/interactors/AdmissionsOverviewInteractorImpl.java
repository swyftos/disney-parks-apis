package com.disney.wdpro.commerce.admissionsoverview.mvp.interactors;

import com.disney.wdpro.commerce.admissionsoverview.AdmissionOverviewConfiguration;
import com.disney.wdpro.commerce.admissionsoverview.api.cms.AdmissionsOverviewRequestData;
import com.disney.wdpro.commerce.admissionsoverview.api.cms.AdmissionsOverviewResponse;
import com.disney.wdpro.commerce.admissionsoverview.api.cms.CMSApiClient;
import com.disney.wdpro.commerce.admissionsoverview.constants.AdmissionOverviewConstants;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\"\u0010\t\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\u000b\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0018\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u001e\u00100\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00103\u001a\u0002028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0016\u00107\u001a\u0004\u0018\u00010\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000e088VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/mvp/interactors/AdmissionsOverviewInteractorImpl;", "Lcom/disney/wdpro/commerce/admissionsoverview/mvp/interactors/AdmissionsOverviewInteractor;", "Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/CMSApiClient;", "cmsApiClient", "Lcom/disney/wdpro/commerce/admissionsoverview/AdmissionOverviewConfiguration;", "admissionOverviewConfiguration", "Lcom/disney/wdpro/service/business/UserApiClient;", "userApiClient", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/CMSApiClient;Lcom/disney/wdpro/commerce/admissionsoverview/AdmissionOverviewConfiguration;Lcom/disney/wdpro/service/business/UserApiClient;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/commons/x;)V", "", "screenResolution", "Lcom/disney/wdpro/commerce/admissionsoverview/mvp/interactors/AdmissionsOverviewInteractor$AdmissionsOverviewCallToActionResponseEvent;", "fetchData", "(Ljava/lang/String;)Lcom/disney/wdpro/commerce/admissionsoverview/mvp/interactors/AdmissionsOverviewInteractor$AdmissionsOverviewCallToActionResponseEvent;", "", "clearProducts", "()V", "Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/CMSApiClient;", "getCmsApiClient$admissions_overview_commerce_ui_release", "()Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/CMSApiClient;", "setCmsApiClient$admissions_overview_commerce_ui_release", "(Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/CMSApiClient;)V", "Lcom/disney/wdpro/commerce/admissionsoverview/AdmissionOverviewConfiguration;", "getAdmissionOverviewConfiguration$admissions_overview_commerce_ui_release", "()Lcom/disney/wdpro/commerce/admissionsoverview/AdmissionOverviewConfiguration;", "setAdmissionOverviewConfiguration$admissions_overview_commerce_ui_release", "(Lcom/disney/wdpro/commerce/admissionsoverview/AdmissionOverviewConfiguration;)V", "Lcom/disney/wdpro/service/business/UserApiClient;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAuthenticationManager$admissions_overview_commerce_ui_release", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "setAuthenticationManager$admissions_overview_commerce_ui_release", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "Lcom/disney/wdpro/commons/x;", "getTime$admissions_overview_commerce_ui_release", "()Lcom/disney/wdpro/commons/x;", "setTime$admissions_overview_commerce_ui_release", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/AdmissionsOverviewResponse;", "admissionsOverviewResponse", "Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/AdmissionsOverviewResponse;", "Ljava/util/EnumSet;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "affiliationResponse", "Ljava/util/EnumSet;", "", "isUserAuthenticated", "()Z", "getAffiliations$admissions_overview_commerce_ui_release", "()Ljava/lang/String;", "affiliations", "", "getUserAffiliationList", "()Ljava/util/List;", "userAffiliationList", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAdmissionsOverviewInteractorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdmissionsOverviewInteractorImpl.kt\ncom/disney/wdpro/commerce/admissionsoverview/mvp/interactors/AdmissionsOverviewInteractorImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,99:1\n1563#2:100\n1634#2,3:101\n*S KotlinDebug\n*F\n+ 1 AdmissionsOverviewInteractorImpl.kt\ncom/disney/wdpro/commerce/admissionsoverview/mvp/interactors/AdmissionsOverviewInteractorImpl\n*L\n91#1:100\n91#1:101,3\n*E\n"})
public final class AdmissionsOverviewInteractorImpl implements AdmissionsOverviewInteractor {

    @NotNull
    private AdmissionOverviewConfiguration admissionOverviewConfiguration;

    @Nullable
    private AdmissionsOverviewResponse admissionsOverviewResponse;

    @Nullable
    private EnumSet<Affiliations.Affiliation.AffiliationType> affiliationResponse;

    @NotNull
    private AuthenticationManager authenticationManager;

    @NotNull
    private CMSApiClient cmsApiClient;

    @NotNull
    private x time;

    @NotNull
    private final UserApiClient userApiClient;

    @Inject
    public AdmissionsOverviewInteractorImpl(@NotNull CMSApiClient cMSApiClient, @NotNull AdmissionOverviewConfiguration admissionOverviewConfiguration, @NotNull UserApiClient userApiClient, @NotNull AuthenticationManager authenticationManager, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(cMSApiClient, "cmsApiClient");
        Intrinsics.checkNotNullParameter(admissionOverviewConfiguration, "admissionOverviewConfiguration");
        Intrinsics.checkNotNullParameter(userApiClient, "userApiClient");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.cmsApiClient = cMSApiClient;
        this.admissionOverviewConfiguration = admissionOverviewConfiguration;
        this.userApiClient = userApiClient;
        this.authenticationManager = authenticationManager;
        this.time = xVar;
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.mvp.interactors.AdmissionsOverviewInteractor
    public void clearProducts() {
        this.admissionsOverviewResponse = null;
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.mvp.interactors.AdmissionsOverviewInteractor
    @NotNull
    public AdmissionsOverviewInteractor.AdmissionsOverviewCallToActionResponseEvent fetchData(@Nullable String screenResolution) {
        AdmissionsOverviewInteractor.AdmissionsOverviewCallToActionResponseEvent admissionsOverviewCallToActionResponseEvent = new AdmissionsOverviewInteractor.AdmissionsOverviewCallToActionResponseEvent();
        try {
            this.admissionsOverviewResponse = this.cmsApiClient.getAdmissionsOverviewResponse(AdmissionsOverviewRequestData.INSTANCE.builder().storeId(this.admissionOverviewConfiguration.getThemePark().getDisneyMobileStoreId()).screenResolutionId(screenResolution).affiliations(getAffiliations$admissions_overview_commerce_ui_release()).build());
            admissionsOverviewCallToActionResponseEvent.setResolution(screenResolution);
            admissionsOverviewCallToActionResponseEvent.setResult(this.admissionsOverviewResponse);
            return admissionsOverviewCallToActionResponseEvent;
        } catch (IOException e) {
            admissionsOverviewCallToActionResponseEvent.setException(e);
            return admissionsOverviewCallToActionResponseEvent;
        } catch (JsonParseException e2) {
            admissionsOverviewCallToActionResponseEvent.setException(e2);
            return admissionsOverviewCallToActionResponseEvent;
        } catch (Exception e3) {
            admissionsOverviewCallToActionResponseEvent.setException(e3);
            return admissionsOverviewCallToActionResponseEvent;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: getAdmissionOverviewConfiguration$admissions_overview_commerce_ui_release, reason: from getter */
    public final AdmissionOverviewConfiguration getAdmissionOverviewConfiguration() {
        return this.admissionOverviewConfiguration;
    }

    @Nullable
    public final String getAffiliations$admissions_overview_commerce_ui_release() {
        if (!this.authenticationManager.isUserAuthenticated()) {
            return AdmissionOverviewConstants.STD_GST;
        }
        UserApiClient userApiClient = this.userApiClient;
        String userSwid = this.authenticationManager.getUserSwid();
        Intrinsics.checkNotNull(userSwid);
        this.affiliationResponse = userApiClient.getAffiliationsSummaryCompact(userSwid);
        if (this.admissionOverviewConfiguration.getThemePark() == DisneyThemePark.WDW) {
            EnumSet<Affiliations.Affiliation.AffiliationType> enumSet = this.affiliationResponse;
            Intrinsics.checkNotNull(enumSet);
            Affiliations.Affiliation.AffiliationType affiliationType = Affiliations.Affiliation.AffiliationType.FL_RESIDENT;
            if (enumSet.contains(affiliationType)) {
                return affiliationType.toString();
            }
        }
        if (this.admissionOverviewConfiguration.getThemePark() != DisneyThemePark.DLR) {
            return AdmissionOverviewConstants.STD_GST;
        }
        EnumSet<Affiliations.Affiliation.AffiliationType> enumSet2 = this.affiliationResponse;
        Intrinsics.checkNotNull(enumSet2);
        Affiliations.Affiliation.AffiliationType affiliationType2 = Affiliations.Affiliation.AffiliationType.SOCAL_RESIDENT;
        return enumSet2.contains(affiliationType2) ? affiliationType2.toString() : AdmissionOverviewConstants.STD_GST;
    }

    @NotNull
    /* JADX INFO: renamed from: getAuthenticationManager$admissions_overview_commerce_ui_release, reason: from getter */
    public final AuthenticationManager getAuthenticationManager() {
        return this.authenticationManager;
    }

    @NotNull
    /* JADX INFO: renamed from: getCmsApiClient$admissions_overview_commerce_ui_release, reason: from getter */
    public final CMSApiClient getCmsApiClient() {
        return this.cmsApiClient;
    }

    @NotNull
    /* JADX INFO: renamed from: getTime$admissions_overview_commerce_ui_release, reason: from getter */
    public final x getTime() {
        return this.time;
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.mvp.interactors.AdmissionsOverviewInteractor
    @NotNull
    public List<String> getUserAffiliationList() {
        EnumSet<Affiliations.Affiliation.AffiliationType> enumSet;
        List<String> arrayList = new ArrayList<>();
        if (this.authenticationManager.isUserAuthenticated() && (enumSet = this.affiliationResponse) != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(enumSet, 10));
            Iterator<T> it = enumSet.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Affiliations.Affiliation.AffiliationType) it.next()).getValue());
            }
            arrayList = CollectionsKt.toMutableList(arrayList2);
        }
        arrayList.add(AdmissionOverviewConstants.STD_GST);
        return arrayList;
    }

    @Override // com.disney.wdpro.commerce.admissionsoverview.mvp.interactors.AdmissionsOverviewInteractor
    public boolean isUserAuthenticated() {
        return this.authenticationManager.isUserAuthenticated();
    }

    public final void setAdmissionOverviewConfiguration$admissions_overview_commerce_ui_release(@NotNull AdmissionOverviewConfiguration admissionOverviewConfiguration) {
        Intrinsics.checkNotNullParameter(admissionOverviewConfiguration, "<set-?>");
        this.admissionOverviewConfiguration = admissionOverviewConfiguration;
    }

    public final void setAuthenticationManager$admissions_overview_commerce_ui_release(@NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "<set-?>");
        this.authenticationManager = authenticationManager;
    }

    public final void setCmsApiClient$admissions_overview_commerce_ui_release(@NotNull CMSApiClient cMSApiClient) {
        Intrinsics.checkNotNullParameter(cMSApiClient, "<set-?>");
        this.cmsApiClient = cMSApiClient;
    }

    public final void setTime$admissions_overview_commerce_ui_release(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }
}
