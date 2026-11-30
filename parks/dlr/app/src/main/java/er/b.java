package er;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import tq.d;
import wq.HawkeyeErrorBannerScreenContent;
import wq.HawkeyeTextWithIcon;
import yr.HawkeyeCmsTextWithIcon;
import yr.j;
import yr.l;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 %2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001eB%\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010#R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010$¨\u0006&"}, d2 = {"Ler/b;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lyr/j;", "Ler/a;", "Lvq/a;", "iconMapper", "Lyq/c;", "deeplinkCache", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lyr/l;", "assetCache", "<init>", "(Lvq/a;Lyq/c;Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "Lyr/j$b;", "legalDisclaimer", "Landroid/text/SpannableString;", "e", "(Lyr/j$b;)Landroid/text/SpannableString;", "Lyr/j$a;", "input", "Lwq/e;", "c", "(Lyr/j$a;)Lwq/e;", "Ler/a$c;", "d", "(Lyr/j$b;)Ler/a$c;", "Lwq/c;", "b", "(Lyr/j;)Lwq/c;", "Ler/a$b;", "a", "(Lyr/j;)Ler/a$b;", "f", "(Lyr/j;)Ler/a;", "Lvq/a;", "Lyq/c;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Companion", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeAssignGuestContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAssignGuestContentMapper.kt\ncom/disney/wdpro/hawkeye/cms/link/assignGuest/HawkeyeAssignGuestContentMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n"})
public final class b implements ModelMapper<j, HawkeyeAssignGuestContent> {

    @NotNull
    private static final String LINK_PLACEHOLDER = "{link}";

    @NotNull
    private final MAAssetCache<l> assetCache;

    @NotNull
    private final yq.c deeplinkCache;

    @NotNull
    private final vq.a iconMapper;

    public b(@NotNull vq.a aVar, @NotNull yq.c cVar, @NotNull MAAssetCache<l> mAAssetCache) {
        Intrinsics.checkNotNullParameter(aVar, "iconMapper");
        Intrinsics.checkNotNullParameter(cVar, "deeplinkCache");
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.iconMapper = aVar;
        this.deeplinkCache = cVar;
        this.assetCache = mAAssetCache;
    }

    private final HawkeyeAssignGuestContent.HawkeyeAddAGuestCta a(j input) {
        HawkeyeTextWithIcon map = this.iconMapper.map(new HawkeyeCmsTextWithIcon(input.getAssetID(), input.getAddGuest(), input.getAddGuestAccessibility()));
        if (map == null) {
            map = new HawkeyeTextWithIcon(TextWithAccessibility.Companion.toAccessibilityText(input.getAddGuest(), input.getAddGuestAccessibility()), vq.c.INSTANCE.c());
        }
        String addGuestDeeplinkId = input.getAddGuestDeeplinkId();
        return new HawkeyeAssignGuestContent.HawkeyeAddAGuestCta(map, addGuestDeeplinkId != null ? this.deeplinkCache.a(addGuestDeeplinkId) : null);
    }

    private final HawkeyeErrorBannerScreenContent b(j input) {
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        return new HawkeyeErrorBannerScreenContent(companion.toAccessibilityText(input.getAssignFailedErrorTitle(), input.getAssignFailedErrorTitleAccessibility()), companion.toAccessibilityText(input.getAssignFailedErrorMessage(), input.getAssignFailedErrorMessageAccessibility()));
    }

    private final HawkeyeTextWithIcon c(j.CompletionMessageRawContent input) {
        HawkeyeTextWithIcon map = this.iconMapper.map(new HawkeyeCmsTextWithIcon(input.getAssetId(), input.getText(), input.getTextAccessibility()));
        return map == null ? new HawkeyeTextWithIcon(TextWithAccessibility.Companion.toAccessibilityText(input.getText(), input.getTextAccessibility()), vq.c.INSTANCE.c()) : map;
    }

