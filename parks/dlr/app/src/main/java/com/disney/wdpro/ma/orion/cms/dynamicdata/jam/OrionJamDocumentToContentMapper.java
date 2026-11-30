package com.disney.wdpro.ma.orion.cms.dynamicdata.jam;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionJamDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamDocumentToContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionJamDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamContent;", "assetCache", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "map", "input", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionJamDocumentToContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionJamDocumentToContentMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamDocumentToContentMapper\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n463#2:93\n413#2:94\n1252#3,2:95\n827#3:97\n855#3,2:98\n1563#3:100\n1634#3,2:101\n1636#3:104\n1255#3:105\n1#4:103\n*S KotlinDebug\n*F\n+ 1 OrionJamDocumentToContentMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamDocumentToContentMapper\n*L\n27#1:93\n27#1:94\n27#1:95,2\n32#1:97\n32#1:98,2\n33#1:100\n33#1:101,2\n33#1:104\n27#1:105\n*E\n"})
public final class OrionJamDocumentToContentMapper implements ModelMapper<OrionJamDocument, OrionJamContent> {

    @NotNull
    private final MAAssetCache<OrionCMSDocument> assetCache;

    @Inject
    public OrionJamDocumentToContentMapper(@NotNull MAAssetCache<OrionCMSDocument> mAAssetCache) {
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.assetCache = mAAssetCache;
    }

