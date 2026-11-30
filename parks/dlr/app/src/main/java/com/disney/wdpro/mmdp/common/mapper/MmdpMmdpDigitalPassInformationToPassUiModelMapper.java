package com.disney.wdpro.mmdp.common.mapper;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.model.MmdpUiPass;
import com.disney.wdpro.mmdp.data.model.passes.MmdpDigitalPassInformation;
import com.disney.wdpro.mmdp.data.model.themes.MmdpPassTheme;
import com.disney.wdpro.mmdp.data.model.themes.MmdpPassThemeCategory;
import com.disney.wdpro.mmdp.data.repositories.themes.MmdpThemesCache;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \n2\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0001\nB\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/mmdp/common/mapper/MmdpMmdpDigitalPassInformationToPassUiModelMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation;", "Lcom/disney/wdpro/mmdp/common/model/MmdpUiPass;", "themesCache", "Lcom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemesCache;", "<init>", "(Lcom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemesCache;)V", "map", "input", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpMmdpDigitalPassInformationToPassUiModelMapper implements ModelMapper<MmdpDigitalPassInformation, MmdpUiPass> {

    @NotNull
    private static final String DEFAULT_AFFILIATION = "default";

    @NotNull
    private final MmdpThemesCache themesCache;

    @Inject
    public MmdpMmdpDigitalPassInformationToPassUiModelMapper(@NotNull MmdpThemesCache mmdpThemesCache) {
        Intrinsics.checkNotNullParameter(mmdpThemesCache, "themesCache");
        this.themesCache = mmdpThemesCache;
    }

    @Nullable
    public MmdpUiPass map(@NotNull MmdpDigitalPassInformation input) {
        List<MmdpPassTheme> themes;
        MmdpPassTheme mmdpPassTheme;
        Intrinsics.checkNotNullParameter(input, "input");
        String themeId = input.getThemeId();
        if (themeId != null) {
            MmdpPassTheme themeById = this.themesCache.getThemeById(themeId);
            if (themeById != null) {
                return new MmdpUiPass(input.getPassId(), input.getGuest(), themeById, input.isActivePass(), false, 16, null);
            }
            MmdpPassThemeCategory mmdpPassThemeCategory = (MmdpPassThemeCategory) CollectionsKt.firstOrNull(this.themesCache.getCategoriesByAffiliations(SetsKt.setOf(DEFAULT_AFFILIATION)));
            if (mmdpPassThemeCategory != null && (themes = mmdpPassThemeCategory.getThemes()) != null && (mmdpPassTheme = (MmdpPassTheme) CollectionsKt.firstOrNull(themes)) != null) {
                return new MmdpUiPass(input.getPassId(), input.getGuest(), mmdpPassTheme, input.isActivePass(), false, 16, null);
            }
        }
        return null;
    }
}
