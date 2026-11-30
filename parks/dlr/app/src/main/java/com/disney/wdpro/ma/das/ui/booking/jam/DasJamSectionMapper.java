package com.disney.wdpro.ma.das.ui.booking.jam;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.das.cms.dynamicdata.jam.DasJamScreenContent;
import com.disney.wdpro.ma.das.ui.booking.jam.config.DasJamScreenConfig;
import com.disney.wdpro.ma.das.ui.booking.jam.model.DasJamConflictType;
import com.disney.wdpro.ma.das.ui.booking.jam.model.DasJamGuestModel;
import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import com.disney.wdpro.ma.support.choose_party.sorting.MADefaultGuestPriorityMapSortingProvider;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.couchbase.extensions.MACouchbaseStringExtensions;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.ma.support.jam.MAJamSectionMapper;
import com.disney.wdpro.ma.support.jam.config.MAJamRemoveGuestsButtonLayoutState;
import com.disney.wdpro.ma.support.jam.models.MAJamSection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010&\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\n\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00012\u00020\u0006B\u0019\b\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJM\u0010\u0015\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00130\u0012j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0013`\u00142\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000f0\r2\u0006\u0010\u0011\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJA\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00130\u000f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010$¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/DasJamSectionMapper;", "Lcom/disney/wdpro/ma/support/jam/MAJamSectionMapper;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/model/DasJamGuestModel;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamScreenContent;", "Lcom/disney/wdpro/ma/das/ui/booking/jam/config/DasJamScreenConfig;", "", "Lcom/disney/wdpro/ma/support/couchbase/extensions/MACouchbaseStringExtensions;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;", "dasDestination", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;)V", "", "Lcom/disney/wdpro/ma/das/ui/booking/jam/model/DasJamConflictType;", "", "entry", "content", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "getJamSection", "(Ljava/util/Map$Entry;Lcom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamScreenContent;)Lcom/disney/wdpro/ma/support/core/result/Result;", "conflictType", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamScreenContent$JamConflictTypeDetailsContent;", "resolveConflictContent", "(Lcom/disney/wdpro/ma/das/ui/booking/jam/model/DasJamConflictType;Lcom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamScreenContent;)Lcom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamScreenContent$JamConflictTypeDetailsContent;", "", "guests", "screenConfig", "productType", "map", "(Ljava/util/Set;Lcom/disney/wdpro/ma/das/cms/dynamicdata/jam/DasJamScreenContent;Lcom/disney/wdpro/ma/das/ui/booking/jam/config/DasJamScreenConfig;Lkotlin/Unit;)Ljava/util/List;", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper", "()Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasJamSectionMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasJamSectionMapper.kt\ncom/disney/wdpro/ma/das/ui/booking/jam/DasJamSectionMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,128:1\n1491#2:129\n1516#2,3:130\n1519#2,3:140\n774#2:147\n865#2,2:148\n1563#2:150\n1634#2,3:151\n1491#2:154\n1516#2,3:155\n1519#2,3:165\n774#2:179\n865#2,2:180\n1563#2:182\n1634#2,3:183\n1617#2,9:191\n1869#2:200\n1870#2:202\n1626#2:203\n295#2,2:204\n382#3,7:133\n382#3,7:158\n536#3:168\n521#3,6:169\n126#4:143\n153#4,3:144\n126#4:175\n153#4,3:176\n27#5,5:186\n1#6:201\n*S KotlinDebug\n*F\n+ 1 DasJamSectionMapper.kt\ncom/disney/wdpro/ma/das/ui/booking/jam/DasJamSectionMapper\n*L\n39#1:129\n39#1:130,3\n39#1:140,3\n43#1:147\n43#1:148,2\n45#1:150\n45#1:151,3\n49#1:154\n49#1:155,3\n49#1:165,3\n55#1:179\n55#1:180,2\n57#1:182\n57#1:183,3\n118#1:191,9\n118#1:200\n118#1:202\n118#1:203\n119#1:204,2\n39#1:133,7\n49#1:158,7\n51#1:168\n51#1:169,6\n41#1:143\n41#1:144,3\n53#1:175\n53#1:176,3\n67#1:186,5\n118#1:201\n*E\n"})
public final class DasJamSectionMapper implements MAJamSectionMapper<DasJamGuestModel, DasJamScreenContent, DasJamScreenConfig, Unit>, MACouchbaseStringExtensions {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final DasDestination dasDestination;

    @Metadata(k = BERTags.BIT_STRING, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DasJamConflictType.values().length];
            try {
                iArr[DasJamConflictType.ELIGIBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public DasJamSectionMapper(@NotNull o oVar, @NotNull DasDestination dasDestination) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(dasDestination, "dasDestination");
        this.crashHelper = oVar;
        this.dasDestination = dasDestination;
    }

    private final Result<MAJamSection<DasJamGuestModel>> getJamSection(Map.Entry<? extends DasJamConflictType, ? extends List<DasJamGuestModel>> entry, DasJamScreenContent content) {
        MAHyperionButton.Style styleValueOf;
        TextWithAccessibility textWithAccessibilityEmpty;
        TextWithAccessibility textWithAccessibilityEmpty2;
        o oVar = this.crashHelper;
        try {
            try {
                styleValueOf = MAHyperionButton.Style.valueOf(content.getRemoveButtonStyle());
            } catch (IllegalArgumentException e) {
                this.crashHelper.recordHandledException(e);
                styleValueOf = MAHyperionButton.Style.SECONDARY;
            }
            MAHyperionButton.Style style = styleValueOf;
            DasJamConflictType key = entry.getKey();
            List<DasJamGuestModel> value = entry.getValue();
            DasJamScreenContent.JamConflictTypeDetailsContent jamConflictTypeDetailsContentResolveConflictContent = resolveConflictContent(key, content);
            if (jamConflictTypeDetailsContentResolveConflictContent == null) {
                this.crashHelper.recordHandledException(new IllegalStateException("DasJamSectionMapper: no CMS content for conflictType=" + key.name() + " keys=" + key.getCmsKeys()));
            }
            int[] iArr = WhenMappings.$EnumSwitchMapping$0;
            if (iArr[key.ordinal()] == 1) {
                textWithAccessibilityEmpty = content.getConflictsResolvedState().getSectionTitle();
            } else if (jamConflictTypeDetailsContentResolveConflictContent == null || (textWithAccessibilityEmpty = jamConflictTypeDetailsContentResolveConflictContent.getTitle()) == null) {
                textWithAccessibilityEmpty = TextWithAccessibility.Companion.empty();
            }
            TextWithAccessibility textWithAccessibility = textWithAccessibilityEmpty;
            if (iArr[key.ordinal()] == 1 || jamConflictTypeDetailsContentResolveConflictContent == null || (textWithAccessibilityEmpty2 = jamConflictTypeDetailsContentResolveConflictContent.getDescription()) == null) {
                textWithAccessibilityEmpty2 = TextWithAccessibility.Companion.empty();
            }
            TextWithAccessibility textWithAccessibility2 = textWithAccessibilityEmpty2;
            return new Result.Success(new MAJamSection(key, CollectionsKt.sortedWith(value, new MADefaultGuestPriorityMapSortingProvider().getSortingComparator()), textWithAccessibility, TextWithAccessibility.Companion.toAccessibilityText(MACouchbaseStringExtensions.replacePlurals$default(this, textWithAccessibility2.getText(), value.size(), (String) null, 2, (Object) null), MACouchbaseStringExtensions.replacePlurals$default(this, textWithAccessibility2.getAccessibilityText(), value.size(), (String) null, 2, (Object) null)), content.getRemoveButtonCTA(), style, content.getConflictsResolvedState().getGuestSetIcon(), CollectionsKt.emptyList(), (MAJamRemoveGuestsButtonLayoutState) null, 256, (DefaultConstructorMarker) null));
        } catch (Exception e2) {
            oVar.recordHandledException(e2);
            return new Result.Failure(e2);
        }
    }

    private final DasJamScreenContent.JamConflictTypeDetailsContent resolveConflictContent(DasJamConflictType conflictType, DasJamScreenContent content) {
        Object next;
        List<String> cmsKeys = conflictType.getCmsKeys();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = cmsKeys.iterator();
        while (it.hasNext()) {
            DasJamScreenContent.JamConflictTypeDetailsContent jamConflictTypeDetailsContent = (DasJamScreenContent.JamConflictTypeDetailsContent) content.getConflictTypes().get((String) it.next());
            if (jamConflictTypeDetailsContent != null) {
                arrayList.add(jamConflictTypeDetailsContent);
            }
        }
        Iterator it2 = arrayList.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (StringsKt.isBlank(((DasJamScreenContent.JamConflictTypeDetailsContent) next).getTitle().getText()));
        DasJamScreenContent.JamConflictTypeDetailsContent jamConflictTypeDetailsContent2 = (DasJamScreenContent.JamConflictTypeDetailsContent) next;
        if (jamConflictTypeDetailsContent2 == null) {
            jamConflictTypeDetailsContent2 = (DasJamScreenContent.JamConflictTypeDetailsContent) CollectionsKt.firstOrNull(arrayList);
        }
        return (this.dasDestination == DasDestination.HKDL && conflictType == DasJamConflictType.LIMIT_REACHED && (jamConflictTypeDetailsContent2 == null || StringsKt.isBlank(jamConflictTypeDetailsContent2.getTitle().getText()))) ? HkdlJamLimitReachedConflictFallback.INSTANCE.getContent() : jamConflictTypeDetailsContent2;
    }

    @NotNull
    public final o getCrashHelper() {
        return this.crashHelper;
    }

    public /* bridge */ /* synthetic */ List map(Set set, Object obj, Object obj2, Object obj3) {
        return map((Set<DasJamGuestModel>) set, (DasJamScreenContent) obj, (DasJamScreenConfig) obj2, (Unit) obj3);
    }

    @NotNull
    public /* bridge */ String replacePlurals(@NotNull String str, int i, @NotNull String str2) {
        return super.replacePlurals(str, i, str2);
    }

    @NotNull
    public List<MAJamSection<DasJamGuestModel>> map(@NotNull Set<DasJamGuestModel> guests, @NotNull DasJamScreenContent content, @NotNull DasJamScreenConfig screenConfig, @NotNull Unit productType) {
        Intrinsics.checkNotNullParameter(guests, "guests");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(screenConfig, "screenConfig");
        Intrinsics.checkNotNullParameter(productType, "productType");
        if (screenConfig.getHasAllSetSection()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : guests) {
                DasJamConflictType conflictType = ((DasJamGuestModel) obj).getConflictType();
                Object arrayList = linkedHashMap.get(conflictType);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(conflictType, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                arrayList2.add(getJamSection((Map.Entry) it.next(), content));
            }
            ArrayList<Result.Success> arrayList3 = new ArrayList();
            for (Object obj2 : arrayList2) {
                if (((Result) obj2) instanceof Result.Success) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            for (Result.Success success : arrayList3) {
                Intrinsics.checkNotNull(success, "null cannot be cast to non-null type com.disney.wdpro.ma.support.core.result.Result.Success<com.disney.wdpro.ma.support.jam.models.MAJamSection<com.disney.wdpro.ma.das.ui.booking.jam.model.DasJamGuestModel>>");
                arrayList4.add((MAJamSection) success.getData());
            }
            return CollectionsKt.toMutableList(arrayList4);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj3 : guests) {
            DasJamConflictType conflictType2 = ((DasJamGuestModel) obj3).getConflictType();
            Object arrayList5 = linkedHashMap2.get(conflictType2);
            if (arrayList5 == null) {
                arrayList5 = new ArrayList();
                linkedHashMap2.put(conflictType2, arrayList5);
            }
            ((List) arrayList5).add(obj3);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            if (entry.getKey() != DasJamConflictType.ELIGIBLE) {
                linkedHashMap3.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList6 = new ArrayList(linkedHashMap3.size());
        Iterator it2 = linkedHashMap3.entrySet().iterator();
        while (it2.hasNext()) {
            arrayList6.add(getJamSection((Map.Entry) it2.next(), content));
        }
        ArrayList<Result.Success> arrayList7 = new ArrayList();
        for (Object obj4 : arrayList6) {
            if (((Result) obj4) instanceof Result.Success) {
                arrayList7.add(obj4);
            }
        }
        ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList7, 10));
        for (Result.Success success2 : arrayList7) {
            Intrinsics.checkNotNull(success2, "null cannot be cast to non-null type com.disney.wdpro.ma.support.core.result.Result.Success<com.disney.wdpro.ma.support.jam.models.MAJamSection<com.disney.wdpro.ma.das.ui.booking.jam.model.DasJamGuestModel>>");
            arrayList8.add((MAJamSection) success2.getData());
        }
        return CollectionsKt.toMutableList(arrayList8);
    }
}
