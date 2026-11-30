package com.disney.wdpro.opp.dine.common;

import android.util.Patterns;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OppDisclaimer;
import com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuDisclaimerDA;
import com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuFooterDisclaimer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0018B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J8\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0002J/\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00102\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007H\u0002¢\u0006\u0002\u0010\u0016J\u000e\u0010\u0017\u001a\u00020\b*\u0004\u0018\u00010\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/opp/dine/util/MenuFooterDisclaimerMapper;", OppStringUtils.EMPTY_STRING, "localMenuDisclaimerProvider", "Lcom/disney/wdpro/opp/dine/util/LocalMenuDisclaimerProvider;", "<init>", "(Lcom/disney/wdpro/opp/dine/util/LocalMenuDisclaimerProvider;)V", "mapDisclaimerToRecyclerModel", OppStringUtils.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuDisclaimerDA$Model;", "disclaimers", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OppDisclaimer;", "footerConfiguration", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuFooterDisclaimer;", "disabledDisclaimers", OppStringUtils.EMPTY_STRING, "hasLinkOnContent", OppStringUtils.EMPTY_STRING, "text", "shouldAddLocalMenuDisclaimer", "id", "Lcom/disney/wdpro/opp/dine/util/MenuFooterDisclaimerMapper$MenuDisclaimerId;", "isLocallyEnabled", "(Lcom/disney/wdpro/opp/dine/util/MenuFooterDisclaimerMapper$MenuDisclaimerId;Ljava/lang/Boolean;Ljava/util/List;)Z", "toRecyclerModel", "MenuDisclaimerId", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenuFooterDisclaimerMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuFooterDisclaimerMapper.kt\ncom/disney/wdpro/opp/dine/util/MenuFooterDisclaimerMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,245:1\n774#2:246\n865#2,2:247\n1563#2:249\n1634#2,3:250\n1011#2,2:253\n774#2:255\n865#2,2:256\n1563#2:258\n1634#2,3:259\n1011#2,2:262\n774#2:264\n865#2,2:265\n1563#2:267\n1634#2,3:268\n1011#2,2:271\n774#2:273\n865#2,2:274\n1563#2:276\n1634#2,3:277\n1011#2,2:280\n*S KotlinDebug\n*F\n+ 1 MenuFooterDisclaimerMapper.kt\ncom/disney/wdpro/opp/dine/util/MenuFooterDisclaimerMapper\n*L\n52#1:246\n52#1:247,2\n56#1:249\n56#1:250,3\n59#1:253,2\n123#1:255\n123#1:256,2\n128#1:258\n128#1:259,3\n131#1:262,2\n154#1:264\n154#1:265,2\n157#1:267\n157#1:268,3\n160#1:271,2\n196#1:273\n196#1:274,2\n200#1:276\n200#1:277,3\n203#1:280,2\n*E\n"})
public final class MenuFooterDisclaimerMapper {
    public static final int $stable = 8;