    @NotNull
    public OrionJamContent map(@NotNull OrionJamDocument input) {
        Map mapEmptyMap;
        MAAssetType checkMark;
        TextWithAccessibility individual;
        TextWithAccessibility individual2;
        TextWithAccessibility flex;
        TextWithAccessibility flex2;
        List listEmptyList;
        List<OrionJamDocument.OrionConflictResolutionDocument> resolutions;
        String strName;
        String ctaStyle;
        OrionJamDocument.OrionJamResolutionTypeDocument type;
        Intrinsics.checkNotNullParameter(input, "input");
        TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(input.getPageTitle(), input.getPageTitleAccessibility());
        Map<String, OrionJamDocument.OrionJamConflictTypeDetailsDocument> conflictTypes = input.getConflictTypes();
        String accessibilityText2 = null;
        if (conflictTypes != null) {
            mapEmptyMap = new LinkedHashMap(MapsKt.mapCapacity(conflictTypes.size()));
            Iterator<T> it = conflictTypes.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
                OrionJamDocument.OrionJamConflictTypeDetailsDocument orionJamConflictTypeDetailsDocument = (OrionJamDocument.OrionJamConflictTypeDetailsDocument) entry.getValue();
                String title = orionJamConflictTypeDetailsDocument != null ? orionJamConflictTypeDetailsDocument.getTitle() : null;
                OrionJamDocument.OrionJamConflictTypeDetailsDocument orionJamConflictTypeDetailsDocument2 = (OrionJamDocument.OrionJamConflictTypeDetailsDocument) entry.getValue();
                TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(title, orionJamConflictTypeDetailsDocument2 != null ? orionJamConflictTypeDetailsDocument2.getTitleAccessibility() : null);
                OrionJamDocument.OrionJamConflictTypeDetailsDocument orionJamConflictTypeDetailsDocument3 = (OrionJamDocument.OrionJamConflictTypeDetailsDocument) entry.getValue();
                String description = orionJamConflictTypeDetailsDocument3 != null ? orionJamConflictTypeDetailsDocument3.getDescription() : null;
                OrionJamDocument.OrionJamConflictTypeDetailsDocument orionJamConflictTypeDetailsDocument4 = (OrionJamDocument.OrionJamConflictTypeDetailsDocument) entry.getValue();
                TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(description, orionJamConflictTypeDetailsDocument4 != null ? orionJamConflictTypeDetailsDocument4.getDescriptionAccessibility() : null);
                OrionJamDocument.OrionJamConflictTypeDetailsDocument orionJamConflictTypeDetailsDocument5 = (OrionJamDocument.OrionJamConflictTypeDetailsDocument) entry.getValue();
                if (orionJamConflictTypeDetailsDocument5 == null || (resolutions = orionJamConflictTypeDetailsDocument5.getResolutions()) == null) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    ArrayList<OrionJamDocument.OrionConflictResolutionDocument> arrayList = new ArrayList();
                    for (Object obj : resolutions) {
                        OrionJamDocument.OrionConflictResolutionDocument orionConflictResolutionDocument = (OrionJamDocument.OrionConflictResolutionDocument) obj;
                        String ctaCopy = orionConflictResolutionDocument != null ? orionConflictResolutionDocument.getCtaCopy() : null;
                        if (ctaCopy != null && !StringsKt.isBlank(ctaCopy)) {
                            arrayList.add(obj);
                        }
                    }
                    listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                    for (OrionJamDocument.OrionConflictResolutionDocument orionConflictResolutionDocument2 : arrayList) {
                        if (orionConflictResolutionDocument2 == null || (type = orionConflictResolutionDocument2.getType()) == null || (strName = type.name()) == null) {
                            strName = "";
                        }
                        OrionJamContent.OrionJamConflictResolutionTypeContent orionJamConflictResolutionTypeContentValueOf = OrionJamContent.OrionJamConflictResolutionTypeContent.valueOf(strName);
                        TextWithAccessibility.Companion companion2 = TextWithAccessibility.Companion;
                        String ctaCopy2 = orionConflictResolutionDocument2 != null ? orionConflictResolutionDocument2.getCtaCopy() : null;
                        String ctaCopyAccessibility = orionConflictResolutionDocument2 != null ? orionConflictResolutionDocument2.getCtaCopyAccessibility() : null;
                        if (ctaCopyAccessibility == null || ctaCopyAccessibility.length() <= 0) {
                            ctaCopyAccessibility = null;
                        }
                        TextWithAccessibility accessibilityText5 = companion2.toAccessibilityText(ctaCopy2, ctaCopyAccessibility);
                        if (orionConflictResolutionDocument2 == null || (ctaStyle = orionConflictResolutionDocument2.getCtaStyle()) == null) {
                            ctaStyle = "primary";
                        }
                        listEmptyList.add(new OrionJamContent.OrionJamConflictResolutionContent(orionJamConflictResolutionTypeContentValueOf, accessibilityText5, ctaStyle));
                    }
                }
                mapEmptyMap.put(key, new OrionJamContent.OrionJamConflictTypeDetailsContent(accessibilityText3, accessibilityText4, listEmptyList));
            }
        } else {
            mapEmptyMap = MapsKt.emptyMap();
        }
        Map map = mapEmptyMap;
        TextWithAccessibility.Companion companion3 = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText6 = companion3.toAccessibilityText(input.getRemoveButtonCTA(), input.getRemoveButtonCTAAccessibility());
        String removeButtonStyle = input.getRemoveButtonStyle();
        if (removeButtonStyle == null) {
            removeButtonStyle = "secondary";
        }
        String upperCase = removeButtonStyle.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        TextWithAccessibility accessibilityText7 = companion3.toAccessibilityText(input.getConflictsResolvedPageTitle(), input.getConflictsResolvedPageTitleAccessibility());
        TextWithAccessibility accessibilityText8 = companion3.toAccessibilityText(input.getConflictsResolvedSectionTitle(), input.getConflictsResolvedPageTitleAccessibility());
        TextWithAccessibility accessibilityText9 = companion3.toAccessibilityText(input.getContinueCTA(), input.getContinueCTAAccessibility());
        String conflictsResolvedAssetId = input.getConflictsResolvedAssetId();
        if (conflictsResolvedAssetId == null || (checkMark = this.assetCache.get(conflictsResolvedAssetId)) == null) {
            checkMark = OrionDefaultPeptasiaAssetTypes.INSTANCE.getCheckMark();
        }
        MAAssetType mAAssetType = checkMark;
        OrionJamDocument.OrionJamConflictsResolvedDescriptions conflictsResolvedDescriptionConfig = input.getConflictsResolvedDescriptionConfig();
        String text = (conflictsResolvedDescriptionConfig == null || (flex2 = conflictsResolvedDescriptionConfig.getFLEX()) == null) ? null : flex2.getText();
        OrionJamDocument.OrionJamConflictsResolvedDescriptions conflictsResolvedDescriptionConfig2 = input.getConflictsResolvedDescriptionConfig();
        TextWithAccessibility accessibilityText10 = companion3.toAccessibilityText(text, (conflictsResolvedDescriptionConfig2 == null || (flex = conflictsResolvedDescriptionConfig2.getFLEX()) == null) ? null : flex.getAccessibilityText());
        OrionJamDocument.OrionJamConflictsResolvedDescriptions conflictsResolvedDescriptionConfig3 = input.getConflictsResolvedDescriptionConfig();
        String text2 = (conflictsResolvedDescriptionConfig3 == null || (individual2 = conflictsResolvedDescriptionConfig3.getINDIVIDUAL()) == null) ? null : individual2.getText();
        OrionJamDocument.OrionJamConflictsResolvedDescriptions conflictsResolvedDescriptionConfig4 = input.getConflictsResolvedDescriptionConfig();
        if (conflictsResolvedDescriptionConfig4 != null && (individual = conflictsResolvedDescriptionConfig4.getINDIVIDUAL()) != null) {
            accessibilityText2 = individual.getAccessibilityText();
        }
        return new OrionJamContent(accessibilityText, map, accessibilityText6, upperCase, new OrionJamContent.OrionJamConflictsResolvedStateContent(accessibilityText7, accessibilityText8, new OrionJamContent.OrionJamConflictsResolvedDescriptions(accessibilityText10, companion3.toAccessibilityText(text2, accessibilityText2)), mAAssetType, accessibilityText9));
    }
}
