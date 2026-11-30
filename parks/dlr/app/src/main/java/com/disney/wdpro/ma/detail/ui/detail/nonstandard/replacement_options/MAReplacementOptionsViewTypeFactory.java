package com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.adapter.delegates.MAReplacementExperienceDelegateAdapter;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.facility.FacilityRepositoryExtensionsKt;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MACtaConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAStickySectionTitleDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import ya0.o0;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ2\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0086\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsViewTypeFactory;", "", "Lyn/l;", "facilityRepository", "<init>", "(Lyn/l;)V", "", "name", "getExcludedTextForSorting", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementParkInfoUiModel;", "replacementParkInfo", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/adapter/delegates/MAReplacementExperienceDelegateAdapter$Model;", "", "onExperienceSelected", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "invoke", "(Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementParkInfoUiModel;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "Lyn/l;", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nMAReplacementOptionsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAReplacementOptionsViewModel.kt\ncom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsViewTypeFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,198:1\n1642#2,10:199\n1915#2:209\n1916#2:211\n1652#2:212\n1068#2:213\n1606#2:214\n1617#2:215\n1924#2,2:216\n1926#2:219\n1618#2:220\n1642#2,10:221\n1915#2:231\n1916#2:233\n1652#2:234\n1068#2:235\n1606#2:236\n1617#2:237\n1924#2,2:238\n1926#2:241\n1618#2:242\n1#3:210\n1#3:218\n1#3:232\n1#3:240\n*S KotlinDebug\n*F\n+ 1 MAReplacementOptionsViewModel.kt\ncom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/MAReplacementOptionsViewTypeFactory\n*L\n137#1:199,10\n137#1:209\n137#1:211\n137#1:212\n139#1:213\n139#1:214\n139#1:215\n139#1:216,2\n139#1:219\n139#1:220\n167#1:221,10\n167#1:231\n167#1:233\n167#1:234\n169#1:235\n169#1:236\n169#1:237\n169#1:238,2\n169#1:241\n169#1:242\n137#1:210\n139#1:218\n167#1:232\n169#1:240\n*E\n"})
public final class MAReplacementOptionsViewTypeFactory {

    @NotNull
    private final l facilityRepository;

    @Inject
    public MAReplacementOptionsViewTypeFactory(@NotNull l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        this.facilityRepository = lVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getExcludedTextForSorting(String name) {
        Regex regex = new Regex("^(the\\s|\"|a\\s|an\\s)");
        Locale locale = Locale.US;
        Intrinsics.checkNotNullExpressionValue(locale, "US");
        String lowerCase = name.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return regex.replace(lowerCase, "");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0094  */
    /* JADX WARN: Code duplicated, block: B:50:0x01ce  */
    @NotNull
    public final List<MADiffUtilAdapterItem> invoke(@NotNull MAReplacementParkInfoUiModel replacementParkInfo, @NotNull Function1<? super MAReplacementExperienceDelegateAdapter.Model, Unit> onExperienceSelected) {
        String str;
        MAReplacementExperienceDelegateAdapter.Model model;
        String type;
        String ancestorLand;
        String listImageUrl;
        String id;
        String type2;
        String listImageUrl2;
        Intrinsics.checkNotNullParameter(replacementParkInfo, "replacementParkInfo");
        Function1<? super MAReplacementExperienceDelegateAdapter.Model, Unit> function1 = onExperienceSelected;
        Intrinsics.checkNotNullParameter(function1, "onExperienceSelected");
        ArrayList arrayList = new ArrayList();
        MAStickySectionTitleDelegateAdapter.MAStickySectionTitleViewType mAStickySectionTitleViewType = new MAStickySectionTitleDelegateAdapter.MAStickySectionTitleViewType(replacementParkInfo.getParkName(), 18.0f, R.style.TWDCFont_Heavy_B1_D, true, false, 0, (String) null, 0, false, (Drawable) null, (MACtaConfig) null, 0, (MAAccessibleViewType) null, 8176, (DefaultConstructorMarker) null);
        List<String> includedExperienceIds = replacementParkInfo.getIncludedExperienceIds();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = includedExperienceIds.iterator();
        while (it.hasNext()) {
            Facility facilityExhaustiveSearchAttractionsAndEntertainmentForId = FacilityRepositoryExtensionsKt.exhaustiveSearchAttractionsAndEntertainmentForId(this.facilityRepository, (String) it.next());
            if (facilityExhaustiveSearchAttractionsAndEntertainmentForId != null) {
                arrayList2.add(facilityExhaustiveSearchAttractionsAndEntertainmentForId);
            }
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.MAReplacementOptionsViewTypeFactory$invoke$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                MAReplacementOptionsViewTypeFactory mAReplacementOptionsViewTypeFactory = this.this$0;
                String name = ((Facility) t).getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                String excludedTextForSorting = mAReplacementOptionsViewTypeFactory.getExcludedTextForSorting(name);
                MAReplacementOptionsViewTypeFactory mAReplacementOptionsViewTypeFactory2 = this.this$0;
                String name2 = ((Facility) t2).getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                return ComparisonsKt.compareValues(excludedTextForSorting, mAReplacementOptionsViewTypeFactory2.getExcludedTextForSorting(name2));
            }
        });
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = listSortedWith.iterator();
        int i = 0;
        while (true) {
            str = " ";
            MAReplacementExperienceDelegateAdapter.Model model2 = null;
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Facility facility = (Facility) next;
            String name = facility.getName();
            if (name != null && (id = facility.getId()) != null) {
                Facility.FacilityDataType type3 = facility.getType();
                if (type3 == null || (type2 = type3.getType()) == null) {
                    model2 = null;
                } else {
                    String ancestorLand2 = facility.getAncestorLand();
                    if (ancestorLand2 != null && (listImageUrl2 = facility.getListImageUrl()) != null) {
                        model2 = new MAReplacementExperienceDelegateAdapter.Model(id, type2, new TextWithAccessibility(name, (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility(ancestorLand2, (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility(name + " " + ancestorLand2 + " " + i2 + " of " + replacementParkInfo.getIncludedExperienceIds().size() + " available experiences", (String) null, 2, (DefaultConstructorMarker) null), new MAImageAssetType.MAImageUrl(listImageUrl2, (Integer) null, (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null), function1);
                    }
                }
            }
            if (model2 != null) {
                arrayList3.add(model2);
            }
            function1 = onExperienceSelected;
            i = i2;
        }
        arrayList.add(mAStickySectionTitleViewType);
        arrayList.add(new MAHorzLineDelegateAdapter.MAHorzLineViewType((MAHorzLineDelegateAdapter.DividerType) null, (ViewMargins) null, Integer.valueOf(R.color.hr_gray), (MADimensionSpec) null, 11, (DefaultConstructorMarker) null));
        Float fValueOf = Float.valueOf(16.0f);
        int i3 = R.style.TWDCFont_Light_B2;
        int i4 = R.dimen.margin_normal;
        arrayList.add(new MADisplayMessageDelegateAdapter.DisplayMessageViewType("Enjoy any of these experiences", fValueOf, i3, 2, new ViewMargins(i4, R.dimen.margin_small, i4, i4), (MADisplayMessageDelegateAdapter.MessageType) null, (String) null, (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, (MADimensionSpec) null, (MAAccessibleViewType) null, 2016, (DefaultConstructorMarker) null));
        CollectionsKt.addAll(arrayList, arrayList3);
        List<String> excludedExperienceIds = replacementParkInfo.getExcludedExperienceIds();
        ArrayList arrayList4 = new ArrayList();
        Iterator<T> it3 = excludedExperienceIds.iterator();
        while (it3.hasNext()) {
            Facility facilityExhaustiveSearchAttractionsAndEntertainmentForId2 = FacilityRepositoryExtensionsKt.exhaustiveSearchAttractionsAndEntertainmentForId(this.facilityRepository, (String) it3.next());
            if (facilityExhaustiveSearchAttractionsAndEntertainmentForId2 != null) {
                arrayList4.add(facilityExhaustiveSearchAttractionsAndEntertainmentForId2);
            }
        }
        List listSortedWith2 = CollectionsKt.sortedWith(arrayList4, new Comparator() { // from class: com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.MAReplacementOptionsViewTypeFactory$invoke$$inlined$sortedBy$2
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                MAReplacementOptionsViewTypeFactory mAReplacementOptionsViewTypeFactory = this.this$0;
                String name2 = ((Facility) t).getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                String excludedTextForSorting = mAReplacementOptionsViewTypeFactory.getExcludedTextForSorting(name2);
                MAReplacementOptionsViewTypeFactory mAReplacementOptionsViewTypeFactory2 = this.this$0;
                String name3 = ((Facility) t2).getName();
                Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                return ComparisonsKt.compareValues(excludedTextForSorting, mAReplacementOptionsViewTypeFactory2.getExcludedTextForSorting(name3));
            }
        });
        ArrayList arrayList5 = new ArrayList();
        int i5 = 0;
        for (Object obj : listSortedWith2) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Facility facility2 = (Facility) obj;
            String id2 = facility2.getId();
            if (id2 != null) {
                Facility.FacilityDataType type4 = facility2.getType();
                if (type4 == null || (type = type4.getType()) == null) {
                    model = null;
                } else {
                    String name2 = facility2.getName();
                    if (name2 == null || (ancestorLand = facility2.getAncestorLand()) == null || (listImageUrl = facility2.getListImageUrl()) == null) {
                        model = null;
                    } else {
                        model = new MAReplacementExperienceDelegateAdapter.Model(id2, type, new TextWithAccessibility(name2, (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility(ancestorLand, (String) null, 2, (DefaultConstructorMarker) null), new TextWithAccessibility(name2 + str + ancestorLand + str + i6 + " of " + replacementParkInfo.getExcludedExperienceIds().size() + " unavailable experiences", (String) null, 2, (DefaultConstructorMarker) null), new MAImageAssetType.MAImageUrl(listImageUrl, (Integer) null, (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null), onExperienceSelected);
                    }
                }
            } else {
                model = null;
            }
            if (model != null) {
                arrayList5.add(model);
            }
            i5 = i6;
            str = str;
        }
        if (!arrayList5.isEmpty()) {
            arrayList.add(new MAStickySectionTitleDelegateAdapter.MAStickySectionTitleViewType("Experiences Not Included", 18.0f, R.style.TWDCFont_Heavy_B1_D, true, false, 0, (String) null, 0, false, (Drawable) null, (MACtaConfig) null, 0, (MAAccessibleViewType) null, 8176, (DefaultConstructorMarker) null));
            arrayList.add(new MAHorzLineDelegateAdapter.MAHorzLineViewType((MAHorzLineDelegateAdapter.DividerType) null, (ViewMargins) null, Integer.valueOf(R.color.hr_gray), (MADimensionSpec) null, 11, (DefaultConstructorMarker) null));
            CollectionsKt.addAll(arrayList, arrayList5);
        }
        return arrayList;
    }
}
