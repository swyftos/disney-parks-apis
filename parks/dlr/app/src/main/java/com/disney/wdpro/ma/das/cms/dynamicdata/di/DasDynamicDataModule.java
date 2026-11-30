package com.disney.wdpro.ma.das.cms.dynamicdata.di;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.assets.adapter.MAAssetDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDynamicDataDAO;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasDetailMainDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasDetailMainDynamicDataDAO;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasMockCMSDynamicDataDao;
import com.disney.wdpro.ma.das.cms.dynamicdata.FdsConfigDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.FdsConfigDynamicDataDAO;
import com.disney.wdpro.ma.das.cms.dynamicdata.FdsMockConfigDynamicDataDao;
import com.disney.wdpro.ma.das.cms.dynamicdata.dashboard.DasDashboardCardContentRepository;
import com.disney.wdpro.ma.das.cms.dynamicdata.dashboard.DasDashboardCardContentRepositoryImpl;
import com.disney.wdpro.ma.support.core.serialization.MASealedClassTypeAdapter;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\n\u0010\bJe\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u001b2\b\b\u0001\u0010\f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\u000f\u001a\u00020\u00042\b\b\u0001\u0010\u0011\u001a\u00020\u00102\b\b\u0001\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0001\u0010\u0017\u001a\u00020\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJI\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001b2\b\b\u0001\u0010\u0011\u001a\u00020\u00102\b\b\u0001\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0001\u0010\u0017\u001a\u00020\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0018H\u0007¢\u0006\u0004\b\u001f\u0010 Je\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u001b2\b\b\u0001\u0010!\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\u000f\u001a\u00020\u00042\b\b\u0001\u0010\u0011\u001a\u00020\u00102\b\b\u0001\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0001\u0010\u0017\u001a\u00020\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\"0\u0018H\u0007¢\u0006\u0004\b#\u0010\u001dJ\u0017\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/di/DasDynamicDataModule;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "Landroid/content/SharedPreferences;", "preferences", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "provideMockCMSEnabled$ma_das_cms_release", "(Landroid/content/SharedPreferences;)Z", "provideMockCMSEnabled", "provideMockConfigEnabled$ma_das_cms_release", "provideMockConfigEnabled", "mockCMSEnabled", "Landroid/content/Context;", "context", "sharedPreferences", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "Lcom/disney/wdpro/analytics/o;", "crashHelper", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "documentIdSlug", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasCMSDocument;", "dynamicDataChangeNotifier", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "provideCMSDynamicData", "(ZLandroid/content/Context;Landroid/content/SharedPreferences;Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;Lcom/disney/wdpro/analytics/o;Ljava/lang/String;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;)Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasDetailMainDocument;", "provideDetailMainDynamicData", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;Lcom/disney/wdpro/analytics/o;Ljava/lang/String;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;)Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "mockConfigEnabled", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/FdsConfigDocument;", "provideConfigDynamicData", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/dashboard/DasDashboardCardContentRepositoryImpl;", "impl", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/dashboard/DasDashboardCardContentRepository;", "provideDashboardCardContentRepository", "(Lcom/disney/wdpro/ma/das/cms/dynamicdata/dashboard/DasDashboardCardContentRepositoryImpl;)Lcom/disney/wdpro/ma/das/cms/dynamicdata/dashboard/DasDashboardCardContentRepository;", "Companion", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasDynamicDataModule {

    @NotNull
    public static final String MOCK_CMS_ENABLED = "MOCK_CMS_ENABLED";

    @NotNull
    public static final String MOCK_CMS_ENABLED_KEY = "mock_cms_data_enabled";

    @NotNull
    public static final String MOCK_CONFIG_ENABLED = "MOCK_CONFIG_ENABLED";

    @NotNull
    public static final String MOCK_CONFIG_ENABLED_KEY = "mock_config_enabled";

    @Singleton
    @NotNull
    public final MagicAccessDynamicData<DasCMSDocument> provideCMSDynamicData(@Named(MOCK_CMS_ENABLED) boolean mockCMSEnabled, @NotNull Context context, @DasSharedPreferences @NotNull SharedPreferences sharedPreferences, @DasDatabase @NotNull w database, @DasCmsChannel @NotNull i channel, @NotNull o crashHelper, @DasCMSDocumentIdSlug @NotNull String documentIdSlug, @NotNull MagicAccessDynamicDataChangeNotifier<DasCMSDocument> dynamicDataChangeNotifier) {
        MagicAccessDynamicData<DasCMSDocument> dasCMSDynamicDataDAO;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(documentIdSlug, "documentIdSlug");
        Intrinsics.checkNotNullParameter(dynamicDataChangeNotifier, "dynamicDataChangeNotifier");
        Gson gsonCreate = new GsonBuilder().registerTypeAdapter(MAAssetDocument.MACouchbaseAsset.class, new MASealedClassTypeAdapter("assetType", Reflection.getOrCreateKotlinClass(MAAssetDocument.MACouchbaseAsset.class))).create();
        if (mockCMSEnabled) {
            Intrinsics.checkNotNull(gsonCreate);
            dasCMSDynamicDataDAO = new DasMockCMSDynamicDataDao(context, sharedPreferences, dynamicDataChangeNotifier, gsonCreate);
        } else {
            Intrinsics.checkNotNull(gsonCreate);
            dasCMSDynamicDataDAO = new DasCMSDynamicDataDAO(database, channel, crashHelper, gsonCreate, dynamicDataChangeNotifier, documentIdSlug);
        }
        dasCMSDynamicDataDAO.refreshDocument();
        return dasCMSDynamicDataDAO;
    }

    @Singleton
    @NotNull
    public final MagicAccessDynamicData<FdsConfigDocument> provideConfigDynamicData(@Named(MOCK_CONFIG_ENABLED) boolean mockConfigEnabled, @NotNull Context context, @DasSharedPreferences @NotNull SharedPreferences sharedPreferences, @DasDatabase @NotNull w database, @DasCmsChannel @NotNull i channel, @NotNull o crashHelper, @FdsConfigDocumentIdSlug @NotNull String documentIdSlug, @NotNull MagicAccessDynamicDataChangeNotifier<FdsConfigDocument> dynamicDataChangeNotifier) {
        MagicAccessDynamicData<FdsConfigDocument> fdsConfigDynamicDataDAO;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(documentIdSlug, "documentIdSlug");
        Intrinsics.checkNotNullParameter(dynamicDataChangeNotifier, "dynamicDataChangeNotifier");
        Gson gsonCreate = new GsonBuilder().registerTypeAdapter(MAAssetDocument.MACouchbaseAsset.class, new MASealedClassTypeAdapter("assetType", Reflection.getOrCreateKotlinClass(MAAssetDocument.MACouchbaseAsset.class))).create();
        if (mockConfigEnabled) {
            Intrinsics.checkNotNull(gsonCreate);
            fdsConfigDynamicDataDAO = new FdsMockConfigDynamicDataDao(context, sharedPreferences, dynamicDataChangeNotifier, gsonCreate);
        } else {
            Intrinsics.checkNotNull(gsonCreate);
            fdsConfigDynamicDataDAO = new FdsConfigDynamicDataDAO(database, channel, crashHelper, gsonCreate, dynamicDataChangeNotifier, documentIdSlug);
        }
        fdsConfigDynamicDataDAO.refreshDocument();
        return fdsConfigDynamicDataDAO;
    }

    @Singleton
    @NotNull
    public final DasDashboardCardContentRepository provideDashboardCardContentRepository(@NotNull DasDashboardCardContentRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @Singleton
    @NotNull
    public final MagicAccessDynamicData<DasDetailMainDocument> provideDetailMainDynamicData(@DasDatabase @NotNull w database, @DasCmsChannel @NotNull i channel, @NotNull o crashHelper, @DasDetailMainDocumentIdSlug @NotNull String documentIdSlug, @NotNull MagicAccessDynamicDataChangeNotifier<DasDetailMainDocument> dynamicDataChangeNotifier) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(documentIdSlug, "documentIdSlug");
        Intrinsics.checkNotNullParameter(dynamicDataChangeNotifier, "dynamicDataChangeNotifier");
        Gson gsonCreate = new GsonBuilder().registerTypeAdapter(MAAssetDocument.MACouchbaseAsset.class, new MASealedClassTypeAdapter("assetType", Reflection.getOrCreateKotlinClass(MAAssetDocument.MACouchbaseAsset.class))).create();
        Intrinsics.checkNotNull(gsonCreate);
        DasDetailMainDynamicDataDAO dasDetailMainDynamicDataDAO = new DasDetailMainDynamicDataDAO(database, channel, crashHelper, gsonCreate, dynamicDataChangeNotifier, documentIdSlug);
        dasDetailMainDynamicDataDAO.refreshDocument();
        return dasDetailMainDynamicDataDAO;
    }

    @Named(MOCK_CMS_ENABLED)
    public final boolean provideMockCMSEnabled$ma_das_cms_release(@DasSharedPreferences @NotNull SharedPreferences preferences) {
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        return preferences.contains(MOCK_CMS_ENABLED_KEY) && preferences.getBoolean(MOCK_CMS_ENABLED_KEY, false);
    }

    @Named(MOCK_CONFIG_ENABLED)
    public final boolean provideMockConfigEnabled$ma_das_cms_release(@DasSharedPreferences @NotNull SharedPreferences preferences) {
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        return preferences.contains(MOCK_CONFIG_ENABLED_KEY) && preferences.getBoolean(MOCK_CONFIG_ENABLED_KEY, false);
    }
}
