package com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBannerRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBannerScreenContent;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionErrorBannerToContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerRawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;", "<init>", "()V", "map", "input", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionErrorBannerToContentMapper implements ModelMapper<OrionErrorBannerRawContent, OrionErrorBannerScreenContent> {
    @Inject
    public OrionErrorBannerToContentMapper() {
    }

    @NotNull
    public OrionErrorBannerScreenContent map(@Nullable OrionErrorBannerRawContent input) {
        String title;
        String message;
        String str = "";
        if (input == null || (title = input.getTitle()) == null) {
            title = "";
        }
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(title, (String) null, 2, (DefaultConstructorMarker) null);
        if (input != null && (message = input.getMessage()) != null) {
            str = message;
        }
        return new OrionErrorBannerScreenContent(textWithAccessibility, new TextWithAccessibility(str, (String) null, 2, (DefaultConstructorMarker) null));
    }
}
