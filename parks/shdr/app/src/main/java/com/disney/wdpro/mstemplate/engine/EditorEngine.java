package com.disney.wdpro.mstemplate.engine;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Point;
import com.disney.wdpro.mstemplate.bean.CommonData;
import com.disney.wdpro.mstemplate.bean.MeicamTimeline;
import com.disney.wdpro.mstemplate.bean.MeicamVideoClip;
import com.disney.wdpro.mstemplate.bean.MeicamVideoTrack;
import com.disney.wdpro.mstemplate.engine.interf.EditOperater;
import com.disney.wdpro.mstemplate.manager.VideoTemplateContext;
import com.disney.wdpro.mstemplate.utils.ExtendedKt;
import com.meicam.sdk.NvsAVFileInfo;
import com.meicam.sdk.NvsAudioResolution;
import com.meicam.sdk.NvsLiveWindow;
import com.meicam.sdk.NvsLiveWindowExt;
import com.meicam.sdk.NvsRational;
import com.meicam.sdk.NvsSize;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsTimeline;
import com.meicam.sdk.NvsVideoResolution;
import com.meicam.sdk.NvsVideoTrack;
import com.mobile.auth.gatewayauth.Constant;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.JobKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007J\b\u0010\u000f\u001a\u00020\rH\u0002J\u001a\u0010\u0010\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u001a\u0010\u0010\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0014J \u0010\u0015\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u0016\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u000bJ\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0016J\n\u0010\u001e\u001a\u0004\u0018\u00010\u0005H\u0016J\u001a\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u0019H\u0016J\b\u0010#\u001a\u00020\u0017H\u0016J\u0018\u0010(\u001a\u0004\u0018\u00010 2\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u0019J\u0010\u0010*\u001a\u0004\u0018\u00010 2\u0006\u0010\"\u001a\u00020\u0019J\u0010\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010\"\u001a\u00020\u0019J\u0006\u0010-\u001a\u00020\u001dJ\u0012\u0010\u0015\u001a\u00020\u001d2\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0007J\u0016\u0010.\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020\u00172\u0006\u00100\u001a\u00020\u0017J\u000e\u00101\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u0019J\u0006\u00101\u001a\u00020\u001dJ\u0012\u00105\u001a\u00020\u001d2\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u0005J\r\u00107\u001a\u00020\u001dH\u0000¢\u0006\u0002\b8J\u0012\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010\u0007H\u0007J\u0016\u0010<\u001a\u00020\u00192\u0006\u0010=\u001a\u00020\u00192\u0006\u0010>\u001a\u00020\u0019J8\u0010?\u001a\u0004\u0018\u00010@2\u0006\u0010A\u001a\u00020\u00072\u0006\u0010B\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\u00192\u0006\u0010D\u001a\u00020\u00192\u0006\u0010E\u001a\u00020FH\u0086@¢\u0006\u0002\u0010GJ(\u0010H\u001a\u00020\u001d2\u0006\u0010I\u001a\u00020\u00192\u0006\u0010J\u001a\u00020\u00192\u0006\u0010A\u001a\u00020\u00072\u0006\u0010E\u001a\u00020FH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010$\u001a\u0004\u0018\u00010%8F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0011\u00103\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b3\u00104¨\u0006K"}, d2 = {"Lcom/disney/wdpro/mstemplate/engine/EditorEngine;", "Lcom/disney/wdpro/mstemplate/engine/interf/EditOperater;", "<init>", "()V", "meicamTimeline", "Lcom/disney/wdpro/mstemplate/bean/MeicamTimeline;", "mLicPath", "", "mAuxiliaryStreamingContext", "Lcom/meicam/sdk/NvsStreamingContext;", "mAuxiliaryTimeline", "Lcom/meicam/sdk/NvsTimeline;", "init", "", "licPath", "initStreamContext", "connectTimeline", "timeline", "liveWindow", "Lcom/meicam/sdk/NvsLiveWindowExt;", "Lcom/meicam/sdk/NvsLiveWindow;", "seekTimeline", "timestamp", "", "seekShowMode", "", "recoverFromCloudDraft", "nvsTimeline", "setCurrentTimeline", "", "getCurrentTimeline", "getEditVideoClip", "Lcom/disney/wdpro/mstemplate/bean/MeicamVideoClip;", "timeStamp", "trackIndex", "getCurrentTimelinePosition", "videoRational", "Lcom/meicam/sdk/NvsRational;", "getVideoRational", "()Lcom/meicam/sdk/NvsRational;", "getVideoClip", "clipIndex", "getLastVideoClip", "getVideoTrack", "Lcom/disney/wdpro/mstemplate/bean/MeicamVideoTrack;", "checkVideoResolution", "playVideo", Constant.START_TIME, "endTime", "stop", "flag", "isPlaying", "()Z", "clear", "controllerTimeline", "clearAuxiliaryTimeline", "clearAuxiliaryTimeline$msTemplate_release", "getVideoEditResolution", "Lcom/meicam/sdk/NvsVideoResolution;", "path", "alignedData", "data", "num", "grabImageFromAuxiliaryTimeline", "Landroid/graphics/Bitmap;", "filePath", "time", "videoWidth", "videoHeight", "needHeight", "", "(Ljava/lang/String;JIIFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createAuxiliaryTimeline", UIProperty.width, UIProperty.height, "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EditorEngine implements EditOperater {
    public static final EditorEngine INSTANCE = new EditorEngine();
    private static NvsStreamingContext mAuxiliaryStreamingContext;
    private static NvsTimeline mAuxiliaryTimeline;
    private static String mLicPath;
    private static MeicamTimeline meicamTimeline;

    private EditorEngine() {
    }

    public static /* synthetic */ void clear$default(EditorEngine editorEngine, MeicamTimeline meicamTimeline2, int i, Object obj) {
        if ((i & 1) != 0) {
            meicamTimeline2 = null;
        }
        editorEngine.clear(meicamTimeline2);
    }

    private final void createAuxiliaryTimeline(int width, int height, String filePath, float needHeight) {
        NvsVideoTrack nvsVideoTrackAppendVideoTrack;
        if (width * height > needHeight * needHeight) {
            float f = width;
            float f2 = height;
            float fCoerceAtMost = RangesKt.coerceAtMost(needHeight / f, needHeight / f2);
            int iRoundToInt = MathKt.roundToInt(f * fCoerceAtMost);
            height = MathKt.roundToInt(f2 * fCoerceAtMost);
            width = iRoundToInt;
        }
        int iAlign4 = ExtendedKt.align4(width);
        int iAlign2 = ExtendedKt.align2(height);
        NvsVideoResolution nvsVideoResolution = new NvsVideoResolution();
        nvsVideoResolution.imageWidth = iAlign4;
        nvsVideoResolution.imageHeight = iAlign2;
        nvsVideoResolution.imagePAR = new NvsRational(1, 1);
        NvsAudioResolution nvsAudioResolution = new NvsAudioResolution();
        nvsAudioResolution.sampleRate = 44100;
        nvsAudioResolution.channelCount = 2;
        NvsRational nvsRational = new NvsRational(1, 1);
        NvsTimeline nvsTimeline = mAuxiliaryTimeline;
        if (nvsTimeline != null) {
            NvsStreamingContext nvsStreamingContext = mAuxiliaryStreamingContext;
            if (nvsStreamingContext != null) {
                nvsStreamingContext.removeTimeline(nvsTimeline);
            }
            mAuxiliaryTimeline = null;
        }
        NvsStreamingContext nvsStreamingContext2 = mAuxiliaryStreamingContext;
        NvsTimeline nvsTimelineCreateTimeline = nvsStreamingContext2 != null ? nvsStreamingContext2.createTimeline(nvsVideoResolution, nvsRational, nvsAudioResolution, 0) : null;
        mAuxiliaryTimeline = nvsTimelineCreateTimeline;
        if (nvsTimelineCreateTimeline == null || (nvsVideoTrackAppendVideoTrack = nvsTimelineCreateTimeline.appendVideoTrack()) == null) {
            return;
        }
        nvsVideoTrackAppendVideoTrack.appendClip(filePath);
    }

    @SuppressLint({"TimberArgCount"})
    public static final NvsVideoResolution getVideoEditResolution(String path) {
        int i;
        int i2;
        NvsVideoResolution nvsVideoResolution = new NvsVideoResolution();
        NvsAVFileInfo aVFileInfo = NvsStreamingContext.getInstance().getAVFileInfo(path);
        if (aVFileInfo != null) {
            NvsSize videoStreamDimension = aVFileInfo.getVideoStreamDimension(0);
            int videoStreamRotation = aVFileInfo.getVideoStreamRotation(0);
            i = videoStreamDimension.width;
            i2 = videoStreamDimension.height;
            if (videoStreamRotation == 1 || videoStreamRotation == 3) {
                i2 = i;
                i = i2;
            }
        } else {
            i = 720;
            i2 = 1080;
        }
        float f = (i * 1.0f) / i2;
        Point point = new Point();
        if (f > 1.0f) {
            point.y = 1080;
            point.x = (int) (1080 * f);
        } else {
            point.x = 1080;
            point.y = (int) ((1080 * 1.0f) / f);
        }
        EditorEngine editorEngine = INSTANCE;
        nvsVideoResolution.imageWidth = editorEngine.alignedData(point.x, 4);
        nvsVideoResolution.imageHeight = editorEngine.alignedData(point.y, 2);
        nvsVideoResolution.imagePAR = new NvsRational(1, 1);
        return nvsVideoResolution;
    }

    private final boolean initStreamContext() {
        NvsStreamingContext nvsStreamingContextInit = NvsStreamingContext.init(VideoTemplateContext.INSTANCE.getInstance().getContext(), mLicPath, 327681);
        if (nvsStreamingContextInit == null) {
            return false;
        }
        CommonData.SUPPORT_HDR = nvsStreamingContextInit.getEngineHDRCaps() == 15;
        return nvsStreamingContextInit.isSdkAuthorised();
    }

    public static /* synthetic */ void seekTimeline$default(EditorEngine editorEngine, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        editorEngine.seekTimeline(i);
    }

    public final int alignedData(int data, int num) {
        return data - (data % num);
    }

    public final void checkVideoResolution() {
        MeicamVideoClip videoClip;
        MeicamTimeline meicamTimeline2;
        MeicamTimeline meicamTimeline3 = meicamTimeline;
        if (meicamTimeline3 == null || meicamTimeline3 == null || meicamTimeline3.getVideoResolution() == null) {
            return;
        }
        MeicamTimeline meicamTimeline4 = meicamTimeline;
        MeicamVideoTrack videoTrack = meicamTimeline4 != null ? meicamTimeline4.getVideoTrack(0) : null;
        if (videoTrack == null || (videoClip = videoTrack.getVideoClip(0)) == null || (meicamTimeline2 = meicamTimeline) == null) {
            return;
        }
        meicamTimeline2.setVideoResolution(getVideoEditResolution(videoClip.getFilePath()));
    }

    public final void clear(MeicamTimeline controllerTimeline) {
        List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) new MeicamTimeline[]{controllerTimeline, meicamTimeline});
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOfNotNull) {
            if (hashSet.add(((MeicamTimeline) obj).getNvsTimeline())) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((MeicamTimeline) it.next()).removeTimeline(NvsStreamingContext.getInstance());
        }
        meicamTimeline = null;
    }

    public final void clearAuxiliaryTimeline$msTemplate_release() {
        NvsStreamingContext nvsStreamingContext;
        synchronized (EditorController.INSTANCE.getAuxiliaryContextLock$msTemplate_release()) {
            try {
                NvsTimeline nvsTimeline = mAuxiliaryTimeline;
                if (nvsTimeline != null && (nvsStreamingContext = mAuxiliaryStreamingContext) != null) {
                    nvsStreamingContext.removeTimeline(nvsTimeline);
                }
                mAuxiliaryTimeline = null;
                mAuxiliaryStreamingContext = null;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean connectTimeline(MeicamTimeline timeline, NvsLiveWindow liveWindow) {
        if (timeline == null || liveWindow == null) {
            return false;
        }
        return timeline.connectToLiveWindow(NvsStreamingContext.getInstance(), liveWindow);
    }

    public final boolean connectTimeline(MeicamTimeline timeline, NvsLiveWindowExt liveWindow) {
        if (timeline == null || liveWindow == null) {
            return false;
        }
        return timeline.connectToLiveWindow(NvsStreamingContext.getInstance(), liveWindow);
    }

    @Override // com.disney.wdpro.mstemplate.engine.interf.EditOperater
    public MeicamTimeline getCurrentTimeline() {
        if (meicamTimeline == null) {
            NvsVideoResolution nvsVideoResolution = new NvsVideoResolution();
            nvsVideoResolution.imagePAR = new NvsRational(1, 1);
            nvsVideoResolution.imageWidth = 720;
            nvsVideoResolution.imageHeight = 1080;
            meicamTimeline = new MeicamTimeline.TimelineBuilder(NvsStreamingContext.getInstance(), 0).setVideoResolution(nvsVideoResolution).build();
        }
        return meicamTimeline;
    }

    @Override // com.disney.wdpro.mstemplate.engine.interf.EditOperater
    public long getCurrentTimelinePosition() {
        MeicamTimeline meicamTimeline2 = meicamTimeline;
        if (meicamTimeline2 != null) {
            return meicamTimeline2.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.disney.wdpro.mstemplate.engine.interf.EditOperater
    public MeicamVideoClip getEditVideoClip(long timeStamp, int trackIndex) {
        MeicamTimeline meicamTimeline2 = meicamTimeline;
        if (meicamTimeline2 == null) {
            return null;
        }
        MeicamVideoTrack videoTrack = meicamTimeline2 != null ? meicamTimeline2.getVideoTrack(trackIndex) : null;
        if (videoTrack != null) {
            return videoTrack.getClipByTimelinePosition(timeStamp);
        }
        return null;
    }

    public final MeicamVideoClip getLastVideoClip(int trackIndex) {
        MeicamTimeline meicamTimeline2 = meicamTimeline;
        if (meicamTimeline2 != null) {
            MeicamVideoTrack videoTrack = meicamTimeline2 != null ? meicamTimeline2.getVideoTrack(trackIndex) : null;
            if (videoTrack != null) {
                return videoTrack.getVideoClip(videoTrack.getClipCount() - 1);
            }
        }
        return null;
    }

    public final MeicamVideoClip getVideoClip(int trackIndex, int clipIndex) {
        MeicamTimeline meicamTimeline2 = meicamTimeline;
        if (meicamTimeline2 != null) {
            MeicamVideoTrack videoTrack = meicamTimeline2 != null ? meicamTimeline2.getVideoTrack(trackIndex) : null;
            if (videoTrack != null) {
                return videoTrack.getVideoClip(clipIndex);
            }
        }
        return null;
    }

    public final NvsRational getVideoRational() {
        MeicamTimeline meicamTimeline2 = meicamTimeline;
        if (meicamTimeline2 != null) {
            return meicamTimeline2.getNvsRational();
        }
        return null;
    }

    public final MeicamVideoTrack getVideoTrack(int trackIndex) {
        MeicamTimeline meicamTimeline2 = meicamTimeline;
        if (meicamTimeline2 == null || meicamTimeline2 == null) {
            return null;
        }
        return meicamTimeline2.getVideoTrack(trackIndex);
    }

    public final Object grabImageFromAuxiliaryTimeline(String str, long j, int i, int i2, float f, Continuation continuation) {
        Bitmap bitmapGrabImageFromTimeline;
        CoroutineContext context = continuation.getContext();
        EditorController editorController = EditorController.INSTANCE;
        synchronized (editorController.getAuxiliaryContextLock$msTemplate_release()) {
            try {
                JobKt.ensureActive(context);
                if (mAuxiliaryStreamingContext == null) {
                    mAuxiliaryStreamingContext = editorController.createAuxiliaryStreamingContext();
                }
                NvsStreamingContext nvsStreamingContext = mAuxiliaryStreamingContext;
                if (nvsStreamingContext != null) {
                    nvsStreamingContext.clearCachedResources(false);
                }
                INSTANCE.createAuxiliaryTimeline(i, i2, str, f);
                NvsTimeline nvsTimeline = mAuxiliaryTimeline;
                bitmapGrabImageFromTimeline = null;
                if (nvsTimeline != null) {
                    if (j > nvsTimeline.getDuration()) {
                        j = 0;
                    }
                    NvsStreamingContext nvsStreamingContext2 = mAuxiliaryStreamingContext;
                    if (nvsStreamingContext2 != null) {
                        bitmapGrabImageFromTimeline = nvsStreamingContext2.grabImageFromTimeline(mAuxiliaryTimeline, j, new NvsRational(1, 1));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bitmapGrabImageFromTimeline;
    }

    public final boolean init(String licPath) {
        mLicPath = licPath;
        if (licPath == null || StringsKt.isBlank(licPath)) {
            return false;
        }
        return initStreamContext();
    }

    public final boolean isPlaying() {
        return NvsStreamingContext.getInstance().getStreamingEngineState() == 3;
    }

    public final void playVideo(long startTime, long endTime) {
        MeicamTimeline meicamTimeline2 = meicamTimeline;
        if (meicamTimeline2 != null) {
            meicamTimeline2.playBack(NvsStreamingContext.getInstance(), startTime, endTime);
        }
    }

    public final MeicamTimeline recoverFromCloudDraft(NvsTimeline nvsTimeline) {
        return new MeicamTimeline.TimelineBuilder(NvsStreamingContext.getInstance(), 5).setNvsTimeline(nvsTimeline).build();
    }

    public final void seekTimeline() {
        seekTimeline$default(this, 0, 1, null);
    }

    public final void seekTimeline(int seekShowMode) {
        MeicamTimeline meicamTimeline2 = meicamTimeline;
        if (meicamTimeline2 != null) {
            INSTANCE.seekTimeline(meicamTimeline2.getCurrentPosition(), seekShowMode);
        }
    }

    public final boolean seekTimeline(long timestamp, int seekShowMode) {
        return seekTimeline(meicamTimeline, timestamp, seekShowMode);
    }

    public final boolean seekTimeline(MeicamTimeline timeline, long timestamp, int seekShowMode) {
        if (timeline == null) {
            return false;
        }
        return timeline.seekTimeline(NvsStreamingContext.getInstance(), timestamp, seekShowMode);
    }

    @Override // com.disney.wdpro.mstemplate.engine.interf.EditOperater
    public void setCurrentTimeline(MeicamTimeline timeline) {
        meicamTimeline = timeline;
    }

    public final void stop() {
        NvsStreamingContext nvsStreamingContext = NvsStreamingContext.getInstance();
        if (nvsStreamingContext != null) {
            nvsStreamingContext.stop();
        }
    }

    public final void stop(int flag) {
        NvsStreamingContext nvsStreamingContext = NvsStreamingContext.getInstance();
        if (nvsStreamingContext != null) {
            nvsStreamingContext.stop(flag);
        }
    }
}
