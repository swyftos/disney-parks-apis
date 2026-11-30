package com.disney.wdpro.recommender.core.repository;

import android.content.SharedPreferences;
import com.disney.wdpro.eservices_ui.commons.ui.model.ResortCardViewModel;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.manager.dashboard.helper.RecommenderHomeTileInfoHelper;
import com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi;
import com.disney.wdpro.recommender.services.model.GsonInterfaceAdapter;
import com.disney.wdpro.recommender.services.model.V1ItineraryResponse;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\u0012\u001a\u00020\u00112\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000f\u001a\u00020\r2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J=\u0010\u0016\u001a\u00020\u00112\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000f\u001a\u00020\r2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/recommender/core/repository/WDWRecommenderGetHomeTileRepositoryImpl;", "Lcom/disney/wdpro/recommender/core/repository/RecommenderGetHomeTileRepository;", "Lcom/disney/wdpro/recommender/core/manager/dashboard/helper/RecommenderHomeTileInfoHelper;", "homeTileInfoHelper", "Lcom/disney/wdpro/recommender/services/genie_vas/RecommenderGenieVASServiceApi;", "recommenderServiceApi", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Landroid/content/SharedPreferences;", "sharedPreferences", "<init>", "(Lcom/disney/wdpro/recommender/core/manager/dashboard/helper/RecommenderHomeTileInfoHelper;Lcom/disney/wdpro/recommender/services/genie_vas/RecommenderGenieVASServiceApi;Lcom/disney/wdpro/httpclient/authentication/f;Landroid/content/SharedPreferences;)V", "", "", "guestAffiliations", "getHomeTileDate", "regionIds", "Lcom/disney/wdpro/recommender/services/model/V1ItineraryResponse;", "callServiceAndSave", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;)Lcom/disney/wdpro/recommender/services/model/V1ItineraryResponse;", "", "maxCacheTimeout", "getHomeTile", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;I)Lcom/disney/wdpro/recommender/services/model/V1ItineraryResponse;", "Lcom/disney/wdpro/recommender/core/manager/dashboard/helper/RecommenderHomeTileInfoHelper;", "Lcom/disney/wdpro/recommender/services/genie_vas/RecommenderGenieVASServiceApi;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Landroid/content/SharedPreferences;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class WDWRecommenderGetHomeTileRepositoryImpl implements RecommenderGetHomeTileRepository {
    public static final int $stable = 8;

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final RecommenderHomeTileInfoHelper homeTileInfoHelper;

    @NotNull
    private final RecommenderGenieVASServiceApi recommenderServiceApi;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @Inject
    public WDWRecommenderGetHomeTileRepositoryImpl(@NotNull RecommenderHomeTileInfoHelper recommenderHomeTileInfoHelper, @NotNull RecommenderGenieVASServiceApi recommenderGenieVASServiceApi, @NotNull f fVar, @NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(recommenderHomeTileInfoHelper, "homeTileInfoHelper");
        Intrinsics.checkNotNullParameter(recommenderGenieVASServiceApi, "recommenderServiceApi");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.homeTileInfoHelper = recommenderHomeTileInfoHelper;
        this.recommenderServiceApi = recommenderGenieVASServiceApi;
        this.authenticationManager = fVar;
        this.sharedPreferences = sharedPreferences;
    }

    private final V1ItineraryResponse callServiceAndSave(List<String> guestAffiliations, String getHomeTileDate, List<String> regionIds) {
        V1ItineraryResponse v1ItineraryResponse = (V1ItineraryResponse) this.recommenderServiceApi.homeTile(guestAffiliations, getHomeTileDate, regionIds).c();
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid != null) {
            RecommenderHomeTileInfoHelper recommenderHomeTileInfoHelper = this.homeTileInfoHelper;
            Intrinsics.checkNotNull(v1ItineraryResponse);
            recommenderHomeTileInfoHelper.saveGetHomeTileResponseToSharedPreferences(v1ItineraryResponse, userSwid);
        }
        Intrinsics.checkNotNull(v1ItineraryResponse);
        return v1ItineraryResponse;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004c A[Catch: all -> 0x0041, TryCatch #0 {all -> 0x0041, blocks: (B:4:0x000b, B:6:0x0019, B:8:0x0024, B:10:0x003c, B:14:0x0047, B:13:0x0043, B:17:0x004c, B:18:0x0051), top: B:23:0x000b }] */
    @Override // com.disney.wdpro.recommender.core.repository.RecommenderGetHomeTileRepository
    @NotNull
    public V1ItineraryResponse getHomeTile(@NotNull List<String> guestAffiliations, @NotNull String getHomeTileDate, @Nullable List<String> regionIds, int maxCacheTimeout) {
        V1ItineraryResponse v1ItineraryResponseCallServiceAndSave;
        String string;
        Intrinsics.checkNotNullParameter(guestAffiliations, "guestAffiliations");
        Intrinsics.checkNotNullParameter(getHomeTileDate, "getHomeTileDate");
        synchronized (this) {
            try {
                if (!this.homeTileInfoHelper.useCachedResponse(maxCacheTimeout, this.authenticationManager.getUserSwid()) || (string = this.sharedPreferences.getString(RecommenderConstants.REC_GET_HOME_TILE_CACHE, null)) == null) {
                    v1ItineraryResponseCallServiceAndSave = callServiceAndSave(guestAffiliations, getHomeTileDate, regionIds);
                } else {
                    Gson gsonCreate = new GsonBuilder().registerTypeAdapter(ResortCardViewModel.class, new GsonInterfaceAdapter()).create();
                    v1ItineraryResponseCallServiceAndSave = (V1ItineraryResponse) (gsonCreate == null ? gsonCreate.fromJson(string, V1ItineraryResponse.class) : GsonInstrumentation.fromJson(gsonCreate, string, V1ItineraryResponse.class));
                    if (v1ItineraryResponseCallServiceAndSave == null) {
                        v1ItineraryResponseCallServiceAndSave = callServiceAndSave(guestAffiliations, getHomeTileDate, regionIds);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return v1ItineraryResponseCallServiceAndSave;
    }
}
