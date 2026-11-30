package com.disney.wdpro.dine.service.manager.cms;

import com.disney.wdpro.dine.couchbase.CommerceDineDetail;
import com.disney.wdpro.dine.couchbase.CommerceDineDetailRepository;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/cms/CBCommerceDineDetailManagerImpl;", "Lcom/disney/wdpro/dine/service/manager/cms/CBCommerceDineDetailManager;", "commerceDineDetailRepository", "Lcom/disney/wdpro/dine/couchbase/CommerceDineDetailRepository;", "<init>", "(Lcom/disney/wdpro/dine/couchbase/CommerceDineDetailRepository;)V", "getDineDetailString", "", "key", "getCallForAssistanceString", "getUnableToCancelString", "getUnableToModifyString", "getUpdatePartyString", "getCakeBannerString", "getErrorString", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CBCommerceDineDetailManagerImpl implements CBCommerceDineDetailManager {

    @NotNull
    private static final String DEFAULT_STRING = "";

    @NotNull
    private final CommerceDineDetailRepository commerceDineDetailRepository;

    public CBCommerceDineDetailManagerImpl(@NotNull CommerceDineDetailRepository commerceDineDetailRepository) {
        Intrinsics.checkNotNullParameter(commerceDineDetailRepository, "commerceDineDetailRepository");
        this.commerceDineDetailRepository = commerceDineDetailRepository;
    }

    @Override // com.disney.wdpro.dine.service.manager.cms.CBCommerceDineDetailManager
    @NotNull
    public String getCakeBannerString(@NotNull String key) {
        CommerceDineDetail.Strings strings;
        Map<String, String> cakeBanner;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceDineDetail commerceDineDetail = (CommerceDineDetail) CollectionsKt.firstOrNull(this.commerceDineDetailRepository.getCommerceDineDetail());
        return (commerceDineDetail == null || (strings = commerceDineDetail.getStrings()) == null || (cakeBanner = strings.getCakeBanner()) == null || (orDefault = cakeBanner.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.dine.service.manager.cms.CBCommerceDineDetailManager
    @NotNull
    public String getCallForAssistanceString(@NotNull String key) {
        CommerceDineDetail.Strings strings;
        Map<String, String> callForAssistance;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceDineDetail commerceDineDetail = (CommerceDineDetail) CollectionsKt.firstOrNull(this.commerceDineDetailRepository.getCommerceDineDetail());
        return (commerceDineDetail == null || (strings = commerceDineDetail.getStrings()) == null || (callForAssistance = strings.getCallForAssistance()) == null || (orDefault = callForAssistance.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.dine.service.manager.cms.CBCommerceDineDetailManager
    @NotNull
    public String getDineDetailString(@NotNull String key) {
        CommerceDineDetail.Strings strings;
        Map<String, String> dineDetail;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceDineDetail commerceDineDetail = (CommerceDineDetail) CollectionsKt.firstOrNull(this.commerceDineDetailRepository.getCommerceDineDetail());
        return (commerceDineDetail == null || (strings = commerceDineDetail.getStrings()) == null || (dineDetail = strings.getDineDetail()) == null || (orDefault = dineDetail.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.dine.service.manager.cms.CBCommerceDineDetailManager
    @NotNull
    public String getErrorString(@NotNull String key) {
        CommerceDineDetail.Strings strings;
        Map<String, String> error;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceDineDetail commerceDineDetail = (CommerceDineDetail) CollectionsKt.firstOrNull(this.commerceDineDetailRepository.getCommerceDineDetail());
        return (commerceDineDetail == null || (strings = commerceDineDetail.getStrings()) == null || (error = strings.getError()) == null || (orDefault = error.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.dine.service.manager.cms.CBCommerceDineDetailManager
    @NotNull
    public String getUnableToCancelString(@NotNull String key) {
        CommerceDineDetail.Strings strings;
        Map<String, String> unableToCancel;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceDineDetail commerceDineDetail = (CommerceDineDetail) CollectionsKt.firstOrNull(this.commerceDineDetailRepository.getCommerceDineDetail());
        return (commerceDineDetail == null || (strings = commerceDineDetail.getStrings()) == null || (unableToCancel = strings.getUnableToCancel()) == null || (orDefault = unableToCancel.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.dine.service.manager.cms.CBCommerceDineDetailManager
    @NotNull
    public String getUnableToModifyString(@NotNull String key) {
        CommerceDineDetail.Strings strings;
        Map<String, String> unableToModify;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceDineDetail commerceDineDetail = (CommerceDineDetail) CollectionsKt.firstOrNull(this.commerceDineDetailRepository.getCommerceDineDetail());
        return (commerceDineDetail == null || (strings = commerceDineDetail.getStrings()) == null || (unableToModify = strings.getUnableToModify()) == null || (orDefault = unableToModify.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.dine.service.manager.cms.CBCommerceDineDetailManager
    @NotNull
    public String getUpdatePartyString(@NotNull String key) {
        CommerceDineDetail.Strings strings;
        Map<String, String> updateParty;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        CommerceDineDetail commerceDineDetail = (CommerceDineDetail) CollectionsKt.firstOrNull(this.commerceDineDetailRepository.getCommerceDineDetail());
        return (commerceDineDetail == null || (strings = commerceDineDetail.getStrings()) == null || (updateParty = strings.getUpdateParty()) == null || (orDefault = updateParty.getOrDefault(key, "")) == null) ? "" : orDefault;
    }
}
