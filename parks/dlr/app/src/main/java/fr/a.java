package fr;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import yq.DeepLinkDestination;
import yr.HawkeyeRawLinkingConfirmationScreenContent;
import yr.l;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00172\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0013B\u001d\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f0\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0016¨\u0006\u0018"}, d2 = {"Lfr/a;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lyr/o;", "Lfr/c;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lyr/l;", "assetCache", "Lyq/c;", "externalDeeplinkCache", "<init>", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;Lyq/c;)V", StringUtils.EMPTY, StringUtils.EMPTY, "Lyr/o$b;", "pairedStatusStates", "Lfr/c$b;", "b", "(Ljava/util/Map;)Ljava/util/Map;", "input", "a", "(Lyr/o;)Lfr/c;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lyq/c;", "Companion", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeLinkingConfirmationContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeLinkingConfirmationContentMapper.kt\ncom/disney/wdpro/hawkeye/cms/link/confirmation/HawkeyeLinkingConfirmationContentMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,72:1\n1#2:73\n1#2:84\n1617#3,9:74\n1869#3:83\n1870#3:85\n1626#3:86\n126#4:87\n153#4,3:88\n*S KotlinDebug\n*F\n+ 1 HawkeyeLinkingConfirmationContentMapper.kt\ncom/disney/wdpro/hawkeye/cms/link/confirmation/HawkeyeLinkingConfirmationContentMapper\n*L\n32#1:84\n32#1:74,9\n32#1:83\n32#1:85\n32#1:86\n48#1:87\n48#1:88,3\n*E\n"})
public final class a implements ModelMapper<HawkeyeRawLinkingConfirmationScreenContent, HawkeyeLinkingConfirmationScreenContent> {

    @NotNull
    private static final String PAIRED_STATUS_STATE_KEY = "PAIRED";

    @NotNull
    private static final String PAIRING_NOT_REQUIRED_STATUS_STATE_KEY = "PAIRING_NOT_REQUIRED";

    @NotNull
    private static final String UNPAIRED_STATUS_STATE_KEY = "NOT_PAIRED";

    @NotNull
    private static final String UPDATED_STATUS_STATE_KEY = "UPDATED";

    @NotNull
    private final MAAssetCache<l> assetCache;

    @NotNull
    private final yq.c externalDeeplinkCache;

    public a(@NotNull MAAssetCache<l> mAAssetCache, @NotNull yq.c cVar) {
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        Intrinsics.checkNotNullParameter(cVar, "externalDeeplinkCache");
        this.assetCache = mAAssetCache;
        this.externalDeeplinkCache = cVar;
    }

