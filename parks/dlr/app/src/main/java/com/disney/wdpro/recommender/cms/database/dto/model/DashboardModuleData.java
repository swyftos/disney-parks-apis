package com.disney.wdpro.recommender.cms.database.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardModuleData;", "", "<init>", "()V", "configurations", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardConfigurationData;", "getConfigurations", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardConfigurationData;", "setConfigurations", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardConfigurationData;)V", "deepLinks", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardDeeplinkData;", "getDeepLinks", "()Ljava/util/List;", "setDeepLinks", "(Ljava/util/List;)V", "media", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardMediaData;", "getMedia", "setMedia", "sections", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardSection;", "getSections", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardSection;", "setSections", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardSection;)V", "sectionsV2", "Lcom/disney/wdpro/recommender/cms/database/dto/model/BannerCopy;", "getSectionsV2", "setSectionsV2", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class DashboardModuleData {

    @NotNull
    private DashboardConfigurationData configurations = new DashboardConfigurationData();

    @NotNull
    private List<DashboardDeeplinkData> deepLinks = CollectionsKt.emptyList();

    @NotNull
    private List<DashboardMediaData> media = CollectionsKt.emptyList();

    @NotNull
    private DashboardSection sections = new DashboardSection();

    @NotNull
    private List<BannerCopy> sectionsV2 = CollectionsKt.emptyList();

    @NotNull
    public final DashboardConfigurationData getConfigurations() {
        return this.configurations;
    }

    @NotNull
    public final List<DashboardDeeplinkData> getDeepLinks() {
        return this.deepLinks;
    }

    @NotNull
    public final List<DashboardMediaData> getMedia() {
        return this.media;
    }

    @NotNull
    public final DashboardSection getSections() {
        return this.sections;
    }

    @NotNull
    public final List<BannerCopy> getSectionsV2() {
        return this.sectionsV2;
    }

    public final void setConfigurations(@NotNull DashboardConfigurationData dashboardConfigurationData) {
        Intrinsics.checkNotNullParameter(dashboardConfigurationData, "<set-?>");
        this.configurations = dashboardConfigurationData;
    }

    public final void setDeepLinks(@NotNull List<DashboardDeeplinkData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.deepLinks = list;
    }

    public final void setMedia(@NotNull List<DashboardMediaData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.media = list;
    }

    public final void setSections(@NotNull DashboardSection dashboardSection) {
        Intrinsics.checkNotNullParameter(dashboardSection, "<set-?>");
        this.sections = dashboardSection;
    }

    public final void setSectionsV2(@NotNull List<BannerCopy> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.sectionsV2 = list;
    }
}
