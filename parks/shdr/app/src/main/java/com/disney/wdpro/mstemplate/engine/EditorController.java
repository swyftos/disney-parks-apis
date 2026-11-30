package com.disney.wdpro.mstemplate.engine;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.text.TextUtils;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapController;
import com.bumptech.glide.Glide;
import com.disney.wdpro.mstemplate.bean.MeicamTimeline;
import com.disney.wdpro.mstemplate.bean.MeicamVideoClip;
import com.disney.wdpro.mstemplate.bean.MeicamVideoTrack;
import com.disney.wdpro.mstemplate.bean.template.MeicamNvsTemplateFootageCorrespondingClipInfo;
import com.disney.wdpro.mstemplate.bean.template.MeicamNvsTemplateFootageDesc;
import com.disney.wdpro.mstemplate.bean.template.TemplateCaptionDesc;
import com.disney.wdpro.mstemplate.manager.AppConfigManager;
import com.disney.wdpro.mstemplate.manager.VideoTemplateContext;
import com.disney.wdpro.mstemplate.manager.crop.SortData;
import com.disney.wdpro.mstemplate.ui.cutsame.TailorActivity;
import com.meicam.sdk.NvsAVFileInfo;
import com.meicam.sdk.NvsAssetPackageManager;
import com.meicam.sdk.NvsLiveWindow;
import com.meicam.sdk.NvsLiveWindowExt;
import com.meicam.sdk.NvsRational;
import com.meicam.sdk.NvsSize;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsVideoResolution;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\b\u0010\u000e\u001a\u0004\u0018\u00010\nJ\u0006\u0010\u0019\u001a\u00020\u0018J\u0010\u0010\u001a\u001a\u00020\u00182\b\u0010\u000e\u001a\u0004\u0018\u00010\nJ\b\u0010\u001b\u001a\u0004\u0018\u00010\bJ\u0006\u0010\u001c\u001a\u00020\u0018J\u000e\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\rJ\u0006\u0010\u001d\u001a\u00020\u0018J\u0006\u0010\u001f\u001a\u00020\u0018J\u0006\u0010 \u001a\u00020\u0018J\u000e\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020#J\u000e\u0010 \u001a\u00020\u00182\u0006\u0010$\u001a\u00020#J\u0006\u0010%\u001a\u00020#J\u0016\u0010 \u001a\u00020\u00182\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#J\u001a\u0010&\u001a\u00020\u00182\u0006\u0010'\u001a\u00020#2\b\b\u0002\u0010(\u001a\u00020\rH\u0007J\u0006\u0010&\u001a\u00020\u0018J\u0010\u0010,\u001a\u00020\u00182\b\u0010-\u001a\u0004\u0018\u00010\u0001J\u0010\u00108\u001a\u00020#2\b\u00109\u001a\u0004\u0018\u00010\u0016J\u0016\u0010:\u001a\u00020\r2\u0006\u0010;\u001a\u00020#2\u0006\u0010<\u001a\u00020=J\u0016\u0010>\u001a\u00020#2\u0006\u0010?\u001a\u00020\r2\u0006\u0010<\u001a\u00020=J\u0010\u0010@\u001a\u0004\u0018\u00010A2\u0006\u0010'\u001a\u00020#J\u0018\u0010@\u001a\u0004\u0018\u00010A2\u0006\u0010'\u001a\u00020#2\u0006\u0010B\u001a\u000205J \u0010C\u001a\u00020\u00182\u0006\u0010'\u001a\u00020#2\b\u0010D\u001a\u0004\u0018\u0001052\u0006\u0010E\u001a\u00020\rJ\u0010\u0010F\u001a\u0004\u0018\u00010A2\u0006\u0010'\u001a\u00020#J\u0018\u0010G\u001a\u00020\u00182\u0006\u0010'\u001a\u00020#2\b\u0010H\u001a\u0004\u0018\u00010IJ\u001a\u0010F\u001a\u0004\u0018\u00010A2\u0006\u0010'\u001a\u00020#2\b\u0010D\u001a\u0004\u0018\u000105J>\u0010J\u001a\u00020/2\u0006\u0010K\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010L\u001a\u00020\r2\u0014\u0010M\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010N2\u0006\u0010O\u001a\u00020/J.\u0010J\u001a\u00020/2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010L\u001a\u00020\r2\u0014\u0010M\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010NJ\u0006\u0010P\u001a\u00020\u0018J2\u0010Q\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010R\u001a\u0004\u0018\u00010\u00162\u0006\u0010S\u001a\u00020\r2\u000e\u0010T\u001a\n\u0018\u00010Uj\u0004\u0018\u0001`VJ\u001a\u0010W\u001a\u00020\r2\n\u0010X\u001a\u00060Uj\u0002`V2\u0006\u0010S\u001a\u00020\rJ\u0018\u0010Y\u001a\u00020\u00182\b\u0010X\u001a\u0004\u0018\u00010\u00162\u0006\u0010S\u001a\u00020\rJ\u0016\u0010Z\u001a\b\u0012\u0004\u0012\u00020\\0[2\b\u0010]\u001a\u0004\u0018\u00010\u0016J\u0016\u0010^\u001a\b\u0012\u0004\u0012\u00020_0[2\b\u0010]\u001a\u0004\u0018\u00010\u0016J\u000e\u0010`\u001a\u00020\u00182\u0006\u0010a\u001a\u00020bJ\u001e\u0010c\u001a\u00020\u00182\f\u0010d\u001a\b\u0012\u0004\u0012\u00020_0[2\u0006\u0010e\u001a\u00020_H\u0002J\u0010\u0010f\u001a\u00020/2\u0006\u0010e\u001a\u00020\\H\u0002J\u0016\u0010g\u001a\b\u0012\u0004\u0012\u00020b0[2\b\u0010]\u001a\u0004\u0018\u00010\u0016J \u0010h\u001a\u00020\u00182\f\u0010i\u001a\b\u0012\u0004\u0012\u00020j0[2\b\u0010k\u001a\u0004\u0018\u00010jH\u0002J\"\u0010l\u001a\u0004\u0018\u00010\n2\b\u0010m\u001a\u0004\u0018\u00010\u00162\u000e\u0010n\u001a\n\u0012\u0004\u0012\u00020o\u0018\u00010[J,\u0010l\u001a\u0004\u0018\u00010\n2\b\u0010p\u001a\u0004\u0018\u00010\b2\b\u0010m\u001a\u0004\u0018\u00010\u00162\u000e\u0010n\u001a\n\u0012\u0004\u0012\u00020o\u0018\u00010[J\u0018\u0010q\u001a\u0004\u0018\u00010r2\u0006\u0010s\u001a\u00020\r2\u0006\u0010t\u001a\u00020\rJ\u0016\u0010u\u001a\u00020/2\u0006\u0010s\u001a\u00020\r2\u0006\u0010t\u001a\u00020\rJ\u0016\u0010v\u001a\u00020\u00182\u0006\u0010w\u001a\u00020\r2\u0006\u0010x\u001a\u00020\rJ\u0018\u0010}\u001a\u00020\u00182\b\u0010m\u001a\u0004\u0018\u00010\u00162\u0006\u0010~\u001a\u00020\rJ\u0019\u0010\u007f\u001a\u00020\r2\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00162\u0006\u0010S\u001a\u00020\rJ\u0014\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0082\u00012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0010\u0010\u0083\u0001\u001a\u00020\r2\u0007\u0010\u0084\u0001\u001a\u00020\rJ\u0011\u0010\u0085\u0001\u001a\u0004\u0018\u00010r2\u0006\u0010a\u001a\u00020bJB\u0010\u0085\u0001\u001a\u0004\u0018\u00010r2\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010\n2\r\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020\r0[2\r\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020\r0[2\u0006\u0010s\u001a\u00020\r2\u0006\u0010t\u001a\u00020\rJ\u0007\u0010\u0089\u0001\u001a\u00020/J\u0007\u0010\u008a\u0001\u001a\u00020/J\u0007\u0010\u008b\u0001\u001a\u00020/R\u0014\u0010\u0004\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0011\u0010)\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0011\u0010.\u001a\u00020/8F¢\u0006\u0006\u001a\u0004\b.\u00100R\u0011\u00101\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b2\u00103R\u0013\u00104\u001a\u0004\u0018\u0001058F¢\u0006\u0006\u001a\u0004\b6\u00107R\u0011\u0010y\u001a\u00020z8F¢\u0006\u0006\u001a\u0004\b{\u0010|¨\u0006\u008c\u0001"}, d2 = {"Lcom/disney/wdpro/mstemplate/engine/EditorController;", "", "<init>", "()V", "auxiliaryContextLock", "getAuxiliaryContextLock$msTemplate_release", "()Ljava/lang/Object;", "mAuxiliaryStreamingContext", "Lcom/meicam/sdk/NvsStreamingContext;", "mNvsTimeline", "Lcom/disney/wdpro/mstemplate/bean/MeicamTimeline;", "mAuxiliaryTimeline", "mRatio", "", "nvsTimeline", "getNvsTimeline", "()Lcom/disney/wdpro/mstemplate/bean/MeicamTimeline;", "setNvsTimeline", "(Lcom/disney/wdpro/mstemplate/bean/MeicamTimeline;)V", "getAVFileSize", "", "path", "", "setMeicamTimeNoEngine", "", "removeTimeline", "setAuxiliaryTimeline", "createAuxiliaryStreamingContext", "destroyAuxiliaryStreamingContext", "stop", "flag", "destroy", "playNow", "playNow2", "start", "", "end", "nowTime", "seekTimeline", "timestamp", "seekShowMode", "currentEngineState", "getCurrentEngineState", "()I", "connectTimelineWithLiveWindow", "mLiveWindow", "isPlaying", "", "()Z", "timelineDuration", "getTimelineDuration", "()J", "timelineFps", "Lcom/meicam/sdk/NvsRational;", "getTimelineFps", "()Lcom/meicam/sdk/NvsRational;", "getVideoDuration", TailorActivity.VIDEO_PATH, "durationToLength", "duration", "mPixelPerMicrosecond", "", "lengthToDuration", "dx", "grabImageFromTimeline", "Landroid/graphics/Bitmap;", "nvsRational", "grabImageFromTimelineAsync", "proxyScale", "flags", "grabBitmapFromTimeline", "grabBitmapFromAuxiliaryTimelineAsync", "callback", "Lcom/meicam/sdk/NvsStreamingContext$ImageGrabberCallback;", "compileTimeLineCustom", "mCompileTimeline", "videoHeight", "mParamsTable", "Ljava/util/Hashtable;", "isHardwareEncoder", "clearCompileConfigurations", "installAssetPackagedNoSynchronous", "licPath", "type", "stringBuilder", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "getAssetPackageStatus", "packageId", "uninstallAssetPackage", "getTemplateFootageDesc", "", "Lcom/meicam/sdk/NvsAssetPackageManager$NvsTemplateFootageDesc;", "uuidString", "getTemplateFootageDescVideo", "Lcom/disney/wdpro/mstemplate/bean/template/MeicamNvsTemplateFootageDesc;", "handleTemplateFootageCorrespondingClipInfo", MapController.ITEM_LAYER_TAG, "Lcom/disney/wdpro/mstemplate/bean/template/MeicamNvsTemplateFootageCorrespondingClipInfo;", "getAllNvsTemplateFootageDescs", "nvsTemplateFootageDescs", "nvsTemplateFootageDesc", "needDealFootageDesc", "getTemplateVideoClip", "getAllNvsTemplateCaptionDescs", "templateCaptionDescs", "Lcom/disney/wdpro/mstemplate/bean/template/TemplateCaptionDesc;", "nvsTemplateCaptionDesc", "createTimeline", "templateId", "templateFootAges", "Lcom/meicam/sdk/NvsStreamingContext$templateFootageInfo;", "context", "getVideoClipByIndex", "Lcom/disney/wdpro/mstemplate/bean/MeicamVideoClip;", "trackIndex", "clipIndex", "isPlaceHolder", "changeVideoSize", UIProperty.width, UIProperty.height, "timelineWidthAndHeight", "Landroid/graphics/Point;", "getTimelineWidthAndHeight", "()Landroid/graphics/Point;", "changeTemplateAspectRatio", MapBundleKey.OfflineMapKey.OFFLINE_RATION, "getAssetPackageSupportedAspectRatio", "assetPackageId", "getFileInfo", "Lcom/meicam/sdk/NvsAVFileInfo;", "getCustomHeight", "resolution", "getVideoClipByTemplateFootageCorrespondingClipInfo", "meicamTimeline", "clipList", "trackList", "isCompilingPaused", "pauseCompiling", "resumeCompiling", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EditorController {
    public static final EditorController INSTANCE = new EditorController();
    private static final Object auxiliaryContextLock = new Object();
    private static NvsStreamingContext mAuxiliaryStreamingContext;
    private static MeicamTimeline mAuxiliaryTimeline;
    private static MeicamTimeline mNvsTimeline;
    private static int mRatio;

    private EditorController() {
    }

    private final void getAllNvsTemplateCaptionDescs(List<TemplateCaptionDesc> templateCaptionDescs, TemplateCaptionDesc nvsTemplateCaptionDesc) {
        if (nvsTemplateCaptionDesc != null) {
            List<TemplateCaptionDesc> subCaptions = nvsTemplateCaptionDesc.subCaptions;
            Intrinsics.checkNotNullExpressionValue(subCaptions, "subCaptions");
            if (!subCaptions.isEmpty()) {
                nvsTemplateCaptionDesc.addClipTrackIndexInTimeline(nvsTemplateCaptionDesc.trackIndex);
                nvsTemplateCaptionDesc.addClipIndexInTimeline(nvsTemplateCaptionDesc.clipIndex);
                for (TemplateCaptionDesc templateCaptionDesc : nvsTemplateCaptionDesc.subCaptions) {
                    templateCaptionDesc.setClipIndexInTimelineList(nvsTemplateCaptionDesc.getClipIndexInTimelineList());
                    templateCaptionDesc.setClipTrackIndexInTimelineList(nvsTemplateCaptionDesc.getClipTrackIndexInTimelineList());
                    getAllNvsTemplateCaptionDescs(templateCaptionDescs, templateCaptionDesc);
                }
                return;
            }
        }
        if (nvsTemplateCaptionDesc == null || TextUtils.isEmpty(nvsTemplateCaptionDesc.replaceId)) {
            return;
        }
        templateCaptionDescs.add(nvsTemplateCaptionDesc);
    }

    private final void getAllNvsTemplateFootageDescs(List<MeicamNvsTemplateFootageDesc> nvsTemplateFootageDescs, MeicamNvsTemplateFootageDesc nvsTemplateFootageDesc) {
        ArrayList timelineClipFootages = ((NvsAssetPackageManager.NvsTemplateFootageDesc) nvsTemplateFootageDesc).timelineClipFootages;
        if (timelineClipFootages != null) {
            Intrinsics.checkNotNullExpressionValue(timelineClipFootages, "timelineClipFootages");
            if (!timelineClipFootages.isEmpty()) {
                nvsTemplateFootageDesc.addClipTrackIndexInTimeline(((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) ((NvsAssetPackageManager.NvsTemplateFootageDesc) nvsTemplateFootageDesc).correspondingClipInfos.get(0)).trackIndex);
                nvsTemplateFootageDesc.addClipIndexInTimeline(((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) ((NvsAssetPackageManager.NvsTemplateFootageDesc) nvsTemplateFootageDesc).correspondingClipInfos.get(0)).clipIndex);
                ArrayList arrayList = new ArrayList();
                Iterator it = ((NvsAssetPackageManager.NvsTemplateFootageDesc) nvsTemplateFootageDesc).timelineClipFootages.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    NvsAssetPackageManager.NvsTemplateFootageDesc nvsTemplateFootageDesc2 = (NvsAssetPackageManager.NvsTemplateFootageDesc) it.next();
                    MeicamNvsTemplateFootageDesc meicamNvsTemplateFootageDesc = new MeicamNvsTemplateFootageDesc();
                    meicamNvsTemplateFootageDesc.setNvsTemplateFootageDesc(nvsTemplateFootageDesc2);
                    arrayList.add(meicamNvsTemplateFootageDesc);
                }
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    MeicamNvsTemplateFootageDesc meicamNvsTemplateFootageDesc2 = (MeicamNvsTemplateFootageDesc) arrayList.get(i);
                    if (needDealFootageDesc(meicamNvsTemplateFootageDesc2)) {
                        meicamNvsTemplateFootageDesc2.setClipIndexInTimelineList(nvsTemplateFootageDesc.getClipIndexInTimelineList());
                        meicamNvsTemplateFootageDesc2.setClipTrackIndexInTimelineList(nvsTemplateFootageDesc.getClipTrackIndexInTimelineList());
                        getAllNvsTemplateFootageDescs(nvsTemplateFootageDescs, meicamNvsTemplateFootageDesc2);
                    }
                }
                return;
            }
        }
        if (needDealFootageDesc(nvsTemplateFootageDesc)) {
            nvsTemplateFootageDescs.add(nvsTemplateFootageDesc);
        }
    }

    private final boolean needDealFootageDesc(NvsAssetPackageManager.NvsTemplateFootageDesc nvsTemplateFootageDesc) {
        return nvsTemplateFootageDesc.type != 3;
    }

    public static /* synthetic */ void seekTimeline$default(EditorController editorController, long j, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        editorController.seekTimeline(j, i);
    }

    public final void changeTemplateAspectRatio(String templateId, int ratio) {
        mRatio = ratio;
        NvsStreamingContext.getInstance().getAssetPackageManager().changeTemplateAspectRatio(templateId, ratio);
    }

    public final void changeVideoSize(int width, int height) {
        MeicamTimeline meicamTimeline = mNvsTimeline;
        if (meicamTimeline == null || meicamTimeline == null) {
            return;
        }
        meicamTimeline.changeVideoSize(width, height);
    }

    public final void clearCompileConfigurations() {
        NvsStreamingContext.getInstance().setCompileConfigurations(null);
    }

    public final boolean compileTimeLineCustom(MeicamTimeline mCompileTimeline, String path, int videoHeight, Hashtable<String, Object> mParamsTable, boolean isHardwareEncoder) {
        Intrinsics.checkNotNullParameter(mCompileTimeline, "mCompileTimeline");
        int i = !isHardwareEncoder ? 2337 : 2336;
        NvsStreamingContext.getInstance().setCustomCompileVideoHeight(videoHeight);
        return mCompileTimeline.compileTimeline(NvsStreamingContext.getInstance(), 0L, mCompileTimeline.getDuration(), path, 256, videoHeight, AppConfigManager.INSTANCE.getCompileVideoBitrateGrade(), i, mParamsTable);
    }

    public final boolean compileTimeLineCustom(String path, int videoHeight, Hashtable<String, Object> mParamsTable) {
        MeicamTimeline meicamTimeline = mNvsTimeline;
        if (meicamTimeline != null) {
            return meicamTimeline.compileTimeline(NvsStreamingContext.getInstance(), 0L, meicamTimeline.getDuration(), path, 256, videoHeight, 2, 2336, mParamsTable);
        }
        return false;
    }

    public final void connectTimelineWithLiveWindow(Object mLiveWindow) {
        MeicamTimeline meicamTimeline = mNvsTimeline;
        if (meicamTimeline == null || mLiveWindow == null) {
            return;
        }
        if (mLiveWindow instanceof NvsLiveWindow) {
            if (meicamTimeline != null) {
                meicamTimeline.connectToLiveWindow(NvsStreamingContext.getInstance(), (NvsLiveWindow) mLiveWindow);
            }
        } else {
            if (!(mLiveWindow instanceof NvsLiveWindowExt) || meicamTimeline == null) {
                return;
            }
            meicamTimeline.connectToLiveWindow(NvsStreamingContext.getInstance(), (NvsLiveWindowExt) mLiveWindow);
        }
    }

    public final NvsStreamingContext createAuxiliaryStreamingContext() {
        NvsStreamingContext nvsStreamingContext;
        synchronized (auxiliaryContextLock) {
            try {
                if (mAuxiliaryStreamingContext == null) {
                    mAuxiliaryStreamingContext = NvsStreamingContext.getInstance().createAuxiliaryStreamingContext(335873);
                }
                nvsStreamingContext = mAuxiliaryStreamingContext;
            } catch (Throwable th) {
                throw th;
            }
        }
        return nvsStreamingContext;
    }

    public final MeicamTimeline createTimeline(NvsStreamingContext context, String templateId, List<NvsStreamingContext.templateFootageInfo> templateFootAges) {
        if (context == null) {
            return null;
        }
        return new MeicamTimeline.TimelineBuilder(context, 4).setTemplateId(templateId).setTemplateFootageInfo(templateFootAges).build();
    }

    public final MeicamTimeline createTimeline(String templateId, List<NvsStreamingContext.templateFootageInfo> templateFootAges) {
        return createTimeline(NvsStreamingContext.getInstance(), templateId, templateFootAges);
    }

    public final void destroy() {
        Glide.get(VideoTemplateContext.INSTANCE.getInstance().getContext()).clearMemory();
        NvsStreamingContext.getInstance().stop();
        NvsStreamingContext.getInstance().clearCachedResources(false);
        EditorEngine.INSTANCE.clear(mNvsTimeline);
        mNvsTimeline = null;
        destroyAuxiliaryStreamingContext();
        NvsStreamingContext.close();
    }

    public final void destroyAuxiliaryStreamingContext() {
        synchronized (auxiliaryContextLock) {
            try {
                NvsStreamingContext nvsStreamingContext = mAuxiliaryStreamingContext;
                if (nvsStreamingContext != null) {
                    nvsStreamingContext.stop();
                    EditorEngine.INSTANCE.clearAuxiliaryTimeline$msTemplate_release();
                    MeicamTimeline meicamTimeline = mAuxiliaryTimeline;
                    if (meicamTimeline != null) {
                        meicamTimeline.removeTimeline(nvsStreamingContext);
                    }
                    mAuxiliaryTimeline = null;
                    NvsStreamingContext.getInstance().destoryAuxiliaryStreamingContext(nvsStreamingContext);
                    mAuxiliaryStreamingContext = null;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int durationToLength(long duration, double mPixelPerMicrosecond) {
        return (int) Math.floor((duration * mPixelPerMicrosecond) + 0.5d);
    }

    public final int[] getAVFileSize(String path) {
        NvsAVFileInfo aVFileInfo;
        if (TextUtils.isEmpty(path) || (aVFileInfo = NvsStreamingContext.getInstance().getAVFileInfo(path)) == null) {
            return null;
        }
        int videoStreamRotation = aVFileInfo.getVideoStreamRotation(0);
        NvsSize videoStreamDimension = aVFileInfo.getVideoStreamDimension(0);
        int[] iArr = new int[2];
        if (videoStreamRotation % 2 == 0) {
            iArr[0] = videoStreamDimension.width;
            iArr[1] = videoStreamDimension.height;
            return iArr;
        }
        iArr[1] = videoStreamDimension.width;
        iArr[0] = videoStreamDimension.height;
        return iArr;
    }

    public final int getAssetPackageStatus(StringBuilder packageId, int type) {
        Intrinsics.checkNotNullParameter(packageId, "packageId");
        return NvsStreamingContext.getInstance().getAssetPackageManager().getAssetPackageStatus(packageId.toString(), type);
    }

    public final int getAssetPackageSupportedAspectRatio(String assetPackageId, int type) {
        return NvsStreamingContext.getInstance().getAssetPackageManager().getAssetPackageSupportedAspectRatio(assetPackageId, type);
    }

    public final Object getAuxiliaryContextLock$msTemplate_release() {
        return auxiliaryContextLock;
    }

    public final int getCurrentEngineState() {
        return NvsStreamingContext.getInstance().getStreamingEngineState();
    }

    public final int getCustomHeight(int resolution) {
        double d;
        double d2;
        int i;
        int i2 = mRatio;
        if (i2 == 0) {
            MeicamTimeline nvsTimeline = getNvsTimeline();
            if (nvsTimeline == null) {
                return 720;
            }
            NvsVideoResolution videoResolution = nvsTimeline.getVideoResolution();
            int i3 = videoResolution.imageWidth;
            int i4 = videoResolution.imageHeight;
            if (i3 <= i4) {
                return (resolution / i3) * i4;
            }
        } else if (i2 != 1 && i2 != 2) {
            if (i2 == 4) {
                d = ((double) resolution) / 9.0d;
                d2 = 16;
            } else if (i2 != 8) {
                if (i2 == 16) {
                    d = ((double) resolution) / 3.0d;
                    d2 = 4.0d;
                } else if (i2 != 32) {
                    if (i2 == 64) {
                        d = ((double) resolution) / 9.0d;
                        i = 18;
                    } else if (i2 != 512) {
                        if (i2 != 1024) {
                            MeicamTimeline meicamTimeline = mNvsTimeline;
                            if (meicamTimeline == null) {
                                return 720;
                            }
                            NvsVideoResolution videoResolution2 = meicamTimeline != null ? meicamTimeline.getVideoResolution() : null;
                            return (videoResolution2 == null || videoResolution2.imageWidth > videoResolution2.imageHeight) ? 720 : 1280;
                        }
                        d = ((double) resolution) / 9.0d;
                        i = 21;
                    }
                    d2 = i;
                }
            }
            return (int) (d * d2);
        }
        return resolution;
    }

    public final NvsAVFileInfo getFileInfo(String path) {
        return NvsStreamingContext.getInstance().getAVFileInfo(path);
    }

    public final MeicamTimeline getNvsTimeline() {
        return mNvsTimeline;
    }

    public final List<NvsAssetPackageManager.NvsTemplateFootageDesc> getTemplateFootageDesc(String uuidString) {
        List<NvsAssetPackageManager.NvsTemplateFootageDesc> templateFootages = NvsStreamingContext.getInstance().getAssetPackageManager().getTemplateFootages(uuidString);
        if (templateFootages == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (NvsAssetPackageManager.NvsTemplateFootageDesc nvsTemplateFootageDesc : templateFootages) {
            Iterator it = nvsTemplateFootageDesc.correspondingClipInfos.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                arrayList.add(new SortData(((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) it.next()).inpoint, nvsTemplateFootageDesc));
            }
        }
        CollectionsKt.sortWith(arrayList, new Comparator() { // from class: com.disney.wdpro.mstemplate.engine.EditorController$getTemplateFootageDesc$lambda$9$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((SortData) t).getInpoint()), Long.valueOf(((SortData) t2).getInpoint()));
            }
        });
        templateFootages.clear();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            templateFootages.add(((SortData) it2.next()).getDes());
        }
        return templateFootages;
    }

    public final List<MeicamNvsTemplateFootageDesc> getTemplateFootageDescVideo(String uuidString) {
        List<MeicamNvsTemplateFootageDesc> arrayList = new ArrayList<>();
        List<NvsAssetPackageManager.NvsTemplateFootageDesc> templateFootageDesc = getTemplateFootageDesc(uuidString);
        List<NvsAssetPackageManager.NvsTemplateFootageDesc> list = templateFootageDesc;
        if (list != null && !list.isEmpty()) {
            ArrayList<MeicamNvsTemplateFootageDesc> arrayList2 = new ArrayList();
            for (NvsAssetPackageManager.NvsTemplateFootageDesc nvsTemplateFootageDesc : templateFootageDesc) {
                MeicamNvsTemplateFootageDesc meicamNvsTemplateFootageDesc = new MeicamNvsTemplateFootageDesc();
                meicamNvsTemplateFootageDesc.setNvsTemplateFootageDesc(nvsTemplateFootageDesc);
                arrayList2.add(meicamNvsTemplateFootageDesc);
            }
            for (MeicamNvsTemplateFootageDesc meicamNvsTemplateFootageDesc2 : arrayList2) {
                if (needDealFootageDesc(meicamNvsTemplateFootageDesc2)) {
                    getAllNvsTemplateFootageDescs(arrayList, meicamNvsTemplateFootageDesc2);
                }
            }
        }
        return arrayList;
    }

    public final List<MeicamNvsTemplateFootageCorrespondingClipInfo> getTemplateVideoClip(String uuidString) {
        ArrayList<MeicamNvsTemplateFootageCorrespondingClipInfo> arrayList = new ArrayList();
        List<MeicamNvsTemplateFootageDesc> templateFootageDescVideo = getTemplateFootageDescVideo(uuidString);
        if (templateFootageDescVideo != null) {
            for (MeicamNvsTemplateFootageDesc meicamNvsTemplateFootageDesc : templateFootageDescVideo) {
                if (((NvsAssetPackageManager.NvsTemplateFootageDesc) meicamNvsTemplateFootageDesc).type != 3) {
                    ArrayList<MeicamNvsTemplateFootageCorrespondingClipInfo> arrayList2 = new ArrayList();
                    Iterator it = ((NvsAssetPackageManager.NvsTemplateFootageDesc) meicamNvsTemplateFootageDesc).correspondingClipInfos.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo nvsTemplateFootageCorrespondingClipInfo = (NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) it.next();
                        MeicamNvsTemplateFootageCorrespondingClipInfo meicamNvsTemplateFootageCorrespondingClipInfo = new MeicamNvsTemplateFootageCorrespondingClipInfo();
                        meicamNvsTemplateFootageCorrespondingClipInfo.setNvsTemplateFootageCorrespondingClipInfo(nvsTemplateFootageCorrespondingClipInfo);
                        arrayList2.add(meicamNvsTemplateFootageCorrespondingClipInfo);
                    }
                    for (MeicamNvsTemplateFootageCorrespondingClipInfo meicamNvsTemplateFootageCorrespondingClipInfo2 : arrayList2) {
                        meicamNvsTemplateFootageCorrespondingClipInfo2.setClipTrackIndexInTimelineList(meicamNvsTemplateFootageDesc.getClipTrackIndexInTimelineList());
                        meicamNvsTemplateFootageCorrespondingClipInfo2.setClipIndexInTimelineList(meicamNvsTemplateFootageDesc.getClipIndexInTimelineList());
                        if (!isPlaceHolder(((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) meicamNvsTemplateFootageCorrespondingClipInfo2).trackIndex, ((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) meicamNvsTemplateFootageCorrespondingClipInfo2).clipIndex)) {
                            ((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) meicamNvsTemplateFootageCorrespondingClipInfo2).canReplace = ((NvsAssetPackageManager.NvsTemplateFootageDesc) meicamNvsTemplateFootageDesc).canReplace;
                            meicamNvsTemplateFootageCorrespondingClipInfo2.setFootageID(((NvsAssetPackageManager.NvsTemplateFootageDesc) meicamNvsTemplateFootageDesc).id);
                            if (((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) meicamNvsTemplateFootageCorrespondingClipInfo2).canReplace) {
                                arrayList.add(meicamNvsTemplateFootageCorrespondingClipInfo2);
                            }
                        }
                    }
                }
            }
            Collections.sort(arrayList, new Comparator<MeicamNvsTemplateFootageCorrespondingClipInfo>() { // from class: com.disney.wdpro.mstemplate.engine.EditorController.getTemplateVideoClip.1
                @Override // java.util.Comparator
                public int compare(MeicamNvsTemplateFootageCorrespondingClipInfo o1, MeicamNvsTemplateFootageCorrespondingClipInfo o2) {
                    Intrinsics.checkNotNullParameter(o1, "o1");
                    Intrinsics.checkNotNullParameter(o2, "o2");
                    int i = (int) (((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) o1).inpoint - ((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) o2).inpoint);
                    return i == 0 ? ((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) o1).trackIndex - ((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) o2).trackIndex : i;
                }
            });
            HashMap map = new HashMap();
            for (MeicamNvsTemplateFootageCorrespondingClipInfo meicamNvsTemplateFootageCorrespondingClipInfo3 : arrayList) {
                String footageID = meicamNvsTemplateFootageCorrespondingClipInfo3.getFootageID();
                List arrayList3 = (List) map.get(footageID);
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                    map.put(footageID, arrayList3);
                }
                arrayList3.add(meicamNvsTemplateFootageCorrespondingClipInfo3);
            }
            int i = -1;
            for (List list : map.values()) {
                if (list.size() > 1) {
                    i++;
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        ((MeicamNvsTemplateFootageCorrespondingClipInfo) it2.next()).setGroupIndex(i);
                    }
                }
            }
        }
        return arrayList;
    }

    public final long getTimelineDuration() {
        MeicamTimeline meicamTimeline = mNvsTimeline;
        if (meicamTimeline == null || meicamTimeline == null) {
            return 0L;
        }
        return meicamTimeline.getDuration();
    }

    public final NvsRational getTimelineFps() {
        NvsRational videoFps;
        MeicamTimeline meicamTimeline = mNvsTimeline;
        if (meicamTimeline == null) {
            return new NvsRational(30, 1);
        }
        return (meicamTimeline == null || (videoFps = meicamTimeline.getVideoFps()) == null) ? new NvsRational(30, 1) : videoFps;
    }

    public final Point getTimelineWidthAndHeight() {
        MeicamTimeline meicamTimeline = mNvsTimeline;
        if (meicamTimeline == null) {
            return new Point(0, 0);
        }
        NvsVideoResolution videoResolution = meicamTimeline != null ? meicamTimeline.getVideoResolution() : null;
        return videoResolution != null ? new Point(videoResolution.imageWidth, videoResolution.imageHeight) : new Point(0, 0);
    }

    public final MeicamVideoClip getVideoClipByIndex(int trackIndex, int clipIndex) {
        MeicamTimeline meicamTimeline = mNvsTimeline;
        if (meicamTimeline == null) {
            return null;
        }
        if (trackIndex >= (meicamTimeline != null ? meicamTimeline.videoTrackCount() : 0)) {
            return null;
        }
        MeicamTimeline meicamTimeline2 = mNvsTimeline;
        MeicamVideoTrack videoTrack = meicamTimeline2 != null ? meicamTimeline2.getVideoTrack(trackIndex) : null;
        if (clipIndex < (videoTrack != null ? videoTrack.getClipCount() : 0) && videoTrack != null) {
            return videoTrack.getVideoClip(clipIndex);
        }
        return null;
    }

    public final MeicamVideoClip getVideoClipByTemplateFootageCorrespondingClipInfo(MeicamTimeline meicamTimeline, List<Integer> clipList, List<Integer> trackList, int trackIndex, int clipIndex) {
        MeicamVideoTrack videoTrack;
        MeicamVideoClip videoClip;
        MeicamVideoClip videoClip2;
        Intrinsics.checkNotNullParameter(clipList, "clipList");
        Intrinsics.checkNotNullParameter(trackList, "trackList");
        if (meicamTimeline == null) {
            meicamTimeline = getNvsTimeline();
        }
        int size = trackList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            int iIntValue = trackList.get(i).intValue() - (meicamTimeline != null ? meicamTimeline.getRealMainTrackIndex() : 0);
            int iIntValue2 = clipList.get(i).intValue();
            MeicamVideoTrack videoTrack2 = meicamTimeline != null ? meicamTimeline.getVideoTrack(iIntValue) : null;
            if (videoTrack2 != null && (videoClip2 = videoTrack2.getVideoClip(iIntValue2)) != null) {
                meicamTimeline = videoClip2.getInternalTimeline();
            }
            i++;
        }
        if (meicamTimeline == null || (videoTrack = meicamTimeline.getVideoTrack(trackIndex - meicamTimeline.getRealMainTrackIndex())) == null || !((videoClip = videoTrack.getVideoClip(clipIndex)) == null || videoClip.getInternalTimeline() == null)) {
            return null;
        }
        return videoClip;
    }

    public final MeicamVideoClip getVideoClipByTemplateFootageCorrespondingClipInfo(MeicamNvsTemplateFootageCorrespondingClipInfo item) {
        MeicamVideoTrack videoTrack;
        MeicamVideoClip videoClip;
        MeicamVideoClip videoClip2;
        Intrinsics.checkNotNullParameter(item, "item");
        MeicamTimeline internalTimeline = mNvsTimeline;
        if (internalTimeline == null) {
            internalTimeline = getNvsTimeline();
        }
        int size = item.getClipTrackIndexInTimelineList().size();
        long inPoint = 0;
        for (int i = 0; i < size && ((Integer) item.getClipTrackIndexInTimelineList().get(i)) != null && internalTimeline != null && ((Integer) item.getClipIndexInTimelineList().get(i)) != null; i++) {
            int iIntValue = ((Number) item.getClipTrackIndexInTimelineList().get(i)).intValue() - internalTimeline.getRealMainTrackIndex();
            Object obj = item.getClipIndexInTimelineList().get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            int iIntValue2 = ((Number) obj).intValue();
            MeicamVideoTrack videoTrack2 = internalTimeline.getVideoTrack(iIntValue);
            if (videoTrack2 != null && (videoClip2 = videoTrack2.getVideoClip(iIntValue2)) != null) {
                inPoint += videoClip2.getInPoint();
                internalTimeline = videoClip2.getInternalTimeline();
            }
        }
        if (internalTimeline == null || (videoTrack = internalTimeline.getVideoTrack(((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) item).trackIndex - internalTimeline.getRealMainTrackIndex())) == null || (videoClip = videoTrack.getVideoClip(((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) item).clipIndex)) == null || videoClip.getInternalTimeline() != null) {
            return null;
        }
        String templateAttachment = videoClip.getTemplateAttachment("MSTemplate-BestSeekTime");
        try {
            Intrinsics.checkNotNull(templateAttachment);
            if (Long.parseLong(templateAttachment) < 0) {
                item.setRealInpoint(videoClip.getInPoint() + inPoint);
                return videoClip;
            }
            item.setRealInpoint(Long.parseLong(templateAttachment));
            return videoClip;
        } catch (NumberFormatException e) {
            e.printStackTrace();
            item.setRealInpoint(inPoint + videoClip.getInPoint());
            return videoClip;
        }
    }

    public final long getVideoDuration(String videoPath) {
        NvsAVFileInfo aVFileInfo = NvsStreamingContext.getInstance().getAVFileInfo(videoPath);
        if (aVFileInfo == null) {
            return -1L;
        }
        return aVFileInfo.getDuration();
    }

    public final void grabBitmapFromAuxiliaryTimelineAsync(long timestamp, NvsStreamingContext.ImageGrabberCallback callback) {
        NvsStreamingContext nvsStreamingContext = mAuxiliaryStreamingContext;
        if (nvsStreamingContext == null || mAuxiliaryTimeline == null) {
            return;
        }
        if (nvsStreamingContext != null) {
            nvsStreamingContext.setImageGrabberCallback(callback);
        }
        MeicamTimeline meicamTimeline = mAuxiliaryTimeline;
        if (meicamTimeline != null) {
            meicamTimeline.grabImageFromTimelineAsync(mAuxiliaryStreamingContext, timestamp, new NvsRational(1, 1), 0);
        }
    }

    public final Bitmap grabBitmapFromTimeline(long timestamp) {
        return grabBitmapFromTimeline(timestamp, new NvsRational(1, 1));
    }

    public final Bitmap grabBitmapFromTimeline(long timestamp, NvsRational proxyScale) {
        MeicamTimeline meicamTimeline = mNvsTimeline;
        if (meicamTimeline == null || meicamTimeline == null) {
            return null;
        }
        return meicamTimeline.grabImageFromTimeline(NvsStreamingContext.getInstance(), timestamp, proxyScale, 0);
    }

    public final Bitmap grabImageFromTimeline(long timestamp) {
        return grabImageFromTimeline(timestamp, new NvsRational(1, 1));
    }

    public final Bitmap grabImageFromTimeline(long timestamp, NvsRational nvsRational) {
        Intrinsics.checkNotNullParameter(nvsRational, "nvsRational");
        MeicamTimeline meicamTimeline = mNvsTimeline;
        if (meicamTimeline != null) {
            return meicamTimeline.grabImageFromTimeline(NvsStreamingContext.getInstance(), timestamp, nvsRational);
        }
        return null;
    }

    public final void grabImageFromTimelineAsync(long timestamp, NvsRational proxyScale, int flags) {
        MeicamTimeline meicamTimeline = mNvsTimeline;
        if (meicamTimeline != null) {
            meicamTimeline.grabImageFromTimelineAsync(NvsStreamingContext.getInstance(), timestamp, proxyScale, flags);
        }
    }

    public final void handleTemplateFootageCorrespondingClipInfo(MeicamNvsTemplateFootageCorrespondingClipInfo item) {
        Long longOrNull;
        MeicamVideoClip videoClip;
        Intrinsics.checkNotNullParameter(item, "item");
        List clipIndexInTimelineList = item.getClipIndexInTimelineList();
        List clipTrackIndexInTimelineList = item.getClipTrackIndexInTimelineList();
        MeicamTimeline nvsTimeline = getNvsTimeline();
        int size = clipTrackIndexInTimelineList.size();
        int i = 0;
        long inPoint = 0;
        while (true) {
            if (i < size && nvsTimeline != null) {
                int iIntValue = ((Number) clipTrackIndexInTimelineList.get(i)).intValue() - nvsTimeline.getRealMainTrackIndex();
                Integer num = (Integer) clipIndexInTimelineList.get(i);
                MeicamVideoTrack videoTrack = nvsTimeline.getVideoTrack(iIntValue);
                if (videoTrack != null) {
                    Intrinsics.checkNotNull(num);
                    videoClip = videoTrack.getVideoClip(num.intValue());
                } else {
                    videoClip = null;
                }
                if (videoClip == null) {
                    nvsTimeline = null;
                    break;
                } else {
                    inPoint += videoClip.getInPoint();
                    nvsTimeline = videoClip.getInternalTimeline();
                    i++;
                }
            } else {
                break;
            }
        }
        if (nvsTimeline != null) {
            MeicamVideoTrack videoTrack2 = nvsTimeline.getVideoTrack(((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) item).trackIndex - nvsTimeline.getRealMainTrackIndex());
            MeicamVideoClip videoClip2 = videoTrack2 != null ? videoTrack2.getVideoClip(((NvsAssetPackageManager.NvsTemplateFootageCorrespondingClipInfo) item).clipIndex) : null;
            if (videoClip2 == null || videoClip2.getInternalTimeline() != null) {
                return;
            }
            String templateAttachment = videoClip2.getTemplateAttachment("MSTemplate-BestSeekTime");
            long jLongValue = (templateAttachment == null || (longOrNull = StringsKt.toLongOrNull(templateAttachment)) == null) ? -1L : longOrNull.longValue();
            if (jLongValue < 0) {
                item.setRealInpoint(inPoint + videoClip2.getInPoint());
            } else {
                item.setRealInpoint(jLongValue);
            }
        }
    }

    public final int installAssetPackagedNoSynchronous(String path, String licPath, int type, StringBuilder stringBuilder) {
        return NvsStreamingContext.getInstance().getAssetPackageManager().installAssetPackage(path, licPath, type, false, stringBuilder);
    }

    public final boolean isCompilingPaused() {
        return NvsStreamingContext.getInstance().isCompilingPaused();
    }

    public final boolean isPlaceHolder(int trackIndex, int clipIndex) {
        MeicamVideoClip videoClip;
        MeicamTimeline meicamTimeline = mNvsTimeline;
        if (meicamTimeline == null || trackIndex != 0) {
            return false;
        }
        MeicamVideoTrack videoTrack = meicamTimeline != null ? meicamTimeline.getVideoTrack(0) : null;
        if (videoTrack != null && clipIndex == videoTrack.getClipCount() - 1 && (videoClip = videoTrack.getVideoClip(clipIndex)) != null && videoClip.getFilePath() != null) {
            String filePath = videoClip.getFilePath();
            Intrinsics.checkNotNullExpressionValue(filePath, "getFilePath(...)");
            if (StringsKt.endsWith$default(filePath, "9d388abb-ab09-4b9f-953e-daba77e9037a.png", false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    public final boolean isPlaying() {
        return NvsStreamingContext.getInstance().getStreamingEngineState() == 3;
    }

    public final long lengthToDuration(int dx, double mPixelPerMicrosecond) {
        return (long) Math.floor((((double) dx) / mPixelPerMicrosecond) + 0.5d);
    }

    public final long nowTime() {
        MeicamTimeline meicamTimeline = mNvsTimeline;
        if (meicamTimeline == null) {
            return -1L;
        }
        if (meicamTimeline != null) {
            return meicamTimeline.getCurrentPosition();
        }
        return 0L;
    }

    public final boolean pauseCompiling() {
        return NvsStreamingContext.getInstance().pauseCompiling();
    }

    public final void playNow() {
        MeicamTimeline meicamTimeline = mNvsTimeline;
        if (meicamTimeline == null) {
            return;
        }
        playNow(meicamTimeline != null ? meicamTimeline.getCurrentPosition() : 0L, -1L);
    }

    public final void playNow(long end) {
        MeicamTimeline meicamTimeline = mNvsTimeline;
        if (meicamTimeline == null) {
            return;
        }
        playNow(meicamTimeline != null ? meicamTimeline.getCurrentPosition() : 0L, end);
    }

    public final void playNow(long start, long end) {
        MeicamTimeline meicamTimeline = mNvsTimeline;
        if (meicamTimeline == null) {
            return;
        }
        if (end == -1) {
            end = meicamTimeline != null ? meicamTimeline.getDuration() : 0L;
        }
        long j = end;
        long j2 = j - start <= SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US ? 0L : start;
        MeicamTimeline meicamTimeline2 = mNvsTimeline;
        if (meicamTimeline2 != null) {
            meicamTimeline2.playBack(NvsStreamingContext.getInstance(), j2, j);
        }
    }

    public final void playNow2(long start) {
        if (mNvsTimeline == null) {
            return;
        }
        playNow(start, -1L);
    }

    public final void removeTimeline() {
        MeicamTimeline meicamTimeline = mNvsTimeline;
        if (meicamTimeline != null) {
            meicamTimeline.removeTimeline(NvsStreamingContext.getInstance());
        }
    }

    public final boolean resumeCompiling() {
        return NvsStreamingContext.getInstance().resumeCompiling();
    }

    public final void seekTimeline() {
        MeicamTimeline meicamTimeline = mNvsTimeline;
        if (meicamTimeline == null) {
            return;
        }
        seekTimeline(meicamTimeline != null ? meicamTimeline.getCurrentPosition() : 0L, 0);
    }

    public final void seekTimeline(long j) {
        seekTimeline$default(this, j, 0, 2, null);
    }

    public final void seekTimeline(long timestamp, int seekShowMode) {
        MeicamTimeline meicamTimeline = mNvsTimeline;
        if (meicamTimeline == null || meicamTimeline == null) {
            return;
        }
        meicamTimeline.seekTimeline(NvsStreamingContext.getInstance(), timestamp, seekShowMode);
    }

    public final void setAuxiliaryTimeline(MeicamTimeline nvsTimeline) {
        mAuxiliaryTimeline = nvsTimeline;
    }

    public final void setMeicamTimeNoEngine(MeicamTimeline nvsTimeline) {
        mNvsTimeline = nvsTimeline;
    }

    public final void setNvsTimeline(MeicamTimeline meicamTimeline) {
        mNvsTimeline = meicamTimeline;
        EditorEngine.INSTANCE.setCurrentTimeline(mNvsTimeline);
    }

    public final void stop() {
        NvsStreamingContext.getInstance().stop();
    }

    public final void stop(int flag) {
        NvsStreamingContext.getInstance().stop(flag);
    }

    public final void uninstallAssetPackage(String packageId, int type) {
        NvsStreamingContext.getInstance().getAssetPackageManager().uninstallAssetPackage(packageId, type);
    }
}
