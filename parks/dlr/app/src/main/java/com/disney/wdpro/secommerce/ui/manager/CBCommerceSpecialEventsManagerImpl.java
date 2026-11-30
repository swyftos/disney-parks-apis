package com.disney.wdpro.secommerce.ui.manager;

import com.disney.wdpro.secommerce.couchbase.CommerceSpecialEvents;
import com.disney.wdpro.secommerce.couchbase.CommerceSpecialEventsRepository;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/secommerce/ui/manager/CBCommerceSpecialEventsManagerImpl;", "Lcom/disney/wdpro/secommerce/ui/manager/CBCommerceSpecialEventsManager;", "commerceSpecialEventsRepository", "Lcom/disney/wdpro/secommerce/couchbase/CommerceSpecialEventsRepository;", "<init>", "(Lcom/disney/wdpro/secommerce/couchbase/CommerceSpecialEventsRepository;)V", "getLoadingString", "", "key", "getLandingString", "getAffiliationString", "getBrickString", "getConfigString", "getConfigCalendarString", "getErrorString", "Companion", "se-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CBCommerceSpecialEventsManagerImpl implements CBCommerceSpecialEventsManager {

    @NotNull
    private static final String DEFAULT_STRING = "";

    @NotNull
    private final CommerceSpecialEventsRepository commerceSpecialEventsRepository;

    public CBCommerceSpecialEventsManagerImpl(@NotNull CommerceSpecialEventsRepository commerceSpecialEventsRepository) {
        Intrinsics.checkNotNullParameter(commerceSpecialEventsRepository, "commerceSpecialEventsRepository");
        this.commerceSpecialEventsRepository = commerceSpecialEventsRepository;
    }

    @Override // com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager
    @NotNull
    public String getAffiliationString(@NotNull String key) {
        CommerceSpecialEvents.Strings strings;
        Map<String, String> affiliation;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceSpecialEvents commerceSpecialEvents = (CommerceSpecialEvents) CollectionsKt.firstOrNull(this.commerceSpecialEventsRepository.getCommerceSpecialEvents());
        return (commerceSpecialEvents == null || (strings = commerceSpecialEvents.getStrings()) == null || (affiliation = strings.getAffiliation()) == null || (orDefault = affiliation.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager
    @NotNull
    public String getBrickString(@NotNull String key) {
        CommerceSpecialEvents.Strings strings;
        Map<String, String> brick;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceSpecialEvents commerceSpecialEvents = (CommerceSpecialEvents) CollectionsKt.firstOrNull(this.commerceSpecialEventsRepository.getCommerceSpecialEvents());
        return (commerceSpecialEvents == null || (strings = commerceSpecialEvents.getStrings()) == null || (brick = strings.getBrick()) == null || (orDefault = brick.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager
    @NotNull
    public String getConfigCalendarString(@NotNull String key) {
        CommerceSpecialEvents.Strings strings;
        Map<String, Object> config;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceSpecialEvents commerceSpecialEvents = (CommerceSpecialEvents) CollectionsKt.firstOrNull(this.commerceSpecialEventsRepository.getCommerceSpecialEvents());
        Object obj = (commerceSpecialEvents == null || (strings = commerceSpecialEvents.getStrings()) == null || (config = strings.getConfig()) == null) ? null : config.get("calendar");
        Map map = obj instanceof Map ? (Map) obj : null;
        Object orDefault = map != null ? map.getOrDefault(key, "") : null;
        String str = orDefault instanceof String ? (String) orDefault : null;
        return str == null ? "" : str;
    }

    @Override // com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager
    @NotNull
    public String getConfigString(@NotNull String key) {
        CommerceSpecialEvents.Strings strings;
        Map<String, Object> config;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceSpecialEvents commerceSpecialEvents = (CommerceSpecialEvents) CollectionsKt.firstOrNull(this.commerceSpecialEventsRepository.getCommerceSpecialEvents());
        Object orDefault = (commerceSpecialEvents == null || (strings = commerceSpecialEvents.getStrings()) == null || (config = strings.getConfig()) == null) ? null : config.getOrDefault(key, "");
        String str = orDefault instanceof String ? (String) orDefault : null;
        return str == null ? "" : str;
    }

    @Override // com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager
    @NotNull
    public String getErrorString(@NotNull String key) {
        CommerceSpecialEvents.Strings strings;
        Map<String, String> error;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceSpecialEvents commerceSpecialEvents = (CommerceSpecialEvents) CollectionsKt.firstOrNull(this.commerceSpecialEventsRepository.getCommerceSpecialEvents());
        return (commerceSpecialEvents == null || (strings = commerceSpecialEvents.getStrings()) == null || (error = strings.getError()) == null || (orDefault = error.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager
    @NotNull
    public String getLandingString(@NotNull String key) {
        CommerceSpecialEvents.Strings strings;
        Map<String, String> landing;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceSpecialEvents commerceSpecialEvents = (CommerceSpecialEvents) CollectionsKt.firstOrNull(this.commerceSpecialEventsRepository.getCommerceSpecialEvents());
        return (commerceSpecialEvents == null || (strings = commerceSpecialEvents.getStrings()) == null || (landing = strings.getLanding()) == null || (orDefault = landing.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager
    @NotNull
    public String getLoadingString(@NotNull String key) {
        CommerceSpecialEvents.Strings strings;
        Map<String, String> loading;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceSpecialEvents commerceSpecialEvents = (CommerceSpecialEvents) CollectionsKt.firstOrNull(this.commerceSpecialEventsRepository.getCommerceSpecialEvents());
        return (commerceSpecialEvents == null || (strings = commerceSpecialEvents.getStrings()) == null || (loading = strings.getLoading()) == null || (orDefault = loading.getOrDefault(key, "")) == null) ? "" : orDefault;
    }
}
