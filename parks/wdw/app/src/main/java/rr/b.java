package rr;

import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kr.HawkeyeErrorBannerScreenContent;
import kr.HawkeyeFullScreenErrorState;
import kr.HawkeyeTextWithIcon;
import mr.DeepLinkDestination;
import ms.i;
import ms.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0014¨\u0006\u0015"}, d2 = {"Lrr/b;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lms/i;", "Lrr/a;", "Lmr/c;", "deeplinkCache", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lms/l;", "assetCache", "<init>", "(Lmr/c;Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "Lms/i$k;", "errorStates", "Lrr/a$d;", "a", "(Lms/i$k;)Lrr/a$d;", "input", "b", "(Lms/i;)Lrr/a;", "Lmr/c;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeAssignAdmissionContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAssignAdmissionContentMapper.kt\ncom/disney/wdpro/hawkeye/cms/link/assignAdmission/HawkeyeAssignAdmissionContentMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,140:1\n1#2:141\n*E\n"})
public final class b implements ModelMapper<i, HawkeyeAssignAdmissionContent> {

    @NotNull
    private final MAAssetCache<l> assetCache;

    @NotNull
    private final mr.c deeplinkCache;

    public b(@NotNull mr.c cVar, @NotNull MAAssetCache<l> mAAssetCache) {
        Intrinsics.checkNotNullParameter(cVar, "deeplinkCache");
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.deeplinkCache = cVar;
        this.assetCache = mAAssetCache;
    }

