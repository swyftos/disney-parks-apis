package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.R$raw;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.HawkeyeContentRepository;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.common.model.HawkeyeTextWithIcon;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.data.magicband.model.Assets;
import com.go.disney.disneycruise.onboard.data.magicband.model.LongerThanExpectedInSeconds;
import com.go.disney.disneycruise.onboard.data.magicband.model.MagicBandConfiguration;
import com.go.disney.disneycruise.onboard.data.magicband.model.ProcessTimeoutInSeconds;
import com.go.disney.disneycruise.onboard.data.magicband.model.UpdateEstimatedTimes;
import com.go.disney.disneycruise.onboard.data.magicband.model.UpdateScreen;
import com.go.disney.disneycruise.onboard.model.MagicBandFirmwareUpdateResponse;
import com.go.disney.disneycruise.onboard.model.MagicBandUpdateMediaInformationResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: compiled from: HawkeyeMbpUpdateContentRepository.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J,\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00020\bj\b\u0012\u0004\u0012\u00020\u0002`\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0017\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0002\u0010\u0012J\u001e\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f0\u00142\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J\u001e\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00170\bj\b\u0012\u0004\u0012\u00020\u0017`\tH\u0086@¢\u0006\u0002\u0010\u0018J&\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u001a0\bj\b\u0012\u0004\u0012\u00020\u001a`\t2\u0006\u0010\u001b\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u001cJ&\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\bj\b\u0012\u0004\u0012\u00020\u001e`\t2\u0006\u0010\u001b\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u001cR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContentRepository;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/HawkeyeContentRepository;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContent;", "assemblyServiceApiClient", "Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;", "<init>", "(Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;)V", "getContent", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "assets", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/Assets;", "configuration", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/MagicBandConfiguration;", "convertSecToMin", "", "timeInSec", "", "(Ljava/lang/Long;)Ljava/lang/String;", "getUpdateEstimatedTimes", "", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeSoftwareUpdateType;", "getFirmwareUpdate", "Lcom/go/disney/disneycruise/onboard/model/MagicBandFirmwareUpdateResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFirmwareUpdateDetails", "Lcom/go/disney/disneycruise/onboard/model/MagicBandUpdateMediaInformationResponse;", "url", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFirmwareUpdateFile", "Lokhttp3/ResponseBody;", "Companion", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nHawkeyeMbpUpdateContentRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMbpUpdateContentRepository.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContentRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,479:1\n230#2,2:480\n230#2,2:482\n230#2,2:484\n230#2,2:486\n230#2,2:488\n230#2,2:490\n230#2,2:492\n230#2,2:494\n230#2,2:496\n230#2,2:498\n*S KotlinDebug\n*F\n+ 1 HawkeyeMbpUpdateContentRepository.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/cms/manage/magicbandplus/update/HawkeyeMbpUpdateContentRepository\n*L\n59#1:480,2\n67#1:482,2\n70#1:484,2\n78#1:486,2\n93#1:488,2\n101#1:490,2\n128#1:492,2\n136#1:494,2\n170#1:496,2\n178#1:498,2\n*E\n"})
public final class HawkeyeMbpUpdateContentRepository implements HawkeyeContentRepository<HawkeyeMbpUpdateContent> {
    private final AssemblyServiceApiClient assemblyServiceApiClient;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeMbpUpdateContentRepository$getFirmwareUpdate$1, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeMbpUpdateContentRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeMbpUpdateContentRepository", f = "HawkeyeMbpUpdateContentRepository.kt", i = {}, l = {415}, m = "getFirmwareUpdate", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeMbpUpdateContentRepository.this.getFirmwareUpdate(this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeMbpUpdateContentRepository$getFirmwareUpdateDetails$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeMbpUpdateContentRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeMbpUpdateContentRepository", f = "HawkeyeMbpUpdateContentRepository.kt", i = {}, l = {437}, m = "getFirmwareUpdateDetails", n = {}, s = {})
    static final class C05391 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05391(Continuation<? super C05391> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeMbpUpdateContentRepository.this.getFirmwareUpdateDetails(null, this);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeMbpUpdateContentRepository$getFirmwareUpdateFile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeMbpUpdateContentRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeMbpUpdateContentRepository", f = "HawkeyeMbpUpdateContentRepository.kt", i = {}, l = {456}, m = "getFirmwareUpdateFile", n = {}, s = {})
    static final class C05401 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C05401(Continuation<? super C05401> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeMbpUpdateContentRepository.this.getFirmwareUpdateFile(null, this);
        }
    }

    @Inject
    public HawkeyeMbpUpdateContentRepository(AssemblyServiceApiClient assemblyServiceApiClient) {
        Intrinsics.checkNotNullParameter(assemblyServiceApiClient, "assemblyServiceApiClient");
        this.assemblyServiceApiClient = assemblyServiceApiClient;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:117:0x0245  */
    /* JADX WARN: Code duplicated, block: B:153:0x0327  */
    /* JADX WARN: Code duplicated, block: B:15:0x005b  */
    /* JADX WARN: Code duplicated, block: B:171:0x0362  */
    /* JADX WARN: Code duplicated, block: B:33:0x0096  */
    /* JADX WARN: Code duplicated, block: B:49:0x00db  */
    /* JADX WARN: Code duplicated, block: B:67:0x0116  */
    /* JADX WARN: Code duplicated, block: B:83:0x0170  */
    @Override // com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.HawkeyeContentRepository
    public Result<HawkeyeMbpUpdateContent> getContent(Assets assets, MagicBandConfiguration configuration) {
        String url;
        MAAssetType.MALottieAsset.MANetworkLottieAsset mALocalLottieAsset;
        String url2;
        MAAssetType.MALottieAsset.MANetworkLottieAsset mALocalLottieAsset2;
        String url3;
        MAAssetType.MALottieAsset.MANetworkLottieAsset mALocalLottieAsset3;
        String url4;
        TextWithAccessibility textWithAccessibility;
        MAAssetType.MALottieAsset.MANetworkLottieAsset mALocalLottieAsset4;
        String url5;
        MAAssetType.MALottieAsset.MANetworkLottieAsset mALocalLottieAsset5;
        ProcessTimeoutInSeconds processTimeoutInSeconds;
        Integer firmware;
        ProcessTimeoutInSeconds processTimeoutInSeconds2;
        Integer assetAndFirmware;
        ProcessTimeoutInSeconds processTimeoutInSeconds3;
        Integer asset;
        LongerThanExpectedInSeconds longerThanExpectedInSeconds;
        Integer firmware2;
        LongerThanExpectedInSeconds longerThanExpectedInSeconds2;
        Integer assetAndFirmware2;
        LongerThanExpectedInSeconds longerThanExpectedInSeconds3;
        Integer asset2;
        String url6;
        ArrayList<UpdateScreen> updateScreen;
        UpdateScreen updateScreen2;
        ArrayList<UpdateScreen> updateScreen3;
        UpdateScreen updateScreen4;
        String url7;
        ArrayList<UpdateScreen> updateScreen5;
        ArrayList<UpdateScreen> updateScreen6;
        UpdateScreen updateScreen7;
        String url8;
        ArrayList<UpdateScreen> updateScreen8;
        UpdateScreen updateScreen9;
        ArrayList<UpdateScreen> updateScreen10;
        UpdateScreen updateScreen11;
        String url9;
        ArrayList<UpdateScreen> updateScreen12;
        UpdateScreen updateScreen13;
        ArrayList<UpdateScreen> updateScreen14;
        UpdateScreen updateScreen15;
        String url10;
        ArrayList<UpdateScreen> updateScreen16;
        UpdateScreen updateScreen17;
        ArrayList<UpdateScreen> updateScreen18;
        UpdateScreen updateScreen19;
        TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility("Firmware Update", "Firmware Update");
        TextWithAccessibility textWithAccessibility3 = new TextWithAccessibility("An Update is Available for Your Band", "An Update is Available for Your Band");
        TextWithAccessibility textWithAccessibility4 = new TextWithAccessibility("Your DisneyBand+ is Up-to-Date", "Your DisneyBand Plus is Up-to-Date");
        TextWithAccessibility textWithAccessibility5 = new TextWithAccessibility("DisneyBand+ #{bandID}", "DisneyBand Plus ID number {bandID}");
        TextWithAccessibility textWithAccessibility6 = new TextWithAccessibility("This update includes bug fixes and overall performance improvements.", "This update includes bug fixes and overall performance improvements.");
        if (assets == null || (updateScreen18 = assets.getUpdateScreen()) == null) {
            url = null;
        } else {
            Iterator<T> it = updateScreen18.iterator();
            do {
                if (!it.hasNext()) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                updateScreen19 = (UpdateScreen) it.next();
            } while (!Intrinsics.areEqual(updateScreen19.getId(), "softwareUpdateLoop"));
            if (updateScreen19 != null) {
                url = updateScreen19.getUrl();
            } else {
                url = null;
            }
        }
        if (url == null || url.length() == 0) {
            mALocalLottieAsset = new MAAssetType.MALottieAsset.MALocalLottieAsset(R$raw.lottie_update_progress, MAAssetType.MAVideoLoopMode.LOOP);
        } else {
            MAAssetType.MAVideoLoopMode mAVideoLoopMode = MAAssetType.MAVideoLoopMode.LOOP;
            if (assets == null || (updateScreen16 = assets.getUpdateScreen()) == null) {
                url10 = null;
            } else {
                Iterator<T> it2 = updateScreen16.iterator();
                do {
                    if (!it2.hasNext()) {
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    updateScreen17 = (UpdateScreen) it2.next();
                } while (!Intrinsics.areEqual(updateScreen17.getId(), "softwareUpdateLoop"));
                if (updateScreen17 != null) {
                    url10 = updateScreen17.getUrl();
                } else {
                    url10 = null;
                }
            }
            mALocalLottieAsset = new MAAssetType.MALottieAsset.MANetworkLottieAsset(String.valueOf(url10), mAVideoLoopMode);
        }
        if (assets == null || (updateScreen14 = assets.getUpdateScreen()) == null) {
            url2 = null;
        } else {
            Iterator<T> it3 = updateScreen14.iterator();
            do {
                if (!it3.hasNext()) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                updateScreen15 = (UpdateScreen) it3.next();
            } while (!Intrinsics.areEqual(updateScreen15.getId(), "softwareUpdateTransition"));
            if (updateScreen15 != null) {
                url2 = updateScreen15.getUrl();
            } else {
                url2 = null;
            }
        }
        if (url2 == null || url2.length() == 0) {
            mALocalLottieAsset2 = new MAAssetType.MALottieAsset.MALocalLottieAsset(R$raw.lottie_update_complete, MAAssetType.MAVideoLoopMode.ONCE);
        } else {
            MAAssetType.MAVideoLoopMode mAVideoLoopMode2 = MAAssetType.MAVideoLoopMode.ONCE;
            if (assets == null || (updateScreen12 = assets.getUpdateScreen()) == null) {
                url9 = null;
            } else {
                Iterator<T> it4 = updateScreen12.iterator();
                do {
                    if (!it4.hasNext()) {
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    updateScreen13 = (UpdateScreen) it4.next();
                } while (!Intrinsics.areEqual(updateScreen13.getId(), "softwareUpdateTransition"));
                if (updateScreen13 != null) {
                    url9 = updateScreen13.getUrl();
                } else {
                    url9 = null;
                }
            }
            mALocalLottieAsset2 = new MAAssetType.MALottieAsset.MANetworkLottieAsset(String.valueOf(url9), mAVideoLoopMode2);
        }
        HawkeyeMbpUpdateContent.HawkeyeMagicBandPlusUpdateAssets hawkeyeMagicBandPlusUpdateAssets = new HawkeyeMbpUpdateContent.HawkeyeMagicBandPlusUpdateAssets(mALocalLottieAsset, mALocalLottieAsset2, new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl("https://stage.cdnvisiondam.parksmedia.wdprapps.disney.com/resize/mwImage/1/600/600/75/digital/parks-platform/parks-standard-assets/magicband/software-update-image-200x200/HeyDisney_update-xxxhdpi.png?2022-02-18T19:26:45+00:00", (Integer) null, (Float) null, (MADrawableSpec) null), MAImageCropStrategy.NONE));
        HawkeyeSoftwareUpdateType hawkeyeSoftwareUpdateType = HawkeyeSoftwareUpdateType.ASSET;
        if (assets == null || (updateScreen10 = assets.getUpdateScreen()) == null) {
            url3 = null;
        } else {
            Iterator<T> it5 = updateScreen10.iterator();
            do {
                if (!it5.hasNext()) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                updateScreen11 = (UpdateScreen) it5.next();
            } while (!Intrinsics.areEqual(updateScreen11.getId(), "progressBar3Step"));
            if (updateScreen11 != null) {
                url3 = updateScreen11.getUrl();
            } else {
                url3 = null;
            }
        }
        if (url3 == null || url3.length() == 0) {
            mALocalLottieAsset3 = new MAAssetType.MALottieAsset.MALocalLottieAsset(R$raw.lottie_update_progress_3_steps, MAAssetType.MAVideoLoopMode.ONCE);
        } else {
            MAAssetType.MAVideoLoopMode mAVideoLoopMode3 = MAAssetType.MAVideoLoopMode.ONCE;
            if (assets == null || (updateScreen8 = assets.getUpdateScreen()) == null) {
                url8 = null;
            } else {
                Iterator<T> it6 = updateScreen8.iterator();
                do {
                    if (!it6.hasNext()) {
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    updateScreen9 = (UpdateScreen) it6.next();
                } while (!Intrinsics.areEqual(updateScreen9.getId(), "progressBar3Step"));
                if (updateScreen9 != null) {
                    url8 = updateScreen9.getUrl();
                } else {
                    url8 = null;
                }
            }
            mALocalLottieAsset3 = new MAAssetType.MALottieAsset.MANetworkLottieAsset(String.valueOf(url8), mAVideoLoopMode3);
        }
        HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig hawkeyeMbpUpdateConfig = new HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig(hawkeyeSoftwareUpdateType, mALocalLottieAsset3, MapsKt.mapOf(new Pair[]{TuplesKt.to("COMPLETE", new HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig.ProgressStep(new TextWithAccessibility("You’re all set! Your DisneyBand+ has been updated.", "You’re all set! Your DisneyBand+ has been updated."), 100.0f)), TuplesKt.to("DOWNLOADING", new HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig.ProgressStep(new TextWithAccessibility("Downloading Update", "Downloading Update"), 33.33f)), TuplesKt.to("INSTALLING", new HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig.ProgressStep(new TextWithAccessibility("Installing Update", "Installing Update"), 66.66f))}));
        HawkeyeSoftwareUpdateType hawkeyeSoftwareUpdateType2 = HawkeyeSoftwareUpdateType.FIRMWARE;
        if (assets == null || (updateScreen6 = assets.getUpdateScreen()) == null) {
            url4 = null;
        } else {
            Iterator<T> it7 = updateScreen6.iterator();
            do {
                if (!it7.hasNext()) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                updateScreen7 = (UpdateScreen) it7.next();
            } while (!Intrinsics.areEqual(updateScreen7.getId(), "progressBar4Step"));
            if (updateScreen7 != null) {
                url4 = updateScreen7.getUrl();
            } else {
                url4 = null;
            }
        }
        if (url4 == null || url4.length() == 0) {
            textWithAccessibility = textWithAccessibility6;
            mALocalLottieAsset4 = new MAAssetType.MALottieAsset.MALocalLottieAsset(R$raw.lottie_update_progress_4_steps, MAAssetType.MAVideoLoopMode.ONCE);
        } else {
            MAAssetType.MAVideoLoopMode mAVideoLoopMode4 = MAAssetType.MAVideoLoopMode.ONCE;
            if (assets == null || (updateScreen5 = assets.getUpdateScreen()) == null) {
                textWithAccessibility = textWithAccessibility6;
            } else {
                Iterator<T> it8 = updateScreen5.iterator();
                while (true) {
                    if (!it8.hasNext()) {
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    UpdateScreen updateScreen20 = (UpdateScreen) it8.next();
                    textWithAccessibility = textWithAccessibility6;
                    if (!Intrinsics.areEqual(updateScreen20.getId(), "progressBar4Step")) {
                        textWithAccessibility6 = textWithAccessibility;
                    } else if (updateScreen20 != null) {
                        url7 = updateScreen20.getUrl();
                        break;
                    }
                }
                mALocalLottieAsset4 = new MAAssetType.MALottieAsset.MANetworkLottieAsset(String.valueOf(url7), mAVideoLoopMode4);
            }
            url7 = null;
            mALocalLottieAsset4 = new MAAssetType.MALottieAsset.MANetworkLottieAsset(String.valueOf(url7), mAVideoLoopMode4);
        }
        HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig hawkeyeMbpUpdateConfig2 = new HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig(hawkeyeSoftwareUpdateType2, mALocalLottieAsset4, MapsKt.mapOf(new Pair[]{TuplesKt.to("APPLYING_AND_RESTARTING", new HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig.ProgressStep(new TextWithAccessibility("Applying Update and Restarting Band", "Applying Update and Restarting Band"), 75.0f)), TuplesKt.to("COMPLETE", new HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig.ProgressStep(new TextWithAccessibility("You’re all set! Your DisneyBand+ has been updated.", "You’re all set! Your DisneyBand+ has been updated."), 100.0f)), TuplesKt.to("DOWNLOADING", new HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig.ProgressStep(new TextWithAccessibility("Downloading Update", "Downloading Update"), 25.0f)), TuplesKt.to("INSTALLING", new HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig.ProgressStep(new TextWithAccessibility("Installing Update", "Installing Update"), 50.0f))}));
        HawkeyeSoftwareUpdateType hawkeyeSoftwareUpdateType3 = HawkeyeSoftwareUpdateType.ASSET_AND_FIRMWARE;
        if (assets == null || (updateScreen3 = assets.getUpdateScreen()) == null) {
            url5 = null;
        } else {
            Iterator<T> it9 = updateScreen3.iterator();
            do {
                if (!it9.hasNext()) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                updateScreen4 = (UpdateScreen) it9.next();
            } while (!Intrinsics.areEqual(updateScreen4.getId(), "progressBar4Step"));
            if (updateScreen4 != null) {
                url5 = updateScreen4.getUrl();
            } else {
                url5 = null;
            }
        }
        if (url5 == null || url5.length() == 0) {
            mALocalLottieAsset5 = new MAAssetType.MALottieAsset.MALocalLottieAsset(R$raw.lottie_update_progress_4_steps, MAAssetType.MAVideoLoopMode.ONCE);
        } else {
            MAAssetType.MAVideoLoopMode mAVideoLoopMode5 = MAAssetType.MAVideoLoopMode.ONCE;
            if (assets == null || (updateScreen = assets.getUpdateScreen()) == null) {
                url6 = null;
            } else {
                Iterator<T> it10 = updateScreen.iterator();
                do {
                    if (!it10.hasNext()) {
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    updateScreen2 = (UpdateScreen) it10.next();
                } while (!Intrinsics.areEqual(updateScreen2.getId(), "progressBar4Step"));
                if (updateScreen2 != null) {
                    url6 = updateScreen2.getUrl();
                } else {
                    url6 = null;
                }
            }
            mALocalLottieAsset5 = new MAAssetType.MALottieAsset.MANetworkLottieAsset(String.valueOf(url6), mAVideoLoopMode5);
        }
        List listListOf = CollectionsKt.listOf(new HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig[]{hawkeyeMbpUpdateConfig, hawkeyeMbpUpdateConfig2, new HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig(hawkeyeSoftwareUpdateType3, mALocalLottieAsset5, MapsKt.mapOf(new Pair[]{TuplesKt.to("APPLYING_AND_RESTARTING", new HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig.ProgressStep(new TextWithAccessibility("Applying Update and Restarting Band", "Applying Update and Restarting Band"), 75.0f)), TuplesKt.to("COMPLETE", new HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig.ProgressStep(new TextWithAccessibility("You’re all set! Your DisneyBand+ has been updated.", "You’re all set! Your DisneyBand+ has been updated."), 100.0f)), TuplesKt.to("DOWNLOADING", new HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig.ProgressStep(new TextWithAccessibility("Downloading Update", "Downloading Update"), 25.0f)), TuplesKt.to("INSTALLING", new HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfig.ProgressStep(new TextWithAccessibility("Installing Update", "Installing Update"), 50.0f))}))});
        Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to(HawkeyeContentMbpBatteryLevel.LOW_BATTERY, new TextWithAccessibility("This update requires the battery to be at least half charged. Please charge your band and return later.", "This update requires the battery to be at least half charged. Please charge your band and return later.")), TuplesKt.to(HawkeyeContentMbpBatteryLevel.NORMAL, new TextWithAccessibility("This may take up to {time}, please keep your band close to your phone during this time.", "This may take up to {time}, please keep your band close to your phone during this time."))});
        HawkeyeMbpUpdateContent.HawkeyeTroubleshootingGuide hawkeyeTroubleshootingGuide = new HawkeyeMbpUpdateContent.HawkeyeTroubleshootingGuide(CollectionsKt.listOf(new TextWithAccessibility[]{new TextWithAccessibility("If your band has restarted, please make sure it is close to your phone so it can confirm the update.", "If your band has restarted, please make sure it is close to your phone so it can confirm the update."), new TextWithAccessibility("If the band is not responding, please turn it off and back on. To turn it off, hold down the button on the back for 6 seconds, or until it buzzes twice and glows red. Then, turn your band back on by pressing the button again.", "If the band is not responding, please turn it off and back on. To turn it off, hold down the button on the back for 6 seconds, or until it buzzes twice and glows red. Then, turn your band back on by pressing the button again."), new TextWithAccessibility("Once your band restarts, tap \"Find Band\" below.", "Once your band restarts, tap \"Find Band\" below."), new TextWithAccessibility("If your band is still not working, you can then try a factory reset. Reset your band with a single press of the button, quickly followed by a second press that you hold for 15 seconds. After 3 buzzes, your DisneyBand+ will glow rainbow to indicate that your band is restarting. The lights will turn off and then flash green once the factory reset is complete.", "If your band is still not working, you can then try a factory reset. Reset your band with a single press of the button, quickly followed by a second press that you hold for 15 seconds. After 3 buzzes, your DisneyBand+ will glow rainbow to indicate that your band is restarting. The lights will turn off and then flash green once the factory reset is complete.")}), new HawkeyeMbpUpdateContent.HawkeyeTroubleshootingGuide.LinkToHelp(new TextWithAccessibility("View our Troubleshooting Guide", "View our Troubleshooting Guide Link"), null));
        TextWithAccessibility textWithAccessibility7 = new TextWithAccessibility("Connecting to your DisneyBand+.\nPlease keep your band close by.", "Connecting to your DisneyBand+. Please keep your band close by.");
        Map mapMapOf2 = MapsKt.mapOf(new Pair[]{TuplesKt.to(HawkeyeMbpUpdateCtaState.CLOSE, new HawkeyeMbpUpdateContent.HawkeyeMainCtaConfig(AnalyticsConstants.DOWNLOAD_UPDATE_CLOSE_MAGIC_BANDS_ACTION, AnalyticsConstants.DOWNLOAD_UPDATE_CLOSE_MAGIC_BANDS_ACTION, AnalyticsConstants.DOWNLOAD_UPDATE_CLOSE_MAGIC_BANDS_ACTION)), TuplesKt.to(HawkeyeMbpUpdateCtaState.FIND_BAND, new HawkeyeMbpUpdateContent.HawkeyeMainCtaConfig("Find Band", "Find Band", "Update in progress")), TuplesKt.to(HawkeyeMbpUpdateCtaState.INSTALL, new HawkeyeMbpUpdateContent.HawkeyeMainCtaConfig("Download and Install", "Download and Install", "Update in progress"))});
        TextWithAccessibility textWithAccessibility8 = new TextWithAccessibility("Battery level is too low for update.", "Battery level is too low for update.");
        MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon = new MAImageAssetType.MAPeptasiaIcon("\ue33a", 0.0f, (MAColorType) null, 6, (DefaultConstructorMarker) null);
        MAImageCropStrategy mAImageCropStrategy = MAImageCropStrategy.NONE;
        HawkeyeMbpUpdateContent.HawkeyeMbpUpdateProblems hawkeyeMbpUpdateProblems = new HawkeyeMbpUpdateContent.HawkeyeMbpUpdateProblems(new HawkeyeTextWithIcon(textWithAccessibility8, new MAAssetType.MAImageAsset(mAPeptasiaIcon, mAImageCropStrategy)), new HawkeyeTextWithIcon(new TextWithAccessibility("This is taking longer than expected. Please make sure to keep your band close to your phone.", "This is taking longer than expected. Please make sure to keep your band close to your phone."), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue33a", 18.0f, new MAColorType.MAHexColor("#A05700")), mAImageCropStrategy)), new HawkeyeTextWithIcon(new TextWithAccessibility("An error occurred while installing the update. Please keep your band close to your phone and try again.", "An error occurred while installing the update. Please keep your band close to your phone and try again."), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue240", 18.0f, new MAColorType.MAHexColor("#DD3700")), mAImageCropStrategy)), new HawkeyeTextWithIcon(new TextWithAccessibility("An error occurred while installing the update. Please keep your band close to your phone and try again.", "An error occurred while installing the update. Please keep your band close to your phone and try again."), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue240", 18.0f, new MAColorType.MAHexColor("#DD3700")), mAImageCropStrategy)), new HawkeyeTextWithIcon(new TextWithAccessibility("An error occurred while installing the update. Please keep your band close to your phone and try again.", "An error occurred while installing the update. Please keep your band close to your phone and try again."), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue240", 18.0f, new MAColorType.MAHexColor("#DD3700")), mAImageCropStrategy)), new HawkeyeTextWithIcon(new TextWithAccessibility("We are unable to find your band.", "We are unable to find your band."), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue240", 18.0f, new MAColorType.MAHexColor("#DD3700")), mAImageCropStrategy)));
        Map<HawkeyeSoftwareUpdateType, String> updateEstimatedTimes = getUpdateEstimatedTimes(configuration);
        HawkeyeSoftwareUpdateType hawkeyeSoftwareUpdateType4 = HawkeyeSoftwareUpdateType.ASSET;
        Pair pair = TuplesKt.to(hawkeyeSoftwareUpdateType4, Integer.valueOf((configuration == null || (longerThanExpectedInSeconds3 = configuration.getLongerThanExpectedInSeconds()) == null || (asset2 = longerThanExpectedInSeconds3.getAsset()) == null) ? 30 : asset2.intValue()));
        HawkeyeSoftwareUpdateType hawkeyeSoftwareUpdateType5 = HawkeyeSoftwareUpdateType.ASSET_AND_FIRMWARE;
        Pair pair2 = TuplesKt.to(hawkeyeSoftwareUpdateType5, Integer.valueOf((configuration == null || (longerThanExpectedInSeconds2 = configuration.getLongerThanExpectedInSeconds()) == null || (assetAndFirmware2 = longerThanExpectedInSeconds2.getAssetAndFirmware()) == null) ? 420 : assetAndFirmware2.intValue()));
        HawkeyeSoftwareUpdateType hawkeyeSoftwareUpdateType6 = HawkeyeSoftwareUpdateType.FIRMWARE;
        return new Result.Success(new HawkeyeMbpUpdateContent(textWithAccessibility2, textWithAccessibility3, textWithAccessibility4, textWithAccessibility5, textWithAccessibility, hawkeyeMagicBandPlusUpdateAssets, listListOf, mapMapOf, hawkeyeTroubleshootingGuide, textWithAccessibility7, mapMapOf2, hawkeyeMbpUpdateProblems, new HawkeyeMbpUpdateContent.HawkeyeMbpUpdateConfigurations(updateEstimatedTimes, MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to(hawkeyeSoftwareUpdateType6, Integer.valueOf((configuration == null || (longerThanExpectedInSeconds = configuration.getLongerThanExpectedInSeconds()) == null || (firmware2 = longerThanExpectedInSeconds.getFirmware()) == null) ? 320 : firmware2.intValue()))}), MapsKt.mapOf(new Pair[]{TuplesKt.to(hawkeyeSoftwareUpdateType4, Integer.valueOf((configuration == null || (processTimeoutInSeconds3 = configuration.getProcessTimeoutInSeconds()) == null || (asset = processTimeoutInSeconds3.getAsset()) == null) ? 150 : asset.intValue())), TuplesKt.to(hawkeyeSoftwareUpdateType5, Integer.valueOf((configuration == null || (processTimeoutInSeconds2 = configuration.getProcessTimeoutInSeconds()) == null || (assetAndFirmware = processTimeoutInSeconds2.getAssetAndFirmware()) == null) ? 450 : assetAndFirmware.intValue())), TuplesKt.to(hawkeyeSoftwareUpdateType6, Integer.valueOf((configuration == null || (processTimeoutInSeconds = configuration.getProcessTimeoutInSeconds()) == null || (firmware = processTimeoutInSeconds.getFirmware()) == null) ? 480 : firmware.intValue()))}))));
    }

    private final String convertSecToMin(Long timeInSec) {
        if (timeInSec == null) {
            return "";
        }
        if (timeInSec.longValue() < 60) {
            return timeInSec + " seconds";
        }
        long minutes = TimeUnit.SECONDS.toMinutes(timeInSec.longValue());
        if (timeInSec.longValue() % ((long) 60) > 29) {
            minutes++;
        }
        return minutes + " minutes";
    }

    private final Map<HawkeyeSoftwareUpdateType, String> getUpdateEstimatedTimes(MagicBandConfiguration configuration) {
        Integer firmware;
        Integer assetAndFirmware;
        Integer asset;
        Long lValueOf = null;
        if ((configuration != null ? configuration.getUpdateEstimatedTimes() : null) != null) {
            HawkeyeSoftwareUpdateType hawkeyeSoftwareUpdateType = HawkeyeSoftwareUpdateType.ASSET;
            UpdateEstimatedTimes updateEstimatedTimes = configuration.getUpdateEstimatedTimes();
            Pair pair = TuplesKt.to(hawkeyeSoftwareUpdateType, convertSecToMin((updateEstimatedTimes == null || (asset = updateEstimatedTimes.getAsset()) == null) ? null : Long.valueOf(asset.intValue())));
            HawkeyeSoftwareUpdateType hawkeyeSoftwareUpdateType2 = HawkeyeSoftwareUpdateType.ASSET_AND_FIRMWARE;
            UpdateEstimatedTimes updateEstimatedTimes2 = configuration.getUpdateEstimatedTimes();
            Pair pair2 = TuplesKt.to(hawkeyeSoftwareUpdateType2, convertSecToMin((updateEstimatedTimes2 == null || (assetAndFirmware = updateEstimatedTimes2.getAssetAndFirmware()) == null) ? null : Long.valueOf(assetAndFirmware.intValue())));
            HawkeyeSoftwareUpdateType hawkeyeSoftwareUpdateType3 = HawkeyeSoftwareUpdateType.FIRMWARE;
            UpdateEstimatedTimes updateEstimatedTimes3 = configuration.getUpdateEstimatedTimes();
            if (updateEstimatedTimes3 != null && (firmware = updateEstimatedTimes3.getFirmware()) != null) {
                lValueOf = Long.valueOf(firmware.intValue());
            }
            return MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to(hawkeyeSoftwareUpdateType3, convertSecToMin(lValueOf))});
        }
        return MapsKt.mapOf(new Pair[]{TuplesKt.to(HawkeyeSoftwareUpdateType.ASSET, "30 seconds"), TuplesKt.to(HawkeyeSoftwareUpdateType.ASSET_AND_FIRMWARE, "6 minutes"), TuplesKt.to(HawkeyeSoftwareUpdateType.FIRMWARE, "5 minutes")});
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getFirmwareUpdate(Continuation<? super Result<MagicBandFirmwareUpdateResponse>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objFetchAssemblyMagicBandPlusFirmwareUpdate = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objFetchAssemblyMagicBandPlusFirmwareUpdate);
                AssemblyServiceApiClient assemblyServiceApiClient = this.assemblyServiceApiClient;
                anonymousClass1.label = 1;
                objFetchAssemblyMagicBandPlusFirmwareUpdate = assemblyServiceApiClient.fetchAssemblyMagicBandPlusFirmwareUpdate(anonymousClass1);
                if (objFetchAssemblyMagicBandPlusFirmwareUpdate == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objFetchAssemblyMagicBandPlusFirmwareUpdate);
            }
            Response response = (Response) objFetchAssemblyMagicBandPlusFirmwareUpdate;
            if (response.code() == 200) {
                MagicBandFirmwareUpdateResponse magicBandFirmwareUpdateResponse = (MagicBandFirmwareUpdateResponse) response.body();
                if (magicBandFirmwareUpdateResponse != null) {
                    return new Result.Success(magicBandFirmwareUpdateResponse);
                }
                return new Result.Failure(new Exception(String.valueOf(response.code())));
            }
            return new Result.Failure(new Exception(String.valueOf(response.code())));
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getFirmwareUpdateDetails(String str, Continuation<? super Result<MagicBandUpdateMediaInformationResponse>> continuation) {
        C05391 c05391;
        MagicBandUpdateMediaInformationResponse magicBandUpdateMediaInformationResponse;
        if (continuation instanceof C05391) {
            c05391 = (C05391) continuation;
            int i = c05391.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c05391.label = i - Integer.MIN_VALUE;
            } else {
                c05391 = new C05391(continuation);
            }
        } else {
            c05391 = new C05391(continuation);
        }
        Object objFetchAssemblyMagicBandPlusFirmwareUpdate = c05391.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05391.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objFetchAssemblyMagicBandPlusFirmwareUpdate);
                AssemblyServiceApiClient assemblyServiceApiClient = this.assemblyServiceApiClient;
                c05391.label = 1;
                objFetchAssemblyMagicBandPlusFirmwareUpdate = assemblyServiceApiClient.fetchAssemblyMagicBandPlusFirmwareUpdate(str, c05391);
                if (objFetchAssemblyMagicBandPlusFirmwareUpdate == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objFetchAssemblyMagicBandPlusFirmwareUpdate);
            }
            Response response = (Response) objFetchAssemblyMagicBandPlusFirmwareUpdate;
            if (response.code() == 200 && (magicBandUpdateMediaInformationResponse = (MagicBandUpdateMediaInformationResponse) response.body()) != null) {
                return new Result.Success(magicBandUpdateMediaInformationResponse);
            }
            return new Result.Failure(new Exception());
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getFirmwareUpdateFile(String str, Continuation<? super Result<? extends ResponseBody>> continuation) {
        C05401 c05401;
        ResponseBody responseBody;
        if (continuation instanceof C05401) {
            c05401 = (C05401) continuation;
            int i = c05401.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c05401.label = i - Integer.MIN_VALUE;
            } else {
                c05401 = new C05401(continuation);
            }
        } else {
            c05401 = new C05401(continuation);
        }
        Object objDownloadMagicBandUpdateFile = c05401.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c05401.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objDownloadMagicBandUpdateFile);
                AssemblyServiceApiClient assemblyServiceApiClient = this.assemblyServiceApiClient;
                c05401.label = 1;
                objDownloadMagicBandUpdateFile = assemblyServiceApiClient.downloadMagicBandUpdateFile(str, c05401);
                if (objDownloadMagicBandUpdateFile == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objDownloadMagicBandUpdateFile);
            }
            Response response = (Response) objDownloadMagicBandUpdateFile;
            if (response.code() == 200 && (responseBody = (ResponseBody) response.body()) != null) {
                return new Result.Success(responseBody);
            }
            return new Result.Failure(new Exception());
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
