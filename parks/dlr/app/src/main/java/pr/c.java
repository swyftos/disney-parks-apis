package pr;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.MACoreCollectionExtensions;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wq.HawkeyeTextWithIcon;
import yr.HawkeyeRawMbpUpdateContent;
import yr.l;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 ;2\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\u00020\u0004:\u0001<B%\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00100\u000e2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000f0\u000e2\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0014J/\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00170\u000e2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00170\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u0014J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ/\u0010#\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\u000e2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001f0\u000eH\u0002¢\u0006\u0004\b#\u0010\u0014J\u001b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b'\u0010(J)\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010+\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b.\u0010/J/\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00100\u000e2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0002¢\u0006\u0004\b0\u0010\u0014J\u0017\u00104\u001a\u0002032\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b4\u00105J\u0019\u00106\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b6\u00107R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00108R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00109R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010:¨\u0006="}, d2 = {"Lpr/c;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lyr/t;", "Lpr/b;", "Lcom/disney/wdpro/ma/support/core/extensions/MACoreCollectionExtensions;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lyr/l;", "assetCache", "Lyq/c;", "deeplinkCache", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;Lyq/c;)V", StringUtils.EMPTY, StringUtils.EMPTY, StringUtils.EMPTY, "takingLongerWarningTimeInMinutes", "Lpr/f;", "i", "(Ljava/util/Map;)Ljava/util/Map;", "updateEstimatedTimes", "h", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "updateInformation", "Lpr/a;", "e", "input", "Lpr/b$e;", "b", "(Lyr/t;)Lpr/b$e;", "Lyr/t$c;", "rawCtaStates", "Lpr/e;", "Lpr/b$g;", "c", "Lyr/t$f;", "troubleshootingGuide", "Lpr/b$f;", "d", "(Lyr/t$f;)Lpr/b$f;", "Lyr/t$h;", "threeStepLoader", "fourStepLoader", StringUtils.EMPTY, "Lpr/b$c;", "f", "(Lyr/t$h;Lyr/t$h;)Ljava/util/List;", "j", "Lyr/t$h$a;", "rawStep", "Lpr/b$c$a;", "k", "(Lyr/t$h$a;)Lpr/b$c$a;", "g", "(Lyr/t;)Lpr/b;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lyq/c;", "Companion", "a", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMbpUpdateContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMbpUpdateContentMapper.kt\ncom/disney/wdpro/hawkeye/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContentMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,248:1\n1#2:249\n1#2:260\n1#2:273\n1#2:286\n1#2:301\n1#2:320\n136#3,9:250\n216#3:259\n217#3:261\n145#3:262\n136#3,9:263\n216#3:272\n217#3:274\n145#3:275\n136#3,9:276\n216#3:285\n217#3:287\n145#3:288\n136#3,9:289\n216#3:298\n217#3:302\n145#3:303\n136#3,9:308\n216#3:317\n217#3:321\n145#3:322\n1400#4,2:299\n1400#4,2:318\n1563#5:304\n1634#5,3:305\n*S KotlinDebug\n*F\n+ 1 HawkeyeMbpUpdateContentMapper.kt\ncom/disney/wdpro/hawkeye/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContentMapper\n*L\n84#1:260\n97#1:273\n109#1:286\n170#1:301\n231#1:320\n84#1:250,9\n84#1:259\n84#1:261\n84#1:262\n97#1:263,9\n97#1:272\n97#1:274\n97#1:275\n109#1:276,9\n109#1:285\n109#1:287\n109#1:288\n170#1:289,9\n170#1:298\n170#1:302\n170#1:303\n231#1:308,9\n231#1:317\n231#1:321\n231#1:322\n171#1:299,2\n232#1:318,2\n186#1:304\n186#1:305,3\n*E\n"})
public final class c implements ModelMapper<HawkeyeRawMbpUpdateContent, HawkeyeMbpUpdateContent>, MACoreCollectionExtensions {
    private static final int DEFAULT_PROCESS_TIMEOUT_IN_SECONDS = 480;

