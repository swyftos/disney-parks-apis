package com.disney.wdpro.mmdp.data.repositories.themes;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.common.MmdpSecretConfig;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData;
import com.disney.wdpro.mmdp.data.dynamic_data.config.MmdpConfigDocument;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemeVisibilityConfigurationImpl;", "Lcom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemeVisibilityConfiguration;", "secretConfig", "Lcom/disney/wdpro/mmdp/data/common/MmdpSecretConfig;", "dynamicConfigDynamicDataDAO", "Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicData;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/config/MmdpConfigDocument;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/config/MmdpConfigDynamicData;", "<init>", "(Lcom/disney/wdpro/mmdp/data/common/MmdpSecretConfig;Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicData;)V", "visibleThemeIds", "", "", "isVisible", "", "themeId", "refresh", "", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpThemeVisibilityConfigurationImpl implements MmdpThemeVisibilityConfiguration {

    @NotNull
    private final MmdpDynamicData<MmdpConfigDocument> dynamicConfigDynamicDataDAO;

    @NotNull
    private final MmdpSecretConfig secretConfig;

    @NotNull
    private volatile Set<String> visibleThemeIds;

    @Inject
    public MmdpThemeVisibilityConfigurationImpl(@NotNull MmdpSecretConfig mmdpSecretConfig, @NotNull MmdpDynamicData<MmdpConfigDocument> mmdpDynamicData) {
        Intrinsics.checkNotNullParameter(mmdpSecretConfig, "secretConfig");
        Intrinsics.checkNotNullParameter(mmdpDynamicData, "dynamicConfigDynamicDataDAO");
        this.secretConfig = mmdpSecretConfig;
        this.dynamicConfigDynamicDataDAO = mmdpDynamicData;
        this.visibleThemeIds = SetsKt.emptySet();
    }

    @Override // com.disney.wdpro.mmdp.data.repositories.themes.MmdpThemeVisibilityConfiguration
    public boolean isVisible(@NotNull String themeId) {
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        if (this.secretConfig.getOverrideThemeVisibility()) {
            return true;
        }
        return this.visibleThemeIds.contains(themeId);
    }

    @Override // com.disney.wdpro.mmdp.data.repositories.themes.MmdpThemeVisibilityConfiguration
    public void refresh() {
        Set<String> setEmptySet;
        List<String> visibleThemeIdsAndroid;
        MmdpConfigDocument document = this.dynamicConfigDynamicDataDAO.getDocument();
        if (document == null || (visibleThemeIdsAndroid = document.getVisibleThemeIdsAndroid()) == null || (setEmptySet = CollectionsKt.toSet(visibleThemeIdsAndroid)) == null) {
            setEmptySet = SetsKt.emptySet();
        }
        this.visibleThemeIds = setEmptySet;
    }
}