    private final Map<String, HawkeyeLinkingConfirmationScreenContent.HawkeyeLinkedPairedStatusState> b(Map<String, HawkeyeRawLinkingConfirmationScreenContent.HawkeyeRawPairingState> pairedStatusStates) {
        String deeplinkReferenceId;
        String deeplinkReferenceId2;
        ArrayList arrayList = new ArrayList(pairedStatusStates.size());
        for (Map.Entry<String, HawkeyeRawLinkingConfirmationScreenContent.HawkeyeRawPairingState> entry : pairedStatusStates.entrySet()) {
            TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
            TextWithAccessibility accessibilityText = companion.toAccessibilityText(entry.getValue().getTitle(), entry.getValue().getTitleAccessibility());
            TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(entry.getValue().getDescription(), entry.getValue().getDescriptionAccessibility());
            HawkeyeRawLinkingConfirmationScreenContent.HawkeyeRawCtaWithDeeplink primaryCta = entry.getValue().getPrimaryCta();
            DeepLinkDestination deepLinkDestinationA = null;
            String text = primaryCta != null ? primaryCta.getText() : null;
            HawkeyeRawLinkingConfirmationScreenContent.HawkeyeRawCtaWithDeeplink primaryCta2 = entry.getValue().getPrimaryCta();
            TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(text, primaryCta2 != null ? primaryCta2.getAccessibilityText() : null);
            HawkeyeRawLinkingConfirmationScreenContent.HawkeyeRawCtaWithDeeplink primaryCta3 = entry.getValue().getPrimaryCta();
            HawkeyeLinkingConfirmationScreenContent.HawkeyeCtaTextWithDeeplinkDestination hawkeyeCtaTextWithDeeplinkDestination = new HawkeyeLinkingConfirmationScreenContent.HawkeyeCtaTextWithDeeplinkDestination(accessibilityText3, (primaryCta3 == null || (deeplinkReferenceId2 = primaryCta3.getDeeplinkReferenceId()) == null) ? null : this.externalDeeplinkCache.a(deeplinkReferenceId2));
            HawkeyeRawLinkingConfirmationScreenContent.HawkeyeRawCtaWithDeeplink secondaryCta = entry.getValue().getSecondaryCta();
            String text2 = secondaryCta != null ? secondaryCta.getText() : null;
            HawkeyeRawLinkingConfirmationScreenContent.HawkeyeRawCtaWithDeeplink secondaryCta2 = entry.getValue().getSecondaryCta();
            TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(text2, secondaryCta2 != null ? secondaryCta2.getAccessibilityText() : null);
            HawkeyeRawLinkingConfirmationScreenContent.HawkeyeRawCtaWithDeeplink secondaryCta3 = entry.getValue().getSecondaryCta();
            if (secondaryCta3 != null && (deeplinkReferenceId = secondaryCta3.getDeeplinkReferenceId()) != null) {
                deepLinkDestinationA = this.externalDeeplinkCache.a(deeplinkReferenceId);
            }
            arrayList.add(TuplesKt.to(entry.getKey(), new HawkeyeLinkingConfirmationScreenContent.HawkeyeLinkedPairedStatusState(accessibilityText, accessibilityText2, hawkeyeCtaTextWithDeeplinkDestination, new HawkeyeLinkingConfirmationScreenContent.HawkeyeCtaTextWithDeeplinkDestination(accessibilityText4, deepLinkDestinationA))));
        }
        return MapsKt.toMap(arrayList);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public HawkeyeLinkingConfirmationScreenContent map(@NotNull HawkeyeRawLinkingConfirmationScreenContent input) {
        Map<String, HawkeyeLinkingConfirmationScreenContent.HawkeyeLinkedPairedStatusState> mapEmptyMap;
        List listEmptyList;
        Intrinsics.checkNotNullParameter(input, "input");
        if (input.l() == null || (mapEmptyMap = b(input.l())) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        HawkeyeLinkingConfirmationScreenContent.HawkeyeLinkedPairedStatusState hawkeyeLinkedPairedStatusStateA = mapEmptyMap.get(PAIRED_STATUS_STATE_KEY);
        if (hawkeyeLinkedPairedStatusStateA == null) {
            hawkeyeLinkedPairedStatusStateA = HawkeyeLinkingConfirmationScreenContent.HawkeyeLinkedPairedStatusState.INSTANCE.a();
        }
        HawkeyeLinkingConfirmationScreenContent.HawkeyeLinkedPairedStatusState hawkeyeLinkedPairedStatusState = hawkeyeLinkedPairedStatusStateA;
        HawkeyeLinkingConfirmationScreenContent.HawkeyeLinkedPairedStatusState hawkeyeLinkedPairedStatusStateA2 = mapEmptyMap.get(UNPAIRED_STATUS_STATE_KEY);
        if (hawkeyeLinkedPairedStatusStateA2 == null) {
            hawkeyeLinkedPairedStatusStateA2 = HawkeyeLinkingConfirmationScreenContent.HawkeyeLinkedPairedStatusState.INSTANCE.a();
        }
        HawkeyeLinkingConfirmationScreenContent.HawkeyeLinkedPairedStatusState hawkeyeLinkedPairedStatusState2 = hawkeyeLinkedPairedStatusStateA2;
        HawkeyeLinkingConfirmationScreenContent.HawkeyeLinkedPairedStatusState hawkeyeLinkedPairedStatusStateA3 = mapEmptyMap.get(UPDATED_STATUS_STATE_KEY);
        if (hawkeyeLinkedPairedStatusStateA3 == null) {
            hawkeyeLinkedPairedStatusStateA3 = HawkeyeLinkingConfirmationScreenContent.HawkeyeLinkedPairedStatusState.INSTANCE.a();
        }
        HawkeyeLinkingConfirmationScreenContent.HawkeyeLinkedPairedStatusState hawkeyeLinkedPairedStatusState3 = hawkeyeLinkedPairedStatusStateA3;
        HawkeyeLinkingConfirmationScreenContent.HawkeyeLinkedPairedStatusState hawkeyeLinkedPairedStatusStateA4 = mapEmptyMap.get(PAIRING_NOT_REQUIRED_STATUS_STATE_KEY);
        if (hawkeyeLinkedPairedStatusStateA4 == null) {
            hawkeyeLinkedPairedStatusStateA4 = HawkeyeLinkingConfirmationScreenContent.HawkeyeLinkedPairedStatusState.INSTANCE.a();
        }
        HawkeyeLinkingConfirmationScreenContent.HawkeyeLinkedPairedStatusState hawkeyeLinkedPairedStatusState4 = hawkeyeLinkedPairedStatusStateA4;
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(input.getTitle(), input.getTitleAccessibility());
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(input.getDescription(), input.getDescriptionAccessibility());
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(input.getCtaFindExperiences(), input.getCtaFindExperiencesAccessibility());
        TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(input.getCtaAddAnother(), input.getCtaAddAnother());
        List<String> listJ = input.j();
        if (listJ != null) {
            listEmptyList = new ArrayList();
            Iterator<T> it = listJ.iterator();
            while (it.hasNext()) {
                MAAssetType mAAssetType = this.assetCache.get((String) it.next());
                if (mAAssetType != null) {
                    listEmptyList.add(mAAssetType);
                }
            }
        } else {
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List list = listEmptyList;
        String backgroundAssetId = input.getBackgroundAssetId();
        MAAssetType mAAssetType2 = backgroundAssetId != null ? this.assetCache.get(backgroundAssetId) : null;
        DeepLinkDestination deepLinkDestinationA = this.externalDeeplinkCache.a(input.getCtaFindExperiencesDeeplinkId());
        DeepLinkDestination deepLinkDestinationA2 = this.externalDeeplinkCache.a(input.getCtaAddAnotherDeeplinkId());
        String fireworksAccessibility = input.getFireworksAccessibility();
        String str = fireworksAccessibility == null ? StringUtils.EMPTY : fireworksAccessibility;
        String fireworksGestureAccessibility = input.getFireworksGestureAccessibility();
        return new HawkeyeLinkingConfirmationScreenContent(accessibilityText, accessibilityText2, accessibilityText3, accessibilityText4, list, mAAssetType2, deepLinkDestinationA2, deepLinkDestinationA, str, fireworksGestureAccessibility == null ? StringUtils.EMPTY : fireworksGestureAccessibility, hawkeyeLinkedPairedStatusState, hawkeyeLinkedPairedStatusState2, hawkeyeLinkedPairedStatusState3, hawkeyeLinkedPairedStatusState4);
    }
}
