package com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.data_access;

import android.content.Context;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.DataAccess;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.DefaultSharedPrefsInfoVersionEnforcer;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.SharedPrefs;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.SharedPrefsInfo;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.SharedPrefsInfoVersionEnforcer;
import com.disney.wdpro.locationservices.location_regions.data.storage.common.model.SourceData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.default_remote_config.default_config_generator.DefaultRemoteConfigGeneratorData;
import com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.model.ClientConfigData;
import com.google.gson.Gson;
import java.lang.ref.WeakReference;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u00032\u00020\u0005:\u0001 B'\b\u0007\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0016J\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0096@¢\u0006\u0002\u0010\u0014J\u001a\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010\u0016\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0016J-\u0010\u0017\u001a\u00020\u0010\"\n\b\u0000\u0010\u0018*\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u000e\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00180\u001dH\u0096\u0001J%\u0010\u001e\u001a\u00020\u001f\"\n\b\u0000\u0010\u0018*\u0004\u0018\u00010\u00192\u000e\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00180\u001dH\u0096\u0001R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/data_access/RemoteConfigSharedPrefs;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/SharedPrefs;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/model/ClientConfigData;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/DataAccess;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/data_access/RemoteConfigQuery;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/SharedPrefsInfoVersionEnforcer;", "appContext", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "gson", "Lcom/google/gson/Gson;", "defaultConfigGenerator", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/default_remote_config/default_config_generator/DefaultRemoteConfigGeneratorData;", "<init>", "(Ljava/lang/ref/WeakReference;Lcom/google/gson/Gson;Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/default_remote_config/default_config_generator/DefaultRemoteConfigGeneratorData;)V", "create", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "data", "param", "read", "(Lcom/disney/wdpro/locationservices/location_regions/data/storage/remote_config/data_access/RemoteConfigQuery;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "delete", "checkPrefsVersion", "T", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "dataToRemoveKey", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "clazz", "Ljava/lang/Class;", "isSharedPrefsInfoAnnotationPresent", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Companion", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SharedPrefsInfo(version = 2)
public final class RemoteConfigSharedPrefs extends SharedPrefs<ClientConfigData> implements DataAccess<ClientConfigData, RemoteConfigQuery>, SharedPrefsInfoVersionEnforcer {

    @NotNull
    private static final String CONFIG_KEY = "locationRegionsConfig";
    private final /* synthetic */ DefaultSharedPrefsInfoVersionEnforcer<RemoteConfigSharedPrefs> $$delegate_0;

    @NotNull
    private final DefaultRemoteConfigGeneratorData defaultConfigGenerator;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public RemoteConfigSharedPrefs(@NotNull WeakReference<Context> weakReference, @NotNull Gson gson, @NotNull DefaultRemoteConfigGeneratorData defaultRemoteConfigGeneratorData) {
        super(weakReference, gson, null, 4, null);
        Intrinsics.checkNotNullParameter(weakReference, "appContext");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(defaultRemoteConfigGeneratorData, "defaultConfigGenerator");
        this.$$delegate_0 = new DefaultSharedPrefsInfoVersionEnforcer<>(weakReference, SharedPrefs.PREFS_FILENAME, CONFIG_KEY, RemoteConfigSharedPrefs.class);
        this.defaultConfigGenerator = defaultRemoteConfigGeneratorData;
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.SharedPrefsInfoVersionEnforcer
    public <T> void checkPrefsVersion(@NotNull String dataToRemoveKey, @NotNull Class<? extends T> clazz) {
        Intrinsics.checkNotNullParameter(dataToRemoveKey, "dataToRemoveKey");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.$$delegate_0.checkPrefsVersion(dataToRemoveKey, clazz);
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.SharedPrefsInfoVersionEnforcer
    public <T> boolean isSharedPrefsInfoAnnotationPresent(@NotNull Class<? extends T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return this.$$delegate_0.isSharedPrefsInfoAnnotationPresent(clazz);
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.DataAccess
    public void create(@NotNull ClientConfigData data, @Nullable RemoteConfigQuery param) {
        Intrinsics.checkNotNullParameter(data, "data");
        save(CONFIG_KEY, data);
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.DataAccess
    public void delete(@Nullable RemoteConfigQuery param) {
        deleteAll();
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.DataAccess
    @Nullable
    public Object read(@Nullable RemoteConfigQuery remoteConfigQuery, @NotNull Continuation<? super ClientConfigData> continuation) {
        SourceData sourceData = remoteConfigQuery != null ? remoteConfigQuery.getSourceData() : null;
        if (sourceData != null) {
            return load(CONFIG_KEY, this.defaultConfigGenerator.getDefaultRemoteConfigFor(sourceData), ClientConfigData.class, continuation);
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    @Override // com.disney.wdpro.locationservices.location_regions.data.storage.common.DataAccess
    public void update(@NotNull ClientConfigData data, @Nullable RemoteConfigQuery param) {
        Intrinsics.checkNotNullParameter(data, "data");
        save(CONFIG_KEY, data);
    }
}
