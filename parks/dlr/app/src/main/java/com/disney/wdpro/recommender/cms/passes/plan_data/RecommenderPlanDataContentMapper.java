package com.disney.wdpro.recommender.cms.passes.plan_data;

import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.database.dto.model.dashboard.RecommenderPlanDataData;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00132\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0013B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000bH\u0007J&\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/RecommenderPlanDataData;", "Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataContent;", "parkAppConfiguration", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "<init>", "(Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;)V", "map", "input", "getAdditionalMultiPassProductOnDLR", "", "Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataContent$PlanDataProduct;", "levelnEntitlementsData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/RecommenderPlanDataData$EntitlementsData;", "getBenefits", "", RecommenderThemerConstants.TYPE, "Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataContent$EntitlementType;", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderPlanDataContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderPlanDataContentMapper.kt\ncom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataContentMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n1617#2,9:93\n1869#2:102\n1563#2:103\n1634#2,3:104\n1870#2:108\n1626#2:109\n774#2:110\n865#2,2:111\n1563#2:113\n1634#2,2:114\n774#2:116\n865#2,2:117\n1563#2:119\n1634#2,3:120\n1636#2:123\n295#2,2:124\n1563#2:126\n1634#2,3:127\n1#3:107\n*S KotlinDebug\n*F\n+ 1 RecommenderPlanDataContentMapper.kt\ncom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataContentMapper\n*L\n20#1:93,9\n20#1:102\n22#1:103\n22#1:104,3\n20#1:108\n20#1:109\n54#1:110\n54#1:111,2\n55#1:113\n55#1:114,2\n57#1:116\n57#1:117,2\n58#1:119\n58#1:120,3\n55#1:123\n79#1:124,2\n81#1:126\n81#1:127,3\n20#1:107\n*E\n"})
public final class RecommenderPlanDataContentMapper implements ModelMapper<RecommenderPlanDataData, RecommenderPlanDataContent> {

    @NotNull
    private static final String ENTITLEMENT_TYPE_GENIE_PLUS = "GeniePlus";

    @NotNull
    private static final String MULTI_PASS_DLR_SUBTYPE = "EXABDL";

    @NotNull
    private static final String MULTI_PASS_DLR_TYPE = "EXA";

    @NotNull
    private final MAParkAppConfiguration parkAppConfiguration;

