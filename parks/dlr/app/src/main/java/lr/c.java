package lr;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import ir.HawkeyeManageScreenSectionContent;
import ir.HawkeyeManageScreenSectionWithCtaStateContent;
import ir.HawkeyeSecondaryCta;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kr.HawkeyeProductError;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import wq.HawkeyeErrorBannerScreenContent;
import wq.HawkeyeTextWithIcon;
import yr.HawkeyeMBPlusUpdateSectionRawContent;
import yr.HawkeyeManageBluetoothSectionRawContent;
import yr.HawkeyeManageScreenLightUpThemeSectionRawContent;
import yr.HawkeyeManageScreenSectionRawContent;
import yr.HawkeyeRawBannerError;
import yr.HawkeyeRawMagicBandPlusTabBarContent;
import yr.HawkeyeRawSecondaryCta;
import yr.HawkeyeRawThemeSelectionContent;
import yr.HawkeyeRepairSectionRawContent;
import yr.HawkeyeSettingsRawContent;
import yr.HawkeyeTabBarProductTypesContent;
import yr.IconWithTextRawContent;
import yr.LinkCtaTypeRawContent;
import yr.TextWithCtaRawContent;
import yr.l;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u001f*\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\u00020$2\b\u0010,\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b-\u0010&J\u0019\u00101\u001a\u0002002\b\u0010/\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b1\u00102J1\u00108\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u000200032\u0014\u00106\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000205\u0018\u000103H\u0002¢\u0006\u0004\b8\u00109J!\u0010>\u001a\u00020=2\b\u0010;\u001a\u0004\u0018\u00010:2\u0006\u0010<\u001a\u000204H\u0002¢\u0006\u0004\b>\u0010?J!\u0010B\u001a\u00020=2\b\u0010A\u001a\u0004\u0018\u00010@2\u0006\u0010<\u001a\u000204H\u0002¢\u0006\u0004\bB\u0010CJ\u0019\u0010G\u001a\u00020F2\b\u0010E\u001a\u0004\u0018\u00010DH\u0002¢\u0006\u0004\bG\u0010HJ\u0019\u0010L\u001a\u00020K2\b\u0010J\u001a\u0004\u0018\u00010IH\u0002¢\u0006\u0004\bL\u0010MJ1\u0010O\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u0012032\u0014\u0010N\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u0010\u0018\u000103H\u0002¢\u0006\u0004\bO\u00109J\u001b\u0010S\u001a\u0004\u0018\u00010R2\b\u0010Q\u001a\u0004\u0018\u00010PH\u0002¢\u0006\u0004\bS\u0010TJ\u0019\u0010V\u001a\u00020\u00122\b\u0010U\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\bV\u0010\u0014J\u0017\u0010X\u001a\u00020\u00032\u0006\u0010W\u001a\u00020\u0002H\u0016¢\u0006\u0004\bX\u0010YR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010ZR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010[¨\u0006\\"}, d2 = {"Llr/c;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Llr/e;", "Llr/b;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lyr/l;", "assetCache", "Lyq/c;", "externalDeeplinkCache", "<init>", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;Lyq/c;)V", "Lyr/b0;", "rePairSection", "Llr/b$f$a;", "k", "(Lyr/b0;)Llr/b$f$a;", "Lyr/f;", "unlinkBand", "Lir/c;", "o", "(Lyr/f;)Lir/c;", "Lyr/q$b;", "assignAdmission", "Llr/b$b;", "b", "(Lyr/q$b;)Llr/b$b;", "Lyr/z;", "Lir/e;", "q", "(Lyr/z;)Lir/e;", "Lyr/q$b$a;", "Llr/b$b$a;", "r", "(Lyr/q$b$a;)Llr/b$b$a;", "Lyr/k;", "changeThemeFailed", "Lwq/c;", "m", "(Lyr/k;)Lwq/c;", "Lyr/q$d$a;", "unableToLoadDetails", "Llr/b$c;", "n", "(Lyr/q$d$a;)Llr/b$c;", "rawBanner", "f", "Lyr/f0;", "linkCtaType", "Lwq/e;", "h", "(Lyr/f0;)Lwq/e;", StringUtils.EMPTY, StringUtils.EMPTY, "Lyr/e0;", "batteryStates", "Llr/a;", "d", "(Ljava/util/Map;)Ljava/util/Map;", "Lyr/e;", "lightUpThemeSection", "disabledCtaPrefix", "Lir/d;", "g", "(Lyr/e;Ljava/lang/String;)Lir/d;", "Lyr/c0;", "settingsSection", "l", "(Lyr/c0;Ljava/lang/String;)Lir/d;", "Lyr/c;", "magicBandPlusUpdatesSection", "Llr/b$g;", "j", "(Lyr/c;)Llr/b$g;", "Lyr/d;", "bluetoothSection", "Llr/b$e;", "e", "(Lyr/d;)Llr/b$e;", "activationState", "a", "Lyr/q$a;", "raw", "Llr/b$d;", "i", "(Lyr/q$a;)Llr/b$d;", "bandInPossessionSection", "c", "input", "p", "(Llr/e;)Llr/b;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lyq/c;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeManageMagicBandPlusContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeManageMagicBandPlusContentMapper.kt\ncom/disney/wdpro/hawkeye/cms/manage/magicbandplus/HawkeyeManageMagicBandPlusContentMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,374:1\n1#2:375\n1#2:392\n1193#3,2:376\n1267#3,4:378\n1252#3,4:397\n136#4,9:382\n216#4:391\n217#4:393\n145#4:394\n463#5:395\n413#5:396\n*S KotlinDebug\n*F\n+ 1 HawkeyeManageMagicBandPlusContentMapper.kt\ncom/disney/wdpro/hawkeye/cms/manage/magicbandplus/HawkeyeManageMagicBandPlusContentMapper\n*L\n218#1:392\n90#1:376,2\n90#1:378,4\n331#1:397,4\n218#1:382,9\n218#1:391\n218#1:393\n218#1:394\n331#1:395\n331#1:396\n*E\n"})
public final class c implements ModelMapper<HawkeyeRawManageMagicBandPlusContentSources, b> {