    private final HawkeyeAssignAdmissionContent.ErrorStates a(i.HawkeyeRawErrorStates errorStates) {
        MAAssetType mAAssetTypeC;
        i.HawkeyeRawErrorBanner errorBanner;
        i.HawkeyeRawErrorBanner errorBanner2;
        i.HawkeyeRawErrorBanner errorBanner3;
        i.HawkeyeRawErrorBanner errorBanner4;
        String assetId;
        String messageAccessibility = null;
        i.HawkeyeRawRemoveErrorBanner removeErrorBanner = errorStates != null ? errorStates.getRemoveErrorBanner() : null;
        i.HawkeyeRawAssignErrorBanner assignErrorBanner = errorStates != null ? errorStates.getAssignErrorBanner() : null;
        i.HawkeyeRawFullScreenError fullScreenError = errorStates != null ? errorStates.getFullScreenError() : null;
        HawkeyeErrorBannerScreenContent.Companion companion = HawkeyeErrorBannerScreenContent.INSTANCE;
        HawkeyeErrorBannerScreenContent hawkeyeErrorBannerScreenContentA = companion.a(removeErrorBanner != null ? removeErrorBanner.getTitle() : null, removeErrorBanner != null ? removeErrorBanner.getTitleAccessibility() : null, removeErrorBanner != null ? removeErrorBanner.getMessage() : null, removeErrorBanner != null ? removeErrorBanner.getMessageAccessibility() : null);
        HawkeyeErrorBannerScreenContent hawkeyeErrorBannerScreenContentA2 = companion.a(assignErrorBanner != null ? assignErrorBanner.getTitle() : null, assignErrorBanner != null ? assignErrorBanner.getTitleAccessibility() : null, assignErrorBanner != null ? assignErrorBanner.getMessage() : null, assignErrorBanner != null ? assignErrorBanner.getMessageAccessibility() : null);
        TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(fullScreenError != null ? fullScreenError.getMessage() : null, fullScreenError != null ? fullScreenError.getMessageAccessibility() : null);
        if (fullScreenError == null || (assetId = fullScreenError.getAssetId()) == null || (mAAssetTypeC = this.assetCache.get(assetId)) == null) {
            mAAssetTypeC = jr.c.INSTANCE.c();
        }
        HawkeyeTextWithIcon hawkeyeTextWithIcon = new HawkeyeTextWithIcon(accessibilityText, mAAssetTypeC);
        String title = (fullScreenError == null || (errorBanner4 = fullScreenError.getErrorBanner()) == null) ? null : errorBanner4.getTitle();
        String titleAccessibility = (fullScreenError == null || (errorBanner3 = fullScreenError.getErrorBanner()) == null) ? null : errorBanner3.getTitleAccessibility();
        String message = (fullScreenError == null || (errorBanner2 = fullScreenError.getErrorBanner()) == null) ? null : errorBanner2.getMessage();
        if (fullScreenError != null && (errorBanner = fullScreenError.getErrorBanner()) != null) {
            messageAccessibility = errorBanner.getMessageAccessibility();
        }
        return new HawkeyeAssignAdmissionContent.ErrorStates(hawkeyeErrorBannerScreenContentA, hawkeyeErrorBannerScreenContentA2, new HawkeyeFullScreenErrorState(hawkeyeTextWithIcon, companion.a(title, titleAccessibility, message, messageAccessibility)));
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HawkeyeAssignAdmissionContent map(@NotNull i input) {
        MAAssetType mAAssetTypeC;
        MAAssetType mAAssetTypeC2;
        MAAssetType mAAssetTypeC3;
        MAAssetType mAAssetTypeC4;
        DeepLinkDestination deepLinkDestinationA;
        String str;
        MAAssetType mAAssetTypeC5;
        String deeplinkId;
        i.HawkeyeRawRemove remove;
        i.HawkeyeRawRemove remove2;
        i.HawkeyeRawCTA reassignCTA;
        i.HawkeyeRawCTA reassignCTA2;
        i.HawkeyeRawCTA removeIconLabelCTA;
        String deeplinkId2;
        i.HawkeyeRawCTA removeIconLabelCTA2;
        String assetId;
        i.HawkeyeRawCTA removeIconLabelCTA3;
        i.HawkeyeRawCTA removeIconLabelCTA4;
        i.HawkeyeRawCTA headerIconLabelCTA;
        String deeplinkId3;
        i.HawkeyeRawCTA headerIconLabelCTA2;
        String assetId2;
        i.HawkeyeRawCTA headerIconLabelCTA3;
        i.HawkeyeRawCTA headerIconLabelCTA4;
        i.HawkeyeRawRefresh refresh;
        i.HawkeyeRawRefresh refresh2;
        i.HawkeyeRawCompletionMessage reassign;
        String assetId3;
        i.HawkeyeRawCompletionMessage reassign2;
        i.HawkeyeRawCompletionMessage reassign3;
        i.HawkeyeRawCompletionMessage assign;
        String assetId4;
        i.HawkeyeRawCompletionMessage assign2;
        i.HawkeyeRawCompletionMessage assign3;
        i.HawkeyeRawCompletionMessage remove3;
        String assetId5;
        i.HawkeyeRawCompletionMessage remove4;
        i.HawkeyeRawCompletionMessage remove5;
        i.HawkeyeRawCTA secondaryCTA;
        i.HawkeyeRawCTA secondaryCTA2;
        i.HawkeyeRawAssignX assign4;
        i.HawkeyeRawAssignX assign5;
        i.HawkeyeRawHeaderSubtitle headerSubtitle;
        i.HawkeyeRawHeaderSubtitle headerSubtitle2;
        i.HawkeyeRawHeaderTitle currentHeaderTitle;
        i.HawkeyeRawHeaderTitle currentHeaderTitle2;
        i.HawkeyeRawHeaderTitle headerTitle;
        i.HawkeyeRawHeaderTitle headerTitle2;
        i.HawkeyeRawScreenTitle screenTitle;
        i.HawkeyeRawScreenTitle screenTitle2;
        i.HawkeyeRawAssignX assign6;
        i.HawkeyeRawAssignX assign7;
        i.HawkeyeRawHeaderSubtitle headerSubtitle3;
        i.HawkeyeRawHeaderSubtitle headerSubtitle4;
        i.HawkeyeRawHeaderTitle headerTitle3;
        i.HawkeyeRawHeaderTitle headerTitle4;
        i.HawkeyeRawScreenTitle screenTitle3;
        i.HawkeyeRawScreenTitle screenTitle4;
        Intrinsics.checkNotNullParameter(input, "input");
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        i.HawkeyeRawAssign assign8 = input.getAssign();
        String text = (assign8 == null || (screenTitle4 = assign8.getScreenTitle()) == null) ? null : screenTitle4.getText();
        i.HawkeyeRawAssign assign9 = input.getAssign();
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(text, (assign9 == null || (screenTitle3 = assign9.getScreenTitle()) == null) ? null : screenTitle3.getTextAccessibility());
        i.HawkeyeRawAssign assign10 = input.getAssign();
        String text2 = (assign10 == null || (headerTitle4 = assign10.getHeaderTitle()) == null) ? null : headerTitle4.getText();
        i.HawkeyeRawAssign assign11 = input.getAssign();
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(text2, (assign11 == null || (headerTitle3 = assign11.getHeaderTitle()) == null) ? null : headerTitle3.getTextAccessibility());
        i.HawkeyeRawAssign assign12 = input.getAssign();
        String text3 = (assign12 == null || (headerSubtitle4 = assign12.getHeaderSubtitle()) == null) ? null : headerSubtitle4.getText();
        i.HawkeyeRawAssign assign13 = input.getAssign();
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(text3, (assign13 == null || (headerSubtitle3 = assign13.getHeaderSubtitle()) == null) ? null : headerSubtitle3.getTextAccessibility());
        i.HawkeyeRawLoaders loaders = input.getLoaders();
        String text4 = (loaders == null || (assign7 = loaders.getAssign()) == null) ? null : assign7.getText();
        i.HawkeyeRawLoaders loaders2 = input.getLoaders();
        HawkeyeAssignAdmissionContent.Assign assign14 = new HawkeyeAssignAdmissionContent.Assign(accessibilityText, accessibilityText2, accessibilityText3, companion.toAccessibilityText(text4, (loaders2 == null || (assign6 = loaders2.getAssign()) == null) ? null : assign6.getTextAccessibility()));
        i.HawkeyeRawReassign reassign4 = input.getReassign();
        String text5 = (reassign4 == null || (screenTitle2 = reassign4.getScreenTitle()) == null) ? null : screenTitle2.getText();
        i.HawkeyeRawReassign reassign5 = input.getReassign();
        TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(text5, (reassign5 == null || (screenTitle = reassign5.getScreenTitle()) == null) ? null : screenTitle.getTextAccessibility());
        i.HawkeyeRawReassign reassign6 = input.getReassign();
        String text6 = (reassign6 == null || (headerTitle2 = reassign6.getHeaderTitle()) == null) ? null : headerTitle2.getText();
        i.HawkeyeRawReassign reassign7 = input.getReassign();
        TextWithAccessibility accessibilityText5 = companion.toAccessibilityText(text6, (reassign7 == null || (headerTitle = reassign7.getHeaderTitle()) == null) ? null : headerTitle.getTextAccessibility());
        i.HawkeyeRawReassign reassign8 = input.getReassign();
        String text7 = (reassign8 == null || (currentHeaderTitle2 = reassign8.getCurrentHeaderTitle()) == null) ? null : currentHeaderTitle2.getText();
        i.HawkeyeRawReassign reassign9 = input.getReassign();
        TextWithAccessibility accessibilityText6 = companion.toAccessibilityText(text7, (reassign9 == null || (currentHeaderTitle = reassign9.getCurrentHeaderTitle()) == null) ? null : currentHeaderTitle.getTextAccessibility());
        i.HawkeyeRawReassign reassign10 = input.getReassign();
        String text8 = (reassign10 == null || (headerSubtitle2 = reassign10.getHeaderSubtitle()) == null) ? null : headerSubtitle2.getText();
        i.HawkeyeRawReassign reassign11 = input.getReassign();
        TextWithAccessibility accessibilityText7 = companion.toAccessibilityText(text8, (reassign11 == null || (headerSubtitle = reassign11.getHeaderSubtitle()) == null) ? null : headerSubtitle.getTextAccessibility());
        i.HawkeyeRawLoaders loaders3 = input.getLoaders();
        String text9 = (loaders3 == null || (assign5 = loaders3.getAssign()) == null) ? null : assign5.getText();
        i.HawkeyeRawLoaders loaders4 = input.getLoaders();
        HawkeyeAssignAdmissionContent.ReAssign reAssign = new HawkeyeAssignAdmissionContent.ReAssign(accessibilityText4, accessibilityText5, accessibilityText7, companion.toAccessibilityText(text9, (loaders4 == null || (assign4 = loaders4.getAssign()) == null) ? null : assign4.getTextAccessibility()), accessibilityText6);
        i.HawkeyeRawCallToActions callToActions = input.getCallToActions();
        i.HawkeyeRawCTA primaryCTA = callToActions != null ? callToActions.getPrimaryCTA() : null;
        i.HawkeyeRawCallToActions callToActions2 = input.getCallToActions();
        i.HawkeyeRawCTA reassignCTA3 = callToActions2 != null ? callToActions2.getReassignCTA() : null;
        HawkeyeAssignAdmissionContent.HawkeyePrimaryCtaContent hawkeyePrimaryCtaContent = new HawkeyeAssignAdmissionContent.HawkeyePrimaryCtaContent(companion.toAccessibilityText(primaryCTA != null ? primaryCTA.getText() : null, primaryCTA != null ? primaryCTA.getTextAccessibility() : null), companion.toAccessibilityText(reassignCTA3 != null ? reassignCTA3.getText() : null, reassignCTA3 != null ? reassignCTA3.getTextAccessibility() : null));
        i.HawkeyeRawCallToActions callToActions3 = input.getCallToActions();
        String text10 = (callToActions3 == null || (secondaryCTA2 = callToActions3.getSecondaryCTA()) == null) ? null : secondaryCTA2.getText();
        i.HawkeyeRawCallToActions callToActions4 = input.getCallToActions();
        TextWithAccessibility accessibilityText8 = companion.toAccessibilityText(text10, (callToActions4 == null || (secondaryCTA = callToActions4.getSecondaryCTA()) == null) ? null : secondaryCTA.getTextAccessibility());
        i.HawkeyeRawCompletionMessages completionMessage = input.getCompletionMessage();
        String text11 = (completionMessage == null || (remove5 = completionMessage.getRemove()) == null) ? null : remove5.getText();
        i.HawkeyeRawCompletionMessages completionMessage2 = input.getCompletionMessage();
        TextWithAccessibility accessibilityText9 = companion.toAccessibilityText(text11, (completionMessage2 == null || (remove4 = completionMessage2.getRemove()) == null) ? null : remove4.getTextAccessibility());
        i.HawkeyeRawCompletionMessages completionMessage3 = input.getCompletionMessage();
        if (completionMessage3 == null || (remove3 = completionMessage3.getRemove()) == null || (assetId5 = remove3.getAssetId()) == null || (mAAssetTypeC = this.assetCache.get(assetId5)) == null) {
            mAAssetTypeC = jr.c.INSTANCE.c();
        }
        HawkeyeTextWithIcon hawkeyeTextWithIcon = new HawkeyeTextWithIcon(accessibilityText9, mAAssetTypeC);
        i.HawkeyeRawCompletionMessages completionMessage4 = input.getCompletionMessage();
        String text12 = (completionMessage4 == null || (assign3 = completionMessage4.getAssign()) == null) ? null : assign3.getText();
        i.HawkeyeRawCompletionMessages completionMessage5 = input.getCompletionMessage();
        TextWithAccessibility accessibilityText10 = companion.toAccessibilityText(text12, (completionMessage5 == null || (assign2 = completionMessage5.getAssign()) == null) ? null : assign2.getTextAccessibility());
        i.HawkeyeRawCompletionMessages completionMessage6 = input.getCompletionMessage();
        if (completionMessage6 == null || (assign = completionMessage6.getAssign()) == null || (assetId4 = assign.getAssetId()) == null || (mAAssetTypeC2 = this.assetCache.get(assetId4)) == null) {
            mAAssetTypeC2 = jr.c.INSTANCE.c();
        }
        HawkeyeTextWithIcon hawkeyeTextWithIcon2 = new HawkeyeTextWithIcon(accessibilityText10, mAAssetTypeC2);
        i.HawkeyeRawCompletionMessages completionMessage7 = input.getCompletionMessage();
        String text13 = (completionMessage7 == null || (reassign3 = completionMessage7.getReassign()) == null) ? null : reassign3.getText();
        i.HawkeyeRawCompletionMessages completionMessage8 = input.getCompletionMessage();
        TextWithAccessibility accessibilityText11 = companion.toAccessibilityText(text13, (completionMessage8 == null || (reassign2 = completionMessage8.getReassign()) == null) ? null : reassign2.getTextAccessibility());
        i.HawkeyeRawCompletionMessages completionMessage9 = input.getCompletionMessage();
        if (completionMessage9 == null || (reassign = completionMessage9.getReassign()) == null || (assetId3 = reassign.getAssetId()) == null || (mAAssetTypeC3 = this.assetCache.get(assetId3)) == null) {
            mAAssetTypeC3 = jr.c.INSTANCE.c();
        }
        HawkeyeAssignAdmissionContent.CompletionMessages completionMessages = new HawkeyeAssignAdmissionContent.CompletionMessages(hawkeyeTextWithIcon, hawkeyeTextWithIcon2, new HawkeyeTextWithIcon(accessibilityText11, mAAssetTypeC3));
        i.HawkeyeRawLoaders loaders5 = input.getLoaders();
        String text14 = (loaders5 == null || (refresh2 = loaders5.getRefresh()) == null) ? null : refresh2.getText();
        i.HawkeyeRawLoaders loaders6 = input.getLoaders();
        TextWithAccessibility accessibilityText12 = companion.toAccessibilityText(text14, (loaders6 == null || (refresh = loaders6.getRefresh()) == null) ? null : refresh.getTextAccessibility());
        MAAssetType.MAImageAsset mAImageAssetC = this.assetCache.get(HawkeyeAssignableGuestsInfo.c.TICKET.getAssetCacheId());
        if (mAImageAssetC == null) {
            mAImageAssetC = jr.c.INSTANCE.c();
        }
        MAAssetType.MAImageAsset mAImageAsset = mAImageAssetC;
        MAAssetType.MAImageAsset mAImageAssetC2 = this.assetCache.get(HawkeyeAssignableGuestsInfo.c.PASS.getAssetCacheId());
        if (mAImageAssetC2 == null) {
            mAImageAssetC2 = jr.c.INSTANCE.c();
        }
        MAAssetType.MAImageAsset mAImageAsset2 = mAImageAssetC2;
        MAAssetType.MAImageAsset mAImageAssetC3 = this.assetCache.get(HawkeyeAssignableGuestsInfo.c.SPECIAL_EVENT.getAssetCacheId());
        if (mAImageAssetC3 == null) {
            mAImageAssetC3 = jr.c.INSTANCE.c();
        }
        MAAssetType.MAImageAsset mAImageAsset3 = mAImageAssetC3;
        i.HawkeyeRawCallToActions callToActions5 = input.getCallToActions();
        String text15 = (callToActions5 == null || (headerIconLabelCTA4 = callToActions5.getHeaderIconLabelCTA()) == null) ? null : headerIconLabelCTA4.getText();
        i.HawkeyeRawCallToActions callToActions6 = input.getCallToActions();
        TextWithAccessibility accessibilityText13 = companion.toAccessibilityText(text15, (callToActions6 == null || (headerIconLabelCTA3 = callToActions6.getHeaderIconLabelCTA()) == null) ? null : headerIconLabelCTA3.getTextAccessibility());
        i.HawkeyeRawCallToActions callToActions7 = input.getCallToActions();
        if (callToActions7 == null || (headerIconLabelCTA2 = callToActions7.getHeaderIconLabelCTA()) == null || (assetId2 = headerIconLabelCTA2.getAssetId()) == null || (mAAssetTypeC4 = this.assetCache.get(assetId2)) == null) {
            mAAssetTypeC4 = jr.c.INSTANCE.c();
        }
        HawkeyeTextWithIcon hawkeyeTextWithIcon3 = new HawkeyeTextWithIcon(accessibilityText13, mAAssetTypeC4);
        i.HawkeyeRawCallToActions callToActions8 = input.getCallToActions();
        if (callToActions8 == null || (headerIconLabelCTA = callToActions8.getHeaderIconLabelCTA()) == null || (deeplinkId3 = headerIconLabelCTA.getDeeplinkId()) == null) {
            deepLinkDestinationA = null;
            str = null;
        } else {
            deepLinkDestinationA = this.deeplinkCache.a(deeplinkId3);
            str = null;
        }
        HawkeyeAssignAdmissionContent.HawkeyeAssignAdmissionPageCta hawkeyeAssignAdmissionPageCta = new HawkeyeAssignAdmissionContent.HawkeyeAssignAdmissionPageCta(hawkeyeTextWithIcon3, deepLinkDestinationA);
        i.HawkeyeRawCallToActions callToActions9 = input.getCallToActions();
        String text16 = (callToActions9 == null || (removeIconLabelCTA4 = callToActions9.getRemoveIconLabelCTA()) == null) ? str : removeIconLabelCTA4.getText();
        i.HawkeyeRawCallToActions callToActions10 = input.getCallToActions();
        TextWithAccessibility accessibilityText14 = companion.toAccessibilityText(text16, (callToActions10 == null || (removeIconLabelCTA3 = callToActions10.getRemoveIconLabelCTA()) == null) ? str : removeIconLabelCTA3.getTextAccessibility());
        i.HawkeyeRawCallToActions callToActions11 = input.getCallToActions();
        if (callToActions11 == null || (removeIconLabelCTA2 = callToActions11.getRemoveIconLabelCTA()) == null || (assetId = removeIconLabelCTA2.getAssetId()) == null || (mAAssetTypeC5 = this.assetCache.get(assetId)) == null) {
            mAAssetTypeC5 = jr.c.INSTANCE.c();
        }
        HawkeyeTextWithIcon hawkeyeTextWithIcon4 = new HawkeyeTextWithIcon(accessibilityText14, mAAssetTypeC5);
        i.HawkeyeRawCallToActions callToActions12 = input.getCallToActions();
        String textAccessibility = null;
        HawkeyeAssignAdmissionContent.HawkeyeAssignAdmissionPageCta hawkeyeAssignAdmissionPageCta2 = new HawkeyeAssignAdmissionContent.HawkeyeAssignAdmissionPageCta(hawkeyeTextWithIcon4, (callToActions12 == null || (removeIconLabelCTA = callToActions12.getRemoveIconLabelCTA()) == null || (deeplinkId2 = removeIconLabelCTA.getDeeplinkId()) == null) ? null : this.deeplinkCache.a(deeplinkId2));
        i.HawkeyeRawCallToActions callToActions13 = input.getCallToActions();
        String text17 = (callToActions13 == null || (reassignCTA2 = callToActions13.getReassignCTA()) == null) ? null : reassignCTA2.getText();
        i.HawkeyeRawCallToActions callToActions14 = input.getCallToActions();
        TextWithAccessibility accessibilityText15 = companion.toAccessibilityText(text17, (callToActions14 == null || (reassignCTA = callToActions14.getReassignCTA()) == null) ? null : reassignCTA.getTextAccessibility());
        i.HawkeyeRawLoaders loaders7 = input.getLoaders();
        String text18 = (loaders7 == null || (remove2 = loaders7.getRemove()) == null) ? null : remove2.getText();
        i.HawkeyeRawLoaders loaders8 = input.getLoaders();
        if (loaders8 != null && (remove = loaders8.getRemove()) != null) {
            textAccessibility = remove.getTextAccessibility();
        }
        TextWithAccessibility accessibilityText16 = companion.toAccessibilityText(text18, textAccessibility);
        i.HawkeyeRawDisclaimer legalDisclaimer = input.getLegalDisclaimer();
        String paragraph = legalDisclaimer != null ? legalDisclaimer.getParagraph() : null;
        i.HawkeyeRawDisclaimer legalDisclaimer2 = input.getLegalDisclaimer();
        TextWithAccessibility accessibilityText17 = companion.toAccessibilityText(paragraph, legalDisclaimer2 != null ? legalDisclaimer2.getParagraphAccessibility() : null);
        i.HawkeyeRawDisclaimer legalDisclaimer3 = input.getLegalDisclaimer();
        DeepLinkDestination deepLinkDestinationA2 = (legalDisclaimer3 == null || (deeplinkId = legalDisclaimer3.getDeeplinkId()) == null) ? null : this.deeplinkCache.a(deeplinkId);
        i.HawkeyeRawDisclaimer legalDisclaimer4 = input.getLegalDisclaimer();
        String deeplinkText = legalDisclaimer4 != null ? legalDisclaimer4.getDeeplinkText() : null;
        i.HawkeyeRawDisclaimer legalDisclaimer5 = input.getLegalDisclaimer();
        return new HawkeyeAssignAdmissionContent(assign14, reAssign, hawkeyeAssignAdmissionPageCta, hawkeyeAssignAdmissionPageCta2, accessibilityText15, hawkeyePrimaryCtaContent, accessibilityText8, accessibilityText12, accessibilityText16, mAImageAsset, mAImageAsset2, mAImageAsset3, new HawkeyeAssignAdmissionContent.Disclaimer(accessibilityText17, deepLinkDestinationA2, companion.toAccessibilityText(deeplinkText, legalDisclaimer5 != null ? legalDisclaimer5.getDeeplinkText() : null)), completionMessages, a(input.getErrorStates()));
    }
}