    private final HawkeyeAssignGuestContent.HawkeyeAddGuestLegalDisclaimer d(j.LegalDisclaimerRawContent legalDisclaimer) {
        String url;
        String str = StringUtils.EMPTY;
        if (legalDisclaimer == null) {
            return new HawkeyeAssignGuestContent.HawkeyeAddGuestLegalDisclaimer(new SpannableString(StringUtils.EMPTY), StringUtils.EMPTY, StringUtils.EMPTY);
        }
        SpannableString spannableStringE = e(legalDisclaimer);
        j.LegalDisclaimerRawContent.LinkRawContent link = legalDisclaimer.getLink();
        if (link == null || (url = link.getUrl()) == null) {
            url = StringUtils.EMPTY;
        }
        String paragraphAccessibility = legalDisclaimer.getParagraphAccessibility();
        if (paragraphAccessibility != null) {
            str = paragraphAccessibility;
        }
        return new HawkeyeAssignGuestContent.HawkeyeAddGuestLegalDisclaimer(spannableStringE, url, str);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0051  */
    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    private final SpannableString e(j.LegalDisclaimerRawContent legalDisclaimer) {
        String str;
        String strReplace$default;
        SpannableString spannableString;
        String str2;
        Integer num;
        j.LegalDisclaimerRawContent.LinkRawContent link = legalDisclaimer.getLink();
        String text = link != null ? link.getText() : null;
        j.LegalDisclaimerRawContent.LinkRawContent link2 = legalDisclaimer.getLink();
        String url = link2 != null ? link2.getUrl() : null;
        if (text == null || url == null) {
            return new SpannableString(legalDisclaimer.getParagraph());
        }
        String paragraph = legalDisclaimer.getParagraph();
        if (paragraph != null) {
            str = text;
            strReplace$default = StringsKt.replace$default(paragraph, LINK_PLACEHOLDER, str, false, 4, (Object) null);
            if (strReplace$default == null) {
            }
            String str3 = strReplace$default;
            spannableString = new SpannableString(str3);
            str2 = str;
            Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default(str3, str2, 0, false, 6, (Object) null));
            num = numValueOf.intValue() != -1 ? numValueOf : null;
            if (num != null) {
                int iIntValue = num.intValue();
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#0079BC")), iIntValue, str2.length() + iIntValue, 33);
            }
            return spannableString;
        }
        str = text;
        strReplace$default = StringUtils.EMPTY;
        String str4 = strReplace$default;
        spannableString = new SpannableString(str4);
        str2 = str;
        Integer numValueOf2 = Integer.valueOf(StringsKt.indexOf$default(str4, str2, 0, false, 6, (Object) null));
        if (numValueOf2.intValue() != -1) {
        }
        if (num != null) {
            int iIntValue2 = num.intValue();
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#0079BC")), iIntValue2, str2.length() + iIntValue2, 33);
        }
        return spannableString;
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public HawkeyeAssignGuestContent map(@NotNull j input) {
        MAAssetType mALocalLottieAsset;
        HawkeyeTextWithIcon hawkeyeTextWithIconA;
        Intrinsics.checkNotNullParameter(input, "input");
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(input.getScreenTitle(), input.getScreenTitleAccessibility());
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(input.getHeader(), input.getHeaderAccessibility());
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(input.getSubHeader(), input.getSubHeaderAccessibility());
        TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(input.getContinueCta(), input.getContinueCtaAccessibility());
        Boolean continueCtaShouldSkipToCompletionPage = input.getContinueCtaShouldSkipToCompletionPage();
        boolean zBooleanValue = continueCtaShouldSkipToCompletionPage != null ? continueCtaShouldSkipToCompletionPage.booleanValue() : false;
        HawkeyeAssignGuestContent.HawkeyeAddAGuestCta hawkeyeAddAGuestCtaA = a(input);
        TextWithAccessibility accessibilityText5 = companion.toAccessibilityText(input.getBandIdTitle(), input.getBandIdTitleAccessibility());
        String backgroundAssetId = input.getBackgroundAssetId();
        if (backgroundAssetId == null || (mALocalLottieAsset = this.assetCache.get(backgroundAssetId)) == null) {
            mALocalLottieAsset = new MAAssetType.MALottieAsset.MALocalLottieAsset(d.temp_hawkeye_assign_bg, MAAssetType.MAVideoLoopMode.LOOP);
        }
        MAAssetType mAAssetType = mALocalLottieAsset;
        TextWithAccessibility accessibilityText6 = companion.toAccessibilityText(input.getMeSuffix(), input.getMeSuffixAccessibility());
        HawkeyeErrorBannerScreenContent hawkeyeErrorBannerScreenContentB = b(input);
        TextWithAccessibility accessibilityText7 = companion.toAccessibilityText(input.getLoadingMessage(), input.getLoadingMessageAccessibility());
        j.CompletionMessageRawContent completionMessage = input.getCompletionMessage();
        if (completionMessage == null || (hawkeyeTextWithIconA = c(completionMessage)) == null) {
            hawkeyeTextWithIconA = HawkeyeTextWithIcon.INSTANCE.a();
        }
        HawkeyeTextWithIcon hawkeyeTextWithIcon = hawkeyeTextWithIconA;
        HawkeyeAssignGuestContent.HawkeyeAddGuestLegalDisclaimer hawkeyeAddGuestLegalDisclaimerD = d(input.getLegalDisclaimer());
        MAAssetType.MAImageAsset mAImageAssetC = this.assetCache.get("ticketIcon");
        if (mAImageAssetC == null) {
            mAImageAssetC = vq.c.INSTANCE.c();
        }
        MAAssetType.MAImageAsset mAImageAsset = mAImageAssetC;
        MAAssetType.MAImageAsset mAImageAssetC2 = this.assetCache.get("passIcon");
        if (mAImageAssetC2 == null) {
            mAImageAssetC2 = vq.c.INSTANCE.c();
        }
        MAAssetType.MAImageAsset mAImageAsset2 = mAImageAssetC2;
        MAAssetType.MAImageAsset mAImageAssetC3 = this.assetCache.get("specialEventIcon");
        if (mAImageAssetC3 == null) {
            mAImageAssetC3 = vq.c.INSTANCE.c();
        }
        return new HawkeyeAssignGuestContent(accessibilityText, accessibilityText2, accessibilityText3, accessibilityText4, zBooleanValue, hawkeyeAddAGuestCtaA, accessibilityText5, mAAssetType, accessibilityText6, hawkeyeErrorBannerScreenContentB, accessibilityText7, hawkeyeTextWithIcon, hawkeyeAddGuestLegalDisclaimerD, mAImageAsset, mAImageAsset2, mAImageAssetC3);
    }
}
