package com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper;

import com.disney.wdpro.ma.orion.cms.dynamicdata.GenieIntroDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.genie_intro.OrionGenieIntroScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieIntroV2RawContent;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/mapper/OrionV2ParagraphWithHeaderAndLinkScreenContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieIntroV2RawContent$OrionParagraphWithHeaderAndLinkV2RawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/genie_intro/OrionGenieIntroScreenContent$OrionParagraphWithHeaderAndLink;", "<init>", "()V", "map", "input", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionV2ParagraphWithHeaderAndLinkScreenContentMapper implements ModelMapper<OrionGenieIntroV2RawContent.OrionParagraphWithHeaderAndLinkV2RawContent, OrionGenieIntroScreenContent.OrionParagraphWithHeaderAndLink> {
    @Inject
    public OrionV2ParagraphWithHeaderAndLinkScreenContentMapper() {
    }

    @NotNull
    public OrionGenieIntroScreenContent.OrionParagraphWithHeaderAndLink map(@NotNull OrionGenieIntroV2RawContent.OrionParagraphWithHeaderAndLinkV2RawContent input) {
        String key;
        Intrinsics.checkNotNullParameter(input, "input");
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(input.getHeaderText(), input.getHeaderAccessibility());
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(input.getBodyText(), input.getBodyAccessibility());
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(input.getLinkText(), input.getLinkTextAccessibility());
        OrionGenieIntroV2RawContent.GenieIntroLinkTypeV2RawContent linkType = input.getLinkType();
        if (linkType == null || (key = linkType.getKey()) == null) {
            key = GenieIntroDocument.GenieIntroLinkTypeDocument.NONE.getKey();
        }
        GenieIntroDocument.GenieIntroLinkTypeDocument genieIntroLinkTypeDocumentValueOf = GenieIntroDocument.GenieIntroLinkTypeDocument.valueOf(key);
        String deeplinkId = input.getDeeplinkId();
        if (deeplinkId == null) {
            deeplinkId = "";
        }
        return new OrionGenieIntroScreenContent.OrionParagraphWithHeaderAndLink(accessibilityText, accessibilityText2, accessibilityText3, genieIntroLinkTypeDocumentValueOf, deeplinkId);
    }
}