    @NotNull
    private final LocalMenuDisclaimerProvider localMenuDisclaimerProvider;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/util/MenuFooterDisclaimerMapper$MenuDisclaimerId;", OppStringUtils.EMPTY_STRING, "<init>", "(Ljava/lang/String;I)V", "MickeyCheck", "SpecialDietary", "AllergyProcessRestaurant", "CookToOrder", "AllergyProcessMerchandise", "PlantBased", "Alcohol", "Prop65Restaurant", "Prop65Alcohol", "DiningPlanRestaurant", "DiningPlanMerchandise", "SalesTaxExclusive", "SalesTaxInclusive", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum MenuDisclaimerId {
        MickeyCheck,
        SpecialDietary,
        AllergyProcessRestaurant,
        CookToOrder,
        AllergyProcessMerchandise,
        PlantBased,
        Alcohol,
        Prop65Restaurant,
        Prop65Alcohol,
        DiningPlanRestaurant,
        DiningPlanMerchandise,
        SalesTaxExclusive,
        SalesTaxInclusive;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<MenuDisclaimerId> getEntries() {
            return $ENTRIES;
        }
    }

    @Inject
    public MenuFooterDisclaimerMapper(@NotNull LocalMenuDisclaimerProvider localMenuDisclaimerProvider) {
        Intrinsics.checkNotNullParameter(localMenuDisclaimerProvider, "localMenuDisclaimerProvider");
        this.localMenuDisclaimerProvider = localMenuDisclaimerProvider;
    }

    private final boolean hasLinkOnContent(String text) {
        if (text == null || text.length() == 0) {
            return false;
        }
        Matcher matcher = Patterns.WEB_URL.matcher(text);
        Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
        return matcher.find();
    }

    private final boolean shouldAddLocalMenuDisclaimer(MenuDisclaimerId id, Boolean isLocallyEnabled, List<String> disabledDisclaimers) {
        return Intrinsics.areEqual(isLocallyEnabled, Boolean.TRUE) && disabledDisclaimers != null && (disabledDisclaimers.contains(id.name()) ^ true);
    }

    private final MenuDisclaimerDA.Model toRecyclerModel(OppDisclaimer oppDisclaimer) {
        String title = oppDisclaimer != null ? oppDisclaimer.getTitle() : null;
        String str = OppStringUtils.EMPTY_STRING;
        if (title == null) {
            title = OppStringUtils.EMPTY_STRING;
        }
        String text = oppDisclaimer != null ? oppDisclaimer.getText() : null;
        if (text == null) {
            text = OppStringUtils.EMPTY_STRING;
        }
        String mediaUrl = oppDisclaimer != null ? oppDisclaimer.getMediaUrl() : null;
        if (mediaUrl != null) {
            str = mediaUrl;
        }
        return new MenuDisclaimerDA.Model(title, text, str, 0, 8, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final List<MenuDisclaimerDA.Model> mapDisclaimerToRecyclerModel(@Nullable List<OppDisclaimer> disclaimers, @Nullable MenuFooterDisclaimer footerConfiguration, @Nullable List<String> disabledDisclaimers) {
        List listEmptyList;
        List listEmptyList2;
        List listEmptyList3;
        ArrayList arrayList = new ArrayList();
        List listEmptyList4 = null;
        if (shouldAddLocalMenuDisclaimer(MenuDisclaimerId.MickeyCheck, footerConfiguration != null ? Boolean.valueOf(footerConfiguration.getWithDisneyCheck()) : null, disabledDisclaimers)) {
            arrayList.add(this.localMenuDisclaimerProvider.getMickeyCheck$opp_dine_ui_release());
        }
        if (disclaimers != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : disclaimers) {
                OppDisclaimer oppDisclaimer = (OppDisclaimer) obj;
                String mediaUrl = oppDisclaimer != null ? oppDisclaimer.getMediaUrl() : null;
                if (mediaUrl != null && mediaUrl.length() != 0) {
                    String text = oppDisclaimer != null ? oppDisclaimer.getText() : null;
                    if (text != null && text.length() != 0) {
                        String title = oppDisclaimer != null ? oppDisclaimer.getTitle() : null;
                        if (title != null && title.length() != 0) {
                            arrayList2.add(obj);
                        }
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(toRecyclerModel((OppDisclaimer) it.next()));
            }
            listEmptyList = CollectionsKt.toList(arrayList3);
        } else {
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        arrayList.addAll(listEmptyList);
        if (arrayList.size() > 1) {
            CollectionsKt.sortWith(arrayList, new Comparator() { // from class: com.disney.wdpro.opp.dine.util.MenuFooterDisclaimerMapper$mapDisclaimerToRecyclerModel$$inlined$sortBy$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((MenuDisclaimerDA.Model) t).getMessage(), ((MenuDisclaimerDA.Model) t2).getMessage());
                }
            });
        }
        ArrayList arrayList4 = new ArrayList();
        if (shouldAddLocalMenuDisclaimer(MenuDisclaimerId.SpecialDietary, footerConfiguration != null ? Boolean.valueOf(footerConfiguration.getWithMOAllergies()) : null, disabledDisclaimers)) {
            arrayList4.add(this.localMenuDisclaimerProvider.getSpecialDietaryRestaurant$opp_dine_ui_release());
        }
        if (shouldAddLocalMenuDisclaimer(MenuDisclaimerId.AllergyProcessRestaurant, footerConfiguration != null ? Boolean.valueOf(footerConfiguration.getWithMOAllergies()) : null, disabledDisclaimers)) {
            arrayList4.add(this.localMenuDisclaimerProvider.getAllergyProcessRestaurant$opp_dine_ui_release());
        }
        if (shouldAddLocalMenuDisclaimer(MenuDisclaimerId.AllergyProcessMerchandise, footerConfiguration != null ? Boolean.valueOf(footerConfiguration.getWithMerchandiseAllergies()) : null, disabledDisclaimers)) {
            arrayList4.add(this.localMenuDisclaimerProvider.getMerchAllergies$opp_dine_ui_release());
        }
        if (shouldAddLocalMenuDisclaimer(MenuDisclaimerId.PlantBased, footerConfiguration != null ? Boolean.valueOf(footerConfiguration.getWithPlantBasedDisclaimer()) : null, disabledDisclaimers)) {
            arrayList4.add(this.localMenuDisclaimerProvider.getPlantBased$opp_dine_ui_release());
        }
        if (shouldAddLocalMenuDisclaimer(MenuDisclaimerId.Alcohol, footerConfiguration != null ? Boolean.valueOf(footerConfiguration.getWithAlcohol()) : null, disabledDisclaimers)) {
            arrayList4.add(this.localMenuDisclaimerProvider.getAlcohol$opp_dine_ui_release());
        }
        if (shouldAddLocalMenuDisclaimer(MenuDisclaimerId.DiningPlanRestaurant, footerConfiguration != null ? Boolean.valueOf(footerConfiguration.getWithDinePlanPolicy()) : null, disabledDisclaimers)) {
            arrayList4.add(this.localMenuDisclaimerProvider.getDinePlan$opp_dine_ui_release());
        }
        if (shouldAddLocalMenuDisclaimer(MenuDisclaimerId.DiningPlanMerchandise, footerConfiguration != null ? Boolean.valueOf(footerConfiguration.getWithMerchandiseDinePlanPolicy()) : null, disabledDisclaimers)) {
            arrayList4.add(this.localMenuDisclaimerProvider.getMerchDinePlan$opp_dine_ui_release());
        }
        if (disclaimers != null) {
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : disclaimers) {
                OppDisclaimer oppDisclaimer2 = (OppDisclaimer) obj2;
                String mediaUrl2 = oppDisclaimer2 != null ? oppDisclaimer2.getMediaUrl() : null;
                if (mediaUrl2 == null || mediaUrl2.length() == 0) {
                    String title2 = oppDisclaimer2 != null ? oppDisclaimer2.getTitle() : null;
                    if (title2 != null && title2.length() != 0) {
                        String text2 = oppDisclaimer2 != null ? oppDisclaimer2.getText() : null;
                        if (text2 != null && text2.length() != 0) {
                            if (!hasLinkOnContent(oppDisclaimer2 != null ? oppDisclaimer2.getText() : null)) {
                                arrayList5.add(obj2);
                            }
                        }
                    }
                }
            }
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
            Iterator it2 = arrayList5.iterator();
            while (it2.hasNext()) {
                arrayList6.add(toRecyclerModel((OppDisclaimer) it2.next()));
            }
            listEmptyList2 = CollectionsKt.toList(arrayList6);
        } else {
            listEmptyList2 = null;
        }
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        arrayList4.addAll(listEmptyList2);
        if (arrayList4.size() > 1) {
            CollectionsKt.sortWith(arrayList4, new Comparator() { // from class: com.disney.wdpro.opp.dine.util.MenuFooterDisclaimerMapper$mapDisclaimerToRecyclerModel$$inlined$sortBy$2
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((MenuDisclaimerDA.Model) t).getMessage(), ((MenuDisclaimerDA.Model) t2).getMessage());
                }
            });
        }
        arrayList.addAll(arrayList4);
        ArrayList arrayList7 = new ArrayList();
        if (shouldAddLocalMenuDisclaimer(MenuDisclaimerId.Prop65Restaurant, footerConfiguration != null ? Boolean.valueOf(footerConfiguration.getWithProp65Disclaimer()) : null, disabledDisclaimers)) {
            arrayList7.add(this.localMenuDisclaimerProvider.getProp65Restaurant$opp_dine_ui_release());
        }
        if (shouldAddLocalMenuDisclaimer(MenuDisclaimerId.Prop65Alcohol, footerConfiguration != null ? Boolean.valueOf(footerConfiguration.getWithProp65Disclaimer()) : null, disabledDisclaimers)) {
            arrayList7.add(this.localMenuDisclaimerProvider.getProp65Alcohol$opp_dine_ui_release());
        }
        if (disclaimers != null) {
            ArrayList arrayList8 = new ArrayList();
            for (Object obj3 : disclaimers) {
                OppDisclaimer oppDisclaimer3 = (OppDisclaimer) obj3;
                String text3 = oppDisclaimer3 != null ? oppDisclaimer3.getText() : null;
                if (text3 != null && text3.length() != 0) {
                    if (hasLinkOnContent(oppDisclaimer3 != null ? oppDisclaimer3.getText() : null)) {
                        arrayList8.add(obj3);
                    }
                }
            }
            ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList8, 10));
            Iterator it3 = arrayList8.iterator();
            while (it3.hasNext()) {
                arrayList9.add(toRecyclerModel((OppDisclaimer) it3.next()));
            }
            listEmptyList3 = CollectionsKt.toList(arrayList9);
        } else {
            listEmptyList3 = null;
        }
        if (listEmptyList3 == null) {
            listEmptyList3 = CollectionsKt.emptyList();
        }
        arrayList7.addAll(listEmptyList3);
        if (arrayList7.size() > 1) {
            CollectionsKt.sortWith(arrayList7, new Comparator() { // from class: com.disney.wdpro.opp.dine.util.MenuFooterDisclaimerMapper$mapDisclaimerToRecyclerModel$$inlined$sortBy$3
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((MenuDisclaimerDA.Model) t).getMessage(), ((MenuDisclaimerDA.Model) t2).getMessage());
                }
            });
        }
        arrayList.addAll(arrayList7);
        ArrayList arrayList10 = new ArrayList();
        if (shouldAddLocalMenuDisclaimer(MenuDisclaimerId.CookToOrder, footerConfiguration != null ? Boolean.valueOf(footerConfiguration.getWithMOAllergies()) : null, disabledDisclaimers)) {
            arrayList10.add(this.localMenuDisclaimerProvider.getCookToOrder$opp_dine_ui_release());
        }
        if (footerConfiguration != null && footerConfiguration.getWithSalesTax()) {
            if (footerConfiguration.getSalesTaxIncluded()) {
                if (shouldAddLocalMenuDisclaimer(MenuDisclaimerId.SalesTaxInclusive, Boolean.valueOf(footerConfiguration.getSalesTaxIncluded()), disabledDisclaimers)) {
                    arrayList10.add(this.localMenuDisclaimerProvider.getSalesTaxIncluded$opp_dine_ui_release());
                }
            } else if (shouldAddLocalMenuDisclaimer(MenuDisclaimerId.SalesTaxExclusive, Boolean.valueOf(!footerConfiguration.getSalesTaxIncluded()), disabledDisclaimers)) {
                arrayList10.add(this.localMenuDisclaimerProvider.getSalesTax$opp_dine_ui_release());
            }
        }
        if (disclaimers != null) {
            ArrayList arrayList11 = new ArrayList();
            for (Object obj4 : disclaimers) {
                OppDisclaimer oppDisclaimer4 = (OppDisclaimer) obj4;
                String text4 = oppDisclaimer4 != null ? oppDisclaimer4.getText() : null;
                if (text4 != null && text4.length() != 0) {
                    String title3 = oppDisclaimer4 != null ? oppDisclaimer4.getTitle() : null;
                    if (title3 == null || title3.length() == 0) {
                        String mediaUrl3 = oppDisclaimer4 != null ? oppDisclaimer4.getMediaUrl() : null;
                        if (mediaUrl3 == null || mediaUrl3.length() == 0) {
                            arrayList11.add(obj4);
                        }
                    }
                }
            }
            ArrayList arrayList12 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList11, 10));
            Iterator it4 = arrayList11.iterator();
            while (it4.hasNext()) {
                arrayList12.add(toRecyclerModel((OppDisclaimer) it4.next()));
            }
            listEmptyList4 = CollectionsKt.toList(arrayList12);
        }
        if (listEmptyList4 == null) {
            listEmptyList4 = CollectionsKt.emptyList();
        }
        arrayList10.addAll(listEmptyList4);
        if (arrayList10.size() > 1) {
            CollectionsKt.sortWith(arrayList10, new Comparator() { // from class: com.disney.wdpro.opp.dine.util.MenuFooterDisclaimerMapper$mapDisclaimerToRecyclerModel$$inlined$sortBy$4
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((MenuDisclaimerDA.Model) t).getMessage(), ((MenuDisclaimerDA.Model) t2).getMessage());
                }
            });
        }
        arrayList.addAll(arrayList10);
        return arrayList;
    }
}
