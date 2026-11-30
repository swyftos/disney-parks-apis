package com.disney.wdpro.ma.support.couchbase.plan_data;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.plan_data.model.MAPlanData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/model/MAPlanData;", "Lcom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataContent;", "<init>", "()V", "map", "input", "ma-couchbase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAPlanDataContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAPlanDataContentMapper.kt\ncom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataContentMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,55:1\n1617#2,9:56\n1869#2:65\n1563#2:66\n1634#2,3:67\n1870#2:71\n1626#2:72\n1563#2:73\n1634#2,2:74\n1563#2:76\n1634#2,2:77\n1563#2:79\n1634#2,3:80\n1636#2:83\n1636#2:84\n1#3:70\n*S KotlinDebug\n*F\n+ 1 MAPlanDataContentMapper.kt\ncom/disney/wdpro/ma/support/couchbase/plan_data/MAPlanDataContentMapper\n*L\n16#1:56,9\n16#1:65\n18#1:66\n18#1:67,3\n16#1:71\n16#1:72\n33#1:73\n33#1:74,2\n34#1:76\n34#1:77,2\n37#1:79\n37#1:80,3\n34#1:83\n33#1:84\n16#1:70\n*E\n"})
public final class MAPlanDataContentMapper implements ModelMapper<MAPlanData, MAPlanDataContent> {
    @Inject
    public MAPlanDataContentMapper() {
    }

    @NotNull
    public MAPlanDataContent map(@NotNull MAPlanData input) {
        List listEmptyList;
        List listEmptyList2;
        ArrayList arrayList;
        ArrayList arrayList2;
        List listEmptyList3;
        MAPlanDataContent.MAPlanDataProduct mAPlanDataProduct;
        Intrinsics.checkNotNullParameter(input, "input");
        List<MAPlanData.TitusInvoiceData> titusInvoiceData = input.getTitusInvoiceData();
        if (titusInvoiceData != null) {
            listEmptyList = new ArrayList();
            for (MAPlanData.TitusInvoiceData titusInvoiceData2 : titusInvoiceData) {
                MAPlanData.TitusInvoiceData.Product product = titusInvoiceData2.getProduct();
                if (product == null) {
                    mAPlanDataProduct = null;
                } else {
                    List<MAPlanData.TitusInvoiceData.Guest> guestIds = titusInvoiceData2.getGuestIds();
                    if (guestIds != null) {
                        List<MAPlanData.TitusInvoiceData.Guest> list = guestIds;
                        listEmptyList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        for (MAPlanData.TitusInvoiceData.Guest guest : list) {
                            String value = guest.getValue();
                            if (value == null) {
                                value = "";
                            }
                            String type = guest.getType();
                            if (type == null) {
                                type = "";
                            }
                            listEmptyList3.add(new MAPlanDataContent.MAPlanDataGuestIdentifier(value, type));
                        }
                    } else {
                        listEmptyList3 = CollectionsKt.emptyList();
                    }
                    List list2 = listEmptyList3;
                    String productId = product.getProductId();
                    String str = productId == null ? "" : productId;
                    String productType = product.getProductType();
                    String str2 = productType == null ? "" : productType;
                    String productSubtype = product.getProductSubtype();
                    String str3 = productSubtype == null ? "" : productSubtype;
                    String productDate = titusInvoiceData2.getProductDate();
                    mAPlanDataProduct = new MAPlanDataContent.MAPlanDataProduct(str, str2, str3, productDate == null ? "" : productDate, list2);
                }
                if (mAPlanDataProduct != null) {
                    listEmptyList.add(mAPlanDataProduct);
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<MAPlanData.EntitlementsData> levelnEntitlementsData = input.getLevelnEntitlementsData();
        if (levelnEntitlementsData != null) {
            List<MAPlanData.EntitlementsData> list3 = levelnEntitlementsData;
            listEmptyList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            for (MAPlanData.EntitlementsData entitlementsData : list3) {
                List<MAPlanData.EntitlementsData.Product> levelNProducts = entitlementsData.getLevelNProducts();
                if (levelNProducts != null) {
                    List<MAPlanData.EntitlementsData.Product> list4 = levelNProducts;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                    for (MAPlanData.EntitlementsData.Product product2 : list4) {
                        String type2 = product2.getType();
                        List<MAPlanData.EntitlementsData.Product.Feature> features = product2.getFeatures();
                        if (features != null) {
                            List<MAPlanData.EntitlementsData.Product.Feature> list5 = features;
                            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                            Iterator<T> it = list5.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(new MAPlanDataContent.MAEntitlementsData.MAEntitlementsProduct.Feature(((MAPlanData.EntitlementsData.Product.Feature) it.next()).getType()));
                            }
                        } else {
                            arrayList2 = null;
                        }
                        arrayList.add(new MAPlanDataContent.MAEntitlementsData.MAEntitlementsProduct(type2, arrayList2));
                    }
                } else {
                    arrayList = null;
                }
                listEmptyList2.add(new MAPlanDataContent.MAEntitlementsData(entitlementsData.getEntitlementType(), arrayList));
            }
        } else {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        return new MAPlanDataContent(listEmptyList, listEmptyList2);
    }
}
