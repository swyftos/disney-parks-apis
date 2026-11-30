package com.disney.wdpro.ma.orion.cms.dynamicdata.common.styles.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.styles.MALocalFontResProviderImpl;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.couchbase_styles.MADynamicDataTextStylesContentRepository;
import com.disney.wdpro.ma.support.couchbase_styles.MALocalFontResProvider;
import com.disney.wdpro.ma.support.couchbase_styles.MATextStylesContentRepository;
import com.disney.wdpro.ma.support.couchbase_styles.mapper.MADefaultTextStyleMapper;
import com.disney.wdpro.ma.support.couchbase_styles.model.MATextStyle;
import com.disney.wdpro.ma.support.couchbase_styles.model.raw.MARawStylesContent;
import com.disney.wdpro.ma.support.couchbase_styles.model.raw.MARawTextStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J!\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\u0005H\u0001¢\u0006\u0002\b\rJ*\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/styles/di/OrionCmsStylesModule;", "", "<init>", "()V", "provideInternalFontResProvider", "Lcom/disney/wdpro/ma/support/couchbase_styles/MALocalFontResProvider;", "fontProviderImpl", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/styles/MALocalFontResProviderImpl;", "provideTextStyleMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/support/couchbase_styles/model/raw/MARawTextStyle;", "Lcom/disney/wdpro/ma/support/couchbase_styles/model/MATextStyle;", "localFontResProvider", "provideTextStyleMapper$orion_cms_release", "provideCmsTextStylesRepository", "Lcom/disney/wdpro/ma/support/couchbase_styles/MATextStylesContentRepository;", "stylesDynamicDataDAO", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/support/couchbase_styles/model/raw/MARawStylesContent;", "mapper", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionCmsStylesModule {
    @NotNull
    public final MATextStylesContentRepository provideCmsTextStylesRepository(@NotNull MagicAccessDynamicData<MARawStylesContent> stylesDynamicDataDAO, @NotNull ModelMapper<MARawTextStyle, MATextStyle> mapper) {
        Intrinsics.checkNotNullParameter(stylesDynamicDataDAO, "stylesDynamicDataDAO");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new MADynamicDataTextStylesContentRepository(stylesDynamicDataDAO, mapper);
    }

    @NotNull
    public final MALocalFontResProvider provideInternalFontResProvider(@NotNull MALocalFontResProviderImpl fontProviderImpl) {
        Intrinsics.checkNotNullParameter(fontProviderImpl, "fontProviderImpl");
        return fontProviderImpl;
    }

    @NotNull
    public final ModelMapper<MARawTextStyle, MATextStyle> provideTextStyleMapper$orion_cms_release(@NotNull MALocalFontResProvider localFontResProvider) {
        Intrinsics.checkNotNullParameter(localFontResProvider, "localFontResProvider");
        return new MADefaultTextStyleMapper(localFontResProvider);
    }
}