    @NotNull
    private final MAAssetCache<l> assetCache;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final yq.c deeplinkCache;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<HawkeyeRawMbpUpdateContent.HawkeyeRawUpdateStepsConfig.HawkeyeRawProgressStep, HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig.ProgressStep> {
        b(Object obj) {
            super(1, obj, c.class, "rawProgressStepToProgress", "rawProgressStepToProgress(Lcom/disney/wdpro/hawkeye/cms/raw/HawkeyeRawMbpUpdateContent$HawkeyeRawUpdateStepsConfig$HawkeyeRawProgressStep;)Lcom/disney/wdpro/hawkeye/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeMbpUpdateConfig$ProgressStep;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig.ProgressStep invoke(HawkeyeRawMbpUpdateContent.HawkeyeRawUpdateStepsConfig.HawkeyeRawProgressStep hawkeyeRawProgressStep) {
            Intrinsics.checkNotNullParameter(hawkeyeRawProgressStep, "p0");
            return ((c) ((CallableReference) this).receiver).k(hawkeyeRawProgressStep);
        }
    }

    /* JADX INFO: renamed from: pr.c$c, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C0112c extends FunctionReferenceImpl implements Function1<HawkeyeRawMbpUpdateContent.HawkeyeRawUpdateStepsConfig.HawkeyeRawProgressStep, HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig.ProgressStep> {
        C0112c(Object obj) {
            super(1, obj, c.class, "rawProgressStepToProgress", "rawProgressStepToProgress(Lcom/disney/wdpro/hawkeye/cms/raw/HawkeyeRawMbpUpdateContent$HawkeyeRawUpdateStepsConfig$HawkeyeRawProgressStep;)Lcom/disney/wdpro/hawkeye/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent$HawkeyeMbpUpdateConfig$ProgressStep;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig.ProgressStep invoke(HawkeyeRawMbpUpdateContent.HawkeyeRawUpdateStepsConfig.HawkeyeRawProgressStep hawkeyeRawProgressStep) {
            Intrinsics.checkNotNullParameter(hawkeyeRawProgressStep, "p0");
            return ((c) ((CallableReference) this).receiver).k(hawkeyeRawProgressStep);
        }
    }

    public c(@NotNull o oVar, @NotNull MAAssetCache<l> mAAssetCache, @NotNull yq.c cVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        Intrinsics.checkNotNullParameter(cVar, "deeplinkCache");
        this.crashHelper = oVar;
        this.assetCache = mAAssetCache;
        this.deeplinkCache = cVar;
    }

    private final HawkeyeMbpUpdateContent.HawkeyeMbpUpdateProblems b(HawkeyeRawMbpUpdateContent input) {
        MAAssetType mAAssetTypeC;
        MAAssetType mAAssetTypeC2;
        MAAssetType mAAssetTypeC3;
        MAAssetType mAAssetTypeC4;
        MAAssetType mAAssetTypeC5;
        MAAssetType mAAssetTypeC6;
        HawkeyeRawMbpUpdateContent.HawkeyeRawTextAndIcon unableToReconnectError;
        String assetId;
        HawkeyeRawMbpUpdateContent.HawkeyeRawTextAndIcon unableToReconnectError2;
        HawkeyeRawMbpUpdateContent.HawkeyeRawTextAndIcon unableToReconnectError3;
        HawkeyeRawMbpUpdateContent.HawkeyeRawTextAndIcon errorWhileUpdating;
        String assetId2;
        HawkeyeRawMbpUpdateContent.HawkeyeRawTextAndIcon errorWhileUpdating2;
        HawkeyeRawMbpUpdateContent.HawkeyeRawTextAndIcon errorWhileUpdating3;
        HawkeyeRawMbpUpdateContent.HawkeyeRawTextAndIcon downloadFailedError;
        String assetId3;
        HawkeyeRawMbpUpdateContent.HawkeyeRawTextAndIcon downloadFailedError2;
        HawkeyeRawMbpUpdateContent.HawkeyeRawTextAndIcon downloadFailedError3;
        HawkeyeRawMbpUpdateContent.HawkeyeRawTextAndIcon disconnectedError;
        String assetId4;
        HawkeyeRawMbpUpdateContent.HawkeyeRawTextAndIcon disconnectedError2;
        HawkeyeRawMbpUpdateContent.HawkeyeRawTextAndIcon disconnectedError3;
        HawkeyeRawMbpUpdateContent.HawkeyeRawTextAndIcon takingLongerWarning;
        String assetId5;
        HawkeyeRawMbpUpdateContent.HawkeyeRawTextAndIcon takingLongerWarning2;
        HawkeyeRawMbpUpdateContent.HawkeyeRawTextAndIcon takingLongerWarning3;
        HawkeyeRawMbpUpdateContent.HawkeyeRawTextAndIcon lowBatteryWarning;
        String assetId6;
        HawkeyeRawMbpUpdateContent.HawkeyeRawTextAndIcon lowBatteryWarning2;
        HawkeyeRawMbpUpdateContent.HawkeyeRawTextAndIcon lowBatteryWarning3;
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        HawkeyeRawMbpUpdateContent.HawkeyeRawTroubleMessages troubleMessages = input.getTroubleMessages();
        String accessibilityText = null;
        String text = (troubleMessages == null || (lowBatteryWarning3 = troubleMessages.getLowBatteryWarning()) == null) ? null : lowBatteryWarning3.getText();
        HawkeyeRawMbpUpdateContent.HawkeyeRawTroubleMessages troubleMessages2 = input.getTroubleMessages();
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(text, (troubleMessages2 == null || (lowBatteryWarning2 = troubleMessages2.getLowBatteryWarning()) == null) ? null : lowBatteryWarning2.getAccessibilityText());
        HawkeyeRawMbpUpdateContent.HawkeyeRawTroubleMessages troubleMessages3 = input.getTroubleMessages();
        if (troubleMessages3 == null || (lowBatteryWarning = troubleMessages3.getLowBatteryWarning()) == null || (assetId6 = lowBatteryWarning.getAssetId()) == null || (mAAssetTypeC = this.assetCache.get(assetId6)) == null) {
            mAAssetTypeC = vq.c.INSTANCE.c();
        }
        HawkeyeTextWithIcon hawkeyeTextWithIcon = new HawkeyeTextWithIcon(accessibilityText2, mAAssetTypeC);
        HawkeyeRawMbpUpdateContent.HawkeyeRawTroubleMessages troubleMessages4 = input.getTroubleMessages();
        String text2 = (troubleMessages4 == null || (takingLongerWarning3 = troubleMessages4.getTakingLongerWarning()) == null) ? null : takingLongerWarning3.getText();
        HawkeyeRawMbpUpdateContent.HawkeyeRawTroubleMessages troubleMessages5 = input.getTroubleMessages();
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(text2, (troubleMessages5 == null || (takingLongerWarning2 = troubleMessages5.getTakingLongerWarning()) == null) ? null : takingLongerWarning2.getAccessibilityText());
        HawkeyeRawMbpUpdateContent.HawkeyeRawTroubleMessages troubleMessages6 = input.getTroubleMessages();
        if (troubleMessages6 == null || (takingLongerWarning = troubleMessages6.getTakingLongerWarning()) == null || (assetId5 = takingLongerWarning.getAssetId()) == null || (mAAssetTypeC2 = this.assetCache.get(assetId5)) == null) {
            mAAssetTypeC2 = vq.c.INSTANCE.c();
        }
        HawkeyeTextWithIcon hawkeyeTextWithIcon2 = new HawkeyeTextWithIcon(accessibilityText3, mAAssetTypeC2);
        HawkeyeRawMbpUpdateContent.HawkeyeRawTroubleMessages troubleMessages7 = input.getTroubleMessages();
        String text3 = (troubleMessages7 == null || (disconnectedError3 = troubleMessages7.getDisconnectedError()) == null) ? null : disconnectedError3.getText();
        HawkeyeRawMbpUpdateContent.HawkeyeRawTroubleMessages troubleMessages8 = input.getTroubleMessages();
        TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(text3, (troubleMessages8 == null || (disconnectedError2 = troubleMessages8.getDisconnectedError()) == null) ? null : disconnectedError2.getAccessibilityText());
        HawkeyeRawMbpUpdateContent.HawkeyeRawTroubleMessages troubleMessages9 = input.getTroubleMessages();
        if (troubleMessages9 == null || (disconnectedError = troubleMessages9.getDisconnectedError()) == null || (assetId4 = disconnectedError.getAssetId()) == null || (mAAssetTypeC3 = this.assetCache.get(assetId4)) == null) {
            mAAssetTypeC3 = vq.c.INSTANCE.c();
        }
        HawkeyeTextWithIcon hawkeyeTextWithIcon3 = new HawkeyeTextWithIcon(accessibilityText4, mAAssetTypeC3);
        HawkeyeRawMbpUpdateContent.HawkeyeRawTroubleMessages troubleMessages10 = input.getTroubleMessages();
        String text4 = (troubleMessages10 == null || (downloadFailedError3 = troubleMessages10.getDownloadFailedError()) == null) ? null : downloadFailedError3.getText();
        HawkeyeRawMbpUpdateContent.HawkeyeRawTroubleMessages troubleMessages11 = input.getTroubleMessages();
        TextWithAccessibility accessibilityText5 = companion.toAccessibilityText(text4, (troubleMessages11 == null || (downloadFailedError2 = troubleMessages11.getDownloadFailedError()) == null) ? null : downloadFailedError2.getAccessibilityText());
        HawkeyeRawMbpUpdateContent.HawkeyeRawTroubleMessages troubleMessages12 = input.getTroubleMessages();
        if (troubleMessages12 == null || (downloadFailedError = troubleMessages12.getDownloadFailedError()) == null || (assetId3 = downloadFailedError.getAssetId()) == null || (mAAssetTypeC4 = this.assetCache.get(assetId3)) == null) {
            mAAssetTypeC4 = vq.c.INSTANCE.c();
        }
        HawkeyeTextWithIcon hawkeyeTextWithIcon4 = new HawkeyeTextWithIcon(accessibilityText5, mAAssetTypeC4);
        HawkeyeRawMbpUpdateContent.HawkeyeRawTroubleMessages troubleMessages13 = input.getTroubleMessages();
        String text5 = (troubleMessages13 == null || (errorWhileUpdating3 = troubleMessages13.getErrorWhileUpdating()) == null) ? null : errorWhileUpdating3.getText();
        HawkeyeRawMbpUpdateContent.HawkeyeRawTroubleMessages troubleMessages14 = input.getTroubleMessages();
        TextWithAccessibility accessibilityText6 = companion.toAccessibilityText(text5, (troubleMessages14 == null || (errorWhileUpdating2 = troubleMessages14.getErrorWhileUpdating()) == null) ? null : errorWhileUpdating2.getAccessibilityText());
        HawkeyeRawMbpUpdateContent.HawkeyeRawTroubleMessages troubleMessages15 = input.getTroubleMessages();
        if (troubleMessages15 == null || (errorWhileUpdating = troubleMessages15.getErrorWhileUpdating()) == null || (assetId2 = errorWhileUpdating.getAssetId()) == null || (mAAssetTypeC5 = this.assetCache.get(assetId2)) == null) {
            mAAssetTypeC5 = vq.c.INSTANCE.c();
        }
        HawkeyeTextWithIcon hawkeyeTextWithIcon5 = new HawkeyeTextWithIcon(accessibilityText6, mAAssetTypeC5);
        HawkeyeRawMbpUpdateContent.HawkeyeRawTroubleMessages troubleMessages16 = input.getTroubleMessages();
        String text6 = (troubleMessages16 == null || (unableToReconnectError3 = troubleMessages16.getUnableToReconnectError()) == null) ? null : unableToReconnectError3.getText();
        HawkeyeRawMbpUpdateContent.HawkeyeRawTroubleMessages troubleMessages17 = input.getTroubleMessages();
        if (troubleMessages17 != null && (unableToReconnectError2 = troubleMessages17.getUnableToReconnectError()) != null) {
            accessibilityText = unableToReconnectError2.getAccessibilityText();
        }
        TextWithAccessibility accessibilityText7 = companion.toAccessibilityText(text6, accessibilityText);
        HawkeyeRawMbpUpdateContent.HawkeyeRawTroubleMessages troubleMessages18 = input.getTroubleMessages();
        if (troubleMessages18 == null || (unableToReconnectError = troubleMessages18.getUnableToReconnectError()) == null || (assetId = unableToReconnectError.getAssetId()) == null || (mAAssetTypeC6 = this.assetCache.get(assetId)) == null) {
            mAAssetTypeC6 = vq.c.INSTANCE.c();
        }
        return new HawkeyeMbpUpdateContent.HawkeyeMbpUpdateProblems(hawkeyeTextWithIcon, hawkeyeTextWithIcon2, hawkeyeTextWithIcon3, hawkeyeTextWithIcon4, hawkeyeTextWithIcon5, new HawkeyeTextWithIcon(accessibilityText7, mAAssetTypeC6));
    }

    private final Map<e, HawkeyeMbpUpdateContent.HawkeyeUpdateCtaConfig> c(Map<String, HawkeyeRawMbpUpdateContent.HawkeyeRawMainCtaConfig> rawCtaStates) {
        Pair pair;
        e eVar;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, HawkeyeRawMbpUpdateContent.HawkeyeRawMainCtaConfig> entry : rawCtaStates.entrySet()) {
            e[] eVarArrValues = e.values();
            int length = eVarArrValues.length;
            int i = 0;
            while (true) {
                pair = null;
                if (i >= length) {
                    eVar = null;
                    break;
                }
                eVar = eVarArrValues[i];
                if (Intrinsics.areEqual(entry.getKey(), eVar.name())) {
                    break;
                }
                i++;
            }
            if (eVar != null) {
                HawkeyeRawMbpUpdateContent.HawkeyeRawMainCtaConfig value = entry.getValue();
                String text = entry.getValue().getText();
                if (text == null) {
                    text = StringUtils.EMPTY;
                }
                String accessibilityText = value.getAccessibilityText();
                if (accessibilityText == null) {
                    accessibilityText = text;
                }
                String accessibilityTextWhileDisabled = value.getAccessibilityTextWhileDisabled();
                if (accessibilityTextWhileDisabled == null) {
                    accessibilityTextWhileDisabled = text;
                }
                pair = TuplesKt.to(eVar, new HawkeyeMbpUpdateContent.HawkeyeUpdateCtaConfig(text, accessibilityText, accessibilityTextWhileDisabled));
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return MapsKt.toMap(arrayList);
    }

    private final HawkeyeMbpUpdateContent.HawkeyeTroubleshootingGuide d(HawkeyeRawMbpUpdateContent.HawkeyeRawTroubleshootingGuide troubleshootingGuide) {
        List<HawkeyeRawMbpUpdateContent.HawkeyeRawTroubleshootingStep> listB;
        if (troubleshootingGuide == null || (listB = troubleshootingGuide.b()) == null) {
            return null;
        }
        List<HawkeyeRawMbpUpdateContent.HawkeyeRawTroubleshootingStep> list = listB;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (HawkeyeRawMbpUpdateContent.HawkeyeRawTroubleshootingStep hawkeyeRawTroubleshootingStep : list) {
            arrayList.add(TextWithAccessibility.Companion.toAccessibilityText(hawkeyeRawTroubleshootingStep.getText(), hawkeyeRawTroubleshootingStep.getTextAccessibility()));
        }
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        HawkeyeRawMbpUpdateContent.HawkeyeRawTroubleshootingGuide.HawkeyeLinkCtaType linkCtaType = troubleshootingGuide.getLinkCtaType();
        String title = linkCtaType != null ? linkCtaType.getTitle() : null;
        HawkeyeRawMbpUpdateContent.HawkeyeRawTroubleshootingGuide.HawkeyeLinkCtaType linkCtaType2 = troubleshootingGuide.getLinkCtaType();
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(title, linkCtaType2 != null ? linkCtaType2.getTitleAccessibility() : null);
        yq.c cVar = this.deeplinkCache;
        HawkeyeRawMbpUpdateContent.HawkeyeRawTroubleshootingGuide.HawkeyeLinkCtaType linkCtaType3 = troubleshootingGuide.getLinkCtaType();
        return new HawkeyeMbpUpdateContent.HawkeyeTroubleshootingGuide(arrayList, new HawkeyeMbpUpdateContent.HawkeyeTroubleshootingGuide.LinkToHelp(accessibilityText, cVar.a(linkCtaType3 != null ? linkCtaType3.getDeeplinkId() : null)));
    }

    private final Map<a, TextWithAccessibility> e(Map<String, TextWithAccessibility> updateInformation) {
        Pair pair;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, TextWithAccessibility> entry : updateInformation.entrySet()) {
            try {
                pair = TuplesKt.to(a.valueOf(entry.getKey()), TextWithAccessibility.Companion.toAccessibilityText(entry.getValue().getText(), entry.getValue().getAccessibilityText()));
            } catch (Exception e) {
                this.crashHelper.recordHandledException(e);
                pair = null;
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return MapsKt.toMap(arrayList);
    }

    private final List<HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig> f(HawkeyeRawMbpUpdateContent.HawkeyeRawUpdateStepsConfig threeStepLoader, HawkeyeRawMbpUpdateContent.HawkeyeRawUpdateStepsConfig fourStepLoader) {
        Map<String, HawkeyeRawMbpUpdateContent.HawkeyeRawUpdateStepsConfig.HawkeyeRawProgressStep> mapB;
        Map<String, HawkeyeRawMbpUpdateContent.HawkeyeRawUpdateStepsConfig.HawkeyeRawProgressStep> mapB2;
        ArrayList arrayList = new ArrayList();
        if (threeStepLoader != null && (mapB2 = threeStepLoader.b()) != null && !mapB2.isEmpty()) {
            f fVar = f.ASSET;
            String assetId = threeStepLoader.getAssetId();
            MAAssetType mAAssetType = assetId != null ? this.assetCache.get(assetId) : null;
            MAAssetType.MALottieAsset mALottieAssetA = mAAssetType instanceof MAAssetType.MALottieAsset ? (MAAssetType.MALottieAsset) mAAssetType : null;
            if (mALottieAssetA == null) {
                mALottieAssetA = vq.c.INSTANCE.a();
            }
            arrayList.add(new HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig(fVar, mALottieAssetA, transformMapValue(threeStepLoader.b(), new b(this))));
        }
        if (fourStepLoader != null && (mapB = fourStepLoader.b()) != null && !mapB.isEmpty()) {
            String assetId2 = fourStepLoader.getAssetId();
            MAAssetType mAAssetType2 = assetId2 != null ? this.assetCache.get(assetId2) : null;
            MAAssetType.MALottieAsset mALottieAssetA2 = mAAssetType2 instanceof MAAssetType.MALottieAsset ? (MAAssetType.MALottieAsset) mAAssetType2 : null;
            if (mALottieAssetA2 == null) {
                mALottieAssetA2 = vq.c.INSTANCE.a();
            }
            Map mapTransformMapValue = transformMapValue(fourStepLoader.b(), new C0112c(this));
            arrayList.add(new HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig(f.FIRMWARE, mALottieAssetA2, mapTransformMapValue));
            arrayList.add(new HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig(f.ASSET_AND_FIRMWARE, mALottieAssetA2, mapTransformMapValue));
        }
        return CollectionsKt.toList(arrayList);
    }

    private final Map<f, String> h(Map<String, String> updateEstimatedTimes) {
        Pair pair;
        if (updateEstimatedTimes != null) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, String> entry : updateEstimatedTimes.entrySet()) {
                try {
                    pair = TuplesKt.to(f.valueOf(entry.getKey()), entry.getValue());
                } catch (Exception e) {
                    this.crashHelper.recordHandledException(e);
                    pair = null;
                }
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            Map<f, String> map = MapsKt.toMap(arrayList);
            if (map != null) {
                return map;
            }
        }
        return MapsKt.emptyMap();
    }

    private final Map<f, Integer> i(Map<String, Integer> takingLongerWarningTimeInMinutes) {
        f fVarValueOf;
        if (takingLongerWarningTimeInMinutes != null) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, Integer> entry : takingLongerWarningTimeInMinutes.entrySet()) {
                try {
                    fVarValueOf = f.valueOf(entry.getKey());
                } catch (Exception e) {
                    this.crashHelper.recordHandledException(e);
                    fVarValueOf = null;
                }
                Pair pair = fVarValueOf != null ? TuplesKt.to(fVarValueOf, entry.getValue()) : null;
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            Map<f, Integer> map = MapsKt.toMap(arrayList);
            if (map != null) {
                return map;
            }
        }
        return MapsKt.emptyMap();
    }

    private final Map<f, Integer> j(Map<String, Integer> input) {
        f fVar;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, Integer> entry : input.entrySet()) {
            f[] fVarArrValues = f.values();
            int length = fVarArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    fVar = null;
                    break;
                }
                fVar = fVarArrValues[i];
                if (Intrinsics.areEqual(fVar.name(), entry.getKey())) {
                    break;
                }
                i++;
            }
            Pair pair = fVar != null ? TuplesKt.to(fVar, Integer.valueOf(entry.getValue().intValue() <= 0 ? DEFAULT_PROCESS_TIMEOUT_IN_SECONDS : entry.getValue().intValue())) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return MapsKt.toMap(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig.ProgressStep k(HawkeyeRawMbpUpdateContent.HawkeyeRawUpdateStepsConfig.HawkeyeRawProgressStep rawStep) {
        return new HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig.ProgressStep(TextWithAccessibility.Companion.toAccessibilityText(rawStep.getText(), rawStep.getAccessibilityText()), rawStep.getAnimationProgress());
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public HawkeyeMbpUpdateContent map(@NotNull HawkeyeRawMbpUpdateContent input) {
        MAAssetType mAAssetTypeC;
        Map<e, HawkeyeMbpUpdateContent.HawkeyeUpdateCtaConfig> mapC;
        HawkeyeRawMbpUpdateContent.HawkeyeRawMainCtaConfig hawkeyeRawMainCtaConfig;
        String errorAssetId;
        String updateFinishedAssetId;
        String inProgressAssetId;
        Intrinsics.checkNotNullParameter(input, "input");
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(input.getTitle(), input.getTitleAccessibility());
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(input.getUpdateAvailableText(), input.getUpdateAvailableTextAccessibility());
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(input.getBandWithIDText(), input.getBandWithIDTextAccessibility());
        TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(input.getUpdateNotesText(), input.getUpdateNotesTextAccessibility());
        HawkeyeRawMbpUpdateContent.HawkeyeRawMagicBandPlusUpdateAssets mbpUpdateAssets = input.getMbpUpdateAssets();
        MAAssetType mAAssetType = (mbpUpdateAssets == null || (inProgressAssetId = mbpUpdateAssets.getInProgressAssetId()) == null) ? null : this.assetCache.get(inProgressAssetId);
        MAAssetType.MALottieAsset mALocalLottieAsset = mAAssetType instanceof MAAssetType.MALottieAsset ? (MAAssetType.MALottieAsset) mAAssetType : null;
        if (mALocalLottieAsset == null) {
            mALocalLottieAsset = new MAAssetType.MALottieAsset.MALocalLottieAsset(tq.d.hawkeye_software_update_loop, MAAssetType.MAVideoLoopMode.LOOP);
        }
        HawkeyeRawMbpUpdateContent.HawkeyeRawMagicBandPlusUpdateAssets mbpUpdateAssets2 = input.getMbpUpdateAssets();
        MAAssetType mAAssetType2 = (mbpUpdateAssets2 == null || (updateFinishedAssetId = mbpUpdateAssets2.getUpdateFinishedAssetId()) == null) ? null : this.assetCache.get(updateFinishedAssetId);
        MAAssetType.MALottieAsset mALocalLottieAsset2 = mAAssetType2 instanceof MAAssetType.MALottieAsset ? (MAAssetType.MALottieAsset) mAAssetType2 : null;
        if (mALocalLottieAsset2 == null) {
            mALocalLottieAsset2 = new MAAssetType.MALottieAsset.MALocalLottieAsset(tq.d.hawkeye_software_update_done, MAAssetType.MAVideoLoopMode.ONCE);
        }
        HawkeyeRawMbpUpdateContent.HawkeyeRawMagicBandPlusUpdateAssets mbpUpdateAssets3 = input.getMbpUpdateAssets();
        if (mbpUpdateAssets3 == null || (errorAssetId = mbpUpdateAssets3.getErrorAssetId()) == null || (mAAssetTypeC = this.assetCache.get(errorAssetId)) == null) {
            mAAssetTypeC = vq.c.INSTANCE.c();
        }
        HawkeyeMbpUpdateContent.HawkeyeMagicBandPlusUpdateAssets hawkeyeMagicBandPlusUpdateAssets = new HawkeyeMbpUpdateContent.HawkeyeMagicBandPlusUpdateAssets(mALocalLottieAsset, mALocalLottieAsset2, mAAssetTypeC);
        List<HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig> listF = f(input.getThreeStepUpdate(), input.getFourStepUpdate());
        Map<a, TextWithAccessibility> mapE = e(input.p());
        HawkeyeMbpUpdateContent.HawkeyeTroubleshootingGuide hawkeyeTroubleshootingGuideD = d(input.getTroubleshootingGuide());
        if (hawkeyeTroubleshootingGuideD == null) {
            return null;
        }
        HawkeyeRawMbpUpdateContent.HawkeyeMbpUpdateTextAndIcon findBandLoader = input.getFindBandLoader();
        String text = findBandLoader != null ? findBandLoader.getText() : null;
        HawkeyeRawMbpUpdateContent.HawkeyeMbpUpdateTextAndIcon findBandLoader2 = input.getFindBandLoader();
        TextWithAccessibility accessibilityText5 = companion.toAccessibilityText(text, findBandLoader2 != null ? findBandLoader2.getAccessibilityText() : null);
        Map<String, HawkeyeRawMbpUpdateContent.HawkeyeRawMainCtaConfig> mapE2 = input.e();
        if (mapE2 == null || (mapC = c(mapE2)) == null || (hawkeyeRawMainCtaConfig = input.e().get("SKIP")) == null) {
            return null;
        }
        String text2 = hawkeyeRawMainCtaConfig.getText();
        String str = StringUtils.EMPTY;
        if (text2 == null) {
            text2 = StringUtils.EMPTY;
        }
        String accessibilityText6 = hawkeyeRawMainCtaConfig.getAccessibilityText();
        String str2 = accessibilityText6 == null ? StringUtils.EMPTY : accessibilityText6;
        String accessibilityTextWhileDisabled = hawkeyeRawMainCtaConfig.getAccessibilityTextWhileDisabled();
        if (accessibilityTextWhileDisabled != null) {
            str = accessibilityTextWhileDisabled;
        }
        return new HawkeyeMbpUpdateContent(accessibilityText, accessibilityText2, companion.toAccessibilityText(input.getUpdateSucceedText(), input.getUpdateSucceedTextAccessibility()), accessibilityText3, accessibilityText4, hawkeyeMagicBandPlusUpdateAssets, listF, mapE, hawkeyeTroubleshootingGuideD, accessibilityText5, mapC, new HawkeyeMbpUpdateContent.HawkeyeUpdateCtaConfig(text2, str2, str), b(input), new HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfigurations(h(input.o()), i(input.g()), j(input.u())));
    }
}