    @Inject
    public RecommenderPlanDataContentMapper(@NotNull MAParkAppConfiguration mAParkAppConfiguration) {
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "parkAppConfiguration");
        this.parkAppConfiguration = mAParkAppConfiguration;
    }

    private final List<String> getBenefits(List<RecommenderPlanDataData.EntitlementsData> levelnEntitlementsData, RecommenderPlanDataContent.EntitlementType type) {
        Object next;
        List<RecommenderPlanDataData.EntitlementsData.Product> levelNProducts;
        RecommenderPlanDataData.EntitlementsData.Product product;
        List<RecommenderPlanDataData.EntitlementsData.Product.Feature> features;
        if (levelnEntitlementsData != null) {
            Iterator<T> it = levelnEntitlementsData.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((RecommenderPlanDataData.EntitlementsData) next).getEntitlementType(), type.getKey()));
            RecommenderPlanDataData.EntitlementsData entitlementsData = (RecommenderPlanDataData.EntitlementsData) next;
            if (entitlementsData != null && (levelNProducts = entitlementsData.getLevelNProducts()) != null && (product = (RecommenderPlanDataData.EntitlementsData.Product) CollectionsKt.firstOrNull(levelNProducts)) != null && (features = product.getFeatures()) != null) {
                List<RecommenderPlanDataData.EntitlementsData.Product.Feature> list = features;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    String type2 = ((RecommenderPlanDataData.EntitlementsData.Product.Feature) it2.next()).getType();
                    if (type2 == null) {
                        type2 = "";
                    }
                    arrayList.add(type2);
                }
                return arrayList;
            }
        }
        return CollectionsKt.emptyList();
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00de  */
    @NotNull
    public final List<RecommenderPlanDataContent.PlanDataProduct> getAdditionalMultiPassProductOnDLR(@Nullable List<RecommenderPlanDataData.EntitlementsData> levelnEntitlementsData) {
        List listEmptyList;
        String str;
        String str2;
        if (!this.parkAppConfiguration.isDLR()) {
            return new ArrayList();
        }
        if (levelnEntitlementsData == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList<RecommenderPlanDataData.EntitlementsData> arrayList = new ArrayList();
        for (Object obj : levelnEntitlementsData) {
            if (Intrinsics.areEqual(((RecommenderPlanDataData.EntitlementsData) obj).getEntitlementType(), "GeniePlus")) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (RecommenderPlanDataData.EntitlementsData entitlementsData : arrayList) {
            List<RecommenderPlanDataData.EntitlementsData.ExternalReference> externalReferences = entitlementsData.getExternalReferences();
            if (externalReferences != null) {
                ArrayList<RecommenderPlanDataData.EntitlementsData.ExternalReference> arrayList3 = new ArrayList();
                for (Object obj2 : externalReferences) {
                    if (Intrinsics.areEqual(((RecommenderPlanDataData.EntitlementsData.ExternalReference) obj2).getKey(), RecommenderPlanDataData.TICKET_VISUAL_ID)) {
                        arrayList3.add(obj2);
                    }
                }
                listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                for (RecommenderPlanDataData.EntitlementsData.ExternalReference externalReference : arrayList3) {
                    String value = externalReference.getValue();
                    if (value == null) {
                        value = "";
                    }
                    String key = externalReference.getKey();
                    if (key == null) {
                        key = "";
                    }
                    listEmptyList.add(new RecommenderPlanDataContent.PlanDataGuestIdentifier(value, key));
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            List list = listEmptyList;
            String startDateTime = entitlementsData.getStartDateTime();
            if (startDateTime != null) {
                String strSubstring = startDateTime.substring(0, 10);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                if (strSubstring == null) {
                    str = "";
                } else {
                    str = strSubstring;
                }
            } else {
                str = "";
            }
            String endDateTime = entitlementsData.getEndDateTime();
            if (endDateTime != null) {
                String strSubstring2 = endDateTime.substring(0, 10);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                if (strSubstring2 == null) {
                    str2 = "";
                } else {
                    str2 = strSubstring2;
                }
            } else {
                str2 = "";
            }
            arrayList2.add(new RecommenderPlanDataContent.PlanDataProduct("", MULTI_PASS_DLR_TYPE, MULTI_PASS_DLR_SUBTYPE, str, str2, list));
        }
        return arrayList2;
    }

    @NotNull
    public RecommenderPlanDataContent map(@NotNull RecommenderPlanDataData input) {
        Collection collectionEmptyList;
        List listEmptyList;
        RecommenderPlanDataContent.PlanDataProduct planDataProduct;
        Intrinsics.checkNotNullParameter(input, "input");
        List<RecommenderPlanDataData.TitusInvoiceData> titusInvoiceData = input.getTitusInvoiceData();
        if (titusInvoiceData != null) {
            collectionEmptyList = new ArrayList();
            for (RecommenderPlanDataData.TitusInvoiceData titusInvoiceData2 : titusInvoiceData) {
                RecommenderPlanDataData.TitusInvoiceData.Product product = titusInvoiceData2.getProduct();
                if (product == null) {
                    planDataProduct = null;
                } else {
                    List<RecommenderPlanDataData.TitusInvoiceData.Guest> guestIds = titusInvoiceData2.getGuestIds();
                    if (guestIds != null) {
                        List<RecommenderPlanDataData.TitusInvoiceData.Guest> list = guestIds;
                        listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        for (RecommenderPlanDataData.TitusInvoiceData.Guest guest : list) {
                            String value = guest.getValue();
                            if (value == null) {
                                value = "";
                            }
                            String type = guest.getType();
                            if (type == null) {
                                type = "";
                            }
                            listEmptyList.add(new RecommenderPlanDataContent.PlanDataGuestIdentifier(value, type));
                        }
                    } else {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    List list2 = listEmptyList;
                    String productId = product.getProductId();
                    String str = productId == null ? "" : productId;
                    String productType = product.getProductType();
                    String str2 = productType == null ? "" : productType;
                    String productSubtype = product.getProductSubtype();
                    String str3 = productSubtype == null ? "" : productSubtype;
                    String productDate = titusInvoiceData2.getProductDate();
                    String str4 = productDate == null ? "" : productDate;
                    String productEndDate = titusInvoiceData2.getProductEndDate();
                    planDataProduct = new RecommenderPlanDataContent.PlanDataProduct(str, str2, str3, str4, productEndDate == null ? "" : productEndDate, list2);
                }
                if (planDataProduct != null) {
                    collectionEmptyList.add(planDataProduct);
                }
            }
        } else {
            collectionEmptyList = CollectionsKt.emptyList();
        }
        return new RecommenderPlanDataContent(CollectionsKt.plus(collectionEmptyList, getAdditionalMultiPassProductOnDLR(input.getLevelnEntitlementsData())), getBenefits(input.getLevelnEntitlementsData(), RecommenderPlanDataContent.EntitlementType.PREMIER), getBenefits(input.getLevelnEntitlementsData(), RecommenderPlanDataContent.EntitlementType.MULTI_PASS));
    }
}
