package com.disney.wdpro.android.mdx.application.di;

import android.app.Activity;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.facilityui.activities.CuratedMapActivity;
import com.disney.wdpro.ma.assets.adapter.MAAssetDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDynamicDataDAO;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCouchbaseChannel;
import com.disney.wdpro.ma.orion.cms.dynamicdata.di.OrionDatabase;
import com.disney.wdpro.ma.orion.domain.repositories.recommender.OrionMapData;
import com.disney.wdpro.ma.orion.domain.repositories.recommender.OrionRecommenderMapProvider;
import com.disney.wdpro.ma.orion.domain.repositories.virtual_queue.OrionVQCustomContentProvider;
import com.disney.wdpro.ma.orion.services.environment.OrionEnvironment;
import com.disney.wdpro.ma.orion.ui.pam.fragments.OrionMapNavigator;
import com.disney.wdpro.ma.orion.ui.review.common.commerce.OrionCommerceConfiguration;
import com.disney.wdpro.ma.support.core.serialization.MASealedClassTypeAdapter;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeListener;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import com.disney.wdpro.recommender.core.di.RecommenderMapDetailsProvider;
import com.disney.wdpro.recommender.domain.OrionMapDataToMapDataResultMapper;
import com.disney.wdpro.recommender.domain.OrionRecommenderMapProviderImpl;
import com.disney.wdpro.virtualqueue.core.interfaces.VirtualQueueContentProvider;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.util.Set;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0015¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001e\u001a\u00020\u001d2\b\b\u0001\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020$H\u0007¢\u0006\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/disney/wdpro/android/mdx/application/di/nc;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcom/disney/wdpro/ma/orion/ui/review/common/commerce/OrionCommerceConfiguration;", "b", "()Lcom/disney/wdpro/ma/orion/ui/review/common/commerce/OrionCommerceConfiguration;", "Lcom/disney/wdpro/android/mdx/application/settings/e;", "environment", "Lcom/disney/wdpro/ma/orion/services/environment/OrionEnvironment;", "f", "(Lcom/disney/wdpro/android/mdx/application/settings/e;)Lcom/disney/wdpro/ma/orion/services/environment/OrionEnvironment;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCouchbaseChannel;", "c", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCouchbaseChannel;", "Lcom/disney/wdpro/dash/couchbase/m;", "dbManager", "Lcom/disney/wdpro/dash/couchbase/w;", "i", "(Lcom/disney/wdpro/dash/couchbase/m;)Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueContentProvider;", "vqContentProvider", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/domain/repositories/virtual_queue/OrionVQCustomContentProvider;", "h", "(Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueContentProvider;Lcom/disney/wdpro/analytics/o;)Lcom/disney/wdpro/ma/orion/domain/repositories/virtual_queue/OrionVQCustomContentProvider;", "database", "channel", C4Constants.LogDomain.DEFAULT, "j", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCouchbaseChannel;Lcom/disney/wdpro/analytics/o;)Ljava/lang/String;", "Lcom/disney/wdpro/recommender/core/di/RecommenderMapDetailsProvider;", "recommenderMapProvider", "Lcom/disney/wdpro/recommender/domain/OrionMapDataToMapDataResultMapper;", "mapDataResultMapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionRecommenderMapProvider;", "g", "(Lcom/disney/wdpro/recommender/core/di/RecommenderMapDetailsProvider;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/recommender/domain/OrionMapDataToMapDataResultMapper;)Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionRecommenderMapProvider;", "orionRecommenderMapProvider", "Lcom/disney/wdpro/ma/orion/ui/pam/fragments/OrionMapNavigator;", "d", "(Lcom/disney/wdpro/ma/orion/domain/repositories/recommender/OrionRecommenderMapProvider;)Lcom/disney/wdpro/ma/orion/ui/pam/fragments/OrionMapNavigator;", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class nc {

    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/disney/wdpro/android/mdx/application/di/nc$a", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a extends MagicAccessDynamicDataChangeNotifier<OrionCMSDocument> {
        a(Set<? extends MagicAccessDynamicDataChangeListener<OrionCMSDocument>> set) {
            super(set);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(OrionRecommenderMapProvider orionRecommenderMapProvider, Activity activity, OrionMapData orionMapData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(orionMapData, "mapData");
        orionRecommenderMapProvider.updateRecommenderMapFromOrion(orionMapData);
        activity.startActivity(CuratedMapActivity.a.c(CuratedMapActivity.Companion, activity, C4Constants.LogDomain.DEFAULT, "RecommenderMap", (com.disney.wdpro.aligator.d) null, 8, (Object) null));
    }

    @NotNull
    public final OrionCommerceConfiguration b() {
        return new OrionCommerceConfiguration("wdw_mobile");
    }

    @NotNull
    public final OrionCouchbaseChannel c() {
        return OrionCouchbaseChannel.ORION_WDW;
    }

    @Singleton
    @NotNull
    public final OrionMapNavigator d(@NotNull final OrionRecommenderMapProvider orionRecommenderMapProvider) {
        Intrinsics.checkNotNullParameter(orionRecommenderMapProvider, "orionRecommenderMapProvider");
        return new OrionMapNavigator() { // from class: com.disney.wdpro.android.mdx.application.di.mc
            public final void launchMap(Activity activity, OrionMapData orionMapData) {
                nc.e(orionRecommenderMapProvider, activity, orionMapData);
            }
        };
    }

    @Singleton
    @NotNull
    public final OrionEnvironment f(@NotNull com.disney.wdpro.android.mdx.application.settings.e environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        return environment;
    }

    @Singleton
    @NotNull
    public final OrionRecommenderMapProvider g(@NotNull RecommenderMapDetailsProvider recommenderMapProvider, @NotNull com.disney.wdpro.analytics.o crashHelper, @NotNull OrionMapDataToMapDataResultMapper mapDataResultMapper) {
        Intrinsics.checkNotNullParameter(recommenderMapProvider, "recommenderMapProvider");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(mapDataResultMapper, "mapDataResultMapper");
        return new OrionRecommenderMapProviderImpl(recommenderMapProvider, crashHelper, mapDataResultMapper);
    }

    @Singleton
    @NotNull
    public final OrionVQCustomContentProvider h(@NotNull VirtualQueueContentProvider vqContentProvider, @NotNull com.disney.wdpro.analytics.o crashHelper) {
        Intrinsics.checkNotNullParameter(vqContentProvider, "vqContentProvider");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        return new com.disney.wdpro.android.mdx.orion.a(vqContentProvider, crashHelper);
    }

    @Singleton
    @OrionDatabase
    @NotNull
    protected com.disney.wdpro.dash.couchbase.w i(@NotNull com.disney.wdpro.dash.couchbase.m dbManager) {
        Intrinsics.checkNotNullParameter(dbManager, "dbManager");
        com.disney.wdpro.dash.couchbase.w wVarE = dbManager.e("finder.82610");
        Intrinsics.checkNotNullExpressionValue(wVarE, "getDatabase(...)");
        return wVarE;
    }

    @Named("LocalizedTodayLabel")
    @NotNull
    public final String j(@OrionDatabase @NotNull com.disney.wdpro.dash.couchbase.w database, @NotNull OrionCouchbaseChannel channel, @NotNull com.disney.wdpro.analytics.o crashHelper) {
        CommonContent common;
        String operationalDateToday;
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Gson gsonCreate = new GsonBuilder().registerTypeAdapter(MAAssetDocument.MACouchbaseAsset.class, new MASealedClassTypeAdapter("assetType", Reflection.getOrCreateKotlinClass(MAAssetDocument.MACouchbaseAsset.class))).create();
        a aVar = new a(SetsKt.emptySet());
        Intrinsics.checkNotNull(gsonCreate);
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) new OrionCMSDynamicDataDAO(database, channel, crashHelper, gsonCreate, aVar, "orion-android", OrionCMSDocument.class).getDocument();
        return (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null || (operationalDateToday = common.getOperationalDateToday()) == null) ? "Today" : operationalDateToday;
    }
}
