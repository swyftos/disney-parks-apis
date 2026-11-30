package com.disney.wdpro.ma.orion.ui.jam;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.jam.OrionJamContent;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.jam.commons.enums.OrionConflictType;
import com.disney.wdpro.ma.orion.ui.jam.commons.providers.OrionGuestDefaultSortingProvider;
import com.disney.wdpro.ma.orion.ui.jam.config.OrionJamScreenConfig;
import com.disney.wdpro.ma.orion.ui.jam.models.OrionJamConflictResolutionTransformer;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.extensions.MACouchbaseStringExtensions;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.ma.support.jam.MAJamSectionMapper;
import com.disney.wdpro.ma.support.jam.models.MAJamSection;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\b\u0007\u0018\u00002\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001j\u0002`\u00062\u00020\u0007B\u0019\b\u0007\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJY\u0010\u0018\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00160\u0015j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0016`\u00172\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0019JA\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00160\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001dR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/jam/OrionSelectionJamSectionMapper;", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionMapper;", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamContent;", "Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamScreenConfig;", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "Lcom/disney/wdpro/ma/orion/ui/jam/di/MAOrionJamSectionMapper;", "Lcom/disney/wdpro/ma/support/couchbase/extensions/MACouchbaseStringExtensions;", "Lcom/disney/wdpro/ma/orion/ui/jam/commons/providers/OrionGuestDefaultSortingProvider;", "sortingProvider", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/jam/commons/providers/OrionGuestDefaultSortingProvider;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/orion/ui/jam/commons/enums/OrionConflictType;", "conflictType", "", MooPath.PATH_GUESTS, "content", "screenConfig", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getJAMSection", "(Lcom/disney/wdpro/ma/orion/ui/jam/commons/enums/OrionConflictType;Ljava/util/List;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamContent;Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamScreenConfig;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;)Lcom/disney/wdpro/ma/support/core/result/Result;", "", "map", "(Ljava/util/Set;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/jam/OrionJamContent;Lcom/disney/wdpro/ma/orion/ui/jam/config/OrionJamScreenConfig;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;)Ljava/util/List;", "Lcom/disney/wdpro/ma/orion/ui/jam/commons/providers/OrionGuestDefaultSortingProvider;", "Lcom/disney/wdpro/analytics/o;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionSelectionJamSectionMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionSelectionJamSectionMapper.kt\ncom/disney/wdpro/ma/orion/ui/jam/OrionSelectionJamSectionMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,112:1\n1491#2:113\n1516#2,3:114\n1519#2,3:124\n774#2:145\n865#2,2:146\n1563#2:148\n1634#2,3:149\n1563#2:154\n1634#2,3:155\n382#3,7:117\n561#3:127\n546#3,6:128\n536#3:134\n521#3,6:135\n126#4:141\n153#4,3:142\n27#5,2:152\n29#5,3:158\n*S KotlinDebug\n*F\n+ 1 OrionSelectionJamSectionMapper.kt\ncom/disney/wdpro/ma/orion/ui/jam/OrionSelectionJamSectionMapper\n*L\n37#1:113\n37#1:114,3\n37#1:124,3\n46#1:145\n46#1:146,2\n48#1:148\n48#1:149,3\n107#1:154\n107#1:155,3\n37#1:117,7\n39#1:127\n39#1:128,6\n41#1:134\n41#1:135,6\n43#1:141\n43#1:142,3\n60#1:152,2\n60#1:158,3\n*E\n"})
public final class OrionSelectionJamSectionMapper implements MAJamSectionMapper<OrionGuestModel, OrionJamContent, OrionJamScreenConfig, OrionProductType>, MACouchbaseStringExtensions {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionGuestDefaultSortingProvider sortingProvider;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrionProductType.values().length];
            try {
                iArr[OrionProductType.INDIVIDUAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionProductType.FLEX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public OrionSelectionJamSectionMapper(@NotNull OrionGuestDefaultSortingProvider orionGuestDefaultSortingProvider, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(orionGuestDefaultSortingProvider, "sortingProvider");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.sortingProvider = orionGuestDefaultSortingProvider;
        this.crashHelper = oVar;
    }

    private final Result<MAJamSection<OrionGuestModel>> getJAMSection(OrionConflictType conflictType, List<OrionGuestModel> guests, OrionJamContent content, OrionJamScreenConfig screenConfig, OrionProductType productType) {
        MAHyperionButton.Style styleValueOf;
        TextWithAccessibility title;
        TextWithAccessibility description;
        List listEmptyList;
        List resolutions;
        o oVar = this.crashHelper;
        try {
            try {
                styleValueOf = MAHyperionButton.Style.valueOf(content.getRemoveButtonStyle());
            } catch (IllegalArgumentException e) {
                this.crashHelper.recordHandledException(e);
                styleValueOf = MAHyperionButton.Style.SECONDARY;
            }
            MAHyperionButton.Style style = styleValueOf;
            OrionJamContent.OrionJamConflictTypeDetailsContent orionJamConflictTypeDetailsContent = (OrionJamContent.OrionJamConflictTypeDetailsContent) content.getConflictTypes().get(conflictType.getType());
            if (Intrinsics.areEqual(conflictType.getType(), "ELIGIBLE")) {
                title = content.getConflictsResolvedState().getSectionTitle();
            } else {
                title = (orionJamConflictTypeDetailsContent != null ? orionJamConflictTypeDetailsContent.getTitle() : null) != null ? orionJamConflictTypeDetailsContent.getTitle() : TextWithAccessibility.Companion.empty();
            }
            TextWithAccessibility textWithAccessibility = title;
            if (Intrinsics.areEqual(conflictType.getType(), "ELIGIBLE")) {
                int i = WhenMappings.$EnumSwitchMapping$0[productType.ordinal()];
                if (i == 1) {
                    description = content.getConflictsResolvedState().getSectionDescription().getIndividualDescription();
                } else if (i != 2) {
                    this.crashHelper.recordHandledException(new Exception("Product type (" + productType + ") does not have a description"));
                    description = new TextWithAccessibility("", "");
                } else {
                    description = content.getConflictsResolvedState().getSectionDescription().getFlexDescription();
                }
            } else {
                description = (orionJamConflictTypeDetailsContent != null ? orionJamConflictTypeDetailsContent.getDescription() : null) != null ? orionJamConflictTypeDetailsContent.getDescription() : TextWithAccessibility.Companion.empty();
            }
            TextWithAccessibility textWithAccessibility2 = description;
            OrionJamConflictResolutionTransformer orionJamConflictResolutionTransformer = new OrionJamConflictResolutionTransformer();
            List listSortedWith = CollectionsKt.sortedWith(guests, this.sortingProvider.getSortingComparator());
            TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(MACouchbaseStringExtensions.replacePlurals$default(this, textWithAccessibility2.getText(), guests.size(), (String) null, 2, (Object) null), MACouchbaseStringExtensions.replacePlurals$default(this, textWithAccessibility2.getAccessibilityText(), guests.size(), (String) null, 2, (Object) null));
            TextWithAccessibility removeButtonCTA = content.getRemoveButtonCTA();
            MAAssetType guestSetIcon = content.getConflictsResolvedState().getGuestSetIcon();
            if (orionJamConflictTypeDetailsContent == null || (resolutions = orionJamConflictTypeDetailsContent.getResolutions()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                List list = resolutions;
                listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    listEmptyList.add(orionJamConflictResolutionTransformer.invoke((OrionJamContent.OrionJamConflictResolutionContent) it.next()));
                }
            }
            return new Result.Success(new MAJamSection(conflictType, listSortedWith, textWithAccessibility, accessibilityText, removeButtonCTA, style, guestSetIcon, listEmptyList, screenConfig.getRemoveGuestsButtonLayoutPosition()));
        } catch (Exception e2) {
            oVar.recordHandledException(e2);
            return new Result.Failure(e2);
        }
    }

    public /* bridge */ /* synthetic */ List map(Set set, Object obj, Object obj2, Object obj3) {
        return map((Set<OrionGuestModel>) set, (OrionJamContent) obj, (OrionJamScreenConfig) obj2, (OrionProductType) obj3);
    }

    @NotNull
    public /* bridge */ String replacePlurals(@NotNull String str, int i, @NotNull String str2) {
        return super.replacePlurals(str, i, str2);
    }

    @NotNull
    public List<MAJamSection<OrionGuestModel>> map(@NotNull Set<OrionGuestModel> guests, @NotNull OrionJamContent content, @NotNull OrionJamScreenConfig screenConfig, @NotNull OrionProductType productType) {
        Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(screenConfig, "screenConfig");
        Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : guests) {
            OrionConflictType conflictType = ((OrionGuestModel) obj).getConflictType();
            String type = conflictType != null ? conflictType.getType() : null;
            Object arrayList = linkedHashMap.get(type);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(type, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (entry.getKey() != null) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!screenConfig.getHasAllSetSection()) {
                String str = (String) entry2.getKey();
                if (str == null) {
                    str = "ELIGIBLE";
                }
                if (!Intrinsics.areEqual(str, "ELIGIBLE")) {
                }
            }
            linkedHashMap3.put(entry2.getKey(), entry2.getValue());
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap3.size());
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str2 = (String) entry3.getKey();
            if (str2 == null) {
                str2 = "ELIGIBLE";
            }
            OrionSelectionJamSectionMapper orionSelectionJamSectionMapper = this;
            arrayList2.add(orionSelectionJamSectionMapper.getJAMSection(new OrionConflictType(str2), (List) entry3.getValue(), content, screenConfig, productType));
            this = orionSelectionJamSectionMapper;
        }
        ArrayList<Result.Success> arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (((Result) obj2) instanceof Result.Success) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        for (Result.Success success : arrayList3) {
            Intrinsics.checkNotNull(success, "null cannot be cast to non-null type com.disney.wdpro.ma.support.core.result.Result.Success<com.disney.wdpro.ma.support.jam.models.MAJamSection<com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel>>");
            arrayList4.add((MAJamSection) success.getData());
        }
        return CollectionsKt.toMutableList(arrayList4);
    }
}
