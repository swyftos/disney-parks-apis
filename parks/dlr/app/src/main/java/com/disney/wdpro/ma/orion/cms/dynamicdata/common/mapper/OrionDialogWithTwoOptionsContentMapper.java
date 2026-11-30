package com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDialogWithTwoOptionsContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDialogWithTwoOptionsRawContent;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import javax.inject.Inject;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionDialogWithTwoOptionsContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithTwoOptionsRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithTwoOptionsContent;", "<init>", "()V", "map", "input", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionDialogWithTwoOptionsContentMapper implements ModelMapper<OrionDialogWithTwoOptionsRawContent, OrionDialogWithTwoOptionsContent> {
    @Inject
    public OrionDialogWithTwoOptionsContentMapper() {
    }

    @NotNull
    public OrionDialogWithTwoOptionsContent map(@Nullable OrionDialogWithTwoOptionsRawContent input) {
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        return new OrionDialogWithTwoOptionsContent(companion.toAccessibilityText(input != null ? input.getTitle() : null, input != null ? input.getTitleAccessibility() : null), companion.toAccessibilityText(input != null ? input.getDescription() : null, input != null ? input.getDescriptionAccessibility() : null), companion.toAccessibilityText(input != null ? input.getContinueCTA() : null, input != null ? input.getContinueCTAAccessibility() : null), companion.toAccessibilityText(input != null ? input.getCancelCTA() : null, input != null ? input.getCancelCTAAccessibility() : null));
    }
}