    @NotNull
    private final MAAssetCache<l> assetCache;

    @NotNull
    private final yq.c externalDeeplinkCache;

    public c(@NotNull MAAssetCache<l> mAAssetCache, @NotNull yq.c cVar) {
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        Intrinsics.checkNotNullParameter(cVar, "externalDeeplinkCache");
        this.assetCache = mAAssetCache;
        this.externalDeeplinkCache = cVar;
    }

    private final Map<String, HawkeyeManageScreenSectionContent> a(Map<String, HawkeyeManageScreenSectionRawContent> activationState) {
        if (activationState == null) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(activationState.size()));
        Iterator<T> it = activationState.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
            TextWithAccessibility accessibilityText = companion.toAccessibilityText(((HawkeyeManageScreenSectionRawContent) entry.getValue()).getTitle(), ((HawkeyeManageScreenSectionRawContent) entry.getValue()).getTitleAccessibility());
            TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(((HawkeyeManageScreenSectionRawContent) entry.getValue()).getSubtitle(), ((HawkeyeManageScreenSectionRawContent) entry.getValue()).getSubtitleAccessibility());
            TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(((HawkeyeManageScreenSectionRawContent) entry.getValue()).getCtaText(), ((HawkeyeManageScreenSectionRawContent) entry.getValue()).getCtaTextAccessibility());
            HawkeyeRawSecondaryCta secondaryCta = ((HawkeyeManageScreenSectionRawContent) entry.getValue()).getSecondaryCta();
            linkedHashMap.put(key, new HawkeyeManageScreenSectionContent(accessibilityText, accessibilityText2, accessibilityText3, null, secondaryCta != null ? q(secondaryCta) : null));
        }
        return linkedHashMap;
    }

    private final b.HawkeyeMBPAssignAdmissionSectionContent b(HawkeyeRawMagicBandPlusTabBarContent.HawkeyeMBPAssignAdmissionRawContent assignAdmission) {
        if (assignAdmission == null) {
            return null;
        }
        return new b.HawkeyeMBPAssignAdmissionSectionContent(TextWithAccessibility.Companion.toAccessibilityText(assignAdmission.getTitle(), assignAdmission.getTitleAccessibility()), r(assignAdmission.getAssociatedTicket()), r(assignAdmission.getNoAssociatedTicket()));
    }

    private final HawkeyeManageScreenSectionContent c(HawkeyeManageScreenSectionRawContent bandInPossessionSection) {
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        return new HawkeyeManageScreenSectionContent(companion.toAccessibilityText(bandInPossessionSection != null ? bandInPossessionSection.getTitle() : null, bandInPossessionSection != null ? bandInPossessionSection.getTitleAccessibility() : null), companion.empty(), companion.toAccessibilityText(bandInPossessionSection != null ? bandInPossessionSection.getCtaText() : null, bandInPossessionSection != null ? bandInPossessionSection.getCtaTextAccessibility() : null), null, null, 16, null);
    }

    private final Map<a, HawkeyeTextWithIcon> d(Map<String, IconWithTextRawContent> batteryStates) {
        MAAssetType mAAssetTypeC;
        Pair pair;
        if (batteryStates != null) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, IconWithTextRawContent> entry : batteryStates.entrySet()) {
                a aVarValueOf = a.valueOf(entry.getKey());
                if (aVarValueOf == null) {
                    pair = null;
                } else {
                    TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(entry.getValue().getText(), entry.getValue().getTextAccessibility());
                    String assetId = entry.getValue().getAssetId();
                    if (assetId == null || (mAAssetTypeC = this.assetCache.get(assetId)) == null) {
                        mAAssetTypeC = vq.c.INSTANCE.c();
                    }
                    pair = TuplesKt.to(aVarValueOf, new HawkeyeTextWithIcon(accessibilityText, mAAssetTypeC));
                }
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            Map<a, HawkeyeTextWithIcon> map = MapsKt.toMap(arrayList);
            if (map != null) {
                return map;
            }
        }
        return MapsKt.emptyMap();
    }

    private final b.MagicBandPlusBluetoothContent e(HawkeyeManageBluetoothSectionRawContent bluetoothSection) {
        MAAssetType mAAssetTypeC;
        HawkeyeManageBluetoothSectionRawContent.NotPairedState notPairedState;
        String supportingText;
        HawkeyeManageBluetoothSectionRawContent.NotPairedState notPairedState2;
        HawkeyeRawSecondaryCta secondaryCta;
        HawkeyeManageBluetoothSectionRawContent.NotPairedState notPairedState3;
        HawkeyeManageBluetoothSectionRawContent.NotPairedState notPairedState4;
        HawkeyeManageBluetoothSectionRawContent.NotPairedState notPairedState5;
        HawkeyeManageBluetoothSectionRawContent.NotPairedState notPairedState6;
        HawkeyeManageBluetoothSectionRawContent.PairedState pairedState;
        HawkeyeManageBluetoothSectionRawContent.PairedState pairedState2;
        HawkeyeManageBluetoothSectionRawContent.PairedState pairedState3;
        String assetId;
        HawkeyeManageBluetoothSectionRawContent.PairedState pairedState4;
        HawkeyeManageBluetoothSectionRawContent.PairedState pairedState5;
        HawkeyeManageBluetoothSectionRawContent.PairedState pairedState6;
        HawkeyeManageBluetoothSectionRawContent.PairedState pairedState7;
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        String accessibilityText = null;
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(bluetoothSection != null ? bluetoothSection.getTitle() : null, bluetoothSection != null ? bluetoothSection.getTitleAccessibility() : null);
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText((bluetoothSection == null || (pairedState7 = bluetoothSection.getPairedState()) == null) ? null : pairedState7.getSubtitle(), (bluetoothSection == null || (pairedState6 = bluetoothSection.getPairedState()) == null) ? null : pairedState6.getSubtitleAccessibility());
        TextWithAccessibility accessibilityText4 = companion.toAccessibilityText((bluetoothSection == null || (pairedState5 = bluetoothSection.getPairedState()) == null) ? null : pairedState5.getStatusText(), (bluetoothSection == null || (pairedState4 = bluetoothSection.getPairedState()) == null) ? null : pairedState4.getStatusTextAccessibility());
        if (bluetoothSection == null || (pairedState3 = bluetoothSection.getPairedState()) == null || (assetId = pairedState3.getAssetId()) == null || (mAAssetTypeC = this.assetCache.get(assetId)) == null) {
            mAAssetTypeC = vq.c.INSTANCE.c();
        }
        b.MagicBandPlusBluetoothContent.PairedState pairedState8 = new b.MagicBandPlusBluetoothContent.PairedState(accessibilityText3, new HawkeyeTextWithIcon(accessibilityText4, mAAssetTypeC), companion.toAccessibilityText((bluetoothSection == null || (pairedState2 = bluetoothSection.getPairedState()) == null) ? null : pairedState2.getCtaText(), (bluetoothSection == null || (pairedState = bluetoothSection.getPairedState()) == null) ? null : pairedState.getCtaTextAccessibility()));
        TextWithAccessibility accessibilityText5 = companion.toAccessibilityText((bluetoothSection == null || (notPairedState6 = bluetoothSection.getNotPairedState()) == null) ? null : notPairedState6.getSubtitle(), (bluetoothSection == null || (notPairedState5 = bluetoothSection.getNotPairedState()) == null) ? null : notPairedState5.getSubtitleAccessibility());
        TextWithAccessibility accessibilityText6 = companion.toAccessibilityText((bluetoothSection == null || (notPairedState4 = bluetoothSection.getNotPairedState()) == null) ? null : notPairedState4.getCtaText(), (bluetoothSection == null || (notPairedState3 = bluetoothSection.getNotPairedState()) == null) ? null : notPairedState3.getCtaTextAccessibility());
        HawkeyeSecondaryCta hawkeyeSecondaryCtaQ = (bluetoothSection == null || (notPairedState2 = bluetoothSection.getNotPairedState()) == null || (secondaryCta = notPairedState2.getSecondaryCta()) == null) ? null : q(secondaryCta);
        if (bluetoothSection != null && (notPairedState = bluetoothSection.getNotPairedState()) != null && (supportingText = notPairedState.getSupportingText()) != null) {
            HawkeyeManageBluetoothSectionRawContent.NotPairedState notPairedState7 = bluetoothSection.getNotPairedState();
            accessibilityText = companion.toAccessibilityText(supportingText, notPairedState7 != null ? notPairedState7.getSupportingTextAccessibility() : null);
        }
        return new b.MagicBandPlusBluetoothContent(accessibilityText2, pairedState8, new b.MagicBandPlusBluetoothContent.NotPairedState(accessibilityText5, accessibilityText6, hawkeyeSecondaryCtaQ, accessibilityText));
    }

    private final HawkeyeErrorBannerScreenContent f(HawkeyeRawBannerError rawBanner) {
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        return new HawkeyeErrorBannerScreenContent(companion.toAccessibilityText(rawBanner != null ? rawBanner.getTitle() : null, rawBanner != null ? rawBanner.getTitleAccessibility() : null), companion.toAccessibilityText(rawBanner != null ? rawBanner.getMessage() : null, rawBanner != null ? rawBanner.getMessageAccessibility() : null));
    }

    private final HawkeyeManageScreenSectionWithCtaStateContent g(HawkeyeManageScreenLightUpThemeSectionRawContent lightUpThemeSection, String disabledCtaPrefix) {
        String ctaTextAccessibility;
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(lightUpThemeSection != null ? lightUpThemeSection.getTitle() : null, lightUpThemeSection != null ? lightUpThemeSection.getTitleAccessibility() : null);
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(lightUpThemeSection != null ? lightUpThemeSection.getSubtitle() : null, lightUpThemeSection != null ? lightUpThemeSection.getSubtitleAccessibility() : null);
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(lightUpThemeSection != null ? lightUpThemeSection.getCtaText() : null, lightUpThemeSection != null ? lightUpThemeSection.getCtaTextAccessibility() : null);
        String ctaText = lightUpThemeSection != null ? lightUpThemeSection.getCtaText() : null;
        if (lightUpThemeSection == null || (ctaTextAccessibility = lightUpThemeSection.getCtaTextAccessibility()) == null) {
            ctaTextAccessibility = StringUtils.EMPTY;
        }
        return new HawkeyeManageScreenSectionWithCtaStateContent(accessibilityText, accessibilityText2, accessibilityText3, companion.toAccessibilityText(ctaText, disabledCtaPrefix + ", " + ctaTextAccessibility), null);
    }

    private final HawkeyeTextWithIcon h(LinkCtaTypeRawContent linkCtaType) {
        MAAssetType mAAssetTypeC;
        String assetID;
        String titleAccessibility;
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        String strReplace$default = null;
        String title = linkCtaType != null ? linkCtaType.getTitle() : null;
        if (linkCtaType != null && (titleAccessibility = linkCtaType.getTitleAccessibility()) != null) {
            strReplace$default = StringsKt.replace$default(titleAccessibility, b.PRODUCT_NAME_PLACEHOLDER, b.MAGIC_BAND_PLUS_PRODUCT_NAME, false, 4, (Object) null);
        }
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(title, strReplace$default);
        if (linkCtaType == null || (assetID = linkCtaType.getAssetID()) == null || (mAAssetTypeC = this.assetCache.get(assetID)) == null) {
            mAAssetTypeC = vq.c.INSTANCE.c();
        }
        return new HawkeyeTextWithIcon(accessibilityText, mAAssetTypeC);
    }

    private final b.LinkedStatusStateContent i(HawkeyeRawMagicBandPlusTabBarContent.HawkeyeLinkedStatusStateRawContent raw) {
        MAAssetType mAAssetTypeC;
        if (raw == null) {
            return null;
        }
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(raw.getTitle(), raw.getTitleAccessibility());
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(raw.getSubtitle(), raw.getSubtitleAccessibility());
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(raw.getStatusText(), raw.getStatusTextAccessibility());
        String assetId = raw.getAssetId();
        if (assetId == null || (mAAssetTypeC = this.assetCache.get(assetId)) == null) {
            mAAssetTypeC = vq.c.INSTANCE.c();
        }
        return new b.LinkedStatusStateContent(accessibilityText, accessibilityText2, new HawkeyeTextWithIcon(accessibilityText3, mAAssetTypeC));
    }

    private final b.MagicBandPlusUpdatesContent j(HawkeyeMBPlusUpdateSectionRawContent magicBandPlusUpdatesSection) {
        MAAssetType mAAssetTypeC;
        MAAssetType mAAssetTypeC2;
        TextWithCtaRawContent updateAvailableState;
        TextWithCtaRawContent updateAvailableState2;
        TextWithCtaRawContent updateAvailableState3;
        String assetId;
        TextWithCtaRawContent updateAvailableState4;
        TextWithCtaRawContent updateAvailableState5;
        IconWithTextRawContent upToDateState;
        String assetId2;
        IconWithTextRawContent upToDateState2;
        IconWithTextRawContent upToDateState3;
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        String ctaTextAccessibility = null;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(magicBandPlusUpdatesSection != null ? magicBandPlusUpdatesSection.getTitle() : null, magicBandPlusUpdatesSection != null ? magicBandPlusUpdatesSection.getTitleAccessibility() : null);
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText((magicBandPlusUpdatesSection == null || (upToDateState3 = magicBandPlusUpdatesSection.getUpToDateState()) == null) ? null : upToDateState3.getText(), (magicBandPlusUpdatesSection == null || (upToDateState2 = magicBandPlusUpdatesSection.getUpToDateState()) == null) ? null : upToDateState2.getTextAccessibility());
        if (magicBandPlusUpdatesSection == null || (upToDateState = magicBandPlusUpdatesSection.getUpToDateState()) == null || (assetId2 = upToDateState.getAssetId()) == null || (mAAssetTypeC = this.assetCache.get(assetId2)) == null) {
            mAAssetTypeC = vq.c.INSTANCE.c();
        }
        HawkeyeTextWithIcon hawkeyeTextWithIcon = new HawkeyeTextWithIcon(accessibilityText2, mAAssetTypeC);
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText((magicBandPlusUpdatesSection == null || (updateAvailableState5 = magicBandPlusUpdatesSection.getUpdateAvailableState()) == null) ? null : updateAvailableState5.getText(), (magicBandPlusUpdatesSection == null || (updateAvailableState4 = magicBandPlusUpdatesSection.getUpdateAvailableState()) == null) ? null : updateAvailableState4.getTextAccessibility());
        if (magicBandPlusUpdatesSection == null || (updateAvailableState3 = magicBandPlusUpdatesSection.getUpdateAvailableState()) == null || (assetId = updateAvailableState3.getAssetId()) == null || (mAAssetTypeC2 = this.assetCache.get(assetId)) == null) {
            mAAssetTypeC2 = vq.c.INSTANCE.c();
        }
        HawkeyeTextWithIcon hawkeyeTextWithIcon2 = new HawkeyeTextWithIcon(accessibilityText3, mAAssetTypeC2);
        String ctaText = (magicBandPlusUpdatesSection == null || (updateAvailableState2 = magicBandPlusUpdatesSection.getUpdateAvailableState()) == null) ? null : updateAvailableState2.getCtaText();
        if (magicBandPlusUpdatesSection != null && (updateAvailableState = magicBandPlusUpdatesSection.getUpdateAvailableState()) != null) {
            ctaTextAccessibility = updateAvailableState.getCtaTextAccessibility();
        }
        return new b.MagicBandPlusUpdatesContent(accessibilityText, hawkeyeTextWithIcon, hawkeyeTextWithIcon2, companion.toAccessibilityText(ctaText, ctaTextAccessibility));
    }

    private final b.f.SectionWithCta k(HawkeyeRepairSectionRawContent rePairSection) {
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        return new b.f.SectionWithCta(companion.toAccessibilityText(rePairSection != null ? rePairSection.getTitle() : null, rePairSection != null ? rePairSection.getTitleAccessibility() : null), companion.toAccessibilityText(rePairSection != null ? rePairSection.getSubtitle() : null, rePairSection != null ? rePairSection.getSubtitleAccessibility() : null), new b.f.SectionWithCta.SectionCta(companion.toAccessibilityText(rePairSection != null ? rePairSection.getCtaText() : null, rePairSection != null ? rePairSection.getCtaTextAccessibility() : null)));
    }

    private final HawkeyeManageScreenSectionWithCtaStateContent l(HawkeyeSettingsRawContent settingsSection, String disabledCtaPrefix) {
        String ctaTextAccessibility;
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(settingsSection != null ? settingsSection.getTitle() : null, settingsSection != null ? settingsSection.getTitleAccessibility() : null);
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(settingsSection != null ? settingsSection.getSubtitle() : null, settingsSection != null ? settingsSection.getSubtitleAccessibility() : null);
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(settingsSection != null ? settingsSection.getCtaText() : null, settingsSection != null ? settingsSection.getCtaTextAccessibility() : null);
        String ctaText = settingsSection != null ? settingsSection.getCtaText() : null;
        if (settingsSection == null || (ctaTextAccessibility = settingsSection.getCtaTextAccessibility()) == null) {
            ctaTextAccessibility = StringUtils.EMPTY;
        }
        return new HawkeyeManageScreenSectionWithCtaStateContent(accessibilityText, accessibilityText2, accessibilityText3, companion.toAccessibilityText(ctaText, disabledCtaPrefix + ", " + ctaTextAccessibility), null);
    }

    private final HawkeyeErrorBannerScreenContent m(HawkeyeRawBannerError changeThemeFailed) {
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        return new HawkeyeErrorBannerScreenContent(companion.toAccessibilityText(changeThemeFailed != null ? changeThemeFailed.getTitle() : null, changeThemeFailed != null ? changeThemeFailed.getTitleAccessibility() : null), companion.toAccessibilityText(changeThemeFailed != null ? changeThemeFailed.getMessage() : null, changeThemeFailed != null ? changeThemeFailed.getMessageAccessibility() : null));
    }

    private final b.HawkeyeMagicBandPlusUnableToLoadDetailsError n(HawkeyeRawMagicBandPlusTabBarContent.RawMagicBandPlusErrorBanners.RawUnableToLoadDetailsErrorBanner unableToLoadDetails) {
        MAAssetType mAAssetTypeC;
        String backgroundScreenAssetId;
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(unableToLoadDetails != null ? unableToLoadDetails.getBackgroundScreenMessage() : null, unableToLoadDetails != null ? unableToLoadDetails.getBackgroundScreenMessageAccessibility() : null);
        if (unableToLoadDetails == null || (backgroundScreenAssetId = unableToLoadDetails.getBackgroundScreenAssetId()) == null || (mAAssetTypeC = this.assetCache.get(backgroundScreenAssetId)) == null) {
            mAAssetTypeC = vq.c.INSTANCE.c();
        }
        return new b.HawkeyeMagicBandPlusUnableToLoadDetailsError(new HawkeyeTextWithIcon(accessibilityText, mAAssetTypeC), companion.toAccessibilityText(unableToLoadDetails != null ? unableToLoadDetails.getBannerMessage() : null, unableToLoadDetails != null ? unableToLoadDetails.getBannerMessageAccessibility() : null), companion.toAccessibilityText(unableToLoadDetails != null ? unableToLoadDetails.getBannerTitle() : null, unableToLoadDetails != null ? unableToLoadDetails.getBannerTitleAccessibility() : null));
    }

    private final HawkeyeManageScreenSectionContent o(HawkeyeManageScreenSectionRawContent unlinkBand) {
        if (unlinkBand == null) {
            return null;
        }
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        return new HawkeyeManageScreenSectionContent(companion.toAccessibilityText(unlinkBand.getTitle(), unlinkBand.getTitleAccessibility()), companion.toAccessibilityText(unlinkBand.getSubtitle(), unlinkBand.getSubtitleAccessibility()), companion.toAccessibilityText(unlinkBand.getCtaText(), unlinkBand.getCtaTextAccessibility()), null, null, 16, null);
    }

    private final HawkeyeSecondaryCta q(HawkeyeRawSecondaryCta hawkeyeRawSecondaryCta) {
        TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(hawkeyeRawSecondaryCta.getTitle(), hawkeyeRawSecondaryCta.getTitleAccessibility());
        String feature = hawkeyeRawSecondaryCta.getFeature();
        if (feature == null) {
            feature = StringUtils.EMPTY;
        }
        return new HawkeyeSecondaryCta(accessibilityText, feature);
    }

    private final b.HawkeyeMBPAssignAdmissionSectionContent.HawkeyeMBPTicketStateContent r(HawkeyeRawMagicBandPlusTabBarContent.HawkeyeMBPAssignAdmissionRawContent.TicketStateRawContent ticketStateRawContent) {
        HawkeyeRawSecondaryCta secondaryCta;
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        HawkeyeSecondaryCta hawkeyeSecondaryCtaQ = null;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(ticketStateRawContent != null ? ticketStateRawContent.getSubtitle() : null, ticketStateRawContent != null ? ticketStateRawContent.getSubtitleAccessibility() : null);
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(ticketStateRawContent != null ? ticketStateRawContent.getCtaText() : null, ticketStateRawContent != null ? ticketStateRawContent.getCtaTextAccessibility() : null);
        if (ticketStateRawContent != null && (secondaryCta = ticketStateRawContent.getSecondaryCta()) != null) {
            hawkeyeSecondaryCtaQ = q(secondaryCta);
        }
        return new b.HawkeyeMBPAssignAdmissionSectionContent.HawkeyeMBPTicketStateContent(accessibilityText, accessibilityText2, hawkeyeSecondaryCtaQ);
    }

    @NotNull
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public b map(@NotNull HawkeyeRawManageMagicBandPlusContentSources input) {
        MAAssetType mAAssetTypeC;
        Map mapEmptyMap;
        MAAssetType mAAssetTypeC2;
        String backgroundScreenAssetId;
        Set<Map.Entry<String, HawkeyeTabBarProductTypesContent.HawkeyeLoaderActionMessage>> setEntrySet;
        String noMagicBandPlusLinkedAccessibility;
        String assetId;
        Intrinsics.checkNotNullParameter(input, "input");
        HawkeyeRawMagicBandPlusTabBarContent rawMbpTabContent = input.getRawMbpTabContent();
        HawkeyeRawThemeSelectionContent rawChangeThemeContent = input.getRawChangeThemeContent();
        String disabledCTAPrefixAccessibilityText = rawMbpTabContent.getDisabledCTAPrefixAccessibilityText();
        if (disabledCTAPrefixAccessibilityText == null) {
            disabledCTAPrefixAccessibilityText = StringUtils.EMPTY;
        }
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(rawMbpTabContent.getLoadingText(), rawMbpTabContent.getLoadingTextAccessibility());
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(rawMbpTabContent.getLoadingDetailsText(), rawMbpTabContent.getLoadingDetailsTextAccessibility());
        String bandPositionText = rawMbpTabContent.getBandPositionText();
        String str = bandPositionText == null ? StringUtils.EMPTY : bandPositionText;
        HawkeyeRawMagicBandPlusTabBarContent.HawkeyeMagicBandPlusNoItemsRawContent noItems = rawMbpTabContent.getNoItems();
        if (noItems == null || (assetId = noItems.getAssetId()) == null || (mAAssetTypeC = this.assetCache.get(assetId)) == null) {
            mAAssetTypeC = vq.c.INSTANCE.c();
        }
        MAAssetType mAAssetType = mAAssetTypeC;
        HawkeyeRawMagicBandPlusTabBarContent.HawkeyeMagicBandPlusNoItemsRawContent noItems2 = rawMbpTabContent.getNoItems();
        String str2 = (noItems2 == null || (noMagicBandPlusLinkedAccessibility = noItems2.getNoMagicBandPlusLinkedAccessibility()) == null) ? StringUtils.EMPTY : noMagicBandPlusLinkedAccessibility;
        HawkeyeRawMagicBandPlusTabBarContent.HawkeyeMagicBandPlusNoItemsRawContent noItems3 = rawMbpTabContent.getNoItems();
        String text = noItems3 != null ? noItems3.getText() : null;
        HawkeyeRawMagicBandPlusTabBarContent.HawkeyeMagicBandPlusNoItemsRawContent noItems4 = rawMbpTabContent.getNoItems();
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(text, noItems4 != null ? noItems4.getTextAccessibility() : null);
        yq.c cVar = this.externalDeeplinkCache;
        LinkCtaTypeRawContent linkCtaType = rawMbpTabContent.getLinkCtaType();
        wr.b.HawkeyeLinkMoreCta hawkeyeLinkMoreCta = new wr.b.HawkeyeLinkMoreCta(cVar.a(linkCtaType != null ? linkCtaType.getCtaDeeplinkId() : null), h(rawMbpTabContent.getLinkCtaType()));
        TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(rawMbpTabContent.getConnectingToBandText(), rawMbpTabContent.getConnectingToBandAccessibility());
        Map<a, HawkeyeTextWithIcon> mapD = d(rawMbpTabContent.f());
        HawkeyeManageScreenSectionWithCtaStateContent hawkeyeManageScreenSectionWithCtaStateContentG = g(rawMbpTabContent.getLightUpThemeSection(), disabledCTAPrefixAccessibilityText);
        HawkeyeManageScreenSectionWithCtaStateContent hawkeyeManageScreenSectionWithCtaStateContentL = l(rawMbpTabContent.getSettingsSection(), disabledCTAPrefixAccessibilityText);
        b.MagicBandPlusUpdatesContent magicBandPlusUpdatesContentJ = j(rawMbpTabContent.getMagicBandPlusUpdatesSection());
        b.MagicBandPlusBluetoothContent magicBandPlusBluetoothContentE = e(rawMbpTabContent.getBluetoothSection());
        b.f.SectionWithCta sectionWithCtaK = k(rawMbpTabContent.getRePairSection());
        Map<String, HawkeyeManageScreenSectionContent> mapA = a(rawMbpTabContent.a());
        HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContentC = c(rawMbpTabContent.getBandInPossessionSection());
        String bandAccessibility = rawMbpTabContent.getBandAccessibility();
        String str3 = bandAccessibility == null ? StringUtils.EMPTY : bandAccessibility;
        String idAccessibility = rawMbpTabContent.getIdAccessibility();
        String str4 = idAccessibility == null ? StringUtils.EMPTY : idAccessibility;
        String selectedActivatedBandAccessibility = rawMbpTabContent.getSelectedActivatedBandAccessibility();
        String str5 = selectedActivatedBandAccessibility == null ? StringUtils.EMPTY : selectedActivatedBandAccessibility;
        String unselectedActivatedBandAccessibility = rawMbpTabContent.getUnselectedActivatedBandAccessibility();
        String str6 = unselectedActivatedBandAccessibility == null ? StringUtils.EMPTY : unselectedActivatedBandAccessibility;
        String selectedDeactivatedBandAccessibility = rawMbpTabContent.getSelectedDeactivatedBandAccessibility();
        String str7 = selectedDeactivatedBandAccessibility == null ? StringUtils.EMPTY : selectedDeactivatedBandAccessibility;
        String unselectedDeactivatedBandAccessibility = rawMbpTabContent.getUnselectedDeactivatedBandAccessibility();
        String str8 = unselectedDeactivatedBandAccessibility == null ? StringUtils.EMPTY : unselectedDeactivatedBandAccessibility;
        TextWithAccessibility accessibilityText5 = companion.toAccessibilityText(rawMbpTabContent.getPairingUnsuccessfulTitle(), rawMbpTabContent.getPairingUnsuccessfulTitleAccessibility());
        TextWithAccessibility accessibilityText6 = companion.toAccessibilityText(rawMbpTabContent.getPairingUnsuccessfulMessage(), rawMbpTabContent.getPairingUnsuccessfulMessageAccessibility());
        HawkeyeRawMagicBandPlusTabBarContent.RawMagicBandPlusErrorBanners errorBanners = rawMbpTabContent.getErrorBanners();
        HawkeyeErrorBannerScreenContent hawkeyeErrorBannerScreenContentF = f(errorBanners != null ? errorBanners.getReconnectionFailed() : null);
        HawkeyeRawMagicBandPlusTabBarContent.RawMagicBandPlusErrorBanners errorBanners2 = rawMbpTabContent.getErrorBanners();
        HawkeyeErrorBannerScreenContent hawkeyeErrorBannerScreenContentF2 = f(errorBanners2 != null ? errorBanners2.getUnlinkBandFailed() : null);
        HawkeyeRawMagicBandPlusTabBarContent.RawMagicBandPlusErrorBanners errorBanners3 = rawMbpTabContent.getErrorBanners();
        b.HawkeyeMagicBandPlusUnableToLoadDetailsError hawkeyeMagicBandPlusUnableToLoadDetailsErrorN = n(errorBanners3 != null ? errorBanners3.getUnableToLoadDetails() : null);
        HawkeyeErrorBannerScreenContent hawkeyeErrorBannerScreenContentM = m(rawChangeThemeContent.getBandUpdateError());
        HawkeyeManageScreenSectionContent hawkeyeManageScreenSectionContentO = o(rawMbpTabContent.getUnlinkBand());
        b.HawkeyeMBPAssignAdmissionSectionContent hawkeyeMBPAssignAdmissionSectionContentB = b(rawMbpTabContent.getAssignAdmission());
        Map<String, HawkeyeTabBarProductTypesContent.HawkeyeLoaderActionMessage> mapQ = rawMbpTabContent.q();
        if (mapQ == null || (setEntrySet = mapQ.entrySet()) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        } else {
            Set<Map.Entry<String, HawkeyeTabBarProductTypesContent.HawkeyeLoaderActionMessage>> set = setEntrySet;
            mapEmptyMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(set, 10)), 16));
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Pair pair = TuplesKt.to(is.a.valueOf((String) entry.getKey()), TextWithAccessibility.Companion.toAccessibilityText(((HawkeyeTabBarProductTypesContent.HawkeyeLoaderActionMessage) entry.getValue()).getTitle(), ((HawkeyeTabBarProductTypesContent.HawkeyeLoaderActionMessage) entry.getValue()).getTitleAccessibility()));
                mapEmptyMap.put(pair.getFirst(), pair.getSecond());
            }
        }
        Map map = mapEmptyMap;
        b.LinkedStatusStateContent linkedStatusStateContentI = i(rawMbpTabContent.getLinkedStatusState());
        TextWithAccessibility.Companion companion2 = TextWithAccessibility.Companion;
        HawkeyeRawMagicBandPlusTabBarContent.RawProductFetchError fetchingProductError = rawMbpTabContent.getFetchingProductError();
        String backgroundScreenMessage = fetchingProductError != null ? fetchingProductError.getBackgroundScreenMessage() : null;
        HawkeyeRawMagicBandPlusTabBarContent.RawProductFetchError fetchingProductError2 = rawMbpTabContent.getFetchingProductError();
        TextWithAccessibility accessibilityText7 = companion2.toAccessibilityText(backgroundScreenMessage, fetchingProductError2 != null ? fetchingProductError2.getBackgroundScreenMessageAccessibility() : null);
        HawkeyeRawMagicBandPlusTabBarContent.RawProductFetchError fetchingProductError3 = rawMbpTabContent.getFetchingProductError();
        if (fetchingProductError3 == null || (backgroundScreenAssetId = fetchingProductError3.getBackgroundScreenAssetId()) == null || (mAAssetTypeC2 = this.assetCache.get(backgroundScreenAssetId)) == null) {
            mAAssetTypeC2 = vq.c.INSTANCE.c();
        }
        HawkeyeTextWithIcon hawkeyeTextWithIcon = new HawkeyeTextWithIcon(accessibilityText7, mAAssetTypeC2);
        HawkeyeRawMagicBandPlusTabBarContent.RawProductFetchError fetchingProductError4 = rawMbpTabContent.getFetchingProductError();
        String bannerTitle = fetchingProductError4 != null ? fetchingProductError4.getBannerTitle() : null;
        HawkeyeRawMagicBandPlusTabBarContent.RawProductFetchError fetchingProductError5 = rawMbpTabContent.getFetchingProductError();
        TextWithAccessibility accessibilityText8 = companion2.toAccessibilityText(bannerTitle, fetchingProductError5 != null ? fetchingProductError5.getBannerTitleAccessibility() : null);
        HawkeyeRawMagicBandPlusTabBarContent.RawProductFetchError fetchingProductError6 = rawMbpTabContent.getFetchingProductError();
        String bannerMessage = fetchingProductError6 != null ? fetchingProductError6.getBannerMessage() : null;
        HawkeyeRawMagicBandPlusTabBarContent.RawProductFetchError fetchingProductError7 = rawMbpTabContent.getFetchingProductError();
        return new b(accessibilityText, accessibilityText2, str, mAAssetType, str2, accessibilityText3, hawkeyeLinkMoreCta, mapD, accessibilityText4, hawkeyeManageScreenSectionWithCtaStateContentG, hawkeyeManageScreenSectionWithCtaStateContentL, magicBandPlusUpdatesContentJ, magicBandPlusBluetoothContentE, sectionWithCtaK, mapA, hawkeyeManageScreenSectionContentC, str3, str4, str5, str6, str7, str8, accessibilityText5, accessibilityText6, hawkeyeErrorBannerScreenContentF, hawkeyeErrorBannerScreenContentF2, hawkeyeMagicBandPlusUnableToLoadDetailsErrorN, hawkeyeErrorBannerScreenContentM, hawkeyeManageScreenSectionContentO, hawkeyeMBPAssignAdmissionSectionContentB, map, new HawkeyeProductError(hawkeyeTextWithIcon, new HawkeyeErrorBannerScreenContent(accessibilityText8, companion2.toAccessibilityText(bannerMessage, fetchingProductError7 != null ? fetchingProductError7.getBannerMessageAccessibility() : null))), linkedStatusStateContentI);
    }
}
