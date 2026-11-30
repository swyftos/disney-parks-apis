package com.disney.wdpro.commerce.admissionsoverview.di;

import android.content.Context;
import com.disney.wdpro.commerce.admissionsoverview.AdmissionOverviewConfiguration;
import com.disney.wdpro.commerce.admissionsoverview.AdmissionsOverviewLocalContext;
import com.disney.wdpro.commerce.admissionsoverview.api.cms.CMSApiClient;
import com.disney.wdpro.commerce.admissionsoverview.api.cms.CMSApiClientImpl;
import com.disney.wdpro.commerce.admissionsoverview.couchbase.AdmissionsOverviewGlobalRepository;
import com.disney.wdpro.commerce.admissionsoverview.couchbase.CBAdmissionsOverviewGlobalDAO;
import com.disney.wdpro.commerce.admissionsoverview.mvp.interactors.AdmissionsOverviewInteractor;
import com.disney.wdpro.commerce.admissionsoverview.mvp.interactors.AdmissionsOverviewInteractorImpl;
import com.disney.wdpro.commerce.admissionsoverview.ui.manager.AdmissionsOverviewResourceManager;
import com.disney.wdpro.commerce.admissionsoverview.ui.manager.AdmissionsOverviewResourceManagerImpl;
import com.disney.wdpro.commerce.admissionsoverview.ui.util.provider.BaseAffiliationAuthenticationResourceProvider;
import com.disney.wdpro.commerce.admissionsoverview.utils.provider.AffiliationAuthenticationResourceProvider;
import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.google.gson.Gson;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001e\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010#\u001a\u00020\"2\b\b\u0001\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020\"H\u0007¢\u0006\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/di/AdmissionsOverviewUIModule;", "", "<init>", "()V", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "proxyFactory", "Lcom/disney/wdpro/commerce/admissionsoverview/mvp/interactors/AdmissionsOverviewInteractorImpl;", "admissionsOverviewInteractor", "Lcom/disney/wdpro/commerce/admissionsoverview/mvp/interactors/AdmissionsOverviewInteractor;", "provideAdmissionsOverviewInteractor", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/commerce/admissionsoverview/mvp/interactors/AdmissionsOverviewInteractorImpl;)Lcom/disney/wdpro/commerce/admissionsoverview/mvp/interactors/AdmissionsOverviewInteractor;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/manager/AdmissionsOverviewResourceManager;", "admissionsOverviewResourceManager", "Lcom/disney/wdpro/commerce/admissionsoverview/utils/provider/AffiliationAuthenticationResourceProvider;", "provideAdmissionsOverviewResourceProvider", "(Landroid/content/Context;Lcom/disney/wdpro/commerce/admissionsoverview/ui/manager/AdmissionsOverviewResourceManager;)Lcom/disney/wdpro/commerce/admissionsoverview/utils/provider/AffiliationAuthenticationResourceProvider;", "Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/CMSApiClientImpl;", "cmsApiClient", "Lcom/disney/wdpro/commerce/admissionsoverview/AdmissionOverviewConfiguration;", "specialEventCommerceConfiguration", "Lcom/disney/wdpro/commerce/admissionsoverview/AdmissionsOverviewLocalContext;", "admissionsOverviewLocalContext", "Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/CMSApiClient;", "provideCMSApiClient", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/CMSApiClientImpl;Lcom/disney/wdpro/commerce/admissionsoverview/AdmissionOverviewConfiguration;Lcom/disney/wdpro/commerce/admissionsoverview/AdmissionsOverviewLocalContext;)Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/CMSApiClient;", "apCommerceConfiguration", "Lcom/google/gson/Gson;", "gson", "provideAdmissionsOverviewLocalContext", "(Landroid/content/Context;Lcom/disney/wdpro/commerce/admissionsoverview/AdmissionOverviewConfiguration;Lcom/google/gson/Gson;)Lcom/disney/wdpro/commerce/admissionsoverview/AdmissionsOverviewLocalContext;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/commerce/admissionsoverview/couchbase/AdmissionsOverviewGlobalRepository;", "provideAdmissionsOverviewGlobalRepository", "(Lcom/disney/wdpro/dash/couchbase/w;)Lcom/disney/wdpro/commerce/admissionsoverview/couchbase/AdmissionsOverviewGlobalRepository;", "repository", "provideAdmissionsOverviewResourceManager", "(Lcom/disney/wdpro/commerce/admissionsoverview/couchbase/AdmissionsOverviewGlobalRepository;)Lcom/disney/wdpro/commerce/admissionsoverview/ui/manager/AdmissionsOverviewResourceManager;", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AdmissionsOverviewUIModule {
    @Singleton
    @NotNull
    public final AdmissionsOverviewGlobalRepository provideAdmissionsOverviewGlobalRepository(@Named("finderDB") @NotNull w database) {
        Intrinsics.checkNotNullParameter(database, "database");
        i iVarF = database.F(i.a.COMMERCE);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        return new CBAdmissionsOverviewGlobalDAO(database, iVarF);
    }

    @Singleton
    @NotNull
    public final AdmissionsOverviewInteractor provideAdmissionsOverviewInteractor(@NotNull ProxyFactory proxyFactory, @NotNull AdmissionsOverviewInteractorImpl admissionsOverviewInteractor) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(admissionsOverviewInteractor, "admissionsOverviewInteractor");
        Object objCreateProxy = proxyFactory.createProxy(admissionsOverviewInteractor);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (AdmissionsOverviewInteractor) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final AdmissionsOverviewLocalContext provideAdmissionsOverviewLocalContext(@NotNull Context context, @NotNull AdmissionOverviewConfiguration apCommerceConfiguration, @NotNull Gson gson) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(apCommerceConfiguration, "apCommerceConfiguration");
        Intrinsics.checkNotNullParameter(gson, "gson");
        return new AdmissionsOverviewLocalContext(context, gson);
    }

    @Singleton
    @NotNull
    public final AdmissionsOverviewResourceManager provideAdmissionsOverviewResourceManager(@NotNull AdmissionsOverviewGlobalRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        return new AdmissionsOverviewResourceManagerImpl(repository);
    }

    @Singleton
    @NotNull
    public final AffiliationAuthenticationResourceProvider provideAdmissionsOverviewResourceProvider(@NotNull Context context, @NotNull AdmissionsOverviewResourceManager admissionsOverviewResourceManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(admissionsOverviewResourceManager, "admissionsOverviewResourceManager");
        return new BaseAffiliationAuthenticationResourceProvider(context, admissionsOverviewResourceManager);
    }

    @NotNull
    public final CMSApiClient provideCMSApiClient(@NotNull ProxyFactory proxyFactory, @NotNull CMSApiClientImpl cmsApiClient, @NotNull AdmissionOverviewConfiguration specialEventCommerceConfiguration, @NotNull AdmissionsOverviewLocalContext admissionsOverviewLocalContext) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(cmsApiClient, "cmsApiClient");
        Intrinsics.checkNotNullParameter(specialEventCommerceConfiguration, "specialEventCommerceConfiguration");
        Intrinsics.checkNotNullParameter(admissionsOverviewLocalContext, "admissionsOverviewLocalContext");
        Object objCreateProxy = proxyFactory.createProxy(cmsApiClient);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (CMSApiClient) objCreateProxy;
    }
}
