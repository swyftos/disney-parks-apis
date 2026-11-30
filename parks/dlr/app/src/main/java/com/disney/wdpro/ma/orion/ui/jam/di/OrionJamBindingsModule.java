package com.disney.wdpro.ma.orion.ui.jam.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.jam.OrionJamContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.jam.OrionJamContentRepositoryImpl;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.jam.OrionSelectionJamSectionMapper;
import com.disney.wdpro.ma.orion.ui.jam.config.OrionJamScreenConfig;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.ma.support.jam.MAJamSectionMapper;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0005j\u0002`\n2\u0006\u0010\u000b\u001a\u00020\fH'J\u001b\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H!¢\u0006\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/jam/di/OrionJamBindingsModule;", "", "<init>", "()V", "bindJamSectionsMapper", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionMapper;", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamContent;", "Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamScreenConfig;", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "Lcom/disney/wdpro/ma/orion/ui/jam/di/MAOrionJamSectionMapper;", "mapper", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionSelectionJamSectionMapper;", "bindsJamContentRepository", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "impl", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamContentRepositoryImpl;", "bindsJamContentRepository$orion_ui_release", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionJamBindingsModule {
    public static final int $stable = 0;

    @NotNull
    public abstract MAJamSectionMapper<OrionGuestModel, OrionJamContent, OrionJamScreenConfig, OrionProductType> bindJamSectionsMapper(@NotNull OrionSelectionJamSectionMapper mapper);

    @NotNull
    public abstract MAScreenContentSuspendRepository<OrionJamContent> bindsJamContentRepository$orion_ui_release(@NotNull OrionJamContentRepositoryImpl impl);
}
